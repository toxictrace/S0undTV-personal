package p374o2;

import p305g7.AbstractC6232n;
import p384p2.AbstractC6855h;
import p402r2.C7123w;

/* JADX INFO: renamed from: o2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6766b extends AbstractC6765a {

    /* JADX INFO: renamed from: b */
    private final int f29631b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6766b(AbstractC6855h abstractC6855h) {
        super(abstractC6855h);
        AbstractC6232n.m31003e(abstractC6855h, "tracker");
        this.f29631b = 6;
    }

    @Override // p374o2.InterfaceC6768d
    /* JADX INFO: renamed from: b */
    public boolean mo32237b(C7123w c7123w) {
        AbstractC6232n.m31003e(c7123w, "workSpec");
        return c7123w.f31024j.m31286i();
    }

    @Override // p374o2.AbstractC6765a
    /* JADX INFO: renamed from: e */
    protected int mo32447e() {
        return this.f29631b;
    }

    @Override // p374o2.AbstractC6765a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ boolean mo32448f(Object obj) {
        return m32451g(((Boolean) obj).booleanValue());
    }

    /* JADX INFO: renamed from: g */
    protected boolean m32451g(boolean z8) {
        return !z8;
    }
}
