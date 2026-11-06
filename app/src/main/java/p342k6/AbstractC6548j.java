package p342k6;

import java.lang.reflect.Array;
import java.util.ArrayList;
import p141P5.C1977d;
import p141P5.C1981h;
import p141P5.C1986m;
import p141P5.C1992s;
import p204W5.C2698b;
import p204W5.C2701e;
import p213X5.AbstractC2867a;
import p333j6.AbstractC6496a;
import p351l6.C6578a;

/* JADX INFO: renamed from: k6.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6548j {

    /* JADX INFO: renamed from: a */
    private static final C6578a f28845a = new C6578a();

    /* JADX INFO: renamed from: a */
    private static C6541c m31994a(C6546h c6546h) {
        int[] iArrM31987j;
        if (c6546h == null || (iArrM31987j = c6546h.m31987j()) == null) {
            return null;
        }
        int iM32009p = m32009p(iArrM31987j);
        int i8 = 0;
        int i9 = 0;
        for (int i10 : iArrM31987j) {
            i9 += iM32009p - i10;
            if (i10 > 0) {
                break;
            }
        }
        C6542d[] c6542dArrM31979d = c6546h.m31979d();
        for (int i11 = 0; i9 > 0 && c6542dArrM31979d[i11] == null; i11++) {
            i9--;
        }
        for (int length = iArrM31987j.length - 1; length >= 0; length--) {
            int i12 = iArrM31987j[length];
            i8 += iM32009p - i12;
            if (i12 > 0) {
                break;
            }
        }
        for (int length2 = c6542dArrM31979d.length - 1; i8 > 0 && c6542dArrM31979d[length2] == null; length2--) {
            i8--;
        }
        return c6546h.m31976a().m31932a(i9, i8, c6546h.m31988k());
    }

    /* JADX INFO: renamed from: b */
    private static void m31995b(C6544f c6544f, C6540b[][] c6540bArr) throws C1986m {
        C6540b c6540b = c6540bArr[0][1];
        int[] iArrM31929a = c6540b.m31929a();
        int iM31968j = (c6544f.m31968j() * c6544f.m31970l()) - m32011r(c6544f.m31969k());
        if (iArrM31929a.length == 0) {
            if (iM31968j < 1 || iM31968j > 928) {
                throw C1986m.m9436a();
            }
            c6540b.m31930b(iM31968j);
            return;
        }
        if (iArrM31929a[0] == iM31968j || iM31968j < 1 || iM31968j > 928) {
            return;
        }
        c6540b.m31930b(iM31968j);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0011  */
    /* JADX WARN: Code duplicated, block: B:14:0x0017  */
    /* JADX WARN: Code duplicated, block: B:17:0x0020 A[LOOP:1: B:8:0x000a->B:17:0x0020, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x001f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0022 A[EDGE_INSN: B:24:0x0022->B:18:0x0022 BREAK  A[LOOP:1: B:8:0x000a->B:17:0x0020], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    private static int m31996c(C2698b c2698b, int i8, int i9, boolean z8, int i10, int i11) {
        int i12 = z8 ? -1 : 1;
        int i13 = i10;
        for (int i14 = 0; i14 < 2; i14++) {
            while (true) {
                if (!z8) {
                    if (i13 >= i9) {
                        break;
                    }
                    if (z8 == c2698b.m12700g(i13, i11)) {
                        break;
                        break;
                    }
                    if (Math.abs(i10 - i13) > 2) {
                        return i10;
                    }
                    i13 += i12;
                } else {
                    if (i13 < i8) {
                        break;
                    }
                    if (z8 == c2698b.m12700g(i13, i11)) {
                        break;
                    }
                    if (Math.abs(i10 - i13) > 2) {
                        return i10;
                    }
                    i13 += i12;
                }
            }
            i12 = -i12;
            z8 = !z8;
        }
        return i13;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m31997d(int i8, int i9, int i10) {
        return i9 + (-2) <= i8 && i8 <= i10 + 2;
    }

    /* JADX INFO: renamed from: e */
    private static int m31998e(int[] iArr, int[] iArr2, int i8) throws C1977d {
        if ((iArr2 == null || iArr2.length <= (i8 / 2) + 3) && i8 >= 0 && i8 <= 512) {
            return f28845a.m32057a(iArr, i8, iArr2);
        }
        throw C1977d.m9417a();
    }

    /* JADX INFO: renamed from: f */
    private static C6540b[][] m31999f(C6544f c6544f) {
        int iM31943c;
        C6540b[][] c6540bArr = (C6540b[][]) Array.newInstance((Class<?>) C6540b.class, c6544f.m31970l(), c6544f.m31968j() + 2);
        for (C6540b[] c6540bArr2 : c6540bArr) {
            int i8 = 0;
            while (true) {
                if (i8 < c6540bArr2.length) {
                    c6540bArr2[i8] = new C6540b();
                    i8++;
                }
            }
        }
        int i9 = 0;
        for (C6545g c6545g : c6544f.m31973o()) {
            if (c6545g != null) {
                for (C6542d c6542d : c6545g.m31979d()) {
                    if (c6542d != null && (iM31943c = c6542d.m31943c()) >= 0 && iM31943c < c6540bArr.length) {
                        c6540bArr[iM31943c][i9].m31930b(c6542d.m31945e());
                    }
                }
            }
            i9++;
        }
        return c6540bArr;
    }

    /* JADX INFO: renamed from: g */
    private static C2701e m32000g(C6544f c6544f) throws C1986m {
        C6540b[][] c6540bArrM31999f = m31999f(c6544f);
        m31995b(c6544f, c6540bArrM31999f);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[c6544f.m31970l() * c6544f.m31968j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i8 = 0; i8 < c6544f.m31970l(); i8++) {
            int i9 = 0;
            while (i9 < c6544f.m31968j()) {
                int i10 = i9 + 1;
                int[] iArrM31929a = c6540bArrM31999f[i8][i10].m31929a();
                int iM31968j = (c6544f.m31968j() * i8) + i9;
                if (iArrM31929a.length == 0) {
                    arrayList.add(Integer.valueOf(iM31968j));
                } else if (iArrM31929a.length == 1) {
                    iArr[iM31968j] = iArrM31929a[0];
                } else {
                    arrayList3.add(Integer.valueOf(iM31968j));
                    arrayList2.add(iArrM31929a);
                }
                i9 = i10;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i11 = 0; i11 < size; i11++) {
            iArr2[i11] = (int[]) arrayList2.get(i11);
        }
        return m32001h(c6544f.m31969k(), iArr, AbstractC6496a.m31817b(arrayList), AbstractC6496a.m31817b(arrayList3), iArr2);
    }

    /* JADX INFO: renamed from: h */
    private static C2701e m32001h(int i8, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws C1977d {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i9 = 100;
        while (true) {
            int i10 = i9 - 1;
            if (i9 <= 0) {
                throw C1977d.m9417a();
            }
            for (int i11 = 0; i11 < length; i11++) {
                iArr[iArr3[i11]] = iArr4[i11][iArr5[i11]];
            }
            try {
                return m32003j(iArr, i8, iArr2);
            } catch (C1977d unused) {
                if (length == 0) {
                    throw C1977d.m9417a();
                }
                for (int i12 = 0; i12 < length; i12++) {
                    int i13 = iArr5[i12];
                    if (i13 < iArr4[i12].length - 1) {
                        iArr5[i12] = i13 + 1;
                        break;
                    }
                    iArr5[i12] = 0;
                    if (i12 == length - 1) {
                        throw C1977d.m9417a();
                    }
                }
                i9 = i10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1 A[SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public static C2701e m32002i(C2698b c2698b, C1992s c1992s, C1992s c1992s2, C1992s c1992s3, C1992s c1992s4, int i8, int i9) {
        C6545g c6546h;
        C6545g c6545g;
        int i10;
        int i11;
        C6542d c6542dM32004k;
        C6546h c6546h2 = null;
        boolean z8 = true;
        C6541c c6541c = new C6541c(c2698b, c1992s, c1992s2, c1992s3, c1992s4);
        C6546h c6546hM32012s = null;
        boolean z9 = true;
        while (true) {
            C6546h c6546hM32012s2 = c1992s != null ? m32012s(c2698b, c6541c, c1992s, true, i8, i9) : c6546h2;
            if (c1992s3 != null) {
                c6546hM32012s = m32012s(c2698b, c6541c, c1992s3, false, i8, i9);
            }
            C6541c c6541c2 = c6541c;
            C6544f c6544fM32015v = m32015v(c6546hM32012s2, c6546hM32012s);
            if (c6544fM32015v == null) {
                throw C1986m.m9436a();
            }
            c6541c = c6544fM32015v.m31971m();
            if (!z9 || c6541c == null || (c6541c.m31938g() >= c6541c2.m31938g() && c6541c.m31936e() <= c6541c2.m31936e())) {
                c6544fM32015v.m31974p(c6541c2);
                int iM31968j = c6544fM32015v.m31968j() + 1;
                c6544fM32015v.m31975q(0, c6546hM32012s2);
                c6544fM32015v.m31975q(iM31968j, c6546hM32012s);
                boolean z10 = c6546hM32012s2 != null;
                int i12 = i8;
                int i13 = i9;
                int i14 = 1;
                while (i14 <= iM31968j) {
                    int i15 = z10 ? i14 : iM31968j - i14;
                    if (c6544fM32015v.m31972n(i15) == null) {
                        if (i15 == 0 || i15 == iM31968j) {
                            c6546h = new C6546h(c6541c2, i15 == 0 ? z8 : false);
                        } else {
                            c6546h = new C6545g(c6541c2);
                        }
                        c6544fM32015v.m31975q(i15, c6546h);
                        int i16 = -1;
                        int iMin = i12;
                        int iMax = i13;
                        int iM31938g = c6541c2.m31938g();
                        int i17 = -1;
                        while (iM31938g <= c6541c2.m31936e()) {
                            int iM32013t = m32013t(c6544fM32015v, i15, iM31938g, z10);
                            if (iM32013t >= 0 && iM32013t <= c6541c2.m31935d()) {
                                c6545g = c6546h;
                                i10 = i16;
                                i11 = iM32013t;
                                c6542dM32004k = m32004k(c2698b, c6541c2.m31937f(), c6541c2.m31935d(), z10, i11, iM31938g, iMin, iMax);
                                if (c6542dM32004k != null) {
                                    c6545g.m31981f(iM31938g, c6542dM32004k);
                                    iMin = Math.min(iMin, c6542dM32004k.m31946f());
                                    iMax = Math.max(iMax, c6542dM32004k.m31946f());
                                    i17 = i11;
                                }
                            } else if (i17 == i16) {
                                c6545g = c6546h;
                                i10 = i16;
                            } else {
                                iM32013t = i17;
                                c6545g = c6546h;
                                i10 = i16;
                                i11 = iM32013t;
                                c6542dM32004k = m32004k(c2698b, c6541c2.m31937f(), c6541c2.m31935d(), z10, i11, iM31938g, iMin, iMax);
                                if (c6542dM32004k != null) {
                                    c6545g.m31981f(iM31938g, c6542dM32004k);
                                    iMin = Math.min(iMin, c6542dM32004k.m31946f());
                                    iMax = Math.max(iMax, c6542dM32004k.m31946f());
                                    i17 = i11;
                                }
                            }
                            iM31938g++;
                            c6546h = c6545g;
                            i16 = i10;
                        }
                        i12 = iMin;
                        i13 = iMax;
                    }
                    i14++;
                    z8 = true;
                }
                return m32000g(c6544fM32015v);
            }
            c6546h2 = c6546hM32012s2;
            z9 = false;
        }
    }

    /* JADX INFO: renamed from: j */
    private static C2701e m32003j(int[] iArr, int i8, int[] iArr2) throws C1981h, C1977d {
        if (iArr.length == 0) {
            throw C1981h.m9421a();
        }
        int i9 = 1 << (i8 + 1);
        int iM31998e = m31998e(iArr, iArr2, i9);
        m32016w(iArr, i9);
        C2701e c2701eM31952b = AbstractC6543e.m31952b(iArr, String.valueOf(i8));
        c2701eM31952b.m12737n(Integer.valueOf(iM31998e));
        c2701eM31952b.m12736m(Integer.valueOf(iArr2.length));
        return c2701eM31952b;
    }

    /* JADX INFO: renamed from: k */
    private static C6542d m32004k(C2698b c2698b, int i8, int i9, boolean z8, int i10, int i11, int i12, int i13) {
        int i14;
        int iM31992d;
        int iM31816a;
        int iM31996c = m31996c(c2698b, i8, i9, z8, i10, i11);
        int[] iArrM32010q = m32010q(c2698b, i8, i9, z8, iM31996c, i11);
        if (iArrM32010q == null) {
            return null;
        }
        int iM13412d = AbstractC2867a.m13412d(iArrM32010q);
        if (z8) {
            i14 = iM31996c + iM13412d;
        } else {
            for (int i15 = 0; i15 < iArrM32010q.length / 2; i15++) {
                int i16 = iArrM32010q[i15];
                iArrM32010q[i15] = iArrM32010q[(iArrM32010q.length - 1) - i15];
                iArrM32010q[(iArrM32010q.length - 1) - i15] = i16;
            }
            iM31996c -= iM13412d;
            i14 = iM31996c;
        }
        if (m31997d(iM13412d, i12, i13) && (iM31816a = AbstractC6496a.m31816a((iM31992d = AbstractC6547i.m31992d(iArrM32010q)))) != -1) {
            return new C6542d(iM31996c, i14, m32007n(iM31992d), iM31816a);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private static C6539a m32005l(C6546h c6546h, C6546h c6546h2) {
        C6539a c6539aM31986i;
        C6539a c6539aM31986i2;
        if (c6546h == null || (c6539aM31986i = c6546h.m31986i()) == null) {
            if (c6546h2 == null) {
                return null;
            }
            return c6546h2.m31986i();
        }
        if (c6546h2 == null || (c6539aM31986i2 = c6546h2.m31986i()) == null || c6539aM31986i.m31924a() == c6539aM31986i2.m31924a() || c6539aM31986i.m31925b() == c6539aM31986i2.m31925b() || c6539aM31986i.m31926c() == c6539aM31986i2.m31926c()) {
            return c6539aM31986i;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    private static int[] m32006m(int i8) {
        int[] iArr = new int[8];
        int i9 = 0;
        int i10 = 7;
        while (true) {
            int i11 = i8 & 1;
            if (i11 != i9) {
                i10--;
                if (i10 < 0) {
                    return iArr;
                }
                i9 = i11;
            }
            iArr[i10] = iArr[i10] + 1;
            i8 >>= 1;
        }
    }

    /* JADX INFO: renamed from: n */
    private static int m32007n(int i8) {
        return m32008o(m32006m(i8));
    }

    /* JADX INFO: renamed from: o */
    private static int m32008o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    /* JADX INFO: renamed from: p */
    private static int m32009p(int[] iArr) {
        int iMax = -1;
        for (int i8 : iArr) {
            iMax = Math.max(iMax, i8);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    /* JADX WARN: Code duplicated, block: B:28:0x0027 A[EDGE_INSN: B:28:0x0027->B:16:0x0027 BREAK  A[LOOP:0: B:7:0x000c->B:31:0x000c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x001b A[SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    private static int[] m32010q(C2698b c2698b, int i8, int i9, boolean z8, int i10, int i11) {
        int[] iArr = new int[8];
        int i12 = z8 ? 1 : -1;
        int i13 = 0;
        boolean z9 = z8;
        while (true) {
            if (!z8) {
                if (i10 < i8) {
                    break;
                }
                if (i13 < 8) {
                    break;
                    break;
                }
                if (c2698b.m12700g(i10, i11) == z9) {
                    iArr[i13] = iArr[i13] + 1;
                    i10 += i12;
                } else {
                    i13++;
                    z9 = !z9;
                }
            } else {
                if (i10 >= i9) {
                    break;
                }
                if (i13 < 8) {
                    break;
                }
                if (c2698b.m12700g(i10, i11) == z9) {
                    iArr[i13] = iArr[i13] + 1;
                    i10 += i12;
                } else {
                    i13++;
                    z9 = !z9;
                }
            }
        }
        if (i13 != 8) {
            if (z8) {
                i8 = i9;
            }
            if (i10 != i8 || i13 != 7) {
                return null;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: r */
    private static int m32011r(int i8) {
        return 2 << i8;
    }

    /* JADX INFO: renamed from: s */
    private static C6546h m32012s(C2698b c2698b, C6541c c6541c, C1992s c1992s, boolean z8, int i8, int i9) {
        C6546h c6546h = new C6546h(c6541c, z8);
        int i10 = 0;
        while (i10 < 2) {
            int i11 = i10 == 0 ? 1 : -1;
            int iM9450c = (int) c1992s.m9450c();
            for (int iM9451d = (int) c1992s.m9451d(); iM9451d <= c6541c.m31936e() && iM9451d >= c6541c.m31938g(); iM9451d += i11) {
                C6542d c6542dM32004k = m32004k(c2698b, 0, c2698b.m12706p(), z8, iM9450c, iM9451d, i8, i9);
                if (c6542dM32004k != null) {
                    c6546h.m31981f(iM9451d, c6542dM32004k);
                    iM9450c = z8 ? c6542dM32004k.m31944d() : c6542dM32004k.m31942b();
                }
            }
            i10++;
        }
        return c6546h;
    }

    /* JADX INFO: renamed from: t */
    private static int m32013t(C6544f c6544f, int i8, int i9, boolean z8) {
        int i10 = z8 ? 1 : -1;
        int i11 = i8 - i10;
        C6542d c6542dM31977b = m32014u(c6544f, i11) ? c6544f.m31972n(i11).m31977b(i9) : null;
        if (c6542dM31977b != null) {
            return z8 ? c6542dM31977b.m31942b() : c6542dM31977b.m31944d();
        }
        C6542d c6542dM31978c = c6544f.m31972n(i8).m31978c(i9);
        if (c6542dM31978c != null) {
            return z8 ? c6542dM31978c.m31944d() : c6542dM31978c.m31942b();
        }
        if (m32014u(c6544f, i11)) {
            c6542dM31978c = c6544f.m31972n(i11).m31978c(i9);
        }
        if (c6542dM31978c != null) {
            return z8 ? c6542dM31978c.m31942b() : c6542dM31978c.m31944d();
        }
        int i12 = 0;
        while (true) {
            i8 -= i10;
            if (!m32014u(c6544f, i8)) {
                C6541c c6541cM31971m = c6544f.m31971m();
                return z8 ? c6541cM31971m.m31937f() : c6541cM31971m.m31935d();
            }
            for (C6542d c6542d : c6544f.m31972n(i8).m31979d()) {
                if (c6542d != null) {
                    return (z8 ? c6542d.m31942b() : c6542d.m31944d()) + (i10 * i12 * (c6542d.m31942b() - c6542d.m31944d()));
                }
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: u */
    private static boolean m32014u(C6544f c6544f, int i8) {
        return i8 >= 0 && i8 <= c6544f.m31968j() + 1;
    }

    /* JADX INFO: renamed from: v */
    private static C6544f m32015v(C6546h c6546h, C6546h c6546h2) {
        C6539a c6539aM32005l;
        if ((c6546h == null && c6546h2 == null) || (c6539aM32005l = m32005l(c6546h, c6546h2)) == null) {
            return null;
        }
        return new C6544f(c6539aM32005l, C6541c.m31931j(m31994a(c6546h), m31994a(c6546h2)));
    }

    /* JADX INFO: renamed from: w */
    private static void m32016w(int[] iArr, int i8) throws C1981h {
        if (iArr.length < 4) {
            throw C1981h.m9421a();
        }
        int i9 = iArr[0];
        if (i9 > iArr.length) {
            throw C1981h.m9421a();
        }
        if (i9 == 0) {
            if (i8 >= iArr.length) {
                throw C1981h.m9421a();
            }
            iArr[0] = iArr.length - i8;
        }
    }
}
