package p086J4;

import java.util.Arrays;

/* JADX INFO: renamed from: J4.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1311k extends AbstractC1305e {
    /* JADX INFO: renamed from: a */
    public static boolean m5637a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m5638b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
