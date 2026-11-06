package p294f6;

import java.util.Map;
import p141P5.C1981h;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1978e;
import p141P5.EnumC1991r;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6099n extends AbstractC6103r {

    /* JADX INFO: renamed from: b */
    private static final int[] f27259b = {6, 8, 10, 12, 14};

    /* JADX INFO: renamed from: c */
    private static final int[] f27260c = {1, 1, 1, 1};

    /* JADX INFO: renamed from: d */
    private static final int[][] f27261d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* JADX INFO: renamed from: e */
    private static final int[][] f27262e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* JADX INFO: renamed from: a */
    private int f27263a = -1;

    /* JADX INFO: renamed from: h */
    private static int m30681h(int[] iArr) throws C1986m {
        int length = f27262e.length;
        float f9 = 0.38f;
        int i8 = 0;
        int i9 = -1;
        while (i8 < length) {
            float fM30689e = AbstractC6103r.m30689e(iArr, f27262e[i8], i8 <= 9 ? 0.5f : 0.75f);
            if (fM30689e < f9) {
                i9 = i8;
                f9 = fM30689e;
            } else if (fM30689e == f9) {
                i9 = -1;
            }
            i8++;
        }
        if (i9 >= 0) {
            return i9 % 10;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: i */
    private int[] m30682i(C2697a c2697a) {
        int[] iArrM30685l;
        c2697a.m12690t();
        try {
            int iM30686m = m30686m(c2697a);
            try {
                iArrM30685l = m30685l(c2697a, iM30686m, f27261d[0]);
            } catch (C1986m unused) {
                iArrM30685l = m30685l(c2697a, iM30686m, f27261d[1]);
            }
            m30687n(c2697a, iArrM30685l[0]);
            int i8 = iArrM30685l[0];
            iArrM30685l[0] = c2697a.m12687o() - iArrM30685l[1];
            iArrM30685l[1] = c2697a.m12687o() - i8;
            c2697a.m12690t();
            return iArrM30685l;
        } catch (Throwable th) {
            c2697a.m12690t();
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    private static void m30683j(C2697a c2697a, int i8, int i9, StringBuilder sb) throws C1986m {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i8 < i9) {
            AbstractC6103r.m30690f(c2697a, i8, iArr);
            for (int i10 = 0; i10 < 5; i10++) {
                int i11 = i10 * 2;
                iArr2[i10] = iArr[i11];
                iArr3[i10] = iArr[i11 + 1];
            }
            sb.append((char) (m30681h(iArr2) + 48));
            sb.append((char) (m30681h(iArr3) + 48));
            for (int i12 = 0; i12 < 10; i12++) {
                i8 += iArr[i12];
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private int[] m30684k(C2697a c2697a) throws C1986m {
        int[] iArrM30685l = m30685l(c2697a, m30686m(c2697a), f27260c);
        int i8 = iArrM30685l[1];
        int i9 = iArrM30685l[0];
        this.f27263a = (i8 - i9) / 4;
        m30687n(c2697a, i9);
        return iArrM30685l;
    }

    /* JADX INFO: renamed from: l */
    private static int[] m30685l(C2697a c2697a, int i8, int[] iArr) throws C1986m {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iM12687o = c2697a.m12687o();
        int i9 = i8;
        boolean z8 = false;
        int i10 = 0;
        while (i8 < iM12687o) {
            if (c2697a.m12683h(i8) != z8) {
                iArr2[i10] = iArr2[i10] + 1;
            } else {
                if (i10 != length - 1) {
                    i10++;
                } else {
                    if (AbstractC6103r.m30689e(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i9, i8};
                    }
                    i9 += iArr2[0] + iArr2[1];
                    int i11 = i10 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i11);
                    iArr2[i11] = 0;
                    iArr2[i10] = 0;
                    i10--;
                }
                iArr2[i10] = 1;
                z8 = !z8;
            }
            i8++;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: m */
    private static int m30686m(C2697a c2697a) throws C1986m {
        int iM12687o = c2697a.m12687o();
        int iM12685j = c2697a.m12685j(0);
        if (iM12685j != iM12687o) {
            return iM12685j;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: n */
    private void m30687n(C2697a c2697a, int i8) throws C1986m {
        int iMin = Math.min(this.f27263a * 10, i8);
        for (int i9 = i8 - 1; iMin > 0 && i9 >= 0 && !c2697a.m12683h(i9); i9--) {
            iMin--;
        }
        if (iMin != 0) {
            throw C1986m.m9436a();
        }
    }

    @Override // p294f6.AbstractC6103r
    /* JADX INFO: renamed from: c */
    public C1990q mo30644c(int i8, C2697a c2697a, Map map) throws C1986m, C1981h {
        boolean z8;
        int[] iArrM30684k = m30684k(c2697a);
        int[] iArrM30682i = m30682i(c2697a);
        StringBuilder sb = new StringBuilder(20);
        m30683j(c2697a, iArrM30684k[1], iArrM30682i[0], sb);
        String string = sb.toString();
        int[] iArr = map != null ? (int[]) map.get(EnumC1978e.ALLOWED_LENGTHS) : null;
        if (iArr == null) {
            iArr = f27259b;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i9 >= length2) {
                z8 = false;
                break;
            }
            int i11 = iArr[i9];
            if (length == i11) {
                z8 = true;
                break;
            }
            if (i11 > i10) {
                i10 = i11;
            }
            i9++;
        }
        if (!z8 && length > i10) {
            z8 = true;
        }
        if (!z8) {
            throw C1981h.m9421a();
        }
        float f9 = i8;
        C1990q c1990q = new C1990q(string, null, new C1992s[]{new C1992s(iArrM30684k[1], f9), new C1992s(iArrM30682i[0], f9)}, EnumC1974a.ITF);
        c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]I0");
        return c1990q;
    }
}
