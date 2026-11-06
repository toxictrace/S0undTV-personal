package p089J7;

import java.util.concurrent.TimeUnit;
import p125N7.C1762d;
import p134O7.AbstractC1814g;
import p134O7.C1822o;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1354l {

    /* JADX INFO: renamed from: a */
    private final C1822o f5605a;

    public C1354l(C1822o c1822o) {
        AbstractC6232n.m31003e(c1822o, "delegate");
        this.f5605a = c1822o;
    }

    /* JADX INFO: renamed from: a */
    public final C1822o m6070a() {
        return this.f5605a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1354l(int i8, long j8, TimeUnit timeUnit, C1762d c1762d, AbstractC1814g abstractC1814g) {
        this(new C1822o(c1762d, i8, j8, timeUnit, abstractC1814g));
        AbstractC6232n.m31003e(timeUnit, "timeUnit");
        AbstractC6232n.m31003e(c1762d, "taskRunner");
        AbstractC6232n.m31003e(abstractC1814g, "connectionListener");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1354l(int i8, long j8, TimeUnit timeUnit) {
        this(i8, j8, timeUnit, C1762d.f7795m, AbstractC1814g.f8004a.m8690a());
        AbstractC6232n.m31003e(timeUnit, "timeUnit");
    }

    public C1354l() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
