package p463y0;

import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.List;
import java.util.Objects;
import p001A0.C0005c;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: y0.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7852J {

    /* JADX INFO: renamed from: y0.J$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: b */
        public static final b f34458b = new a().m36803e();

        /* JADX INFO: renamed from: c */
        private static final String f34459c = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: a */
        private final C7887v f34460a;

        /* JADX INFO: renamed from: y0.J$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: b */
            private static final C7887v f34461b = new C7887v.b().m37031c(16, 17, 18, 21, 22, 23, 28, 30).m37033e();

            /* JADX INFO: renamed from: c */
            private static final C7887v f34462c = new C7887v.b().m37031c(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32).m37033e();

            /* JADX INFO: renamed from: a */
            private final C7887v.b f34463a = new C7887v.b();

            /* JADX INFO: renamed from: a */
            public a m36799a(int i8) {
                this.f34463a.m37029a(i8);
                return this;
            }

            /* JADX INFO: renamed from: b */
            public a m36800b(b bVar) {
                this.f34463a.m37030b(bVar.f34460a);
                return this;
            }

            /* JADX INFO: renamed from: c */
            public a m36801c(int... iArr) {
                this.f34463a.m37031c(iArr);
                return this;
            }

            /* JADX INFO: renamed from: d */
            public a m36802d(int i8, boolean z8) {
                this.f34463a.m37032d(i8, z8);
                return this;
            }

            /* JADX INFO: renamed from: e */
            public b m36803e() {
                return new b(this.f34463a.m37033e());
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m36798b(int i8) {
            return this.f34460a.m37025a(i8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f34460a.equals(((b) obj).f34460a);
            }
            return false;
        }

        public int hashCode() {
            return this.f34460a.hashCode();
        }

        private b(C7887v c7887v) {
            this.f34460a = c7887v;
        }
    }

    /* JADX INFO: renamed from: y0.J$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private final C7887v f34464a;

        public c(C7887v c7887v) {
            this.f34464a = c7887v;
        }

        /* JADX INFO: renamed from: a */
        public boolean m36804a(int... iArr) {
            return this.f34464a.m37026b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f34464a.equals(((c) obj).f34464a);
            }
            return false;
        }

        public int hashCode() {
            return this.f34464a.hashCode();
        }
    }

    /* JADX INFO: renamed from: y0.J$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
        /* JADX INFO: renamed from: C */
        void mo205C(int i8);

        /* JADX INFO: renamed from: E */
        void mo206E(boolean z8);

        /* JADX INFO: renamed from: F */
        void mo207F(int i8);

        /* JADX INFO: renamed from: H */
        void mo208H(C7883r c7883r);

        /* JADX INFO: renamed from: I */
        void mo209I(AbstractC7856N abstractC7856N, int i8);

        /* JADX INFO: renamed from: J */
        void mo210J(boolean z8);

        /* JADX INFO: renamed from: K */
        void mo211K(float f9);

        /* JADX INFO: renamed from: L */
        void mo212L(e eVar, e eVar2, int i8);

        /* JADX INFO: renamed from: M */
        void mo213M(int i8);

        /* JADX INFO: renamed from: Q */
        void mo214Q(boolean z8);

        /* JADX INFO: renamed from: T */
        void mo215T(C7843A c7843a, int i8);

        /* JADX INFO: renamed from: V */
        void mo216V(C7845C c7845c);

        /* JADX INFO: renamed from: X */
        void mo217X(InterfaceC7852J interfaceC7852J, c cVar);

        /* JADX INFO: renamed from: Y */
        void mo218Y(int i8, boolean z8);

        /* JADX INFO: renamed from: Z */
        void mo219Z(boolean z8, int i8);

        /* JADX INFO: renamed from: a */
        void mo220a(C7864W c7864w);

        /* JADX INFO: renamed from: a0 */
        void mo221a0(AbstractC7850H abstractC7850H);

        /* JADX INFO: renamed from: d0 */
        void mo222d0(b bVar);

        /* JADX INFO: renamed from: e */
        void mo223e(int i8);

        /* JADX INFO: renamed from: e0 */
        void mo224e0(C7860S c7860s);

        /* JADX INFO: renamed from: f */
        void mo225f(boolean z8);

        /* JADX INFO: renamed from: g0 */
        void mo226g0(int i8);

        /* JADX INFO: renamed from: h0 */
        void mo227h0();

        /* JADX INFO: renamed from: i */
        void mo228i(C7851I c7851i);

        /* JADX INFO: renamed from: j */
        void mo229j(C7847E c7847e);

        /* JADX INFO: renamed from: j0 */
        void mo230j0(AbstractC7850H abstractC7850H);

        /* JADX INFO: renamed from: p0 */
        void mo231p0(boolean z8, int i8);

        /* JADX INFO: renamed from: s */
        void mo232s(List list);

        /* JADX INFO: renamed from: s0 */
        void mo233s0(C7859Q c7859q);

        /* JADX INFO: renamed from: t0 */
        void mo234t0(int i8, int i9);

        /* JADX INFO: renamed from: u */
        void mo235u(C0005c c0005c);

        /* JADX INFO: renamed from: v0 */
        void mo236v0(boolean z8);
    }

    /* JADX INFO: renamed from: y0.J$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class e {

        /* JADX INFO: renamed from: k */
        static final String f34465k = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: l */
        private static final String f34466l = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: m */
        static final String f34467m = AbstractC0144e0.m337I0(2);

        /* JADX INFO: renamed from: n */
        static final String f34468n = AbstractC0144e0.m337I0(3);

        /* JADX INFO: renamed from: o */
        static final String f34469o = AbstractC0144e0.m337I0(4);

        /* JADX INFO: renamed from: p */
        private static final String f34470p = AbstractC0144e0.m337I0(5);

        /* JADX INFO: renamed from: q */
        private static final String f34471q = AbstractC0144e0.m337I0(6);

        /* JADX INFO: renamed from: a */
        public final Object f34472a;

        /* JADX INFO: renamed from: b */
        public final int f34473b;

        /* JADX INFO: renamed from: c */
        public final int f34474c;

        /* JADX INFO: renamed from: d */
        public final C7843A f34475d;

        /* JADX INFO: renamed from: e */
        public final Object f34476e;

        /* JADX INFO: renamed from: f */
        public final int f34477f;

        /* JADX INFO: renamed from: g */
        public final long f34478g;

        /* JADX INFO: renamed from: h */
        public final long f34479h;

        /* JADX INFO: renamed from: i */
        public final int f34480i;

        /* JADX INFO: renamed from: j */
        public final int f34481j;

        public e(Object obj, int i8, C7843A c7843a, Object obj2, int i9, long j8, long j9, int i10, int i11) {
            AbstractC1315o.m5650d(i8 >= 0);
            AbstractC1315o.m5650d(i9 >= 0);
            this.f34472a = obj;
            this.f34473b = i8;
            this.f34474c = i8;
            this.f34475d = c7843a;
            this.f34476e = obj2;
            this.f34477f = i9;
            this.f34478g = j8;
            this.f34479h = j9;
            this.f34480i = i10;
            this.f34481j = i11;
        }

        /* JADX INFO: renamed from: a */
        public boolean m36805a(e eVar) {
            return this.f34474c == eVar.f34474c && this.f34477f == eVar.f34477f && this.f34478g == eVar.f34478g && this.f34479h == eVar.f34479h && this.f34480i == eVar.f34480i && this.f34481j == eVar.f34481j && Objects.equals(this.f34475d, eVar.f34475d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (m36805a(eVar) && Objects.equals(this.f34472a, eVar.f34472a) && Objects.equals(this.f34476e, eVar.f34476e)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f34472a, Integer.valueOf(this.f34474c), this.f34475d, this.f34476e, Integer.valueOf(this.f34477f), Long.valueOf(this.f34478g), Long.valueOf(this.f34479h), Integer.valueOf(this.f34480i), Integer.valueOf(this.f34481j));
        }

        public String toString() {
            String str = "mediaItem=" + this.f34474c + ", period=" + this.f34477f + ", pos=" + this.f34478g;
            if (this.f34480i == -1) {
                return str;
            }
            return str + ", contentPos=" + this.f34479h + ", adGroup=" + this.f34480i + ", ad=" + this.f34481j;
        }
    }

    /* JADX INFO: renamed from: A */
    void mo36777A();

    /* JADX INFO: renamed from: B */
    void mo19353B(List list, boolean z8);

    /* JADX INFO: renamed from: C */
    boolean mo36778C();

    /* JADX INFO: renamed from: D */
    int mo19354D();

    /* JADX INFO: renamed from: E */
    void mo19356E(SurfaceView surfaceView);

    /* JADX INFO: renamed from: F */
    void mo36779F(long j8);

    /* JADX INFO: renamed from: G */
    void mo19357G(int i8, int i9);

    /* JADX INFO: renamed from: H */
    void mo36780H();

    /* JADX INFO: renamed from: I */
    AbstractC7850H mo19358I();

    /* JADX INFO: renamed from: J */
    void mo19359J(boolean z8);

    /* JADX INFO: renamed from: K */
    long mo19360K();

    /* JADX INFO: renamed from: L */
    long mo19361L();

    /* JADX INFO: renamed from: M */
    void mo19362M(d dVar);

    /* JADX INFO: renamed from: N */
    long mo19364N();

    /* JADX INFO: renamed from: O */
    boolean mo36781O();

    /* JADX INFO: renamed from: Q */
    int mo19366Q();

    /* JADX INFO: renamed from: S */
    C7860S mo19368S();

    /* JADX INFO: renamed from: T */
    boolean mo36782T();

    /* JADX INFO: renamed from: U */
    C0005c mo19369U();

    /* JADX INFO: renamed from: V */
    int mo19370V();

    /* JADX INFO: renamed from: W */
    int mo19371W();

    /* JADX INFO: renamed from: X */
    boolean mo36783X(int i8);

    /* JADX INFO: renamed from: Y */
    void mo19373Y(int i8);

    /* JADX INFO: renamed from: Z */
    void mo19374Z(SurfaceView surfaceView);

    /* JADX INFO: renamed from: a */
    void mo19375a();

    /* JADX INFO: renamed from: a0 */
    boolean mo36784a0();

    /* JADX INFO: renamed from: b0 */
    int mo19376b0();

    /* JADX INFO: renamed from: c */
    boolean mo19377c();

    /* JADX INFO: renamed from: c0 */
    int mo19378c0();

    /* JADX INFO: renamed from: d */
    void mo19380d(C7851I c7851i);

    /* JADX INFO: renamed from: d0 */
    void mo36785d0(C7843A c7843a);

    /* JADX INFO: renamed from: e */
    C7851I mo19382e();

    /* JADX INFO: renamed from: e0 */
    AbstractC7856N mo19383e0();

    /* JADX INFO: renamed from: f */
    void mo19384f(float f9);

    /* JADX INFO: renamed from: f0 */
    Looper mo19385f0();

    /* JADX INFO: renamed from: g */
    void mo36786g();

    /* JADX INFO: renamed from: g0 */
    boolean mo19386g0();

    long getCurrentPosition();

    long getDuration();

    /* JADX INFO: renamed from: h */
    void mo36787h(float f9);

    /* JADX INFO: renamed from: h0 */
    C7859Q mo19387h0();

    /* JADX INFO: renamed from: i */
    long mo36788i();

    /* JADX INFO: renamed from: i0 */
    long mo19388i0();

    boolean isPlaying();

    /* JADX INFO: renamed from: j */
    long mo19390j();

    /* JADX INFO: renamed from: j0 */
    void mo36789j0();

    /* JADX INFO: renamed from: k */
    void mo36790k(int i8, long j8);

    /* JADX INFO: renamed from: k0 */
    void mo36791k0();

    /* JADX INFO: renamed from: l */
    b mo19391l();

    /* JADX INFO: renamed from: l0 */
    void mo19392l0(TextureView textureView);

    /* JADX INFO: renamed from: m0 */
    void mo36792m0();

    /* JADX INFO: renamed from: n */
    boolean mo19393n();

    /* JADX INFO: renamed from: n0 */
    C7845C mo19394n0();

    /* JADX INFO: renamed from: o */
    void mo36793o();

    /* JADX INFO: renamed from: o0 */
    long mo19395o0();

    /* JADX INFO: renamed from: p */
    C7843A mo36794p();

    /* JADX INFO: renamed from: p0 */
    boolean mo36795p0();

    void pause();

    /* JADX INFO: renamed from: q */
    void mo19396q(boolean z8);

    /* JADX INFO: renamed from: r */
    void mo19397r(C7859Q c7859q);

    /* JADX INFO: renamed from: s */
    long mo19398s();

    void stop();

    /* JADX INFO: renamed from: t */
    void mo19399t(d dVar);

    /* JADX INFO: renamed from: u */
    long mo36796u();

    /* JADX INFO: renamed from: v */
    int mo19400v();

    /* JADX INFO: renamed from: w */
    void mo19402w(TextureView textureView);

    /* JADX INFO: renamed from: x */
    C7864W mo19403x();

    /* JADX INFO: renamed from: z */
    float mo19406z();
}
