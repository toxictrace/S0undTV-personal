package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import androidx.privacysandbox.ads.adservices.measurement.ExecutorC4044k;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: androidx.profileinstaller.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4057f {

    /* JADX INFO: renamed from: a */
    private static final c f18714a = new a();

    /* JADX INFO: renamed from: b */
    static final c f18715b = new b();

    /* JADX INFO: renamed from: androidx.profileinstaller.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements c {
        b() {
        }

        @Override // androidx.profileinstaller.AbstractC4057f.c
        /* JADX INFO: renamed from: a */
        public void mo20596a(int i8, Object obj) {
            String str;
            if (i8 == 1) {
                str = "DIAGNOSTIC_CURRENT_PROFILE_EXISTS";
            } else if (i8 == 2) {
                str = "DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST";
            } else if (i8 == 3) {
                str = "DIAGNOSTIC_REF_PROFILE_EXISTS";
            } else if (i8 != 4) {
                str = i8 != 5 ? "" : "DIAGNOSTIC_PROFILE_IS_COMPRESSED";
            } else {
                str = "DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST";
            }
            Log.d("ProfileInstaller", str);
        }

        @Override // androidx.profileinstaller.AbstractC4057f.c
        /* JADX INFO: renamed from: b */
        public void mo20597b(int i8, Object obj) {
            String str;
            switch (i8) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                default:
                    str = "";
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i8 == 6 || i8 == 7 || i8 == 8) {
                Log.e("ProfileInstaller", str, (Throwable) obj);
            } else {
                Log.d("ProfileInstaller", str);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo20596a(int i8, Object obj);

        /* JADX INFO: renamed from: b */
        void mo20597b(int i8, Object obj);
    }

    /* JADX INFO: renamed from: b */
    static boolean m20643b(File file) {
        return new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
    }

    /* JADX INFO: renamed from: c */
    static void m20644c(Context context, Executor executor, c cVar) {
        m20643b(context.getFilesDir());
        m20647f(executor, cVar, 11, null);
    }

    /* JADX INFO: renamed from: d */
    static boolean m20645d(PackageInfo packageInfo, File file, c cVar) {
        File file2 = new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        if (!file2.exists()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
            try {
                long j8 = dataInputStream.readLong();
                dataInputStream.close();
                boolean z8 = j8 == packageInfo.lastUpdateTime;
                if (z8) {
                    cVar.mo20597b(2, null);
                }
                return z8;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    static void m20646e(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    static void m20647f(Executor executor, final c cVar, final int i8, final Object obj) {
        executor.execute(new Runnable() { // from class: P1.c
            @Override // java.lang.Runnable
            public final void run() {
                cVar.mo20597b(i8, obj);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private static boolean m20648g(AssetManager assetManager, String str, PackageInfo packageInfo, File file, String str2, Executor executor, c cVar) {
        C4053b c4053b = new C4053b(assetManager, executor, cVar, str2, "dexopt/baseline.prof", "dexopt/baseline.profm", new File(new File("/data/misc/profiles/cur/0", str), "primary.prof"));
        if (!c4053b.m20618e()) {
            return false;
        }
        boolean zM20621m = c4053b.m20619h().m20620l().m20621m();
        if (zM20621m) {
            m20646e(packageInfo, file);
        }
        return zM20621m;
    }

    /* JADX INFO: renamed from: h */
    public static void m20649h(Context context) {
        m20650i(context, new ExecutorC4044k(), f18714a);
    }

    /* JADX INFO: renamed from: i */
    public static void m20650i(Context context, Executor executor, c cVar) {
        m20651j(context, executor, cVar, false);
    }

    /* JADX INFO: renamed from: j */
    static void m20651j(Context context, Executor executor, c cVar, boolean z8) {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z9 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z8 && m20645d(packageInfo, filesDir, cVar)) {
                Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                AbstractC4059h.m20698c(context, false);
                return;
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            if (m20648g(assets, packageName, packageInfo, filesDir, name, executor, cVar) && z8) {
                z9 = true;
            }
            AbstractC4059h.m20698c(context, z9);
        } catch (PackageManager.NameNotFoundException e9) {
            cVar.mo20597b(7, e9);
            AbstractC4059h.m20698c(context, false);
        }
    }

    /* JADX INFO: renamed from: k */
    static void m20652k(Context context, Executor executor, c cVar) {
        try {
            m20646e(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            m20647f(executor, cVar, 10, null);
        } catch (PackageManager.NameNotFoundException e9) {
            m20647f(executor, cVar, 7, e9);
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements c {
        a() {
        }

        @Override // androidx.profileinstaller.AbstractC4057f.c
        /* JADX INFO: renamed from: a */
        public void mo20596a(int i8, Object obj) {
        }

        @Override // androidx.profileinstaller.AbstractC4057f.c
        /* JADX INFO: renamed from: b */
        public void mo20597b(int i8, Object obj) {
        }
    }
}
