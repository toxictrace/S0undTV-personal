package p426u;

import java.util.Arrays;

/* JADX INFO: renamed from: u.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7406a implements C7407b.a {

    /* JADX INFO: renamed from: l */
    private static float f32060l = 0.001f;

    /* JADX INFO: renamed from: b */
    private final C7407b f32062b;

    /* JADX INFO: renamed from: c */
    protected final C7408c f32063c;

    /* JADX INFO: renamed from: a */
    int f32061a = 0;

    /* JADX INFO: renamed from: d */
    private int f32064d = 8;

    /* JADX INFO: renamed from: e */
    private C7414i f32065e = null;

    /* JADX INFO: renamed from: f */
    private int[] f32066f = new int[8];

    /* JADX INFO: renamed from: g */
    private int[] f32067g = new int[8];

    /* JADX INFO: renamed from: h */
    private float[] f32068h = new float[8];

    /* JADX INFO: renamed from: i */
    private int f32069i = -1;

    /* JADX INFO: renamed from: j */
    private int f32070j = -1;

    /* JADX INFO: renamed from: k */
    private boolean f32071k = false;

    C7406a(C7407b c7407b, C7408c c7408c) {
        this.f32062b = c7407b;
        this.f32063c = c7408c;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: a */
    public float mo34834a(C7407b c7407b, boolean z8) {
        float fMo34842i = mo34842i(c7407b.f32072a);
        mo34840g(c7407b.f32072a, z8);
        C7407b.a aVar = c7407b.f32076e;
        int iMo34835b = aVar.mo34835b();
        for (int i8 = 0; i8 < iMo34835b; i8++) {
            C7414i c7414iMo34837d = aVar.mo34837d(i8);
            mo34841h(c7414iMo34837d, aVar.mo34842i(c7414iMo34837d) * fMo34842i, z8);
        }
        return fMo34842i;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: b */
    public int mo34835b() {
        return this.f32061a;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: c */
    public boolean mo34836c(C7414i c7414i) {
        int i8 = this.f32069i;
        if (i8 == -1) {
            return false;
        }
        for (int i9 = 0; i8 != -1 && i9 < this.f32061a; i9++) {
            if (this.f32066f[i8] == c7414i.f32126p) {
                return true;
            }
            i8 = this.f32067g[i8];
        }
        return false;
    }

    @Override // p426u.C7407b.a
    public final void clear() {
        int i8 = this.f32069i;
        for (int i9 = 0; i8 != -1 && i9 < this.f32061a; i9++) {
            C7414i c7414i = this.f32063c.f32081d[this.f32066f[i8]];
            if (c7414i != null) {
                c7414i.m34921j(this.f32062b);
            }
            i8 = this.f32067g[i8];
        }
        this.f32069i = -1;
        this.f32070j = -1;
        this.f32071k = false;
        this.f32061a = 0;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: d */
    public C7414i mo34837d(int i8) {
        int i9 = this.f32069i;
        for (int i10 = 0; i9 != -1 && i10 < this.f32061a; i10++) {
            if (i10 == i8) {
                return this.f32063c.f32081d[this.f32066f[i9]];
            }
            i9 = this.f32067g[i9];
        }
        return null;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: e */
    public void mo34838e() {
        int i8 = this.f32069i;
        for (int i9 = 0; i8 != -1 && i9 < this.f32061a; i9++) {
            float[] fArr = this.f32068h;
            fArr[i8] = fArr[i8] * (-1.0f);
            i8 = this.f32067g[i8];
        }
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: f */
    public float mo34839f(int i8) {
        int i9 = this.f32069i;
        for (int i10 = 0; i9 != -1 && i10 < this.f32061a; i10++) {
            if (i10 == i8) {
                return this.f32068h[i9];
            }
            i9 = this.f32067g[i9];
        }
        return 0.0f;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: g */
    public final float mo34840g(C7414i c7414i, boolean z8) {
        if (this.f32065e == c7414i) {
            this.f32065e = null;
        }
        int i8 = this.f32069i;
        if (i8 == -1) {
            return 0.0f;
        }
        int i9 = 0;
        int i10 = -1;
        while (i8 != -1 && i9 < this.f32061a) {
            if (this.f32066f[i8] == c7414i.f32126p) {
                if (i8 == this.f32069i) {
                    this.f32069i = this.f32067g[i8];
                } else {
                    int[] iArr = this.f32067g;
                    iArr[i10] = iArr[i8];
                }
                if (z8) {
                    c7414i.m34921j(this.f32062b);
                }
                c7414i.f32136z--;
                this.f32061a--;
                this.f32066f[i8] = -1;
                if (this.f32071k) {
                    this.f32070j = i8;
                }
                return this.f32068h[i8];
            }
            i9++;
            i10 = i8;
            i8 = this.f32067g[i8];
        }
        return 0.0f;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: h */
    public void mo34841h(C7414i c7414i, float f9, boolean z8) {
        float f10 = f32060l;
        if (f9 <= (-f10) || f9 >= f10) {
            int i8 = this.f32069i;
            if (i8 == -1) {
                this.f32069i = 0;
                this.f32068h[0] = f9;
                this.f32066f[0] = c7414i.f32126p;
                this.f32067g[0] = -1;
                c7414i.f32136z++;
                c7414i.m34919b(this.f32062b);
                this.f32061a++;
                if (this.f32071k) {
                    return;
                }
                int i9 = this.f32070j + 1;
                this.f32070j = i9;
                int[] iArr = this.f32066f;
                if (i9 >= iArr.length) {
                    this.f32071k = true;
                    this.f32070j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i10 = -1;
            for (int i11 = 0; i8 != -1 && i11 < this.f32061a; i11++) {
                int i12 = this.f32066f[i8];
                int i13 = c7414i.f32126p;
                if (i12 == i13) {
                    float[] fArr = this.f32068h;
                    float f11 = fArr[i8] + f9;
                    float f12 = f32060l;
                    if (f11 > (-f12) && f11 < f12) {
                        f11 = 0.0f;
                    }
                    fArr[i8] = f11;
                    if (f11 == 0.0f) {
                        if (i8 == this.f32069i) {
                            this.f32069i = this.f32067g[i8];
                        } else {
                            int[] iArr2 = this.f32067g;
                            iArr2[i10] = iArr2[i8];
                        }
                        if (z8) {
                            c7414i.m34921j(this.f32062b);
                        }
                        if (this.f32071k) {
                            this.f32070j = i8;
                        }
                        c7414i.f32136z--;
                        this.f32061a--;
                        return;
                    }
                    return;
                }
                if (i12 < i13) {
                    i10 = i8;
                }
                i8 = this.f32067g[i8];
            }
            int length = this.f32070j;
            int i14 = length + 1;
            if (this.f32071k) {
                int[] iArr3 = this.f32066f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i14;
            }
            int[] iArr4 = this.f32066f;
            if (length >= iArr4.length && this.f32061a < iArr4.length) {
                int i15 = 0;
                while (true) {
                    int[] iArr5 = this.f32066f;
                    if (i15 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i15] == -1) {
                        length = i15;
                        break;
                    }
                    i15++;
                }
            }
            int[] iArr6 = this.f32066f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i16 = this.f32064d * 2;
                this.f32064d = i16;
                this.f32071k = false;
                this.f32070j = length - 1;
                this.f32068h = Arrays.copyOf(this.f32068h, i16);
                this.f32066f = Arrays.copyOf(this.f32066f, this.f32064d);
                this.f32067g = Arrays.copyOf(this.f32067g, this.f32064d);
            }
            this.f32066f[length] = c7414i.f32126p;
            this.f32068h[length] = f9;
            if (i10 != -1) {
                int[] iArr7 = this.f32067g;
                iArr7[length] = iArr7[i10];
                iArr7[i10] = length;
            } else {
                this.f32067g[length] = this.f32069i;
                this.f32069i = length;
            }
            c7414i.f32136z++;
            c7414i.m34919b(this.f32062b);
            this.f32061a++;
            if (!this.f32071k) {
                this.f32070j++;
            }
            int i17 = this.f32070j;
            int[] iArr8 = this.f32066f;
            if (i17 >= iArr8.length) {
                this.f32071k = true;
                this.f32070j = iArr8.length - 1;
            }
        }
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: i */
    public final float mo34842i(C7414i c7414i) {
        int i8 = this.f32069i;
        for (int i9 = 0; i8 != -1 && i9 < this.f32061a; i9++) {
            if (this.f32066f[i8] == c7414i.f32126p) {
                return this.f32068h[i8];
            }
            i8 = this.f32067g[i8];
        }
        return 0.0f;
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: j */
    public final void mo34843j(C7414i c7414i, float f9) {
        if (f9 == 0.0f) {
            mo34840g(c7414i, true);
            return;
        }
        int i8 = this.f32069i;
        if (i8 == -1) {
            this.f32069i = 0;
            this.f32068h[0] = f9;
            this.f32066f[0] = c7414i.f32126p;
            this.f32067g[0] = -1;
            c7414i.f32136z++;
            c7414i.m34919b(this.f32062b);
            this.f32061a++;
            if (this.f32071k) {
                return;
            }
            int i9 = this.f32070j + 1;
            this.f32070j = i9;
            int[] iArr = this.f32066f;
            if (i9 >= iArr.length) {
                this.f32071k = true;
                this.f32070j = iArr.length - 1;
                return;
            }
            return;
        }
        int i10 = -1;
        for (int i11 = 0; i8 != -1 && i11 < this.f32061a; i11++) {
            int i12 = this.f32066f[i8];
            int i13 = c7414i.f32126p;
            if (i12 == i13) {
                this.f32068h[i8] = f9;
                return;
            }
            if (i12 < i13) {
                i10 = i8;
            }
            i8 = this.f32067g[i8];
        }
        int length = this.f32070j;
        int i14 = length + 1;
        if (this.f32071k) {
            int[] iArr2 = this.f32066f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i14;
        }
        int[] iArr3 = this.f32066f;
        if (length >= iArr3.length && this.f32061a < iArr3.length) {
            int i15 = 0;
            while (true) {
                int[] iArr4 = this.f32066f;
                if (i15 >= iArr4.length) {
                    break;
                }
                if (iArr4[i15] == -1) {
                    length = i15;
                    break;
                }
                i15++;
            }
        }
        int[] iArr5 = this.f32066f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i16 = this.f32064d * 2;
            this.f32064d = i16;
            this.f32071k = false;
            this.f32070j = length - 1;
            this.f32068h = Arrays.copyOf(this.f32068h, i16);
            this.f32066f = Arrays.copyOf(this.f32066f, this.f32064d);
            this.f32067g = Arrays.copyOf(this.f32067g, this.f32064d);
        }
        this.f32066f[length] = c7414i.f32126p;
        this.f32068h[length] = f9;
        if (i10 != -1) {
            int[] iArr6 = this.f32067g;
            iArr6[length] = iArr6[i10];
            iArr6[i10] = length;
        } else {
            this.f32067g[length] = this.f32069i;
            this.f32069i = length;
        }
        c7414i.f32136z++;
        c7414i.m34919b(this.f32062b);
        int i17 = this.f32061a + 1;
        this.f32061a = i17;
        if (!this.f32071k) {
            this.f32070j++;
        }
        int[] iArr7 = this.f32066f;
        if (i17 >= iArr7.length) {
            this.f32071k = true;
        }
        if (this.f32070j >= iArr7.length) {
            this.f32071k = true;
            this.f32070j = iArr7.length - 1;
        }
    }

    @Override // p426u.C7407b.a
    /* JADX INFO: renamed from: k */
    public void mo34844k(float f9) {
        int i8 = this.f32069i;
        for (int i9 = 0; i8 != -1 && i9 < this.f32061a; i9++) {
            float[] fArr = this.f32068h;
            fArr[i8] = fArr[i8] / f9;
            i8 = this.f32067g[i8];
        }
    }

    public String toString() {
        int i8 = this.f32069i;
        String str = "";
        for (int i9 = 0; i8 != -1 && i9 < this.f32061a; i9++) {
            str = ((str + " -> ") + this.f32068h[i8] + " : ") + this.f32063c.f32081d[this.f32066f[i8]];
            i8 = this.f32067g[i8];
        }
        return str;
    }
}
