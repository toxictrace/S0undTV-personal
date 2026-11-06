package p095K4;

import java.util.NoSuchElementException;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1420a extends AbstractC1437i0 {

    /* JADX INFO: renamed from: n */
    private final int f5900n;

    /* JADX INFO: renamed from: o */
    private int f5901o;

    protected AbstractC1420a(int i8, int i9) {
        AbstractC1315o.m5664r(i9, i8);
        this.f5900n = i8;
        this.f5901o = i9;
    }

    /* JADX INFO: renamed from: c */
    protected abstract Object mo6415c(int i8);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f5901o < this.f5900n;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5901o > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f5901o;
        this.f5901o = i8 + 1;
        return mo6415c(i8);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5901o;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i8 = this.f5901o - 1;
        this.f5901o = i8;
        return mo6415c(i8);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f5901o - 1;
    }
}
