package p178T6;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2470c {
    /* JADX INFO: renamed from: d */
    public static final Object[] m11645d(int i8) {
        if (i8 >= 0) {
            return new Object[i8];
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    /* JADX INFO: renamed from: e */
    public static final Object[] m11646e(Object[] objArr, int i8) {
        AbstractC6232n.m31003e(objArr, "<this>");
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i8);
        AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: f */
    public static final void m11647f(Object[] objArr, int i8) {
        AbstractC6232n.m31003e(objArr, "<this>");
        objArr[i8] = null;
    }

    /* JADX INFO: renamed from: g */
    public static final void m11648g(Object[] objArr, int i8, int i9) {
        AbstractC6232n.m31003e(objArr, "<this>");
        while (i8 < i9) {
            m11647f(objArr, i8);
            i8++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final boolean m11649h(Object[] objArr, int i8, int i9, List list) {
        if (i9 != list.size()) {
            return false;
        }
        for (int i10 = 0; i10 < i9; i10++) {
            if (!AbstractC6232n.m30999a(objArr[i8 + i10], list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final int m11650i(Object[] objArr, int i8, int i9) {
        int iHashCode = 1;
        for (int i10 = 0; i10 < i9; i10++) {
            Object obj = objArr[i8 + i10];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final String m11651j(Object[] objArr, int i8, int i9, Collection collection) {
        StringBuilder sb = new StringBuilder((i9 * 3) + 2);
        sb.append("[");
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i8 + i10];
            if (obj == collection) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }
}
