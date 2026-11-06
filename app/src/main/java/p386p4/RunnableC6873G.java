package p386p4;

/* JADX INFO: renamed from: p4.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC6873G implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractC6895l f29851n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C6874H f29852o;

    RunnableC6873G(C6874H c6874h, AbstractC6895l abstractC6895l) {
        this.f29852o = c6874h;
        this.f29851n = abstractC6895l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f29852o.f29854b) {
            try {
                C6874H c6874h = this.f29852o;
                if (c6874h.f29855c != null) {
                    c6874h.f29855c.mo1123a(this.f29851n.mo32767j());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
