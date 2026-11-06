package p411s2;

import java.util.HashMap;
import java.util.Map;
import p320i2.AbstractC6340v;
import p320i2.InterfaceC6304I;
import p402r2.C7114n;

/* JADX INFO: renamed from: s2.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7203K {

    /* JADX INFO: renamed from: e */
    private static final String f31352e = AbstractC6340v.m31331i("WorkTimer");

    /* JADX INFO: renamed from: a */
    final InterfaceC6304I f31353a;

    /* JADX INFO: renamed from: b */
    final Map f31354b = new HashMap();

    /* JADX INFO: renamed from: c */
    final Map f31355c = new HashMap();

    /* JADX INFO: renamed from: d */
    final Object f31356d = new Object();

    /* JADX INFO: renamed from: s2.K$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo22135a(C7114n c7114n);
    }

    /* JADX INFO: renamed from: s2.K$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b implements Runnable {

        /* JADX INFO: renamed from: n */
        private final C7203K f31357n;

        /* JADX INFO: renamed from: o */
        private final C7114n f31358o;

        b(C7203K c7203k, C7114n c7114n) {
            this.f31357n = c7203k;
            this.f31358o = c7114n;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f31357n.f31356d) {
                try {
                    if (((b) this.f31357n.f31354b.remove(this.f31358o)) != null) {
                        a aVar = (a) this.f31357n.f31355c.remove(this.f31358o);
                        if (aVar != null) {
                            aVar.mo22135a(this.f31358o);
                        }
                    } else {
                        AbstractC6340v.m31329e().mo31332a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f31358o));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public C7203K(InterfaceC6304I interfaceC6304I) {
        this.f31353a = interfaceC6304I;
    }

    /* JADX INFO: renamed from: a */
    public void m33963a(C7114n c7114n, long j8, a aVar) {
        synchronized (this.f31356d) {
            AbstractC6340v.m31329e().mo31332a(f31352e, "Starting timer for " + c7114n);
            m33964b(c7114n);
            b bVar = new b(this, c7114n);
            this.f31354b.put(c7114n, bVar);
            this.f31355c.put(c7114n, aVar);
            this.f31353a.mo31228a(j8, bVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m33964b(C7114n c7114n) {
        synchronized (this.f31356d) {
            try {
                if (((b) this.f31354b.remove(c7114n)) != null) {
                    AbstractC6340v.m31329e().mo31332a(f31352e, "Stopping timer for " + c7114n);
                    this.f31355c.remove(c7114n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
