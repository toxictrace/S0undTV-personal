package p398q7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p295f7.InterfaceC6123l;

/* JADX INFO: renamed from: q7.z0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7083z0 extends AbstractC6986G0 {

    /* JADX INFO: renamed from: s */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30775s = AtomicIntegerFieldUpdater.newUpdater(C7083z0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: r */
    private final InterfaceC6123l f30776r;

    public C7083z0(InterfaceC6123l interfaceC6123l) {
        this.f30776r = interfaceC6123l;
    }

    @Override // p398q7.AbstractC6986G0
    /* JADX INFO: renamed from: w */
    public boolean mo33039w() {
        return true;
    }

    @Override // p398q7.AbstractC6986G0
    /* JADX INFO: renamed from: x */
    public void mo33040x(Throwable th) {
        if (f30775s.compareAndSet(this, 0, 1)) {
            this.f30776r.mo103a(th);
        }
    }
}
