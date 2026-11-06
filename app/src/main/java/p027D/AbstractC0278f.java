package p027D;

import android.content.Context;
import android.os.Process;
import p018C.AbstractC0214c;
import p126O.AbstractC1765c;

/* JADX INFO: renamed from: D.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0278f {
    /* JADX INFO: renamed from: a */
    public static int m1214a(Context context, String str, int i8, int i9, String str2) {
        if (context.checkPermission(str, i8, i9) == -1) {
            return -1;
        }
        String strM773c = AbstractC0214c.m773c(str);
        if (strM773c == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i9);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((Process.myUid() != i9 || !AbstractC1765c.m8430a(context.getPackageName(), str2)) ? AbstractC0214c.m772b(context, strM773c, str2) : AbstractC0214c.m771a(context, i9, strM773c, str2)) == 0 ? 0 : -2;
    }

    /* JADX INFO: renamed from: b */
    public static int m1215b(Context context, String str) {
        return m1214a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
