package p229Z3;

import android.os.Bundle;

/* JADX INFO: renamed from: Z3.a0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC3085a0 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractC3093g f12773n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f12774o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ C3087b0 f12775p;

    RunnableC3085a0(C3087b0 c3087b0, AbstractC3093g abstractC3093g, String str) {
        this.f12773n = abstractC3093g;
        this.f12774o = str;
        this.f12775p = c3087b0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        C3087b0 c3087b0 = this.f12775p;
        if (c3087b0.f12781b > 0) {
            AbstractC3093g abstractC3093g = this.f12773n;
            if (c3087b0.f12782c != null) {
                bundle = c3087b0.f12782c.getBundle(this.f12774o);
            } else {
                bundle = null;
            }
            abstractC3093g.mo14083f(bundle);
        }
        if (this.f12775p.f12781b >= 2) {
            this.f12773n.mo14085j();
        }
        if (this.f12775p.f12781b >= 3) {
            this.f12773n.mo14163h();
        }
        if (this.f12775p.f12781b >= 4) {
            this.f12773n.mo14086k();
        }
        if (this.f12775p.f12781b >= 5) {
            this.f12773n.m14162g();
        }
    }
}
