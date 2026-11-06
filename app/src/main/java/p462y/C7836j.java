package p462y;

import p453x.C7741e;
import p453x.C7744h;

/* JADX INFO: renamed from: y.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C7836j extends AbstractC7842p {
    C7836j(C7741e c7741e) {
        super(c7741e);
        c7741e.f33400e.mo36533f();
        c7741e.f33402f.mo36533f();
        this.f34170f = ((C7744h) c7741e).m35880t1();
    }

    /* JADX INFO: renamed from: q */
    private void m36567q(C7832f c7832f) {
        this.f34172h.f34123k.add(c7832f);
        c7832f.f34124l.add(this.f34172h);
    }

    @Override // p462y.AbstractC7842p, p462y.InterfaceC7830d
    /* JADX INFO: renamed from: a */
    public void mo36530a(InterfaceC7830d interfaceC7830d) {
        C7832f c7832f = this.f34172h;
        if (c7832f.f34115c && !c7832f.f34122j) {
            this.f34172h.mo36552d((int) ((((C7832f) c7832f.f34124l.get(0)).f34119g * ((C7744h) this.f34166b).m35883w1()) + 0.5f));
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: d */
    void mo36531d() {
        C7744h c7744h = (C7744h) this.f34166b;
        int iM35881u1 = c7744h.m35881u1();
        int iM35882v1 = c7744h.m35882v1();
        c7744h.m35883w1();
        if (c7744h.m35880t1() == 1) {
            if (iM35881u1 != -1) {
                this.f34172h.f34124l.add(this.f34166b.f33393a0.f33400e.f34172h);
                this.f34166b.f33393a0.f33400e.f34172h.f34123k.add(this.f34172h);
                this.f34172h.f34118f = iM35881u1;
            } else if (iM35882v1 != -1) {
                this.f34172h.f34124l.add(this.f34166b.f33393a0.f33400e.f34173i);
                this.f34166b.f33393a0.f33400e.f34173i.f34123k.add(this.f34172h);
                this.f34172h.f34118f = -iM35882v1;
            } else {
                C7832f c7832f = this.f34172h;
                c7832f.f34114b = true;
                c7832f.f34124l.add(this.f34166b.f33393a0.f33400e.f34173i);
                this.f34166b.f33393a0.f33400e.f34173i.f34123k.add(this.f34172h);
            }
            m36567q(this.f34166b.f33400e.f34172h);
            m36567q(this.f34166b.f33400e.f34173i);
            return;
        }
        if (iM35881u1 != -1) {
            this.f34172h.f34124l.add(this.f34166b.f33393a0.f33402f.f34172h);
            this.f34166b.f33393a0.f33402f.f34172h.f34123k.add(this.f34172h);
            this.f34172h.f34118f = iM35881u1;
        } else if (iM35882v1 != -1) {
            this.f34172h.f34124l.add(this.f34166b.f33393a0.f33402f.f34173i);
            this.f34166b.f33393a0.f33402f.f34173i.f34123k.add(this.f34172h);
            this.f34172h.f34118f = -iM35882v1;
        } else {
            C7832f c7832f2 = this.f34172h;
            c7832f2.f34114b = true;
            c7832f2.f34124l.add(this.f34166b.f33393a0.f33402f.f34173i);
            this.f34166b.f33393a0.f33402f.f34173i.f34123k.add(this.f34172h);
        }
        m36567q(this.f34166b.f33402f.f34172h);
        m36567q(this.f34166b.f33402f.f34173i);
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: e */
    public void mo36532e() {
        if (((C7744h) this.f34166b).m35880t1() == 1) {
            this.f34166b.m35760n1(this.f34172h.f34119g);
        } else {
            this.f34166b.m35762o1(this.f34172h.f34119g);
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: f */
    void mo36533f() {
        this.f34172h.m36551c();
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: m */
    boolean mo36535m() {
        return false;
    }
}
