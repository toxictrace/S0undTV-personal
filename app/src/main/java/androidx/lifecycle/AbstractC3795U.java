package androidx.lifecycle;

import p305g7.AbstractC6232n;
import p454x0.C7754e;

/* JADX INFO: renamed from: androidx.lifecycle.U */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3795U {

    /* JADX INFO: renamed from: a */
    private final C7754e f17256a = new C7754e();

    /* JADX INFO: renamed from: a */
    public final void m18957a(String str, AutoCloseable autoCloseable) {
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(autoCloseable, "closeable");
        C7754e c7754e = this.f17256a;
        if (c7754e != null) {
            c7754e.m35925d(str, autoCloseable);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18958b() {
        C7754e c7754e = this.f17256a;
        if (c7754e != null) {
            c7754e.m35926e();
        }
        mo17451d();
    }

    /* JADX INFO: renamed from: c */
    public final AutoCloseable m18959c(String str) {
        AbstractC6232n.m31003e(str, "key");
        C7754e c7754e = this.f17256a;
        if (c7754e != null) {
            return c7754e.m35927g(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    protected void mo17451d() {
    }
}
