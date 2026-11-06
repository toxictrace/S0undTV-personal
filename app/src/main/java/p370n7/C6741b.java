package p370n7;

import java.util.Iterator;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: n7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6741b implements InterfaceC6743d, InterfaceC6742c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6743d f29556a;

    /* JADX INFO: renamed from: b */
    private final int f29557b;

    /* JADX INFO: renamed from: n7.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Iterator {

        /* JADX INFO: renamed from: n */
        private final Iterator f29558n;

        /* JADX INFO: renamed from: o */
        private int f29559o;

        a(C6741b c6741b) {
            this.f29558n = c6741b.f29556a.iterator();
            this.f29559o = c6741b.f29557b;
        }

        /* JADX INFO: renamed from: c */
        private final void m32371c() {
            while (this.f29559o > 0 && this.f29558n.hasNext()) {
                this.f29558n.next();
                this.f29559o--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m32371c();
            return this.f29558n.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            m32371c();
            return this.f29558n.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C6741b(InterfaceC6743d interfaceC6743d, int i8) {
        AbstractC6232n.m31003e(interfaceC6743d, "sequence");
        this.f29556a = interfaceC6743d;
        this.f29557b = i8;
        if (i8 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i8 + '.').toString());
    }

    @Override // p370n7.InterfaceC6742c
    /* JADX INFO: renamed from: a */
    public InterfaceC6743d mo32370a(int i8) {
        int i9 = this.f29557b + i8;
        return i9 < 0 ? new C6741b(this, i8) : new C6741b(this.f29556a, i9);
    }

    @Override // p370n7.InterfaceC6743d
    public Iterator iterator() {
        return new a(this);
    }
}
