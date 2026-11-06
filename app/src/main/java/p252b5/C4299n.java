package p252b5;

import p060G5.InterfaceC0732c;
import p221Y4.C2969g;
import p313h5.C6276g;

/* JADX INFO: renamed from: b5.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4299n implements InterfaceC0732c {

    /* JADX INFO: renamed from: a */
    private final C4261G f20068a;

    /* JADX INFO: renamed from: b */
    private final C4298m f20069b;

    public C4299n(C4261G c4261g, C6276g c6276g) {
        this.f20068a = c4261g;
        this.f20069b = new C4298m(c6276g);
    }

    @Override // p060G5.InterfaceC0732c
    /* JADX INFO: renamed from: a */
    public boolean mo3452a() {
        return this.f20068a.m22409d();
    }

    @Override // p060G5.InterfaceC0732c
    /* JADX INFO: renamed from: b */
    public InterfaceC0732c.a mo3453b() {
        return InterfaceC0732c.a.CRASHLYTICS;
    }

    @Override // p060G5.InterfaceC0732c
    /* JADX INFO: renamed from: c */
    public void mo3454c(InterfaceC0732c.b bVar) {
        C2969g.m13753f().m13754b("App Quality Sessions session changed: " + bVar);
        this.f20069b.m22543f(bVar.m3456a());
    }

    /* JADX INFO: renamed from: d */
    public String m22545d(String str) {
        return this.f20069b.m22542c(str);
    }

    /* JADX INFO: renamed from: e */
    public void m22546e(String str) {
        this.f20069b.m22544g(str);
    }
}
