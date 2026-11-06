package p276d8;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C5936p extends C5923f0 {

    /* JADX INFO: renamed from: f */
    private C5923f0 f26475f;

    public C5936p(C5923f0 c5923f0) {
        AbstractC6232n.m31003e(c5923f0, "delegate");
        this.f26475f = c5923f0;
    }

    @Override // p276d8.C5923f0
    /* JADX INFO: renamed from: a */
    public C5923f0 mo29764a() {
        return this.f26475f.mo29764a();
    }

    @Override // p276d8.C5923f0
    /* JADX INFO: renamed from: b */
    public C5923f0 mo29765b() {
        return this.f26475f.mo29765b();
    }

    @Override // p276d8.C5923f0
    /* JADX INFO: renamed from: c */
    public long mo29766c() {
        return this.f26475f.mo29766c();
    }

    @Override // p276d8.C5923f0
    /* JADX INFO: renamed from: d */
    public C5923f0 mo29767d(long j8) {
        return this.f26475f.mo29767d(j8);
    }

    @Override // p276d8.C5923f0
    /* JADX INFO: renamed from: e */
    public boolean mo29768e() {
        return this.f26475f.mo29768e();
    }

    @Override // p276d8.C5923f0
    /* JADX INFO: renamed from: f */
    public void mo29769f() throws InterruptedIOException {
        this.f26475f.mo29769f();
    }

    @Override // p276d8.C5923f0
    /* JADX INFO: renamed from: g */
    public C5923f0 mo29770g(long j8, TimeUnit timeUnit) {
        AbstractC6232n.m31003e(timeUnit, "unit");
        return this.f26475f.mo29770g(j8, timeUnit);
    }

    @Override // p276d8.C5923f0
    /* JADX INFO: renamed from: h */
    public long mo29771h() {
        return this.f26475f.mo29771h();
    }

    /* JADX INFO: renamed from: i */
    public final C5923f0 m29848i() {
        return this.f26475f;
    }

    /* JADX INFO: renamed from: j */
    public final C5936p m29849j(C5923f0 c5923f0) {
        AbstractC6232n.m31003e(c5923f0, "delegate");
        this.f26475f = c5923f0;
        return this;
    }
}
