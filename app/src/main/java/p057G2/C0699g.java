package p057G2;

import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p084J2.AbstractC1268g;

/* JADX INFO: renamed from: G2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0699g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0697e f2991a;

    public C0699g(InterfaceC0697e interfaceC0697e) {
        this.f2991a = interfaceC0697e;
    }

    /* JADX INFO: renamed from: b */
    private static String m3151b(String str, EnumC0695c enumC0695c, boolean z8) {
        String strM3149f = z8 ? enumC0695c.m3149f() : enumC0695c.f2990n;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strM3149f.length();
        if (strReplaceAll.length() > length) {
            strReplaceAll = m3153d(strReplaceAll, length);
        }
        return "lottie_cache_" + strReplaceAll + strM3149f;
    }

    /* JADX INFO: renamed from: c */
    private File m3152c(String str) {
        File file = new File(m3154e(), m3151b(str, EnumC0695c.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m3154e(), m3151b(str, EnumC0695c.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(m3154e(), m3151b(str, EnumC0695c.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static String m3153d(String str, int i8) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b9 : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b9)));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str.substring(0, i8);
        }
    }

    /* JADX INFO: renamed from: e */
    private File m3154e() {
        File fileMo3150a = this.f2991a.mo3150a();
        if (fileMo3150a.isFile()) {
            fileMo3150a.delete();
        }
        if (!fileMo3150a.exists()) {
            fileMo3150a.mkdirs();
        }
        return fileMo3150a;
    }

    /* JADX INFO: renamed from: a */
    Pair m3155a(String str) {
        EnumC0695c enumC0695c;
        try {
            File fileM3152c = m3152c(str);
            if (fileM3152c == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM3152c);
            if (fileM3152c.getAbsolutePath().endsWith(".zip")) {
                enumC0695c = EnumC0695c.ZIP;
            } else {
                enumC0695c = fileM3152c.getAbsolutePath().endsWith(".gz") ? EnumC0695c.GZIP : EnumC0695c.JSON;
            }
            AbstractC1268g.m5459a("Cache hit for " + str + " at " + fileM3152c.getAbsolutePath());
            return new Pair(enumC0695c, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    void m3156f(String str, EnumC0695c enumC0695c) {
        File file = new File(m3154e(), m3151b(str, enumC0695c, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        AbstractC1268g.m5459a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        AbstractC1268g.m5461c("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    /* JADX INFO: renamed from: g */
    File m3157g(String str, InputStream inputStream, EnumC0695c enumC0695c) throws IOException {
        File file = new File(m3154e(), m3151b(str, enumC0695c, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i8 = inputStream.read(bArr);
                    if (i8 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i8);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }
}
