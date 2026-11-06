package p299g1;

import android.util.Pair;
import java.util.List;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3031r;
import p226Z0.C3000O;
import p226Z0.C3004T;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;

/* JADX INFO: renamed from: g1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6170b implements InterfaceC3032s {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3032s f27749a = new C3004T(-1, -1, "image/heif");

    /* JADX INFO: renamed from: b */
    private final InterfaceC3032s f27750b;

    /* JADX INFO: renamed from: c */
    private InterfaceC3034u f27751c;

    /* JADX INFO: renamed from: d */
    private InterfaceC3032s f27752d;

    /* JADX INFO: renamed from: e */
    private Pair f27753e;

    public C6170b(int i8) {
        this.f27750b = (i8 & 1) != 0 ? null : new C6169a();
    }

    /* JADX INFO: renamed from: h */
    private void m30804h(InterfaceC3033t interfaceC3033t) {
        AbstractC1315o.m5667u(this.f27752d == null);
        this.f27752d = ((InterfaceC3032s) AbstractC1315o.m5662p(this.f27750b)).mo2937f(interfaceC3033t) ? this.f27750b : this.f27749a;
        interfaceC3033t.mo13833j();
        Pair pair = this.f27753e;
        if (pair != null) {
            this.f27752d.mo2932a(((Long) pair.first).longValue(), ((Long) this.f27753e.second).longValue());
            this.f27753e = null;
        }
        this.f27752d.mo2934c((InterfaceC3034u) AbstractC1315o.m5662p(this.f27751c));
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        InterfaceC3032s interfaceC3032s = this.f27752d;
        if (interfaceC3032s != null) {
            interfaceC3032s.mo2932a(j8, j9);
        } else {
            this.f27753e = Pair.create(Long.valueOf(j8), Long.valueOf(j9));
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
        InterfaceC3032s interfaceC3032s = this.f27750b;
        if (interfaceC3032s != null) {
            interfaceC3032s.mo2933b();
        }
        this.f27749a.mo2933b();
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f27751c = interfaceC3034u;
        if (this.f27750b == null) {
            InterfaceC3032s interfaceC3032s = this.f27749a;
            this.f27752d = interfaceC3032s;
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
        if (this.f27752d == null) {
            m30804h(interfaceC3033t);
        }
        return this.f27752d.mo2936e(interfaceC3033t, c3000o);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        InterfaceC3032s interfaceC3032s = this.f27750b;
        if (interfaceC3032s != null && interfaceC3032s.mo2937f(interfaceC3033t)) {
            return true;
        }
        interfaceC3033t.mo13833j();
        return AbstractC6171c.m30805a(interfaceC3033t, false);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }
}
