package p276d8;

import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;
import p160R6.C2267A;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5930j implements Closeable {

    /* JADX INFO: renamed from: n */
    private final boolean f26450n;

    /* JADX INFO: renamed from: o */
    private boolean f26451o;

    /* JADX INFO: renamed from: p */
    private int f26452p;

    /* JADX INFO: renamed from: q */
    private final ReentrantLock f26453q = AbstractC5929i0.m29813b();

    /* JADX INFO: renamed from: d8.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC5917c0 {

        /* JADX INFO: renamed from: n */
        private final AbstractC5930j f26454n;

        /* JADX INFO: renamed from: o */
        private long f26455o;

        /* JADX INFO: renamed from: p */
        private boolean f26456p;

        public a(AbstractC5930j abstractC5930j, long j8) {
            AbstractC6232n.m31003e(abstractC5930j, "fileHandle");
            this.f26454n = abstractC5930j;
            this.f26455o = j8;
        }

        @Override // p276d8.InterfaceC5917c0
        /* JADX INFO: renamed from: K0 */
        public void mo7943K0(C5920e c5920e, long j8) {
            AbstractC6232n.m31003e(c5920e, "source");
            if (this.f26456p) {
                throw new IllegalStateException("closed");
            }
            this.f26454n.m29820d0(this.f26455o, c5920e, j8);
            this.f26455o += j8;
        }

        @Override // p276d8.InterfaceC5917c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f26456p) {
                return;
            }
            this.f26456p = true;
            ReentrantLock reentrantLockM29828n = this.f26454n.m29828n();
            reentrantLockM29828n.lock();
            try {
                this.f26454n.f26452p--;
                if (this.f26454n.f26452p == 0 && this.f26454n.f26451o) {
                    C2267A c2267a = C2267A.f9604a;
                    reentrantLockM29828n.unlock();
                    this.f26454n.mo29829r();
                    return;
                }
                reentrantLockM29828n.unlock();
            } catch (Throwable th) {
                reentrantLockM29828n.unlock();
                throw th;
            }
        }

        @Override // p276d8.InterfaceC5917c0
        /* JADX INFO: renamed from: e */
        public C5923f0 mo11118e() {
            return C5923f0.f26432e;
        }

        @Override // p276d8.InterfaceC5917c0, java.io.Flushable
        public void flush() {
            if (this.f26456p) {
                throw new IllegalStateException("closed");
            }
            this.f26454n.mo29830v();
        }
    }

    /* JADX INFO: renamed from: d8.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC5921e0 {

        /* JADX INFO: renamed from: n */
        private final AbstractC5930j f26457n;

        /* JADX INFO: renamed from: o */
        private long f26458o;

        /* JADX INFO: renamed from: p */
        private boolean f26459p;

        public b(AbstractC5930j abstractC5930j, long j8) {
            AbstractC6232n.m31003e(abstractC5930j, "fileHandle");
            this.f26457n = abstractC5930j;
            this.f26458o = j8;
        }

        @Override // p276d8.InterfaceC5921e0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f26459p) {
                return;
            }
            this.f26459p = true;
            ReentrantLock reentrantLockM29828n = this.f26457n.m29828n();
            reentrantLockM29828n.lock();
            try {
                this.f26457n.f26452p--;
                if (this.f26457n.f26452p == 0 && this.f26457n.f26451o) {
                    C2267A c2267a = C2267A.f9604a;
                    reentrantLockM29828n.unlock();
                    this.f26457n.mo29829r();
                    return;
                }
                reentrantLockM29828n.unlock();
            } catch (Throwable th) {
                reentrantLockM29828n.unlock();
                throw th;
            }
        }

        @Override // p276d8.InterfaceC5921e0
        /* JADX INFO: renamed from: e */
        public C5923f0 mo6869e() {
            return C5923f0.f26432e;
        }

        @Override // p276d8.InterfaceC5921e0
        /* JADX INFO: renamed from: p */
        public long mo6870p(C5920e c5920e, long j8) {
            AbstractC6232n.m31003e(c5920e, "sink");
            if (this.f26459p) {
                throw new IllegalStateException("closed");
            }
            long jM29815X = this.f26457n.m29815X(this.f26458o, c5920e, j8);
            if (jM29815X != -1) {
                this.f26458o += jM29815X;
            }
            return jM29815X;
        }
    }

    public AbstractC5930j(boolean z8) {
        this.f26450n = z8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final long m29815X(long j8, C5920e c5920e, long j9) {
        if (j9 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j9).toString());
        }
        long j10 = j9 + j8;
        long j11 = j8;
        while (j11 < j10) {
            C5911Z c5911zM29741e1 = c5920e.m29741e1(1);
            byte[] bArr = c5911zM29741e1.f26394a;
            int i8 = c5911zM29741e1.f26396c;
            int iMo29823J = mo29823J(j11, bArr, i8, (int) Math.min(j10 - j11, 8192 - i8));
            if (iMo29823J == -1) {
                if (c5911zM29741e1.f26395b == c5911zM29741e1.f26396c) {
                    c5920e.f26420n = c5911zM29741e1.m29658b();
                    C5913a0.m29668b(c5911zM29741e1);
                }
                if (j8 != j11) {
                    break;
                }
                return -1L;
            }
            c5911zM29741e1.f26396c += iMo29823J;
            long j12 = iMo29823J;
            j11 += j12;
            c5920e.m29729S0(c5920e.size() + j12);
        }
        return j11 - j8;
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ InterfaceC5917c0 m29816Z(AbstractC5930j abstractC5930j, long j8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i8 & 1) != 0) {
            j8 = 0;
        }
        return abstractC5930j.m29826Y(j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final void m29820d0(long j8, C5920e c5920e, long j9) {
        AbstractC5914b.m29671b(c5920e.size(), 0L, j9);
        long j10 = j8 + j9;
        long j11 = j8;
        while (j11 < j10) {
            C5911Z c5911z = c5920e.f26420n;
            AbstractC6232n.m31000b(c5911z);
            int iMin = (int) Math.min(j10 - j11, c5911z.f26396c - c5911z.f26395b);
            mo29825V(j11, c5911z.f26394a, c5911z.f26395b, iMin);
            c5911z.f26395b += iMin;
            long j12 = iMin;
            j11 += j12;
            c5920e.m29729S0(c5920e.size() - j12);
            if (c5911z.f26395b == c5911z.f26396c) {
                c5920e.f26420n = c5911z.m29658b();
                C5913a0.m29668b(c5911z);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    protected abstract int mo29823J(long j8, byte[] bArr, int i8, int i9);

    /* JADX INFO: renamed from: O */
    protected abstract long mo29824O();

    /* JADX INFO: renamed from: V */
    protected abstract void mo29825V(long j8, byte[] bArr, int i8, int i9);

    /* JADX INFO: renamed from: Y */
    public final InterfaceC5917c0 m29826Y(long j8) {
        if (!this.f26450n) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f26453q;
        reentrantLock.lock();
        try {
            if (this.f26451o) {
                throw new IllegalStateException("closed");
            }
            this.f26452p++;
            reentrantLock.unlock();
            return new a(this, j8);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final InterfaceC5921e0 m29827c0(long j8) {
        ReentrantLock reentrantLock = this.f26453q;
        reentrantLock.lock();
        try {
            if (this.f26451o) {
                throw new IllegalStateException("closed");
            }
            this.f26452p++;
            reentrantLock.unlock();
            return new b(this, j8);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f26453q;
        reentrantLock.lock();
        try {
            if (this.f26451o) {
                reentrantLock.unlock();
                return;
            }
            this.f26451o = true;
            if (this.f26452p != 0) {
                reentrantLock.unlock();
                return;
            }
            C2267A c2267a = C2267A.f9604a;
            reentrantLock.unlock();
            mo29829r();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (!this.f26450n) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock = this.f26453q;
        reentrantLock.lock();
        try {
            if (this.f26451o) {
                throw new IllegalStateException("closed");
            }
            C2267A c2267a = C2267A.f9604a;
            reentrantLock.unlock();
            mo29830v();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    public final ReentrantLock m29828n() {
        return this.f26453q;
    }

    /* JADX INFO: renamed from: r */
    protected abstract void mo29829r();

    public final long size() {
        ReentrantLock reentrantLock = this.f26453q;
        reentrantLock.lock();
        try {
            if (this.f26451o) {
                throw new IllegalStateException("closed");
            }
            C2267A c2267a = C2267A.f9604a;
            reentrantLock.unlock();
            return mo29824O();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    protected abstract void mo29830v();
}
