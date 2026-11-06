package p154R0;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: R0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2197a implements InterfaceC2201e {

    /* JADX INFO: renamed from: b */
    private final long f9277b;

    /* JADX INFO: renamed from: c */
    private final long f9278c;

    /* JADX INFO: renamed from: d */
    private long f9279d;

    public AbstractC2197a(long j8, long j9) {
        this.f9277b = j8;
        this.f9278c = j9;
        m10344f();
    }

    /* JADX INFO: renamed from: c */
    protected final void m10341c() {
        long j8 = this.f9279d;
        if (j8 < this.f9277b || j8 > this.f9278c) {
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: renamed from: d */
    protected final long m10342d() {
        return this.f9279d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m10343e() {
        return this.f9279d > this.f9278c;
    }

    /* JADX INFO: renamed from: f */
    public void m10344f() {
        this.f9279d = this.f9277b - 1;
    }

    @Override // p154R0.InterfaceC2201e
    public boolean next() {
        this.f9279d++;
        return !m10343e();
    }
}
