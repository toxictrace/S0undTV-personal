package p134O7;

import java.util.LinkedHashSet;
import java.util.Set;
import p089J7.C1338J;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1826s {

    /* JADX INFO: renamed from: a */
    private final Set f8113a = new LinkedHashSet();

    /* JADX INFO: renamed from: a */
    public final synchronized void m8820a(C1338J c1338j) {
        AbstractC6232n.m31003e(c1338j, "route");
        this.f8113a.remove(c1338j);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m8821b(C1338J c1338j) {
        AbstractC6232n.m31003e(c1338j, "failedRoute");
        this.f8113a.add(c1338j);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m8822c(C1338J c1338j) {
        AbstractC6232n.m31003e(c1338j, "route");
        return this.f8113a.contains(c1338j);
    }
}
