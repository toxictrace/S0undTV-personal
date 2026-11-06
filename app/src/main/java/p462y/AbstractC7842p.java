package p462y;

import p453x.C7740d;
import p453x.C7741e;

/* JADX INFO: renamed from: y.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7842p implements InterfaceC7830d {

    /* JADX INFO: renamed from: a */
    public int f34165a;

    /* JADX INFO: renamed from: b */
    C7741e f34166b;

    /* JADX INFO: renamed from: c */
    C7839m f34167c;

    /* JADX INFO: renamed from: d */
    protected C7741e.b f34168d;

    /* JADX INFO: renamed from: e */
    C7833g f34169e = new C7833g(this);

    /* JADX INFO: renamed from: f */
    public int f34170f = 0;

    /* JADX INFO: renamed from: g */
    boolean f34171g = false;

    /* JADX INFO: renamed from: h */
    public C7832f f34172h = new C7832f(this);

    /* JADX INFO: renamed from: i */
    public C7832f f34173i = new C7832f(this);

    /* JADX INFO: renamed from: j */
    protected b f34174j = b.NONE;

    /* JADX INFO: renamed from: y.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f34175a;

        static {
            int[] iArr = new int[C7740d.a.values().length];
            f34175a = iArr;
            try {
                iArr[C7740d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34175a[C7740d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34175a[C7740d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34175a[C7740d.a.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34175a[C7740d.a.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: y.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public AbstractC7842p(C7741e c7741e) {
        this.f34166b = c7741e;
    }

    /* JADX INFO: renamed from: l */
    private void m36586l(int i8, int i9) {
        int i10 = this.f34165a;
        if (i10 == 0) {
            this.f34169e.mo36552d(m36589g(i9, i8));
            return;
        }
        if (i10 == 1) {
            this.f34169e.mo36552d(Math.min(m36589g(this.f34169e.f34134m, i8), i9));
            return;
        }
        if (i10 == 2) {
            C7741e c7741eM35698K = this.f34166b.m35698K();
            if (c7741eM35698K != null) {
                C7833g c7833g = (i8 == 0 ? c7741eM35698K.f33400e : c7741eM35698K.f33402f).f34169e;
                if (c7833g.f34122j) {
                    this.f34169e.mo36552d(m36589g((int) ((c7833g.f34119g * (i8 == 0 ? this.f34166b.f33358B : this.f34166b.f33364E)) + 0.5f), i8));
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        C7741e c7741e = this.f34166b;
        AbstractC7842p abstractC7842p = c7741e.f33400e;
        C7741e.b bVar = abstractC7842p.f34168d;
        C7741e.b bVar2 = C7741e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && abstractC7842p.f34165a == 3) {
            C7840n c7840n = c7741e.f33402f;
            if (c7840n.f34168d == bVar2 && c7840n.f34165a == 3) {
                return;
            }
        }
        if (i8 == 0) {
            abstractC7842p = c7741e.f33402f;
        }
        if (abstractC7842p.f34169e.f34122j) {
            float fM35778v = c7741e.m35778v();
            this.f34169e.mo36552d(i8 == 1 ? (int) ((abstractC7842p.f34169e.f34119g / fM35778v) + 0.5f) : (int) ((fM35778v * abstractC7842p.f34169e.f34119g) + 0.5f));
        }
    }

    @Override // p462y.InterfaceC7830d
    /* JADX INFO: renamed from: a */
    public abstract void mo36530a(InterfaceC7830d interfaceC7830d);

    /* JADX INFO: renamed from: b */
    protected final void m36587b(C7832f c7832f, C7832f c7832f2, int i8) {
        c7832f.f34124l.add(c7832f2);
        c7832f.f34118f = i8;
        c7832f2.f34123k.add(c7832f);
    }

    /* JADX INFO: renamed from: c */
    protected final void m36588c(C7832f c7832f, C7832f c7832f2, int i8, C7833g c7833g) {
        c7832f.f34124l.add(c7832f2);
        c7832f.f34124l.add(this.f34169e);
        c7832f.f34120h = i8;
        c7832f.f34121i = c7833g;
        c7832f2.f34123k.add(c7832f);
        c7833g.f34123k.add(c7832f);
    }

    /* JADX INFO: renamed from: d */
    abstract void mo36531d();

    /* JADX INFO: renamed from: e */
    abstract void mo36532e();

    /* JADX INFO: renamed from: f */
    abstract void mo36533f();

    /* JADX INFO: renamed from: g */
    protected final int m36589g(int i8, int i9) {
        if (i9 == 0) {
            C7741e c7741e = this.f34166b;
            int i10 = c7741e.f33356A;
            int iMax = Math.max(c7741e.f33442z, i8);
            if (i10 > 0) {
                iMax = Math.min(i10, i8);
            }
            if (iMax != i8) {
                return iMax;
            }
        } else {
            C7741e c7741e2 = this.f34166b;
            int i11 = c7741e2.f33362D;
            int iMax2 = Math.max(c7741e2.f33360C, i8);
            if (i11 > 0) {
                iMax2 = Math.min(i11, i8);
            }
            if (iMax2 != i8) {
                return iMax2;
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: h */
    protected final C7832f m36590h(C7740d c7740d) {
        C7740d c7740d2 = c7740d.f33341f;
        if (c7740d2 == null) {
            return null;
        }
        C7741e c7741e = c7740d2.f33339d;
        int i8 = a.f34175a[c7740d2.f33340e.ordinal()];
        if (i8 == 1) {
            return c7741e.f33400e.f34172h;
        }
        if (i8 == 2) {
            return c7741e.f33400e.f34173i;
        }
        if (i8 == 3) {
            return c7741e.f33402f.f34172h;
        }
        if (i8 == 4) {
            return c7741e.f33402f.f34148k;
        }
        if (i8 != 5) {
            return null;
        }
        return c7741e.f33402f.f34173i;
    }

    /* JADX INFO: renamed from: i */
    protected final C7832f m36591i(C7740d c7740d, int i8) {
        C7740d c7740d2 = c7740d.f33341f;
        if (c7740d2 == null) {
            return null;
        }
        C7741e c7741e = c7740d2.f33339d;
        AbstractC7842p abstractC7842p = i8 == 0 ? c7741e.f33400e : c7741e.f33402f;
        int i9 = a.f34175a[c7740d2.f33340e.ordinal()];
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 5) {
                        return null;
                    }
                }
            }
            return abstractC7842p.f34173i;
        }
        return abstractC7842p.f34172h;
    }

    /* JADX INFO: renamed from: j */
    public long mo36534j() {
        C7833g c7833g = this.f34169e;
        if (c7833g.f34122j) {
            return c7833g.f34119g;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public boolean m36592k() {
        return this.f34171g;
    }

    /* JADX INFO: renamed from: m */
    abstract boolean mo36535m();

    /* JADX INFO: renamed from: n */
    protected void m36593n(InterfaceC7830d interfaceC7830d, C7740d c7740d, C7740d c7740d2, int i8) {
        C7832f c7832fM36590h = m36590h(c7740d);
        C7832f c7832fM36590h2 = m36590h(c7740d2);
        if (c7832fM36590h.f34122j && c7832fM36590h2.f34122j) {
            int iM35653f = c7832fM36590h.f34119g + c7740d.m35653f();
            int iM35653f2 = c7832fM36590h2.f34119g - c7740d2.m35653f();
            int i9 = iM35653f2 - iM35653f;
            if (!this.f34169e.f34122j && this.f34168d == C7741e.b.MATCH_CONSTRAINT) {
                m36586l(i8, i9);
            }
            C7833g c7833g = this.f34169e;
            if (c7833g.f34122j) {
                if (c7833g.f34119g == i9) {
                    this.f34172h.mo36552d(iM35653f);
                    this.f34173i.mo36552d(iM35653f2);
                    return;
                }
                float fM35783y = i8 == 0 ? this.f34166b.m35783y() : this.f34166b.m35710R();
                if (c7832fM36590h == c7832fM36590h2) {
                    iM35653f = c7832fM36590h.f34119g;
                    iM35653f2 = c7832fM36590h2.f34119g;
                    fM35783y = 0.5f;
                }
                this.f34172h.mo36552d((int) (iM35653f + 0.5f + (((iM35653f2 - iM35653f) - this.f34169e.f34119g) * fM35783y)));
                this.f34173i.mo36552d(this.f34172h.f34119g + this.f34169e.f34119g);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    protected void m36594o(InterfaceC7830d interfaceC7830d) {
    }

    /* JADX INFO: renamed from: p */
    protected void m36595p(InterfaceC7830d interfaceC7830d) {
    }
}
