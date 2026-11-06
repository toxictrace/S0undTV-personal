package p454x0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p045F.AbstractC0440e;
import p160R6.C2267A;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: x0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7754e {

    /* JADX INFO: renamed from: a */
    private final C7753d f33551a = new C7753d();

    /* JADX INFO: renamed from: b */
    private final Map f33552b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    private final Set f33553c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    private volatile boolean f33554d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m35924f(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                AbstractC0440e.m2031a(autoCloseable);
            } catch (Exception e9) {
                throw new RuntimeException(e9);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m35925d(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(autoCloseable, "closeable");
        if (this.f33554d) {
            m35924f(autoCloseable);
            return;
        }
        synchronized (this.f33551a) {
            autoCloseable2 = (AutoCloseable) this.f33552b.put(str, autoCloseable);
        }
        m35924f(autoCloseable2);
    }

    /* JADX INFO: renamed from: e */
    public final void m35926e() {
        if (this.f33554d) {
            return;
        }
        this.f33554d = true;
        synchronized (this.f33551a) {
            try {
                Iterator it = this.f33552b.values().iterator();
                while (it.hasNext()) {
                    m35924f((AutoCloseable) it.next());
                }
                Iterator it2 = this.f33553c.iterator();
                while (it2.hasNext()) {
                    m35924f((AutoCloseable) it2.next());
                }
                this.f33553c.clear();
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final AutoCloseable m35927g(String str) {
        AutoCloseable autoCloseable;
        AbstractC6232n.m31003e(str, "key");
        synchronized (this.f33551a) {
            autoCloseable = (AutoCloseable) this.f33552b.get(str);
        }
        return autoCloseable;
    }
}
