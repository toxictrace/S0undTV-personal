package p426u;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: u.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7413h extends C7407b {

    /* JADX INFO: renamed from: g */
    private int f32109g;

    /* JADX INFO: renamed from: h */
    private C7414i[] f32110h;

    /* JADX INFO: renamed from: i */
    private C7414i[] f32111i;

    /* JADX INFO: renamed from: j */
    private int f32112j;

    /* JADX INFO: renamed from: k */
    b f32113k;

    /* JADX INFO: renamed from: l */
    C7408c f32114l;

    /* JADX INFO: renamed from: u.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C7414i c7414i, C7414i c7414i2) {
            return c7414i.f32126p - c7414i2.f32126p;
        }
    }

    /* JADX INFO: renamed from: u.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b {

        /* JADX INFO: renamed from: a */
        C7414i f32116a;

        /* JADX INFO: renamed from: b */
        C7413h f32117b;

        b(C7413h c7413h) {
            this.f32117b = c7413h;
        }

        /* JADX INFO: renamed from: a */
        public boolean m34913a(C7414i c7414i, float f9) {
            boolean z8 = true;
            if (!this.f32116a.f32124n) {
                for (int i8 = 0; i8 < 9; i8++) {
                    float f10 = c7414i.f32132v[i8];
                    if (f10 != 0.0f) {
                        float f11 = f10 * f9;
                        if (Math.abs(f11) < 1.0E-4f) {
                            f11 = 0.0f;
                        }
                        this.f32116a.f32132v[i8] = f11;
                    } else {
                        this.f32116a.f32132v[i8] = 0.0f;
                    }
                }
                return true;
            }
            for (int i9 = 0; i9 < 9; i9++) {
                float[] fArr = this.f32116a.f32132v;
                float f12 = fArr[i9] + (c7414i.f32132v[i9] * f9);
                fArr[i9] = f12;
                if (Math.abs(f12) < 1.0E-4f) {
                    this.f32116a.f32132v[i9] = 0.0f;
                } else {
                    z8 = false;
                }
            }
            if (z8) {
                C7413h.this.m34911G(this.f32116a);
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public void m34914b(C7414i c7414i) {
            this.f32116a = c7414i;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m34915c() {
            for (int i8 = 8; i8 >= 0; i8--) {
                float f9 = this.f32116a.f32132v[i8];
                if (f9 > 0.0f) {
                    return false;
                }
                if (f9 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m34916d(C7414i c7414i) {
            for (int i8 = 8; i8 >= 0; i8--) {
                float f9 = c7414i.f32132v[i8];
                float f10 = this.f32116a.f32132v[i8];
                if (f10 != f9) {
                    if (f10 < f9) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m34917e() {
            Arrays.fill(this.f32116a.f32132v, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f32116a != null) {
                for (int i8 = 0; i8 < 9; i8++) {
                    str = str + this.f32116a.f32132v[i8] + " ";
                }
            }
            return str + "] " + this.f32116a;
        }
    }

    public C7413h(C7408c c7408c) {
        super(c7408c);
        this.f32109g = 128;
        this.f32110h = new C7414i[128];
        this.f32111i = new C7414i[128];
        this.f32112j = 0;
        this.f32113k = new b(this);
        this.f32114l = c7408c;
    }

    /* JADX INFO: renamed from: F */
    private void m34910F(C7414i c7414i) {
        int i8;
        int i9 = this.f32112j + 1;
        C7414i[] c7414iArr = this.f32110h;
        if (i9 > c7414iArr.length) {
            C7414i[] c7414iArr2 = (C7414i[]) Arrays.copyOf(c7414iArr, c7414iArr.length * 2);
            this.f32110h = c7414iArr2;
            this.f32111i = (C7414i[]) Arrays.copyOf(c7414iArr2, c7414iArr2.length * 2);
        }
        C7414i[] c7414iArr3 = this.f32110h;
        int i10 = this.f32112j;
        c7414iArr3[i10] = c7414i;
        int i11 = i10 + 1;
        this.f32112j = i11;
        if (i11 > 1 && c7414iArr3[i10].f32126p > c7414i.f32126p) {
            int i12 = 0;
            while (true) {
                i8 = this.f32112j;
                if (i12 >= i8) {
                    break;
                }
                this.f32111i[i12] = this.f32110h[i12];
                i12++;
            }
            Arrays.sort(this.f32111i, 0, i8, new a());
            for (int i13 = 0; i13 < this.f32112j; i13++) {
                this.f32110h[i13] = this.f32111i[i13];
            }
        }
        c7414i.f32124n = true;
        c7414i.m34919b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m34911G(C7414i c7414i) {
        int i8 = 0;
        while (i8 < this.f32112j) {
            if (this.f32110h[i8] == c7414i) {
                while (true) {
                    int i9 = this.f32112j;
                    if (i8 >= i9 - 1) {
                        this.f32112j = i9 - 1;
                        c7414i.f32124n = false;
                        return;
                    } else {
                        C7414i[] c7414iArr = this.f32110h;
                        int i10 = i8 + 1;
                        c7414iArr[i8] = c7414iArr[i10];
                        i8 = i10;
                    }
                }
            } else {
                i8++;
            }
        }
    }

    @Override // p426u.C7407b
    /* JADX INFO: renamed from: B */
    public void mo34848B(C7409d c7409d, C7407b c7407b, boolean z8) {
        C7414i c7414i = c7407b.f32072a;
        if (c7414i == null) {
            return;
        }
        C7407b.a aVar = c7407b.f32076e;
        int iMo34835b = aVar.mo34835b();
        for (int i8 = 0; i8 < iMo34835b; i8++) {
            C7414i c7414iMo34837d = aVar.mo34837d(i8);
            float fMo34839f = aVar.mo34839f(i8);
            this.f32113k.m34914b(c7414iMo34837d);
            if (this.f32113k.m34913a(c7414i, fMo34839f)) {
                m34910F(c7414iMo34837d);
            }
            this.f32073b += c7407b.f32073b * fMo34839f;
        }
        m34911G(c7414i);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // p426u.C7407b, p426u.C7409d.a
    /* JADX INFO: renamed from: b */
    public C7414i mo34852b(C7409d c7409d, boolean[] zArr) {
        int i8 = -1;
        for (int i9 = 0; i9 < this.f32112j; i9++) {
            C7414i c7414i = this.f32110h[i9];
            if (!zArr[c7414i.f32126p]) {
                this.f32113k.m34914b(c7414i);
                if (i8 == -1) {
                    if (this.f32113k.m34915c()) {
                        i8 = i9;
                    }
                } else if (this.f32113k.m34916d(this.f32110h[i8])) {
                    i8 = i9;
                }
            }
        }
        if (i8 == -1) {
            return null;
        }
        return this.f32110h[i8];
    }

    @Override // p426u.C7407b, p426u.C7409d.a
    /* JADX INFO: renamed from: c */
    public void mo34853c(C7414i c7414i) {
        this.f32113k.m34914b(c7414i);
        this.f32113k.m34917e();
        c7414i.f32132v[c7414i.f32128r] = 1.0f;
        m34910F(c7414i);
    }

    @Override // p426u.C7407b, p426u.C7409d.a
    public void clear() {
        this.f32112j = 0;
        this.f32073b = 0.0f;
    }

    @Override // p426u.C7407b, p426u.C7409d.a
    public boolean isEmpty() {
        return this.f32112j == 0;
    }

    @Override // p426u.C7407b
    public String toString() {
        String str = " goal -> (" + this.f32073b + ") : ";
        for (int i8 = 0; i8 < this.f32112j; i8++) {
            this.f32113k.m34914b(this.f32110h[i8]);
            str = str + this.f32113k + " ";
        }
        return str;
    }
}
