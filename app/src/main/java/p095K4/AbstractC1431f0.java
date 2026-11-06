package p095K4;

import java.util.Iterator;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.f0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1431f0 implements Iterator {

    /* JADX INFO: renamed from: n */
    final Iterator f5969n;

    AbstractC1431f0(Iterator it) {
        this.f5969n = (Iterator) AbstractC1315o.m5662p(it);
    }

    /* JADX INFO: renamed from: c */
    abstract Object mo6414c(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5969n.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo6414c(this.f5969n.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f5969n.remove();
    }
}
