package p164S1;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p160R6.C2267A;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: S1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2321a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6112a f9712a;

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f9713b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f9714c;

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f9715d;

    public C2321a(InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC6112a, "closeAction");
        this.f9712a = interfaceC6112a;
        this.f9713b = new AtomicInteger(0);
        this.f9714c = new AtomicBoolean(false);
        this.f9715d = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10826a() {
        synchronized (this) {
            if (this.f9714c.get()) {
                return false;
            }
            this.f9713b.incrementAndGet();
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m10827b() {
        return this.f9715d.get();
    }

    /* JADX INFO: renamed from: c */
    public final void m10828c() {
        synchronized (this) {
            this.f9713b.decrementAndGet();
            if (this.f9713b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            C2267A c2267a = C2267A.f9604a;
        }
    }
}
