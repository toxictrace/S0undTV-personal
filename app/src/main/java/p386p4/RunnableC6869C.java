package p386p4;

/* JADX INFO: renamed from: p4.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC6869C implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractC6895l f29841n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C6870D f29842o;

    RunnableC6869C(C6870D c6870d, AbstractC6895l abstractC6895l) {
        this.f29842o = c6870d;
        this.f29841n = abstractC6895l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f29842o.f29844b) {
            try {
                C6870D c6870d = this.f29842o;
                if (c6870d.f29845c != null) {
                    c6870d.f29845c.mo98a(this.f29841n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
