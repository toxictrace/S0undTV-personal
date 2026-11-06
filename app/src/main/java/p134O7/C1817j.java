package p134O7;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1817j implements InterfaceC1828u.b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1828u.a f8028a;

    /* JADX INFO: renamed from: b */
    private final boolean f8029b;

    public C1817j(Throwable th) {
        AbstractC6232n.m31003e(th, "e");
        this.f8028a = new InterfaceC1828u.a(this, null, th, 2, null);
    }

    @Override // p134O7.InterfaceC1828u.b, p161R7.InterfaceC2298d.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1828u.a m8721b() {
        return this.f8028a;
    }

    /* JADX INFO: renamed from: c */
    public Void m8722c() {
        throw new IllegalStateException("unexpected call");
    }

    /* JADX INFO: renamed from: d */
    public Void m8723d() {
        throw new IllegalStateException("unexpected retry");
    }

    @Override // p134O7.InterfaceC1828u.b
    /* JADX INFO: renamed from: f */
    public boolean mo8672f() {
        return this.f8029b;
    }

    @Override // p134O7.InterfaceC1828u.b
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ InterfaceC1828u.b mo8673g() {
        return (InterfaceC1828u.b) m8723d();
    }

    @Override // p134O7.InterfaceC1828u.b
    /* JADX INFO: renamed from: h */
    public /* bridge */ /* synthetic */ C1821n mo8674h() {
        return (C1821n) m8722c();
    }

    @Override // p134O7.InterfaceC1828u.b
    /* JADX INFO: renamed from: i */
    public InterfaceC1828u.a mo8675i() {
        return this.f8028a;
    }

    @Override // p134O7.InterfaceC1828u.b
    /* JADX INFO: renamed from: j */
    public InterfaceC1828u.a mo8676j() {
        return this.f8028a;
    }
}
