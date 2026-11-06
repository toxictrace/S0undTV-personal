package p010B0;

/* JADX INFO: renamed from: B0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0155k {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0149h f521a;

    /* JADX INFO: renamed from: b */
    private boolean f522b;

    public C0155k() {
        this(InterfaceC0149h.f495a);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m519a() {
        while (!this.f522b) {
            this.f521a.mo248f();
            wait();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m520b() {
        boolean z8 = false;
        while (!this.f522b) {
            try {
                this.f521a.mo248f();
                wait();
            } catch (InterruptedException unused) {
                z8 = true;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized boolean m521c(long j8) {
        try {
            if (j8 <= 0) {
                return this.f522b;
            }
            long jMo245c = this.f521a.mo245c();
            long j9 = j8 + jMo245c;
            if (j9 < jMo245c) {
                m520b();
            } else {
                boolean z8 = false;
                while (!this.f522b && jMo245c < j9) {
                    try {
                        this.f521a.mo248f();
                        wait(j9 - jMo245c);
                    } catch (InterruptedException unused) {
                        z8 = true;
                    }
                    jMo245c = this.f521a.mo245c();
                }
                if (z8) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.f522b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m522d() {
        boolean z8;
        z8 = this.f522b;
        this.f522b = false;
        return z8;
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m523e() {
        return this.f522b;
    }

    /* JADX INFO: renamed from: f */
    public synchronized boolean m524f() {
        if (this.f522b) {
            return false;
        }
        this.f522b = true;
        notifyAll();
        return true;
    }

    public C0155k(InterfaceC0149h interfaceC0149h) {
        this.f521a = interfaceC0149h;
    }
}
