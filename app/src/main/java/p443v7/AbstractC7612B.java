package p443v7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p205W6.InterfaceC2721i;
import p398q7.InterfaceC7004P0;

/* JADX INFO: renamed from: v7.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7612B extends AbstractC7632c implements InterfaceC7004P0 {

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f32846d = AtomicIntegerFieldUpdater.newUpdater(AbstractC7612B.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c */
    public final long f32847c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public AbstractC7612B(long j8, AbstractC7612B abstractC7612B, int i8) {
        super(abstractC7612B);
        this.f32847c = j8;
        this.cleanedAndPointers$volatile = i8 << 16;
    }

    @Override // p443v7.AbstractC7632c
    /* JADX INFO: renamed from: k */
    public boolean mo35175k() {
        return f32846d.get(this) == mo34278r() && !m35238l();
    }

    /* JADX INFO: renamed from: p */
    public final boolean m35176p() {
        return f32846d.addAndGet(this, -65536) == mo34278r() && !m35238l();
    }

    /* JADX INFO: renamed from: r */
    public abstract int mo34278r();

    /* JADX INFO: renamed from: s */
    public abstract void mo34279s(int i8, Throwable th, InterfaceC2721i interfaceC2721i);

    /* JADX INFO: renamed from: t */
    public final void m35177t() {
        if (f32846d.incrementAndGet(this) == mo34278r()) {
            m35240n();
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m35178u() {
        int i8;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f32846d;
        do {
            i8 = atomicIntegerFieldUpdater.get(this);
            if (i8 == mo34278r() && !m35238l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i8, 65536 + i8));
        return true;
    }
}
