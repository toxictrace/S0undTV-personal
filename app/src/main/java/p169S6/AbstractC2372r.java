package p169S6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p196V6.AbstractC2639a;
import p305g7.AbstractC6232n;
import p352l7.C6583c;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2372r extends AbstractC2371q {
    /* JADX INFO: renamed from: f */
    public static final Collection m11032f(Object[] objArr, boolean z8) {
        AbstractC6232n.m31003e(objArr, "<this>");
        return new C2362h(objArr, z8);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Collection m11033g(Object[] objArr, boolean z8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        return m11032f(objArr, z8);
    }

    /* JADX INFO: renamed from: h */
    public static final int m11034h(List list, Comparable comparable, int i8, int i9) {
        AbstractC6232n.m31003e(list, "<this>");
        m11044r(list.size(), i8, i9);
        int i10 = i9 - 1;
        while (i8 <= i10) {
            int i11 = (i8 + i10) >>> 1;
            int iA = AbstractC2639a.m12416a((Comparable) list.get(i11), comparable);
            if (iA < 0) {
                i8 = i11 + 1;
            } else {
                if (iA <= 0) {
                    return i11;
                }
                i10 = i11 - 1;
            }
        }
        return -(i8 + 1);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m11035i(List list, Comparable comparable, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = list.size();
        }
        return m11034h(list, comparable, i8, i9);
    }

    /* JADX INFO: renamed from: j */
    public static List m11036j() {
        return C2340B.f9749n;
    }

    /* JADX INFO: renamed from: k */
    public static C6583c m11037k(Collection collection) {
        AbstractC6232n.m31003e(collection, "<this>");
        return new C6583c(0, collection.size() - 1);
    }

    /* JADX INFO: renamed from: l */
    public static int m11038l(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: m */
    public static List m11039m(Object... objArr) {
        AbstractC6232n.m31003e(objArr, "elements");
        return objArr.length > 0 ? AbstractC2367m.m10982e(objArr) : m11036j();
    }

    /* JADX INFO: renamed from: n */
    public static List m11040n(Object obj) {
        return obj != null ? AbstractC2371q.m11030d(obj) : m11036j();
    }

    /* JADX INFO: renamed from: o */
    public static List m11041o(Object... objArr) {
        AbstractC6232n.m31003e(objArr, "elements");
        return AbstractC2368n.m11001A(objArr);
    }

    /* JADX INFO: renamed from: p */
    public static List m11042p(Object... objArr) {
        AbstractC6232n.m31003e(objArr, "elements");
        return objArr.length == 0 ? new ArrayList() : new ArrayList(m11032f(objArr, true));
    }

    /* JADX INFO: renamed from: q */
    public static final List m11043q(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : AbstractC2371q.m11030d(list.get(0));
        }
        return m11036j();
    }

    /* JADX INFO: renamed from: r */
    private static final void m11044r(int i8, int i9, int i10) {
        if (i9 > i10) {
            throw new IllegalArgumentException("fromIndex (" + i9 + ") is greater than toIndex (" + i10 + ").");
        }
        if (i9 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i9 + ") is less than zero.");
        }
        if (i10 <= i8) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is greater than size (" + i8 + ").");
    }

    /* JADX INFO: renamed from: s */
    public static void m11045s() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* JADX INFO: renamed from: t */
    public static void m11046t() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
