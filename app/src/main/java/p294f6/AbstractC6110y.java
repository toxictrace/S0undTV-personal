package p294f6;

import java.util.Arrays;
import java.util.Map;
import p141P5.AbstractC1989p;
import p141P5.C1977d;
import p141P5.C1981h;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1978e;
import p141P5.EnumC1991r;
import p141P5.InterfaceC1993t;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6110y extends AbstractC6103r {

    /* JADX INFO: renamed from: d */
    static final int[] f27282d = {1, 1, 1};

    /* JADX INFO: renamed from: e */
    static final int[] f27283e = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: f */
    static final int[] f27284f = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: g */
    static final int[][] f27285g;

    /* JADX INFO: renamed from: h */
    static final int[][] f27286h;

    /* JADX INFO: renamed from: a */
    private final StringBuilder f27287a = new StringBuilder(20);

    /* JADX INFO: renamed from: b */
    private final C6109x f27288b = new C6109x();

    /* JADX INFO: renamed from: c */
    private final C6098m f27289c = new C6098m();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f27285g = iArr;
        int[][] iArr2 = new int[20][];
        f27286h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i8 = 10; i8 < 20; i8++) {
            int[] iArr3 = f27285g[i8 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i9 = 0; i9 < iArr3.length; i9++) {
                iArr4[i9] = iArr3[(iArr3.length - i9) - 1];
            }
            f27286h[i8] = iArr4;
        }
    }

    protected AbstractC6110y() {
    }

    /* JADX INFO: renamed from: i */
    static boolean m30708i(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i8 = length - 1;
        return m30713r(charSequence.subSequence(0, i8)) == Character.digit(charSequence.charAt(i8), 10);
    }

    /* JADX INFO: renamed from: j */
    static int m30709j(C2697a c2697a, int[] iArr, int i8, int[][] iArr2) throws C1986m {
        AbstractC6103r.m30690f(c2697a, i8, iArr);
        int length = iArr2.length;
        float f9 = 0.48f;
        int i9 = -1;
        for (int i10 = 0; i10 < length; i10++) {
            float fM30689e = AbstractC6103r.m30689e(iArr, iArr2[i10], 0.7f);
            if (fM30689e < f9) {
                i9 = i10;
                f9 = fM30689e;
            }
        }
        if (i9 >= 0) {
            return i9;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: n */
    static int[] m30710n(C2697a c2697a, int i8, boolean z8, int[] iArr) {
        return m30711o(c2697a, i8, z8, iArr, new int[iArr.length]);
    }

    /* JADX INFO: renamed from: o */
    private static int[] m30711o(C2697a c2697a, int i8, boolean z8, int[] iArr, int[] iArr2) throws C1986m {
        int iM12687o = c2697a.m12687o();
        int iM12686l = z8 ? c2697a.m12686l(i8) : c2697a.m12685j(i8);
        int length = iArr.length;
        boolean z9 = z8;
        int i9 = 0;
        int i10 = iM12686l;
        while (iM12686l < iM12687o) {
            if (c2697a.m12683h(iM12686l) != z9) {
                iArr2[i9] = iArr2[i9] + 1;
            } else {
                if (i9 != length - 1) {
                    i9++;
                } else {
                    if (AbstractC6103r.m30689e(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i10, iM12686l};
                    }
                    i10 += iArr2[0] + iArr2[1];
                    int i11 = i9 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i11);
                    iArr2[i11] = 0;
                    iArr2[i9] = 0;
                    i9--;
                }
                iArr2[i9] = 1;
                z9 = !z9;
            }
            iM12686l++;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: p */
    static int[] m30712p(C2697a c2697a) throws C1986m {
        int[] iArr = new int[f27282d.length];
        int[] iArrM30711o = null;
        boolean zM12689q = false;
        int i8 = 0;
        while (!zM12689q) {
            int[] iArr2 = f27282d;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrM30711o = m30711o(c2697a, i8, false, iArr2, iArr);
            int i9 = iArrM30711o[0];
            int i10 = iArrM30711o[1];
            int i11 = i9 - (i10 - i9);
            if (i11 >= 0) {
                zM12689q = c2697a.m12689q(i11, i9, false);
            }
            i8 = i10;
        }
        return iArrM30711o;
    }

    /* JADX INFO: renamed from: r */
    static int m30713r(CharSequence charSequence) throws C1981h {
        int length = charSequence.length();
        int i8 = 0;
        for (int i9 = length - 1; i9 >= 0; i9 -= 2) {
            int iCharAt = charSequence.charAt(i9) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw C1981h.m9421a();
            }
            i8 += iCharAt;
        }
        int i10 = i8 * 3;
        for (int i11 = length - 2; i11 >= 0; i11 -= 2) {
            int iCharAt2 = charSequence.charAt(i11) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw C1981h.m9421a();
            }
            i10 += iCharAt2;
        }
        return (1000 - i10) % 10;
    }

    @Override // p294f6.AbstractC6103r
    /* JADX INFO: renamed from: c */
    public C1990q mo30644c(int i8, C2697a c2697a, Map map) {
        return mo30697m(i8, c2697a, m30712p(c2697a), map);
    }

    /* JADX INFO: renamed from: h */
    boolean mo30632h(String str) {
        return m30708i(str);
    }

    /* JADX INFO: renamed from: k */
    int[] mo30633k(C2697a c2697a, int i8) {
        return m30710n(c2697a, i8, false, f27282d);
    }

    /* JADX INFO: renamed from: l */
    protected abstract int mo30634l(C2697a c2697a, int[] iArr, StringBuilder sb);

    /* JADX INFO: renamed from: m */
    public C1990q mo30697m(int i8, C2697a c2697a, int[] iArr, Map map) throws C1986m, C1981h, C1977d {
        int length;
        String strM30680c;
        InterfaceC1993t interfaceC1993t = map == null ? null : (InterfaceC1993t) map.get(EnumC1978e.NEED_RESULT_POINT_CALLBACK);
        if (interfaceC1993t != null) {
            interfaceC1993t.mo9452a(new C1992s((iArr[0] + iArr[1]) / 2.0f, i8));
        }
        StringBuilder sb = this.f27287a;
        sb.setLength(0);
        int iMo30634l = mo30634l(c2697a, iArr, sb);
        if (interfaceC1993t != null) {
            interfaceC1993t.mo9452a(new C1992s(iMo30634l, i8));
        }
        int[] iArrMo30633k = mo30633k(c2697a, iMo30634l);
        if (interfaceC1993t != null) {
            interfaceC1993t.mo9452a(new C1992s((iArrMo30633k[0] + iArrMo30633k[1]) / 2.0f, i8));
        }
        int i9 = iArrMo30633k[1];
        int i10 = (i9 - iArrMo30633k[0]) + i9;
        if (i10 >= c2697a.m12687o() || !c2697a.m12689q(i9, i10, false)) {
            throw C1986m.m9436a();
        }
        String string = sb.toString();
        if (string.length() < 8) {
            throw C1981h.m9421a();
        }
        if (!mo30632h(string)) {
            throw C1977d.m9417a();
        }
        float f9 = (iArr[1] + iArr[0]) / 2.0f;
        float f10 = (iArrMo30633k[1] + iArrMo30633k[0]) / 2.0f;
        EnumC1974a enumC1974aMo30635q = mo30635q();
        float f11 = i8;
        C1990q c1990q = new C1990q(string, null, new C1992s[]{new C1992s(f9, f11), new C1992s(f10, f11)}, enumC1974aMo30635q);
        try {
            C1990q c1990qM30707a = this.f27288b.m30707a(i8, c2697a, iArrMo30633k[1]);
            c1990q.m9445h(EnumC1991r.UPC_EAN_EXTENSION, c1990qM30707a.m9443f());
            c1990q.m9444g(c1990qM30707a.m9441d());
            c1990q.m9438a(c1990qM30707a.m9442e());
            length = c1990qM30707a.m9443f().length();
        } catch (AbstractC1989p unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(EnumC1978e.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            int length2 = iArr2.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length2) {
                    throw C1986m.m9436a();
                }
                if (length == iArr2[i11]) {
                    break;
                }
                i11++;
            }
        }
        if ((enumC1974aMo30635q == EnumC1974a.EAN_13 || enumC1974aMo30635q == EnumC1974a.UPC_A) && (strM30680c = this.f27289c.m30680c(string)) != null) {
            c1990q.m9445h(EnumC1991r.POSSIBLE_COUNTRY, strM30680c);
        }
        int i12 = enumC1974aMo30635q == EnumC1974a.EAN_8 ? 4 : 0;
        c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]E" + i12);
        return c1990q;
    }

    /* JADX INFO: renamed from: q */
    abstract EnumC1974a mo30635q();
}
