package p386p4;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: renamed from: p4.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6878L {

    /* JADX INFO: renamed from: a */
    private final Object f29861a = new Object();

    /* JADX INFO: renamed from: b */
    private Queue f29862b;

    /* JADX INFO: renamed from: c */
    private boolean f29863c;

    C6878L() {
    }

    /* JADX INFO: renamed from: a */
    public final void m32751a(InterfaceC6877K interfaceC6877K) {
        synchronized (this.f29861a) {
            try {
                if (this.f29862b == null) {
                    this.f29862b = new ArrayDeque();
                }
                this.f29862b.add(interfaceC6877K);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m32752b(AbstractC6895l abstractC6895l) {
        InterfaceC6877K interfaceC6877K;
        synchronized (this.f29861a) {
            if (this.f29862b != null && !this.f29863c) {
                this.f29863c = true;
                while (true) {
                    synchronized (this.f29861a) {
                        try {
                            interfaceC6877K = (InterfaceC6877K) this.f29862b.poll();
                            if (interfaceC6877K == null) {
                                this.f29863c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    interfaceC6877K.mo32743c(abstractC6895l);
                }
            }
        }
    }
}
