package p099L;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* JADX INFO: renamed from: L.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1513u {

    /* JADX INFO: renamed from: L.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static boolean m7003a(Context context) {
            return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7002a(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return a.m7003a(context);
        }
        return true;
    }
}
