package p216Y;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: Y.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2906b {

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f12022a;

    public C2906b(int i8) {
        this.f12022a = new AtomicInteger(i8);
    }

    /* JADX INFO: renamed from: a */
    public final int m13508a() {
        return this.f12022a.decrementAndGet();
    }

    /* JADX INFO: renamed from: b */
    public final int m13509b() {
        return this.f12022a.get();
    }

    /* JADX INFO: renamed from: c */
    public final int m13510c() {
        return this.f12022a.getAndIncrement();
    }

    /* JADX INFO: renamed from: d */
    public final int m13511d() {
        return this.f12022a.incrementAndGet();
    }
}
