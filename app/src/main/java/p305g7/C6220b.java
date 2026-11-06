package p305g7;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: g7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6220b implements Iterator {

    /* JADX INFO: renamed from: n */
    private final Object[] f27860n;

    /* JADX INFO: renamed from: o */
    private int f27861o;

    public C6220b(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "array");
        this.f27860n = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f27861o < this.f27860n.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f27860n;
            int i8 = this.f27861o;
            this.f27861o = i8 + 1;
            return objArr[i8];
        } catch (ArrayIndexOutOfBoundsException e9) {
            this.f27861o--;
            throw new NoSuchElementException(e9.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
