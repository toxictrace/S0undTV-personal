package p426u;

import java.util.Arrays;
import java.util.HashMap;
import org.joda.time.DateTimeConstants;
import p453x.C7740d;
import p453x.C7741e;

/* JADX INFO: renamed from: u.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7409d {

    /* JADX INFO: renamed from: s */
    public static boolean f32082s = false;

    /* JADX INFO: renamed from: t */
    public static boolean f32083t = true;

    /* JADX INFO: renamed from: u */
    public static boolean f32084u = true;

    /* JADX INFO: renamed from: v */
    public static boolean f32085v = true;

    /* JADX INFO: renamed from: w */
    public static boolean f32086w = false;

    /* JADX INFO: renamed from: x */
    public static long f32087x;

    /* JADX INFO: renamed from: y */
    public static long f32088y;

    /* JADX INFO: renamed from: e */
    private a f32093e;

    /* JADX INFO: renamed from: o */
    final C7408c f32103o;

    /* JADX INFO: renamed from: r */
    private a f32106r;

    /* JADX INFO: renamed from: a */
    private int f32089a = DateTimeConstants.MILLIS_PER_SECOND;

    /* JADX INFO: renamed from: b */
    public boolean f32090b = false;

    /* JADX INFO: renamed from: c */
    int f32091c = 0;

    /* JADX INFO: renamed from: d */
    private HashMap f32092d = null;

    /* JADX INFO: renamed from: f */
    private int f32094f = 32;

    /* JADX INFO: renamed from: g */
    private int f32095g = 32;

    /* JADX INFO: renamed from: i */
    public boolean f32097i = false;

    /* JADX INFO: renamed from: j */
    public boolean f32098j = false;

    /* JADX INFO: renamed from: k */
    private boolean[] f32099k = new boolean[32];

    /* JADX INFO: renamed from: l */
    int f32100l = 1;

    /* JADX INFO: renamed from: m */
    int f32101m = 0;

    /* JADX INFO: renamed from: n */
    private int f32102n = 32;

    /* JADX INFO: renamed from: p */
    private C7414i[] f32104p = new C7414i[DateTimeConstants.MILLIS_PER_SECOND];

    /* JADX INFO: renamed from: q */
    private int f32105q = 0;

    /* JADX INFO: renamed from: h */
    C7407b[] f32096h = new C7407b[32];

    /* JADX INFO: renamed from: u.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo34851a(a aVar);

        /* JADX INFO: renamed from: b */
        C7414i mo34852b(C7409d c7409d, boolean[] zArr);

        /* JADX INFO: renamed from: c */
        void mo34853c(C7414i c7414i);

        void clear();

        C7414i getKey();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: u.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends C7407b {
        b(C7408c c7408c) {
            this.f32076e = new C7415j(this, c7408c);
        }
    }

    public C7409d() {
        m34876D();
        C7408c c7408c = new C7408c();
        this.f32103o = c7408c;
        this.f32093e = new C7413h(c7408c);
        if (f32086w) {
            this.f32106r = new b(c7408c);
        } else {
            this.f32106r = new C7407b(c7408c);
        }
    }

    /* JADX INFO: renamed from: C */
    private int m34875C(a aVar, boolean z8) {
        for (int i8 = 0; i8 < this.f32100l; i8++) {
            this.f32099k[i8] = false;
        }
        boolean z9 = false;
        int i9 = 0;
        while (!z9) {
            i9++;
            if (i9 < this.f32100l * 2) {
                if (aVar.getKey() != null) {
                    this.f32099k[aVar.getKey().f32126p] = true;
                }
                C7414i c7414iMo34852b = aVar.mo34852b(this, this.f32099k);
                if (c7414iMo34852b != null) {
                    boolean[] zArr = this.f32099k;
                    int i10 = c7414iMo34852b.f32126p;
                    if (!zArr[i10]) {
                        zArr[i10] = true;
                    }
                }
                if (c7414iMo34852b != null) {
                    float f9 = Float.MAX_VALUE;
                    int i11 = -1;
                    for (int i12 = 0; i12 < this.f32101m; i12++) {
                        C7407b c7407b = this.f32096h[i12];
                        if (c7407b.f32072a.f32133w != C7414i.a.UNRESTRICTED && !c7407b.f32077f && c7407b.m34870t(c7414iMo34852b)) {
                            float fMo34842i = c7407b.f32076e.mo34842i(c7414iMo34852b);
                            if (fMo34842i < 0.0f) {
                                float f10 = (-c7407b.f32073b) / fMo34842i;
                                if (f10 < f9) {
                                    i11 = i12;
                                    f9 = f10;
                                }
                            }
                        }
                    }
                    if (i11 > -1) {
                        C7407b c7407b2 = this.f32096h[i11];
                        c7407b2.f32072a.f32127q = -1;
                        c7407b2.m34872x(c7414iMo34852b);
                        C7414i c7414i = c7407b2.f32072a;
                        c7414i.f32127q = i11;
                        c7414i.m34925o(this, c7407b2);
                    }
                } else {
                    z9 = true;
                }
            }
            return i9;
        }
        return i9;
    }

    /* JADX INFO: renamed from: D */
    private void m34876D() {
        int i8 = 0;
        if (f32086w) {
            while (i8 < this.f32101m) {
                C7407b c7407b = this.f32096h[i8];
                if (c7407b != null) {
                    this.f32103o.f32078a.mo34906a(c7407b);
                }
                this.f32096h[i8] = null;
                i8++;
            }
            return;
        }
        while (i8 < this.f32101m) {
            C7407b c7407b2 = this.f32096h[i8];
            if (c7407b2 != null) {
                this.f32103o.f32079b.mo34906a(c7407b2);
            }
            this.f32096h[i8] = null;
            i8++;
        }
    }

    /* JADX INFO: renamed from: a */
    private C7414i m34877a(C7414i.a aVar, String str) {
        C7414i c7414i = (C7414i) this.f32103o.f32080c.mo34907b();
        if (c7414i == null) {
            c7414i = new C7414i(aVar, str);
            c7414i.m34924n(aVar, str);
        } else {
            c7414i.m34922k();
            c7414i.m34924n(aVar, str);
        }
        int i8 = this.f32105q;
        int i9 = this.f32089a;
        if (i8 >= i9) {
            int i10 = i9 * 2;
            this.f32089a = i10;
            this.f32104p = (C7414i[]) Arrays.copyOf(this.f32104p, i10);
        }
        C7414i[] c7414iArr = this.f32104p;
        int i11 = this.f32105q;
        this.f32105q = i11 + 1;
        c7414iArr[i11] = c7414i;
        return c7414i;
    }

    /* JADX INFO: renamed from: l */
    private void m34878l(C7407b c7407b) {
        int i8;
        if (f32084u && c7407b.f32077f) {
            c7407b.f32072a.m34923m(this, c7407b.f32073b);
        } else {
            C7407b[] c7407bArr = this.f32096h;
            int i9 = this.f32101m;
            c7407bArr[i9] = c7407b;
            C7414i c7414i = c7407b.f32072a;
            c7414i.f32127q = i9;
            this.f32101m = i9 + 1;
            c7414i.m34925o(this, c7407b);
        }
        if (f32084u && this.f32090b) {
            int i10 = 0;
            while (i10 < this.f32101m) {
                if (this.f32096h[i10] == null) {
                    System.out.println("WTF");
                }
                C7407b c7407b2 = this.f32096h[i10];
                if (c7407b2 != null && c7407b2.f32077f) {
                    c7407b2.f32072a.m34923m(this, c7407b2.f32073b);
                    if (f32086w) {
                        this.f32103o.f32078a.mo34906a(c7407b2);
                    } else {
                        this.f32103o.f32079b.mo34906a(c7407b2);
                    }
                    this.f32096h[i10] = null;
                    int i11 = i10 + 1;
                    int i12 = i11;
                    while (true) {
                        i8 = this.f32101m;
                        if (i11 >= i8) {
                            break;
                        }
                        C7407b[] c7407bArr2 = this.f32096h;
                        int i13 = i11 - 1;
                        C7407b c7407b3 = c7407bArr2[i11];
                        c7407bArr2[i13] = c7407b3;
                        C7414i c7414i2 = c7407b3.f32072a;
                        if (c7414i2.f32127q == i11) {
                            c7414i2.f32127q = i13;
                        }
                        i12 = i11;
                        i11++;
                    }
                    if (i12 < i8) {
                        this.f32096h[i12] = null;
                    }
                    this.f32101m = i8 - 1;
                    i10--;
                }
                i10++;
            }
            this.f32090b = false;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m34879n() {
        for (int i8 = 0; i8 < this.f32101m; i8++) {
            C7407b c7407b = this.f32096h[i8];
            c7407b.f32072a.f32129s = c7407b.f32073b;
        }
    }

    /* JADX INFO: renamed from: s */
    public static C7407b m34880s(C7409d c7409d, C7414i c7414i, C7414i c7414i2, float f9) {
        return c7409d.m34901r().m34860j(c7414i, c7414i2, f9);
    }

    /* JADX INFO: renamed from: u */
    private int m34881u(a aVar) {
        float f9;
        for (int i8 = 0; i8 < this.f32101m; i8++) {
            C7407b c7407b = this.f32096h[i8];
            if (c7407b.f32072a.f32133w != C7414i.a.UNRESTRICTED) {
                float f10 = 0.0f;
                if (c7407b.f32073b < 0.0f) {
                    boolean z8 = false;
                    int i9 = 0;
                    while (!z8) {
                        i9++;
                        float f11 = Float.MAX_VALUE;
                        int i10 = 0;
                        int i11 = -1;
                        int i12 = -1;
                        int i13 = 0;
                        while (true) {
                            if (i10 >= this.f32101m) {
                                break;
                            }
                            C7407b c7407b2 = this.f32096h[i10];
                            if (c7407b2.f32072a.f32133w == C7414i.a.UNRESTRICTED || c7407b2.f32077f || c7407b2.f32073b >= f10) {
                                f9 = f10;
                            } else if (f32085v) {
                                int iMo34835b = c7407b2.f32076e.mo34835b();
                                int i14 = 0;
                                while (i14 < iMo34835b) {
                                    C7414i c7414iMo34837d = c7407b2.f32076e.mo34837d(i14);
                                    float fMo34842i = c7407b2.f32076e.mo34842i(c7414iMo34837d);
                                    if (fMo34842i > f10) {
                                        for (int i15 = 0; i15 < 9; i15++) {
                                            float f12 = c7414iMo34837d.f32131u[i15] / fMo34842i;
                                            if ((f12 < f11 && i15 == i13) || i15 > i13) {
                                                i13 = i15;
                                                i12 = c7414iMo34837d.f32126p;
                                                i11 = i10;
                                                f11 = f12;
                                            }
                                        }
                                    }
                                    i14++;
                                    f10 = f10;
                                }
                                f9 = f10;
                            } else {
                                f9 = f10;
                                for (int i16 = 1; i16 < this.f32100l; i16++) {
                                    C7414i c7414i = this.f32103o.f32081d[i16];
                                    float fMo34842i2 = c7407b2.f32076e.mo34842i(c7414i);
                                    if (fMo34842i2 > f9) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f13 = c7414i.f32131u[i17] / fMo34842i2;
                                            if ((f13 < f11 && i17 == i13) || i17 > i13) {
                                                i13 = i17;
                                                i11 = i10;
                                                i12 = i16;
                                                f11 = f13;
                                            }
                                        }
                                    }
                                }
                            }
                            i10++;
                            f10 = f9;
                        }
                        float f14 = f10;
                        if (i11 != -1) {
                            C7407b c7407b3 = this.f32096h[i11];
                            c7407b3.f32072a.f32127q = -1;
                            c7407b3.m34872x(this.f32103o.f32081d[i12]);
                            C7414i c7414i2 = c7407b3.f32072a;
                            c7414i2.f32127q = i11;
                            c7414i2.m34925o(this, c7407b3);
                        } else {
                            z8 = true;
                        }
                        if (i9 > this.f32100l / 2) {
                            z8 = true;
                        }
                        f10 = f14;
                    }
                    return i9;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC7410e m34882x() {
        return null;
    }

    /* JADX INFO: renamed from: z */
    private void m34883z() {
        int i8 = this.f32094f * 2;
        this.f32094f = i8;
        this.f32096h = (C7407b[]) Arrays.copyOf(this.f32096h, i8);
        C7408c c7408c = this.f32103o;
        c7408c.f32081d = (C7414i[]) Arrays.copyOf(c7408c.f32081d, this.f32094f);
        int i9 = this.f32094f;
        this.f32099k = new boolean[i9];
        this.f32095g = i9;
        this.f32102n = i9;
    }

    /* JADX INFO: renamed from: A */
    public void m34884A() {
        if (this.f32093e.isEmpty()) {
            m34879n();
            return;
        }
        if (!this.f32097i && !this.f32098j) {
            m34885B(this.f32093e);
            return;
        }
        for (int i8 = 0; i8 < this.f32101m; i8++) {
            if (!this.f32096h[i8].f32077f) {
                m34885B(this.f32093e);
                return;
            }
        }
        m34879n();
    }

    /* JADX INFO: renamed from: B */
    void m34885B(a aVar) {
        m34881u(aVar);
        m34875C(aVar, false);
        m34879n();
    }

    /* JADX INFO: renamed from: E */
    public void m34886E() {
        C7408c c7408c;
        int i8 = 0;
        while (true) {
            c7408c = this.f32103o;
            C7414i[] c7414iArr = c7408c.f32081d;
            if (i8 >= c7414iArr.length) {
                break;
            }
            C7414i c7414i = c7414iArr[i8];
            if (c7414i != null) {
                c7414i.m34922k();
            }
            i8++;
        }
        c7408c.f32080c.mo34908c(this.f32104p, this.f32105q);
        this.f32105q = 0;
        Arrays.fill(this.f32103o.f32081d, (Object) null);
        HashMap map = this.f32092d;
        if (map != null) {
            map.clear();
        }
        this.f32091c = 0;
        this.f32093e.clear();
        this.f32100l = 1;
        for (int i9 = 0; i9 < this.f32101m; i9++) {
            C7407b c7407b = this.f32096h[i9];
            if (c7407b != null) {
                c7407b.f32074c = false;
            }
        }
        m34876D();
        this.f32101m = 0;
        if (f32086w) {
            this.f32106r = new b(this.f32103o);
        } else {
            this.f32106r = new C7407b(this.f32103o);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m34887b(C7741e c7741e, C7741e c7741e2, float f9, int i8) {
        C7740d.a aVar = C7740d.a.LEFT;
        C7414i c7414iM34900q = m34900q(c7741e.mo35761o(aVar));
        C7740d.a aVar2 = C7740d.a.TOP;
        C7414i c7414iM34900q2 = m34900q(c7741e.mo35761o(aVar2));
        C7740d.a aVar3 = C7740d.a.RIGHT;
        C7414i c7414iM34900q3 = m34900q(c7741e.mo35761o(aVar3));
        C7740d.a aVar4 = C7740d.a.BOTTOM;
        C7414i c7414iM34900q4 = m34900q(c7741e.mo35761o(aVar4));
        C7414i c7414iM34900q5 = m34900q(c7741e2.mo35761o(aVar));
        C7414i c7414iM34900q6 = m34900q(c7741e2.mo35761o(aVar2));
        C7414i c7414iM34900q7 = m34900q(c7741e2.mo35761o(aVar3));
        C7414i c7414iM34900q8 = m34900q(c7741e2.mo35761o(aVar4));
        C7407b c7407bM34901r = m34901r();
        double d9 = f9;
        double d10 = i8;
        c7407bM34901r.m34867q(c7414iM34900q2, c7414iM34900q4, c7414iM34900q6, c7414iM34900q8, (float) (Math.sin(d9) * d10));
        m34889d(c7407bM34901r);
        C7407b c7407bM34901r2 = m34901r();
        c7407bM34901r2.m34867q(c7414iM34900q, c7414iM34900q3, c7414iM34900q5, c7414iM34900q7, (float) (Math.cos(d9) * d10));
        m34889d(c7407bM34901r2);
    }

    /* JADX INFO: renamed from: c */
    public void m34888c(C7414i c7414i, C7414i c7414i2, int i8, float f9, C7414i c7414i3, C7414i c7414i4, int i9, int i10) {
        C7407b c7407bM34901r = m34901r();
        c7407bM34901r.m34858h(c7414i, c7414i2, i8, f9, c7414i3, c7414i4, i9);
        if (i10 != 8) {
            c7407bM34901r.m34854d(this, i10);
        }
        m34889d(c7407bM34901r);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    /* JADX INFO: renamed from: d */
    public void m34889d(C7407b c7407b) {
        C7414i c7414iM34871v;
        if (c7407b == null) {
            return;
        }
        boolean z8 = true;
        if (this.f32101m + 1 >= this.f32102n || this.f32100l + 1 >= this.f32095g) {
            m34883z();
        }
        boolean z9 = false;
        if (!c7407b.f32077f) {
            c7407b.m34850D(this);
            if (c7407b.isEmpty()) {
                return;
            }
            c7407b.m34868r();
            if (c7407b.m34856f(this)) {
                C7414i c7414iM34899p = m34899p();
                c7407b.f32072a = c7414iM34899p;
                int i8 = this.f32101m;
                m34878l(c7407b);
                if (this.f32101m == i8 + 1) {
                    this.f32106r.mo34851a(c7407b);
                    m34875C(this.f32106r, true);
                    if (c7414iM34899p.f32127q == -1) {
                        if (c7407b.f32072a == c7414iM34899p && (c7414iM34871v = c7407b.m34871v(c7414iM34899p)) != null) {
                            c7407b.m34872x(c7414iM34871v);
                        }
                        if (!c7407b.f32077f) {
                            c7407b.f32072a.m34925o(this, c7407b);
                        }
                        if (f32086w) {
                            this.f32103o.f32078a.mo34906a(c7407b);
                        } else {
                            this.f32103o.f32079b.mo34906a(c7407b);
                        }
                        this.f32101m--;
                    }
                } else {
                    z8 = false;
                }
            } else {
                z8 = false;
            }
            if (!c7407b.m34869s()) {
                return;
            } else {
                z9 = z8;
            }
        }
        if (z9) {
            return;
        }
        m34878l(c7407b);
    }

    /* JADX INFO: renamed from: e */
    public C7407b m34890e(C7414i c7414i, C7414i c7414i2, int i8, int i9) {
        if (f32083t && i9 == 8 && c7414i2.f32130t && c7414i.f32127q == -1) {
            c7414i.m34923m(this, c7414i2.f32129s + i8);
            return null;
        }
        C7407b c7407bM34901r = m34901r();
        c7407bM34901r.m34864n(c7414i, c7414i2, i8);
        if (i9 != 8) {
            c7407bM34901r.m34854d(this, i9);
        }
        m34889d(c7407bM34901r);
        return c7407bM34901r;
    }

    /* JADX INFO: renamed from: f */
    public void m34891f(C7414i c7414i, int i8) {
        if (f32083t && c7414i.f32127q == -1) {
            float f9 = i8;
            c7414i.m34923m(this, f9);
            for (int i9 = 0; i9 < this.f32091c + 1; i9++) {
                C7414i c7414i2 = this.f32103o.f32081d[i9];
                if (c7414i2 != null && c7414i2.f32120A && c7414i2.f32121B == c7414i.f32126p) {
                    c7414i2.m34923m(this, c7414i2.f32122C + f9);
                }
            }
            return;
        }
        int i10 = c7414i.f32127q;
        if (i10 == -1) {
            C7407b c7407bM34901r = m34901r();
            c7407bM34901r.m34859i(c7414i, i8);
            m34889d(c7407bM34901r);
            return;
        }
        C7407b c7407b = this.f32096h[i10];
        if (c7407b.f32077f) {
            c7407b.f32073b = i8;
            return;
        }
        if (c7407b.f32076e.mo34835b() == 0) {
            c7407b.f32077f = true;
            c7407b.f32073b = i8;
        } else {
            C7407b c7407bM34901r2 = m34901r();
            c7407bM34901r2.m34863m(c7414i, i8);
            m34889d(c7407bM34901r2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m34892g(C7414i c7414i, C7414i c7414i2, int i8, boolean z8) {
        C7407b c7407bM34901r = m34901r();
        C7414i c7414iM34902t = m34902t();
        c7414iM34902t.f32128r = 0;
        c7407bM34901r.m34865o(c7414i, c7414i2, c7414iM34902t, i8);
        m34889d(c7407bM34901r);
    }

    /* JADX INFO: renamed from: h */
    public void m34893h(C7414i c7414i, C7414i c7414i2, int i8, int i9) {
        C7407b c7407bM34901r = m34901r();
        C7414i c7414iM34902t = m34902t();
        c7414iM34902t.f32128r = 0;
        c7407bM34901r.m34865o(c7414i, c7414i2, c7414iM34902t, i8);
        if (i9 != 8) {
            m34897m(c7407bM34901r, (int) (c7407bM34901r.f32076e.mo34842i(c7414iM34902t) * (-1.0f)), i9);
        }
        m34889d(c7407bM34901r);
    }

    /* JADX INFO: renamed from: i */
    public void m34894i(C7414i c7414i, C7414i c7414i2, int i8, boolean z8) {
        C7407b c7407bM34901r = m34901r();
        C7414i c7414iM34902t = m34902t();
        c7414iM34902t.f32128r = 0;
        c7407bM34901r.m34866p(c7414i, c7414i2, c7414iM34902t, i8);
        m34889d(c7407bM34901r);
    }

    /* JADX INFO: renamed from: j */
    public void m34895j(C7414i c7414i, C7414i c7414i2, int i8, int i9) {
        C7407b c7407bM34901r = m34901r();
        C7414i c7414iM34902t = m34902t();
        c7414iM34902t.f32128r = 0;
        c7407bM34901r.m34866p(c7414i, c7414i2, c7414iM34902t, i8);
        if (i9 != 8) {
            m34897m(c7407bM34901r, (int) (c7407bM34901r.f32076e.mo34842i(c7414iM34902t) * (-1.0f)), i9);
        }
        m34889d(c7407bM34901r);
    }

    /* JADX INFO: renamed from: k */
    public void m34896k(C7414i c7414i, C7414i c7414i2, C7414i c7414i3, C7414i c7414i4, float f9, int i8) {
        C7407b c7407bM34901r = m34901r();
        c7407bM34901r.m34861k(c7414i, c7414i2, c7414i3, c7414i4, f9);
        if (i8 != 8) {
            c7407bM34901r.m34854d(this, i8);
        }
        m34889d(c7407bM34901r);
    }

    /* JADX INFO: renamed from: m */
    void m34897m(C7407b c7407b, int i8, int i9) {
        c7407b.m34855e(m34898o(i9, null), i8);
    }

    /* JADX INFO: renamed from: o */
    public C7414i m34898o(int i8, String str) {
        if (this.f32100l + 1 >= this.f32095g) {
            m34883z();
        }
        C7414i c7414iM34877a = m34877a(C7414i.a.ERROR, str);
        int i9 = this.f32091c + 1;
        this.f32091c = i9;
        this.f32100l++;
        c7414iM34877a.f32126p = i9;
        c7414iM34877a.f32128r = i8;
        this.f32103o.f32081d[i9] = c7414iM34877a;
        this.f32093e.mo34853c(c7414iM34877a);
        return c7414iM34877a;
    }

    /* JADX INFO: renamed from: p */
    public C7414i m34899p() {
        if (this.f32100l + 1 >= this.f32095g) {
            m34883z();
        }
        C7414i c7414iM34877a = m34877a(C7414i.a.SLACK, null);
        int i8 = this.f32091c + 1;
        this.f32091c = i8;
        this.f32100l++;
        c7414iM34877a.f32126p = i8;
        this.f32103o.f32081d[i8] = c7414iM34877a;
        return c7414iM34877a;
    }

    /* JADX INFO: renamed from: q */
    public C7414i m34900q(Object obj) {
        C7414i c7414iM35656i = null;
        if (obj == null) {
            return null;
        }
        if (this.f32100l + 1 >= this.f32095g) {
            m34883z();
        }
        if (obj instanceof C7740d) {
            C7740d c7740d = (C7740d) obj;
            c7414iM35656i = c7740d.m35656i();
            if (c7414iM35656i == null) {
                c7740d.m35666s(this.f32103o);
                c7414iM35656i = c7740d.m35656i();
            }
            int i8 = c7414iM35656i.f32126p;
            if (i8 != -1 && i8 <= this.f32091c && this.f32103o.f32081d[i8] != null) {
                return c7414iM35656i;
            }
            if (i8 != -1) {
                c7414iM35656i.m34922k();
            }
            int i9 = this.f32091c + 1;
            this.f32091c = i9;
            this.f32100l++;
            c7414iM35656i.f32126p = i9;
            c7414iM35656i.f32133w = C7414i.a.UNRESTRICTED;
            this.f32103o.f32081d[i9] = c7414iM35656i;
        }
        return c7414iM35656i;
    }

    /* JADX INFO: renamed from: r */
    public C7407b m34901r() {
        C7407b c7407b;
        if (f32086w) {
            c7407b = (C7407b) this.f32103o.f32078a.mo34907b();
            if (c7407b == null) {
                c7407b = new b(this.f32103o);
                f32088y++;
            } else {
                c7407b.m34873y();
            }
        } else {
            c7407b = (C7407b) this.f32103o.f32079b.mo34907b();
            if (c7407b == null) {
                c7407b = new C7407b(this.f32103o);
                f32087x++;
            } else {
                c7407b.m34873y();
            }
        }
        C7414i.m34918i();
        return c7407b;
    }

    /* JADX INFO: renamed from: t */
    public C7414i m34902t() {
        if (this.f32100l + 1 >= this.f32095g) {
            m34883z();
        }
        C7414i c7414iM34877a = m34877a(C7414i.a.SLACK, null);
        int i8 = this.f32091c + 1;
        this.f32091c = i8;
        this.f32100l++;
        c7414iM34877a.f32126p = i8;
        this.f32103o.f32081d[i8] = c7414iM34877a;
        return c7414iM34877a;
    }

    /* JADX INFO: renamed from: w */
    public C7408c m34904w() {
        return this.f32103o;
    }

    /* JADX INFO: renamed from: y */
    public int m34905y(Object obj) {
        C7414i c7414iM35656i = ((C7740d) obj).m35656i();
        if (c7414iM35656i != null) {
            return (int) (c7414iM35656i.f32129s + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: v */
    public void m34903v(AbstractC7410e abstractC7410e) {
    }
}
