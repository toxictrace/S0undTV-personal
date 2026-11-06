package p095K4;

import java.util.ListIterator;

/* JADX INFO: renamed from: K4.g0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1433g0 extends AbstractC1431f0 implements ListIterator {
    AbstractC1433g0(ListIterator listIterator) {
        super(listIterator);
    }

    /* JADX INFO: renamed from: d */
    private ListIterator m6615d() {
        return (ListIterator) this.f5969n;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m6615d().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m6615d().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return mo6414c(m6615d().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m6615d().previousIndex();
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
