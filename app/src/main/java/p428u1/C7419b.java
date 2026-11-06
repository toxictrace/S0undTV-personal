package p428u1;

import java.util.Arrays;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC2986A;
import p226Z0.AbstractC3039z;
import p226Z0.C2987B;
import p226Z0.C2988C;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: u1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7419b extends AbstractC7426i {

    /* JADX INFO: renamed from: n */
    private C2988C f32176n;

    /* JADX INFO: renamed from: o */
    private a f32177o;

    /* JADX INFO: renamed from: u1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC7424g {

        /* JADX INFO: renamed from: a */
        private C2988C f32178a;

        /* JADX INFO: renamed from: b */
        private C2988C.a f32179b;

        /* JADX INFO: renamed from: c */
        private long f32180c = -1;

        /* JADX INFO: renamed from: d */
        private long f32181d = -1;

        public a(C2988C c2988c, C2988C.a aVar) {
            this.f32178a = c2988c;
            this.f32179b = aVar;
        }

        @Override // p428u1.InterfaceC7424g
        /* JADX INFO: renamed from: a */
        public long mo34944a(InterfaceC3033t interfaceC3033t) {
            long j8 = this.f32181d;
            if (j8 < 0) {
                return -1L;
            }
            long j9 = -(j8 + 2);
            this.f32181d = -1L;
            return j9;
        }

        @Override // p428u1.InterfaceC7424g
        /* JADX INFO: renamed from: b */
        public InterfaceC3002Q mo34945b() {
            AbstractC1315o.m5667u(this.f32180c != -1);
            return new C2987B(this.f32178a, this.f32180c);
        }

        @Override // p428u1.InterfaceC7424g
        /* JADX INFO: renamed from: c */
        public void mo34946c(long j8) {
            long[] jArr = this.f32179b.f12486a;
            this.f32181d = jArr[AbstractC0144e0.m393h(jArr, j8, true, true)];
        }

        /* JADX INFO: renamed from: d */
        public void m34955d(long j8) {
            this.f32180c = j8;
        }
    }

    C7419b() {
    }

    /* JADX INFO: renamed from: n */
    private int m34949n(C0118I c0118i) {
        int i8 = (c0118i.m175g()[2] & 255) >> 4;
        if (i8 == 6 || i8 == 7) {
            c0118i.m180j0(4);
            c0118i.m170c0();
        }
        int iM14026k = AbstractC3039z.m14026k(c0118i, i8);
        c0118i.m179i0(0);
        return iM14026k;
    }

    /* JADX INFO: renamed from: o */
    private static boolean m34950o(byte[] bArr) {
        return bArr[0] == -1;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m34951p(C0118I c0118i) {
        return c0118i.m167b() >= 5 && c0118i.m159T() == 127 && c0118i.m161V() == 1179402563;
    }

    @Override // p428u1.AbstractC7426i
    /* JADX INFO: renamed from: f */
    protected long mo34952f(C0118I c0118i) {
        if (m34950o(c0118i.m175g())) {
            return m34949n(c0118i);
        }
        return -1L;
    }

    @Override // p428u1.AbstractC7426i
    /* JADX INFO: renamed from: h */
    protected boolean mo34953h(C0118I c0118i, long j8, AbstractC7426i.b bVar) {
        byte[] bArrM175g = c0118i.m175g();
        C2988C c2988c = this.f32176n;
        if (c2988c == null) {
            C2988C c2988c2 = new C2988C(bArrM175g, 17);
            this.f32176n = c2988c2;
            bVar.f32218a = c2988c2.m13822g(Arrays.copyOfRange(bArrM175g, 9, c0118i.m182l()), null).m37038b().m37112c0("audio/ogg").m37104U();
            return true;
        }
        if ((bArrM175g[0] & 127) == 3) {
            C2988C.a aVarM13809f = AbstractC2986A.m13809f(c0118i);
            C2988C c2988cM13818b = c2988c.m13818b(aVarM13809f);
            this.f32176n = c2988cM13818b;
            this.f32177o = new a(c2988cM13818b, aVarM13809f);
            return true;
        }
        if (!m34950o(bArrM175g)) {
            return true;
        }
        a aVar = this.f32177o;
        if (aVar != null) {
            aVar.m34955d(j8);
            bVar.f32219b = this.f32177o;
        }
        AbstractC1315o.m5662p(bVar.f32218a);
        return false;
    }

    @Override // p428u1.AbstractC7426i
    /* JADX INFO: renamed from: l */
    protected void mo34954l(boolean z8) {
        super.mo34954l(z8);
        if (z8) {
            this.f32176n = null;
            this.f32177o = null;
        }
    }
}
