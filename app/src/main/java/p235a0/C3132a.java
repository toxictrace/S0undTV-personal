package p235a0;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: a0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3132a {

    /* JADX INFO: renamed from: a */
    private final AtomicBoolean f12875a;

    public C3132a(boolean z8) {
        this.f12875a = new AtomicBoolean(z8);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14251a() {
        return this.f12875a.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m14252b(boolean z8) {
        this.f12875a.set(z8);
    }
}
