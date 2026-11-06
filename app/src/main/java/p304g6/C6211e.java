package p304g6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1978e;
import p141P5.EnumC1991r;
import p141P5.InterfaceC1993t;
import p204W5.C2697a;
import p213X5.AbstractC2867a;
import p294f6.AbstractC6103r;

/* JADX INFO: renamed from: g6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6211e extends AbstractC6207a {

    /* JADX INFO: renamed from: i */
    private static final int[] f27839i = {1, 10, 34, 70, 126};

    /* JADX INFO: renamed from: j */
    private static final int[] f27840j = {4, 20, 48, 81};

    /* JADX INFO: renamed from: k */
    private static final int[] f27841k = {0, 161, 961, 2015, 2715};

    /* JADX INFO: renamed from: l */
    private static final int[] f27842l = {0, 336, 1036, 1516};

    /* JADX INFO: renamed from: m */
    private static final int[] f27843m = {8, 6, 4, 3, 1};

    /* JADX INFO: renamed from: n */
    private static final int[] f27844n = {2, 4, 6, 8};

    /* JADX INFO: renamed from: o */
    private static final int[][] f27845o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* JADX INFO: renamed from: g */
    private final List f27846g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private final List f27847h = new ArrayList();

    /* JADX INFO: renamed from: r */
    private static void m30942r(Collection collection, C6210d c6210d) {
        if (c6210d == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C6210d c6210d2 = (C6210d) it.next();
            if (c6210d2.m30935b() == c6210d.m30935b()) {
                c6210d2.m30941e();
                return;
            }
        }
        collection.add(c6210d);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[PHI: r6 r7
      0x0025: PHI (r6v7 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:23:0x0041, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r7v11 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:23:0x0041, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x002a A[PHI: r6 r7
      0x002a: PHI (r6v5 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x002a: PHI (r7v5 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r6 r7
      0x002d: PHI (r6v4 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r7v4 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: s */
    private void m30943s(boolean z8, int i8) throws C1986m {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int iM13412d = AbstractC2867a.m13412d(m30932m());
        int iM13412d2 = AbstractC2867a.m13412d(m30930k());
        boolean z13 = true;
        if (z8) {
            if (iM13412d > 12) {
                z10 = true;
                z9 = false;
            } else if (iM13412d < 4) {
                z9 = true;
                z10 = false;
            } else {
                z9 = false;
                z10 = false;
            }
            if (iM13412d2 > 12) {
                z12 = true;
                z11 = false;
            } else if (iM13412d2 < 4) {
                z11 = true;
                z12 = false;
            } else {
                z11 = false;
                z12 = false;
            }
        } else {
            if (iM13412d > 11) {
                z10 = true;
                z9 = false;
            } else if (iM13412d < 5) {
                z9 = true;
                z10 = false;
            } else {
                z9 = false;
                z10 = false;
            }
            if (iM13412d2 > 10) {
                z12 = true;
                z11 = false;
            } else if (iM13412d2 < 4) {
                z11 = true;
                z12 = false;
            } else {
                z11 = false;
                z12 = false;
            }
        }
        int i9 = (iM13412d + iM13412d2) - i8;
        boolean z14 = (iM13412d & 1) == z8;
        boolean z15 = (iM13412d2 & 1) == 1;
        if (i9 != -1) {
            if (i9 != 0) {
                if (i9 != 1) {
                    throw C1986m.m9436a();
                }
                if (z14) {
                    if (z15) {
                        throw C1986m.m9436a();
                    }
                    z10 = true;
                } else {
                    if (!z15) {
                        throw C1986m.m9436a();
                    }
                    z12 = true;
                }
            } else if (z14) {
                if (!z15) {
                    throw C1986m.m9436a();
                }
                if (iM13412d < iM13412d2) {
                    z12 = true;
                } else {
                    z11 = true;
                    z10 = true;
                }
            } else if (z15) {
                throw C1986m.m9436a();
            }
            z13 = z9;
        } else if (z14) {
            if (z15) {
                throw C1986m.m9436a();
            }
        } else {
            if (!z15) {
                throw C1986m.m9436a();
            }
            z11 = true;
            z13 = z9;
        }
        if (z13) {
            if (z10) {
                throw C1986m.m9436a();
            }
            AbstractC6207a.m30925o(m30932m(), m30933n());
        }
        if (z10) {
            AbstractC6207a.m30924h(m30932m(), m30933n());
        }
        if (z11) {
            if (z12) {
                throw C1986m.m9436a();
            }
            AbstractC6207a.m30925o(m30930k(), m30933n());
        }
        if (z12) {
            AbstractC6207a.m30924h(m30930k(), m30931l());
        }
    }

    /* JADX INFO: renamed from: t */
    private static boolean m30944t(C6210d c6210d, C6210d c6210d2) {
        int iM30934a = (c6210d.m30934a() + (c6210d2.m30934a() * 16)) % 79;
        int iM30938c = (c6210d.m30940d().m30938c() * 9) + c6210d2.m30940d().m30938c();
        if (iM30938c > 72) {
            iM30938c--;
        }
        if (iM30938c > 8) {
            iM30938c--;
        }
        return iM30934a == iM30938c;
    }

    /* JADX INFO: renamed from: u */
    private static C1990q m30945u(C6210d c6210d, C6210d c6210d2) {
        String strValueOf = String.valueOf((((long) c6210d.m30935b()) * 4537077) + ((long) c6210d2.m30935b()));
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(strValueOf);
        int i8 = 0;
        for (int i9 = 0; i9 < 13; i9++) {
            int iCharAt = sb.charAt(i9) - '0';
            if ((i9 & 1) == 0) {
                iCharAt *= 3;
            }
            i8 += iCharAt;
        }
        int i10 = 10 - (i8 % 10);
        if (i10 == 10) {
            i10 = 0;
        }
        sb.append(i10);
        C1992s[] c1992sArrM30936a = c6210d.m30940d().m30936a();
        C1992s[] c1992sArrM30936a2 = c6210d2.m30940d().m30936a();
        C1990q c1990q = new C1990q(sb.toString(), null, new C1992s[]{c1992sArrM30936a[0], c1992sArrM30936a[1], c1992sArrM30936a2[0], c1992sArrM30936a2[1]}, EnumC1974a.RSS_14);
        c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]e0");
        return c1990q;
    }

    /* JADX INFO: renamed from: v */
    private C6208b m30946v(C2697a c2697a, C6209c c6209c, boolean z8) throws C1986m {
        int[] iArrM30928i = m30928i();
        Arrays.fill(iArrM30928i, 0);
        if (z8) {
            AbstractC6103r.m30691g(c2697a, c6209c.m30937b()[0], iArrM30928i);
        } else {
            AbstractC6103r.m30690f(c2697a, c6209c.m30937b()[1], iArrM30928i);
            int i8 = 0;
            for (int length = iArrM30928i.length - 1; i8 < length; length--) {
                int i9 = iArrM30928i[i8];
                iArrM30928i[i8] = iArrM30928i[length];
                iArrM30928i[length] = i9;
                i8++;
            }
        }
        int i10 = z8 ? 16 : 15;
        float fM13412d = AbstractC2867a.m13412d(iArrM30928i) / i10;
        int[] iArrM30932m = m30932m();
        int[] iArrM30930k = m30930k();
        float[] fArrM30933n = m30933n();
        float[] fArrM30931l = m30931l();
        for (int i11 = 0; i11 < iArrM30928i.length; i11++) {
            float f9 = iArrM30928i[i11] / fM13412d;
            int i12 = (int) (0.5f + f9);
            if (i12 < 1) {
                i12 = 1;
            } else if (i12 > 8) {
                i12 = 8;
            }
            int i13 = i11 / 2;
            if ((i11 & 1) == 0) {
                iArrM30932m[i13] = i12;
                fArrM30933n[i13] = f9 - i12;
            } else {
                iArrM30930k[i13] = i12;
                fArrM30931l[i13] = f9 - i12;
            }
        }
        m30943s(z8, i10);
        int i14 = 0;
        int i15 = 0;
        for (int length2 = iArrM30932m.length - 1; length2 >= 0; length2--) {
            int i16 = iArrM30932m[length2];
            i14 = (i14 * 9) + i16;
            i15 += i16;
        }
        int i17 = 0;
        int i18 = 0;
        for (int length3 = iArrM30930k.length - 1; length3 >= 0; length3--) {
            int i19 = iArrM30930k[length3];
            i17 = (i17 * 9) + i19;
            i18 += i19;
        }
        int i20 = i14 + (i17 * 3);
        if (!z8) {
            if ((i18 & 1) != 0 || i18 > 10 || i18 < 4) {
                throw C1986m.m9436a();
            }
            int i21 = (10 - i18) / 2;
            int i22 = f27844n[i21];
            return new C6208b((AbstractC6212f.m30951b(iArrM30930k, 9 - i22, false) * f27840j[i21]) + AbstractC6212f.m30951b(iArrM30932m, i22, true) + f27842l[i21], i20);
        }
        if ((i15 & 1) != 0 || i15 > 12 || i15 < 4) {
            throw C1986m.m9436a();
        }
        int i23 = (12 - i15) / 2;
        int i24 = f27843m[i23];
        return new C6208b((AbstractC6212f.m30951b(iArrM30932m, i24, false) * f27839i[i23]) + AbstractC6212f.m30951b(iArrM30930k, 9 - i24, true) + f27841k[i23], i20);
    }

    /* JADX INFO: renamed from: w */
    private C6210d m30947w(C2697a c2697a, boolean z8, int i8, Map map) {
        try {
            C6209c c6209cM30949y = m30949y(c2697a, i8, z8, m30948x(c2697a, z8));
            InterfaceC1993t interfaceC1993t = map == null ? null : (InterfaceC1993t) map.get(EnumC1978e.NEED_RESULT_POINT_CALLBACK);
            if (interfaceC1993t != null) {
                int[] iArrM30937b = c6209cM30949y.m30937b();
                float fM12687o = ((iArrM30937b[0] + iArrM30937b[1]) - 1) / 2.0f;
                if (z8) {
                    fM12687o = (c2697a.m12687o() - 1) - fM12687o;
                }
                interfaceC1993t.mo9452a(new C1992s(fM12687o, i8));
            }
            C6208b c6208bM30946v = m30946v(c2697a, c6209cM30949y, true);
            C6208b c6208bM30946v2 = m30946v(c2697a, c6209cM30949y, false);
            return new C6210d((c6208bM30946v.m30935b() * 1597) + c6208bM30946v2.m30935b(), c6208bM30946v.m30934a() + (c6208bM30946v2.m30934a() * 4), c6209cM30949y);
        } catch (C1986m unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: x */
    private int[] m30948x(C2697a c2697a, boolean z8) throws C1986m {
        int[] iArrM30929j = m30929j();
        iArrM30929j[0] = 0;
        iArrM30929j[1] = 0;
        iArrM30929j[2] = 0;
        iArrM30929j[3] = 0;
        int iM12687o = c2697a.m12687o();
        int i8 = 0;
        boolean z9 = false;
        while (i8 < iM12687o) {
            z9 = !c2697a.m12683h(i8);
            if (z8 == z9) {
                break;
            }
            i8++;
        }
        int i9 = 0;
        int i10 = i8;
        while (i8 < iM12687o) {
            if (c2697a.m12683h(i8) != z9) {
                iArrM30929j[i9] = iArrM30929j[i9] + 1;
            } else {
                if (i9 != 3) {
                    i9++;
                } else {
                    if (AbstractC6207a.m30926p(iArrM30929j)) {
                        return new int[]{i10, i8};
                    }
                    i10 += iArrM30929j[0] + iArrM30929j[1];
                    iArrM30929j[0] = iArrM30929j[2];
                    iArrM30929j[1] = iArrM30929j[3];
                    iArrM30929j[2] = 0;
                    iArrM30929j[3] = 0;
                    i9--;
                }
                iArrM30929j[i9] = 1;
                z9 = !z9;
            }
            i8++;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: y */
    private C6209c m30949y(C2697a c2697a, int i8, boolean z8, int[] iArr) throws C1986m {
        int i9;
        boolean zM12683h = c2697a.m12683h(iArr[0]);
        int i10 = iArr[0] - 1;
        while (i10 >= 0 && zM12683h != c2697a.m12683h(i10)) {
            i10--;
        }
        int i11 = i10 + 1;
        int i12 = iArr[0] - i11;
        int[] iArrM30929j = m30929j();
        System.arraycopy(iArrM30929j, 0, iArrM30929j, 1, iArrM30929j.length - 1);
        iArrM30929j[0] = i12;
        int iM30927q = AbstractC6207a.m30927q(iArrM30929j, f27845o);
        int iM12687o = iArr[1];
        if (z8) {
            int iM12687o2 = (c2697a.m12687o() - 1) - i11;
            iM12687o = (c2697a.m12687o() - 1) - iM12687o;
            i9 = iM12687o2;
        } else {
            i9 = i11;
        }
        return new C6209c(iM30927q, new int[]{i11, iArr[1]}, i9, iM12687o, i8);
    }

    @Override // p294f6.AbstractC6103r
    /* JADX INFO: renamed from: c */
    public C1990q mo30644c(int i8, C2697a c2697a, Map map) throws C1986m {
        m30942r(this.f27846g, m30947w(c2697a, false, i8, map));
        c2697a.m12690t();
        m30942r(this.f27847h, m30947w(c2697a, true, i8, map));
        c2697a.m12690t();
        for (C6210d c6210d : this.f27846g) {
            if (c6210d.m30939c() > 1) {
                for (C6210d c6210d2 : this.f27847h) {
                    if (c6210d2.m30939c() > 1 && m30944t(c6210d, c6210d2)) {
                        return m30945u(c6210d, c6210d2);
                    }
                }
            }
        }
        throw C1986m.m9436a();
    }

    @Override // p294f6.AbstractC6103r, p141P5.InterfaceC1988o
    public void reset() {
        this.f27846g.clear();
        this.f27847h.clear();
    }
}
