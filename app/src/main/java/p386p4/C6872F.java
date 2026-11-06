package p386p4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: p4.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6872F implements InterfaceC6877K {

    /* JADX INFO: renamed from: a */
    private final Executor f29848a;

    /* JADX INFO: renamed from: b */
    private final Object f29849b = new Object();

    /* JADX INFO: renamed from: c */
    private InterfaceC6890g f29850c;

    public C6872F(Executor executor, InterfaceC6890g interfaceC6890g) {
        this.f29848a = executor;
        this.f29850c = interfaceC6890g;
    }

    @Override // p386p4.InterfaceC6877K
    /* JADX INFO: renamed from: c */
    public final void mo32743c(AbstractC6895l abstractC6895l) {
        if (abstractC6895l.mo32770m() || abstractC6895l.mo32768k()) {
            return;
        }
        synchronized (this.f29849b) {
            try {
                if (this.f29850c == null) {
                    return;
                }
                this.f29848a.execute(new RunnableC6871E(this, abstractC6895l));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
