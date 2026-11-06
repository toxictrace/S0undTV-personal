package p134O7;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1825r implements InterfaceC1828u.b {

    /* JADX INFO: renamed from: a */
    private final C1821n f8111a;

    /* JADX INFO: renamed from: b */
    private final boolean f8112b;

    public C1825r(C1821n c1821n) {
        AbstractC6232n.m31003e(c1821n, "connection");
        this.f8111a = c1821n;
        this.f8112b = true;
    }

    @Override // p134O7.InterfaceC1828u.b, p161R7.InterfaceC2298d.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    /* JADX INFO: renamed from: b */
    public Void m8816b() {
        throw new IllegalStateException("already connected");
    }

    /* JADX INFO: renamed from: c */
    public Void m8817c() {
        throw new IllegalStateException("already connected");
    }

    /* JADX INFO: renamed from: d */
    public final C1821n m8818d() {
        return this.f8111a;
    }

    /* JADX INFO: renamed from: e */
    public Void m8819e() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // p134O7.InterfaceC1828u.b
    /* JADX INFO: renamed from: f */
    public boolean mo8672f() {
        return this.f8112b;
    }

    @Override // p134O7.InterfaceC1828u.b
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ InterfaceC1828u.b mo8673g() {
        return (InterfaceC1828u.b) m8819e();
    }

    @Override // p134O7.InterfaceC1828u.b
    /* JADX INFO: renamed from: h */
    public C1821n mo8674h() {
        return this.f8111a;
    }

    @Override // p134O7.InterfaceC1828u.b
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ InterfaceC1828u.a mo8675i() {
        return (InterfaceC1828u.a) m8816b();
    }

    @Override // p134O7.InterfaceC1828u.b
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ InterfaceC1828u.a mo8676j() {
        return (InterfaceC1828u.a) m8817c();
    }
}
