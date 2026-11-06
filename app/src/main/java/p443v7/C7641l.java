package p443v7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p205W6.C2722j;
import p205W6.InterfaceC2721i;
import p398q7.AbstractC6993K;
import p398q7.AbstractC6997M;
import p398q7.AbstractC7014V;
import p398q7.InterfaceC7020Y;
import p398q7.InterfaceC7046h0;
import p398q7.InterfaceC7058n;

/* JADX INFO: renamed from: v7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7641l extends AbstractC6993K implements InterfaceC7020Y {

    /* JADX INFO: renamed from: v */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f32881v = AtomicIntegerFieldUpdater.newUpdater(C7641l.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: p */
    private final /* synthetic */ InterfaceC7020Y f32882p;

    /* JADX INFO: renamed from: q */
    private final AbstractC6993K f32883q;

    /* JADX INFO: renamed from: r */
    private final int f32884r;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: s */
    private final String f32885s;

    /* JADX INFO: renamed from: t */
    private final C7646q f32886t;

    /* JADX INFO: renamed from: u */
    private final Object f32887u;

    /* JADX INFO: renamed from: v7.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a implements Runnable {

        /* JADX INFO: renamed from: n */
        private Runnable f32888n;

        public a(Runnable runnable) {
            this.f32888n = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i8 = 0;
            while (true) {
                try {
                    this.f32888n.run();
                } catch (Throwable th) {
                    AbstractC6997M.m33191a(C2722j.f11421n, th);
                }
                try {
                    Runnable runnableM35269o1 = C7641l.this.m35269o1();
                    if (runnableM35269o1 == null) {
                        return;
                    }
                    this.f32888n = runnableM35269o1;
                    i8++;
                    if (i8 >= 16 && AbstractC7639j.m35259d(C7641l.this.f32883q, C7641l.this)) {
                        AbstractC7639j.m35258c(C7641l.this.f32883q, C7641l.this, this);
                        return;
                    }
                } catch (Throwable th2) {
                    Object obj = C7641l.this.f32887u;
                    C7641l c7641l = C7641l.this;
                    synchronized (obj) {
                        C7641l.m35268n1().decrementAndGet(c7641l);
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7641l(AbstractC6993K abstractC6993K, int i8, String str) {
        InterfaceC7020Y interfaceC7020Y = abstractC6993K instanceof InterfaceC7020Y ? (InterfaceC7020Y) abstractC6993K : null;
        this.f32882p = interfaceC7020Y == null ? AbstractC7014V.m33217a() : interfaceC7020Y;
        this.f32883q = abstractC6993K;
        this.f32884r = i8;
        this.f32885s = str;
        this.f32886t = new C7646q(false);
        this.f32887u = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n1 */
    public static final /* synthetic */ AtomicIntegerFieldUpdater m35268n1() {
        return f32881v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o1 */
    public final Runnable m35269o1() {
        while (true) {
            Runnable runnable = (Runnable) this.f32886t.m35294e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f32887u) {
                f32881v.decrementAndGet(this);
                if (this.f32886t.m35293c() == 0) {
                    return null;
                }
                f32881v.incrementAndGet(this);
            }
        }
    }

    /* JADX INFO: renamed from: p1 */
    private final boolean m35270p1() {
        synchronized (this.f32887u) {
            if (f32881v.get(this) >= this.f32884r) {
                return false;
            }
            f32881v.incrementAndGet(this);
            return true;
        }
    }

    @Override // p398q7.InterfaceC7020Y
    /* JADX INFO: renamed from: O */
    public void mo33228O(long j8, InterfaceC7058n interfaceC7058n) {
        this.f32882p.mo33228O(j8, interfaceC7058n);
    }

    @Override // p398q7.InterfaceC7020Y
    /* JADX INFO: renamed from: Z */
    public InterfaceC7046h0 mo33214Z(long j8, Runnable runnable, InterfaceC2721i interfaceC2721i) {
        return this.f32882p.mo33214Z(j8, runnable, interfaceC2721i);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: d1 */
    public void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        Runnable runnableM35269o1;
        this.f32886t.m35291a(runnable);
        if (f32881v.get(this) >= this.f32884r || !m35270p1() || (runnableM35269o1 = m35269o1()) == null) {
            return;
        }
        try {
            AbstractC7639j.m35258c(this.f32883q, this, new a(runnableM35269o1));
        } catch (Throwable th) {
            f32881v.decrementAndGet(this);
            throw th;
        }
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: e1 */
    public void mo33183e1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        Runnable runnableM35269o1;
        this.f32886t.m35291a(runnable);
        if (f32881v.get(this) >= this.f32884r || !m35270p1() || (runnableM35269o1 = m35269o1()) == null) {
            return;
        }
        try {
            this.f32883q.mo33183e1(this, new a(runnableM35269o1));
        } catch (Throwable th) {
            f32881v.decrementAndGet(this);
            throw th;
        }
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: h1 */
    public AbstractC6993K mo33185h1(int i8, String str) {
        AbstractC7642m.m35271a(i8);
        return i8 >= this.f32884r ? AbstractC7642m.m35272b(this, str) : super.mo33185h1(i8, str);
    }

    @Override // p398q7.AbstractC6993K
    public String toString() {
        String str = this.f32885s;
        if (str != null) {
            return str;
        }
        return this.f32883q + ".limitedParallelism(" + this.f32884r + ')';
    }
}
