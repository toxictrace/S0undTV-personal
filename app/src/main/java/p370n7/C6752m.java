package p370n7;

import java.util.Iterator;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: n7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6752m implements InterfaceC6743d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6743d f29567a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6123l f29568b;

    /* JADX INFO: renamed from: n7.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Iterator {

        /* JADX INFO: renamed from: n */
        private final Iterator f29569n;

        a() {
            this.f29569n = C6752m.this.f29567a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29569n.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return C6752m.this.f29568b.mo103a(this.f29569n.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C6752m(InterfaceC6743d interfaceC6743d, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(interfaceC6743d, "sequence");
        AbstractC6232n.m31003e(interfaceC6123l, "transformer");
        this.f29567a = interfaceC6743d;
        this.f29568b = interfaceC6123l;
    }

    @Override // p370n7.InterfaceC6743d
    public Iterator iterator() {
        return new a();
    }
}
