package p252b5;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: b5.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4271Q {

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f20009a = new AtomicInteger();

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f20010b = new AtomicInteger();

    /* JADX INFO: renamed from: a */
    public void m22450a() {
        this.f20010b.getAndIncrement();
    }

    /* JADX INFO: renamed from: b */
    public void m22451b() {
        this.f20009a.getAndIncrement();
    }

    /* JADX INFO: renamed from: c */
    public void m22452c() {
        this.f20010b.set(0);
    }
}
