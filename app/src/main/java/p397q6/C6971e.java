package p397q6;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p141P5.C1986m;
import p141P5.C1992s;
import p141P5.EnumC1978e;
import p141P5.InterfaceC1993t;
import p204W5.C2698b;

/* JADX INFO: renamed from: q6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6971e {

    /* JADX INFO: renamed from: f */
    private static final b f30646f = new b();

    /* JADX INFO: renamed from: a */
    private final C2698b f30647a;

    /* JADX INFO: renamed from: c */
    private boolean f30649c;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1993t f30651e;

    /* JADX INFO: renamed from: b */
    private final List f30648b = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final int[] f30650d = new int[5];

    /* JADX INFO: renamed from: q6.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements Comparator, Serializable {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C6970d c6970d, C6970d c6970d2) {
            return Float.compare(c6970d.m33019i(), c6970d2.m33019i());
        }
    }

    public C6971e(C2698b c2698b, InterfaceC1993t interfaceC1993t) {
        this.f30647a = c2698b;
        this.f30651e = interfaceC1993t;
    }

    /* JADX INFO: renamed from: a */
    private static float m33020a(int[] iArr, int i8) {
        return ((i8 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    /* JADX INFO: renamed from: b */
    private boolean m33021b(int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int[] iArrM33029k = m33029k();
        int i13 = 0;
        while (i8 >= i13 && i9 >= i13 && this.f30647a.m12700g(i9 - i13, i8 - i13)) {
            iArrM33029k[2] = iArrM33029k[2] + 1;
            i13++;
        }
        if (iArrM33029k[2] == 0) {
            return false;
        }
        while (i8 >= i13 && i9 >= i13 && !this.f30647a.m12700g(i9 - i13, i8 - i13)) {
            iArrM33029k[1] = iArrM33029k[1] + 1;
            i13++;
        }
        if (iArrM33029k[1] == 0) {
            return false;
        }
        while (i8 >= i13 && i9 >= i13 && this.f30647a.m12700g(i9 - i13, i8 - i13)) {
            iArrM33029k[0] = iArrM33029k[0] + 1;
            i13++;
        }
        if (iArrM33029k[0] == 0) {
            return false;
        }
        int iM12703j = this.f30647a.m12703j();
        int iM12706p = this.f30647a.m12706p();
        int i14 = 1;
        while (true) {
            int i15 = i8 + i14;
            if (i15 >= iM12703j || (i12 = i9 + i14) >= iM12706p || !this.f30647a.m12700g(i12, i15)) {
                break;
            }
            iArrM33029k[2] = iArrM33029k[2] + 1;
            i14++;
        }
        while (true) {
            int i16 = i8 + i14;
            if (i16 >= iM12703j || (i11 = i9 + i14) >= iM12706p || this.f30647a.m12700g(i11, i16)) {
                break;
            }
            iArrM33029k[3] = iArrM33029k[3] + 1;
            i14++;
        }
        if (iArrM33029k[3] == 0) {
            return false;
        }
        while (true) {
            int i17 = i8 + i14;
            if (i17 >= iM12703j || (i10 = i9 + i14) >= iM12706p || !this.f30647a.m12700g(i10, i17)) {
                break;
            }
            iArrM33029k[4] = iArrM33029k[4] + 1;
            i14++;
        }
        if (iArrM33029k[4] == 0) {
            return false;
        }
        return m33028j(iArrM33029k);
    }

    /* JADX INFO: renamed from: c */
    private float m33022c(int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        C2698b c2698b = this.f30647a;
        int iM12706p = c2698b.m12706p();
        int[] iArrM33029k = m33029k();
        int i15 = i8;
        while (i15 >= 0 && c2698b.m12700g(i15, i9)) {
            iArrM33029k[2] = iArrM33029k[2] + 1;
            i15--;
        }
        if (i15 < 0) {
            return Float.NaN;
        }
        while (i15 >= 0 && !c2698b.m12700g(i15, i9)) {
            int i16 = iArrM33029k[1];
            if (i16 > i10) {
                break;
            }
            iArrM33029k[1] = i16 + 1;
            i15--;
        }
        if (i15 >= 0 && iArrM33029k[1] <= i10) {
            while (i15 >= 0 && c2698b.m12700g(i15, i9) && (i14 = iArrM33029k[0]) <= i10) {
                iArrM33029k[0] = i14 + 1;
                i15--;
            }
            if (iArrM33029k[0] > i10) {
                return Float.NaN;
            }
            int i17 = i8 + 1;
            while (i17 < iM12706p && c2698b.m12700g(i17, i9)) {
                iArrM33029k[2] = iArrM33029k[2] + 1;
                i17++;
            }
            if (i17 == iM12706p) {
                return Float.NaN;
            }
            while (i17 < iM12706p && !c2698b.m12700g(i17, i9) && (i13 = iArrM33029k[3]) < i10) {
                iArrM33029k[3] = i13 + 1;
                i17++;
            }
            if (i17 != iM12706p && iArrM33029k[3] < i10) {
                while (i17 < iM12706p && c2698b.m12700g(i17, i9) && (i12 = iArrM33029k[4]) < i10) {
                    iArrM33029k[4] = i12 + 1;
                    i17++;
                }
                int i18 = iArrM33029k[4];
                if (i18 < i10 && Math.abs(((((iArrM33029k[0] + iArrM33029k[1]) + iArrM33029k[2]) + iArrM33029k[3]) + i18) - i11) * 5 < i11 && m33027i(iArrM33029k)) {
                    return m33020a(iArrM33029k, i17);
                }
            }
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: d */
    private float m33023d(int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        C2698b c2698b = this.f30647a;
        int iM12703j = c2698b.m12703j();
        int[] iArrM33029k = m33029k();
        int i15 = i8;
        while (i15 >= 0 && c2698b.m12700g(i9, i15)) {
            iArrM33029k[2] = iArrM33029k[2] + 1;
            i15--;
        }
        if (i15 < 0) {
            return Float.NaN;
        }
        while (i15 >= 0 && !c2698b.m12700g(i9, i15)) {
            int i16 = iArrM33029k[1];
            if (i16 > i10) {
                break;
            }
            iArrM33029k[1] = i16 + 1;
            i15--;
        }
        if (i15 >= 0 && iArrM33029k[1] <= i10) {
            while (i15 >= 0 && c2698b.m12700g(i9, i15) && (i14 = iArrM33029k[0]) <= i10) {
                iArrM33029k[0] = i14 + 1;
                i15--;
            }
            if (iArrM33029k[0] > i10) {
                return Float.NaN;
            }
            int i17 = i8 + 1;
            while (i17 < iM12703j && c2698b.m12700g(i9, i17)) {
                iArrM33029k[2] = iArrM33029k[2] + 1;
                i17++;
            }
            if (i17 == iM12703j) {
                return Float.NaN;
            }
            while (i17 < iM12703j && !c2698b.m12700g(i9, i17) && (i13 = iArrM33029k[3]) < i10) {
                iArrM33029k[3] = i13 + 1;
                i17++;
            }
            if (i17 != iM12703j && iArrM33029k[3] < i10) {
                while (i17 < iM12703j && c2698b.m12700g(i9, i17) && (i12 = iArrM33029k[4]) < i10) {
                    iArrM33029k[4] = i12 + 1;
                    i17++;
                }
                int i18 = iArrM33029k[4];
                if (i18 < i10 && Math.abs(((((iArrM33029k[0] + iArrM33029k[1]) + iArrM33029k[2]) + iArrM33029k[3]) + i18) - i11) * 5 < i11 * 2 && m33027i(iArrM33029k)) {
                    return m33020a(iArrM33029k, i17);
                }
            }
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: e */
    protected static void m33024e(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    /* JADX INFO: renamed from: f */
    protected static void m33025f(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    /* JADX INFO: renamed from: h */
    private int m33026h() {
        if (this.f30648b.size() <= 1) {
            return 0;
        }
        C6970d c6970d = null;
        for (C6970d c6970d2 : this.f30648b) {
            if (c6970d2.m33018h() >= 2) {
                if (c6970d != null) {
                    this.f30649c = true;
                    return ((int) (Math.abs(c6970d.m9450c() - c6970d2.m9450c()) - Math.abs(c6970d.m9451d() - c6970d2.m9451d()))) / 2;
                }
                c6970d = c6970d2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    protected static boolean m33027i(int[] iArr) {
        int i8 = 0;
        for (int i9 = 0; i9 < 5; i9++) {
            int i10 = iArr[i9];
            if (i10 == 0) {
                return false;
            }
            i8 += i10;
        }
        if (i8 < 7) {
            return false;
        }
        float f9 = i8 / 7.0f;
        float f10 = f9 / 2.0f;
        return Math.abs(f9 - ((float) iArr[0])) < f10 && Math.abs(f9 - ((float) iArr[1])) < f10 && Math.abs((f9 * 3.0f) - ((float) iArr[2])) < 3.0f * f10 && Math.abs(f9 - ((float) iArr[3])) < f10 && Math.abs(f9 - ((float) iArr[4])) < f10;
    }

    /* JADX INFO: renamed from: j */
    protected static boolean m33028j(int[] iArr) {
        int i8 = 0;
        for (int i9 = 0; i9 < 5; i9++) {
            int i10 = iArr[i9];
            if (i10 == 0) {
                return false;
            }
            i8 += i10;
        }
        if (i8 < 7) {
            return false;
        }
        float f9 = i8 / 7.0f;
        float f10 = f9 / 1.333f;
        return Math.abs(f9 - ((float) iArr[0])) < f10 && Math.abs(f9 - ((float) iArr[1])) < f10 && Math.abs((f9 * 3.0f) - ((float) iArr[2])) < 3.0f * f10 && Math.abs(f9 - ((float) iArr[3])) < f10 && Math.abs(f9 - ((float) iArr[4])) < f10;
    }

    /* JADX INFO: renamed from: k */
    private int[] m33029k() {
        m33024e(this.f30650d);
        return this.f30650d;
    }

    /* JADX INFO: renamed from: m */
    private boolean m33030m() {
        int size = this.f30648b.size();
        float fAbs = 0.0f;
        int i8 = 0;
        float fM33019i = 0.0f;
        for (C6970d c6970d : this.f30648b) {
            if (c6970d.m33018h() >= 2) {
                i8++;
                fM33019i += c6970d.m33019i();
            }
        }
        if (i8 < 3) {
            return false;
        }
        float f9 = fM33019i / size;
        Iterator it = this.f30648b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(((C6970d) it.next()).m33019i() - f9);
        }
        return fAbs <= fM33019i * 0.05f;
    }

    /* JADX INFO: renamed from: n */
    private C6970d[] m33031n() throws C1986m {
        int i8;
        double d9;
        if (this.f30648b.size() < 3) {
            throw C1986m.m9436a();
        }
        Iterator it = this.f30648b.iterator();
        while (true) {
            i8 = 2;
            if (!it.hasNext()) {
                break;
            }
            if (((C6970d) it.next()).m33018h() < 2) {
                it.remove();
            }
        }
        Collections.sort(this.f30648b, f30646f);
        C6970d[] c6970dArr = new C6970d[3];
        double d10 = Double.MAX_VALUE;
        int i9 = 0;
        while (i9 < this.f30648b.size() - i8) {
            C6970d c6970d = (C6970d) this.f30648b.get(i9);
            float fM33019i = c6970d.m33019i();
            i9++;
            int i10 = i9;
            while (i10 < this.f30648b.size() - 1) {
                C6970d c6970d2 = (C6970d) this.f30648b.get(i10);
                double dM33032o = m33032o(c6970d, c6970d2);
                i10++;
                int i11 = i8;
                for (int i12 = i10; i12 < this.f30648b.size(); i12++) {
                    C6970d c6970d3 = (C6970d) this.f30648b.get(i12);
                    if (c6970d3.m33019i() <= 1.4f * fM33019i) {
                        double dM33032o2 = m33032o(c6970d2, c6970d3);
                        double dM33032o3 = m33032o(c6970d, c6970d3);
                        if (dM33032o < dM33032o2) {
                            if (dM33032o2 <= dM33032o3) {
                                dM33032o3 = dM33032o2;
                                dM33032o2 = dM33032o3;
                            } else if (dM33032o >= dM33032o3) {
                                d9 = dM33032o3;
                                dM33032o3 = dM33032o;
                            }
                            d9 = dM33032o;
                        } else {
                            if (dM33032o2 >= dM33032o3) {
                                d9 = dM33032o3;
                                dM33032o3 = dM33032o2;
                            } else if (dM33032o < dM33032o3) {
                                d9 = dM33032o2;
                                dM33032o2 = dM33032o3;
                                dM33032o3 = dM33032o;
                            } else {
                                d9 = dM33032o2;
                            }
                            dM33032o2 = dM33032o;
                        }
                        double dAbs = Math.abs(dM33032o2 - (dM33032o3 * 2.0d)) + Math.abs(dM33032o2 - (d9 * 2.0d));
                        if (dAbs < d10) {
                            c6970dArr[0] = c6970d;
                            c6970dArr[1] = c6970d2;
                            c6970dArr[i11] = c6970d3;
                            d10 = dAbs;
                        }
                    }
                }
                i8 = i11;
            }
        }
        if (d10 != Double.MAX_VALUE) {
            return c6970dArr;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: o */
    private static double m33032o(C6970d c6970d, C6970d c6970d2) {
        double dM9450c = c6970d.m9450c() - c6970d2.m9450c();
        double dM9451d = c6970d.m9451d() - c6970d2.m9451d();
        return (dM9450c * dM9450c) + (dM9451d * dM9451d);
    }

    /* JADX INFO: renamed from: g */
    final C6972f m33033g(Map map) throws C1986m {
        boolean z8 = map != null && map.containsKey(EnumC1978e.TRY_HARDER);
        int iM12703j = this.f30647a.m12703j();
        int iM12706p = this.f30647a.m12706p();
        int i8 = (iM12703j * 3) / 388;
        if (i8 < 3 || z8) {
            i8 = 3;
        }
        int[] iArr = new int[5];
        int i9 = i8 - 1;
        boolean zM33030m = false;
        while (i9 < iM12703j && !zM33030m) {
            m33024e(iArr);
            int i10 = 0;
            int i11 = 0;
            while (i10 < iM12706p) {
                if (this.f30647a.m12700g(i10, i9)) {
                    if ((i11 & 1) == 1) {
                        i11++;
                    }
                    iArr[i11] = iArr[i11] + 1;
                } else if ((i11 & 1) != 0) {
                    iArr[i11] = iArr[i11] + 1;
                } else if (i11 != 4) {
                    i11++;
                    iArr[i11] = iArr[i11] + 1;
                } else if (m33027i(iArr) && m33034l(iArr, i9, i10)) {
                    if (this.f30649c) {
                        zM33030m = m33030m();
                    } else {
                        int iM33026h = m33026h();
                        int i12 = iArr[2];
                        if (iM33026h > i12) {
                            i9 += (iM33026h - i12) - 2;
                            i10 = iM12706p - 1;
                        }
                    }
                    m33024e(iArr);
                    i8 = 2;
                    i11 = 0;
                } else {
                    m33025f(iArr);
                    i11 = 3;
                }
                i10++;
            }
            if (m33027i(iArr) && m33034l(iArr, i9, iM12706p)) {
                i8 = iArr[0];
                if (this.f30649c) {
                    zM33030m = m33030m();
                }
            }
            i9 += i8;
        }
        C6970d[] c6970dArrM33031n = m33031n();
        C1992s.m9449e(c6970dArrM33031n);
        return new C6972f(c6970dArrM33031n);
    }

    /* JADX INFO: renamed from: l */
    protected final boolean m33034l(int[] iArr, int i8, int i9) {
        int i10 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iM33020a = (int) m33020a(iArr, i9);
        float fM33023d = m33023d(i8, iM33020a, iArr[2], i10);
        if (!Float.isNaN(fM33023d)) {
            int i11 = (int) fM33023d;
            float fM33022c = m33022c(iM33020a, i11, iArr[2], i10);
            if (!Float.isNaN(fM33022c) && m33021b(i11, (int) fM33022c)) {
                float f9 = i10 / 7.0f;
                for (int i12 = 0; i12 < this.f30648b.size(); i12++) {
                    C6970d c6970d = (C6970d) this.f30648b.get(i12);
                    if (c6970d.m33016f(f9, fM33023d, fM33022c)) {
                        this.f30648b.set(i12, c6970d.m33017g(fM33023d, fM33022c, f9));
                        return true;
                    }
                }
                C6970d c6970d2 = new C6970d(fM33022c, fM33023d, f9);
                this.f30648b.add(c6970d2);
                InterfaceC1993t interfaceC1993t = this.f30651e;
                if (interfaceC1993t != null) {
                    interfaceC1993t.mo9452a(c6970d2);
                }
                return true;
            }
        }
        return false;
    }
}
