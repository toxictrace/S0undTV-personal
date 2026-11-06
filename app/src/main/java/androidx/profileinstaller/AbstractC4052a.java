package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.io.File;

/* JADX INFO: renamed from: androidx.profileinstaller.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4052a {

    /* JADX INFO: renamed from: androidx.profileinstaller.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static File m20607a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {
        /* JADX INFO: renamed from: a */
        static Context m20608a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m20605a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z8 = true;
        for (File file2 : fileArrListFiles) {
            z8 = m20605a(file2) && z8;
        }
        return z8;
    }

    /* JADX INFO: renamed from: b */
    static void m20606b(Context context, ProfileInstallReceiver.C4049a c4049a) {
        File fileM20607a;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 34) {
            fileM20607a = b.m20608a(context).getCacheDir();
        } else if (i8 >= 24) {
            fileM20607a = a.m20607a(b.m20608a(context));
        } else {
            fileM20607a = i8 == 23 ? a.m20607a(context) : context.getCacheDir();
        }
        if (m20605a(fileM20607a)) {
            c4049a.mo20597b(14, null);
        } else {
            c4049a.mo20597b(15, null);
        }
    }
}
