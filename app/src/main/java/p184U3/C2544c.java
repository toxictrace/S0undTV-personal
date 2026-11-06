package p184U3;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: U3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2544c extends Thread {

    /* JADX INFO: renamed from: n */
    private final WeakReference f10840n;

    /* JADX INFO: renamed from: o */
    private final long f10841o;

    /* JADX INFO: renamed from: p */
    final CountDownLatch f10842p = new CountDownLatch(1);

    /* JADX INFO: renamed from: q */
    boolean f10843q = false;

    public C2544c(C2542a c2542a, long j8) {
        this.f10840n = new WeakReference(c2542a);
        this.f10841o = j8;
        start();
    }

    /* JADX INFO: renamed from: a */
    private final void m12131a() {
        C2542a c2542a = (C2542a) this.f10840n.get();
        if (c2542a != null) {
            c2542a.m12126c();
            this.f10843q = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f10842p.await(this.f10841o, TimeUnit.MILLISECONDS)) {
                return;
            }
            m12131a();
        } catch (InterruptedException unused) {
            m12131a();
        }
    }
}
