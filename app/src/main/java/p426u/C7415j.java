package p426u;

import java.util.Arrays;

/* JADX INFO: renamed from: u.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7415j implements C7407b.a {

    /* JADX INFO: renamed from: n */
    private static float f32143n = 0.001f;

    /* JADX INFO: renamed from: a */
    private final int f32144a = -1;

    /* JADX INFO: renamed from: b */
    private int f32145b = 16;

    /* JADX INFO: renamed from: c */
    private int f32146c = 16;

    /* JADX INFO: renamed from: d */
    int[] f32147d = new int[16];

    /* JADX INFO: renamed from: e */
    int[] f32148e = new int[16];

    /* JADX INFO: renamed from: f */
    int[] f32149f = new int[16];

    /* JADX INFO: renamed from: g */
    float[] f32150g = new float[16];

    /* JADX INFO: renamed from: h */
    int[] f32151h = new int[16];

    /* JADX INFO: renamed from: i */
    int[] f32152i = new int[16];

    /* JADX INFO: renamed from: j */
    int f32153j = 0;

    /* JADX INFO: renamed from: k */
    int f32154k = -1;

    /* JADX INFO: renamed from: l */
    private final C7407b f32155l;

    /* JADX INFO: renamed from: m */
    protected final C7408c f32156m;

    C7415j(C7407b c7407b, C7408c c7408c) {
        this.f32155l = c7407b;
        this.f32156m = c7408c;
        clear();
    }

    /* JADX INFO: renamed from: l */
    private void m34927l(C7414i c7414i, int i8) {
        int[] iArr;
        int i9 = c7414i.f32126p % this.f32146c;
        int[] iArr2 = this.f32147d;
        int i10 = iArr2[i9];
        if (i10 == -1) {
            iArr2[i9] = i8;
        } else {
            while (true) {
                iArr = this.f32148e;
                int i11 = iArr[i10];
                if (i11 == -1) {
                    break;
                } else {
                    i10 = i11;
                }
            }
            iArr[i10] = i8;
        }
        this.f32148e[i8] = -1;
    }

    /* JADX INFO: renamed from: m */
    private void m34928m(int i8, C7414i c7414i, float f9) {
        this.f32149f[i8] = c7414i.f32126p;
        this.f32150g[i8] = f9;
        this.f32151h[i8] = -1;
        this.f32152i[i8] = -1;
        c7414i.m34919b(this.f32155l);
        c7414i.f32136z++;
        this.f32153j++;
    }

    /* JADX INFO: renamed from: n */
    private int m34929n() {
        for (int i8 = 0; i8 < this.f32145b; i8++) {
            if (this.f32149f[i8] == -1) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    private void m34930o() {
        int i8 = this.f32145b * 2;
        this.f32149f = Arrays.copyOf(this.f32149f, i8);
        this.f32150g = Arrays.copyOf(this.f32150g, i8);
        this.f32151h = Arrays.copyOf(this.f32151h, i8);
        this.f32152i = Arrays.copyOf(this.f32152i, i8);
        this.f32148e = Arrays.copyOf(this.f32148e, i8);
        for (int i9 = this.f32145b; i9 < i8; i9++) {
            this.f32149f[i9] = -1;
            this.f32148e[i9] = -1;
        }
        this.f32145b = i8;
    }

    /* JADX INFO: renamed from: q */
    private void m34931q(int i8, C7414i c7414i, float f9) {
        int iM34929n = m34929n();
        m34928m(iM34929n, c7414i, f9);
        if (i8 != -1) {
            this.f32151h[iM34929n] = i8;
            int[] iArr = this.f32152i;
            iArr[iM34929n] = iArr[i8];
            iArr[i8] = iM34929n;
        } else {
            this.f32151h[iM34929n] = -1;
            if (this.f32153j > 0) {
                this.f32152i[iM34929n] = this.f32154k;
                this.f32154k = iM34929n;
            } else {
                this.f32152i[iM34929n] = -1;
            }
        }
        int i9 = this.f32152i[iM34929n];
        if (i9 != -1) {
            this.f32151h[i9] = iM34929n;
        }
        m34927l(c7414i, iM34929n);
    }

    /* JADX INFO: renamed from: r */
    private void m34932r(C7414i c7414i) {
        int[] iArr;
        int i8;
        int i9 = c7414i.f32126p;
        int i10 = i9 % this.f32146c;
        int[] iArr2 = this.f32147d;
        int i11 = iArr2[i10];
        if (i11 == -1) {
            return;
        }
        if (this.f32149f[i11] == i9) {
            int[] iArr3 = this.f32148e;
            iArr2[i10] = iArr3[i11];
            iArr3[i11] = -1;
            return;
        }
        while (true) {
            iArr = this.f32148e;
            i8 = iArr[i11];
            if (i8 == -1 || this.f32149f[i8] == i9) {
                break;
            } else {
                i11 = i8;
            }
        }
        if (i8 == -1 || this.f32149f[i8] != i9) {
            return;
        }
        iArr[i11] = iArr[i8];
        iArr[i8] = -1;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: a */
    public float mo34834a(C7407b c7407b, boolean z8) {
        float fMo34842i = mo34842i(c7407b.f32072a);
        mo34840g(c7407b.f32072a, z8);
        C7415j c7415j = (C7415j) c7407b.f32076e;
        int iMo34835b = c7415j.mo34835b();
        int i8 = 0;
        int i9 = 0;
        while (i8 < iMo34835b) {
            int i10 = c7415j.f32149f[i9];
            if (i10 != -1) {
                mo34841h(this.f32156m.f32081d[i10], c7415j.f32150g[i9] * fMo34842i, z8);
                i8++;
            }
            i9++;
        }
        return fMo34842i;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: b */
    public int mo34835b() {
        return this.f32153j;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: c */
    public boolean mo34836c(C7414i c7414i) {
        return m34933p(c7414i) != -1;
    }

    @Override // p426u.C7407b.a
    public void clear() {
        int i8 = this.f32153j;
        for (int i9 = 0; i9 < i8; i9++) {
            C7414i c7414iMo34837d = mo34837d(i9);
            if (c7414iMo34837d != null) {
                c7414iMo34837d.m34921j(this.f32155l);
            }
        }
        for (int i10 = 0; i10 < this.f32145b; i10++) {
            this.f32149f[i10] = -1;
            this.f32148e[i10] = -1;
        }
        for (int i11 = 0; i11 < this.f32146c; i11++) {
            this.f32147d[i11] = -1;
        }
        this.f32153j = 0;
        this.f32154k = -1;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: d */
    public C7414i mo34837d(int i8) {
        int i9 = this.f32153j;
        if (i9 == 0) {
            return null;
        }
        int i10 = this.f32154k;
        for (int i11 = 0; i11 < i9; i11++) {
            if (i11 == i8 && i10 != -1) {
                return this.f32156m.f32081d[this.f32149f[i10]];
            }
            i10 = this.f32152i[i10];
            if (i10 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: e */
    public void mo34838e() {
        int i8 = this.f32153j;
        int i9 = this.f32154k;
        for (int i10 = 0; i10 < i8; i10++) {
            float[] fArr = this.f32150g;
            fArr[i9] = fArr[i9] * (-1.0f);
            i9 = this.f32152i[i9];
            if (i9 == -1) {
                return;
            }
        }
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: f */
    public float mo34839f(int i8) {
        int i9 = this.f32153j;
        int i10 = this.f32154k;
        for (int i11 = 0; i11 < i9; i11++) {
            if (i11 == i8) {
                return this.f32150g[i10];
            }
            i10 = this.f32152i[i10];
            if (i10 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: g */
    public float mo34840g(C7414i c7414i, boolean z8) {
        int iM34933p = m34933p(c7414i);
        if (iM34933p == -1) {
            return 0.0f;
        }
        m34932r(c7414i);
        float f9 = this.f32150g[iM34933p];
        if (this.f32154k == iM34933p) {
            this.f32154k = this.f32152i[iM34933p];
        }
        this.f32149f[iM34933p] = -1;
        int[] iArr = this.f32151h;
        int i8 = iArr[iM34933p];
        if (i8 != -1) {
            int[] iArr2 = this.f32152i;
            iArr2[i8] = iArr2[iM34933p];
        }
        int i9 = this.f32152i[iM34933p];
        if (i9 != -1) {
            iArr[i9] = iArr[iM34933p];
        }
        this.f32153j--;
        c7414i.f32136z--;
        if (z8) {
            c7414i.m34921j(this.f32155l);
        }
        return f9;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: h */
    public void mo34841h(C7414i c7414i, float f9, boolean z8) {
        float f10 = f32143n;
        if (f9 <= (-f10) || f9 >= f10) {
            int iM34933p = m34933p(c7414i);
            if (iM34933p == -1) {
                mo34843j(c7414i, f9);
                return;
            }
            float[] fArr = this.f32150g;
            float f11 = fArr[iM34933p] + f9;
            fArr[iM34933p] = f11;
            float f12 = f32143n;
            if (f11 <= (-f12) || f11 >= f12) {
                return;
            }
            fArr[iM34933p] = 0.0f;
            mo34840g(c7414i, z8);
        }
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: i */
    public float mo34842i(C7414i c7414i) {
        int iM34933p = m34933p(c7414i);
        if (iM34933p != -1) {
            return this.f32150g[iM34933p];
        }
        return 0.0f;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: j */
    public void mo34843j(C7414i c7414i, float f9) {
        float f10 = f32143n;
        if (f9 > (-f10) && f9 < f10) {
            mo34840g(c7414i, true);
            return;
        }
        if (this.f32153j == 0) {
            m34928m(0, c7414i, f9);
            m34927l(c7414i, 0);
            this.f32154k = 0;
            return;
        }
        int iM34933p = m34933p(c7414i);
        if (iM34933p != -1) {
            this.f32150g[iM34933p] = f9;
            return;
        }
        if (this.f32153j + 1 >= this.f32145b) {
            m34930o();
        }
        int i8 = this.f32153j;
        int i9 = this.f32154k;
        int i10 = -1;
        for (int i11 = 0; i11 < i8; i11++) {
            int i12 = this.f32149f[i9];
            int i13 = c7414i.f32126p;
            if (i12 == i13) {
                this.f32150g[i9] = f9;
                return;
            }
            if (i12 < i13) {
                i10 = i9;
            }
            i9 = this.f32152i[i9];
            if (i9 == -1) {
                break;
            }
        }
        m34931q(i10, c7414i, f9);
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: k */
    public void mo34844k(float f9) {
        int i8 = this.f32153j;
        int i9 = this.f32154k;
        for (int i10 = 0; i10 < i8; i10++) {
            float[] fArr = this.f32150g;
            fArr[i9] = fArr[i9] / f9;
            i9 = this.f32152i[i9];
            if (i9 == -1) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public int m34933p(C7414i c7414i) {
        if (this.f32153j != 0 && c7414i != null) {
            int i8 = c7414i.f32126p;
            int i9 = this.f32147d[i8 % this.f32146c];
            if (i9 == -1) {
                return -1;
            }
            if (this.f32149f[i9] == i8) {
                return i9;
            }
            do {
                i9 = this.f32148e[i9];
                if (i9 == -1) {
                    break;
                }
            } while (this.f32149f[i9] != i8);
            if (i9 != -1 && this.f32149f[i9] == i8) {
                return i9;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i8 = this.f32153j;
        for (int i9 = 0; i9 < i8; i9++) {
            C7414i c7414iMo34837d = mo34837d(i9);
            if (c7414iMo34837d != null) {
                String str2 = str + c7414iMo34837d + " = " + mo34839f(i9) + " ";
                int iM34933p = m34933p(c7414iMo34837d);
                String str3 = str2 + "[p: ";
                String str4 = (this.f32151h[iM34933p] != -1 ? str3 + this.f32156m.f32081d[this.f32149f[this.f32151h[iM34933p]]] : str3 + "none") + ", n: ";
                str = (this.f32152i[iM34933p] != -1 ? str4 + this.f32156m.f32081d[this.f32149f[this.f32152i[iM34933p]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
