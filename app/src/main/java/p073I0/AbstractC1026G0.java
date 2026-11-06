package p073I0;

import android.os.Build;
import java.util.Iterator;
import java.util.List;
import p095K4.AbstractC1397C;

/* JADX INFO: renamed from: I0.G0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1026G0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC1397C f4095a;

    static {
        f4095a = Build.VERSION.SDK_INT < 32 ? AbstractC1397C.m6365F(12, 252, 6396, 4) : AbstractC1397C.m6367H(12, 252, 6396, 4, 3145980, 82172, 737532, 9126140, 33904892, 202070268, 744444, 67108860, 743676, 3152124, 88316, 81980, 205215996, 3890172);
    }

    /* JADX INFO: renamed from: a */
    private static int m4538a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            if (f4095a.contains(num)) {
                return iIntValue;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static int m4539b(C1064e c1064e) {
        int iM4538a = m4538a(c1064e.m4788j());
        if (iM4538a != 0) {
            return iM4538a;
        }
        int iM4538a2 = m4538a(c1064e.m4789k());
        if (iM4538a2 != 0) {
            return iM4538a2;
        }
        return 12;
    }
}
