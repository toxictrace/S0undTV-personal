package p386p4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: p4.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6907x implements InterfaceC6877K {

    /* JADX INFO: renamed from: a */
    private final Executor f29892a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6886c f29893b;

    /* JADX INFO: renamed from: c */
    private final C6882P f29894c;

    public C6907x(Executor executor, InterfaceC6886c interfaceC6886c, C6882P c6882p) {
        this.f29892a = executor;
        this.f29893b = interfaceC6886c;
        this.f29894c = c6882p;
    }

    @Override // p386p4.InterfaceC6877K
    /* JADX INFO: renamed from: c */
    public final void mo32743c(AbstractC6895l abstractC6895l) {
        this.f29892a.execute(new RunnableC6906w(this, abstractC6895l));
    }
}
