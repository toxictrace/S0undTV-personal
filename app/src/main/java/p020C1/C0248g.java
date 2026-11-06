package p020C1;

import android.text.Layout;

/* JADX INFO: renamed from: C1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0248g {

    /* JADX INFO: renamed from: a */
    private String f947a;

    /* JADX INFO: renamed from: b */
    private int f948b;

    /* JADX INFO: renamed from: c */
    private boolean f949c;

    /* JADX INFO: renamed from: d */
    private int f950d;

    /* JADX INFO: renamed from: e */
    private boolean f951e;

    /* JADX INFO: renamed from: k */
    private float f957k;

    /* JADX INFO: renamed from: l */
    private String f958l;

    /* JADX INFO: renamed from: o */
    private Layout.Alignment f961o;

    /* JADX INFO: renamed from: p */
    private Layout.Alignment f962p;

    /* JADX INFO: renamed from: r */
    private C0243b f964r;

    /* JADX INFO: renamed from: t */
    private String f966t;

    /* JADX INFO: renamed from: u */
    private String f967u;

    /* JADX INFO: renamed from: v */
    private String f968v;

    /* JADX INFO: renamed from: f */
    private int f952f = -1;

    /* JADX INFO: renamed from: g */
    private int f953g = -1;

    /* JADX INFO: renamed from: h */
    private int f954h = -1;

    /* JADX INFO: renamed from: i */
    private int f955i = -1;

    /* JADX INFO: renamed from: j */
    private int f956j = -1;

    /* JADX INFO: renamed from: m */
    private int f959m = -1;

    /* JADX INFO: renamed from: n */
    private int f960n = -1;

    /* JADX INFO: renamed from: q */
    private int f963q = -1;

    /* JADX INFO: renamed from: s */
    private float f965s = Float.MAX_VALUE;

    /* JADX INFO: renamed from: u */
    private C0248g m1016u(C0248g c0248g, boolean z8) {
        int i8;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (c0248g != null) {
            if (!this.f949c && c0248g.f949c) {
                m1018B(c0248g.f948b);
            }
            if (this.f954h == -1) {
                this.f954h = c0248g.f954h;
            }
            if (this.f955i == -1) {
                this.f955i = c0248g.f955i;
            }
            if (this.f947a == null && (str = c0248g.f947a) != null) {
                this.f947a = str;
            }
            if (this.f952f == -1) {
                this.f952f = c0248g.f952f;
            }
            if (this.f953g == -1) {
                this.f953g = c0248g.f953g;
            }
            if (this.f960n == -1) {
                this.f960n = c0248g.f960n;
            }
            if (this.f961o == null && (alignment2 = c0248g.f961o) != null) {
                this.f961o = alignment2;
            }
            if (this.f962p == null && (alignment = c0248g.f962p) != null) {
                this.f962p = alignment;
            }
            if (this.f963q == -1) {
                this.f963q = c0248g.f963q;
            }
            if (this.f956j == -1) {
                this.f956j = c0248g.f956j;
                this.f957k = c0248g.f957k;
            }
            if (this.f964r == null) {
                this.f964r = c0248g.f964r;
            }
            if (this.f965s == Float.MAX_VALUE) {
                this.f965s = c0248g.f965s;
            }
            if (this.f966t == null) {
                this.f966t = c0248g.f966t;
            }
            if (this.f967u == null) {
                this.f967u = c0248g.f967u;
            }
            if (this.f968v == null) {
                this.f968v = c0248g.f968v;
            }
            if (z8 && !this.f951e && c0248g.f951e) {
                m1056x(c0248g.f950d);
            }
            if (z8 && this.f959m == -1 && (i8 = c0248g.f959m) != -1) {
                this.f959m = i8;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: A */
    public C0248g m1017A(String str) {
        this.f967u = str;
        return this;
    }

    /* JADX INFO: renamed from: B */
    public C0248g m1018B(int i8) {
        this.f948b = i8;
        this.f949c = true;
        return this;
    }

    /* JADX INFO: renamed from: C */
    public C0248g m1019C(String str) {
        this.f947a = str;
        return this;
    }

    /* JADX INFO: renamed from: D */
    public C0248g m1020D(float f9) {
        this.f957k = f9;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public C0248g m1021E(int i8) {
        this.f956j = i8;
        return this;
    }

    /* JADX INFO: renamed from: F */
    public C0248g m1022F(String str) {
        this.f958l = str;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public C0248g m1023G(boolean z8) {
        this.f955i = z8 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: H */
    public C0248g m1024H(boolean z8) {
        this.f952f = z8 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public C0248g m1025I(Layout.Alignment alignment) {
        this.f962p = alignment;
        return this;
    }

    /* JADX INFO: renamed from: J */
    public C0248g m1026J(String str) {
        this.f966t = str;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public C0248g m1027K(int i8) {
        this.f960n = i8;
        return this;
    }

    /* JADX INFO: renamed from: L */
    public C0248g m1028L(int i8) {
        this.f959m = i8;
        return this;
    }

    /* JADX INFO: renamed from: M */
    public C0248g m1029M(float f9) {
        this.f965s = f9;
        return this;
    }

    /* JADX INFO: renamed from: N */
    public C0248g m1030N(Layout.Alignment alignment) {
        this.f961o = alignment;
        return this;
    }

    /* JADX INFO: renamed from: O */
    public C0248g m1031O(boolean z8) {
        this.f963q = z8 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: P */
    public C0248g m1032P(C0243b c0243b) {
        this.f964r = c0243b;
        return this;
    }

    /* JADX INFO: renamed from: Q */
    public C0248g m1033Q(boolean z8) {
        this.f953g = z8 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C0248g m1034a(C0248g c0248g) {
        return m1016u(c0248g, true);
    }

    /* JADX INFO: renamed from: b */
    public int m1035b() {
        if (this.f951e) {
            return this.f950d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* JADX INFO: renamed from: c */
    public String m1036c() {
        return this.f968v;
    }

    /* JADX INFO: renamed from: d */
    public String m1037d() {
        return this.f967u;
    }

    /* JADX INFO: renamed from: e */
    public int m1038e() {
        if (this.f949c) {
            return this.f948b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* JADX INFO: renamed from: f */
    public String m1039f() {
        return this.f947a;
    }

    /* JADX INFO: renamed from: g */
    public float m1040g() {
        return this.f957k;
    }

    /* JADX INFO: renamed from: h */
    public int m1041h() {
        return this.f956j;
    }

    /* JADX INFO: renamed from: i */
    public String m1042i() {
        return this.f958l;
    }

    /* JADX INFO: renamed from: j */
    public Layout.Alignment m1043j() {
        return this.f962p;
    }

    /* JADX INFO: renamed from: k */
    public String m1044k() {
        return this.f966t;
    }

    /* JADX INFO: renamed from: l */
    public int m1045l() {
        return this.f960n;
    }

    /* JADX INFO: renamed from: m */
    public int m1046m() {
        return this.f959m;
    }

    /* JADX INFO: renamed from: n */
    public float m1047n() {
        return this.f965s;
    }

    /* JADX INFO: renamed from: o */
    public int m1048o() {
        int i8 = this.f954h;
        if (i8 == -1 && this.f955i == -1) {
            return -1;
        }
        return (i8 == 1 ? 1 : 0) | (this.f955i == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: p */
    public Layout.Alignment m1049p() {
        return this.f961o;
    }

    /* JADX INFO: renamed from: q */
    public boolean m1050q() {
        return this.f963q == 1;
    }

    /* JADX INFO: renamed from: r */
    public C0243b m1051r() {
        return this.f964r;
    }

    /* JADX INFO: renamed from: s */
    public boolean m1052s() {
        return this.f951e;
    }

    /* JADX INFO: renamed from: t */
    public boolean m1053t() {
        return this.f949c;
    }

    /* JADX INFO: renamed from: v */
    public boolean m1054v() {
        return this.f952f == 1;
    }

    /* JADX INFO: renamed from: w */
    public boolean m1055w() {
        return this.f953g == 1;
    }

    /* JADX INFO: renamed from: x */
    public C0248g m1056x(int i8) {
        this.f950d = i8;
        this.f951e = true;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public C0248g m1057y(boolean z8) {
        this.f954h = z8 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public C0248g m1058z(String str) {
        this.f968v = str;
        return this;
    }
}
