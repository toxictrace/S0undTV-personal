package p463y0;

import android.net.Uri;
import android.util.Pair;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: y0.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7856N {

    /* JADX INFO: renamed from: a */
    public static final AbstractC7856N f34488a = new a();

    /* JADX INFO: renamed from: b */
    private static final String f34489b = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: c */
    private static final String f34490c = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: d */
    private static final String f34491d = AbstractC0144e0.m337I0(2);

    /* JADX INFO: renamed from: y0.N$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC7856N {
        a() {
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: b */
        public int mo2856b(Object obj) {
            return -1;
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: g */
        public b mo2859g(int i8, b bVar, boolean z8) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: i */
        public int mo9639i() {
            return 0;
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: m */
        public Object mo2862m(int i8) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: o */
        public c mo2863o(int i8, c cVar, long j8) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p463y0.AbstractC7856N
        /* JADX INFO: renamed from: p */
        public int mo9640p() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: y0.N$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: h */
        private static final String f34492h = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: i */
        private static final String f34493i = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: j */
        private static final String f34494j = AbstractC0144e0.m337I0(2);

        /* JADX INFO: renamed from: k */
        private static final String f34495k = AbstractC0144e0.m337I0(3);

        /* JADX INFO: renamed from: l */
        private static final String f34496l = AbstractC0144e0.m337I0(4);

        /* JADX INFO: renamed from: m */
        private static final String f34497m = AbstractC0144e0.m337I0(5);

        /* JADX INFO: renamed from: n */
        private static final String f34498n = AbstractC0144e0.m337I0(6);

        /* JADX INFO: renamed from: a */
        public Object f34499a;

        /* JADX INFO: renamed from: b */
        public Object f34500b;

        /* JADX INFO: renamed from: c */
        public int f34501c;

        /* JADX INFO: renamed from: d */
        public long f34502d;

        /* JADX INFO: renamed from: e */
        public long f34503e;

        /* JADX INFO: renamed from: f */
        public boolean f34504f;

        /* JADX INFO: renamed from: g */
        public C7867b f34505g = C7867b.f34697g;

        /* JADX INFO: renamed from: a */
        public int m36848a(int i8) {
            return this.f34505g.m36942a(i8).f34722b;
        }

        /* JADX INFO: renamed from: b */
        public long m36849b(int i8, int i9) {
            C7867b.a aVarM36942a = this.f34505g.m36942a(i8);
            if (aVarM36942a.f34722b != -1) {
                return aVarM36942a.f34727g[i9];
            }
            return -9223372036854775807L;
        }

        /* JADX INFO: renamed from: c */
        public int m36850c() {
            return this.f34505g.f34704b;
        }

        /* JADX INFO: renamed from: d */
        public int m36851d(long j8) {
            return this.f34505g.m36943b(j8, this.f34502d);
        }

        /* JADX INFO: renamed from: e */
        public int m36852e(long j8) {
            return this.f34505g.m36944c(j8, this.f34502d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (Objects.equals(this.f34499a, bVar.f34499a) && Objects.equals(this.f34500b, bVar.f34500b) && this.f34501c == bVar.f34501c && this.f34502d == bVar.f34502d && this.f34503e == bVar.f34503e && this.f34504f == bVar.f34504f && Objects.equals(this.f34505g, bVar.f34505g)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public long m36853f(int i8) {
            return this.f34505g.m36942a(i8).f34721a;
        }

        /* JADX INFO: renamed from: g */
        public long m36854g() {
            return this.f34505g.f34705c;
        }

        /* JADX INFO: renamed from: h */
        public int m36855h(int i8, int i9) {
            C7867b.a aVarM36942a = this.f34505g.m36942a(i8);
            if (aVarM36942a.f34722b != -1) {
                return aVarM36942a.f34726f[i9];
            }
            return 0;
        }

        public int hashCode() {
            Object obj = this.f34499a;
            int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f34500b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f34501c) * 31;
            long j8 = this.f34502d;
            int i8 = (iHashCode2 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
            long j9 = this.f34503e;
            return ((((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + (this.f34504f ? 1 : 0)) * 31) + this.f34505g.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public long m36856i(int i8) {
            return this.f34505g.m36942a(i8).f34730j;
        }

        /* JADX INFO: renamed from: j */
        public long m36857j() {
            return AbstractC0144e0.m323B1(this.f34502d);
        }

        /* JADX INFO: renamed from: k */
        public long m36858k() {
            return this.f34502d;
        }

        /* JADX INFO: renamed from: l */
        public int m36859l(int i8) {
            return this.f34505g.m36942a(i8).m36949d();
        }

        /* JADX INFO: renamed from: m */
        public int m36860m(int i8, int i9) {
            return this.f34505g.m36942a(i8).m36950e(i9);
        }

        /* JADX INFO: renamed from: n */
        public long m36861n() {
            return AbstractC0144e0.m323B1(this.f34503e);
        }

        /* JADX INFO: renamed from: o */
        public long m36862o() {
            return this.f34503e;
        }

        /* JADX INFO: renamed from: p */
        public int m36863p() {
            return this.f34505g.f34707e;
        }

        /* JADX INFO: renamed from: q */
        public boolean m36864q(int i8) {
            return !this.f34505g.m36942a(i8).m36951f();
        }

        /* JADX INFO: renamed from: r */
        public boolean m36865r(int i8) {
            return i8 == m36850c() - 1 && this.f34505g.m36945d(i8);
        }

        /* JADX INFO: renamed from: s */
        public boolean m36866s(int i8) {
            return this.f34505g.m36942a(i8).f34731k;
        }

        /* JADX INFO: renamed from: t */
        public b m36867t(Object obj, Object obj2, int i8, long j8, long j9, C7867b c7867b, boolean z8) {
            this.f34499a = obj;
            this.f34500b = obj2;
            this.f34501c = i8;
            this.f34502d = j8;
            this.f34503e = j9;
            this.f34505g = c7867b;
            this.f34504f = z8;
            return this;
        }
    }

    /* JADX INFO: renamed from: y0.N$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public Object f34523b;

        /* JADX INFO: renamed from: d */
        public Object f34525d;

        /* JADX INFO: renamed from: e */
        public long f34526e;

        /* JADX INFO: renamed from: f */
        public long f34527f;

        /* JADX INFO: renamed from: g */
        public long f34528g;

        /* JADX INFO: renamed from: h */
        public boolean f34529h;

        /* JADX INFO: renamed from: i */
        public boolean f34530i;

        /* JADX INFO: renamed from: j */
        public C7843A.g f34531j;

        /* JADX INFO: renamed from: k */
        public boolean f34532k;

        /* JADX INFO: renamed from: l */
        public long f34533l;

        /* JADX INFO: renamed from: m */
        public long f34534m;

        /* JADX INFO: renamed from: n */
        public int f34535n;

        /* JADX INFO: renamed from: o */
        public int f34536o;

        /* JADX INFO: renamed from: p */
        public long f34537p;

        /* JADX INFO: renamed from: q */
        public static final Object f34512q = new Object();

        /* JADX INFO: renamed from: r */
        private static final C7843A f34513r = new C7843A.c().m36601c("androidx.media3.common.Timeline").m36604f(Uri.EMPTY).m36599a();

        /* JADX INFO: renamed from: s */
        private static final String f34514s = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: t */
        private static final String f34515t = AbstractC0144e0.m337I0(2);

        /* JADX INFO: renamed from: u */
        private static final String f34516u = AbstractC0144e0.m337I0(3);

        /* JADX INFO: renamed from: v */
        private static final String f34517v = AbstractC0144e0.m337I0(4);

        /* JADX INFO: renamed from: w */
        private static final String f34518w = AbstractC0144e0.m337I0(5);

        /* JADX INFO: renamed from: x */
        private static final String f34519x = AbstractC0144e0.m337I0(6);

        /* JADX INFO: renamed from: y */
        private static final String f34520y = AbstractC0144e0.m337I0(7);

        /* JADX INFO: renamed from: z */
        private static final String f34521z = AbstractC0144e0.m337I0(8);

        /* JADX INFO: renamed from: A */
        private static final String f34506A = AbstractC0144e0.m337I0(9);

        /* JADX INFO: renamed from: B */
        private static final String f34507B = AbstractC0144e0.m337I0(10);

        /* JADX INFO: renamed from: C */
        private static final String f34508C = AbstractC0144e0.m337I0(11);

        /* JADX INFO: renamed from: D */
        private static final String f34509D = AbstractC0144e0.m337I0(12);

        /* JADX INFO: renamed from: E */
        private static final String f34510E = AbstractC0144e0.m337I0(13);

        /* JADX INFO: renamed from: F */
        private static final String f34511F = AbstractC0144e0.m337I0(14);

        /* JADX INFO: renamed from: a */
        public Object f34522a = f34512q;

        /* JADX INFO: renamed from: c */
        public C7843A f34524c = f34513r;

        /* JADX INFO: renamed from: a */
        public long m36868a() {
            return AbstractC0144e0.m409m0(this.f34528g);
        }

        /* JADX INFO: renamed from: b */
        public long m36869b() {
            return AbstractC0144e0.m323B1(this.f34533l);
        }

        /* JADX INFO: renamed from: c */
        public long m36870c() {
            return this.f34533l;
        }

        /* JADX INFO: renamed from: d */
        public long m36871d() {
            return AbstractC0144e0.m323B1(this.f34534m);
        }

        /* JADX INFO: renamed from: e */
        public long m36872e() {
            return this.f34537p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class.equals(obj.getClass())) {
                c cVar = (c) obj;
                if (Objects.equals(this.f34522a, cVar.f34522a) && Objects.equals(this.f34524c, cVar.f34524c) && Objects.equals(this.f34525d, cVar.f34525d) && Objects.equals(this.f34531j, cVar.f34531j) && this.f34526e == cVar.f34526e && this.f34527f == cVar.f34527f && this.f34528g == cVar.f34528g && this.f34529h == cVar.f34529h && this.f34530i == cVar.f34530i && this.f34532k == cVar.f34532k && this.f34533l == cVar.f34533l && this.f34534m == cVar.f34534m && this.f34535n == cVar.f34535n && this.f34536o == cVar.f34536o && this.f34537p == cVar.f34537p) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public boolean m36873f() {
            return this.f34531j != null;
        }

        /* JADX INFO: renamed from: g */
        public c m36874g(Object obj, C7843A c7843a, Object obj2, long j8, long j9, long j10, boolean z8, boolean z9, C7843A.g gVar, long j11, long j12, int i8, int i9, long j13) {
            C7843A.h hVar;
            this.f34522a = obj;
            this.f34524c = c7843a != null ? c7843a : f34513r;
            this.f34523b = (c7843a == null || (hVar = c7843a.f34189b) == null) ? null : hVar.f34291h;
            this.f34525d = obj2;
            this.f34526e = j8;
            this.f34527f = j9;
            this.f34528g = j10;
            this.f34529h = z8;
            this.f34530i = z9;
            this.f34531j = gVar;
            this.f34533l = j11;
            this.f34534m = j12;
            this.f34535n = i8;
            this.f34536o = i9;
            this.f34537p = j13;
            this.f34532k = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((217 + this.f34522a.hashCode()) * 31) + this.f34524c.hashCode()) * 31;
            Object obj = this.f34525d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            C7843A.g gVar = this.f34531j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j8 = this.f34526e;
            int i8 = (iHashCode3 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
            long j9 = this.f34527f;
            int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
            long j10 = this.f34528g;
            int i10 = (((((((i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + (this.f34529h ? 1 : 0)) * 31) + (this.f34530i ? 1 : 0)) * 31) + (this.f34532k ? 1 : 0)) * 31;
            long j11 = this.f34533l;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f34534m;
            int i12 = (((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f34535n) * 31) + this.f34536o) * 31;
            long j13 = this.f34537p;
            return i12 + ((int) (j13 ^ (j13 >>> 32)));
        }
    }

    protected AbstractC7856N() {
    }

    /* JADX INFO: renamed from: a */
    public int mo2855a(boolean z8) {
        return m36846q() ? -1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo2856b(Object obj);

    /* JADX INFO: renamed from: c */
    public int mo2857c(boolean z8) {
        if (m36846q()) {
            return -1;
        }
        return mo9640p() - 1;
    }

    /* JADX INFO: renamed from: d */
    public final int m36841d(int i8, b bVar, c cVar, int i9, boolean z8) {
        int i10 = m36842f(i8, bVar).f34501c;
        if (m36845n(i10, cVar).f34536o != i8) {
            return i8 + 1;
        }
        int iMo2858e = mo2858e(i10, i9, z8);
        if (iMo2858e == -1) {
            return -1;
        }
        return m36845n(iMo2858e, cVar).f34535n;
    }

    /* JADX INFO: renamed from: e */
    public int mo2858e(int i8, int i9, boolean z8) {
        if (i9 == 0) {
            if (i8 == mo2857c(z8)) {
                return -1;
            }
            return i8 + 1;
        }
        if (i9 == 1) {
            return i8;
        }
        if (i9 == 2) {
            return i8 == mo2857c(z8) ? mo2855a(z8) : i8 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int iMo2857c;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC7856N)) {
            return false;
        }
        AbstractC7856N abstractC7856N = (AbstractC7856N) obj;
        if (abstractC7856N.mo9640p() != mo9640p() || abstractC7856N.mo9639i() != mo9639i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i8 = 0; i8 < mo9640p(); i8++) {
            if (!m36845n(i8, cVar).equals(abstractC7856N.m36845n(i8, cVar2))) {
                return false;
            }
        }
        for (int i9 = 0; i9 < mo9639i(); i9++) {
            if (!mo2859g(i9, bVar, true).equals(abstractC7856N.mo2859g(i9, bVar2, true))) {
                return false;
            }
        }
        int iMo2855a = mo2855a(true);
        if (iMo2855a != abstractC7856N.mo2855a(true) || (iMo2857c = mo2857c(true)) != abstractC7856N.mo2857c(true)) {
            return false;
        }
        while (iMo2855a != iMo2857c) {
            int iMo2858e = mo2858e(iMo2855a, 0, true);
            if (iMo2858e != abstractC7856N.mo2858e(iMo2855a, 0, true)) {
                return false;
            }
            iMo2855a = iMo2858e;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final b m36842f(int i8, b bVar) {
        return mo2859g(i8, bVar, false);
    }

    /* JADX INFO: renamed from: g */
    public abstract b mo2859g(int i8, b bVar, boolean z8);

    /* JADX INFO: renamed from: h */
    public b mo2860h(Object obj, b bVar) {
        return mo2859g(mo2856b(obj), bVar, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int iMo9640p = 217 + mo9640p();
        for (int i8 = 0; i8 < mo9640p(); i8++) {
            iMo9640p = (iMo9640p * 31) + m36845n(i8, cVar).hashCode();
        }
        int iMo9639i = (iMo9640p * 31) + mo9639i();
        for (int i9 = 0; i9 < mo9639i(); i9++) {
            iMo9639i = (iMo9639i * 31) + mo2859g(i9, bVar, true).hashCode();
        }
        int iMo2855a = mo2855a(true);
        while (iMo2855a != -1) {
            iMo9639i = (iMo9639i * 31) + iMo2855a;
            iMo2855a = mo2858e(iMo2855a, 0, true);
        }
        return iMo9639i;
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo9639i();

    /* JADX INFO: renamed from: j */
    public final Pair m36843j(c cVar, b bVar, int i8, long j8) {
        return (Pair) AbstractC1315o.m5662p(m36844k(cVar, bVar, i8, j8, 0L));
    }

    /* JADX INFO: renamed from: k */
    public final Pair m36844k(c cVar, b bVar, int i8, long j8, long j9) {
        AbstractC1315o.m5660n(i8, mo9640p());
        mo2863o(i8, cVar, j9);
        if (j8 == -9223372036854775807L) {
            j8 = cVar.m36870c();
            if (j8 == -9223372036854775807L) {
                return null;
            }
        }
        int i9 = cVar.f34535n;
        m36842f(i9, bVar);
        while (i9 < cVar.f34536o && bVar.f34503e != j8) {
            int i10 = i9 + 1;
            if (m36842f(i10, bVar).f34503e > j8) {
                break;
            }
            i9 = i10;
        }
        mo2859g(i9, bVar, true);
        long jMin = j8 - bVar.f34503e;
        long j10 = bVar.f34502d;
        if (j10 != -9223372036854775807L) {
            jMin = Math.min(jMin, j10 - 1);
        }
        return Pair.create(AbstractC1315o.m5662p(bVar.f34500b), Long.valueOf(Math.max(0L, jMin)));
    }

    /* JADX INFO: renamed from: l */
    public int mo2861l(int i8, int i9, boolean z8) {
        if (i9 == 0) {
            if (i8 == mo2855a(z8)) {
                return -1;
            }
            return i8 - 1;
        }
        if (i9 == 1) {
            return i8;
        }
        if (i9 == 2) {
            return i8 == mo2855a(z8) ? mo2857c(z8) : i8 - 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: m */
    public abstract Object mo2862m(int i8);

    /* JADX INFO: renamed from: n */
    public final c m36845n(int i8, c cVar) {
        return mo2863o(i8, cVar, 0L);
    }

    /* JADX INFO: renamed from: o */
    public abstract c mo2863o(int i8, c cVar, long j8);

    /* JADX INFO: renamed from: p */
    public abstract int mo9640p();

    /* JADX INFO: renamed from: q */
    public final boolean m36846q() {
        return mo9640p() == 0;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m36847r(int i8, b bVar, c cVar, int i9, boolean z8) {
        return m36841d(i8, bVar, cVar, i9, z8) == -1;
    }
}
