package p398q7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p205W6.InterfaceC2717e;

/* JADX INFO: renamed from: q7.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7068s extends C6977C {

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30767c = AtomicIntegerFieldUpdater.newUpdater(C7068s.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C7068s(InterfaceC2717e interfaceC2717e, Throwable th, boolean z8) {
        if (th == null) {
            th = new CancellationException("Continuation " + interfaceC2717e + " was cancelled normally");
        }
        super(th, z8);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m33383e() {
        return f30767c.compareAndSet(this, 0, 1);
    }
}
