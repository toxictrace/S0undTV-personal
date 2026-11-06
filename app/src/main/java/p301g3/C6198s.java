package p301g3;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p339k3.InterfaceC6531j;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: g3.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6198s implements InterfaceC6191l {

    /* JADX INFO: renamed from: n */
    private final Set f27818n = Collections.newSetFromMap(new WeakHashMap());

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: b */
    public void mo23210b() {
        Iterator it = AbstractC6726l.m32314k(this.f27818n).iterator();
        while (it.hasNext()) {
            ((InterfaceC6531j) it.next()).mo23210b();
        }
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: e */
    public void mo23213e() {
        Iterator it = AbstractC6726l.m32314k(this.f27818n).iterator();
        while (it.hasNext()) {
            ((InterfaceC6531j) it.next()).mo23213e();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m30909f() {
        this.f27818n.clear();
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: i */
    public void mo23216i() {
        Iterator it = AbstractC6726l.m32314k(this.f27818n).iterator();
        while (it.hasNext()) {
            ((InterfaceC6531j) it.next()).mo23216i();
        }
    }

    /* JADX INFO: renamed from: l */
    public List m30910l() {
        return AbstractC6726l.m32314k(this.f27818n);
    }

    /* JADX INFO: renamed from: m */
    public void m30911m(InterfaceC6531j interfaceC6531j) {
        this.f27818n.add(interfaceC6531j);
    }

    /* JADX INFO: renamed from: o */
    public void m30912o(InterfaceC6531j interfaceC6531j) {
        this.f27818n.remove(interfaceC6531j);
    }
}
