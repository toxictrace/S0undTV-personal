package p461x7;

import androidx.concurrent.futures.AbstractC3437b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p305g7.C6214B;
import p416s7.AbstractC7280l;

/* JADX INFO: renamed from: x7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7826l {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f34081b = AtomicReferenceFieldUpdater.newUpdater(C7826l.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f34082c = AtomicIntegerFieldUpdater.newUpdater(C7826l.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f34083d = AtomicIntegerFieldUpdater.newUpdater(C7826l.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f34084e = AtomicIntegerFieldUpdater.newUpdater(C7826l.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a */
    private final AtomicReferenceArray f34085a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* JADX INFO: renamed from: b */
    private final AbstractRunnableC7822h m36503b(AbstractRunnableC7822h abstractRunnableC7822h) {
        if (m36506e() == 127) {
            return abstractRunnableC7822h;
        }
        if (abstractRunnableC7822h.f34072o) {
            f34084e.incrementAndGet(this);
        }
        int i8 = f34082c.get(this) & 127;
        while (this.f34085a.get(i8) != null) {
            Thread.yield();
        }
        this.f34085a.lazySet(i8, abstractRunnableC7822h);
        f34082c.incrementAndGet(this);
        return null;
    }

    /* JADX INFO: renamed from: c */
    private final void m36504c(AbstractRunnableC7822h abstractRunnableC7822h) {
        if (abstractRunnableC7822h == null || !abstractRunnableC7822h.f34072o) {
            return;
        }
        f34084e.decrementAndGet(this);
    }

    /* JADX INFO: renamed from: e */
    private final int m36506e() {
        return f34082c.get(this) - f34083d.get(this);
    }

    /* JADX INFO: renamed from: m */
    private final AbstractRunnableC7822h m36510m() {
        AbstractRunnableC7822h abstractRunnableC7822h;
        while (true) {
            int i8 = f34083d.get(this);
            if (i8 - f34082c.get(this) == 0) {
                return null;
            }
            int i9 = i8 & 127;
            if (f34083d.compareAndSet(this, i8, i8 + 1) && (abstractRunnableC7822h = (AbstractRunnableC7822h) this.f34085a.getAndSet(i9, null)) != null) {
                m36504c(abstractRunnableC7822h);
                return abstractRunnableC7822h;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private final boolean m36511n(C7818d c7818d) {
        AbstractRunnableC7822h abstractRunnableC7822hM36510m = m36510m();
        if (abstractRunnableC7822hM36510m == null) {
            return false;
        }
        c7818d.m35291a(abstractRunnableC7822hM36510m);
        return true;
    }

    /* JADX INFO: renamed from: o */
    private final AbstractRunnableC7822h m36512o(boolean z8) {
        AbstractRunnableC7822h abstractRunnableC7822h;
        do {
            abstractRunnableC7822h = (AbstractRunnableC7822h) f34081b.get(this);
            if (abstractRunnableC7822h == null || abstractRunnableC7822h.f34072o != z8) {
                int i8 = f34083d.get(this);
                int i9 = f34082c.get(this);
                while (i8 != i9) {
                    if (z8 && f34084e.get(this) == 0) {
                        return null;
                    }
                    i9--;
                    AbstractRunnableC7822h abstractRunnableC7822hM36514q = m36514q(i9, z8);
                    if (abstractRunnableC7822hM36514q != null) {
                        return abstractRunnableC7822hM36514q;
                    }
                }
                return null;
            }
        } while (!AbstractC3437b.m15612a(f34081b, this, abstractRunnableC7822h, null));
        return abstractRunnableC7822h;
    }

    /* JADX INFO: renamed from: p */
    private final AbstractRunnableC7822h m36513p(int i8) {
        int i9 = f34083d.get(this);
        int i10 = f34082c.get(this);
        boolean z8 = i8 == 1;
        while (i9 != i10) {
            if (z8 && f34084e.get(this) == 0) {
                return null;
            }
            int i11 = i9 + 1;
            AbstractRunnableC7822h abstractRunnableC7822hM36514q = m36514q(i9, z8);
            if (abstractRunnableC7822hM36514q != null) {
                return abstractRunnableC7822hM36514q;
            }
            i9 = i11;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    private final AbstractRunnableC7822h m36514q(int i8, boolean z8) {
        int i9 = i8 & 127;
        AbstractRunnableC7822h abstractRunnableC7822h = (AbstractRunnableC7822h) this.f34085a.get(i9);
        if (abstractRunnableC7822h == null || abstractRunnableC7822h.f34072o != z8 || !AbstractC7280l.m34269a(this.f34085a, i9, abstractRunnableC7822h, null)) {
            return null;
        }
        if (z8) {
            f34084e.decrementAndGet(this);
        }
        return abstractRunnableC7822h;
    }

    /* JADX INFO: renamed from: s */
    private final long m36515s(int i8, C6214B c6214b) {
        AbstractRunnableC7822h abstractRunnableC7822h;
        do {
            abstractRunnableC7822h = (AbstractRunnableC7822h) f34081b.get(this);
            if (abstractRunnableC7822h == null) {
                return -2L;
            }
            if (((abstractRunnableC7822h.f34072o ? 1 : 2) & i8) == 0) {
                return -2L;
            }
            long jMo36497a = AbstractC7824j.f34079f.mo36497a() - abstractRunnableC7822h.f34071n;
            long j8 = AbstractC7824j.f34075b;
            if (jMo36497a < j8) {
                return j8 - jMo36497a;
            }
        } while (!AbstractC3437b.m15612a(f34081b, this, abstractRunnableC7822h, null));
        c6214b.f27849n = abstractRunnableC7822h;
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC7822h m36516a(AbstractRunnableC7822h abstractRunnableC7822h, boolean z8) {
        if (z8) {
            return m36503b(abstractRunnableC7822h);
        }
        AbstractRunnableC7822h abstractRunnableC7822h2 = (AbstractRunnableC7822h) f34081b.getAndSet(this, abstractRunnableC7822h);
        if (abstractRunnableC7822h2 == null) {
            return null;
        }
        return m36503b(abstractRunnableC7822h2);
    }

    /* JADX INFO: renamed from: i */
    public final int m36517i() {
        return f34081b.get(this) != null ? m36506e() + 1 : m36506e();
    }

    /* JADX INFO: renamed from: j */
    public final void m36518j(C7818d c7818d) {
        AbstractRunnableC7822h abstractRunnableC7822h = (AbstractRunnableC7822h) f34081b.getAndSet(this, null);
        if (abstractRunnableC7822h != null) {
            c7818d.m35291a(abstractRunnableC7822h);
        }
        while (m36511n(c7818d)) {
        }
    }

    /* JADX INFO: renamed from: k */
    public final AbstractRunnableC7822h m36519k() {
        AbstractRunnableC7822h abstractRunnableC7822h = (AbstractRunnableC7822h) f34081b.getAndSet(this, null);
        return abstractRunnableC7822h == null ? m36510m() : abstractRunnableC7822h;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractRunnableC7822h m36520l() {
        return m36512o(true);
    }

    /* JADX INFO: renamed from: r */
    public final long m36521r(int i8, C6214B c6214b) {
        AbstractRunnableC7822h abstractRunnableC7822hM36510m = i8 == 3 ? m36510m() : m36513p(i8);
        if (abstractRunnableC7822hM36510m == null) {
            return m36515s(i8, c6214b);
        }
        c6214b.f27849n = abstractRunnableC7822hM36510m;
        return -1L;
    }
}
