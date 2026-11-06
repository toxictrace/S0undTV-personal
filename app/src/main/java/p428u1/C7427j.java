package p428u1;

import java.util.ArrayList;
import java.util.Arrays;
import p010B0.C0118I;
import p019C0.AbstractC0241n;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p226Z0.AbstractC3014b0;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: u1.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7427j extends AbstractC7426i {

    /* JADX INFO: renamed from: n */
    private a f32220n;

    /* JADX INFO: renamed from: o */
    private int f32221o;

    /* JADX INFO: renamed from: p */
    private boolean f32222p;

    /* JADX INFO: renamed from: q */
    private AbstractC0241n.c f32223q;

    /* JADX INFO: renamed from: r */
    private AbstractC0241n.a f32224r;

    /* JADX INFO: renamed from: u1.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC0241n.c f32225a;

        /* JADX INFO: renamed from: b */
        public final AbstractC0241n.a f32226b;

        /* JADX INFO: renamed from: c */
        public final byte[] f32227c;

        /* JADX INFO: renamed from: d */
        public final AbstractC0241n.b[] f32228d;

        /* JADX INFO: renamed from: e */
        public final int f32229e;

        public a(AbstractC0241n.c cVar, AbstractC0241n.a aVar, byte[] bArr, AbstractC0241n.b[] bVarArr, int i8) {
            this.f32225a = cVar;
            this.f32226b = aVar;
            this.f32227c = bArr;
            this.f32228d = bVarArr;
            this.f32229e = i8;
        }
    }

    C7427j() {
    }

    /* JADX INFO: renamed from: n */
    static void m34981n(C0118I c0118i, long j8) {
        if (c0118i.m169c() < c0118i.m182l() + 4) {
            c0118i.m174f0(Arrays.copyOf(c0118i.m175g(), c0118i.m182l() + 4));
        } else {
            c0118i.m178h0(c0118i.m182l() + 4);
        }
        byte[] bArrM175g = c0118i.m175g();
        bArrM175g[c0118i.m182l() - 4] = (byte) (j8 & 255);
        bArrM175g[c0118i.m182l() - 3] = (byte) ((j8 >>> 8) & 255);
        bArrM175g[c0118i.m182l() - 2] = (byte) ((j8 >>> 16) & 255);
        bArrM175g[c0118i.m182l() - 1] = (byte) ((j8 >>> 24) & 255);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m34982p(C0118I c0118i) {
        try {
            return AbstractC0241n.m976o(1, c0118i, true);
        } catch (C7849G unused) {
            return false;
        }
    }

    @Override // p428u1.AbstractC7426i
    /* JADX INFO: renamed from: e */
    protected void mo34978e(long j8) {
        super.mo34978e(j8);
        this.f32222p = j8 != 0;
        AbstractC0241n.c cVar = this.f32223q;
        this.f32221o = cVar != null ? cVar.f898g : 0;
    }

    @Override // p428u1.AbstractC7426i
    /* JADX INFO: renamed from: f */
    protected long mo34952f(C0118I c0118i) {
        if ((c0118i.m175g()[0] & 1) == 1) {
            return -1L;
        }
        a aVar = (a) AbstractC1315o.m5662p(this.f32220n);
        int iM962a = AbstractC0241n.m962a(c0118i.m175g()[0], aVar.f32225a, aVar.f32228d);
        long jM963b = AbstractC0241n.m963b(iM962a, this.f32221o, this.f32222p);
        m34981n(c0118i, jM963b);
        this.f32222p = true;
        this.f32221o = iM962a;
        return jM963b;
    }

    @Override // p428u1.AbstractC7426i
    /* JADX INFO: renamed from: h */
    protected boolean mo34953h(C0118I c0118i, long j8, AbstractC7426i.b bVar) throws C7849G {
        if (this.f32220n != null) {
            AbstractC1315o.m5662p(bVar.f32218a);
            return false;
        }
        a aVarM34983o = m34983o(c0118i);
        this.f32220n = aVarM34983o;
        if (aVarM34983o == null) {
            return true;
        }
        AbstractC0241n.c cVar = aVarM34983o.f32225a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f901j);
        arrayList.add(aVarM34983o.f32227c);
        bVar.f32218a = new C7889x.b().m37112c0("audio/ogg").m37095G0("audio/vorbis").m37107X(cVar.f896e).m37089A0(cVar.f895d).m37108Y(cVar.f893b).m37096H0(cVar.f894c).m37126q0(arrayList).m37133x0(AbstractC3014b0.m13893b(AbstractC1451w.m6730y(aVarM34983o.f32226b.f886b))).m37104U();
        return true;
    }

    @Override // p428u1.AbstractC7426i
    /* JADX INFO: renamed from: l */
    protected void mo34954l(boolean z8) {
        super.mo34954l(z8);
        if (z8) {
            this.f32220n = null;
            this.f32223q = null;
            this.f32224r = null;
        }
        this.f32221o = 0;
        this.f32222p = false;
    }

    /* JADX INFO: renamed from: o */
    a m34983o(C0118I c0118i) throws C7849G {
        AbstractC0241n.c cVar = this.f32223q;
        if (cVar == null) {
            this.f32223q = AbstractC0241n.m973l(c0118i);
            return null;
        }
        AbstractC0241n.a aVar = this.f32224r;
        if (aVar == null) {
            this.f32224r = AbstractC0241n.m971j(c0118i);
            return null;
        }
        byte[] bArr = new byte[c0118i.m182l()];
        System.arraycopy(c0118i.m175g(), 0, bArr, 0, c0118i.m182l());
        AbstractC0241n.b[] bVarArrM974m = AbstractC0241n.m974m(c0118i, cVar.f893b);
        return new a(cVar, aVar, bArr, bVarArrM974m, AbstractC0241n.m964c(bVarArrM974m.length - 1));
    }
}
