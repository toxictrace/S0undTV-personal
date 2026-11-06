package p386p4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: p4.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6870D implements InterfaceC6877K {

    /* JADX INFO: renamed from: a */
    private final Executor f29843a;

    /* JADX INFO: renamed from: b */
    private final Object f29844b = new Object();

    /* JADX INFO: renamed from: c */
    private InterfaceC6889f f29845c;

    public C6870D(Executor executor, InterfaceC6889f interfaceC6889f) {
        this.f29843a = executor;
        this.f29845c = interfaceC6889f;
    }

    @Override // p386p4.InterfaceC6877K
    /* JADX INFO: renamed from: c */
    public final void mo32743c(AbstractC6895l abstractC6895l) {
        synchronized (this.f29844b) {
            try {
                if (this.f29845c == null) {
                    return;
                }
                this.f29843a.execute(new RunnableC6869C(this, abstractC6895l));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
