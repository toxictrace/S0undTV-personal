package p461x7;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p160R6.C2267A;
import p160R6.C2280l;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.C6214B;
import p352l7.AbstractC6584d;
import p398q7.AbstractC7010T;
import p398q7.AbstractC7030c;
import p443v7.C7615E;
import p443v7.C7655z;

/* JADX INFO: renamed from: x7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC7815a implements Executor, Closeable {

    /* JADX INFO: renamed from: u */
    public static final a f34033u = new a(null);

    /* JADX INFO: renamed from: v */
    private static final /* synthetic */ AtomicLongFieldUpdater f34034v = AtomicLongFieldUpdater.newUpdater(ExecutorC7815a.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: w */
    private static final /* synthetic */ AtomicLongFieldUpdater f34035w = AtomicLongFieldUpdater.newUpdater(ExecutorC7815a.class, "controlState$volatile");

    /* JADX INFO: renamed from: x */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f34036x = AtomicIntegerFieldUpdater.newUpdater(ExecutorC7815a.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: y */
    public static final C7615E f34037y = new C7615E("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: n */
    public final int f34038n;

    /* JADX INFO: renamed from: o */
    public final int f34039o;

    /* JADX INFO: renamed from: p */
    public final long f34040p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: q */
    public final String f34041q;

    /* JADX INFO: renamed from: r */
    public final C7818d f34042r;

    /* JADX INFO: renamed from: s */
    public final C7818d f34043s;

    /* JADX INFO: renamed from: t */
    public final C7655z f34044t;

    /* JADX INFO: renamed from: x7.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: x7.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34045a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f34045a = iArr;
        }
    }

    /* JADX INFO: renamed from: x7.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;


        /* JADX INFO: renamed from: t */
        private static final /* synthetic */ InterfaceC2980a f34061t = AbstractC2981b.m13799a(m36496b());
    }

    public ExecutorC7815a(int i8, int i9, long j8, String str) {
        this.f34038n = i8;
        this.f34039o = i9;
        this.f34040p = j8;
        this.f34041q = str;
        if (i8 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i8 + " should be at least 1").toString());
        }
        if (i9 < i8) {
            throw new IllegalArgumentException(("Max pool size " + i9 + " should be greater than or equals to core pool size " + i8).toString());
        }
        if (i9 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i9 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j8 > 0) {
            this.f34042r = new C7818d();
            this.f34043s = new C7818d();
            this.f34044t = new C7655z((i8 + 1) * 2);
            this.controlState$volatile = ((long) i8) << 42;
            return;
        }
        throw new IllegalArgumentException(("Idle worker keep alive time " + j8 + " must be positive").toString());
    }

    /* JADX INFO: renamed from: A0 */
    private final void m36454A0(long j8) {
        if (m36460P0() || m36457L0(j8)) {
            return;
        }
        m36460P0();
    }

    /* JADX INFO: renamed from: H0 */
    private final AbstractRunnableC7822h m36455H0(c cVar, AbstractRunnableC7822h abstractRunnableC7822h, boolean z8) {
        d dVar;
        if (cVar == null || (dVar = cVar.f34049p) == d.TERMINATED) {
            return abstractRunnableC7822h;
        }
        if (!abstractRunnableC7822h.f34072o && dVar == d.BLOCKING) {
            return abstractRunnableC7822h;
        }
        cVar.f34053t = true;
        return cVar.f34047n.m36516a(abstractRunnableC7822h, z8);
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m36456J(ExecutorC7815a executorC7815a, Runnable runnable, boolean z8, boolean z9, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        if ((i8 & 4) != 0) {
            z9 = false;
        }
        executorC7815a.m36474v(runnable, z8, z9);
    }

    /* JADX INFO: renamed from: L0 */
    private final boolean m36457L0(long j8) {
        if (AbstractC6584d.m32088b(((int) (2097151 & j8)) - ((int) ((j8 & 4398044413952L) >> 21)), 0) < this.f34038n) {
            int iM36467k = m36467k();
            if (iM36467k == 1 && this.f34038n > 1) {
                m36467k();
            }
            if (iM36467k > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: M0 */
    static /* synthetic */ boolean m36458M0(ExecutorC7815a executorC7815a, long j8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            j8 = f34035w.get(executorC7815a);
        }
        return executorC7815a.m36457L0(j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final /* synthetic */ AtomicLongFieldUpdater m36459O() {
        return f34035w;
    }

    /* JADX INFO: renamed from: P0 */
    private final boolean m36460P0() {
        c cVarM36464Z;
        do {
            cVarM36464Z = m36464Z();
            if (cVarM36464Z == null) {
                return false;
            }
        } while (!c.f34046v.compareAndSet(cVarM36464Z, -1, 0));
        LockSupport.unpark(cVarM36464Z);
        return true;
    }

    /* JADX INFO: renamed from: Y */
    private final int m36463Y(c cVar) {
        Object objM36491g = cVar.m36491g();
        while (objM36491g != f34037y) {
            if (objM36491g == null) {
                return 0;
            }
            c cVar2 = (c) objM36491g;
            int iM36490f = cVar2.m36490f();
            if (iM36490f != 0) {
                return iM36490f;
            }
            objM36491g = cVar2.m36491g();
        }
        return -1;
    }

    /* JADX INFO: renamed from: Z */
    private final c m36464Z() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f34034v;
        while (true) {
            long j8 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.f34044t.m35323b((int) (2097151 & j8));
            if (cVar == null) {
                return null;
            }
            long j9 = (2097152 + j8) & (-2097152);
            int iM36463Y = m36463Y(cVar);
            if (iM36463Y >= 0 && f34034v.compareAndSet(this, j8, ((long) iM36463Y) | j9)) {
                cVar.m36494o(f34037y);
                return cVar;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m36466c(AbstractRunnableC7822h abstractRunnableC7822h) {
        return abstractRunnableC7822h.f34072o ? this.f34043s.m35291a(abstractRunnableC7822h) : this.f34042r.m35291a(abstractRunnableC7822h);
    }

    /* JADX INFO: renamed from: k */
    private final int m36467k() {
        synchronized (this.f34044t) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j8 = f34035w.get(this);
                int i8 = (int) (j8 & 2097151);
                int iB = AbstractC6584d.m32088b(i8 - ((int) ((j8 & 4398044413952L) >> 21)), 0);
                if (iB >= this.f34038n) {
                    return 0;
                }
                if (i8 >= this.f34039o) {
                    return 0;
                }
                int i9 = ((int) (m36459O().get(this) & 2097151)) + 1;
                if (i9 <= 0 || this.f34044t.m35323b(i9) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i9);
                this.f34044t.m35324c(i9, cVar);
                if (i9 != ((int) (2097151 & f34035w.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i10 = iB + 1;
                cVar.start();
                return i10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private final c m36468r() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !AbstractC6232n.m30999a(ExecutorC7815a.this, this)) {
            return null;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: F0 */
    public final void m36469F0() {
        if (m36460P0() || m36458M0(this, 0L, 1, null)) {
            return;
        }
        m36460P0();
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m36470c0(c cVar) {
        long j8;
        int iM36490f;
        if (cVar.m36491g() != f34037y) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f34034v;
        do {
            j8 = atomicLongFieldUpdater.get(this);
            iM36490f = cVar.m36490f();
            cVar.m36494o(this.f34044t.m35323b((int) (2097151 & j8)));
        } while (!f34034v.compareAndSet(this, j8, ((2097152 + j8) & (-2097152)) | ((long) iM36490f)));
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m36475y0(10000L);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m36471d0(c cVar, int i8, int i9) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f34034v;
        while (true) {
            long j8 = atomicLongFieldUpdater.get(this);
            int iM36463Y = (int) (2097151 & j8);
            long j9 = (2097152 + j8) & (-2097152);
            if (iM36463Y == i8) {
                iM36463Y = i9 == 0 ? m36463Y(cVar) : i9;
            }
            if (iM36463Y >= 0) {
                if (f34034v.compareAndSet(this, j8, j9 | ((long) iM36463Y))) {
                    return;
                }
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m36456J(this, runnable, false, false, 6, null);
    }

    public final boolean isTerminated() {
        return f34036x.get(this) == 1;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m36472k0(AbstractRunnableC7822h abstractRunnableC7822h) {
        try {
            abstractRunnableC7822h.run();
            AbstractC7030c.m33249a();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                AbstractC7030c.m33249a();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final AbstractRunnableC7822h m36473m(Runnable runnable, boolean z8) {
        long jMo36497a = AbstractC7824j.f34079f.mo36497a();
        if (!(runnable instanceof AbstractRunnableC7822h)) {
            return AbstractC7824j.m36501b(runnable, jMo36497a, z8);
        }
        AbstractRunnableC7822h abstractRunnableC7822h = (AbstractRunnableC7822h) runnable;
        abstractRunnableC7822h.f34071n = jMo36497a;
        abstractRunnableC7822h.f34072o = z8;
        return abstractRunnableC7822h;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM35322a = this.f34044t.m35322a();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 1; i13 < iM35322a; i13++) {
            c cVar = (c) this.f34044t.m35323b(i13);
            if (cVar != null) {
                int iM36517i = cVar.f34047n.m36517i();
                int i14 = b.f34045a[cVar.f34049p.ordinal()];
                if (i14 == 1) {
                    i10++;
                } else if (i14 == 2) {
                    i9++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iM36517i);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i14 == 3) {
                    i8++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM36517i);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i14 == 4) {
                    i11++;
                    if (iM36517i > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iM36517i);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i14 != 5) {
                        throw new C2280l();
                    }
                    i12++;
                }
            }
        }
        long j8 = f34035w.get(this);
        return this.f34041q + '@' + AbstractC7010T.m33205b(this) + "[Pool Size {core = " + this.f34038n + ", max = " + this.f34039o + "}, Worker States {CPU = " + i8 + ", blocking = " + i9 + ", parked = " + i10 + ", dormant = " + i11 + ", terminated = " + i12 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f34042r.m35293c() + ", global blocking queue size = " + this.f34043s.m35293c() + ", Control State {created workers= " + ((int) (2097151 & j8)) + ", blocking tasks = " + ((int) ((4398044413952L & j8) >> 21)) + ", CPUs acquired = " + (this.f34038n - ((int) ((9223367638808264704L & j8) >> 42))) + "}]";
    }

    /* JADX INFO: renamed from: v */
    public final void m36474v(Runnable runnable, boolean z8, boolean z9) {
        AbstractC7030c.m33249a();
        AbstractRunnableC7822h abstractRunnableC7822hM36473m = m36473m(runnable, z8);
        boolean z10 = abstractRunnableC7822hM36473m.f34072o;
        long jAddAndGet = z10 ? f34035w.addAndGet(this, 2097152L) : 0L;
        AbstractRunnableC7822h abstractRunnableC7822hM36455H0 = m36455H0(m36468r(), abstractRunnableC7822hM36473m, z9);
        if (abstractRunnableC7822hM36455H0 != null && !m36466c(abstractRunnableC7822hM36455H0)) {
            throw new RejectedExecutionException(this.f34041q + " was terminated");
        }
        if (z10) {
            m36454A0(jAddAndGet);
        } else {
            m36469F0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX INFO: renamed from: y0 */
    public final void m36475y0(long j8) throws InterruptedException {
        int i8;
        AbstractRunnableC7822h abstractRunnableC7822hM36489e;
        if (f34036x.compareAndSet(this, 0, 1)) {
            c cVarM36468r = m36468r();
            synchronized (this.f34044t) {
                i8 = (int) (m36459O().get(this) & 2097151);
            }
            if (1 <= i8) {
                int i9 = 1;
                while (true) {
                    Object objM35323b = this.f34044t.m35323b(i9);
                    AbstractC6232n.m31000b(objM35323b);
                    c cVar = (c) objM35323b;
                    if (cVar != cVarM36468r) {
                        while (cVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar);
                            cVar.join(j8);
                        }
                        cVar.f34047n.m36518j(this.f34043s);
                    }
                    if (i9 == i8) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            this.f34043s.m35292b();
            this.f34042r.m35292b();
            while (true) {
                if (cVarM36468r == null) {
                    abstractRunnableC7822hM36489e = (AbstractRunnableC7822h) this.f34042r.m35294e();
                    if (abstractRunnableC7822hM36489e == null && (abstractRunnableC7822hM36489e = (AbstractRunnableC7822h) this.f34043s.m35294e()) == null) {
                        break;
                    }
                } else {
                    abstractRunnableC7822hM36489e = cVarM36468r.m36489e(true);
                    if (abstractRunnableC7822hM36489e == null) {
                        abstractRunnableC7822hM36489e = (AbstractRunnableC7822h) this.f34042r.m35294e();
                        if (abstractRunnableC7822hM36489e == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                m36472k0(abstractRunnableC7822hM36489e);
            }
            if (cVarM36468r != null) {
                cVarM36468r.m36495r(d.TERMINATED);
            }
            f34034v.set(this, 0L);
            f34035w.set(this, 0L);
        }
    }

    /* JADX INFO: renamed from: x7.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public final class c extends Thread {

        /* JADX INFO: renamed from: v */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f34046v = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");
        private volatile int indexInArray;

        /* JADX INFO: renamed from: n */
        public final C7826l f34047n;
        private volatile Object nextParkedWorker;

        /* JADX INFO: renamed from: o */
        private final C6214B f34048o;

        /* JADX INFO: renamed from: p */
        public d f34049p;

        /* JADX INFO: renamed from: q */
        private long f34050q;

        /* JADX INFO: renamed from: r */
        private long f34051r;

        /* JADX INFO: renamed from: s */
        private int f34052s;

        /* JADX INFO: renamed from: t */
        public boolean f34053t;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(ExecutorC7815a.this.getClass().getClassLoader());
            this.f34047n = new C7826l();
            this.f34048o = new C6214B();
            this.f34049p = d.DORMANT;
            this.nextParkedWorker = ExecutorC7815a.f34037y;
            int iNanoTime = (int) System.nanoTime();
            this.f34052s = iNanoTime == 0 ? 42 : iNanoTime;
        }

        /* JADX INFO: renamed from: b */
        private final void m36477b(AbstractRunnableC7822h abstractRunnableC7822h) {
            this.f34050q = 0L;
            if (this.f34049p == d.PARKING) {
                this.f34049p = d.BLOCKING;
            }
            if (!abstractRunnableC7822h.f34072o) {
                ExecutorC7815a.this.m36472k0(abstractRunnableC7822h);
                return;
            }
            if (m36495r(d.BLOCKING)) {
                ExecutorC7815a.this.m36469F0();
            }
            ExecutorC7815a.this.m36472k0(abstractRunnableC7822h);
            ExecutorC7815a.m36459O().addAndGet(ExecutorC7815a.this, -2097152L);
            if (this.f34049p != d.TERMINATED) {
                this.f34049p = d.DORMANT;
            }
        }

        /* JADX INFO: renamed from: c */
        private final AbstractRunnableC7822h m36478c(boolean z8) {
            AbstractRunnableC7822h abstractRunnableC7822hM36483l;
            AbstractRunnableC7822h abstractRunnableC7822hM36483l2;
            if (z8) {
                boolean z9 = m36492j(ExecutorC7815a.this.f34038n * 2) == 0;
                if (z9 && (abstractRunnableC7822hM36483l2 = m36483l()) != null) {
                    return abstractRunnableC7822hM36483l2;
                }
                AbstractRunnableC7822h abstractRunnableC7822hM36519k = this.f34047n.m36519k();
                if (abstractRunnableC7822hM36519k != null) {
                    return abstractRunnableC7822hM36519k;
                }
                if (!z9 && (abstractRunnableC7822hM36483l = m36483l()) != null) {
                    return abstractRunnableC7822hM36483l;
                }
            } else {
                AbstractRunnableC7822h abstractRunnableC7822hM36483l3 = m36483l();
                if (abstractRunnableC7822hM36483l3 != null) {
                    return abstractRunnableC7822hM36483l3;
                }
            }
            return m36487s(3);
        }

        /* JADX INFO: renamed from: d */
        private final AbstractRunnableC7822h m36479d() {
            AbstractRunnableC7822h abstractRunnableC7822hM36520l = this.f34047n.m36520l();
            if (abstractRunnableC7822hM36520l != null) {
                return abstractRunnableC7822hM36520l;
            }
            AbstractRunnableC7822h abstractRunnableC7822h = (AbstractRunnableC7822h) ExecutorC7815a.this.f34043s.m35294e();
            return abstractRunnableC7822h == null ? m36487s(1) : abstractRunnableC7822h;
        }

        /* JADX INFO: renamed from: i */
        private final boolean m36481i() {
            return this.nextParkedWorker != ExecutorC7815a.f34037y;
        }

        /* JADX INFO: renamed from: k */
        private final void m36482k() {
            if (this.f34050q == 0) {
                this.f34050q = System.nanoTime() + ExecutorC7815a.this.f34040p;
            }
            LockSupport.parkNanos(ExecutorC7815a.this.f34040p);
            if (System.nanoTime() - this.f34050q >= 0) {
                this.f34050q = 0L;
                m36488t();
            }
        }

        /* JADX INFO: renamed from: l */
        private final AbstractRunnableC7822h m36483l() {
            if (m36492j(2) == 0) {
                AbstractRunnableC7822h abstractRunnableC7822h = (AbstractRunnableC7822h) ExecutorC7815a.this.f34042r.m35294e();
                return abstractRunnableC7822h != null ? abstractRunnableC7822h : (AbstractRunnableC7822h) ExecutorC7815a.this.f34043s.m35294e();
            }
            AbstractRunnableC7822h abstractRunnableC7822h2 = (AbstractRunnableC7822h) ExecutorC7815a.this.f34043s.m35294e();
            return abstractRunnableC7822h2 != null ? abstractRunnableC7822h2 : (AbstractRunnableC7822h) ExecutorC7815a.this.f34042r.m35294e();
        }

        /* JADX INFO: renamed from: m */
        private final void m36484m() {
            loop0: while (true) {
                boolean z8 = false;
                while (true) {
                    if (ExecutorC7815a.this.isTerminated() || this.f34049p == d.TERMINATED) {
                        break loop0;
                    }
                    AbstractRunnableC7822h abstractRunnableC7822hM36489e = m36489e(this.f34053t);
                    if (abstractRunnableC7822hM36489e != null) {
                        this.f34051r = 0L;
                        m36477b(abstractRunnableC7822hM36489e);
                        break;
                    }
                    this.f34053t = false;
                    if (this.f34051r == 0) {
                        m36486q();
                    } else {
                        if (z8) {
                            m36495r(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f34051r);
                            this.f34051r = 0L;
                            break;
                        }
                        z8 = true;
                    }
                }
            }
            m36495r(d.TERMINATED);
        }

        /* JADX INFO: renamed from: p */
        private final boolean m36485p() {
            long j8;
            if (this.f34049p == d.CPU_ACQUIRED) {
                return true;
            }
            ExecutorC7815a executorC7815a = ExecutorC7815a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterM36459O = ExecutorC7815a.m36459O();
            do {
                j8 = atomicLongFieldUpdaterM36459O.get(executorC7815a);
                if (((int) ((9223367638808264704L & j8) >> 42)) == 0) {
                    return false;
                }
            } while (!ExecutorC7815a.m36459O().compareAndSet(executorC7815a, j8, j8 - 4398046511104L));
            this.f34049p = d.CPU_ACQUIRED;
            return true;
        }

        /* JADX INFO: renamed from: q */
        private final void m36486q() {
            if (!m36481i()) {
                ExecutorC7815a.this.m36470c0(this);
                return;
            }
            f34046v.set(this, -1);
            while (m36481i() && f34046v.get(this) == -1 && !ExecutorC7815a.this.isTerminated() && this.f34049p != d.TERMINATED) {
                m36495r(d.PARKING);
                Thread.interrupted();
                m36482k();
            }
        }

        /* JADX INFO: renamed from: s */
        private final AbstractRunnableC7822h m36487s(int i8) {
            int i9 = (int) (ExecutorC7815a.m36459O().get(ExecutorC7815a.this) & 2097151);
            if (i9 < 2) {
                return null;
            }
            int iM36492j = m36492j(i9);
            ExecutorC7815a executorC7815a = ExecutorC7815a.this;
            long jMin = Long.MAX_VALUE;
            for (int i10 = 0; i10 < i9; i10++) {
                iM36492j++;
                if (iM36492j > i9) {
                    iM36492j = 1;
                }
                c cVar = (c) executorC7815a.f34044t.m35323b(iM36492j);
                if (cVar != null && cVar != this) {
                    long jM36521r = cVar.f34047n.m36521r(i8, this.f34048o);
                    if (jM36521r == -1) {
                        C6214B c6214b = this.f34048o;
                        AbstractRunnableC7822h abstractRunnableC7822h = (AbstractRunnableC7822h) c6214b.f27849n;
                        c6214b.f27849n = null;
                        return abstractRunnableC7822h;
                    }
                    if (jM36521r > 0) {
                        jMin = Math.min(jMin, jM36521r);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f34051r = jMin;
            return null;
        }

        /* JADX INFO: renamed from: t */
        private final void m36488t() {
            ExecutorC7815a executorC7815a = ExecutorC7815a.this;
            synchronized (executorC7815a.f34044t) {
                try {
                    if (executorC7815a.isTerminated()) {
                        return;
                    }
                    if (((int) (ExecutorC7815a.m36459O().get(executorC7815a) & 2097151)) <= executorC7815a.f34038n) {
                        return;
                    }
                    if (f34046v.compareAndSet(this, -1, 1)) {
                        int i8 = this.indexInArray;
                        m36493n(0);
                        executorC7815a.m36471d0(this, i8, 0);
                        int andDecrement = (int) (2097151 & ExecutorC7815a.m36459O().getAndDecrement(executorC7815a));
                        if (andDecrement != i8) {
                            Object objM35323b = executorC7815a.f34044t.m35323b(andDecrement);
                            AbstractC6232n.m31000b(objM35323b);
                            c cVar = (c) objM35323b;
                            executorC7815a.f34044t.m35324c(i8, cVar);
                            cVar.m36493n(i8);
                            executorC7815a.m36471d0(cVar, andDecrement, i8);
                        }
                        executorC7815a.f34044t.m35324c(andDecrement, null);
                        C2267A c2267a = C2267A.f9604a;
                        this.f34049p = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final AbstractRunnableC7822h m36489e(boolean z8) {
            return m36485p() ? m36478c(z8) : m36479d();
        }

        /* JADX INFO: renamed from: f */
        public final int m36490f() {
            return this.indexInArray;
        }

        /* JADX INFO: renamed from: g */
        public final Object m36491g() {
            return this.nextParkedWorker;
        }

        /* JADX INFO: renamed from: j */
        public final int m36492j(int i8) {
            int i9 = this.f34052s;
            int i10 = i9 ^ (i9 << 13);
            int i11 = i10 ^ (i10 >> 17);
            int i12 = i11 ^ (i11 << 5);
            this.f34052s = i12;
            int i13 = i8 - 1;
            return (i13 & i8) == 0 ? i12 & i13 : (i12 & Integer.MAX_VALUE) % i8;
        }

        /* JADX INFO: renamed from: n */
        public final void m36493n(int i8) {
            StringBuilder sb = new StringBuilder();
            sb.append(ExecutorC7815a.this.f34041q);
            sb.append("-worker-");
            sb.append(i8 == 0 ? "TERMINATED" : String.valueOf(i8));
            setName(sb.toString());
            this.indexInArray = i8;
        }

        /* JADX INFO: renamed from: o */
        public final void m36494o(Object obj) {
            this.nextParkedWorker = obj;
        }

        /* JADX INFO: renamed from: r */
        public final boolean m36495r(d dVar) {
            d dVar2 = this.f34049p;
            boolean z8 = dVar2 == d.CPU_ACQUIRED;
            if (z8) {
                ExecutorC7815a.m36459O().addAndGet(ExecutorC7815a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f34049p = dVar;
            }
            return z8;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m36484m();
        }

        public c(ExecutorC7815a executorC7815a, int i8) {
            this();
            m36493n(i8);
        }
    }
}
