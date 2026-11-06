package p443v7;

import androidx.concurrent.futures.AbstractC3437b;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p305g7.AbstractC6226h;

/* JADX INFO: renamed from: v7.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7647r {

    /* JADX INFO: renamed from: e */
    public static final a f32895e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f32896f = AtomicReferenceFieldUpdater.newUpdater(C7647r.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: g */
    private static final /* synthetic */ AtomicLongFieldUpdater f32897g = AtomicLongFieldUpdater.newUpdater(C7647r.class, "_state$volatile");

    /* JADX INFO: renamed from: h */
    public static final C7615E f32898h = new C7615E("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a */
    private final int f32899a;

    /* JADX INFO: renamed from: b */
    private final boolean f32900b;

    /* JADX INFO: renamed from: c */
    private final int f32901c;

    /* JADX INFO: renamed from: d */
    private final /* synthetic */ AtomicReferenceArray f32902d;

    /* JADX INFO: renamed from: v7.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m35309a(long j8) {
            return (j8 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        /* JADX INFO: renamed from: b */
        public final long m35310b(long j8, int i8) {
            return m35312d(j8, 1073741823L) | ((long) i8);
        }

        /* JADX INFO: renamed from: c */
        public final long m35311c(long j8, int i8) {
            return m35312d(j8, 1152921503533105152L) | (((long) i8) << 30);
        }

        /* JADX INFO: renamed from: d */
        public final long m35312d(long j8, long j9) {
            return j8 & (~j9);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: v7.r$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f32903a;

        public b(int i8) {
            this.f32903a = i8;
        }
    }

    public C7647r(int i8, boolean z8) {
        this.f32899a = i8;
        this.f32900b = z8;
        int i9 = i8 - 1;
        this.f32901c = i9;
        this.f32902d = new AtomicReferenceArray(i8);
        if (i9 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i8 & i9) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX INFO: renamed from: b */
    private final C7647r m35295b(long j8) {
        C7647r c7647r = new C7647r(this.f32899a * 2, this.f32900b);
        int i8 = (int) (1073741823 & j8);
        int i9 = (int) ((1152921503533105152L & j8) >> 30);
        while (true) {
            int i10 = this.f32901c;
            if ((i8 & i10) == (i10 & i9)) {
                f32897g.set(c7647r, f32895e.m35312d(j8, 1152921504606846976L));
                return c7647r;
            }
            Object bVar = m35298f().get(this.f32901c & i8);
            if (bVar == null) {
                bVar = new b(i8);
            }
            c7647r.m35298f().set(c7647r.f32901c & i8, bVar);
            i8++;
        }
    }

    /* JADX INFO: renamed from: c */
    private final C7647r m35296c(long j8) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f32896f;
        while (true) {
            C7647r c7647r = (C7647r) atomicReferenceFieldUpdater.get(this);
            if (c7647r != null) {
                return c7647r;
            }
            AbstractC3437b.m15612a(f32896f, this, null, m35295b(j8));
        }
    }

    /* JADX INFO: renamed from: e */
    private final C7647r m35297e(int i8, Object obj) {
        Object obj2 = m35298f().get(this.f32901c & i8);
        if (!(obj2 instanceof b) || ((b) obj2).f32903a != i8) {
            return null;
        }
        m35298f().set(i8 & this.f32901c, obj);
        return this;
    }

    /* JADX INFO: renamed from: f */
    private final /* synthetic */ AtomicReferenceArray m35298f() {
        return this.f32902d;
    }

    /* JADX INFO: renamed from: k */
    private final long m35301k() {
        long j8;
        long j9;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f32897g;
        do {
            j8 = atomicLongFieldUpdater.get(this);
            if ((j8 & 1152921504606846976L) != 0) {
                return j8;
            }
            j9 = 1152921504606846976L | j8;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j8, j9));
        return j9;
    }

    /* JADX INFO: renamed from: n */
    private final C7647r m35302n(int i8, int i9) {
        long j8;
        int i10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f32897g;
        do {
            j8 = atomicLongFieldUpdater.get(this);
            i10 = (int) (1073741823 & j8);
            if ((1152921504606846976L & j8) != 0) {
                return m35307l();
            }
        } while (!f32897g.compareAndSet(this, j8, f32895e.m35310b(j8, i9)));
        m35298f().set(this.f32901c & i10, null);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final int m35303a(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f32897g;
        while (true) {
            long j8 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j8) != 0) {
                return f32895e.m35309a(j8);
            }
            int i8 = (int) (1073741823 & j8);
            int i9 = (int) ((1152921503533105152L & j8) >> 30);
            int i10 = this.f32901c;
            if (((i9 + 2) & i10) == (i8 & i10)) {
                return 1;
            }
            if (!this.f32900b && m35298f().get(i9 & i10) != null) {
                int i11 = this.f32899a;
                if (i11 < 1024 || ((i9 - i8) & 1073741823) > (i11 >> 1)) {
                    return 1;
                }
            } else if (f32897g.compareAndSet(this, j8, f32895e.m35311c(j8, (i9 + 1) & 1073741823))) {
                m35298f().set(i9 & i10, obj);
                C7647r c7647rM35297e = this;
                while ((f32897g.get(c7647rM35297e) & 1152921504606846976L) != 0 && (c7647rM35297e = c7647rM35297e.m35307l().m35297e(i9, obj)) != null) {
                }
                return 0;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m35304d() {
        long j8;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f32897g;
        do {
            j8 = atomicLongFieldUpdater.get(this);
            if ((j8 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j8) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j8, 2305843009213693952L | j8));
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final int m35305g() {
        long j8 = f32897g.get(this);
        return (((int) ((j8 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j8))) & 1073741823;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m35306j() {
        long j8 = f32897g.get(this);
        return ((int) (1073741823 & j8)) == ((int) ((j8 & 1152921503533105152L) >> 30));
    }

    /* JADX INFO: renamed from: l */
    public final C7647r m35307l() {
        return m35296c(m35301k());
    }

    /* JADX INFO: renamed from: m */
    public final Object m35308m() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f32897g;
        while (true) {
            long j8 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j8) != 0) {
                return f32898h;
            }
            int i8 = (int) (1073741823 & j8);
            int i9 = this.f32901c;
            if ((((int) ((1152921503533105152L & j8) >> 30)) & i9) == (i9 & i8)) {
                return null;
            }
            Object obj = m35298f().get(this.f32901c & i8);
            if (obj == null) {
                if (this.f32900b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i10 = (i8 + 1) & 1073741823;
                if (f32897g.compareAndSet(this, j8, f32895e.m35310b(j8, i10))) {
                    m35298f().set(this.f32901c & i8, null);
                    return obj;
                }
                if (this.f32900b) {
                    C7647r c7647rM35302n = this;
                    do {
                        c7647rM35302n = c7647rM35302n.m35302n(i8, i10);
                    } while (c7647rM35302n != null);
                    return obj;
                }
            }
        }
    }
}
