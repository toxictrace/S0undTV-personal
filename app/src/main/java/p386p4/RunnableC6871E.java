package p386p4;

import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: p4.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC6871E implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractC6895l f29846n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C6872F f29847o;

    RunnableC6871E(C6872F c6872f, AbstractC6895l abstractC6895l) {
        this.f29847o = c6872f;
        this.f29846n = abstractC6895l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f29847o.f29849b) {
            try {
                C6872F c6872f = this.f29847o;
                if (c6872f.f29850c != null) {
                    c6872f.f29850c.mo13408d((Exception) AbstractC3261n.m14643j(this.f29846n.mo32766i()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
