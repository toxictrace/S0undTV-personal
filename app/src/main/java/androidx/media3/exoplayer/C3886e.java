package androidx.media3.exoplayer;

import org.joda.time.DateTimeConstants;
import p010B0.InterfaceC0149h;
import p055G0.C0624Y;
import p055G0.InterfaceC0616P;
import p086J4.AbstractC1315o;
import p463y0.C7851I;

/* JADX INFO: renamed from: androidx.media3.exoplayer.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3886e implements InterfaceC0616P {

    /* JADX INFO: renamed from: n */
    private final C0624Y f17718n;

    /* JADX INFO: renamed from: o */
    private final a f17719o;

    /* JADX INFO: renamed from: p */
    private InterfaceC3852I0 f17720p;

    /* JADX INFO: renamed from: q */
    private InterfaceC0616P f17721q;

    /* JADX INFO: renamed from: r */
    private boolean f17722r = true;

    /* JADX INFO: renamed from: s */
    private boolean f17723s;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: i */
        void mo19525i(C7851I c7851i);
    }

    public C3886e(a aVar, InterfaceC0149h interfaceC0149h) {
        this.f17719o = aVar;
        this.f17718n = new C0624Y(interfaceC0149h);
    }

    /* JADX INFO: renamed from: f */
    private boolean m19517f(boolean z8) {
        InterfaceC3852I0 interfaceC3852I0 = this.f17720p;
        if (interfaceC3852I0 == null || interfaceC3852I0.mo4571c()) {
            return true;
        }
        if (z8 && this.f17720p.getState() != 2) {
            return true;
        }
        if (this.f17720p.mo4575f()) {
            return false;
        }
        return z8 || this.f17720p.mo19183n();
    }

    /* JADX INFO: renamed from: k */
    private void m19518k(boolean z8) {
        if (m19517f(z8)) {
            this.f17722r = true;
            if (this.f17723s) {
                this.f17718n.m2846b();
                return;
            }
            return;
        }
        InterfaceC0616P interfaceC0616P = (InterfaceC0616P) AbstractC1315o.m5662p(this.f17721q);
        long jMo2814j = interfaceC0616P.mo2814j();
        if (this.f17722r) {
            if (jMo2814j < this.f17718n.mo2814j()) {
                this.f17718n.m2847c();
                return;
            } else {
                this.f17722r = false;
                if (this.f17723s) {
                    this.f17718n.m2846b();
                }
            }
        }
        this.f17718n.m2845a(jMo2814j);
        C7851I c7851iMo2813e = interfaceC0616P.mo2813e();
        if (c7851iMo2813e.equals(this.f17718n.mo2813e())) {
            return;
        }
        this.f17718n.mo2812d(c7851iMo2813e);
        this.f17719o.mo19525i(c7851iMo2813e);
    }

    /* JADX INFO: renamed from: a */
    public void m19519a(InterfaceC3852I0 interfaceC3852I0) {
        if (interfaceC3852I0 == this.f17720p) {
            this.f17721q = null;
            this.f17720p = null;
            this.f17722r = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m19520b(InterfaceC3852I0 interfaceC3852I0) throws C3917m {
        InterfaceC0616P interfaceC0616P;
        InterfaceC0616P interfaceC0616PMo4559H = interfaceC3852I0.mo4559H();
        if (interfaceC0616PMo4559H == null || interfaceC0616PMo4559H == (interfaceC0616P = this.f17721q)) {
            return;
        }
        if (interfaceC0616P != null) {
            throw C3917m.m19895d(new IllegalStateException("Multiple renderer media clocks enabled."), DateTimeConstants.MILLIS_PER_SECOND);
        }
        this.f17721q = interfaceC0616PMo4559H;
        this.f17720p = interfaceC3852I0;
        interfaceC0616PMo4559H.mo2812d(this.f17718n.mo2813e());
    }

    /* JADX INFO: renamed from: c */
    public void m19521c(long j8) {
        this.f17718n.m2845a(j8);
    }

    @Override // p055G0.InterfaceC0616P
    /* JADX INFO: renamed from: d */
    public void mo2812d(C7851I c7851i) {
        InterfaceC0616P interfaceC0616P = this.f17721q;
        if (interfaceC0616P != null) {
            interfaceC0616P.mo2812d(c7851i);
            c7851i = this.f17721q.mo2813e();
        }
        this.f17718n.mo2812d(c7851i);
    }

    @Override // p055G0.InterfaceC0616P
    /* JADX INFO: renamed from: e */
    public C7851I mo2813e() {
        InterfaceC0616P interfaceC0616P = this.f17721q;
        return interfaceC0616P != null ? interfaceC0616P.mo2813e() : this.f17718n.mo2813e();
    }

    /* JADX INFO: renamed from: g */
    public void m19522g() {
        this.f17723s = true;
        this.f17718n.m2846b();
    }

    /* JADX INFO: renamed from: h */
    public void m19523h() {
        this.f17723s = false;
        this.f17718n.m2847c();
    }

    /* JADX INFO: renamed from: i */
    public long m19524i(boolean z8) {
        m19518k(z8);
        return mo2814j();
    }

    @Override // p055G0.InterfaceC0616P
    /* JADX INFO: renamed from: j */
    public long mo2814j() {
        return this.f17722r ? this.f17718n.mo2814j() : ((InterfaceC0616P) AbstractC1315o.m5662p(this.f17721q)).mo2814j();
    }

    @Override // p055G0.InterfaceC0616P
    /* JADX INFO: renamed from: y */
    public boolean mo2815y() {
        return this.f17722r ? this.f17718n.mo2815y() : ((InterfaceC0616P) AbstractC1315o.m5662p(this.f17721q)).mo2815y();
    }
}
