package p045F;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: F.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0445j {
    /* JADX INFO: renamed from: a */
    public static int[] m2058a(int[] iArr, int i8, int i9) {
        if (i8 + 1 > iArr.length) {
            int[] iArr2 = new int[m2060c(i8)];
            System.arraycopy(iArr, 0, iArr2, 0, i8);
            iArr = iArr2;
        }
        iArr[i8] = i9;
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public static Object[] m2059b(Object[] objArr, int i8, Object obj) {
        if (i8 + 1 > objArr.length) {
            Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), m2060c(i8));
            System.arraycopy(objArr, 0, objArr2, 0, i8);
            objArr = objArr2;
        }
        objArr[i8] = obj;
        return objArr;
    }

    /* JADX INFO: renamed from: c */
    public static int m2060c(int i8) {
        if (i8 <= 4) {
            return 8;
        }
        return i8 * 2;
    }
}
