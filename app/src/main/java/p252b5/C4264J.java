package p252b5;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import p283e5.AbstractC5992F;

/* JADX INFO: renamed from: b5.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4264J implements InterfaceC4269O {

    /* JADX INFO: renamed from: a */
    private final File f19995a;

    /* JADX INFO: renamed from: b */
    private final String f19996b;

    /* JADX INFO: renamed from: c */
    private final String f19997c;

    C4264J(String str, String str2, File file) {
        this.f19996b = str;
        this.f19997c = str2;
        this.f19995a = file;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    private byte[] m22421c() {
        byte[] bArr = new byte[8192];
        try {
            InputStream inputStreamMo22424h = mo22424h();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    if (inputStreamMo22424h == null) {
                        gZIPOutputStream.close();
                        byteArrayOutputStream.close();
                        if (inputStreamMo22424h != null) {
                            inputStreamMo22424h.close();
                        }
                        return null;
                    }
                    while (true) {
                        try {
                            int i8 = inputStreamMo22424h.read(bArr);
                            if (i8 <= 0) {
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                byteArrayOutputStream.close();
                                inputStreamMo22424h.close();
                                return byteArray;
                            }
                            gZIPOutputStream.write(bArr, 0, i8);
                        } catch (Throwable th) {
                            try {
                                gZIPOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    byteArrayOutputStream.close();
                    throw th4;
                }
            } catch (Throwable th5) {
                if (inputStreamMo22424h != null) {
                    try {
                        inputStreamMo22424h.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
            if (inputStreamMo22424h != null) {
                inputStreamMo22424h.close();
            }
            throw th5;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p252b5.InterfaceC4269O
    /* JADX INFO: renamed from: a */
    public String mo22422a() {
        return this.f19997c;
    }

    @Override // p252b5.InterfaceC4269O
    /* JADX INFO: renamed from: b */
    public AbstractC5992F.d.b mo22423b() {
        byte[] bArrM22421c = m22421c();
        if (bArrM22421c != null) {
            return AbstractC5992F.d.b.m30139a().mo30143b(bArrM22421c).mo30144c(this.f19996b).mo30142a();
        }
        return null;
    }

    @Override // p252b5.InterfaceC4269O
    /* JADX INFO: renamed from: h */
    public InputStream mo22424h() {
        if (this.f19995a.exists() && this.f19995a.isFile()) {
            try {
                return new FileInputStream(this.f19995a);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }
}
