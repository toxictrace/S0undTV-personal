package p181U0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0129U;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.InterfaceC0157l;
import p086J4.AbstractC1315o;
import p199W0.AbstractC2652a;
import p199W0.InterfaceExecutorC2653b;

/* JADX INFO: renamed from: U0.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2520o {

    /* JADX INFO: renamed from: d */
    public static final c f10745d = m12007g(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e */
    public static final c f10746e = m12007g(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f */
    public static final c f10747f;

    /* JADX INFO: renamed from: g */
    public static final c f10748g;

    /* JADX INFO: renamed from: a */
    private final InterfaceExecutorC2653b f10749a;

    /* JADX INFO: renamed from: b */
    private d f10750b;

    /* JADX INFO: renamed from: c */
    private IOException f10751c;

    /* JADX INFO: renamed from: U0.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: p */
        c mo7061p(e eVar, long j8, long j9, IOException iOException, int i8);

        /* JADX INFO: renamed from: r */
        void mo7063r(e eVar, long j8, long j9, int i8);

        /* JADX INFO: renamed from: s */
        void mo7064s(e eVar, long j8, long j9);

        /* JADX INFO: renamed from: w */
        void mo7067w(e eVar, long j8, long j9, boolean z8);
    }

    /* JADX INFO: renamed from: U0.o$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private final int f10752a;

        /* JADX INFO: renamed from: b */
        private final long f10753b;

        /* JADX INFO: renamed from: c */
        public boolean m12019c() {
            int i8 = this.f10752a;
            return i8 == 0 || i8 == 1;
        }

        private c(int i8, long j8) {
            this.f10752a = i8;
            this.f10753b = j8;
        }
    }

    /* JADX INFO: renamed from: U0.o$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class d extends Handler implements Runnable {

        /* JADX INFO: renamed from: n */
        public final int f10754n;

        /* JADX INFO: renamed from: o */
        private final e f10755o;

        /* JADX INFO: renamed from: p */
        private final long f10756p;

        /* JADX INFO: renamed from: q */
        private b f10757q;

        /* JADX INFO: renamed from: r */
        private IOException f10758r;

        /* JADX INFO: renamed from: s */
        private int f10759s;

        /* JADX INFO: renamed from: t */
        private Thread f10760t;

        /* JADX INFO: renamed from: u */
        private boolean f10761u;

        /* JADX INFO: renamed from: v */
        private volatile boolean f10762v;

        public d(Looper looper, e eVar, b bVar, int i8, long j8) {
            super(looper);
            this.f10755o = eVar;
            this.f10757q = bVar;
            this.f10754n = i8;
            this.f10756p = j8;
        }

        /* JADX INFO: renamed from: b */
        private void m12020b() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((b) AbstractC1315o.m5662p(this.f10757q)).mo7063r(this.f10755o, jElapsedRealtime, jElapsedRealtime - this.f10756p, this.f10759s);
            this.f10758r = null;
            C2520o.this.f10749a.execute((Runnable) AbstractC1315o.m5662p(C2520o.this.f10750b));
        }

        /* JADX INFO: renamed from: c */
        private void m12021c() {
            C2520o.this.f10750b = null;
        }

        /* JADX INFO: renamed from: d */
        private long m12022d() {
            return Math.min((this.f10759s - 1) * DateTimeConstants.MILLIS_PER_SECOND, 5000);
        }

        /* JADX INFO: renamed from: a */
        public void m12023a(boolean z8) {
            this.f10762v = z8;
            this.f10758r = null;
            if (hasMessages(1)) {
                this.f10761u = true;
                removeMessages(1);
                if (!z8) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f10761u = true;
                        this.f10755o.mo9817c();
                        Thread thread = this.f10760t;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z8) {
                m12021c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) AbstractC1315o.m5662p(this.f10757q)).mo7067w(this.f10755o, jElapsedRealtime, jElapsedRealtime - this.f10756p, true);
                this.f10757q = null;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m12024e(int i8) throws IOException {
            IOException iOException = this.f10758r;
            if (iOException != null && this.f10759s > i8) {
                throw iOException;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m12025f(long j8) {
            AbstractC1315o.m5667u(C2520o.this.f10750b == null);
            C2520o.this.f10750b = this;
            if (j8 > 0) {
                sendEmptyMessageDelayed(1, j8);
            } else {
                m12020b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f10762v) {
                return;
            }
            int i8 = message.what;
            if (i8 == 1) {
                m12020b();
                return;
            }
            if (i8 == 4) {
                throw ((Error) message.obj);
            }
            m12021c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j8 = jElapsedRealtime - this.f10756p;
            b bVar = (b) AbstractC1315o.m5662p(this.f10757q);
            if (this.f10761u) {
                bVar.mo7067w(this.f10755o, jElapsedRealtime, j8, false);
                return;
            }
            int i9 = message.what;
            if (i9 == 2) {
                try {
                    bVar.mo7064s(this.f10755o, jElapsedRealtime, j8);
                    return;
                } catch (RuntimeException e9) {
                    AbstractC0172u.m609d("LoadTask", "Unexpected exception handling load completed", e9);
                    C2520o.this.f10751c = new h(e9);
                    return;
                }
            }
            if (i9 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f10758r = iOException;
            int i10 = this.f10759s + 1;
            this.f10759s = i10;
            c cVarMo7061p = bVar.mo7061p(this.f10755o, jElapsedRealtime, j8, iOException, i10);
            if (cVarMo7061p.f10752a == 3) {
                C2520o.this.f10751c = this.f10758r;
            } else if (cVarMo7061p.f10752a != 2) {
                if (cVarMo7061p.f10752a == 1) {
                    this.f10759s = 1;
                }
                m12025f(cVarMo7061p.f10753b != -9223372036854775807L ? cVarMo7061p.f10753b : m12022d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z8;
            try {
                synchronized (this) {
                    z8 = this.f10761u;
                    this.f10760t = Thread.currentThread();
                }
                if (!z8) {
                    AbstractC0129U.m294a("load:" + this.f10755o.getClass().getSimpleName());
                    try {
                        this.f10755o.mo9815a();
                        AbstractC0129U.m295b();
                    } catch (Throwable th) {
                        AbstractC0129U.m295b();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f10760t = null;
                    Thread.interrupted();
                }
                if (this.f10762v) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e9) {
                if (this.f10762v) {
                    return;
                }
                obtainMessage(3, e9).sendToTarget();
            } catch (Error e10) {
                if (!this.f10762v) {
                    AbstractC0172u.m609d("LoadTask", "Unexpected error loading stream", e10);
                    obtainMessage(4, e10).sendToTarget();
                }
                throw e10;
            } catch (Exception e11) {
                if (this.f10762v) {
                    return;
                }
                AbstractC0172u.m609d("LoadTask", "Unexpected exception loading stream", e11);
                obtainMessage(3, new h(e11)).sendToTarget();
            } catch (OutOfMemoryError e12) {
                if (this.f10762v) {
                    return;
                }
                AbstractC0172u.m609d("LoadTask", "OutOfMemory error loading stream", e12);
                obtainMessage(3, new h(e12)).sendToTarget();
            }
        }
    }

    /* JADX INFO: renamed from: U0.o$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo9815a();

        /* JADX INFO: renamed from: c */
        void mo9817c();
    }

    /* JADX INFO: renamed from: U0.o$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
        /* JADX INFO: renamed from: f */
        void mo9790f();
    }

    /* JADX INFO: renamed from: U0.o$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class g implements Runnable {

        /* JADX INFO: renamed from: n */
        private final f f10764n;

        public g(f fVar) {
            this.f10764n = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10764n.mo9790f();
        }
    }

    /* JADX INFO: renamed from: U0.o$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class h extends IOException {
        public h(Throwable th) {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("Unexpected ");
            sb.append(th.getClass().getSimpleName());
            if (th.getMessage() != null) {
                str = ": " + th.getMessage();
            } else {
                str = "";
            }
            sb.append(str);
            super(sb.toString(), th);
        }
    }

    static {
        long j8 = -9223372036854775807L;
        f10747f = new c(2, j8);
        f10748g = new c(3, j8);
    }

    public C2520o(String str) {
        this(AbstractC2652a.m12540a(AbstractC0144e0.m367X0("ExoPlayer:Loader:" + str), new InterfaceC0157l() { // from class: U0.n
            @Override // p010B0.InterfaceC0157l
            public final void accept(Object obj) {
                ((ExecutorService) obj).shutdown();
            }
        }));
    }

    /* JADX INFO: renamed from: g */
    public static c m12007g(boolean z8, long j8) {
        return new c(z8 ? 1 : 0, j8);
    }

    /* JADX INFO: renamed from: e */
    public void m12008e() {
        ((d) AbstractC1315o.m5662p(this.f10750b)).m12023a(false);
    }

    /* JADX INFO: renamed from: f */
    public void m12009f() {
        this.f10751c = null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m12010h() {
        return this.f10751c != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m12011i() {
        return this.f10750b != null;
    }

    /* JADX INFO: renamed from: j */
    public void m12012j() throws IOException {
        m12013k(Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: k */
    public void m12013k(int i8) throws IOException {
        IOException iOException = this.f10751c;
        if (iOException != null) {
            throw iOException;
        }
        d dVar = this.f10750b;
        if (dVar != null) {
            if (i8 == Integer.MIN_VALUE) {
                i8 = dVar.f10754n;
            }
            dVar.m12024e(i8);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m12014l() {
        m12015m(null);
    }

    /* JADX INFO: renamed from: m */
    public void m12015m(f fVar) {
        d dVar = this.f10750b;
        if (dVar != null) {
            dVar.m12023a(true);
        }
        if (fVar != null) {
            this.f10749a.execute(new g(fVar));
        }
        this.f10749a.mo12541b();
    }

    /* JADX INFO: renamed from: n */
    public long m12016n(e eVar, b bVar, int i8) {
        Looper looper = (Looper) AbstractC1315o.m5662p(Looper.myLooper());
        this.f10751c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, eVar, bVar, i8, jElapsedRealtime).m12025f(0L);
        return jElapsedRealtime;
    }

    public C2520o(InterfaceExecutorC2653b interfaceExecutorC2653b) {
        this.f10749a = interfaceExecutorC2653b;
    }
}
