package p386p4;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: p4.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6909z implements InterfaceC6891h, InterfaceC6890g, InterfaceC6888e, InterfaceC6877K {

    /* JADX INFO: renamed from: a */
    private final Executor f29897a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6886c f29898b;

    /* JADX INFO: renamed from: c */
    private final C6882P f29899c;

    public C6909z(Executor executor, InterfaceC6886c interfaceC6886c, C6882P c6882p) {
        this.f29897a = executor;
        this.f29898b = interfaceC6886c;
        this.f29899c = c6882p;
    }

    @Override // p386p4.InterfaceC6891h
    /* JADX INFO: renamed from: a */
    public final void mo1123a(Object obj) {
        this.f29899c.m32774q(obj);
    }

    @Override // p386p4.InterfaceC6888e
    /* JADX INFO: renamed from: b */
    public final void mo27964b() {
        this.f29899c.m32775r();
    }

    @Override // p386p4.InterfaceC6877K
    /* JADX INFO: renamed from: c */
    public final void mo32743c(AbstractC6895l abstractC6895l) {
        this.f29897a.execute(new RunnableC6908y(this, abstractC6895l));
    }

    @Override // p386p4.InterfaceC6890g
    /* JADX INFO: renamed from: d */
    public final void mo13408d(Exception exc) {
        this.f29899c.m32773p(exc);
    }
}
