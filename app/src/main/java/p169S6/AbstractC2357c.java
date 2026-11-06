package p169S6;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: S6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2357c implements Iterator {

    /* JADX INFO: renamed from: n */
    private int f9755n;

    /* JADX INFO: renamed from: o */
    private Object f9756o;

    /* JADX INFO: renamed from: f */
    private final boolean m10947f() {
        this.f9755n = 3;
        mo10948c();
        return this.f9755n == 1;
    }

    /* JADX INFO: renamed from: c */
    protected abstract void mo10948c();

    /* JADX INFO: renamed from: d */
    protected final void m10949d() {
        this.f9755n = 2;
    }

    /* JADX INFO: renamed from: e */
    protected final void m10950e(Object obj) {
        this.f9756o = obj;
        this.f9755n = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i8 = this.f9755n;
        if (i8 == 0) {
            return m10947f();
        }
        if (i8 == 1) {
            return true;
        }
        if (i8 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public Object next() {
        int i8 = this.f9755n;
        if (i8 == 1) {
            this.f9755n = 0;
            return this.f9756o;
        }
        if (i8 == 2 || !m10947f()) {
            throw new NoSuchElementException();
        }
        this.f9755n = 0;
        return this.f9756o;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
