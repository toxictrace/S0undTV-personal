package p386p4;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: p4.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC6883Q implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C6882P f29872n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Callable f29873o;

    RunnableC6883Q(C6882P c6882p, Callable callable) {
        this.f29872n = c6882p;
        this.f29873o = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f29872n.m32774q(this.f29873o.call());
        } catch (Exception e9) {
            this.f29872n.m32773p(e9);
        } catch (Throwable th) {
            this.f29872n.m32773p(new RuntimeException(th));
        }
    }
}
