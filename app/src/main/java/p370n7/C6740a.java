package p370n7;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: n7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6740a implements InterfaceC6743d {

    /* JADX INFO: renamed from: a */
    private final AtomicReference f29555a;

    public C6740a(InterfaceC6743d interfaceC6743d) {
        AbstractC6232n.m31003e(interfaceC6743d, "sequence");
        this.f29555a = new AtomicReference(interfaceC6743d);
    }

    @Override // p370n7.InterfaceC6743d
    public Iterator iterator() {
        InterfaceC6743d interfaceC6743d = (InterfaceC6743d) this.f29555a.getAndSet(null);
        if (interfaceC6743d != null) {
            return interfaceC6743d.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
