package p386p4;

/* JADX INFO: renamed from: p4.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC6867A implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C6868B f29837n;

    RunnableC6867A(C6868B c6868b) {
        this.f29837n = c6868b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f29837n.f29839b) {
            try {
                C6868B c6868b = this.f29837n;
                if (c6868b.f29840c != null) {
                    c6868b.f29840c.mo27964b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
