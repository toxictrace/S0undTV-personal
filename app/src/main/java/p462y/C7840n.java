package p462y;

import p453x.C7740d;
import p453x.C7741e;
import p453x.InterfaceC7745i;

/* JADX INFO: renamed from: y.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7840n extends AbstractC7842p {

    /* JADX INFO: renamed from: k */
    public C7832f f34148k;

    /* JADX INFO: renamed from: l */
    C7833g f34149l;

    /* JADX INFO: renamed from: y.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f34150a;

        static {
            int[] iArr = new int[AbstractC7842p.b.values().length];
            f34150a = iArr;
            try {
                iArr[AbstractC7842p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34150a[AbstractC7842p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34150a[AbstractC7842p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C7840n(C7741e c7741e) {
        super(c7741e);
        C7832f c7832f = new C7832f(this);
        this.f34148k = c7832f;
        this.f34149l = null;
        this.f34172h.f34117e = C7832f.a.TOP;
        this.f34173i.f34117e = C7832f.a.BOTTOM;
        c7832f.f34117e = C7832f.a.BASELINE;
        this.f34170f = 1;
    }

    @Override // p462y.AbstractC7842p, p462y.InterfaceC7830d
    /* JADX INFO: renamed from: a */
    public void mo36530a(InterfaceC7830d interfaceC7830d) {
        float f9;
        float fM35778v;
        float fM35778v2;
        int i8;
        int i9 = a.f34150a[this.f34174j.ordinal()];
        if (i9 == 1) {
            m36595p(interfaceC7830d);
        } else if (i9 == 2) {
            m36594o(interfaceC7830d);
        } else if (i9 == 3) {
            C7741e c7741e = this.f34166b;
            m36593n(interfaceC7830d, c7741e.f33381P, c7741e.f33383R, 1);
            return;
        }
        C7833g c7833g = this.f34169e;
        if (c7833g.f34115c && !c7833g.f34122j && this.f34168d == C7741e.b.MATCH_CONSTRAINT) {
            C7741e c7741e2 = this.f34166b;
            int i10 = c7741e2.f33438x;
            if (i10 == 2) {
                C7741e c7741eM35698K = c7741e2.m35698K();
                if (c7741eM35698K != null) {
                    C7833g c7833g2 = c7741eM35698K.f33402f.f34169e;
                    if (c7833g2.f34122j) {
                        this.f34169e.mo36552d((int) ((c7833g2.f34119g * this.f34166b.f33364E) + 0.5f));
                    }
                }
            } else if (i10 == 3 && c7741e2.f33400e.f34169e.f34122j) {
                int iM35780w = c7741e2.m35780w();
                if (iM35780w != -1) {
                    if (iM35780w == 0) {
                        C7741e c7741e3 = this.f34166b;
                        fM35778v2 = c7741e3.f33400e.f34169e.f34119g * c7741e3.m35778v();
                        i8 = (int) (fM35778v2 + 0.5f);
                    } else if (iM35780w != 1) {
                        i8 = 0;
                    } else {
                        C7741e c7741e4 = this.f34166b;
                        f9 = c7741e4.f33400e.f34169e.f34119g;
                        fM35778v = c7741e4.m35778v();
                    }
                    this.f34169e.mo36552d(i8);
                } else {
                    C7741e c7741e5 = this.f34166b;
                    f9 = c7741e5.f33400e.f34169e.f34119g;
                    fM35778v = c7741e5.m35778v();
                }
                fM35778v2 = f9 / fM35778v;
                i8 = (int) (fM35778v2 + 0.5f);
                this.f34169e.mo36552d(i8);
            }
        }
        C7832f c7832f = this.f34172h;
        if (c7832f.f34115c) {
            C7832f c7832f2 = this.f34173i;
            if (c7832f2.f34115c) {
                if (c7832f.f34122j && c7832f2.f34122j && this.f34169e.f34122j) {
                    return;
                }
                if (!this.f34169e.f34122j && this.f34168d == C7741e.b.MATCH_CONSTRAINT) {
                    C7741e c7741e6 = this.f34166b;
                    if (c7741e6.f33436w == 0 && !c7741e6.m35751k0()) {
                        C7832f c7832f3 = (C7832f) this.f34172h.f34124l.get(0);
                        C7832f c7832f4 = (C7832f) this.f34173i.f34124l.get(0);
                        int i11 = c7832f3.f34119g;
                        C7832f c7832f5 = this.f34172h;
                        int i12 = i11 + c7832f5.f34118f;
                        int i13 = c7832f4.f34119g + this.f34173i.f34118f;
                        c7832f5.mo36552d(i12);
                        this.f34173i.mo36552d(i13);
                        this.f34169e.mo36552d(i13 - i12);
                        return;
                    }
                }
                if (!this.f34169e.f34122j && this.f34168d == C7741e.b.MATCH_CONSTRAINT && this.f34165a == 1 && this.f34172h.f34124l.size() > 0 && this.f34173i.f34124l.size() > 0) {
                    C7832f c7832f6 = (C7832f) this.f34172h.f34124l.get(0);
                    int i14 = (((C7832f) this.f34173i.f34124l.get(0)).f34119g + this.f34173i.f34118f) - (c7832f6.f34119g + this.f34172h.f34118f);
                    C7833g c7833g3 = this.f34169e;
                    int i15 = c7833g3.f34134m;
                    if (i14 < i15) {
                        c7833g3.mo36552d(i14);
                    } else {
                        c7833g3.mo36552d(i15);
                    }
                }
                if (this.f34169e.f34122j && this.f34172h.f34124l.size() > 0 && this.f34173i.f34124l.size() > 0) {
                    C7832f c7832f7 = (C7832f) this.f34172h.f34124l.get(0);
                    C7832f c7832f8 = (C7832f) this.f34173i.f34124l.get(0);
                    int i16 = c7832f7.f34119g + this.f34172h.f34118f;
                    int i17 = c7832f8.f34119g + this.f34173i.f34118f;
                    float fM35710R = this.f34166b.m35710R();
                    if (c7832f7 == c7832f8) {
                        i16 = c7832f7.f34119g;
                        i17 = c7832f8.f34119g;
                        fM35710R = 0.5f;
                    }
                    this.f34172h.mo36552d((int) (i16 + 0.5f + (((i17 - i16) - this.f34169e.f34119g) * fM35710R)));
                    this.f34173i.mo36552d(this.f34172h.f34119g + this.f34169e.f34119g);
                }
            }
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: d */
    void mo36531d() {
        C7741e c7741eM35698K;
        C7741e c7741eM35698K2;
        C7741e c7741e = this.f34166b;
        if (c7741e.f33392a) {
            this.f34169e.mo36552d(c7741e.m35782x());
        }
        if (!this.f34169e.f34122j) {
            this.f34168d = this.f34166b.m35714T();
            if (this.f34166b.m35726Z()) {
                this.f34149l = new C7827a(this);
            }
            C7741e.b bVar = this.f34168d;
            if (bVar != C7741e.b.MATCH_CONSTRAINT) {
                if (bVar == C7741e.b.MATCH_PARENT && (c7741eM35698K2 = this.f34166b.m35698K()) != null && c7741eM35698K2.m35714T() == C7741e.b.FIXED) {
                    int iM35782x = (c7741eM35698K2.m35782x() - this.f34166b.f33381P.m35653f()) - this.f34166b.f33383R.m35653f();
                    m36587b(this.f34172h, c7741eM35698K2.f33402f.f34172h, this.f34166b.f33381P.m35653f());
                    m36587b(this.f34173i, c7741eM35698K2.f33402f.f34173i, -this.f34166b.f33383R.m35653f());
                    this.f34169e.mo36552d(iM35782x);
                    return;
                }
                if (this.f34168d == C7741e.b.FIXED) {
                    this.f34169e.mo36552d(this.f34166b.m35782x());
                }
            }
        } else if (this.f34168d == C7741e.b.MATCH_PARENT && (c7741eM35698K = this.f34166b.m35698K()) != null && c7741eM35698K.m35714T() == C7741e.b.FIXED) {
            m36587b(this.f34172h, c7741eM35698K.f33402f.f34172h, this.f34166b.f33381P.m35653f());
            m36587b(this.f34173i, c7741eM35698K.f33402f.f34173i, -this.f34166b.f33383R.m35653f());
            return;
        }
        C7833g c7833g = this.f34169e;
        boolean z8 = c7833g.f34122j;
        if (z8) {
            C7741e c7741e2 = this.f34166b;
            if (c7741e2.f33392a) {
                C7740d[] c7740dArr = c7741e2.f33388W;
                C7740d c7740d = c7740dArr[2];
                C7740d c7740d2 = c7740d.f33341f;
                if (c7740d2 != null && c7740dArr[3].f33341f != null) {
                    if (c7741e2.m35751k0()) {
                        this.f34172h.f34118f = this.f34166b.f33388W[2].m35653f();
                        this.f34173i.f34118f = -this.f34166b.f33388W[3].m35653f();
                    } else {
                        C7832f c7832fM36590h = m36590h(this.f34166b.f33388W[2]);
                        if (c7832fM36590h != null) {
                            m36587b(this.f34172h, c7832fM36590h, this.f34166b.f33388W[2].m35653f());
                        }
                        C7832f c7832fM36590h2 = m36590h(this.f34166b.f33388W[3]);
                        if (c7832fM36590h2 != null) {
                            m36587b(this.f34173i, c7832fM36590h2, -this.f34166b.f33388W[3].m35653f());
                        }
                        this.f34172h.f34114b = true;
                        this.f34173i.f34114b = true;
                    }
                    if (this.f34166b.m35726Z()) {
                        m36587b(this.f34148k, this.f34172h, this.f34166b.m35763p());
                        return;
                    }
                    return;
                }
                if (c7740d2 != null) {
                    C7832f c7832fM36590h3 = m36590h(c7740d);
                    if (c7832fM36590h3 != null) {
                        m36587b(this.f34172h, c7832fM36590h3, this.f34166b.f33388W[2].m35653f());
                        m36587b(this.f34173i, this.f34172h, this.f34169e.f34119g);
                        if (this.f34166b.m35726Z()) {
                            m36587b(this.f34148k, this.f34172h, this.f34166b.m35763p());
                            return;
                        }
                        return;
                    }
                    return;
                }
                C7740d c7740d3 = c7740dArr[3];
                if (c7740d3.f33341f != null) {
                    C7832f c7832fM36590h4 = m36590h(c7740d3);
                    if (c7832fM36590h4 != null) {
                        m36587b(this.f34173i, c7832fM36590h4, -this.f34166b.f33388W[3].m35653f());
                        m36587b(this.f34172h, this.f34173i, -this.f34169e.f34119g);
                    }
                    if (this.f34166b.m35726Z()) {
                        m36587b(this.f34148k, this.f34172h, this.f34166b.m35763p());
                        return;
                    }
                    return;
                }
                C7740d c7740d4 = c7740dArr[4];
                if (c7740d4.f33341f != null) {
                    C7832f c7832fM36590h5 = m36590h(c7740d4);
                    if (c7832fM36590h5 != null) {
                        m36587b(this.f34148k, c7832fM36590h5, 0);
                        m36587b(this.f34172h, this.f34148k, -this.f34166b.m35763p());
                        m36587b(this.f34173i, this.f34172h, this.f34169e.f34119g);
                        return;
                    }
                    return;
                }
                if ((c7741e2 instanceof InterfaceC7745i) || c7741e2.m35698K() == null || this.f34166b.mo35761o(C7740d.a.CENTER).f33341f != null) {
                    return;
                }
                m36587b(this.f34172h, this.f34166b.m35698K().f33402f.f34172h, this.f34166b.m35724Y());
                m36587b(this.f34173i, this.f34172h, this.f34169e.f34119g);
                if (this.f34166b.m35726Z()) {
                    m36587b(this.f34148k, this.f34172h, this.f34166b.m35763p());
                    return;
                }
                return;
            }
        }
        if (z8 || this.f34168d != C7741e.b.MATCH_CONSTRAINT) {
            c7833g.m36550b(this);
        } else {
            C7741e c7741e3 = this.f34166b;
            int i8 = c7741e3.f33438x;
            if (i8 == 2) {
                C7741e c7741eM35698K3 = c7741e3.m35698K();
                if (c7741eM35698K3 != null) {
                    C7833g c7833g2 = c7741eM35698K3.f33402f.f34169e;
                    this.f34169e.f34124l.add(c7833g2);
                    c7833g2.f34123k.add(this.f34169e);
                    C7833g c7833g3 = this.f34169e;
                    c7833g3.f34114b = true;
                    c7833g3.f34123k.add(this.f34172h);
                    this.f34169e.f34123k.add(this.f34173i);
                }
            } else if (i8 == 3 && !c7741e3.m35751k0()) {
                C7741e c7741e4 = this.f34166b;
                if (c7741e4.f33436w != 3) {
                    C7833g c7833g4 = c7741e4.f33400e.f34169e;
                    this.f34169e.f34124l.add(c7833g4);
                    c7833g4.f34123k.add(this.f34169e);
                    C7833g c7833g5 = this.f34169e;
                    c7833g5.f34114b = true;
                    c7833g5.f34123k.add(this.f34172h);
                    this.f34169e.f34123k.add(this.f34173i);
                }
            }
        }
        C7741e c7741e5 = this.f34166b;
        C7740d[] c7740dArr2 = c7741e5.f33388W;
        C7740d c7740d5 = c7740dArr2[2];
        C7740d c7740d6 = c7740d5.f33341f;
        if (c7740d6 != null && c7740dArr2[3].f33341f != null) {
            if (c7741e5.m35751k0()) {
                this.f34172h.f34118f = this.f34166b.f33388W[2].m35653f();
                this.f34173i.f34118f = -this.f34166b.f33388W[3].m35653f();
            } else {
                C7832f c7832fM36590h6 = m36590h(this.f34166b.f33388W[2]);
                C7832f c7832fM36590h7 = m36590h(this.f34166b.f33388W[3]);
                if (c7832fM36590h6 != null) {
                    c7832fM36590h6.m36550b(this);
                }
                if (c7832fM36590h7 != null) {
                    c7832fM36590h7.m36550b(this);
                }
                this.f34174j = AbstractC7842p.b.CENTER;
            }
            if (this.f34166b.m35726Z()) {
                m36588c(this.f34148k, this.f34172h, 1, this.f34149l);
            }
        } else if (c7740d6 != null) {
            C7832f c7832fM36590h8 = m36590h(c7740d5);
            if (c7832fM36590h8 != null) {
                m36587b(this.f34172h, c7832fM36590h8, this.f34166b.f33388W[2].m35653f());
                m36588c(this.f34173i, this.f34172h, 1, this.f34169e);
                if (this.f34166b.m35726Z()) {
                    m36588c(this.f34148k, this.f34172h, 1, this.f34149l);
                }
                C7741e.b bVar2 = this.f34168d;
                C7741e.b bVar3 = C7741e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f34166b.m35778v() > 0.0f) {
                    C7838l c7838l = this.f34166b.f33400e;
                    if (c7838l.f34168d == bVar3) {
                        c7838l.f34169e.f34123k.add(this.f34169e);
                        this.f34169e.f34124l.add(this.f34166b.f33400e.f34169e);
                        this.f34169e.f34113a = this;
                    }
                }
            }
        } else {
            C7740d c7740d7 = c7740dArr2[3];
            if (c7740d7.f33341f != null) {
                C7832f c7832fM36590h9 = m36590h(c7740d7);
                if (c7832fM36590h9 != null) {
                    m36587b(this.f34173i, c7832fM36590h9, -this.f34166b.f33388W[3].m35653f());
                    m36588c(this.f34172h, this.f34173i, -1, this.f34169e);
                    if (this.f34166b.m35726Z()) {
                        m36588c(this.f34148k, this.f34172h, 1, this.f34149l);
                    }
                }
            } else {
                C7740d c7740d8 = c7740dArr2[4];
                if (c7740d8.f33341f != null) {
                    C7832f c7832fM36590h10 = m36590h(c7740d8);
                    if (c7832fM36590h10 != null) {
                        m36587b(this.f34148k, c7832fM36590h10, 0);
                        m36588c(this.f34172h, this.f34148k, -1, this.f34149l);
                        m36588c(this.f34173i, this.f34172h, 1, this.f34169e);
                    }
                } else if (!(c7741e5 instanceof InterfaceC7745i) && c7741e5.m35698K() != null) {
                    m36587b(this.f34172h, this.f34166b.m35698K().f33402f.f34172h, this.f34166b.m35724Y());
                    m36588c(this.f34173i, this.f34172h, 1, this.f34169e);
                    if (this.f34166b.m35726Z()) {
                        m36588c(this.f34148k, this.f34172h, 1, this.f34149l);
                    }
                    C7741e.b bVar4 = this.f34168d;
                    C7741e.b bVar5 = C7741e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f34166b.m35778v() > 0.0f) {
                        C7838l c7838l2 = this.f34166b.f33400e;
                        if (c7838l2.f34168d == bVar5) {
                            c7838l2.f34169e.f34123k.add(this.f34169e);
                            this.f34169e.f34124l.add(this.f34166b.f33400e.f34169e);
                            this.f34169e.f34113a = this;
                        }
                    }
                }
            }
        }
        if (this.f34169e.f34124l.size() == 0) {
            this.f34169e.f34115c = true;
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: e */
    public void mo36532e() {
        C7832f c7832f = this.f34172h;
        if (c7832f.f34122j) {
            this.f34166b.m35762o1(c7832f.f34119g);
        }
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: f */
    void mo36533f() {
        this.f34167c = null;
        this.f34172h.m36551c();
        this.f34173i.m36551c();
        this.f34148k.m36551c();
        this.f34169e.m36551c();
        this.f34171g = false;
    }

    @Override // p462y.AbstractC7842p
    /* JADX INFO: renamed from: m */
    boolean mo36535m() {
        return this.f34168d != C7741e.b.MATCH_CONSTRAINT || this.f34166b.f33438x == 0;
    }

    /* JADX INFO: renamed from: q */
    void m36575q() {
        this.f34171g = false;
        this.f34172h.m36551c();
        this.f34172h.f34122j = false;
        this.f34173i.m36551c();
        this.f34173i.f34122j = false;
        this.f34148k.m36551c();
        this.f34148k.f34122j = false;
        this.f34169e.f34122j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f34166b.m35774t();
    }
}
