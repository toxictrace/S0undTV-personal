package p135P;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6123l;

/* JADX INFO: renamed from: P.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1874W implements Iterator {

    /* JADX INFO: renamed from: n */
    private final InterfaceC6123l f8149n;

    /* JADX INFO: renamed from: o */
    private final List f8150o = new ArrayList();

    /* JADX INFO: renamed from: p */
    private Iterator f8151p;

    public C1874W(Iterator it, InterfaceC6123l interfaceC6123l) {
        this.f8149n = interfaceC6123l;
        this.f8151p = it;
    }

    /* JADX INFO: renamed from: c */
    private final void m8930c(Object obj) {
        Iterator it = (Iterator) this.f8149n.mo103a(obj);
        if (it != null && it.hasNext()) {
            this.f8150o.add(this.f8151p);
            this.f8151p = it;
        } else {
            while (!this.f8151p.hasNext() && !this.f8150o.isEmpty()) {
                this.f8151p = (Iterator) AbstractC2370p.m11075W(this.f8150o);
                AbstractC2370p.m11053C(this.f8150o);
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f8151p.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object next = this.f8151p.next();
        m8930c(next);
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
