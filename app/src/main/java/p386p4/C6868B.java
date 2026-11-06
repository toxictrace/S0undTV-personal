package p386p4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: p4.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6868B implements InterfaceC6877K {

    /* JADX INFO: renamed from: a */
    private final Executor f29838a;

    /* JADX INFO: renamed from: b */
    private final Object f29839b = new Object();

    /* JADX INFO: renamed from: c */
    private InterfaceC6888e f29840c;

    public C6868B(Executor executor, InterfaceC6888e interfaceC6888e) {
        this.f29838a = executor;
        this.f29840c = interfaceC6888e;
    }

    @Override // p386p4.InterfaceC6877K
    /* JADX INFO: renamed from: c */
    public final void mo32743c(AbstractC6895l abstractC6895l) {
        if (abstractC6895l.mo32768k()) {
            synchronized (this.f29839b) {
                try {
                    if (this.f29840c == null) {
                        return;
                    }
                    this.f29838a.execute(new RunnableC6867A(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
