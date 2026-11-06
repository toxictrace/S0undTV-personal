package p169S6;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p178T6.C2469b;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2371q {
    /* JADX INFO: renamed from: a */
    public static List m11027a(List list) {
        AbstractC6232n.m31003e(list, "builder");
        return ((C2469b) list).m11624y();
    }

    /* JADX INFO: renamed from: b */
    public static final Object[] m11028b(Object[] objArr, boolean z8) {
        AbstractC6232n.m31003e(objArr, "<this>");
        if (z8 && AbstractC6232n.m30999a(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: c */
    public static List m11029c() {
        return new C2469b(0, 1, null);
    }

    /* JADX INFO: renamed from: d */
    public static List m11030d(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        AbstractC6232n.m31002d(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    /* JADX INFO: renamed from: e */
    public static Object[] m11031e(int i8, Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "array");
        if (i8 < objArr.length) {
            objArr[i8] = null;
        }
        return objArr;
    }
}
