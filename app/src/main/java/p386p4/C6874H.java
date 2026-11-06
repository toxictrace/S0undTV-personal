package p386p4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: p4.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6874H implements InterfaceC6877K {

    /* JADX INFO: renamed from: a */
    private final Executor f29853a;

    /* JADX INFO: renamed from: b */
    private final Object f29854b = new Object();

    /* JADX INFO: renamed from: c */
    private InterfaceC6891h f29855c;

    public C6874H(Executor executor, InterfaceC6891h interfaceC6891h) {
        this.f29853a = executor;
        this.f29855c = interfaceC6891h;
    }

    @Override // p386p4.InterfaceC6877K
    /* JADX INFO: renamed from: c */
    public final void mo32743c(AbstractC6895l abstractC6895l) {
        if (abstractC6895l.mo32770m()) {
            synchronized (this.f29854b) {
                try {
                    if (this.f29855c == null) {
                        return;
                    }
                    this.f29853a.execute(new RunnableC6873G(this, abstractC6895l));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
