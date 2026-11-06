package p233Z7;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import p160R6.C2267A;
import p264c7.AbstractC4373c;
import p276d8.AbstractC5900N;
import p276d8.C5926h;
import p276d8.InterfaceC5921e0;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Z7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3125b implements InterfaceC3127d {

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f12862b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    private final CountDownLatch f12863c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d */
    public C5926h f12864d;

    /* JADX INFO: renamed from: e */
    public C5926h f12865e;

    /* JADX INFO: renamed from: f */
    private IOException f12866f;

    /* JADX INFO: renamed from: f */
    private final void m14233f() {
        try {
            InterfaceC5924g interfaceC5924gM29563c = AbstractC5900N.m29563c(mo14231e());
            try {
                C5926h c5926hMo29656y = interfaceC5924gM29563c.mo29656y(interfaceC5924gM29563c.readInt());
                C5926h c5926hMo29656y2 = interfaceC5924gM29563c.mo29656y(interfaceC5924gM29563c.readInt());
                C2267A c2267a = C2267A.f9604a;
                AbstractC4373c.m22937a(interfaceC5924gM29563c, null);
                synchronized (this) {
                    AbstractC6232n.m31000b(c5926hMo29656y);
                    m14238h(c5926hMo29656y);
                    AbstractC6232n.m31000b(c5926hMo29656y2);
                    m14239i(c5926hMo29656y2);
                }
                this.f12863c.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(interfaceC5924gM29563c, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.f12863c.countDown();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m14234g() {
        boolean z8 = false;
        while (true) {
            try {
                try {
                    m14233f();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z8 = true;
                } catch (IOException e9) {
                    this.f12866f = e9;
                    if (!z8) {
                        return;
                    }
                }
            } catch (Throwable th) {
                if (z8) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (!z8) {
            return;
        }
        Thread.currentThread().interrupt();
    }

    @Override // p233Z7.InterfaceC3127d
    /* JADX INFO: renamed from: a */
    public C5926h mo14235a() {
        C5926h c5926h = this.f12864d;
        if (c5926h != null) {
            return c5926h;
        }
        AbstractC6232n.m31013o("bytes");
        return null;
    }

    @Override // p233Z7.InterfaceC3127d
    /* JADX INFO: renamed from: b */
    public void mo14236b() {
        if (this.f12862b.get() || !this.f12862b.compareAndSet(false, true)) {
            try {
                this.f12863c.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            m14234g();
        }
        if (this.f12864d != null) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Unable to load " + mo14230d() + " resource.");
        illegalStateException.initCause(this.f12866f);
        throw illegalStateException;
    }

    @Override // p233Z7.InterfaceC3127d
    /* JADX INFO: renamed from: c */
    public C5926h mo14237c() {
        C5926h c5926h = this.f12865e;
        if (c5926h != null) {
            return c5926h;
        }
        AbstractC6232n.m31013o("exceptionBytes");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo14230d();

    /* JADX INFO: renamed from: e */
    public abstract InterfaceC5921e0 mo14231e();

    /* JADX INFO: renamed from: h */
    public void m14238h(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "<set-?>");
        this.f12864d = c5926h;
    }

    /* JADX INFO: renamed from: i */
    public void m14239i(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "<set-?>");
        this.f12865e = c5926h;
    }
}
