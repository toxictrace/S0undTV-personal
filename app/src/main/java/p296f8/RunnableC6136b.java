package p296f8;

import java.util.logging.Level;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: f8.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class RunnableC6136b implements Runnable, InterfaceC6146l {

    /* JADX INFO: renamed from: n */
    private final C6145k f27292n = new C6145k();

    /* JADX INFO: renamed from: o */
    private final C6137c f27293o;

    /* JADX INFO: renamed from: p */
    private volatile boolean f27294p;

    RunnableC6136b(C6137c c6137c) {
        this.f27293o = c6137c;
    }

    @Override // p296f8.InterfaceC6146l
    /* JADX INFO: renamed from: a */
    public void mo30714a(C6151q c6151q, Object obj) {
        C6144j c6144jM30743a = C6144j.m30743a(c6151q, obj);
        synchronized (this) {
            try {
                this.f27292n.m30745a(c6144jM30743a);
                if (!this.f27294p) {
                    this.f27294p = true;
                    this.f27293o.m30726d().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    C6144j c6144jM30747c = this.f27292n.m30747c(DateTimeConstants.MILLIS_PER_SECOND);
                    if (c6144jM30747c == null) {
                        synchronized (this) {
                            c6144jM30747c = this.f27292n.m30746b();
                            if (c6144jM30747c == null) {
                                this.f27294p = false;
                                this.f27294p = false;
                                return;
                            }
                        }
                    }
                    this.f27293o.m30728g(c6144jM30747c);
                } catch (InterruptedException e9) {
                    this.f27293o.m30727e().mo30739b(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e9);
                    this.f27294p = false;
                    return;
                }
            } catch (Throwable th) {
                this.f27294p = false;
                throw th;
            }
        }
    }
}
