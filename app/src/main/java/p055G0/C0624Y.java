package p055G0;

import p010B0.AbstractC0144e0;
import p010B0.InterfaceC0149h;
import p463y0.C7851I;

/* JADX INFO: renamed from: G0.Y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0624Y implements InterfaceC0616P {

    /* JADX INFO: renamed from: n */
    private final InterfaceC0149h f2515n;

    /* JADX INFO: renamed from: o */
    private boolean f2516o;

    /* JADX INFO: renamed from: p */
    private long f2517p;

    /* JADX INFO: renamed from: q */
    private long f2518q;

    /* JADX INFO: renamed from: r */
    private C7851I f2519r = C7851I.f34452d;

    public C0624Y(InterfaceC0149h interfaceC0149h) {
        this.f2515n = interfaceC0149h;
    }

    /* JADX INFO: renamed from: a */
    public void m2845a(long j8) {
        this.f2517p = j8;
        if (this.f2516o) {
            this.f2518q = this.f2515n.mo245c();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m2846b() {
        if (this.f2516o) {
            return;
        }
        this.f2518q = this.f2515n.mo245c();
        this.f2516o = true;
    }

    /* JADX INFO: renamed from: c */
    public void m2847c() {
        if (this.f2516o) {
            m2845a(mo2814j());
            this.f2516o = false;
        }
    }

    @Override // p055G0.InterfaceC0616P
    /* JADX INFO: renamed from: d */
    public void mo2812d(C7851I c7851i) {
        if (this.f2516o) {
            m2845a(mo2814j());
        }
        this.f2519r = c7851i;
    }

    @Override // p055G0.InterfaceC0616P
    /* JADX INFO: renamed from: e */
    public C7851I mo2813e() {
        return this.f2519r;
    }

    @Override // p055G0.InterfaceC0616P
    /* JADX INFO: renamed from: j */
    public long mo2814j() {
        long j8 = this.f2517p;
        if (!this.f2516o) {
            return j8;
        }
        long jMo245c = this.f2515n.mo245c() - this.f2518q;
        C7851I c7851i = this.f2519r;
        return j8 + (c7851i.f34455a == 1.0f ? AbstractC0144e0.m365W0(jMo245c) : c7851i.m36775a(jMo245c));
    }

    @Override // p055G0.InterfaceC0616P
    /* JADX INFO: renamed from: y */
    public /* synthetic */ boolean mo2815y() {
        return AbstractC0615O.m2811a(this);
    }
}
