package p035D7;

import java.util.Iterator;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: D7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0369e {

    /* JADX INFO: renamed from: D7.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Iterator {

        /* JADX INFO: renamed from: n */
        private int f1424n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC0368d f1425o;

        a(InterfaceC0368d interfaceC0368d) {
            this.f1425o = interfaceC0368d;
            this.f1424n = interfaceC0368d.mo1628f();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC0368d next() {
            InterfaceC0368d interfaceC0368d = this.f1425o;
            int iMo1628f = interfaceC0368d.mo1628f();
            int i8 = this.f1424n;
            this.f1424n = i8 - 1;
            return interfaceC0368d.mo1632j(iMo1628f - i8);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1424n > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: D7.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements Iterable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC0368d f1426n;

        public b(InterfaceC0368d interfaceC0368d) {
            this.f1426n = interfaceC0368d;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.f1426n);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Iterable m1637a(InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(interfaceC0368d, "<this>");
        return new b(interfaceC0368d);
    }
}
