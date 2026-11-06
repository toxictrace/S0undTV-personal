package p309h1;

import android.util.Pair;
import java.util.List;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3031r;
import p226Z0.C3000O;
import p226Z0.C3004T;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;

/* JADX INFO: renamed from: h1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6252a implements InterfaceC3032s {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3032s f27980a = new C3004T(65496, 2, "image/jpeg");

    /* JADX INFO: renamed from: b */
    private final InterfaceC3032s f27981b;

    /* JADX INFO: renamed from: c */
    private InterfaceC3034u f27982c;

    /* JADX INFO: renamed from: d */
    private InterfaceC3032s f27983d;

    /* JADX INFO: renamed from: e */
    private Pair f27984e;

    public C6252a(int i8) {
        this.f27981b = (i8 & 1) == 0 ? new C6253b() : null;
    }

    /* JADX INFO: renamed from: h */
    private void m31092h(InterfaceC3033t interfaceC3033t) {
        AbstractC1315o.m5667u(this.f27983d == null);
        this.f27983d = ((InterfaceC3032s) AbstractC1315o.m5662p(this.f27981b)).mo2937f(interfaceC3033t) ? this.f27981b : this.f27980a;
        interfaceC3033t.mo13833j();
        Pair pair = this.f27984e;
        if (pair != null) {
            this.f27983d.mo2932a(((Long) pair.first).longValue(), ((Long) this.f27984e.second).longValue());
            this.f27984e = null;
        }
        this.f27983d.mo2934c((InterfaceC3034u) AbstractC1315o.m5662p(this.f27982c));
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        InterfaceC3032s interfaceC3032s = this.f27983d;
        if (interfaceC3032s != null) {
            interfaceC3032s.mo2932a(j8, j9);
        } else {
            this.f27984e = Pair.create(Long.valueOf(j8), Long.valueOf(j9));
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
        InterfaceC3032s interfaceC3032s = this.f27981b;
        if (interfaceC3032s != null) {
            interfaceC3032s.mo2933b();
        }
        this.f27980a.mo2933b();
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f27982c = interfaceC3034u;
        if (this.f27981b == null) {
            InterfaceC3032s interfaceC3032s = this.f27980a;
            this.f27983d = interfaceC3032s;
            interfaceC3032s.mo2934c(interfaceC3034u);
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        if (this.f27983d == null) {
            m31092h(interfaceC3033t);
        }
        return this.f27983d.mo2936e(interfaceC3033t, c3000o);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        InterfaceC3032s interfaceC3032s = this.f27981b;
        if (interfaceC3032s != null && interfaceC3032s.mo2937f(interfaceC3033t)) {
            return true;
        }
        interfaceC3033t.mo13833j();
        return this.f27980a.mo2937f(interfaceC3033t);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }
}
