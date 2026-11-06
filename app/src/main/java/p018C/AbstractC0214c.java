package p018C;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;

/* JADX INFO: renamed from: C.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0214c {

    /* JADX INFO: renamed from: C.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static int m774a(AppOpsManager appOpsManager, String str, int i8, String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i8, str2);
        }

        /* JADX INFO: renamed from: b */
        static String m775b(Context context) {
            return context.getOpPackageName();
        }

        /* JADX INFO: renamed from: c */
        static AppOpsManager m776c(Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m771a(Context context, int i8, String str, String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            return m772b(context, str, str2);
        }
        AppOpsManager appOpsManagerM776c = a.m776c(context);
        int iM774a = a.m774a(appOpsManagerM776c, str, Binder.getCallingUid(), str2);
        return iM774a != 0 ? iM774a : a.m774a(appOpsManagerM776c, str, i8, a.m775b(context));
    }

    /* JADX INFO: renamed from: b */
    public static int m772b(Context context, String str, String str2) {
        return ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static String m773c(String str) {
        return AppOpsManager.permissionToOp(str);
    }
}
