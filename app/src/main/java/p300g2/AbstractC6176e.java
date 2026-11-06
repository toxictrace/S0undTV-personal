package p300g2;

import java.util.Arrays;

/* JADX INFO: renamed from: g2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6176e {
    /* JADX INFO: renamed from: a */
    public static Object[] m30858a(Object[] objArr, Object[]... objArr2) {
        int length = objArr.length;
        for (Object[] objArr3 : objArr2) {
            length += objArr3.length;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
        int length2 = objArr.length;
        for (Object[] objArr4 : objArr2) {
            System.arraycopy(objArr4, 0, objArrCopyOf, length2, objArr4.length);
            length2 += objArr4.length;
        }
        return objArrCopyOf;
    }
}
