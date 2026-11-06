package p386p4;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: p4.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6902s implements InterfaceC6903t {

    /* JADX INFO: renamed from: a */
    private final CountDownLatch f29880a = new CountDownLatch(1);

    /* synthetic */ C6902s(AbstractC6901r abstractC6901r) {
    }

    @Override // p386p4.InterfaceC6891h
    /* JADX INFO: renamed from: a */
    public final void mo1123a(Object obj) {
        this.f29880a.countDown();
    }

    @Override // p386p4.InterfaceC6888e
    /* JADX INFO: renamed from: b */
    public final void mo27964b() {
        this.f29880a.countDown();
    }

    /* JADX INFO: renamed from: c */
    public final void m32799c() throws InterruptedException {
        this.f29880a.await();
    }

    @Override // p386p4.InterfaceC6890g
    /* JADX INFO: renamed from: d */
    public final void mo13408d(Exception exc) {
        this.f29880a.countDown();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m32800e(long j8, TimeUnit timeUnit) {
        return this.f29880a.await(j8, timeUnit);
    }
}
