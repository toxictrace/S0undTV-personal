package p056G1;

import p010B0.AbstractC0172u;
import p010B0.C0115F;
import p010B0.C0118I;
import p010B0.C0128T;
import p086J4.AbstractC1315o;
import p226Z0.InterfaceC3034u;

/* JADX INFO: renamed from: G1.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0692z implements InterfaceC0663M {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0680n f2973a;

    /* JADX INFO: renamed from: b */
    private final C0115F f2974b = new C0115F(new byte[10]);

    /* JADX INFO: renamed from: c */
    private int f2975c = 0;

    /* JADX INFO: renamed from: d */
    private int f2976d;

    /* JADX INFO: renamed from: e */
    private C0128T f2977e;

    /* JADX INFO: renamed from: f */
    private boolean f2978f;

    /* JADX INFO: renamed from: g */
    private boolean f2979g;

    /* JADX INFO: renamed from: h */
    private boolean f2980h;

    /* JADX INFO: renamed from: i */
    private int f2981i;

    /* JADX INFO: renamed from: j */
    private int f2982j;

    /* JADX INFO: renamed from: k */
    private boolean f2983k;

    /* JADX INFO: renamed from: l */
    private long f2984l;

    public C0692z(InterfaceC0680n interfaceC0680n) {
        this.f2973a = interfaceC0680n;
    }

    /* JADX INFO: renamed from: e */
    private boolean m3137e(C0118I c0118i, byte[] bArr, int i8) {
        int iMin = Math.min(c0118i.m167b(), i8 - this.f2976d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            c0118i.m180j0(iMin);
        } else {
            c0118i.m189x(bArr, this.f2976d, iMin);
        }
        int i9 = this.f2976d + iMin;
        this.f2976d = i9;
        return i9 == i8;
    }

    /* JADX INFO: renamed from: f */
    private boolean m3138f() {
        this.f2974b.m123p(0);
        int iM115h = this.f2974b.m115h(24);
        if (iM115h != 1) {
            AbstractC0172u.m613h("PesReader", "Unexpected start code prefix: " + iM115h);
            this.f2982j = -1;
            return false;
        }
        this.f2974b.m125r(8);
        int iM115h2 = this.f2974b.m115h(16);
        this.f2974b.m125r(5);
        this.f2983k = this.f2974b.m114g();
        this.f2974b.m125r(2);
        this.f2978f = this.f2974b.m114g();
        this.f2979g = this.f2974b.m114g();
        this.f2974b.m125r(6);
        int iM115h3 = this.f2974b.m115h(8);
        this.f2981i = iM115h3;
        if (iM115h2 == 0) {
            this.f2982j = -1;
        } else {
            int i8 = (iM115h2 - 3) - iM115h3;
            this.f2982j = i8;
            if (i8 < 0) {
                AbstractC0172u.m613h("PesReader", "Found negative packet payload size: " + this.f2982j);
                this.f2982j = -1;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private void m3139g() {
        this.f2974b.m123p(0);
        this.f2984l = -9223372036854775807L;
        if (this.f2978f) {
            this.f2974b.m125r(4);
            long jM115h = ((long) this.f2974b.m115h(3)) << 30;
            this.f2974b.m125r(1);
            long jM115h2 = jM115h | ((long) (this.f2974b.m115h(15) << 15));
            this.f2974b.m125r(1);
            long jM115h3 = jM115h2 | ((long) this.f2974b.m115h(15));
            this.f2974b.m125r(1);
            if (!this.f2980h && this.f2979g) {
                this.f2974b.m125r(4);
                long jM115h4 = ((long) this.f2974b.m115h(3)) << 30;
                this.f2974b.m125r(1);
                long jM115h5 = jM115h4 | ((long) (this.f2974b.m115h(15) << 15));
                this.f2974b.m125r(1);
                long jM115h6 = jM115h5 | ((long) this.f2974b.m115h(15));
                this.f2974b.m125r(1);
                this.f2977e.m286b(jM115h6);
                this.f2980h = true;
            }
            this.f2984l = this.f2977e.m286b(jM115h3);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m3140h(int i8) {
        this.f2975c = i8;
        this.f2976d = 0;
    }

    @Override // p056G1.InterfaceC0663M
    /* JADX INFO: renamed from: a */
    public void mo2947a(C0118I c0118i, int i8) {
        AbstractC1315o.m5662p(this.f2977e);
        if ((i8 & 1) != 0) {
            int i9 = this.f2975c;
            if (i9 != 0 && i9 != 1) {
                if (i9 == 2) {
                    AbstractC0172u.m613h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i9 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f2982j != -1) {
                        AbstractC0172u.m613h("PesReader", "Unexpected start indicator: expected " + this.f2982j + " more bytes");
                    }
                    this.f2973a.mo3008c();
                }
            }
            if (c0118i.m182l() == 0) {
                this.f2973a.mo3009d();
            }
            m3140h(1);
        }
        while (c0118i.m167b() > 0) {
            int i10 = this.f2975c;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        if (m3137e(c0118i, this.f2974b.f381a, Math.min(10, this.f2981i)) && m3137e(c0118i, null, this.f2981i)) {
                            m3139g();
                            i8 |= this.f2983k ? 4 : 0;
                            this.f2973a.mo3010e(this.f2984l, i8);
                            m3140h(3);
                        }
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException();
                        }
                        int iM167b = c0118i.m167b();
                        int i11 = this.f2982j;
                        int i12 = i11 != -1 ? iM167b - i11 : 0;
                        if (i12 > 0) {
                            iM167b -= i12;
                            c0118i.m178h0(c0118i.m177h() + iM167b);
                        }
                        this.f2973a.mo3006a(c0118i);
                        int i13 = this.f2982j;
                        if (i13 != -1) {
                            int i14 = i13 - iM167b;
                            this.f2982j = i14;
                            if (i14 == 0) {
                                this.f2973a.mo3008c();
                                m3140h(1);
                            }
                        }
                    }
                } else if (m3137e(c0118i, this.f2974b.f381a, 9)) {
                    m3140h(m3138f() ? 2 : 0);
                }
            } else {
                c0118i.m180j0(c0118i.m167b());
            }
        }
    }

    @Override // p056G1.InterfaceC0663M
    /* JADX INFO: renamed from: b */
    public void mo2948b() {
        this.f2975c = 0;
        this.f2976d = 0;
        this.f2980h = false;
        this.f2973a.mo3007b();
    }

    @Override // p056G1.InterfaceC0663M
    /* JADX INFO: renamed from: c */
    public void mo2949c(C0128T c0128t, InterfaceC3034u interfaceC3034u, InterfaceC0663M.d dVar) {
        this.f2977e = c0128t;
        this.f2973a.mo3011f(interfaceC3034u, dVar);
    }

    /* JADX INFO: renamed from: d */
    public boolean m3141d(boolean z8) {
        boolean z9 = !z8 || m3138f();
        int i8 = this.f2975c;
        return ((i8 == 3 && this.f2982j == -1) || i8 == 1) && !(z8 && (this.f2973a instanceof C0681o)) && z9;
    }
}
