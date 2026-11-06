package p226Z0;

/* JADX INFO: renamed from: Z0.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3008X implements InterfaceC3034u {

    /* JADX INFO: renamed from: n */
    private final long f12547n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC3034u f12548o;

    /* JADX INFO: renamed from: Z0.X$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2990E {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC3002Q f12549b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC3002Q interfaceC3002Q, InterfaceC3002Q interfaceC3002Q2) {
            super(interfaceC3002Q);
            this.f12549b = interfaceC3002Q2;
        }

        @Override // p226Z0.AbstractC2990E, p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: f */
        public InterfaceC3002Q.a mo3956f(long j8) {
            InterfaceC3002Q.a aVarMo3956f = this.f12549b.mo3956f(j8);
            C3003S c3003s = aVarMo3956f.f12530a;
            C3003S c3003s2 = new C3003S(c3003s.f12535a, c3003s.f12536b + C3008X.this.f12547n);
            C3003S c3003s3 = aVarMo3956f.f12531b;
            return new InterfaceC3002Q.a(c3003s2, new C3003S(c3003s3.f12535a, c3003s3.f12536b + C3008X.this.f12547n));
        }
    }

    public C3008X(long j8, InterfaceC3034u interfaceC3034u) {
        this.f12547n = j8;
        this.f12548o = interfaceC3034u;
    }

    @Override // p226Z0.InterfaceC3034u
    /* JADX INFO: renamed from: n */
    public void mo9797n(InterfaceC3002Q interfaceC3002Q) {
        this.f12548o.mo9797n(new a(interfaceC3002Q, interfaceC3002Q));
    }

    @Override // p226Z0.InterfaceC3034u
    /* JADX INFO: renamed from: q */
    public void mo9798q() {
        this.f12548o.mo9798q();
    }

    @Override // p226Z0.InterfaceC3034u
    /* JADX INFO: renamed from: v */
    public InterfaceC3010Z mo9799v(int i8, int i9) {
        return this.f12548o.mo9799v(i8, i9);
    }
}
