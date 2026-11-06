package p462y;

import java.util.Iterator;
import p453x.C7737a;
import p453x.C7741e;

/* JADX INFO: renamed from: y.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C7837k extends AbstractC7842p {
    C7837k(C7741e c7741e) {
        super(c7741e);
    }

    /* JADX INFO: renamed from: q */
    private void m36568q(C7832f c7832f) {
        this.f34172h.f34123k.add(c7832f);
        c7832f.f34124l.add(this.f34172h);
    }

    @Override // p462y.AbstractC7842p, p462y.InterfaceC7830d
    /* JADX INFO: renamed from: a */
    public void mo36530a(InterfaceC7830d interfaceC7830d) {
        C7737a c7737a = (C7737a) this.f34166b;
        int iM35639w1 = c7737a.m35639w1();
        Iterator it = this.f34172h.f34124l.iterator();
        int i8 = 0;
        int i9 = -1;
        while (it.hasNext()) {
            int i10 = ((C7832f) it.next()).f34119g;
            if (i9 == -1 || i10 < i9) {
                i9 = i10;
            }
            if (i8 < i10) {
                i8 = i10;
            }
        }
        if (iM35639w1 == 0 || iM35639w1 == 2) {
            this.f34172h.mo36552d(i9 + c7737a.m35640x1());
        } else {
            this.f34172h.mo36552d(i8 + c7737a.m35640x1());
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: d */
    void mo36531d() {
        C7741e c7741e = this.f34166b;
        if (c7741e instanceof C7737a) {
            this.f34172h.f34114b = true;
            C7737a c7737a = (C7737a) c7741e;
            int iM35639w1 = c7737a.m35639w1();
            boolean zM35638v1 = c7737a.m35638v1();
            int i8 = 0;
            if (iM35639w1 == 0) {
                this.f34172h.f34117e = C7832f.a.LEFT;
                while (i8 < c7737a.f33533M0) {
                    C7741e c7741e2 = c7737a.f33532L0[i8];
                    if (zM35638v1 || c7741e2.m35718V() != 8) {
                        C7832f c7832f = c7741e2.f33400e.f34172h;
                        c7832f.f34123k.add(this.f34172h);
                        this.f34172h.f34124l.add(c7832f);
                    }
                    i8++;
                }
                m36568q(this.f34166b.f33400e.f34172h);
                m36568q(this.f34166b.f33400e.f34173i);
                return;
            }
            if (iM35639w1 == 1) {
                this.f34172h.f34117e = C7832f.a.RIGHT;
                while (i8 < c7737a.f33533M0) {
                    C7741e c7741e3 = c7737a.f33532L0[i8];
                    if (zM35638v1 || c7741e3.m35718V() != 8) {
                        C7832f c7832f2 = c7741e3.f33400e.f34173i;
                        c7832f2.f34123k.add(this.f34172h);
                        this.f34172h.f34124l.add(c7832f2);
                    }
                    i8++;
                }
                m36568q(this.f34166b.f33400e.f34172h);
                m36568q(this.f34166b.f33400e.f34173i);
                return;
            }
            if (iM35639w1 == 2) {
                this.f34172h.f34117e = C7832f.a.TOP;
                while (i8 < c7737a.f33533M0) {
                    C7741e c7741e4 = c7737a.f33532L0[i8];
                    if (zM35638v1 || c7741e4.m35718V() != 8) {
                        C7832f c7832f3 = c7741e4.f33402f.f34172h;
                        c7832f3.f34123k.add(this.f34172h);
                        this.f34172h.f34124l.add(c7832f3);
                    }
                    i8++;
                }
                m36568q(this.f34166b.f33402f.f34172h);
                m36568q(this.f34166b.f33402f.f34173i);
                return;
            }
            if (iM35639w1 != 3) {
                return;
            }
            this.f34172h.f34117e = C7832f.a.BOTTOM;
            while (i8 < c7737a.f33533M0) {
                C7741e c7741e5 = c7737a.f33532L0[i8];
                if (zM35638v1 || c7741e5.m35718V() != 8) {
                    C7832f c7832f4 = c7741e5.f33402f.f34173i;
                    c7832f4.f34123k.add(this.f34172h);
                    this.f34172h.f34124l.add(c7832f4);
                }
                i8++;
            }
            m36568q(this.f34166b.f33402f.f34172h);
            m36568q(this.f34166b.f33402f.f34173i);
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: e */
    public void mo36532e() {
        C7741e c7741e = this.f34166b;
        if (c7741e instanceof C7737a) {
            int iM35639w1 = ((C7737a) c7741e).m35639w1();
            if (iM35639w1 == 0 || iM35639w1 == 1) {
                this.f34166b.m35760n1(this.f34172h.f34119g);
            } else {
                this.f34166b.m35762o1(this.f34172h.f34119g);
            }
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: f */
    void mo36533f() {
        this.f34167c = null;
        this.f34172h.m36551c();
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: m */
    boolean mo36535m() {
        return false;
    }
}
