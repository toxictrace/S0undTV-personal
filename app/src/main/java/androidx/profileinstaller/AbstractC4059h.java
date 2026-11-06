package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import androidx.concurrent.futures.C3441f;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.profileinstaller.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4059h {

    /* JADX INFO: renamed from: a */
    private static final C3441f f18718a = C3441f.m15627z();

    /* JADX INFO: renamed from: b */
    private static final Object f18719b = new Object();

    /* JADX INFO: renamed from: c */
    private static c f18720c = null;

    /* JADX INFO: renamed from: androidx.profileinstaller.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static PackageInfo m20699a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {

        /* JADX INFO: renamed from: a */
        final int f18721a;

        /* JADX INFO: renamed from: b */
        final int f18722b;

        /* JADX INFO: renamed from: c */
        final long f18723c;

        /* JADX INFO: renamed from: d */
        final long f18724d;

        b(int i8, int i9, long j8, long j9) {
            this.f18721a = i8;
            this.f18722b = i9;
            this.f18723c = j8;
            this.f18724d = j9;
        }

        /* JADX INFO: renamed from: a */
        static b m20700a(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m20701b(File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f18721a);
                dataOutputStream.writeInt(this.f18722b);
                dataOutputStream.writeLong(this.f18723c);
                dataOutputStream.writeLong(this.f18724d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f18722b == bVar.f18722b && this.f18723c == bVar.f18723c && this.f18721a == bVar.f18721a && this.f18724d == bVar.f18724d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f18722b), Long.valueOf(this.f18723c), Integer.valueOf(this.f18721a), Long.valueOf(this.f18724d));
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {

        /* JADX INFO: renamed from: a */
        final int f18725a;

        /* JADX INFO: renamed from: b */
        private final boolean f18726b;

        /* JADX INFO: renamed from: c */
        private final boolean f18727c;

        /* JADX INFO: renamed from: d */
        private final boolean f18728d;

        c(int i8, boolean z8, boolean z9, boolean z10) {
            this.f18725a = i8;
            this.f18727c = z9;
            this.f18726b = z8;
            this.f18728d = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m20696a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.m20699a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* JADX INFO: renamed from: b */
    private static c m20697b(int i8, boolean z8, boolean z9, boolean z10) {
        c cVar = new c(i8, z8, z9, z10);
        f18720c = cVar;
        f18718a.mo15602v(cVar);
        return f18720c;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    /* JADX WARN: Code duplicated, block: B:21:0x002d  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX INFO: renamed from: c */
    static c m20698c(Context context, boolean z8) {
        int i8;
        boolean z9;
        int i9;
        File file;
        boolean z10;
        File file2;
        long length;
        boolean z11;
        File file3;
        b bVarM20700a;
        b bVar;
        int i10;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        c cVar;
        if (!z8 && (cVar = f18720c) != null) {
            return cVar;
        }
        synchronized (f18719b) {
            if (z8) {
                i8 = 0;
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                if (assetFileDescriptorOpenFd.getLength() > 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                assetFileDescriptorOpenFd.close();
                i9 = Build.VERSION.SDK_INT;
                if (i9 >= 28) {
                    file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length2 = file.length();
                    if (file.exists()) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    length = file2.length();
                    if (file2.exists()) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    long jM20696a = m20696a(context);
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        bVarM20700a = b.m20700a(file3);
                    } else {
                        bVarM20700a = null;
                    }
                    if (bVarM20700a == null) {
                        if (!z9) {
                            i8 = 327680;
                        } else if (z10) {
                            i8 = 1;
                        } else if (z11) {
                            i8 = 2;
                        }
                    } else if (!z9) {
                        i8 = 327680;
                    } else if (z10) {
                        i8 = 1;
                    } else if (z11) {
                        i8 = 2;
                    }
                    if (z8) {
                        i8 = 2;
                    }
                    if (bVarM20700a != null) {
                        i8 = 3;
                    }
                    int i11 = i8;
                    bVar = new b(1, i11, jM20696a, length);
                    if (bVarM20700a != null) {
                        bVar.m20701b(file3);
                    } else {
                        bVar.m20701b(file3);
                    }
                    return m20697b(i11, z10, z11, z9);
                }
                return m20697b(262144, false, false, z9);
            }
            c cVar2 = f18720c;
            if (cVar2 != null) {
                return cVar2;
            }
            i8 = 0;
            try {
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                try {
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                } catch (Throwable th) {
                    if (assetFileDescriptorOpenFd == null) {
                        throw th;
                    }
                    try {
                        assetFileDescriptorOpenFd.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (IOException unused) {
                z9 = false;
            }
            i9 = Build.VERSION.SDK_INT;
            if (i9 >= 28 && i9 != 30) {
                file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length3 = file.length();
                if (file.exists() || length3 <= 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                length = file2.length();
                if (file2.exists() || length <= 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                try {
                    long jM20696a2 = m20696a(context);
                    file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            bVarM20700a = b.m20700a(file3);
                        } catch (IOException unused2) {
                            return m20697b(131072, z10, z11, z9);
                        }
                    } else {
                        bVarM20700a = null;
                    }
                    if (bVarM20700a == null && bVarM20700a.f18723c == jM20696a2 && (i10 = bVarM20700a.f18722b) != 2) {
                        i8 = i10;
                    } else if (!z9) {
                        i8 = 327680;
                    } else if (z10) {
                        i8 = 1;
                    } else if (z11) {
                        i8 = 2;
                    }
                    if (z8 && z11 && i8 != 1) {
                        i8 = 2;
                    }
                    if (bVarM20700a != null && bVarM20700a.f18722b == 2 && i8 == 1 && length3 < bVarM20700a.f18724d) {
                        i8 = 3;
                    }
                    int i12 = i8;
                    bVar = new b(1, i12, jM20696a2, length);
                    if (bVarM20700a != null || !bVarM20700a.equals(bVar)) {
                        try {
                            bVar.m20701b(file3);
                        } catch (IOException unused3) {
                            i12 = 196608;
                        }
                    }
                    return m20697b(i12, z10, z11, z9);
                } catch (PackageManager.NameNotFoundException unused4) {
                    return m20697b(65536, z10, z11, z9);
                }
            }
            return m20697b(262144, false, false, z9);
            throw th;
        }
    }
}
