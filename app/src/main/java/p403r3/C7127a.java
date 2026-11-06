package p403r3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: r3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7127a implements AbstractC7129c.a {

    /* JADX INFO: renamed from: r3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        public ZipFile f31078a;

        /* JADX INFO: renamed from: b */
        public ZipEntry f31079b;

        public a(ZipFile zipFile, ZipEntry zipEntry) {
            this.f31078a = zipFile;
            this.f31079b = zipEntry;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m33606b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private long m33607c(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j8 = 0;
        while (true) {
            int i8 = inputStream.read(bArr);
            if (i8 == -1) {
                outputStream.flush();
                return j8;
            }
            outputStream.write(bArr, 0, i8);
            j8 += (long) i8;
        }
    }

    /* JADX INFO: renamed from: d */
    private a m33608d(Context context, String[] strArr, String str, C7130d c7130d) {
        String[] strArrM33610f = m33610f(context);
        int length = strArrM33610f.length;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i9 >= length) {
                return null;
            }
            String str2 = strArrM33610f[i9];
            int i10 = i8;
            while (true) {
                int i11 = i10 + 1;
                if (i10 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i10 = i11;
                }
            }
            if (zipFile != null) {
                int i12 = i8;
                while (true) {
                    int i13 = i12 + 1;
                    if (i12 >= 5) {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                            break;
                        }
                    }
                    int length2 = strArr.length;
                    int i14 = i8;
                    while (i14 < length2) {
                        String str3 = strArr[i14];
                        StringBuilder sb = new StringBuilder();
                        sb.append("lib");
                        char c9 = File.separatorChar;
                        sb.append(c9);
                        sb.append(str3);
                        sb.append(c9);
                        sb.append(str);
                        String string = sb.toString();
                        Object[] objArr = new Object[2];
                        objArr[i8] = string;
                        objArr[1] = str2;
                        c7130d.m33627i("Looking for %s in APK %s...", objArr);
                        ZipEntry entry = zipFile.getEntry(string);
                        if (entry != null) {
                            return new a(zipFile, entry);
                        }
                        i14++;
                        i8 = 0;
                    }
                    i12 = i13;
                    i8 = 0;
                }
            }
            i9++;
            i8 = 0;
        }
    }

    /* JADX INFO: renamed from: e */
    private String[] m33609e(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("lib");
        char c9 = File.separatorChar;
        sb.append(c9);
        sb.append("([^\\");
        sb.append(c9);
        sb.append("]*)");
        sb.append(c9);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : m33610f(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    /* JADX INFO: renamed from: f */
    private String[] m33610f(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // p403r3.AbstractC7129c.a
    /* JADX INFO: renamed from: a */
    public void mo33611a(Context context, String[] strArr, String str, File file, C7130d c7130d) throws Throwable {
        String[] strArrM33609e;
        ZipFile zipFile;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        a aVar = null;
        Closeable closeable = null;
        try {
            a aVarM33608d = m33608d(context, strArr, str, c7130d);
            try {
                if (aVarM33608d == null) {
                    try {
                        strArrM33609e = m33609e(context, str);
                    } catch (Exception e9) {
                        strArrM33609e = new String[]{e9.toString()};
                    }
                    throw new C7128b(str, strArr, strArrM33609e);
                }
                int i8 = 0;
                while (true) {
                    int i9 = i8 + 1;
                    try {
                        if (i8 >= 5) {
                            c7130d.m33626h("FATAL! Couldn't extract the library from the APK!");
                            zipFile = aVarM33608d.f31078a;
                            if (zipFile != null) {
                                break;
                            } else {
                                return;
                            }
                        }
                        c7130d.m33627i("Found %s! Extracting...", str);
                        try {
                            if (file.exists() || file.createNewFile()) {
                                try {
                                    inputStream = aVarM33608d.f31078a.getInputStream(aVarM33608d.f31079b);
                                    try {
                                        fileOutputStream = new FileOutputStream(file);
                                        try {
                                            long jM33607c = m33607c(inputStream, fileOutputStream);
                                            fileOutputStream.getFD().sync();
                                            if (jM33607c == file.length()) {
                                                m33606b(inputStream);
                                                m33606b(fileOutputStream);
                                                file.setReadable(true, false);
                                                file.setExecutable(true, false);
                                                file.setWritable(true);
                                                zipFile = aVarM33608d.f31078a;
                                                if (zipFile != null) {
                                                    break;
                                                } else {
                                                    return;
                                                }
                                            }
                                        } catch (FileNotFoundException | IOException unused) {
                                        } catch (Throwable th) {
                                            th = th;
                                            closeable = inputStream;
                                            m33606b(closeable);
                                            m33606b(fileOutputStream);
                                            throw th;
                                        }
                                    } catch (FileNotFoundException unused2) {
                                        fileOutputStream = null;
                                    } catch (IOException unused3) {
                                        fileOutputStream = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fileOutputStream = null;
                                    }
                                } catch (FileNotFoundException unused4) {
                                    inputStream = null;
                                    fileOutputStream = null;
                                } catch (IOException unused5) {
                                    inputStream = null;
                                    fileOutputStream = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    fileOutputStream = null;
                                }
                                m33606b(inputStream);
                                m33606b(fileOutputStream);
                            }
                        } catch (IOException unused6) {
                        }
                        i8 = i9;
                    } catch (IOException unused7) {
                        return;
                    }
                }
                zipFile.close();
            } catch (Throwable th4) {
                th = th4;
                aVar = aVarM33608d;
                if (aVar != null) {
                    try {
                        ZipFile zipFile2 = aVar.f31078a;
                        if (zipFile2 != null) {
                            zipFile2.close();
                        }
                    } catch (IOException unused8) {
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
