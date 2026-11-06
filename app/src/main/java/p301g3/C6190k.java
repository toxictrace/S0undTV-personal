package p301g3;

import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.InterfaceC3778C;
import androidx.lifecycle.InterfaceC3819p;
import androidx.lifecycle.InterfaceC3820q;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: g3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6190k implements InterfaceC6189j, InterfaceC3819p {

    /* JADX INFO: renamed from: n */
    private final Set f27774n = new HashSet();

    /* JADX INFO: renamed from: o */
    private final AbstractC3816m f27775o;

    C6190k(AbstractC3816m abstractC3816m) {
        this.f27775o = abstractC3816m;
        abstractC3816m.mo19017a(this);
    }

    @Override // p301g3.InterfaceC6189j
    /* JADX INFO: renamed from: d */
    public void mo30867d(InterfaceC6191l interfaceC6191l) {
        this.f27774n.remove(interfaceC6191l);
    }

    @Override // p301g3.InterfaceC6189j
    /* JADX INFO: renamed from: e */
    public void mo30868e(InterfaceC6191l interfaceC6191l) {
        this.f27774n.add(interfaceC6191l);
        if (this.f27775o.mo19018b() == AbstractC3816m.b.DESTROYED) {
            interfaceC6191l.mo23213e();
        } else if (this.f27775o.mo19018b().m19025f(AbstractC3816m.b.STARTED)) {
            interfaceC6191l.mo23210b();
        } else {
            interfaceC6191l.mo23216i();
        }
    }

    @InterfaceC3778C(AbstractC3816m.a.ON_DESTROY)
    public void onDestroy(InterfaceC3820q interfaceC3820q) {
        Iterator it = AbstractC6726l.m32314k(this.f27774n).iterator();
        while (it.hasNext()) {
            ((InterfaceC6191l) it.next()).mo23213e();
        }
        interfaceC3820q.mo14807s().mo19019c(this);
    }

    @InterfaceC3778C(AbstractC3816m.a.ON_START)
    public void onStart(InterfaceC3820q interfaceC3820q) {
        Iterator it = AbstractC6726l.m32314k(this.f27774n).iterator();
        while (it.hasNext()) {
            ((InterfaceC6191l) it.next()).mo23210b();
        }
    }

    @InterfaceC3778C(AbstractC3816m.a.ON_STOP)
    public void onStop(InterfaceC3820q interfaceC3820q) {
        Iterator it = AbstractC6726l.m32314k(this.f27774n).iterator();
        while (it.hasNext()) {
            ((InterfaceC6191l) it.next()).mo23216i();
        }
    }
}
