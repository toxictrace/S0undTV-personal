package p398q7;

import androidx.concurrent.futures.AbstractC3437b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p160R6.C2267A;
import p205W6.InterfaceC2721i;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p443v7.C7626P;
import p443v7.C7647r;
import p443v7.InterfaceC7627Q;

/* JADX INFO: renamed from: q7.m0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7057m0 extends AbstractC7059n0 implements InterfaceC7020Y {

    /* JADX INFO: renamed from: s */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30749s = AtomicReferenceFieldUpdater.newUpdater(AbstractC7057m0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: t */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f30750t = AtomicReferenceFieldUpdater.newUpdater(AbstractC7057m0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: u */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30751u = AtomicIntegerFieldUpdater.newUpdater(AbstractC7057m0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: q7.m0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a extends c {

        /* JADX INFO: renamed from: p */
        private final InterfaceC7058n f30752p;

        public a(long j8, InterfaceC7058n interfaceC7058n) {
            super(j8);
            this.f30752p = interfaceC7058n;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f30752p.mo33332l(AbstractC7057m0.this, C2267A.f9604a);
        }

        @Override // p398q7.AbstractC7057m0.c
        public String toString() {
            return super.toString() + this.f30752p;
        }
    }

    /* JADX INFO: renamed from: q7.m0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends c {

        /* JADX INFO: renamed from: p */
        private final Runnable f30754p;

        public b(long j8, Runnable runnable) {
            super(j8);
            this.f30754p = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f30754p.run();
        }

        @Override // p398q7.AbstractC7057m0.c
        public String toString() {
            return super.toString() + this.f30754p;
        }
    }

    /* JADX INFO: renamed from: q7.m0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class c implements Runnable, Comparable, InterfaceC7046h0, InterfaceC7627Q {
        private volatile Object _heap;

        /* JADX INFO: renamed from: n */
        public long f30755n;

        /* JADX INFO: renamed from: o */
        private int f30756o = -1;

        public c(long j8) {
            this.f30755n = j8;
        }

        @Override // p443v7.InterfaceC7627Q
        /* JADX INFO: renamed from: b */
        public void mo33326b(C7626P c7626p) {
            if (this._heap == AbstractC7063p0.f30764a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = c7626p;
        }

        @Override // p443v7.InterfaceC7627Q
        public int getIndex() {
            return this.f30756o;
        }

        @Override // p443v7.InterfaceC7627Q
        /* JADX INFO: renamed from: i */
        public C7626P mo33327i() {
            Object obj = this._heap;
            if (obj instanceof C7626P) {
                return (C7626P) obj;
            }
            return null;
        }

        @Override // p398q7.InterfaceC7046h0
        /* JADX INFO: renamed from: j */
        public final void mo13619j() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == AbstractC7063p0.f30764a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.m35220h(this);
                    }
                    this._heap = AbstractC7063p0.f30764a;
                    C2267A c2267a = C2267A.f9604a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j8 = this.f30755n - cVar.f30755n;
            if (j8 > 0) {
                return 1;
            }
            return j8 < 0 ? -1 : 0;
        }

        /* JADX INFO: renamed from: m */
        public final int m33329m(long j8, d dVar, AbstractC7057m0 abstractC7057m0) {
            synchronized (this) {
                if (this._heap == AbstractC7063p0.f30764a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVar = (c) dVar.m35216b();
                        if (abstractC7057m0.m33319k()) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f30757c = j8;
                        } else {
                            long j9 = cVar.f30755n;
                            if (j9 - j8 < 0) {
                                j8 = j9;
                            }
                            if (j8 - dVar.f30757c > 0) {
                                dVar.f30757c = j8;
                            }
                        }
                        long j10 = this.f30755n;
                        long j11 = dVar.f30757c;
                        if (j10 - j11 < 0) {
                            this.f30755n = j11;
                        }
                        dVar.m35215a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: n */
        public final boolean m33330n(long j8) {
            return j8 - this.f30755n >= 0;
        }

        @Override // p443v7.InterfaceC7627Q
        public void setIndex(int i8) {
            this.f30756o = i8;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f30755n + ']';
        }
    }

    /* JADX INFO: renamed from: q7.m0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d extends C7626P {

        /* JADX INFO: renamed from: c */
        public long f30757c;

        public d(long j8) {
            this.f30757c = j8;
        }
    }

    /* JADX INFO: renamed from: A1 */
    private final Runnable m33309A1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f30749s;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof C7647r) {
                AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                C7647r c7647r = (C7647r) obj;
                Object objM35308m = c7647r.m35308m();
                if (objM35308m != C7647r.f32898h) {
                    return (Runnable) objM35308m;
                }
                AbstractC3437b.m15612a(f30749s, this, obj, c7647r.m35307l());
            } else {
                if (obj == AbstractC7063p0.f30765b) {
                    return null;
                }
                if (AbstractC3437b.m15612a(f30749s, this, obj, null)) {
                    AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    /* JADX INFO: renamed from: C1 */
    private final void m33310C1() {
        InterfaceC7627Q interfaceC7627QM35221i;
        d dVar = (d) f30750t.get(this);
        if (dVar == null || dVar.m35218e()) {
            return;
        }
        AbstractC7030c.m33249a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    InterfaceC7627Q interfaceC7627QM35216b = dVar.m35216b();
                    interfaceC7627QM35221i = null;
                    if (interfaceC7627QM35216b != null) {
                        c cVar = (c) interfaceC7627QM35216b;
                        interfaceC7627QM35221i = cVar.m33330n(jNanoTime) ? m33311D1(cVar) : false ? dVar.m35221i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((c) interfaceC7627QM35221i) != null);
    }

    /* JADX INFO: renamed from: D1 */
    private final boolean m33311D1(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f30749s;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (m33319k()) {
                return false;
            }
            if (obj == null) {
                if (AbstractC3437b.m15612a(f30749s, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof C7647r) {
                AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                C7647r c7647r = (C7647r) obj;
                int iM35303a = c7647r.m35303a(runnable);
                if (iM35303a == 0) {
                    return true;
                }
                if (iM35303a == 1) {
                    AbstractC3437b.m15612a(f30749s, this, obj, c7647r.m35307l());
                } else if (iM35303a == 2) {
                    return false;
                }
            } else {
                if (obj == AbstractC7063p0.f30765b) {
                    return false;
                }
                C7647r c7647r2 = new C7647r(8, true);
                AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c7647r2.m35303a((Runnable) obj);
                c7647r2.m35303a(runnable);
                if (AbstractC3437b.m15612a(f30749s, this, obj, c7647r2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: I1 */
    private final void m33315I1() {
        c cVar;
        AbstractC7030c.m33249a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f30750t.get(this);
            if (dVar == null || (cVar = (c) dVar.m35222j()) == null) {
                return;
            } else {
                mo33216w1(jNanoTime, cVar);
            }
        }
    }

    /* JADX INFO: renamed from: L1 */
    private final int m33316L1(long j8, c cVar) {
        if (m33319k()) {
            return 1;
        }
        d dVar = (d) f30750t.get(this);
        if (dVar == null) {
            AbstractC3437b.m15612a(f30750t, this, null, new d(j8));
            Object obj = f30750t.get(this);
            AbstractC6232n.m31000b(obj);
            dVar = (d) obj;
        }
        return cVar.m33329m(j8, dVar, this);
    }

    /* JADX INFO: renamed from: N1 */
    private final void m33317N1(boolean z8) {
        f30751u.set(this, z8 ? 1 : 0);
    }

    /* JADX INFO: renamed from: O1 */
    private final boolean m33318O1(c cVar) {
        d dVar = (d) f30750t.get(this);
        return (dVar != null ? (c) dVar.m35219f() : null) == cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final boolean m33319k() {
        return f30751u.get(this) == 1;
    }

    /* JADX INFO: renamed from: z1 */
    private final void m33321z1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f30749s;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (AbstractC3437b.m15612a(f30749s, this, null, AbstractC7063p0.f30765b)) {
                    return;
                }
            } else if (obj instanceof C7647r) {
                ((C7647r) obj).m35304d();
                return;
            } else {
                if (obj == AbstractC7063p0.f30765b) {
                    return;
                }
                C7647r c7647r = new C7647r(8, true);
                AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type java.lang.Runnable");
                c7647r.m35303a((Runnable) obj);
                if (AbstractC3437b.m15612a(f30749s, this, obj, c7647r)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: B1 */
    public void mo33213B1(Runnable runnable) {
        m33310C1();
        if (m33311D1(runnable)) {
            m33340x1();
        } else {
            RunnableC7012U.f30707v.mo33213B1(runnable);
        }
    }

    /* JADX INFO: renamed from: H1 */
    protected boolean m33322H1() {
        if (!m33305r1()) {
            return false;
        }
        d dVar = (d) f30750t.get(this);
        if (dVar != null && !dVar.m35218e()) {
            return false;
        }
        Object obj = f30749s.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof C7647r) {
            return ((C7647r) obj).m35306j();
        }
        return obj == AbstractC7063p0.f30765b;
    }

    /* JADX INFO: renamed from: J1 */
    protected final void m33323J1() {
        f30749s.set(this, null);
        f30750t.set(this, null);
    }

    /* JADX INFO: renamed from: K1 */
    public final void m33324K1(long j8, c cVar) {
        int iM33316L1 = m33316L1(j8, cVar);
        if (iM33316L1 == 0) {
            if (m33318O1(cVar)) {
                m33340x1();
            }
        } else if (iM33316L1 == 1) {
            mo33216w1(j8, cVar);
        } else if (iM33316L1 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    /* JADX INFO: renamed from: M1 */
    protected final InterfaceC7046h0 m33325M1(long j8, Runnable runnable) {
        long jM33377c = AbstractC7063p0.m33377c(j8);
        if (jM33377c >= 4611686018427387903L) {
            return C7002O0.f30696n;
        }
        AbstractC7030c.m33249a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jM33377c + jNanoTime, runnable);
        m33324K1(jNanoTime, bVar);
        return bVar;
    }

    @Override // p398q7.InterfaceC7020Y
    /* JADX INFO: renamed from: O */
    public void mo33228O(long j8, InterfaceC7058n interfaceC7058n) {
        long jM33377c = AbstractC7063p0.m33377c(j8);
        if (jM33377c < 4611686018427387903L) {
            AbstractC7030c.m33249a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jM33377c + jNanoTime, interfaceC7058n);
            m33324K1(jNanoTime, aVar);
            AbstractC7066r.m33379a(interfaceC7058n, aVar);
        }
    }

    /* JADX INFO: renamed from: Z */
    public InterfaceC7046h0 mo33214Z(long j8, Runnable runnable, InterfaceC2721i interfaceC2721i) {
        return InterfaceC7020Y.a.m33229a(this, j8, runnable, interfaceC2721i);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: d1 */
    public final void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        mo33213B1(runnable);
    }

    @Override // p398q7.AbstractC7055l0
    /* JADX INFO: renamed from: n1 */
    protected long mo33302n1() {
        c cVar;
        if (super.mo33302n1() == 0) {
            return 0L;
        }
        Object obj = f30749s.get(this);
        if (obj != null) {
            if (!(obj instanceof C7647r)) {
                return obj == AbstractC7063p0.f30765b ? Long.MAX_VALUE : 0L;
            }
            if (!((C7647r) obj).m35306j()) {
                return 0L;
            }
        }
        d dVar = (d) f30750t.get(this);
        if (dVar == null || (cVar = (c) dVar.m35219f()) == null) {
            return Long.MAX_VALUE;
        }
        long j8 = cVar.f30755n;
        AbstractC7030c.m33249a();
        return AbstractC6584d.m32089c(j8 - System.nanoTime(), 0L);
    }

    @Override // p398q7.AbstractC7055l0
    /* JADX INFO: renamed from: s1 */
    public long mo33306s1() {
        if (m33307t1()) {
            return 0L;
        }
        m33310C1();
        Runnable runnableM33309A1 = m33309A1();
        if (runnableM33309A1 == null) {
            return mo33302n1();
        }
        runnableM33309A1.run();
        return 0L;
    }

    @Override // p398q7.AbstractC7055l0
    public void shutdown() {
        C7021Y0.f30711a.m33232c();
        m33317N1(true);
        m33321z1();
        while (mo33306s1() <= 0) {
        }
        m33315I1();
    }
}
