package p428u1;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3031r;
import p226Z0.AbstractC3037x;
import p226Z0.C3000O;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p226Z0.InterfaceC3038y;
import p446w1.InterfaceC7679t;
import p463y0.C7849G;

/* JADX INFO: renamed from: u1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7421d implements InterfaceC3032s {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC3038y f32182d = new InterfaceC3038y() { // from class: u1.c
        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC3038y mo2924a(InterfaceC7679t.a aVar) {
            return AbstractC3037x.m14014d(this, aVar);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC3038y mo2925b(int i8) {
            return AbstractC3037x.m14012b(this, i8);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: c */
        public final InterfaceC3032s[] mo2926c() {
            return C7421d.m34956h();
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: d */
        public /* synthetic */ InterfaceC3038y mo2927d(boolean z8) {
            return AbstractC3037x.m14013c(this, z8);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: e */
        public /* synthetic */ InterfaceC3032s[] mo2928e(Uri uri, Map map) {
            return AbstractC3037x.m14011a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private InterfaceC3034u f32183a;

    /* JADX INFO: renamed from: b */
    private AbstractC7426i f32184b;

    /* JADX INFO: renamed from: c */
    private boolean f32185c;

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC3032s[] m34956h() {
        return new InterfaceC3032s[]{new C7421d()};
    }

    /* JADX INFO: renamed from: i */
    private static C0118I m34957i(C0118I c0118i) {
        c0118i.m179i0(0);
        return c0118i;
    }

    /* JADX INFO: renamed from: j */
    private boolean m34958j(InterfaceC3033t interfaceC3033t) {
        C7423f c7423f = new C7423f();
        if (c7423f.m34965a(interfaceC3033t, true) && (c7423f.f32192b & 2) == 2) {
            int iMin = Math.min(c7423f.f32199i, 8);
            C0118I c0118i = new C0118I(iMin);
            interfaceC3033t.mo13836p(c0118i.m175g(), 0, iMin);
            if (C7419b.m34951p(m34957i(c0118i))) {
                this.f32184b = new C7419b();
            } else if (C7427j.m34982p(m34957i(c0118i))) {
                this.f32184b = new C7427j();
            } else if (C7425h.m34970o(m34957i(c0118i))) {
                this.f32184b = new C7425h();
            }
            return true;
        }
        return false;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        AbstractC7426i abstractC7426i = this.f32184b;
        if (abstractC7426i != null) {
            abstractC7426i.m34980m(j8, j9);
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f32183a = interfaceC3034u;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) throws C7849G {
        AbstractC1315o.m5662p(this.f32183a);
        if (this.f32184b == null) {
            if (!m34958j(interfaceC3033t)) {
                throw C7849G.m36770a("Failed to determine bitstream type", null);
            }
            interfaceC3033t.mo13833j();
        }
        if (!this.f32185c) {
            InterfaceC3010Z interfaceC3010ZMo9799v = this.f32183a.mo9799v(0, 1);
            this.f32183a.mo9798q();
            this.f32184b.m34977d(this.f32183a, interfaceC3010ZMo9799v);
            this.f32185c = true;
        }
        return this.f32184b.m34979g(interfaceC3033t, c3000o);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        try {
            return m34958j(interfaceC3033t);
        } catch (C7849G unused) {
            return false;
        }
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
