package p074I1;

import java.util.List;
import p010B0.C0118I;
import p226Z0.AbstractC3031r;
import p226Z0.C3000O;
import p226Z0.C3004T;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;

/* JADX INFO: renamed from: I1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1108a implements InterfaceC3032s {

    /* JADX INFO: renamed from: a */
    private final C0118I f4391a = new C0118I(4);

    /* JADX INFO: renamed from: b */
    private final C3004T f4392b = new C3004T(-1, -1, "image/webp");

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        this.f4392b.mo2932a(j8, j9);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f4392b.mo2934c(interfaceC3034u);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        return this.f4392b.mo2936e(interfaceC3033t, c3000o);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        this.f4391a.m173e0(4);
        interfaceC3033t.mo13836p(this.f4391a.m175g(), 0, 4);
        if (this.f4391a.m161V() != 1380533830) {
            return false;
        }
        interfaceC3033t.mo13831g(4);
        this.f4391a.m173e0(4);
        interfaceC3033t.mo13836p(this.f4391a.m175g(), 0, 4);
        return this.f4391a.m161V() == 1464156752;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
    }
}
