package p374o2;

import p305g7.AbstractC6232n;
import p384p2.C6850c;
import p402r2.C7123w;

/* JADX INFO: renamed from: o2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6767c extends AbstractC6765a {

    /* JADX INFO: renamed from: b */
    private final int f29632b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6767c(C6850c c6850c) {
        super(c6850c);
        AbstractC6232n.m31003e(c6850c, "tracker");
        this.f29632b = 5;
    }

    @Override // p374o2.InterfaceC6768d
    /* JADX INFO: renamed from: b */
    public boolean mo32237b(C7123w c7123w) {
        AbstractC6232n.m31003e(c7123w, "workSpec");
        return c7123w.f31024j.m31285h();
    }

    @Override // p374o2.AbstractC6765a
    /* JADX INFO: renamed from: e */
    protected int mo32447e() {
        return this.f29632b;
    }

    @Override // p374o2.AbstractC6765a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ boolean mo32448f(Object obj) {
        return m32452g(((Boolean) obj).booleanValue());
    }

    /* JADX INFO: renamed from: g */
    protected boolean m32452g(boolean z8) {
        return !z8;
    }
}
