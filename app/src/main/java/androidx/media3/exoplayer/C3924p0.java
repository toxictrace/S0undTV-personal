package androidx.media3.exoplayer;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p010B0.InterfaceC0167q;
import p064H0.InterfaceC0805a;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p145Q0.InterfaceC2036D;
import p145Q0.InterfaceC2039G;
import p463y0.AbstractC7856N;

/* JADX INFO: renamed from: androidx.media3.exoplayer.p0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3924p0 {

    /* JADX INFO: renamed from: c */
    private final InterfaceC0805a f18104c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0167q f18105d;

    /* JADX INFO: renamed from: e */
    private final C3918m0.a f18106e;

    /* JADX INFO: renamed from: f */
    private long f18107f;

    /* JADX INFO: renamed from: g */
    private int f18108g;

    /* JADX INFO: renamed from: h */
    private boolean f18109h;

    /* JADX INFO: renamed from: i */
    private ExoPlayer.C3844c f18110i;

    /* JADX INFO: renamed from: j */
    private C3918m0 f18111j;

    /* JADX INFO: renamed from: k */
    private final C3918m0[] f18112k;

    /* JADX INFO: renamed from: l */
    private final C3918m0[] f18113l;

    /* JADX INFO: renamed from: m */
    private C3918m0 f18114m;

    /* JADX INFO: renamed from: n */
    private C3918m0 f18115n;

    /* JADX INFO: renamed from: o */
    private int f18116o;

    /* JADX INFO: renamed from: p */
    private Object f18117p;

    /* JADX INFO: renamed from: q */
    private long f18118q;

    /* JADX INFO: renamed from: a */
    private final AbstractC7856N.b f18102a = new AbstractC7856N.b();

    /* JADX INFO: renamed from: b */
    private final AbstractC7856N.c f18103b = new AbstractC7856N.c();

    /* JADX INFO: renamed from: r */
    private List f18119r = new ArrayList();

    public C3924p0(InterfaceC0805a interfaceC0805a, InterfaceC0167q interfaceC0167q, C3918m0.a aVar, ExoPlayer.C3844c c3844c, int i8) {
        this.f18104c = interfaceC0805a;
        this.f18105d = interfaceC0167q;
        this.f18106e = aVar;
        this.f18110i = c3844c;
        this.f18112k = new C3918m0[i8];
        this.f18113l = new C3918m0[i8];
    }

    /* JADX INFO: renamed from: G */
    private boolean m19931G(C3918m0[] c3918m0Arr, long[] jArr, C3918m0 c3918m0, long j8) {
        for (int i8 = 0; i8 < c3918m0Arr.length; i8++) {
            C3918m0 c3918m1 = c3918m0Arr[i8];
            if (c3918m1 != null) {
                if (m19936N(c3918m1, c3918m0)) {
                    return true;
                }
                if (c3918m1.equals(c3918m0)) {
                    long j9 = jArr[i8];
                    if (j9 == Long.MIN_VALUE || j9 >= j8) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    private boolean m19932H(Object obj, AbstractC7856N abstractC7856N) {
        int iM36850c = abstractC7856N.mo2860h(obj, this.f18102a).m36850c();
        int iM36863p = this.f18102a.m36863p();
        if (iM36850c <= 0 || !this.f18102a.m36866s(iM36863p)) {
            return false;
        }
        return iM36850c > 1 || this.f18102a.m36853f(iM36863p) != Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: J */
    private boolean m19933J(InterfaceC2039G.b bVar) {
        return !bVar.m9687c() && bVar.f8610e == -1;
    }

    /* JADX INFO: renamed from: K */
    private boolean m19934K(AbstractC7856N abstractC7856N, InterfaceC2039G.b bVar, boolean z8) {
        int iMo2856b = abstractC7856N.mo2856b(bVar.f8606a);
        return !abstractC7856N.m36845n(abstractC7856N.m36842f(iMo2856b, this.f18102a).f34501c, this.f18103b).f34530i && abstractC7856N.m36847r(iMo2856b, this.f18102a, this.f18103b, this.f18108g, this.f18109h) && z8;
    }

    /* JADX INFO: renamed from: L */
    private boolean m19935L(AbstractC7856N abstractC7856N, InterfaceC2039G.b bVar) {
        if (m19933J(bVar)) {
            return abstractC7856N.m36845n(abstractC7856N.mo2860h(bVar.f8606a, this.f18102a).f34501c, this.f18103b).f34536o == abstractC7856N.mo2856b(bVar.f8606a);
        }
        return false;
    }

    /* JADX INFO: renamed from: N */
    private boolean m19936N(C3918m0 c3918m0, C3918m0 c3918m1) {
        for (C3918m0 c3918m0M19914j = c3918m1.m19914j(); c3918m0M19914j != null; c3918m0M19914j = c3918m0M19914j.m19914j()) {
            if (c3918m0M19914j.equals(c3918m0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    private static boolean m19937P(AbstractC7856N.b bVar) {
        int iM36850c = bVar.m36850c();
        if (iM36850c != 0 && ((iM36850c != 1 || !bVar.m36865r(0)) && bVar.m36866s(bVar.m36863p()))) {
            long jM36856i = 0;
            if (bVar.m36852e(0L) == -1) {
                if (bVar.f34502d == 0) {
                    return true;
                }
                int i8 = iM36850c - (bVar.m36865r(iM36850c + (-1)) ? 2 : 1);
                for (int i9 = 0; i9 <= i8; i9++) {
                    jM36856i += bVar.m36856i(i9);
                }
                if (bVar.f34502d <= jM36856i) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: R */
    private void m19938R() {
        C3918m0 c3918m0;
        final AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        for (C3918m0 c3918m0M19914j = this.f18111j; c3918m0M19914j != null; c3918m0M19914j = c3918m0M19914j.m19914j()) {
            aVarM6726u.mo6354a(c3918m0M19914j.f18076h.f18088a);
        }
        C3918m0[] c3918m0Arr = this.f18112k;
        final InterfaceC2039G.b bVar = (c3918m0Arr.length == 0 || (c3918m0 = c3918m0Arr[0]) == null) ? null : c3918m0.f18076h.f18088a;
        this.f18105d.mo252a(new Runnable() { // from class: androidx.media3.exoplayer.o0
            @Override // java.lang.Runnable
            public final void run() {
                this.f18098n.f18104c.mo3694u0(aVarM6726u.m6738k(), bVar);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    private void m19939T(List list) {
        for (int i8 = 0; i8 < this.f18119r.size(); i8++) {
            ((C3918m0) this.f18119r.get(i8)).m19927x();
        }
        this.f18119r = list;
        this.f18115n = null;
        m19971Q();
    }

    /* JADX INFO: renamed from: W */
    private C3918m0 m19940W(C3920n0 c3920n0) {
        for (int i8 = 0; i8 < this.f18119r.size(); i8++) {
            if (((C3918m0) this.f18119r.get(i8)).m19911d(c3920n0)) {
                return (C3918m0) this.f18119r.remove(i8);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    private static InterfaceC2039G.b m19941X(AbstractC7856N abstractC7856N, Object obj, long j8, long j9, AbstractC7856N.c cVar, AbstractC7856N.b bVar) {
        abstractC7856N.mo2860h(obj, bVar);
        abstractC7856N.m36845n(bVar.f34501c, cVar);
        for (int iMo2856b = abstractC7856N.mo2856b(obj); m19937P(bVar) && iMo2856b <= cVar.f34536o; iMo2856b++) {
            abstractC7856N.mo2859g(iMo2856b, bVar, true);
            obj = AbstractC1315o.m5662p(bVar.f34500b);
        }
        abstractC7856N.mo2860h(obj, bVar);
        int iM36852e = bVar.m36852e(j8);
        return iM36852e == -1 ? new InterfaceC2039G.b(obj, j9, bVar.m36851d(j8)) : new InterfaceC2039G.b(obj, iM36852e, bVar.m36859l(iM36852e), j9);
    }

    /* JADX INFO: renamed from: Z */
    private long m19942Z(AbstractC7856N abstractC7856N, Object obj) {
        int iMo2856b;
        int i8 = abstractC7856N.mo2860h(obj, this.f18102a).f34501c;
        Object obj2 = this.f18117p;
        if (obj2 != null && (iMo2856b = abstractC7856N.mo2856b(obj2)) != -1 && abstractC7856N.m36842f(iMo2856b, this.f18102a).f34501c == i8) {
            return this.f18118q;
        }
        for (C3918m0 c3918m0M19914j = this.f18111j; c3918m0M19914j != null; c3918m0M19914j = c3918m0M19914j.m19914j()) {
            if (c3918m0M19914j.f18070b.equals(obj)) {
                return c3918m0M19914j.f18076h.f18088a.f8609d;
            }
        }
        for (C3918m0 c3918m0M19914j2 = this.f18111j; c3918m0M19914j2 != null; c3918m0M19914j2 = c3918m0M19914j2.m19914j()) {
            int iMo2856b2 = abstractC7856N.mo2856b(c3918m0M19914j2.f18070b);
            if (iMo2856b2 != -1 && abstractC7856N.m36842f(iMo2856b2, this.f18102a).f34501c == i8) {
                return c3918m0M19914j2.f18076h.f18088a.f8609d;
            }
        }
        long jM19944a0 = m19944a0(obj);
        if (jM19944a0 != -1) {
            return jM19944a0;
        }
        long j8 = this.f18107f;
        this.f18107f = 1 + j8;
        if (this.f18111j == null) {
            this.f18117p = obj;
            this.f18118q = j8;
        }
        return j8;
    }

    /* JADX INFO: renamed from: a0 */
    private long m19944a0(Object obj) {
        for (int i8 = 0; i8 < this.f18119r.size(); i8++) {
            C3918m0 c3918m0 = (C3918m0) this.f18119r.get(i8);
            if (c3918m0.f18070b.equals(obj)) {
                return c3918m0.f18076h.f18088a.f8609d;
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: c0 */
    private static boolean m19945c0(AbstractC7856N abstractC7856N, int i8, long j8, AbstractC7856N.c cVar) {
        if (j8 != -9223372036854775807L) {
            return false;
        }
        abstractC7856N.m36845n(i8, cVar);
        return cVar.f34530i && !cVar.f34532k;
    }

    /* JADX INFO: renamed from: d0 */
    private int m19946d0(AbstractC7856N abstractC7856N) {
        AbstractC7856N abstractC7856N2;
        C3918m0 c3918m0M19914j = this.f18111j;
        if (c3918m0M19914j == null) {
            return 0;
        }
        int iMo2856b = abstractC7856N.mo2856b(c3918m0M19914j.f18070b);
        while (true) {
            abstractC7856N2 = abstractC7856N;
            iMo2856b = abstractC7856N2.m36841d(iMo2856b, this.f18102a, this.f18103b, this.f18108g, this.f18109h);
            while (((C3918m0) AbstractC1315o.m5662p(c3918m0M19914j)).m19914j() != null && !c3918m0M19914j.f18076h.f18094g) {
                c3918m0M19914j = c3918m0M19914j.m19914j();
            }
            C3918m0 c3918m0M19914j2 = c3918m0M19914j.m19914j();
            if (iMo2856b == -1 || c3918m0M19914j2 == null || abstractC7856N2.mo2856b(c3918m0M19914j2.f18070b) != iMo2856b) {
                break;
            }
            c3918m0M19914j = c3918m0M19914j2;
            abstractC7856N = abstractC7856N2;
        }
        int iM19974V = m19974V(c3918m0M19914j);
        c3918m0M19914j.f18076h = m19967F(abstractC7856N2, c3918m0M19914j.f18076h);
        return iM19974V;
    }

    /* JADX INFO: renamed from: f0 */
    private void m19947f0() {
        AbstractC1315o.m5662p(this.f18111j);
        int i8 = 0;
        while (true) {
            C3918m0[] c3918m0Arr = this.f18113l;
            if (i8 >= c3918m0Arr.length) {
                return;
            }
            if (this.f18111j.equals(c3918m0Arr[i8])) {
                this.f18113l[i8] = this.f18111j.m19914j();
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: g */
    static boolean m19948g(long j8, long j9) {
        return j8 == -9223372036854775807L || j8 == j9;
    }

    /* JADX INFO: renamed from: h */
    private boolean m19949h(C3920n0 c3920n0, C3920n0 c3920n1) {
        if (!c3920n0.f18088a.equals(c3920n1.f18088a)) {
            return false;
        }
        long j8 = c3920n0.f18089b;
        long j9 = c3920n1.f18089b;
        if (j8 == j9) {
            return true;
        }
        long j10 = c3920n0.f18090c;
        if (j10 != -9223372036854775807L) {
            long j11 = c3920n1.f18090c;
            if (j11 != -9223372036854775807L) {
                if (Math.abs((j9 - j11) - (j8 - j10)) < 5000000) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h0 */
    private void m19950h0() {
        AbstractC1315o.m5662p(this.f18111j);
        int i8 = 0;
        while (true) {
            C3918m0[] c3918m0Arr = this.f18112k;
            if (i8 >= c3918m0Arr.length) {
                return;
            }
            if (this.f18111j.equals(c3918m0Arr[i8])) {
                this.f18112k[i8] = this.f18111j.m19914j();
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: k */
    private Pair m19951k(AbstractC7856N abstractC7856N, Object obj) {
        int iMo2858e = abstractC7856N.mo2858e(abstractC7856N.mo2860h(obj, this.f18102a).f34501c, this.f18108g, this.f18109h);
        if (iMo2858e != -1) {
            return abstractC7856N.m36843j(this.f18103b, this.f18102a, iMo2858e, -9223372036854775807L);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private C3920n0 m19952n(C3846F0 c3846f0) {
        return m19957u(c3846f0.f17450a, c3846f0.f17451b, c3846f0.f17452c, c3846f0.f17468s, -9223372036854775807L);
    }

    /* JADX INFO: renamed from: o */
    private C3920n0 m19953o(AbstractC7856N abstractC7856N, C3918m0 c3918m0, long j8) {
        Object obj;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        C3920n0 c3920n0 = c3918m0.f18076h;
        int iM36841d = abstractC7856N.m36841d(abstractC7856N.mo2856b(c3920n0.f18088a.f8606a), this.f18102a, this.f18103b, this.f18108g, this.f18109h);
        if (iM36841d == -1) {
            return null;
        }
        int i8 = abstractC7856N.mo2859g(iM36841d, this.f18102a, true).f34501c;
        Object objM5662p = AbstractC1315o.m5662p(this.f18102a.f34500b);
        long j14 = c3920n0.f18088a.f8609d;
        if (abstractC7856N.m36845n(i8, this.f18103b).f34535n == iM36841d) {
            AbstractC7856N.b bVar = this.f18102a;
            long jMax = m19945c0(abstractC7856N, bVar.f34501c, bVar.f34502d, this.f18103b) ? Math.max(0L, j8) : -9223372036854775807L;
            Pair pairM36844k = abstractC7856N.m36844k(this.f18103b, this.f18102a, i8, -9223372036854775807L, jMax);
            if (pairM36844k == null) {
                return null;
            }
            Object obj2 = pairM36844k.first;
            long jLongValue = ((Long) pairM36844k.second).longValue();
            C3918m0 c3918m0M19914j = c3918m0.m19914j();
            if (c3918m0M19914j == null || !c3918m0M19914j.f18070b.equals(obj2)) {
                long jM19944a0 = m19944a0(obj2);
                if (jM19944a0 == -1) {
                    jM19944a0 = this.f18107f;
                    this.f18107f = 1 + jM19944a0;
                }
                j14 = jM19944a0;
            } else {
                j14 = c3918m0M19914j.f18076h.f18088a.f8609d;
            }
            obj = obj2;
            j9 = jLongValue;
            j10 = -9223372036854775807L;
            j11 = jMax;
        } else {
            obj = objM5662p;
            j9 = 0;
            j10 = 0;
            j11 = -9223372036854775807L;
        }
        InterfaceC2039G.b bVarM19941X = m19941X(abstractC7856N, obj, j9, j14, this.f18103b, this.f18102a);
        if (j10 == -9223372036854775807L || c3920n0.f18091d == -9223372036854775807L) {
            j12 = j9;
            j13 = j10;
        } else {
            boolean zM19932H = m19932H(c3920n0.f18088a.f8606a, abstractC7856N);
            if (bVarM19941X.m9687c() && zM19932H) {
                j12 = j9;
                j13 = c3920n0.f18091d;
            } else {
                if (zM19932H) {
                    j9 = c3920n0.f18091d;
                }
                j12 = j9;
                j13 = j10;
            }
        }
        return m19957u(abstractC7856N, bVarM19941X, j13, j12, j11);
    }

    /* JADX INFO: renamed from: p */
    private C3920n0 m19954p(AbstractC7856N abstractC7856N, C3918m0 c3918m0, long j8) {
        C3920n0 c3920n0 = c3918m0.f18076h;
        long jM19916l = (c3918m0.m19916l() + c3920n0.f18092e) - j8;
        return c3920n0.f18094g ? m19953o(abstractC7856N, c3918m0, jM19916l) : m19955q(abstractC7856N, c3918m0, jM19916l);
    }

    /* JADX INFO: renamed from: q */
    private C3920n0 m19955q(AbstractC7856N abstractC7856N, C3918m0 c3918m0, long j8) {
        C3920n0 c3920n0 = c3918m0.f18076h;
        InterfaceC2039G.b bVar = c3920n0.f18088a;
        abstractC7856N.mo2860h(bVar.f8606a, this.f18102a);
        if (!bVar.m9687c()) {
            int i8 = bVar.f8610e;
            if (i8 != -1 && this.f18102a.m36865r(i8)) {
                return m19953o(abstractC7856N, c3918m0, j8);
            }
            int iM36859l = this.f18102a.m36859l(bVar.f8610e);
            boolean z8 = this.f18102a.m36866s(bVar.f8610e) && this.f18102a.m36855h(bVar.f8610e, iM36859l) == 3;
            if (iM36859l == this.f18102a.m36848a(bVar.f8610e) || z8) {
                return m19959w(abstractC7856N, bVar.f8606a, m19961y(abstractC7856N, bVar.f8606a, bVar.f8610e), -9223372036854775807L, c3920n0.f18092e, bVar.f8609d);
            }
            return m19958v(abstractC7856N, bVar.f8606a, bVar.f8610e, iM36859l, c3920n0.f18092e, bVar.f8609d);
        }
        int i9 = bVar.f8607b;
        int iM36848a = this.f18102a.m36848a(i9);
        if (iM36848a == -1) {
            return null;
        }
        int iM36860m = this.f18102a.m36860m(i9, bVar.f8608c);
        if (iM36860m < iM36848a) {
            return m19958v(abstractC7856N, bVar.f8606a, i9, iM36860m, c3920n0.f18091d, bVar.f8609d);
        }
        long jLongValue = c3920n0.f18091d;
        long j9 = -9223372036854775807L;
        if (jLongValue == -9223372036854775807L) {
            AbstractC7856N.b bVar2 = this.f18102a;
            long jMax = m19945c0(abstractC7856N, bVar2.f34501c, bVar2.f34502d, this.f18103b) ? Math.max(0L, j8) : -9223372036854775807L;
            AbstractC7856N.c cVar = this.f18103b;
            AbstractC7856N.b bVar3 = this.f18102a;
            Pair pairM36844k = abstractC7856N.m36844k(cVar, bVar3, bVar3.f34501c, -9223372036854775807L, jMax);
            if (pairM36844k == null) {
                return null;
            }
            jLongValue = ((Long) pairM36844k.second).longValue();
            j9 = jMax;
        }
        return m19959w(abstractC7856N, bVar.f8606a, Math.max(m19961y(abstractC7856N, bVar.f8606a, bVar.f8607b), jLongValue), j9, c3920n0.f18091d, bVar.f8609d);
    }

    /* JADX INFO: renamed from: t */
    private long m19956t(AbstractC7856N abstractC7856N, InterfaceC2039G.b bVar) {
        abstractC7856N.mo2860h(bVar.f8606a, this.f18102a);
        if (bVar.m9687c()) {
            return this.f18102a.m36849b(bVar.f8607b, bVar.f8608c);
        }
        int i8 = bVar.f8610e;
        if (i8 == -1) {
            return this.f18102a.m36858k();
        }
        long jM36853f = this.f18102a.m36853f(i8);
        return jM36853f == Long.MIN_VALUE ? this.f18102a.m36858k() : jM36853f;
    }

    /* JADX INFO: renamed from: u */
    private C3920n0 m19957u(AbstractC7856N abstractC7856N, InterfaceC2039G.b bVar, long j8, long j9, long j10) {
        abstractC7856N.mo2860h(bVar.f8606a, this.f18102a);
        return bVar.m9687c() ? m19958v(abstractC7856N, bVar.f8606a, bVar.f8607b, bVar.f8608c, j8, bVar.f8609d) : m19959w(abstractC7856N, bVar.f8606a, j9, j10, j8, bVar.f8609d);
    }

    /* JADX INFO: renamed from: v */
    private C3920n0 m19958v(AbstractC7856N abstractC7856N, Object obj, int i8, int i9, long j8, long j9) {
        InterfaceC2039G.b bVar = new InterfaceC2039G.b(obj, i8, i9, j9);
        long jM36849b = abstractC7856N.mo2860h(bVar.f8606a, this.f18102a).m36849b(bVar.f8607b, bVar.f8608c);
        long jM36854g = i9 == this.f18102a.m36859l(i8) ? this.f18102a.m36854g() : 0L;
        boolean zM36866s = this.f18102a.m36866s(bVar.f8607b);
        if (jM36849b != -9223372036854775807L && jM36854g >= jM36849b) {
            jM36854g = Math.max(0L, jM36849b - 1);
        }
        return new C3920n0(bVar, jM36854g, -9223372036854775807L, j8, jM36849b, zM36866s, false, false, false);
    }

    /* JADX INFO: renamed from: w */
    private C3920n0 m19959w(AbstractC7856N abstractC7856N, Object obj, long j8, long j9, long j10, long j11) {
        long jMax = j8;
        abstractC7856N.mo2860h(obj, this.f18102a);
        int iM36851d = this.f18102a.m36851d(jMax);
        if (iM36851d != -1 && this.f18102a.m36866s(iM36851d)) {
            long jM36853f = this.f18102a.m36853f(iM36851d);
            AbstractC7856N.b bVar = this.f18102a;
            if (jM36853f == bVar.f34502d && bVar.m36864q(iM36851d)) {
                iM36851d = -1;
            }
        }
        boolean z8 = (iM36851d == -1 || !this.f18102a.m36866s(iM36851d) || this.f18102a.m36865r(iM36851d)) ? false : true;
        InterfaceC2039G.b bVar2 = new InterfaceC2039G.b(obj, j11, iM36851d);
        boolean zM19933J = m19933J(bVar2);
        boolean zM19935L = m19935L(abstractC7856N, bVar2);
        boolean zM19934K = m19934K(abstractC7856N, bVar2, zM19933J);
        long jM19956t = m19956t(abstractC7856N, bVar2);
        if (jM19956t != -9223372036854775807L && jMax >= jM19956t) {
            jMax = Math.max(0L, jM19956t - 1);
        }
        return new C3920n0(bVar2, jMax, j9, j10, jM19956t, z8, zM19933J, zM19935L, zM19934K);
    }

    /* JADX INFO: renamed from: x */
    private C3920n0 m19960x(AbstractC7856N abstractC7856N, Object obj, long j8, long j9) {
        InterfaceC2039G.b bVarM19941X = m19941X(abstractC7856N, obj, j8, j9, this.f18103b, this.f18102a);
        return bVarM19941X.m9687c() ? m19958v(abstractC7856N, bVarM19941X.f8606a, bVarM19941X.f8607b, bVarM19941X.f8608c, j8, bVarM19941X.f8609d) : m19959w(abstractC7856N, bVarM19941X.f8606a, j8, -9223372036854775807L, -9223372036854775807L, bVarM19941X.f8609d);
    }

    /* JADX INFO: renamed from: y */
    private long m19961y(AbstractC7856N abstractC7856N, Object obj, int i8) {
        abstractC7856N.mo2860h(obj, this.f18102a);
        long jM36853f = this.f18102a.m36853f(i8);
        return jM36853f == Long.MIN_VALUE ? this.f18102a.f34502d : jM36853f + this.f18102a.m36856i(i8);
    }

    /* JADX INFO: renamed from: A */
    public C3918m0 m19962A() {
        return this.f18111j;
    }

    /* JADX INFO: renamed from: B */
    public C3918m0 m19963B(InterfaceC2036D interfaceC2036D) {
        for (int i8 = 0; i8 < this.f18119r.size(); i8++) {
            C3918m0 c3918m0 = (C3918m0) this.f18119r.get(i8);
            if (c3918m0.f18069a == interfaceC2036D) {
                return c3918m0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public C3918m0 m19964C() {
        return this.f18115n;
    }

    /* JADX INFO: renamed from: D */
    public C3918m0 m19965D(int i8) {
        return this.f18113l[i8];
    }

    /* JADX INFO: renamed from: E */
    public C3918m0 m19966E(int i8) {
        return this.f18112k[i8];
    }

    /* JADX INFO: renamed from: F */
    public C3920n0 m19967F(AbstractC7856N abstractC7856N, C3920n0 c3920n0) {
        boolean zM36866s;
        InterfaceC2039G.b bVar = c3920n0.f18088a;
        boolean zM19933J = m19933J(bVar);
        boolean zM19935L = m19935L(abstractC7856N, bVar);
        boolean zM19934K = m19934K(abstractC7856N, bVar, zM19933J);
        long jM19956t = m19956t(abstractC7856N, c3920n0.f18088a);
        abstractC7856N.mo2860h(c3920n0.f18088a.f8606a, this.f18102a);
        if (bVar.m9687c()) {
            zM36866s = this.f18102a.m36866s(bVar.f8607b);
        } else {
            int i8 = bVar.f8610e;
            zM36866s = (i8 == -1 || !this.f18102a.m36866s(i8) || this.f18102a.m36865r(bVar.f8610e)) ? false : true;
        }
        return new C3920n0(bVar, c3920n0.f18089b, c3920n0.f18090c, c3920n0.f18091d, jM19956t, zM36866s, zM19933J, zM19935L, zM19934K);
    }

    /* JADX INFO: renamed from: I */
    public void m19968I(AbstractC7856N abstractC7856N) {
        C3918m0 c3918m0;
        if (this.f18110i.f17447a == -9223372036854775807L || (c3918m0 = this.f18114m) == null) {
            m19973U();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair pairM19951k = m19951k(abstractC7856N, c3918m0.f18076h.f18088a.f8606a);
        if (pairM19951k != null && !abstractC7856N.m36845n(abstractC7856N.mo2860h(pairM19951k.first, this.f18102a).f34501c, this.f18103b).m36873f()) {
            long jM19944a0 = m19944a0(pairM19951k.first);
            if (jM19944a0 == -1) {
                jM19944a0 = this.f18107f;
                this.f18107f = 1 + jM19944a0;
            }
            C3920n0 c3920n0M19960x = m19960x(abstractC7856N, pairM19951k.first, ((Long) pairM19951k.second).longValue(), jM19944a0);
            C3918m0 c3918m0M19940W = m19940W(c3920n0M19960x);
            if (c3918m0M19940W == null) {
                c3918m0M19940W = this.f18106e.mo19540a(c3920n0M19960x, (c3918m0.m19916l() + c3918m0.f18076h.f18092e) - c3920n0M19960x.f18089b);
            }
            arrayList.add(c3918m0M19940W);
        }
        m19939T(arrayList);
    }

    /* JADX INFO: renamed from: M */
    public boolean m19969M(InterfaceC2036D interfaceC2036D) {
        C3918m0 c3918m0 = this.f18114m;
        return c3918m0 != null && c3918m0.f18069a == interfaceC2036D;
    }

    /* JADX INFO: renamed from: O */
    public boolean m19970O(InterfaceC2036D interfaceC2036D) {
        C3918m0 c3918m0 = this.f18115n;
        return c3918m0 != null && c3918m0.f18069a == interfaceC2036D;
    }

    /* JADX INFO: renamed from: Q */
    public void m19971Q() {
        C3918m0 c3918m0 = this.f18115n;
        if (c3918m0 == null || c3918m0.m19923s()) {
            this.f18115n = null;
            for (int i8 = 0; i8 < this.f18119r.size(); i8++) {
                C3918m0 c3918m1 = (C3918m0) this.f18119r.get(i8);
                if (!c3918m1.m19923s()) {
                    this.f18115n = c3918m1;
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public void m19972S(long j8) {
        C3918m0 c3918m0 = this.f18114m;
        if (c3918m0 != null) {
            c3918m0.m19926w(j8);
        }
    }

    /* JADX INFO: renamed from: U */
    public void m19973U() {
        if (this.f18119r.isEmpty()) {
            return;
        }
        m19939T(new ArrayList());
    }

    /* JADX INFO: renamed from: V */
    public int m19974V(C3918m0 c3918m0) {
        AbstractC1315o.m5662p(c3918m0);
        if (c3918m0.equals(this.f18114m)) {
            return 0;
        }
        this.f18114m = c3918m0;
        int i8 = 0;
        while (c3918m0.m19914j() != null) {
            c3918m0 = (C3918m0) AbstractC1315o.m5662p(c3918m0.m19914j());
            int i9 = 0;
            while (true) {
                C3918m0[] c3918m0Arr = this.f18112k;
                if (i9 >= c3918m0Arr.length) {
                    break;
                }
                if (c3918m0.equals(c3918m0Arr[i9])) {
                    C3918m0[] c3918m0Arr2 = this.f18112k;
                    C3918m0 c3918m1 = this.f18111j;
                    c3918m0Arr2[i9] = c3918m1;
                    this.f18113l[i9] = c3918m1;
                    i8 = 3;
                }
                i9++;
            }
            int i10 = 0;
            while (true) {
                C3918m0[] c3918m0Arr3 = this.f18113l;
                if (i10 < c3918m0Arr3.length) {
                    if (c3918m0.equals(c3918m0Arr3[i10])) {
                        this.f18113l[i10] = this.f18112k[i10];
                        i8 |= 2;
                    }
                    i10++;
                }
            }
            c3918m0.m19927x();
            this.f18116o--;
        }
        ((C3918m0) AbstractC1315o.m5662p(this.f18114m)).m19904A(null);
        m19938R();
        return i8;
    }

    /* JADX INFO: renamed from: Y */
    public InterfaceC2039G.b m19975Y(C3846F0 c3846f0, AbstractC7856N abstractC7856N, Object obj, long j8, boolean z8, boolean z9) {
        Object objM5662p = obj;
        long jM19942Z = m19942Z(abstractC7856N, objM5662p);
        if (!z8 && !z9) {
            InterfaceC2039G.b bVar = c3846f0.f17451b;
            InterfaceC2039G.b bVarM19941X = m19941X(abstractC7856N, objM5662p, j8, jM19942Z, this.f18103b, this.f18102a);
            if (bVar.m9687c() && bVar.equals(bVarM19941X)) {
                return bVar;
            }
            abstractC7856N.mo2860h(objM5662p, this.f18102a);
            return new InterfaceC2039G.b(objM5662p, jM19942Z, this.f18102a.m36851d(j8));
        }
        abstractC7856N.mo2860h(objM5662p, this.f18102a);
        abstractC7856N.m36845n(this.f18102a.f34501c, this.f18103b);
        boolean z10 = false;
        for (int iMo2856b = abstractC7856N.mo2856b(obj); iMo2856b >= this.f18103b.f34535n; iMo2856b--) {
            abstractC7856N.mo2859g(iMo2856b, this.f18102a, true);
            boolean z11 = this.f18102a.m36850c() > 0;
            z10 |= z11;
            AbstractC7856N.b bVar2 = this.f18102a;
            if (bVar2.m36852e(bVar2.f34502d) != -1) {
                objM5662p = AbstractC1315o.m5662p(this.f18102a.f34500b);
            }
            if (z10 && (!z11 || this.f18102a.f34502d != 0)) {
                break;
            }
        }
        InterfaceC2039G.b bVarM19941X2 = m19941X(abstractC7856N, objM5662p, j8, jM19942Z, this.f18103b, this.f18102a);
        if (bVarM19941X2.f8607b != -1 && !z8) {
            abstractC7856N.mo2860h(bVarM19941X2.f8606a, this.f18102a);
            if (this.f18102a.f34505g.m36942a(bVarM19941X2.f8607b).f34721a != j8) {
                return new InterfaceC2039G.b(bVarM19941X2.f8606a, bVarM19941X2.f8609d, this.f18102a.m36851d(j8));
            }
        }
        return bVarM19941X2;
    }

    /* JADX INFO: renamed from: b */
    public C3918m0 m19976b() {
        if (this.f18111j == null) {
            return null;
        }
        m19950h0();
        m19947f0();
        AbstractC1315o.m5662p(this.f18111j);
        this.f18111j.m19927x();
        int i8 = this.f18116o - 1;
        this.f18116o = i8;
        if (i8 == 0) {
            this.f18114m = null;
            C3918m0 c3918m0 = this.f18111j;
            this.f18117p = c3918m0.f18070b;
            this.f18118q = c3918m0.f18076h.f18088a.f8609d;
        }
        this.f18111j = this.f18111j.m19914j();
        m19938R();
        return this.f18111j;
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m19977b0() {
        C3918m0 c3918m0 = this.f18114m;
        if (c3918m0 != null) {
            return !c3918m0.f18076h.f18096i && c3918m0.m19922r() && this.f18114m.f18076h.f18092e != -9223372036854775807L && this.f18116o < 100;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m19978c() {
        for (int i8 = 0; i8 < this.f18113l.length; i8++) {
            m19979d(i8);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m19979d(int i8) {
        C3918m0[] c3918m0Arr = this.f18113l;
        c3918m0Arr[i8] = ((C3918m0) AbstractC1315o.m5662p(c3918m0Arr[i8])).m19914j();
        m19938R();
    }

    /* JADX INFO: renamed from: e */
    public C3918m0 m19980e() {
        int i8 = 0;
        while (true) {
            C3918m0[] c3918m0Arr = this.f18112k;
            if (i8 >= c3918m0Arr.length) {
                return (C3918m0) AbstractC1315o.m5662p(c3918m0Arr[0]);
            }
            m19982f(i8);
            i8++;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m19981e0(AbstractC7856N abstractC7856N, ExoPlayer.C3844c c3844c) {
        this.f18110i = c3844c;
        m19968I(abstractC7856N);
    }

    /* JADX INFO: renamed from: f */
    public C3918m0 m19982f(int i8) {
        if (Objects.equals(this.f18113l[i8], this.f18112k[i8])) {
            this.f18113l[i8] = ((C3918m0) AbstractC1315o.m5662p(this.f18112k[i8])).m19914j();
        }
        C3918m0[] c3918m0Arr = this.f18112k;
        c3918m0Arr[i8] = ((C3918m0) AbstractC1315o.m5662p(c3918m0Arr[i8])).m19914j();
        m19938R();
        return (C3918m0) AbstractC1315o.m5662p(this.f18112k[i8]);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[RETURN] */
    /* JADX INFO: renamed from: g0 */
    public int m19983g0(AbstractC7856N abstractC7856N, long j8, long[] jArr, long[] jArr2) {
        C3920n0 c3920n0M19930b;
        C3924p0 c3924p0;
        boolean z8;
        boolean zM19931G;
        int iM19974V;
        C3918m0 c3918m0 = null;
        C3918m0 c3918m0M19914j = this.f18111j;
        while (true) {
            int i8 = 0;
            if (c3918m0M19914j == null) {
                return 0;
            }
            C3920n0 c3920n0 = c3918m0M19914j.f18076h;
            if (c3918m0 == null) {
                c3920n0M19930b = m19967F(abstractC7856N, c3920n0);
            } else {
                C3920n0 c3920n0M19954p = m19954p(abstractC7856N, c3918m0, j8);
                if (c3920n0M19954p == null || !m19949h(c3920n0, c3920n0M19954p)) {
                    return m19974V(c3918m0);
                }
                long j9 = c3920n0.f18089b;
                c3920n0M19930b = j9 != c3920n0M19954p.f18089b ? c3920n0M19954p.m19930b(j9, c3920n0.f18090c) : c3920n0M19954p;
            }
            c3918m0M19914j.f18076h = c3920n0M19930b.m19929a(c3920n0.f18091d);
            long j10 = c3920n0.f18092e;
            long j11 = c3920n0M19930b.f18092e;
            if (j10 != j11) {
                long jM19908E = j11 == -9223372036854775807L ? Long.MAX_VALUE : c3918m0M19914j.m19908E(j11);
                if (!c3918m0M19914j.f18076h.f18093f) {
                    c3924p0 = this;
                    if (c3924p0.m19931G(this.f18112k, jArr, c3918m0M19914j, jM19908E)) {
                        z8 = true;
                    }
                    zM19931G = c3924p0.m19931G(c3924p0.f18113l, jArr2, c3918m0M19914j, jM19908E);
                    iM19974V = m19974V(c3918m0M19914j);
                    if (iM19974V != 0) {
                        return iM19974V;
                    }
                    if (z8 && (c3920n0.f18092e != -9223372036854775807L || c3920n0.f18088a.f8610e != -1)) {
                        i8 = 1;
                    }
                    if (zM19931G) {
                        return i8 | 2;
                    }
                    return i8;
                }
                c3924p0 = this;
                z8 = false;
                zM19931G = c3924p0.m19931G(c3924p0.f18113l, jArr2, c3918m0M19914j, jM19908E);
                iM19974V = m19974V(c3918m0M19914j);
                if (iM19974V != 0) {
                    return iM19974V;
                }
                if (z8) {
                    i8 = 1;
                }
                if (zM19931G) {
                    return i8 | 2;
                }
                return i8;
            }
            c3918m0 = c3918m0M19914j;
            c3918m0M19914j = c3918m0M19914j.m19914j();
            jArr2 = jArr2;
            jArr = jArr;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m19984i() {
        if (this.f18116o == 0) {
            return;
        }
        C3918m0 c3918m0M19914j = (C3918m0) AbstractC1315o.m5662p(this.f18111j);
        this.f18117p = c3918m0M19914j.f18070b;
        this.f18118q = c3918m0M19914j.f18076h.f18088a.f8609d;
        while (c3918m0M19914j != null) {
            c3918m0M19914j.m19927x();
            c3918m0M19914j = c3918m0M19914j.m19914j();
        }
        this.f18111j = null;
        this.f18114m = null;
        Arrays.fill(this.f18112k, (Object) null);
        Arrays.fill(this.f18113l, (Object) null);
        this.f18116o = 0;
        m19938R();
    }

    /* JADX INFO: renamed from: i0 */
    public int m19985i0(AbstractC7856N abstractC7856N, int i8) {
        this.f18108g = i8;
        return m19946d0(abstractC7856N);
    }

    /* JADX INFO: renamed from: j */
    public C3918m0 m19986j(C3920n0 c3920n0) {
        C3918m0 c3918m0 = this.f18114m;
        long jM19916l = c3918m0 == null ? 1000000000000L : (c3918m0.m19916l() + this.f18114m.f18076h.f18092e) - c3920n0.f18089b;
        C3918m0 c3918m0M19940W = m19940W(c3920n0);
        if (c3918m0M19940W == null) {
            c3918m0M19940W = this.f18106e.mo19540a(c3920n0, jM19916l);
        } else {
            c3918m0M19940W.f18076h = c3920n0;
            c3918m0M19940W.m19905B(jM19916l);
        }
        C3918m0 c3918m1 = this.f18114m;
        if (c3918m1 != null) {
            c3918m1.m19904A(c3918m0M19940W);
        } else {
            this.f18111j = c3918m0M19940W;
            Arrays.fill(this.f18112k, c3918m0M19940W);
            Arrays.fill(this.f18113l, c3918m0M19940W);
        }
        this.f18117p = null;
        this.f18114m = c3918m0M19940W;
        this.f18116o++;
        m19938R();
        return c3918m0M19940W;
    }

    /* JADX INFO: renamed from: j0 */
    public int m19987j0(AbstractC7856N abstractC7856N, boolean z8) {
        this.f18109h = z8;
        return m19946d0(abstractC7856N);
    }

    /* JADX INFO: renamed from: l */
    public C3918m0 m19988l() {
        C3918m0 c3918m0M19914j = this.f18111j;
        while (c3918m0M19914j != null) {
            for (C3918m0 c3918m0 : this.f18113l) {
                if (c3918m0M19914j.equals(c3918m0)) {
                    return c3918m0M19914j;
                }
            }
            c3918m0M19914j = c3918m0M19914j.m19914j();
        }
        return c3918m0M19914j;
    }

    /* JADX INFO: renamed from: m */
    public C3918m0 m19989m() {
        C3918m0 c3918m0M19914j = this.f18111j;
        while (c3918m0M19914j != null) {
            for (C3918m0 c3918m0 : this.f18112k) {
                if (c3918m0M19914j.equals(c3918m0)) {
                    return c3918m0M19914j;
                }
            }
            c3918m0M19914j = c3918m0M19914j.m19914j();
        }
        return c3918m0M19914j;
    }

    /* JADX INFO: renamed from: r */
    public C3918m0 m19990r() {
        C3918m0[] c3918m0Arr = this.f18112k;
        if (c3918m0Arr.length == 0) {
            return null;
        }
        C3918m0 c3918m0 = c3918m0Arr[0];
        for (C3918m0 c3918m0M19914j = this.f18111j; c3918m0M19914j != null; c3918m0M19914j = c3918m0M19914j.m19914j()) {
            for (C3918m0 c3918m1 : this.f18112k) {
                if (c3918m0M19914j.equals(c3918m1)) {
                    c3918m0 = c3918m0M19914j;
                    break;
                }
            }
        }
        return c3918m0;
    }

    /* JADX INFO: renamed from: s */
    public C3918m0 m19991s() {
        return this.f18114m;
    }

    /* JADX INFO: renamed from: z */
    public C3920n0 m19992z(long j8, C3846F0 c3846f0) {
        C3918m0 c3918m0 = this.f18114m;
        return c3918m0 == null ? m19952n(c3846f0) : m19954p(c3846f0.f17450a, c3918m0, j8);
    }
}
