package p071H7;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: H7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C0991g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0996l f3927a;

    /* JADX INFO: renamed from: b */
    private boolean f3928b;

    public C0991g(InterfaceC0996l interfaceC0996l) {
        AbstractC6232n.m31003e(interfaceC0996l, "writer");
        this.f3927a = interfaceC0996l;
        this.f3928b = true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4320a() {
        return this.f3928b;
    }

    /* JADX INFO: renamed from: b */
    public void mo4321b() {
        this.f3928b = true;
    }

    /* JADX INFO: renamed from: c */
    public void mo4322c() {
        this.f3928b = false;
    }

    /* JADX INFO: renamed from: d */
    public void mo4323d() {
        this.f3928b = false;
    }

    /* JADX INFO: renamed from: e */
    public final void m4324e(char c9) {
        this.f3927a.mo4339a(c9);
    }

    /* JADX INFO: renamed from: f */
    public void m4325f(double d9) {
        this.f3927a.mo4341c(String.valueOf(d9));
    }

    /* JADX INFO: renamed from: g */
    public void m4326g(int i8) {
        this.f3927a.writeLong(i8);
    }

    /* JADX INFO: renamed from: h */
    public void m4327h(long j8) {
        this.f3927a.writeLong(j8);
    }

    /* JADX INFO: renamed from: i */
    public final void m4328i(String str) {
        AbstractC6232n.m31003e(str, "v");
        this.f3927a.mo4341c(str);
    }

    /* JADX INFO: renamed from: j */
    public void m4329j(boolean z8) {
        this.f3927a.mo4341c(String.valueOf(z8));
    }

    /* JADX INFO: renamed from: k */
    public void m4330k(String str) {
        AbstractC6232n.m31003e(str, "value");
        this.f3927a.mo4340b(str);
    }

    /* JADX INFO: renamed from: l */
    protected final void m4331l(boolean z8) {
        this.f3928b = z8;
    }

    /* JADX INFO: renamed from: m */
    public void mo4332m() {
    }

    /* JADX INFO: renamed from: n */
    public void mo4333n() {
    }
}
