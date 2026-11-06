package p426u;

import java.util.ArrayList;

/* JADX INFO: renamed from: u.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7407b implements C7409d.a {

    /* JADX INFO: renamed from: e */
    public a f32076e;

    /* JADX INFO: renamed from: a */
    C7414i f32072a = null;

    /* JADX INFO: renamed from: b */
    float f32073b = 0.0f;

    /* JADX INFO: renamed from: c */
    boolean f32074c = false;

    /* JADX INFO: renamed from: d */
    ArrayList f32075d = new ArrayList();

    /* JADX INFO: renamed from: f */
    boolean f32077f = false;

    /* JADX INFO: renamed from: u.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        float mo34834a(C7407b c7407b, boolean z8);

        /* JADX INFO: renamed from: b */
        int mo34835b();

        /* JADX INFO: renamed from: c */
        boolean mo34836c(C7414i c7414i);

        void clear();

        /* JADX INFO: renamed from: d */
        C7414i mo34837d(int i8);

        /* JADX INFO: renamed from: e */
        void mo34838e();

        /* JADX INFO: renamed from: f */
        float mo34839f(int i8);

        /* JADX INFO: renamed from: g */
        float mo34840g(C7414i c7414i, boolean z8);

        /* JADX INFO: renamed from: h */
        void mo34841h(C7414i c7414i, float f9, boolean z8);

        /* JADX INFO: renamed from: i */
        float mo34842i(C7414i c7414i);

        /* JADX INFO: renamed from: j */
        void mo34843j(C7414i c7414i, float f9);

        /* JADX INFO: renamed from: k */
        void mo34844k(float f9);
    }

    public C7407b() {
    }

    /* JADX INFO: renamed from: u */
    private boolean m34845u(C7414i c7414i, C7409d c7409d) {
        return c7414i.f32136z <= 1;
    }

    /* JADX INFO: renamed from: w */
    private C7414i m34846w(boolean[] zArr, C7414i c7414i) {
        C7414i.a aVar;
        int iMo34835b = this.f32076e.mo34835b();
        C7414i c7414i2 = null;
        float f9 = 0.0f;
        for (int i8 = 0; i8 < iMo34835b; i8++) {
            float fMo34839f = this.f32076e.mo34839f(i8);
            if (fMo34839f < 0.0f) {
                C7414i c7414iMo34837d = this.f32076e.mo34837d(i8);
                if ((zArr == null || !zArr[c7414iMo34837d.f32126p]) && c7414iMo34837d != c7414i && (((aVar = c7414iMo34837d.f32133w) == C7414i.a.SLACK || aVar == C7414i.a.ERROR) && fMo34839f < f9)) {
                    f9 = fMo34839f;
                    c7414i2 = c7414iMo34837d;
                }
            }
        }
        return c7414i2;
    }

    /* JADX INFO: renamed from: A */
    public void m34847A(C7409d c7409d, C7414i c7414i, boolean z8) {
        if (c7414i == null || !c7414i.f32130t) {
            return;
        }
        this.f32073b += c7414i.f32129s * this.f32076e.mo34842i(c7414i);
        this.f32076e.mo34840g(c7414i, z8);
        if (z8) {
            c7414i.m34921j(this);
        }
        if (C7409d.f32084u && this.f32076e.mo34835b() == 0) {
            this.f32077f = true;
            c7409d.f32090b = true;
        }
    }

    /* JADX INFO: renamed from: B */
    public void mo34848B(C7409d c7409d, C7407b c7407b, boolean z8) {
        this.f32073b += c7407b.f32073b * this.f32076e.mo34834a(c7407b, z8);
        if (z8) {
            c7407b.f32072a.m34921j(this);
        }
        if (C7409d.f32084u && this.f32072a != null && this.f32076e.mo34835b() == 0) {
            this.f32077f = true;
            c7409d.f32090b = true;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m34849C(C7409d c7409d, C7414i c7414i, boolean z8) {
        if (c7414i == null || !c7414i.f32120A) {
            return;
        }
        float fMo34842i = this.f32076e.mo34842i(c7414i);
        this.f32073b += c7414i.f32122C * fMo34842i;
        this.f32076e.mo34840g(c7414i, z8);
        if (z8) {
            c7414i.m34921j(this);
        }
        this.f32076e.mo34841h(c7409d.f32103o.f32081d[c7414i.f32121B], fMo34842i, z8);
        if (C7409d.f32084u && this.f32076e.mo34835b() == 0) {
            this.f32077f = true;
            c7409d.f32090b = true;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m34850D(C7409d c7409d) {
        if (c7409d.f32096h.length == 0) {
            return;
        }
        boolean z8 = false;
        while (!z8) {
            int iMo34835b = this.f32076e.mo34835b();
            for (int i8 = 0; i8 < iMo34835b; i8++) {
                C7414i c7414iMo34837d = this.f32076e.mo34837d(i8);
                if (c7414iMo34837d.f32127q != -1 || c7414iMo34837d.f32130t || c7414iMo34837d.f32120A) {
                    this.f32075d.add(c7414iMo34837d);
                }
            }
            int size = this.f32075d.size();
            if (size > 0) {
                for (int i9 = 0; i9 < size; i9++) {
                    C7414i c7414i = (C7414i) this.f32075d.get(i9);
                    if (c7414i.f32130t) {
                        m34847A(c7409d, c7414i, true);
                    } else if (c7414i.f32120A) {
                        m34849C(c7409d, c7414i, true);
                    } else {
                        mo34848B(c7409d, c7409d.f32096h[c7414i.f32127q], true);
                    }
                }
                this.f32075d.clear();
            } else {
                z8 = true;
            }
        }
        if (C7409d.f32084u && this.f32072a != null && this.f32076e.mo34835b() == 0) {
            this.f32077f = true;
            c7409d.f32090b = true;
        }
    }

    @Override // p426u.C7409d.a
    /* JADX INFO: renamed from: a */
    public void mo34851a(C7409d.a aVar) {
        if (aVar instanceof C7407b) {
            C7407b c7407b = (C7407b) aVar;
            this.f32072a = null;
            this.f32076e.clear();
            for (int i8 = 0; i8 < c7407b.f32076e.mo34835b(); i8++) {
                this.f32076e.mo34841h(c7407b.f32076e.mo34837d(i8), c7407b.f32076e.mo34839f(i8), true);
            }
        }
    }

    @Override // p426u.C7409d.a
    /* JADX INFO: renamed from: b */
    public C7414i mo34852b(C7409d c7409d, boolean[] zArr) {
        return m34846w(zArr, null);
    }

    @Override // p426u.C7409d.a
    /* JADX INFO: renamed from: c */
    public void mo34853c(C7414i c7414i) {
        int i8 = c7414i.f32128r;
        float f9 = 1.0f;
        if (i8 != 1) {
            if (i8 == 2) {
                f9 = 1000.0f;
            } else if (i8 == 3) {
                f9 = 1000000.0f;
            } else if (i8 == 4) {
                f9 = 1.0E9f;
            } else if (i8 == 5) {
                f9 = 1.0E12f;
            }
        }
        this.f32076e.mo34843j(c7414i, f9);
    }

    @Override // p426u.C7409d.a
    public void clear() {
        this.f32076e.clear();
        this.f32072a = null;
        this.f32073b = 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public C7407b m34854d(C7409d c7409d, int i8) {
        this.f32076e.mo34843j(c7409d.m34898o(i8, "ep"), 1.0f);
        this.f32076e.mo34843j(c7409d.m34898o(i8, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: e */
    C7407b m34855e(C7414i c7414i, int i8) {
        this.f32076e.mo34843j(c7414i, i8);
        return this;
    }

    /* JADX INFO: renamed from: f */
    boolean m34856f(C7409d c7409d) {
        boolean z8;
        C7414i c7414iM34857g = m34857g(c7409d);
        if (c7414iM34857g == null) {
            z8 = true;
        } else {
            m34872x(c7414iM34857g);
            z8 = false;
        }
        if (this.f32076e.mo34835b() == 0) {
            this.f32077f = true;
        }
        return z8;
    }

    /* JADX INFO: renamed from: g */
    C7414i m34857g(C7409d c7409d) {
        int iMo34835b = this.f32076e.mo34835b();
        C7414i c7414i = null;
        float f9 = 0.0f;
        float f10 = 0.0f;
        boolean z8 = false;
        boolean z9 = false;
        C7414i c7414i2 = null;
        for (int i8 = 0; i8 < iMo34835b; i8++) {
            float fMo34839f = this.f32076e.mo34839f(i8);
            C7414i c7414iMo34837d = this.f32076e.mo34837d(i8);
            if (c7414iMo34837d.f32133w == C7414i.a.UNRESTRICTED) {
                if (c7414i == null || f9 > fMo34839f) {
                    boolean zM34845u = m34845u(c7414iMo34837d, c7409d);
                    z8 = zM34845u;
                    f9 = fMo34839f;
                    c7414i = c7414iMo34837d;
                } else if (!z8 && m34845u(c7414iMo34837d, c7409d)) {
                    f9 = fMo34839f;
                    c7414i = c7414iMo34837d;
                    z8 = true;
                }
            } else if (c7414i == null && fMo34839f < 0.0f) {
                if (c7414i2 == null || f10 > fMo34839f) {
                    boolean zM34845u2 = m34845u(c7414iMo34837d, c7409d);
                    z9 = zM34845u2;
                    f10 = fMo34839f;
                    c7414i2 = c7414iMo34837d;
                } else if (!z9 && m34845u(c7414iMo34837d, c7409d)) {
                    f10 = fMo34839f;
                    c7414i2 = c7414iMo34837d;
                    z9 = true;
                }
            }
        }
        return c7414i != null ? c7414i : c7414i2;
    }

    @Override // p426u.C7409d.a
    public C7414i getKey() {
        return this.f32072a;
    }

    /* JADX INFO: renamed from: h */
    C7407b m34858h(C7414i c7414i, C7414i c7414i2, int i8, float f9, C7414i c7414i3, C7414i c7414i4, int i9) {
        if (c7414i2 == c7414i3) {
            this.f32076e.mo34843j(c7414i, 1.0f);
            this.f32076e.mo34843j(c7414i4, 1.0f);
            this.f32076e.mo34843j(c7414i2, -2.0f);
            return this;
        }
        if (f9 == 0.5f) {
            this.f32076e.mo34843j(c7414i, 1.0f);
            this.f32076e.mo34843j(c7414i2, -1.0f);
            this.f32076e.mo34843j(c7414i3, -1.0f);
            this.f32076e.mo34843j(c7414i4, 1.0f);
            if (i8 > 0 || i9 > 0) {
                this.f32073b = (-i8) + i9;
                return this;
            }
        } else {
            if (f9 <= 0.0f) {
                this.f32076e.mo34843j(c7414i, -1.0f);
                this.f32076e.mo34843j(c7414i2, 1.0f);
                this.f32073b = i8;
                return this;
            }
            if (f9 >= 1.0f) {
                this.f32076e.mo34843j(c7414i4, -1.0f);
                this.f32076e.mo34843j(c7414i3, 1.0f);
                this.f32073b = -i9;
                return this;
            }
            float f10 = 1.0f - f9;
            this.f32076e.mo34843j(c7414i, f10 * 1.0f);
            this.f32076e.mo34843j(c7414i2, f10 * (-1.0f));
            this.f32076e.mo34843j(c7414i3, (-1.0f) * f9);
            this.f32076e.mo34843j(c7414i4, 1.0f * f9);
            if (i8 > 0 || i9 > 0) {
                this.f32073b = ((-i8) * f10) + (i9 * f9);
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    C7407b m34859i(C7414i c7414i, int i8) {
        this.f32072a = c7414i;
        float f9 = i8;
        c7414i.f32129s = f9;
        this.f32073b = f9;
        this.f32077f = true;
        return this;
    }

    @Override // p426u.C7409d.a
    public boolean isEmpty() {
        return this.f32072a == null && this.f32073b == 0.0f && this.f32076e.mo34835b() == 0;
    }

    /* JADX INFO: renamed from: j */
    C7407b m34860j(C7414i c7414i, C7414i c7414i2, float f9) {
        this.f32076e.mo34843j(c7414i, -1.0f);
        this.f32076e.mo34843j(c7414i2, f9);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C7407b m34861k(C7414i c7414i, C7414i c7414i2, C7414i c7414i3, C7414i c7414i4, float f9) {
        this.f32076e.mo34843j(c7414i, -1.0f);
        this.f32076e.mo34843j(c7414i2, 1.0f);
        this.f32076e.mo34843j(c7414i3, f9);
        this.f32076e.mo34843j(c7414i4, -f9);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C7407b m34862l(float f9, float f10, float f11, C7414i c7414i, C7414i c7414i2, C7414i c7414i3, C7414i c7414i4) {
        this.f32073b = 0.0f;
        if (f10 == 0.0f || f9 == f11) {
            this.f32076e.mo34843j(c7414i, 1.0f);
            this.f32076e.mo34843j(c7414i2, -1.0f);
            this.f32076e.mo34843j(c7414i4, 1.0f);
            this.f32076e.mo34843j(c7414i3, -1.0f);
            return this;
        }
        if (f9 == 0.0f) {
            this.f32076e.mo34843j(c7414i, 1.0f);
            this.f32076e.mo34843j(c7414i2, -1.0f);
            return this;
        }
        if (f11 == 0.0f) {
            this.f32076e.mo34843j(c7414i3, 1.0f);
            this.f32076e.mo34843j(c7414i4, -1.0f);
            return this;
        }
        float f12 = (f9 / f10) / (f11 / f10);
        this.f32076e.mo34843j(c7414i, 1.0f);
        this.f32076e.mo34843j(c7414i2, -1.0f);
        this.f32076e.mo34843j(c7414i4, f12);
        this.f32076e.mo34843j(c7414i3, -f12);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C7407b m34863m(C7414i c7414i, int i8) {
        if (i8 < 0) {
            this.f32073b = i8 * (-1);
            this.f32076e.mo34843j(c7414i, 1.0f);
            return this;
        }
        this.f32073b = i8;
        this.f32076e.mo34843j(c7414i, -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C7407b m34864n(C7414i c7414i, C7414i c7414i2, int i8) {
        boolean z8 = false;
        if (i8 != 0) {
            if (i8 < 0) {
                i8 *= -1;
                z8 = true;
            }
            this.f32073b = i8;
        }
        if (z8) {
            this.f32076e.mo34843j(c7414i, 1.0f);
            this.f32076e.mo34843j(c7414i2, -1.0f);
            return this;
        }
        this.f32076e.mo34843j(c7414i, -1.0f);
        this.f32076e.mo34843j(c7414i2, 1.0f);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C7407b m34865o(C7414i c7414i, C7414i c7414i2, C7414i c7414i3, int i8) {
        boolean z8 = false;
        if (i8 != 0) {
            if (i8 < 0) {
                i8 *= -1;
                z8 = true;
            }
            this.f32073b = i8;
        }
        if (z8) {
            this.f32076e.mo34843j(c7414i, 1.0f);
            this.f32076e.mo34843j(c7414i2, -1.0f);
            this.f32076e.mo34843j(c7414i3, -1.0f);
            return this;
        }
        this.f32076e.mo34843j(c7414i, -1.0f);
        this.f32076e.mo34843j(c7414i2, 1.0f);
        this.f32076e.mo34843j(c7414i3, 1.0f);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C7407b m34866p(C7414i c7414i, C7414i c7414i2, C7414i c7414i3, int i8) {
        boolean z8 = false;
        if (i8 != 0) {
            if (i8 < 0) {
                i8 *= -1;
                z8 = true;
            }
            this.f32073b = i8;
        }
        if (z8) {
            this.f32076e.mo34843j(c7414i, 1.0f);
            this.f32076e.mo34843j(c7414i2, -1.0f);
            this.f32076e.mo34843j(c7414i3, 1.0f);
            return this;
        }
        this.f32076e.mo34843j(c7414i, -1.0f);
        this.f32076e.mo34843j(c7414i2, 1.0f);
        this.f32076e.mo34843j(c7414i3, -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C7407b m34867q(C7414i c7414i, C7414i c7414i2, C7414i c7414i3, C7414i c7414i4, float f9) {
        this.f32076e.mo34843j(c7414i3, 0.5f);
        this.f32076e.mo34843j(c7414i4, 0.5f);
        this.f32076e.mo34843j(c7414i, -0.5f);
        this.f32076e.mo34843j(c7414i2, -0.5f);
        this.f32073b = -f9;
        return this;
    }

    /* JADX INFO: renamed from: r */
    void m34868r() {
        float f9 = this.f32073b;
        if (f9 < 0.0f) {
            this.f32073b = f9 * (-1.0f);
            this.f32076e.mo34838e();
        }
    }

    /* JADX INFO: renamed from: s */
    boolean m34869s() {
        C7414i c7414i = this.f32072a;
        if (c7414i != null) {
            return c7414i.f32133w == C7414i.a.UNRESTRICTED || this.f32073b >= 0.0f;
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    boolean m34870t(C7414i c7414i) {
        return this.f32076e.mo34836c(c7414i);
    }

    public String toString() {
        return m34874z();
    }

    /* JADX INFO: renamed from: v */
    public C7414i m34871v(C7414i c7414i) {
        return m34846w(null, c7414i);
    }

    /* JADX INFO: renamed from: x */
    void m34872x(C7414i c7414i) {
        C7414i c7414i2 = this.f32072a;
        if (c7414i2 != null) {
            this.f32076e.mo34843j(c7414i2, -1.0f);
            this.f32072a.f32127q = -1;
            this.f32072a = null;
        }
        float fMo34840g = this.f32076e.mo34840g(c7414i, true) * (-1.0f);
        this.f32072a = c7414i;
        if (fMo34840g == 1.0f) {
            return;
        }
        this.f32073b /= fMo34840g;
        this.f32076e.mo34844k(fMo34840g);
    }

    /* JADX INFO: renamed from: y */
    public void m34873y() {
        this.f32072a = null;
        this.f32076e.clear();
        this.f32073b = 0.0f;
        this.f32077f = false;
    }

    /* JADX INFO: renamed from: z */
    String m34874z() {
        boolean z8;
        String str = (this.f32072a == null ? "0" : "" + this.f32072a) + " = ";
        if (this.f32073b != 0.0f) {
            str = str + this.f32073b;
            z8 = true;
        } else {
            z8 = false;
        }
        int iMo34835b = this.f32076e.mo34835b();
        for (int i8 = 0; i8 < iMo34835b; i8++) {
            C7414i c7414iMo34837d = this.f32076e.mo34837d(i8);
            if (c7414iMo34837d != null) {
                float fMo34839f = this.f32076e.mo34839f(i8);
                if (fMo34839f != 0.0f) {
                    String string = c7414iMo34837d.toString();
                    if (z8) {
                        if (fMo34839f > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fMo34839f *= -1.0f;
                        }
                    } else if (fMo34839f < 0.0f) {
                        str = str + "- ";
                        fMo34839f *= -1.0f;
                    }
                    str = fMo34839f == 1.0f ? str + string : str + fMo34839f + " " + string;
                    z8 = true;
                }
            }
        }
        if (z8) {
            return str;
        }
        return str + "0.0";
    }

    public C7407b(C7408c c7408c) {
        this.f32076e = new C7406a(this, c7408c);
    }
}
