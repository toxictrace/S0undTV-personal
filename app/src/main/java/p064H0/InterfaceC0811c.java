package p064H0;

import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import p001A0.C0005c;
import p055G0.C0627c;
import p055G0.C0628d;
import p073I0.InterfaceC1037M;
import p082J0.C1199Q;
import p086J4.AbstractC1315o;
import p145Q0.C2034B;
import p145Q0.C2102y;
import p145Q0.InterfaceC2039G;
import p463y0.AbstractC7850H;
import p463y0.AbstractC7856N;
import p463y0.C7843A;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7851I;
import p463y0.C7859Q;
import p463y0.C7860S;
import p463y0.C7864W;
import p463y0.C7883r;
import p463y0.C7887v;
import p463y0.C7889x;
import p463y0.InterfaceC7852J;

/* JADX INFO: renamed from: H0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0811c {

    /* JADX INFO: renamed from: H0.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f3343a;

        /* JADX INFO: renamed from: b */
        public final AbstractC7856N f3344b;

        /* JADX INFO: renamed from: c */
        public final int f3345c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC2039G.b f3346d;

        /* JADX INFO: renamed from: e */
        public final long f3347e;

        /* JADX INFO: renamed from: f */
        public final AbstractC7856N f3348f;

        /* JADX INFO: renamed from: g */
        public final int f3349g;

        /* JADX INFO: renamed from: h */
        public final InterfaceC2039G.b f3350h;

        /* JADX INFO: renamed from: i */
        public final long f3351i;

        /* JADX INFO: renamed from: j */
        public final long f3352j;

        public a(long j8, AbstractC7856N abstractC7856N, int i8, InterfaceC2039G.b bVar, long j9, AbstractC7856N abstractC7856N2, int i9, InterfaceC2039G.b bVar2, long j10, long j11) {
            this.f3343a = j8;
            this.f3344b = abstractC7856N;
            this.f3345c = i8;
            this.f3346d = bVar;
            this.f3347e = j9;
            this.f3348f = abstractC7856N2;
            this.f3349g = i9;
            this.f3350h = bVar2;
            this.f3351i = j10;
            this.f3352j = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f3343a == aVar.f3343a && this.f3345c == aVar.f3345c && this.f3347e == aVar.f3347e && this.f3349g == aVar.f3349g && this.f3351i == aVar.f3351i && this.f3352j == aVar.f3352j && Objects.equals(this.f3344b, aVar.f3344b) && Objects.equals(this.f3346d, aVar.f3346d) && Objects.equals(this.f3348f, aVar.f3348f) && Objects.equals(this.f3350h, aVar.f3350h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f3343a), this.f3344b, Integer.valueOf(this.f3345c), this.f3346d, Long.valueOf(this.f3347e), this.f3348f, Integer.valueOf(this.f3349g), this.f3350h, Long.valueOf(this.f3351i), Long.valueOf(this.f3352j));
        }
    }

    /* JADX INFO: renamed from: H0.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final C7887v f3353a;

        /* JADX INFO: renamed from: b */
        private final SparseArray f3354b;

        public b(C7887v c7887v, SparseArray sparseArray) {
            this.f3353a = c7887v;
            SparseArray sparseArray2 = new SparseArray(c7887v.m37028d());
            for (int i8 = 0; i8 < c7887v.m37028d(); i8++) {
                int iM37027c = c7887v.m37027c(i8);
                sparseArray2.append(iM37027c, (a) AbstractC1315o.m5662p((a) sparseArray.get(iM37027c)));
            }
            this.f3354b = sparseArray2;
        }

        /* JADX INFO: renamed from: a */
        public boolean m3776a(int i8) {
            return this.f3353a.m37025a(i8);
        }

        /* JADX INFO: renamed from: b */
        public int m3777b(int i8) {
            return this.f3353a.m37027c(i8);
        }

        /* JADX INFO: renamed from: c */
        public a m3778c(int i8) {
            return (a) AbstractC1315o.m5662p((a) this.f3354b.get(i8));
        }

        /* JADX INFO: renamed from: d */
        public int m3779d() {
            return this.f3353a.m37028d();
        }
    }

    /* JADX INFO: renamed from: A */
    void mo3558A(a aVar, int i8, long j8, long j9);

    /* JADX INFO: renamed from: B */
    void mo3559B(a aVar, C7859Q c7859q);

    /* JADX INFO: renamed from: C */
    void mo3560C(a aVar, int i8);

    /* JADX INFO: renamed from: D */
    void mo3561D(a aVar, String str);

    /* JADX INFO: renamed from: E */
    void mo3562E(a aVar, Exception exc);

    /* JADX INFO: renamed from: F */
    void mo3563F(a aVar, int i8);

    /* JADX INFO: renamed from: G */
    void mo3564G(a aVar);

    /* JADX INFO: renamed from: H */
    void mo3565H(a aVar, int i8);

    /* JADX INFO: renamed from: I */
    void mo3566I(a aVar, float f9);

    /* JADX INFO: renamed from: J */
    void mo3567J(a aVar, C7889x c7889x, C0628d c0628d);

    /* JADX INFO: renamed from: K */
    void mo3568K(a aVar, Exception exc);

    /* JADX INFO: renamed from: L */
    void mo3569L(a aVar);

    /* JADX INFO: renamed from: M */
    void mo3570M(a aVar, C2102y c2102y, C2034B c2034b, int i8);

    /* JADX INFO: renamed from: N */
    void mo3571N(a aVar, int i8, int i9);

    /* JADX INFO: renamed from: P */
    void mo3574P(a aVar, InterfaceC1037M.c cVar);

    /* JADX INFO: renamed from: Q */
    void mo3575Q(a aVar, C7889x c7889x, C0628d c0628d);

    /* JADX INFO: renamed from: R */
    void mo3576R(a aVar, C0627c c0627c);

    /* JADX INFO: renamed from: S */
    void mo3577S(a aVar);

    /* JADX INFO: renamed from: T */
    void mo3578T(a aVar, AbstractC7850H abstractC7850H);

    /* JADX INFO: renamed from: U */
    void mo3579U(a aVar, int i8);

    /* JADX INFO: renamed from: V */
    void mo3580V(a aVar, long j8);

    /* JADX INFO: renamed from: W */
    void mo3581W(a aVar, boolean z8);

    /* JADX INFO: renamed from: X */
    void mo3582X(a aVar, int i8);

    /* JADX INFO: renamed from: Y */
    void mo3583Y(a aVar, C7860S c7860s);

    /* JADX INFO: renamed from: Z */
    void mo3584Z(a aVar, long j8, int i8);

    /* JADX INFO: renamed from: a */
    void mo3585a(a aVar, boolean z8);

    /* JADX INFO: renamed from: a0 */
    void mo3586a0(a aVar, int i8);

    /* JADX INFO: renamed from: b */
    void mo3587b(a aVar, C2102y c2102y, C2034B c2034b);

    /* JADX INFO: renamed from: c */
    void mo3589c(a aVar, C7883r c7883r);

    /* JADX INFO: renamed from: c0 */
    void mo3590c0(a aVar, AbstractC7850H abstractC7850H);

    /* JADX INFO: renamed from: d */
    void mo3591d(a aVar, C7843A c7843a, int i8);

    /* JADX INFO: renamed from: d0 */
    void mo3592d0(a aVar, InterfaceC7852J.b bVar);

    /* JADX INFO: renamed from: e */
    void mo3593e(a aVar, String str, long j8);

    /* JADX INFO: renamed from: e0 */
    void mo3594e0(a aVar, C7864W c7864w);

    /* JADX INFO: renamed from: f */
    void mo3595f(a aVar, String str);

    /* JADX INFO: renamed from: f0 */
    void mo3596f0(a aVar, int i8, int i9, int i10, float f9);

    /* JADX INFO: renamed from: g */
    void mo3597g(a aVar);

    /* JADX INFO: renamed from: g0 */
    void mo3598g0(a aVar, int i8, boolean z8);

    /* JADX INFO: renamed from: h */
    void mo3599h(a aVar, C7851I c7851i);

    /* JADX INFO: renamed from: h0 */
    void mo3600h0(a aVar, C2102y c2102y, C2034B c2034b);

    /* JADX INFO: renamed from: i */
    void mo3601i(a aVar, int i8);

    /* JADX INFO: renamed from: i0 */
    void mo3602i0(a aVar, boolean z8);

    /* JADX INFO: renamed from: j */
    void mo3603j(a aVar, InterfaceC1037M.c cVar);

    /* JADX INFO: renamed from: j0 */
    void mo3604j0(a aVar, C2034B c2034b);

    /* JADX INFO: renamed from: k */
    void mo3605k(a aVar, C7847E c7847e);

    /* JADX INFO: renamed from: k0 */
    void mo3606k0(a aVar, C0627c c0627c);

    /* JADX INFO: renamed from: l */
    void mo3607l(a aVar, boolean z8, int i8);

    /* JADX INFO: renamed from: l0 */
    void mo3608l0(a aVar, C7845C c7845c);

    /* JADX INFO: renamed from: m */
    void mo3609m(InterfaceC7852J interfaceC7852J, b bVar);

    /* JADX INFO: renamed from: m0 */
    void mo3610m0(a aVar, int i8, int i9, boolean z8);

    /* JADX INFO: renamed from: n */
    void mo3611n(a aVar, int i8, long j8);

    /* JADX INFO: renamed from: n0 */
    void mo3612n0(a aVar, boolean z8, int i8);

    /* JADX INFO: renamed from: o */
    void mo3613o(a aVar, String str, long j8, long j9);

    /* JADX INFO: renamed from: o0 */
    void mo3614o0(a aVar, String str, long j8);

    /* JADX INFO: renamed from: p */
    void mo3615p(a aVar, C2102y c2102y, C2034B c2034b);

    /* JADX INFO: renamed from: p0 */
    void mo3616p0(a aVar, boolean z8);

    /* JADX INFO: renamed from: q0 */
    void mo3618q0(a aVar, List list);

    /* JADX INFO: renamed from: r */
    void mo3619r(a aVar, C0627c c0627c);

    /* JADX INFO: renamed from: r0 */
    void mo3620r0(a aVar, C1199Q c1199q);

    /* JADX INFO: renamed from: s0 */
    void mo3622s0(a aVar, InterfaceC7852J.e eVar, InterfaceC7852J.e eVar2, int i8);

    /* JADX INFO: renamed from: t */
    void mo3623t(a aVar, String str, long j8, long j9);

    /* JADX INFO: renamed from: t0 */
    void mo3624t0(a aVar, boolean z8);

    /* JADX INFO: renamed from: u */
    void mo3625u(a aVar, C2102y c2102y, C2034B c2034b, IOException iOException, boolean z8);

    /* JADX INFO: renamed from: u0 */
    void mo3626u0(a aVar);

    /* JADX INFO: renamed from: v */
    void mo3627v(a aVar, int i8);

    /* JADX INFO: renamed from: v0 */
    void mo3628v0(a aVar, int i8, long j8, long j9);

    /* JADX INFO: renamed from: w */
    void mo3629w(a aVar, Object obj, long j8);

    /* JADX INFO: renamed from: w0 */
    void mo3630w0(a aVar, C0005c c0005c);

    /* JADX INFO: renamed from: x */
    void mo3631x(a aVar, Exception exc);

    /* JADX INFO: renamed from: x0 */
    void mo3632x0(a aVar, C0627c c0627c);

    /* JADX INFO: renamed from: y */
    void mo3633y(a aVar);

    /* JADX INFO: renamed from: y0 */
    void mo3634y0(a aVar, Exception exc);

    /* JADX INFO: renamed from: z */
    void mo3635z(a aVar, C2034B c2034b);

    /* JADX INFO: renamed from: z0 */
    void mo3636z0(a aVar);
}
