package p169S6;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2367m extends AbstractC2366l {
    /* JADX INFO: renamed from: e */
    public static List m10982e(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "<this>");
        List listM11026a = AbstractC2369o.m11026a(objArr);
        AbstractC6232n.m31002d(listM11026a, "asList(...)");
        return listM11026a;
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m10983f(byte[] bArr, byte[] bArr2, int i8, int i9, int i10) {
        AbstractC6232n.m31003e(bArr, "<this>");
        AbstractC6232n.m31003e(bArr2, "destination");
        System.arraycopy(bArr, i9, bArr2, i8, i10 - i9);
        return bArr2;
    }

    /* JADX INFO: renamed from: g */
    public static int[] m10984g(int[] iArr, int[] iArr2, int i8, int i9, int i10) {
        AbstractC6232n.m31003e(iArr, "<this>");
        AbstractC6232n.m31003e(iArr2, "destination");
        System.arraycopy(iArr, i9, iArr2, i8, i10 - i9);
        return iArr2;
    }

    /* JADX INFO: renamed from: h */
    public static long[] m10985h(long[] jArr, long[] jArr2, int i8, int i9, int i10) {
        AbstractC6232n.m31003e(jArr, "<this>");
        AbstractC6232n.m31003e(jArr2, "destination");
        System.arraycopy(jArr, i9, jArr2, i8, i10 - i9);
        return jArr2;
    }

    /* JADX INFO: renamed from: i */
    public static Object[] m10986i(Object[] objArr, Object[] objArr2, int i8, int i9, int i10) {
        AbstractC6232n.m31003e(objArr, "<this>");
        AbstractC6232n.m31003e(objArr2, "destination");
        System.arraycopy(objArr, i9, objArr2, i8, i10 - i9);
        return objArr2;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ byte[] m10987j(byte[] bArr, byte[] bArr2, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i8 = 0;
        }
        if ((i11 & 4) != 0) {
            i9 = 0;
        }
        if ((i11 & 8) != 0) {
            i10 = bArr.length;
        }
        return m10983f(bArr, bArr2, i8, i9, i10);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ int[] m10988k(int[] iArr, int[] iArr2, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i8 = 0;
        }
        if ((i11 & 4) != 0) {
            i9 = 0;
        }
        if ((i11 & 8) != 0) {
            i10 = iArr.length;
        }
        return m10984g(iArr, iArr2, i8, i9, i10);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Object[] m10989l(Object[] objArr, Object[] objArr2, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i8 = 0;
        }
        if ((i11 & 4) != 0) {
            i9 = 0;
        }
        if ((i11 & 8) != 0) {
            i10 = objArr.length;
        }
        return m10986i(objArr, objArr2, i8, i9, i10);
    }

    /* JADX INFO: renamed from: m */
    public static byte[] m10990m(byte[] bArr, int i8, int i9) {
        AbstractC6232n.m31003e(bArr, "<this>");
        AbstractC2365k.m10980c(i9, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i8, i9);
        AbstractC6232n.m31002d(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: n */
    public static Object[] m10991n(Object[] objArr, int i8, int i9) {
        AbstractC6232n.m31003e(objArr, "<this>");
        AbstractC2365k.m10980c(i9, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i8, i9);
        AbstractC6232n.m31002d(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    /* JADX INFO: renamed from: o */
    public static void m10992o(byte[] bArr, byte b9, int i8, int i9) {
        AbstractC6232n.m31003e(bArr, "<this>");
        Arrays.fill(bArr, i8, i9, b9);
    }

    /* JADX INFO: renamed from: p */
    public static final void m10993p(long[] jArr, long j8, int i8, int i9) {
        AbstractC6232n.m31003e(jArr, "<this>");
        Arrays.fill(jArr, i8, i9, j8);
    }

    /* JADX INFO: renamed from: q */
    public static void m10994q(Object[] objArr, Object obj, int i8, int i9) {
        AbstractC6232n.m31003e(objArr, "<this>");
        Arrays.fill(objArr, i8, i9, obj);
    }

    /* JADX INFO: renamed from: r */
    public static final void m10995r(boolean[] zArr, boolean z8, int i8, int i9) {
        AbstractC6232n.m31003e(zArr, "<this>");
        Arrays.fill(zArr, i8, i9, z8);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m10996s(long[] jArr, long j8, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = jArr.length;
        }
        m10993p(jArr, j8, i8, i9);
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m10997t(Object[] objArr, Object obj, int i8, int i9, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = objArr.length;
        }
        m10994q(objArr, obj, i8, i9);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m10998u(boolean[] zArr, boolean z8, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = zArr.length;
        }
        m10995r(zArr, z8, i8, i9);
    }

    /* JADX INFO: renamed from: v */
    public static final void m10999v(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "<this>");
        if (objArr.length > 1) {
            Arrays.sort(objArr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m11000w(Object[] objArr, Comparator comparator) {
        AbstractC6232n.m31003e(objArr, "<this>");
        AbstractC6232n.m31003e(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }
}
