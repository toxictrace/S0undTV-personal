package p398q7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p443v7.AbstractC7639j;
import p443v7.C7611A;

/* JADX INFO: renamed from: q7.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7028b0 extends C7611A {

    /* JADX INFO: renamed from: r */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30717r = AtomicIntegerFieldUpdater.newUpdater(C7028b0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public C7028b0(InterfaceC2721i interfaceC2721i, InterfaceC2717e interfaceC2717e) {
        super(interfaceC2721i, interfaceC2717e);
    }

    /* JADX INFO: renamed from: Z0 */
    private final boolean m33242Z0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f30717r;
        do {
            int i8 = atomicIntegerFieldUpdater.get(this);
            if (i8 != 0) {
                if (i8 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f30717r.compareAndSet(this, 0, 2));
        return true;
    }

    /* JADX INFO: renamed from: a1 */
    private final boolean m33243a1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f30717r;
        do {
            int i8 = atomicIntegerFieldUpdater.get(this);
            if (i8 != 0) {
                if (i8 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f30717r.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // p443v7.C7611A, p398q7.C6988H0
    /* JADX INFO: renamed from: A */
    protected void mo33117A(Object obj) {
        mo33237Q0(obj);
    }

    @Override // p443v7.C7611A, p398q7.AbstractC7024a
    /* JADX INFO: renamed from: Q0 */
    protected void mo33237Q0(Object obj) {
        if (m33242Z0()) {
            return;
        }
        AbstractC7639j.m35257b(AbstractC2870b.m13420c(this.f32845q), AbstractC6981E.m33064a(obj, this.f32845q));
    }

    /* JADX INFO: renamed from: X0 */
    public final Object m33244X0() {
        if (m33243a1()) {
            return AbstractC2870b.m13422e();
        }
        Object objM33181h = AbstractC6990I0.m33181h(m33131a0());
        if (objM33181h instanceof C6977C) {
            throw ((C6977C) objM33181h).f30664a;
        }
        return objM33181h;
    }
}
