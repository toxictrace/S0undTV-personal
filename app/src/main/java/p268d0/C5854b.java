package p268d0;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: d0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5854b {

    /* JADX INFO: renamed from: a */
    private final AtomicBoolean f26270a;

    public C5854b(boolean z8) {
        this.f26270a = new AtomicBoolean(z8);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m29386a() {
        return this.f26270a.get();
    }

    /* JADX INFO: renamed from: b */
    public final void m29387b(boolean z8) {
        this.f26270a.set(z8);
    }
}
