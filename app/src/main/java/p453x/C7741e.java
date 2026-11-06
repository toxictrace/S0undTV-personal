package p453x;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.joda.time.DateTimeConstants;
import p426u.C7408c;
import p426u.C7409d;
import p426u.C7414i;
import p444w.C7656a;
import p462y.AbstractC7842p;
import p462y.C7829c;
import p462y.C7832f;
import p462y.C7838l;
import p462y.C7840n;

/* JADX INFO: renamed from: x.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7741e {

    /* JADX INFO: renamed from: K0 */
    public static float f33355K0 = 0.5f;

    /* JADX INFO: renamed from: A0 */
    int f33357A0;

    /* JADX INFO: renamed from: B0 */
    boolean f33359B0;

    /* JADX INFO: renamed from: C0 */
    boolean f33361C0;

    /* JADX INFO: renamed from: D0 */
    public float[] f33363D0;

    /* JADX INFO: renamed from: E0 */
    protected C7741e[] f33365E0;

    /* JADX INFO: renamed from: F0 */
    protected C7741e[] f33367F0;

    /* JADX INFO: renamed from: G0 */
    C7741e f33369G0;

    /* JADX INFO: renamed from: H0 */
    C7741e f33371H0;

    /* JADX INFO: renamed from: I0 */
    public int f33373I0;

    /* JADX INFO: renamed from: J0 */
    public int f33375J0;

    /* JADX INFO: renamed from: K */
    private boolean f33376K;

    /* JADX INFO: renamed from: V */
    public C7740d f33387V;

    /* JADX INFO: renamed from: W */
    public C7740d[] f33388W;

    /* JADX INFO: renamed from: X */
    protected ArrayList f33389X;

    /* JADX INFO: renamed from: Y */
    private boolean[] f33390Y;

    /* JADX INFO: renamed from: Z */
    public b[] f33391Z;

    /* JADX INFO: renamed from: a0 */
    public C7741e f33393a0;

    /* JADX INFO: renamed from: b0 */
    int f33395b0;

    /* JADX INFO: renamed from: c */
    public C7829c f33396c;

    /* JADX INFO: renamed from: c0 */
    int f33397c0;

    /* JADX INFO: renamed from: d */
    public C7829c f33398d;

    /* JADX INFO: renamed from: d0 */
    public float f33399d0;

    /* JADX INFO: renamed from: e0 */
    protected int f33401e0;

    /* JADX INFO: renamed from: f0 */
    protected int f33403f0;

    /* JADX INFO: renamed from: g0 */
    protected int f33405g0;

    /* JADX INFO: renamed from: h0 */
    int f33407h0;

    /* JADX INFO: renamed from: i0 */
    int f33409i0;

    /* JADX INFO: renamed from: j0 */
    protected int f33411j0;

    /* JADX INFO: renamed from: k0 */
    protected int f33413k0;

    /* JADX INFO: renamed from: l0 */
    int f33415l0;

    /* JADX INFO: renamed from: m0 */
    protected int f33417m0;

    /* JADX INFO: renamed from: n0 */
    protected int f33419n0;

    /* JADX INFO: renamed from: o */
    public String f33420o;

    /* JADX INFO: renamed from: o0 */
    float f33421o0;

    /* JADX INFO: renamed from: p0 */
    float f33423p0;

    /* JADX INFO: renamed from: q0 */
    private Object f33425q0;

    /* JADX INFO: renamed from: r0 */
    private int f33427r0;

    /* JADX INFO: renamed from: s0 */
    private int f33429s0;

    /* JADX INFO: renamed from: t0 */
    private boolean f33431t0;

    /* JADX INFO: renamed from: u0 */
    private String f33433u0;

    /* JADX INFO: renamed from: v0 */
    private String f33435v0;

    /* JADX INFO: renamed from: w0 */
    boolean f33437w0;

    /* JADX INFO: renamed from: x0 */
    boolean f33439x0;

    /* JADX INFO: renamed from: y0 */
    boolean f33441y0;

    /* JADX INFO: renamed from: z0 */
    int f33443z0;

    /* JADX INFO: renamed from: a */
    public boolean f33392a = false;

    /* JADX INFO: renamed from: b */
    public AbstractC7842p[] f33394b = new AbstractC7842p[2];

    /* JADX INFO: renamed from: e */
    public C7838l f33400e = null;

    /* JADX INFO: renamed from: f */
    public C7840n f33402f = null;

    /* JADX INFO: renamed from: g */
    public boolean[] f33404g = {true, true};

    /* JADX INFO: renamed from: h */
    boolean f33406h = false;

    /* JADX INFO: renamed from: i */
    private boolean f33408i = true;

    /* JADX INFO: renamed from: j */
    private boolean f33410j = false;

    /* JADX INFO: renamed from: k */
    private boolean f33412k = true;

    /* JADX INFO: renamed from: l */
    private int f33414l = -1;

    /* JADX INFO: renamed from: m */
    private int f33416m = -1;

    /* JADX INFO: renamed from: n */
    public C7656a f33418n = new C7656a(this);

    /* JADX INFO: renamed from: p */
    private boolean f33422p = false;

    /* JADX INFO: renamed from: q */
    private boolean f33424q = false;

    /* JADX INFO: renamed from: r */
    private boolean f33426r = false;

    /* JADX INFO: renamed from: s */
    private boolean f33428s = false;

    /* JADX INFO: renamed from: t */
    public int f33430t = -1;

    /* JADX INFO: renamed from: u */
    public int f33432u = -1;

    /* JADX INFO: renamed from: v */
    private int f33434v = 0;

    /* JADX INFO: renamed from: w */
    public int f33436w = 0;

    /* JADX INFO: renamed from: x */
    public int f33438x = 0;

    /* JADX INFO: renamed from: y */
    public int[] f33440y = new int[2];

    /* JADX INFO: renamed from: z */
    public int f33442z = 0;

    /* JADX INFO: renamed from: A */
    public int f33356A = 0;

    /* JADX INFO: renamed from: B */
    public float f33358B = 1.0f;

    /* JADX INFO: renamed from: C */
    public int f33360C = 0;

    /* JADX INFO: renamed from: D */
    public int f33362D = 0;

    /* JADX INFO: renamed from: E */
    public float f33364E = 1.0f;

    /* JADX INFO: renamed from: F */
    int f33366F = -1;

    /* JADX INFO: renamed from: G */
    float f33368G = 1.0f;

    /* JADX INFO: renamed from: H */
    private int[] f33370H = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: I */
    public float f33372I = Float.NaN;

    /* JADX INFO: renamed from: J */
    private boolean f33374J = false;

    /* JADX INFO: renamed from: L */
    private boolean f33377L = false;

    /* JADX INFO: renamed from: M */
    private int f33378M = 0;

    /* JADX INFO: renamed from: N */
    private int f33379N = 0;

    /* JADX INFO: renamed from: O */
    public C7740d f33380O = new C7740d(this, C7740d.a.LEFT);

    /* JADX INFO: renamed from: P */
    public C7740d f33381P = new C7740d(this, C7740d.a.TOP);

    /* JADX INFO: renamed from: Q */
    public C7740d f33382Q = new C7740d(this, C7740d.a.RIGHT);

    /* JADX INFO: renamed from: R */
    public C7740d f33383R = new C7740d(this, C7740d.a.BOTTOM);

    /* JADX INFO: renamed from: S */
    public C7740d f33384S = new C7740d(this, C7740d.a.BASELINE);

    /* JADX INFO: renamed from: T */
    C7740d f33385T = new C7740d(this, C7740d.a.CENTER_X);

    /* JADX INFO: renamed from: U */
    C7740d f33386U = new C7740d(this, C7740d.a.CENTER_Y);

    /* JADX INFO: renamed from: x.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33444a;

        static {
            int[] iArr = new int[C7740d.a.values().length];
            f33444a = iArr;
            try {
                iArr[C7740d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33444a[C7740d.a.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33444a[C7740d.a.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33444a[C7740d.a.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33444a[C7740d.a.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33444a[C7740d.a.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33444a[C7740d.a.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33444a[C7740d.a.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f33444a[C7740d.a.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: x.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public C7741e() {
        C7740d c7740d = new C7740d(this, C7740d.a.CENTER);
        this.f33387V = c7740d;
        this.f33388W = new C7740d[]{this.f33380O, this.f33382Q, this.f33381P, this.f33383R, this.f33384S, c7740d};
        this.f33389X = new ArrayList();
        this.f33390Y = new boolean[2];
        b bVar = b.FIXED;
        this.f33391Z = new b[]{bVar, bVar};
        this.f33393a0 = null;
        this.f33395b0 = 0;
        this.f33397c0 = 0;
        this.f33399d0 = 0.0f;
        this.f33401e0 = -1;
        this.f33403f0 = 0;
        this.f33405g0 = 0;
        this.f33407h0 = 0;
        this.f33409i0 = 0;
        this.f33411j0 = 0;
        this.f33413k0 = 0;
        this.f33415l0 = 0;
        float f9 = f33355K0;
        this.f33421o0 = f9;
        this.f33423p0 = f9;
        this.f33427r0 = 0;
        this.f33429s0 = 0;
        this.f33431t0 = false;
        this.f33433u0 = null;
        this.f33435v0 = null;
        this.f33441y0 = false;
        this.f33443z0 = 0;
        this.f33357A0 = 0;
        this.f33363D0 = new float[]{-1.0f, -1.0f};
        this.f33365E0 = new C7741e[]{null, null};
        this.f33367F0 = new C7741e[]{null, null};
        this.f33369G0 = null;
        this.f33371H0 = null;
        this.f33373I0 = -1;
        this.f33375J0 = -1;
        m35673d();
    }

    /* JADX INFO: renamed from: A0 */
    private void m35670A0(StringBuilder sb, String str, float f9, int i8) {
        if (f9 == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f9);
        sb.append(",");
        sb.append(i8);
        sb.append("");
        sb.append("],\n");
    }

    /* JADX INFO: renamed from: P */
    private void m35671P(StringBuilder sb, String str, int i8, int i9, int i10, int i11, int i12, int i13, float f9, b bVar, float f10) {
        sb.append(str);
        sb.append(" :  {\n");
        m35678z0(sb, "      behavior", bVar.toString(), b.FIXED.toString());
        m35677y0(sb, "      size", i8, 0);
        m35677y0(sb, "      min", i9, 0);
        m35677y0(sb, "      max", i10, Integer.MAX_VALUE);
        m35677y0(sb, "      matchMin", i12, 0);
        m35677y0(sb, "      matchDef", i13, 0);
        m35676x0(sb, "      matchPercent", f9, 1.0f);
        sb.append("    },\n");
    }

    /* JADX INFO: renamed from: Q */
    private void m35672Q(StringBuilder sb, String str, C7740d c7740d) {
        if (c7740d.f33341f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(c7740d.f33341f);
        sb.append("'");
        if (c7740d.f33343h != Integer.MIN_VALUE || c7740d.f33342g != 0) {
            sb.append(",");
            sb.append(c7740d.f33342g);
            if (c7740d.f33343h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(c7740d.f33343h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    /* JADX INFO: renamed from: d */
    private void m35673d() {
        this.f33389X.add(this.f33380O);
        this.f33389X.add(this.f33381P);
        this.f33389X.add(this.f33382Q);
        this.f33389X.add(this.f33383R);
        this.f33389X.add(this.f33385T);
        this.f33389X.add(this.f33386U);
        this.f33389X.add(this.f33387V);
        this.f33389X.add(this.f33384S);
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m35674f0(int i8) {
        C7740d c7740d;
        C7740d c7740d2;
        int i9 = i8 * 2;
        C7740d[] c7740dArr = this.f33388W;
        C7740d c7740d3 = c7740dArr[i9];
        C7740d c7740d4 = c7740d3.f33341f;
        return (c7740d4 == null || c7740d4.f33341f == c7740d3 || (c7740d2 = (c7740d = c7740dArr[i9 + 1]).f33341f) == null || c7740d2.f33341f != c7740d) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:362:0x0582  */
    /* JADX INFO: renamed from: i */
    private void m35675i(C7409d c7409d, boolean z8, boolean z9, boolean z10, boolean z11, C7414i c7414i, C7414i c7414i2, b bVar, boolean z12, C7740d c7740d, C7740d c7740d2, int i8, int i9, int i10, int i11, float f9, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i12, int i13, int i14, int i15, float f10, boolean z18) {
        boolean z19;
        int iMin;
        int i16;
        C7414i c7414i3;
        boolean z20;
        boolean z21;
        int i17;
        int i18;
        C7414i c7414iM34900q;
        C7414i c7414iM34900q2;
        int i19;
        char c9;
        char c10;
        C7740d c7740d3;
        boolean z22;
        C7414i c7414i4;
        boolean z23;
        boolean z24;
        int i20;
        int i21;
        boolean z25;
        boolean z26;
        C7414i c7414i5;
        C7741e c7741e;
        int i22;
        boolean z27;
        int iMin2;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        C7741e c7741e2;
        int i30;
        C7741e c7741e3;
        c7409d = c7409d;
        C7414i c7414iM34900q3 = c7409d.m34900q(c7740d);
        C7414i c7414iM34900q4 = c7409d.m34900q(c7740d2);
        C7414i c7414iM34900q5 = c7409d.m34900q(c7740d.m35657j());
        C7414i c7414iM34900q6 = c7409d.m34900q(c7740d2.m35657j());
        C7409d.m34882x();
        boolean zM35662o = c7740d.m35662o();
        boolean zM35662o2 = c7740d2.m35662o();
        boolean zM35662o3 = this.f33387V.m35662o();
        int i31 = zM35662o2 ? (zM35662o ? 1 : 0) + 1 : zM35662o ? 1 : 0;
        if (zM35662o3) {
            i31++;
        }
        int i32 = z13 ? 3 : i12;
        C7414i c7414i6 = c7414iM34900q6;
        int iOrdinal = bVar.ordinal();
        boolean z28 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i32 == 4) ? false : true;
        int i33 = this.f33414l;
        if (i33 != -1 && z8) {
            this.f33414l = -1;
            i9 = i33;
            z28 = false;
        }
        int i34 = this.f33416m;
        if (i34 == -1 || z8) {
            i34 = i9;
        } else {
            this.f33416m = -1;
            z28 = false;
        }
        int i35 = i34;
        if (this.f33429s0 == 8) {
            iMin = 0;
            z19 = false;
        } else {
            z19 = z28;
            iMin = i35;
        }
        if (z18) {
            if (!zM35662o && !zM35662o2 && !zM35662o3) {
                c7409d.m34891f(c7414iM34900q3, i8);
            } else if (zM35662o && !zM35662o2) {
                i16 = 8;
                c7409d.m34890e(c7414iM34900q3, c7414iM34900q5, c7740d.m35653f(), 8);
            }
            i16 = 8;
        } else {
            i16 = 8;
        }
        if (z19 == 0) {
            if (z12) {
                c7409d.m34890e(c7414iM34900q4, c7414iM34900q3, 0, 3);
                if (i10 > 0) {
                    c7409d.m34893h(c7414iM34900q4, c7414iM34900q3, i10, 8);
                }
                if (i11 < Integer.MAX_VALUE) {
                    c7409d.m34895j(c7414iM34900q4, c7414iM34900q3, i11, 8);
                }
            } else {
                c7409d.m34890e(c7414iM34900q4, c7414iM34900q3, iMin, i16);
            }
            i18 = i15;
            c7414i3 = c7414iM34900q4;
            i31 = i31 == true ? 1 : 0;
            c7414i6 = c7414i6;
            z20 = z19;
            z21 = z11;
            i17 = i14;
        } else if (i31 == 2 || z13 || !(i32 == 1 || i32 == 0)) {
            int i36 = i14 == -2 ? iMin : i14;
            int i37 = i15 == -2 ? iMin : i15;
            if (iMin > 0 && i32 != 1) {
                iMin = 0;
            }
            if (i36 > 0) {
                c7409d.m34893h(c7414iM34900q4, c7414iM34900q3, i36, 8);
                iMin = Math.max(iMin, i36);
            }
            if (i37 > 0) {
                if (!z9 || i32 != 1) {
                    c7409d.m34895j(c7414iM34900q4, c7414iM34900q3, i37, 8);
                }
                iMin = Math.min(iMin, i37);
            }
            if (i32 == 1) {
                if (z9) {
                    c7409d.m34890e(c7414iM34900q4, c7414iM34900q3, iMin, 8);
                } else if (z15) {
                    c7409d.m34890e(c7414iM34900q4, c7414iM34900q3, iMin, 5);
                    c7409d.m34895j(c7414iM34900q4, c7414iM34900q3, iMin, 8);
                } else {
                    c7409d.m34890e(c7414iM34900q4, c7414iM34900q3, iMin, 5);
                    c7409d.m34895j(c7414iM34900q4, c7414iM34900q3, iMin, 8);
                }
                c7414i3 = c7414iM34900q4;
                c7414i6 = c7414i6;
                z20 = z19;
                z21 = z11;
                i17 = i36;
                i18 = i37;
                i31 = i31 == true ? 1 : 0;
            } else {
                if (i32 == 2) {
                    C7740d.a aVarM35658k = c7740d.m35658k();
                    C7740d.a aVar = C7740d.a.TOP;
                    if (aVarM35658k == aVar || c7740d.m35658k() == C7740d.a.BOTTOM) {
                        c7414iM34900q = c7409d.m34900q(this.f33393a0.mo35761o(aVar));
                        c7414iM34900q2 = c7409d.m34900q(this.f33393a0.mo35761o(C7740d.a.BOTTOM));
                    } else {
                        c7414iM34900q = c7409d.m34900q(this.f33393a0.mo35761o(C7740d.a.LEFT));
                        c7414iM34900q2 = c7409d.m34900q(this.f33393a0.mo35761o(C7740d.a.RIGHT));
                    }
                    C7414i c7414i7 = c7414iM34900q2;
                    c7414i3 = c7414iM34900q4;
                    c7409d.m34889d(c7409d.m34901r().m34861k(c7414i3, c7414iM34900q3, c7414i7, c7414iM34900q, f10));
                    if (z9) {
                        z19 = false;
                    }
                    z21 = z11;
                    z20 = z19;
                } else {
                    c7414i3 = c7414iM34900q4;
                    z20 = z19;
                    z21 = true;
                }
                i17 = i36;
                i18 = i37;
            }
        } else {
            int iMax = Math.max(i14, iMin);
            if (i15 > 0) {
                iMax = Math.min(i15, iMax);
            }
            c7409d.m34890e(c7414iM34900q4, c7414iM34900q3, iMax, 8);
            i17 = i14;
            i18 = i15;
            c7414i3 = c7414iM34900q4;
            i31 = i31 == true ? 1 : 0;
            c7414i6 = c7414i6;
            z20 = false;
            z21 = z11;
        }
        if (!z18) {
            i19 = 8;
            c9 = 1;
            c10 = 2;
        } else {
            if (!z15) {
                if (!zM35662o && !zM35662o2 && !zM35662o3) {
                    i24 = 5;
                    z27 = z9;
                    i30 = i24;
                } else if (!zM35662o || zM35662o2) {
                    if (zM35662o || !zM35662o2) {
                        if (zM35662o && zM35662o2) {
                            C7741e c7741e4 = c7740d.f33341f.f33339d;
                            C7741e c7741e5 = c7740d2.f33341f.f33339d;
                            C7741e c7741eM35698K = m35698K();
                            int i38 = 6;
                            if (!z20) {
                                z22 = true;
                                if (c7414iM34900q5.f32130t && c7414i6.f32130t) {
                                    C7414i c7414i8 = c7414i6;
                                    c7409d.m34888c(c7414iM34900q3, c7414iM34900q5, c7740d.m35653f(), f9, c7414i8, c7414i3, c7740d2.m35653f(), 8);
                                    if (z9 && z21) {
                                        int iM35653f = c7740d2.f33341f != null ? c7740d2.m35653f() : 0;
                                        if (c7414i8 != c7414i2) {
                                            c7409d.m34893h(c7414i2, c7414i3, iM35653f, 5);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                C7414i c7414i9 = c7414i6;
                                c7414iM34900q3 = c7414iM34900q3;
                                c7414i4 = c7414i9;
                                c7409d = c7409d;
                                c7414iM34900q5 = c7414iM34900q5;
                                z23 = true;
                                z24 = true;
                                i38 = 6;
                                i20 = 5;
                                i21 = 4;
                                z25 = false;
                            } else if (i32 == 0) {
                                if (i18 != 0 || i17 != 0) {
                                    i28 = 5;
                                    i29 = 5;
                                    z24 = true;
                                    z25 = false;
                                    z23 = true;
                                } else if (c7414iM34900q5.f32130t && c7414i6.f32130t) {
                                    c7409d.m34890e(c7414iM34900q3, c7414iM34900q5, c7740d.m35653f(), 8);
                                    c7409d.m34890e(c7414i3, c7414i6, -c7740d2.m35653f(), 8);
                                    return;
                                } else {
                                    i28 = 8;
                                    i29 = 8;
                                    z24 = false;
                                    z25 = true;
                                    z23 = false;
                                }
                                if ((c7741e4 instanceof C7737a) || (c7741e5 instanceof C7737a)) {
                                    c7414i4 = c7414i6;
                                    z22 = true;
                                    i21 = 4;
                                } else {
                                    c7414i4 = c7414i6;
                                    i21 = i29;
                                    z22 = true;
                                }
                                i20 = i28;
                                c7414iM34900q5 = c7414iM34900q5;
                                i38 = 6;
                            } else {
                                if (i32 == 2) {
                                    if ((c7741e4 instanceof C7737a) || (c7741e5 instanceof C7737a)) {
                                        c7414i4 = c7414i6;
                                        z22 = true;
                                        i21 = 4;
                                    } else {
                                        c7414i4 = c7414i6;
                                        z22 = true;
                                        i21 = 5;
                                    }
                                    i20 = 5;
                                } else if (i32 == 1) {
                                    C7414i c7414i10 = c7414i6;
                                    c7414iM34900q3 = c7414iM34900q3;
                                    c7414i4 = c7414i10;
                                    c7414iM34900q5 = c7414iM34900q5;
                                    i38 = 6;
                                    z22 = true;
                                    i21 = 4;
                                    i20 = 8;
                                } else if (i32 != 3) {
                                    z22 = true;
                                    C7414i c7414i11 = c7414i6;
                                    c7414iM34900q3 = c7414iM34900q3;
                                    c7414i4 = c7414i11;
                                    c7409d = c7409d;
                                    c7414iM34900q5 = c7414iM34900q5;
                                    i38 = 6;
                                    i21 = 4;
                                    i20 = 5;
                                    z23 = false;
                                    z24 = false;
                                    z25 = false;
                                } else if (this.f33366F == -1) {
                                    if (z16) {
                                        C7414i c7414i12 = c7414i6;
                                        c7414iM34900q3 = c7414iM34900q3;
                                        c7414i4 = c7414i12;
                                        c7409d = c7409d;
                                        c7414iM34900q5 = c7414iM34900q5;
                                        z22 = true;
                                        i38 = z9 ? 5 : 4;
                                    } else {
                                        C7414i c7414i13 = c7414i6;
                                        c7414iM34900q3 = c7414iM34900q3;
                                        c7414i4 = c7414i13;
                                        c7409d = c7409d;
                                        c7414iM34900q5 = c7414iM34900q5;
                                        z22 = true;
                                        i38 = 8;
                                    }
                                    i21 = 5;
                                    i20 = 8;
                                    z23 = true;
                                    z24 = true;
                                    z25 = true;
                                } else {
                                    if (z13) {
                                        if (i13 != 2) {
                                            z22 = true;
                                            if (i13 != 1) {
                                                i26 = 8;
                                                i27 = 5;
                                            }
                                            c7414i4 = c7414i6;
                                            i20 = i26;
                                            i21 = i27;
                                            z23 = z22;
                                            z24 = z23;
                                            z25 = z24;
                                        } else {
                                            z22 = true;
                                        }
                                        i26 = 5;
                                        i27 = 4;
                                        c7414i4 = c7414i6;
                                        i20 = i26;
                                        i21 = i27;
                                        z23 = z22;
                                        z24 = z23;
                                        z25 = z24;
                                    } else {
                                        z22 = true;
                                        if (i18 > 0) {
                                            c7414i4 = c7414i6;
                                            z23 = true;
                                            z24 = true;
                                            z25 = true;
                                            i21 = 5;
                                        } else if (i18 != 0 || i17 != 0) {
                                            c7414i4 = c7414i6;
                                            z23 = true;
                                            z24 = true;
                                            z25 = true;
                                            i21 = 4;
                                        } else if (z16) {
                                            c7414i4 = c7414i6;
                                            i20 = (c7741e4 == c7741eM35698K || c7741e5 == c7741eM35698K) ? 5 : 4;
                                            z23 = true;
                                            z24 = true;
                                            z25 = true;
                                            i21 = 4;
                                        } else {
                                            c7414i4 = c7414i6;
                                            z23 = true;
                                            z24 = true;
                                            z25 = true;
                                            i21 = 8;
                                        }
                                        i20 = 5;
                                    }
                                    c7409d = c7409d;
                                }
                                z23 = true;
                                z24 = true;
                                z25 = false;
                            }
                            if (z23 && c7414iM34900q5 == c7414i4 && c7741e4 != c7741eM35698K) {
                                z23 = false;
                                z26 = false;
                            } else {
                                z26 = z22;
                            }
                            if (z24) {
                                if (z20 || z14 || z16 || c7414iM34900q5 != c7414i || c7414i4 != c7414i2) {
                                    i25 = i38;
                                    z27 = z9;
                                } else {
                                    i25 = 8;
                                    z27 = false;
                                    i20 = 8;
                                    z26 = false;
                                }
                                C7414i c7414i14 = c7414iM34900q3;
                                c7741e = c7741eM35698K;
                                i22 = 8;
                                C7414i c7414i15 = c7414i3;
                                c7409d.m34888c(c7414i14, c7414iM34900q5, c7740d.m35653f(), f9, c7414i4, c7414i15, c7740d2.m35653f(), i25);
                                C7414i c7414i16 = c7414i4;
                                c7414i5 = c7414i14;
                                c7414i6 = c7414i16;
                                c7414i3 = c7414i15;
                            } else {
                                c7414i6 = c7414i4;
                                c7414i5 = c7414iM34900q3;
                                c7741e = c7741eM35698K;
                                z22 = z22;
                                i22 = 8;
                                z27 = z9;
                            }
                            if (this.f33429s0 == i22 && !c7740d2.m35660m()) {
                                return;
                            }
                            if (z23) {
                                int i39 = (!z27 || c7414iM34900q5 == c7414i6 || z20 || !((c7741e4 instanceof C7737a) || (c7741e5 instanceof C7737a))) ? i20 : 6;
                                c7409d.m34893h(c7414i5, c7414iM34900q5, c7740d.m35653f(), i39);
                                c7409d.m34895j(c7414i3, c7414i6, -c7740d2.m35653f(), i39);
                                i20 = i39;
                            }
                            if (!z27 || !z17 || (c7741e4 instanceof C7737a) || (c7741e5 instanceof C7737a) || c7741e5 == c7741e) {
                                iMin2 = i21;
                                i23 = i20;
                                z22 = z26;
                            } else {
                                iMin2 = 6;
                                i23 = 6;
                            }
                            if (z22) {
                                if (z25 && (!z16 || z10)) {
                                    if (c7741e4 != c7741e && c7741e5 != c7741e) {
                                        i38 = iMin2;
                                    }
                                    if ((c7741e4 instanceof C7744h) || (c7741e5 instanceof C7744h)) {
                                        i38 = 5;
                                    }
                                    if ((c7741e4 instanceof C7737a) || (c7741e5 instanceof C7737a)) {
                                        i38 = 5;
                                    }
                                    iMin2 = Math.max(z16 ? 5 : i38, iMin2);
                                }
                                if (z27) {
                                    iMin2 = Math.min(i23, iMin2);
                                    if (z13 && !z16 && (c7741e4 == c7741e || c7741e5 == c7741e)) {
                                        iMin2 = 4;
                                    }
                                }
                                c7409d.m34890e(c7414i5, c7414iM34900q5, c7740d.m35653f(), iMin2);
                                c7409d.m34890e(c7414i3, c7414i6, -c7740d2.m35653f(), iMin2);
                            }
                            if (z27) {
                                int iM35653f2 = c7414i == c7414iM34900q5 ? c7740d.m35653f() : 0;
                                if (c7414iM34900q5 != c7414i) {
                                    c7409d.m34893h(c7414i5, c7414i, iM35653f2, 5);
                                }
                            }
                            if (!z27 || !z20 || i10 != 0 || i17 != 0) {
                                i24 = 5;
                            } else if (z20 && i32 == 3) {
                                c7409d.m34893h(c7414i3, c7414i5, 0, i22);
                                i24 = 5;
                            } else {
                                i24 = 5;
                                c7409d.m34893h(c7414i3, c7414i5, 0, 5);
                            }
                        }
                        i30 = i24;
                    } else {
                        c7409d.m34890e(c7414i3, c7414i6, -c7740d2.m35653f(), 8);
                        if (z9) {
                            if (this.f33410j && c7414iM34900q3.f32130t && (c7741e2 = this.f33393a0) != null) {
                                C7742f c7742f = (C7742f) c7741e2;
                                if (z8) {
                                    c7742f.m35792A1(c7740d);
                                } else {
                                    c7742f.m35794F1(c7740d);
                                }
                            } else {
                                i24 = 5;
                                c7409d.m34893h(c7414iM34900q3, c7414i, 0, 5);
                            }
                        }
                        z27 = z9;
                        i30 = i24;
                    }
                    i24 = 5;
                    z27 = z9;
                    i30 = i24;
                } else {
                    i30 = (z9 && (c7740d.f33341f.f33339d instanceof C7737a)) ? 8 : 5;
                    z27 = z9;
                    c7414i6 = c7414i6;
                }
                if (z27 && z21) {
                    int iM35653f3 = c7740d2.f33341f != null ? c7740d2.m35653f() : 0;
                    if (c7414i6 != c7414i2) {
                        if (!this.f33410j || !c7414i3.f32130t || (c7741e3 = this.f33393a0) == null) {
                            c7409d.m34893h(c7414i2, c7414i3, iM35653f3, i30);
                            return;
                        }
                        C7742f c7742f2 = (C7742f) c7741e3;
                        if (z8) {
                            c7742f2.m35819z1(c7740d2);
                            return;
                        } else {
                            c7742f2.m35793E1(c7740d2);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            c10 = 2;
            i19 = 8;
            c9 = 1;
        }
        if (i31 < c10 && z9 && z21) {
            c7409d.m34893h(c7414iM34900q3, c7414i, 0, i19);
            char c11 = (z8 || this.f33384S.f33341f == null) ? c9 : (char) 0;
            if (!z8 && (c7740d3 = this.f33384S.f33341f) != null) {
                C7741e c7741e6 = c7740d3.f33339d;
                if (c7741e6.f33399d0 != 0.0f) {
                    b[] bVarArr = c7741e6.f33391Z;
                    b bVar2 = bVarArr[0];
                    b bVar3 = b.MATCH_CONSTRAINT;
                    if (bVar2 == bVar3 && bVarArr[c9] == bVar3) {
                        c11 = c9;
                    } else {
                        c11 = 0;
                    }
                } else {
                    c11 = 0;
                }
            }
            if (c11 != 0) {
                c7409d.m34893h(c7414i2, c7414i3, 0, i19);
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m35676x0(StringBuilder sb, String str, float f9, float f10) {
        if (f9 == f10) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f9);
        sb.append(",\n");
    }

    /* JADX INFO: renamed from: y0 */
    private void m35677y0(StringBuilder sb, String str, int i8, int i9) {
        if (i8 == i9) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i8);
        sb.append(",\n");
    }

    /* JADX INFO: renamed from: z0 */
    private void m35678z0(StringBuilder sb, String str, String str2, String str3) {
        if (str3.equals(str2)) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(str2);
        sb.append(",\n");
    }

    /* JADX INFO: renamed from: A */
    public b m35679A() {
        return this.f33391Z[0];
    }

    /* JADX INFO: renamed from: B */
    public int m35680B() {
        C7740d c7740d = this.f33380O;
        int i8 = c7740d != null ? c7740d.f33342g : 0;
        C7740d c7740d2 = this.f33382Q;
        return c7740d2 != null ? i8 + c7740d2.f33342g : i8;
    }

    /* JADX INFO: renamed from: B0 */
    public void m35681B0(int i8) {
        this.f33415l0 = i8;
        this.f33374J = i8 > 0;
    }

    /* JADX INFO: renamed from: C */
    public int m35682C() {
        return this.f33378M;
    }

    /* JADX INFO: renamed from: C0 */
    public void m35683C0(Object obj) {
        this.f33425q0 = obj;
    }

    /* JADX INFO: renamed from: D */
    public int m35684D() {
        return this.f33379N;
    }

    /* JADX INFO: renamed from: D0 */
    public void m35685D0(String str) {
        this.f33433u0 = str;
    }

    /* JADX INFO: renamed from: E */
    public int m35686E(int i8) {
        if (i8 == 0) {
            return m35720W();
        }
        if (i8 == 1) {
            return m35782x();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
      0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: E0 */
    public void m35687E0(String str) {
        float fAbs;
        int i8 = 0;
        if (str == null || str.length() == 0) {
            this.f33399d0 = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i9 = 0;
        int i10 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i9 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i10 = i9;
            i9 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i9);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i8;
                }
            } else {
                String strSubstring3 = str.substring(i9, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i8;
                } else {
                    float f9 = Float.parseFloat(strSubstring3);
                    float f10 = Float.parseFloat(strSubstring4);
                    if (f9 <= 0.0f || f10 <= 0.0f) {
                        fAbs = i8;
                    } else {
                        fAbs = i10 == 1 ? Math.abs(f10 / f9) : Math.abs(f9 / f10);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i8 = (fAbs > i8 ? 1 : (fAbs == i8 ? 0 : -1));
        if (i8 > 0) {
            this.f33399d0 = fAbs;
            this.f33401e0 = i10;
        }
    }

    /* JADX INFO: renamed from: F */
    public int m35688F() {
        return this.f33370H[1];
    }

    /* JADX INFO: renamed from: F0 */
    public void m35689F0(int i8) {
        if (this.f33374J) {
            int i9 = i8 - this.f33415l0;
            int i10 = this.f33397c0 + i9;
            this.f33405g0 = i9;
            this.f33381P.m35667t(i9);
            this.f33383R.m35667t(i10);
            this.f33384S.m35667t(i8);
            this.f33424q = true;
        }
    }

    /* JADX INFO: renamed from: G */
    public int m35690G() {
        return this.f33370H[0];
    }

    /* JADX INFO: renamed from: G0 */
    public void m35691G0(int i8, int i9) {
        if (this.f33422p) {
            return;
        }
        this.f33380O.m35667t(i8);
        this.f33382Q.m35667t(i9);
        this.f33403f0 = i8;
        this.f33395b0 = i9 - i8;
        this.f33422p = true;
    }

    /* JADX INFO: renamed from: H */
    public int m35692H() {
        return this.f33419n0;
    }

    /* JADX INFO: renamed from: H0 */
    public void m35693H0(int i8) {
        this.f33380O.m35667t(i8);
        this.f33403f0 = i8;
    }

    /* JADX INFO: renamed from: I */
    public int m35694I() {
        return this.f33417m0;
    }

    /* JADX INFO: renamed from: I0 */
    public void m35695I0(int i8) {
        this.f33381P.m35667t(i8);
        this.f33405g0 = i8;
    }

    /* JADX INFO: renamed from: J */
    public C7741e m35696J(int i8) {
        C7740d c7740d;
        C7740d c7740d2;
        if (i8 != 0) {
            if (i8 == 1 && (c7740d2 = (c7740d = this.f33383R).f33341f) != null && c7740d2.f33341f == c7740d) {
                return c7740d2.f33339d;
            }
            return null;
        }
        C7740d c7740d3 = this.f33382Q;
        C7740d c7740d4 = c7740d3.f33341f;
        if (c7740d4 == null || c7740d4.f33341f != c7740d3) {
            return null;
        }
        return c7740d4.f33339d;
    }

    /* JADX INFO: renamed from: J0 */
    public void m35697J0(int i8, int i9) {
        if (this.f33424q) {
            return;
        }
        this.f33381P.m35667t(i8);
        this.f33383R.m35667t(i9);
        this.f33405g0 = i8;
        this.f33397c0 = i9 - i8;
        if (this.f33374J) {
            this.f33384S.m35667t(i8 + this.f33415l0);
        }
        this.f33424q = true;
    }

    /* JADX INFO: renamed from: K */
    public C7741e m35698K() {
        return this.f33393a0;
    }

    /* JADX INFO: renamed from: K0 */
    public void m35699K0(int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        int i14 = i10 - i8;
        int i15 = i11 - i9;
        this.f33403f0 = i8;
        this.f33405g0 = i9;
        if (this.f33429s0 == 8) {
            this.f33395b0 = 0;
            this.f33397c0 = 0;
            return;
        }
        b[] bVarArr = this.f33391Z;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i14 < (i13 = this.f33395b0)) {
            i14 = i13;
        }
        if (bVarArr[1] == bVar2 && i15 < (i12 = this.f33397c0)) {
            i15 = i12;
        }
        this.f33395b0 = i14;
        this.f33397c0 = i15;
        int i16 = this.f33419n0;
        if (i15 < i16) {
            this.f33397c0 = i16;
        }
        int i17 = this.f33417m0;
        if (i14 < i17) {
            this.f33395b0 = i17;
        }
        int i18 = this.f33356A;
        if (i18 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.f33395b0 = Math.min(this.f33395b0, i18);
        }
        int i19 = this.f33362D;
        if (i19 > 0 && this.f33391Z[1] == b.MATCH_CONSTRAINT) {
            this.f33397c0 = Math.min(this.f33397c0, i19);
        }
        int i20 = this.f33395b0;
        if (i14 != i20) {
            this.f33414l = i20;
        }
        int i21 = this.f33397c0;
        if (i15 != i21) {
            this.f33416m = i21;
        }
    }

    /* JADX INFO: renamed from: L */
    public C7741e m35700L(int i8) {
        C7740d c7740d;
        C7740d c7740d2;
        if (i8 != 0) {
            if (i8 == 1 && (c7740d2 = (c7740d = this.f33381P).f33341f) != null && c7740d2.f33341f == c7740d) {
                return c7740d2.f33339d;
            }
            return null;
        }
        C7740d c7740d3 = this.f33380O;
        C7740d c7740d4 = c7740d3.f33341f;
        if (c7740d4 == null || c7740d4.f33341f != c7740d3) {
            return null;
        }
        return c7740d4.f33339d;
    }

    /* JADX INFO: renamed from: L0 */
    public void m35701L0(boolean z8) {
        this.f33374J = z8;
    }

    /* JADX INFO: renamed from: M */
    public int m35702M() {
        return m35722X() + this.f33395b0;
    }

    /* JADX INFO: renamed from: M0 */
    public void m35703M0(int i8) {
        this.f33397c0 = i8;
        int i9 = this.f33419n0;
        if (i8 < i9) {
            this.f33397c0 = i9;
        }
    }

    /* JADX INFO: renamed from: N */
    public AbstractC7842p m35704N(int i8) {
        if (i8 == 0) {
            return this.f33400e;
        }
        if (i8 == 1) {
            return this.f33402f;
        }
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public void m35705N0(float f9) {
        this.f33421o0 = f9;
    }

    /* JADX INFO: renamed from: O */
    public void mo35706O(StringBuilder sb) {
        sb.append("  " + this.f33420o + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.f33395b0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.f33397c0);
        sb.append("\n");
        sb.append("    actualLeft:" + this.f33403f0);
        sb.append("\n");
        sb.append("    actualTop:" + this.f33405g0);
        sb.append("\n");
        m35672Q(sb, "left", this.f33380O);
        m35672Q(sb, "top", this.f33381P);
        m35672Q(sb, "right", this.f33382Q);
        m35672Q(sb, "bottom", this.f33383R);
        m35672Q(sb, "baseline", this.f33384S);
        m35672Q(sb, "centerX", this.f33385T);
        m35672Q(sb, "centerY", this.f33386U);
        m35671P(sb, "    width", this.f33395b0, this.f33417m0, this.f33370H[0], this.f33414l, this.f33442z, this.f33436w, this.f33358B, this.f33391Z[0], this.f33363D0[0]);
        m35671P(sb, "    height", this.f33397c0, this.f33419n0, this.f33370H[1], this.f33416m, this.f33360C, this.f33438x, this.f33364E, this.f33391Z[1], this.f33363D0[1]);
        m35670A0(sb, "    dimensionRatio", this.f33399d0, this.f33401e0);
        m35676x0(sb, "    horizontalBias", this.f33421o0, f33355K0);
        m35676x0(sb, "    verticalBias", this.f33423p0, f33355K0);
        m35677y0(sb, "    horizontalChainStyle", this.f33443z0, 0);
        m35677y0(sb, "    verticalChainStyle", this.f33357A0, 0);
        sb.append("  }");
    }

    /* JADX INFO: renamed from: O0 */
    public void m35707O0(int i8) {
        this.f33443z0 = i8;
    }

    /* JADX INFO: renamed from: P0 */
    public void m35708P0(int i8, int i9) {
        this.f33403f0 = i8;
        int i10 = i9 - i8;
        this.f33395b0 = i10;
        int i11 = this.f33417m0;
        if (i10 < i11) {
            this.f33395b0 = i11;
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public void m35709Q0(b bVar) {
        this.f33391Z[0] = bVar;
    }

    /* JADX INFO: renamed from: R */
    public float m35710R() {
        return this.f33423p0;
    }

    /* JADX INFO: renamed from: R0 */
    public void m35711R0(int i8, int i9, int i10, float f9) {
        this.f33436w = i8;
        this.f33442z = i9;
        if (i10 == Integer.MAX_VALUE) {
            i10 = 0;
        }
        this.f33356A = i10;
        this.f33358B = f9;
        if (f9 <= 0.0f || f9 >= 1.0f || i8 != 0) {
            return;
        }
        this.f33436w = 2;
    }

    /* JADX INFO: renamed from: S */
    public int m35712S() {
        return this.f33357A0;
    }

    /* JADX INFO: renamed from: S0 */
    public void m35713S0(float f9) {
        this.f33363D0[0] = f9;
    }

    /* JADX INFO: renamed from: T */
    public b m35714T() {
        return this.f33391Z[1];
    }

    /* JADX INFO: renamed from: T0 */
    protected void m35715T0(int i8, boolean z8) {
        this.f33390Y[i8] = z8;
    }

    /* JADX INFO: renamed from: U */
    public int m35716U() {
        int i8 = this.f33380O != null ? this.f33381P.f33342g : 0;
        return this.f33382Q != null ? i8 + this.f33383R.f33342g : i8;
    }

    /* JADX INFO: renamed from: U0 */
    public void m35717U0(boolean z8) {
        this.f33376K = z8;
    }

    /* JADX INFO: renamed from: V */
    public int m35718V() {
        return this.f33429s0;
    }

    /* JADX INFO: renamed from: V0 */
    public void m35719V0(boolean z8) {
        this.f33377L = z8;
    }

    /* JADX INFO: renamed from: W */
    public int m35720W() {
        if (this.f33429s0 == 8) {
            return 0;
        }
        return this.f33395b0;
    }

    /* JADX INFO: renamed from: W0 */
    public void m35721W0(int i8, int i9) {
        this.f33378M = i8;
        this.f33379N = i9;
        m35727Z0(false);
    }

    /* JADX INFO: renamed from: X */
    public int m35722X() {
        C7741e c7741e = this.f33393a0;
        return (c7741e == null || !(c7741e instanceof C7742f)) ? this.f33403f0 : ((C7742f) c7741e).f33456S0 + this.f33403f0;
    }

    /* JADX INFO: renamed from: X0 */
    public void m35723X0(int i8) {
        this.f33370H[1] = i8;
    }

    /* JADX INFO: renamed from: Y */
    public int m35724Y() {
        C7741e c7741e = this.f33393a0;
        return (c7741e == null || !(c7741e instanceof C7742f)) ? this.f33405g0 : ((C7742f) c7741e).f33457T0 + this.f33405g0;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m35725Y0(int i8) {
        this.f33370H[0] = i8;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m35726Z() {
        return this.f33374J;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m35727Z0(boolean z8) {
        this.f33408i = z8;
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m35728a0(int i8) {
        if (i8 == 0) {
            return (this.f33380O.f33341f != null ? 1 : 0) + (this.f33382Q.f33341f != null ? 1 : 0) < 2;
        }
        return ((this.f33381P.f33341f != null ? 1 : 0) + (this.f33383R.f33341f != null ? 1 : 0)) + (this.f33384S.f33341f != null ? 1 : 0) < 2;
    }

    /* JADX INFO: renamed from: a1 */
    public void m35729a1(int i8) {
        if (i8 < 0) {
            this.f33419n0 = 0;
        } else {
            this.f33419n0 = i8;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m35730b0() {
        int size = this.f33389X.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C7740d) this.f33389X.get(i8)).m35660m()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b1 */
    public void m35731b1(int i8) {
        if (i8 < 0) {
            this.f33417m0 = 0;
        } else {
            this.f33417m0 = i8;
        }
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m35732c0() {
        return (this.f33414l == -1 && this.f33416m == -1) ? false : true;
    }

    /* JADX INFO: renamed from: c1 */
    public void m35733c1(int i8, int i9) {
        this.f33403f0 = i8;
        this.f33405g0 = i9;
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m35734d0(int i8, int i9) {
        C7740d c7740d;
        C7740d c7740d2;
        if (i8 == 0) {
            C7740d c7740d3 = this.f33380O.f33341f;
            return c7740d3 != null && c7740d3.m35661n() && (c7740d2 = this.f33382Q.f33341f) != null && c7740d2.m35661n() && (this.f33382Q.f33341f.m35652e() - this.f33382Q.m35653f()) - (this.f33380O.f33341f.m35652e() + this.f33380O.m35653f()) >= i9;
        }
        C7740d c7740d4 = this.f33381P.f33341f;
        if (c7740d4 != null && c7740d4.m35661n() && (c7740d = this.f33383R.f33341f) != null && c7740d.m35661n() && (this.f33383R.f33341f.m35652e() - this.f33383R.m35653f()) - (this.f33381P.f33341f.m35652e() + this.f33381P.m35653f()) >= i9) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: d1 */
    public void m35735d1(C7741e c7741e) {
        this.f33393a0 = c7741e;
    }

    /* JADX INFO: renamed from: e */
    public void m35736e(C7742f c7742f, C7409d c7409d, HashSet hashSet, int i8, boolean z8) {
        if (z8) {
            if (!hashSet.contains(this)) {
                return;
            }
            AbstractC7747k.m35892a(c7742f, c7409d, this);
            hashSet.remove(this);
            mo35633g(c7409d, c7742f.m35809V1(64));
        }
        if (i8 == 0) {
            HashSet hashSetM35651d = this.f33380O.m35651d();
            if (hashSetM35651d != null) {
                Iterator it = hashSetM35651d.iterator();
                while (it.hasNext()) {
                    ((C7740d) it.next()).f33339d.m35736e(c7742f, c7409d, hashSet, i8, true);
                }
            }
            HashSet hashSetM35651d2 = this.f33382Q.m35651d();
            if (hashSetM35651d2 != null) {
                Iterator it2 = hashSetM35651d2.iterator();
                while (it2.hasNext()) {
                    ((C7740d) it2.next()).f33339d.m35736e(c7742f, c7409d, hashSet, i8, true);
                }
                return;
            }
            return;
        }
        HashSet hashSetM35651d3 = this.f33381P.m35651d();
        if (hashSetM35651d3 != null) {
            Iterator it3 = hashSetM35651d3.iterator();
            while (it3.hasNext()) {
                ((C7740d) it3.next()).f33339d.m35736e(c7742f, c7409d, hashSet, i8, true);
            }
        }
        HashSet hashSetM35651d4 = this.f33383R.m35651d();
        if (hashSetM35651d4 != null) {
            Iterator it4 = hashSetM35651d4.iterator();
            while (it4.hasNext()) {
                ((C7740d) it4.next()).f33339d.m35736e(c7742f, c7409d, hashSet, i8, true);
            }
        }
        HashSet hashSetM35651d5 = this.f33384S.m35651d();
        if (hashSetM35651d5 != null) {
            Iterator it5 = hashSetM35651d5.iterator();
            while (it5.hasNext()) {
                ((C7740d) it5.next()).f33339d.m35736e(c7742f, c7409d, hashSet, i8, true);
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m35737e0(C7740d.a aVar, C7741e c7741e, C7740d.a aVar2, int i8, int i9) {
        mo35761o(aVar).m35649b(c7741e.mo35761o(aVar2), i8, i9, true);
    }

    /* JADX INFO: renamed from: e1 */
    public void m35738e1(float f9) {
        this.f33423p0 = f9;
    }

    /* JADX INFO: renamed from: f */
    boolean m35739f() {
        return (this instanceof AbstractC7748l) || (this instanceof C7744h);
    }

    /* JADX INFO: renamed from: f1 */
    public void m35740f1(int i8) {
        this.f33357A0 = i8;
    }

    /* JADX WARN: Code duplicated, block: B:185:0x02be  */
    /* JADX WARN: Code duplicated, block: B:187:0x02c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:200:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:203:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:206:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:209:0x030b  */
    /* JADX WARN: Code duplicated, block: B:230:0x036a  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:261:0x0449  */
    /* JADX WARN: Code duplicated, block: B:264:0x045b  */
    /* JADX WARN: Code duplicated, block: B:265:0x045d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0460  */
    /* JADX WARN: Code duplicated, block: B:304:0x0537  */
    /* JADX WARN: Code duplicated, block: B:306:0x053e  */
    /* JADX WARN: Code duplicated, block: B:308:0x0545  */
    /* JADX WARN: Code duplicated, block: B:309:0x0554  */
    /* JADX WARN: Code duplicated, block: B:310:0x0557  */
    /* JADX WARN: Code duplicated, block: B:313:0x056f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public void mo35633g(C7409d c7409d, boolean z8) {
        boolean z9;
        boolean z10;
        C7741e c7741e;
        C7741e c7741e2;
        boolean z11;
        boolean z12;
        int i8;
        C7414i c7414i;
        int i9;
        int i10;
        boolean z13;
        int i11;
        boolean z14;
        b bVar;
        b bVar2;
        boolean z15;
        int i12;
        int i13;
        boolean z16;
        C7414i c7414i2;
        C7414i c7414i3;
        C7414i c7414i4;
        int i14;
        int i15;
        char c9;
        int i16;
        int i17;
        C7409d c7409d2;
        boolean z17;
        C7840n c7840n;
        C7838l c7838l;
        int i18;
        int i19;
        boolean zM35745i0;
        boolean zM35751k0;
        C7838l c7838l2;
        C7840n c7840n2;
        C7409d c7409d3 = c7409d;
        C7414i c7414iM34900q = c7409d3.m34900q(this.f33380O);
        C7414i c7414iM34900q2 = c7409d3.m34900q(this.f33382Q);
        C7414i c7414iM34900q3 = c7409d3.m34900q(this.f33381P);
        C7414i c7414iM34900q4 = c7409d3.m34900q(this.f33383R);
        C7414i c7414iM34900q5 = c7409d3.m34900q(this.f33384S);
        C7741e c7741e3 = this.f33393a0;
        if (c7741e3 == null) {
            z9 = false;
            z10 = false;
        } else {
            z10 = c7741e3 != null && c7741e3.f33391Z[0] == b.WRAP_CONTENT;
            z9 = c7741e3 != null && c7741e3.f33391Z[1] == b.WRAP_CONTENT;
            int i20 = this.f33434v;
            if (i20 == 1) {
                z9 = false;
            } else if (i20 == 2) {
                z10 = false;
            } else if (i20 == 3) {
                z9 = false;
                z10 = false;
            }
        }
        if (this.f33429s0 == 8 && !this.f33431t0 && !m35730b0()) {
            boolean[] zArr = this.f33390Y;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z18 = this.f33422p;
        if (z18 || this.f33424q) {
            if (z18) {
                c7409d3.m34891f(c7414iM34900q, this.f33403f0);
                c7409d3.m34891f(c7414iM34900q2, this.f33403f0 + this.f33395b0);
                if (z10 && (c7741e2 = this.f33393a0) != null) {
                    if (this.f33412k) {
                        C7742f c7742f = (C7742f) c7741e2;
                        c7742f.m35792A1(this.f33380O);
                        c7742f.m35819z1(this.f33382Q);
                    } else {
                        c7409d3.m34893h(c7409d3.m34900q(c7741e2.f33382Q), c7414iM34900q2, 0, 5);
                    }
                }
            }
            if (this.f33424q) {
                c7409d3.m34891f(c7414iM34900q3, this.f33405g0);
                c7409d3.m34891f(c7414iM34900q4, this.f33405g0 + this.f33397c0);
                if (this.f33384S.m35660m()) {
                    c7409d3.m34891f(c7414iM34900q5, this.f33405g0 + this.f33415l0);
                }
                if (z9 && (c7741e = this.f33393a0) != null) {
                    if (this.f33412k) {
                        C7742f c7742f2 = (C7742f) c7741e;
                        c7742f2.m35794F1(this.f33381P);
                        c7742f2.m35793E1(this.f33383R);
                    } else {
                        c7409d3.m34893h(c7409d3.m34900q(c7741e.f33383R), c7414iM34900q4, 0, 5);
                    }
                }
            }
            if (this.f33422p && this.f33424q) {
                this.f33422p = false;
                this.f33424q = false;
                return;
            }
        }
        boolean z19 = C7409d.f32082s;
        if (z8 && (c7838l2 = this.f33400e) != null && (c7840n2 = this.f33402f) != null) {
            C7832f c7832f = c7838l2.f34172h;
            if (c7832f.f34122j && c7838l2.f34173i.f34122j && c7840n2.f34172h.f34122j && c7840n2.f34173i.f34122j) {
                c7409d3.m34891f(c7414iM34900q, c7832f.f34119g);
                c7409d3.m34891f(c7414iM34900q2, this.f33400e.f34173i.f34119g);
                c7409d3.m34891f(c7414iM34900q3, this.f33402f.f34172h.f34119g);
                c7409d3.m34891f(c7414iM34900q4, this.f33402f.f34173i.f34119g);
                c7409d3.m34891f(c7414iM34900q5, this.f33402f.f34148k.f34119g);
                if (this.f33393a0 != null) {
                    if (z10 && this.f33404g[0] && !m35745i0()) {
                        c7409d3.m34893h(c7409d3.m34900q(this.f33393a0.f33382Q), c7414iM34900q2, 0, 8);
                    }
                    if (z9 && this.f33404g[1] && !m35751k0()) {
                        c7409d3.m34893h(c7409d3.m34900q(this.f33393a0.f33383R), c7414iM34900q4, 0, 8);
                    }
                }
                this.f33422p = false;
                this.f33424q = false;
                return;
            }
        }
        if (this.f33393a0 != null) {
            if (m35674f0(0)) {
                ((C7742f) this.f33393a0).m35817w1(this, 0);
                zM35745i0 = true;
            } else {
                zM35745i0 = m35745i0();
            }
            if (m35674f0(1)) {
                ((C7742f) this.f33393a0).m35817w1(this, 1);
                zM35751k0 = true;
            } else {
                zM35751k0 = m35751k0();
            }
            if (!zM35745i0 && z10 && this.f33429s0 != 8 && this.f33380O.f33341f == null && this.f33382Q.f33341f == null) {
                c7409d3.m34893h(c7409d3.m34900q(this.f33393a0.f33382Q), c7414iM34900q2, 0, 1);
            }
            if (!zM35751k0 && z9 && this.f33429s0 != 8 && this.f33381P.f33341f == null && this.f33383R.f33341f == null && this.f33384S == null) {
                c7409d3.m34893h(c7409d3.m34900q(this.f33393a0.f33383R), c7414iM34900q4, 0, 1);
            }
            z11 = zM35745i0;
            z12 = zM35751k0;
        } else {
            z11 = false;
            z12 = false;
        }
        int i21 = this.f33395b0;
        int i22 = this.f33417m0;
        if (i21 >= i22) {
            i22 = i21;
        }
        int i23 = this.f33397c0;
        int i24 = this.f33419n0;
        if (i23 >= i24) {
            i24 = i23;
        }
        b[] bVarArr = this.f33391Z;
        b bVar3 = bVarArr[0];
        b bVar4 = b.MATCH_CONSTRAINT;
        boolean z20 = bVar3 != bVar4;
        b bVar5 = bVarArr[1];
        boolean z21 = bVar5 != bVar4;
        int i25 = this.f33401e0;
        this.f33366F = i25;
        int i26 = i22;
        float f9 = this.f33399d0;
        this.f33368G = f9;
        int i27 = this.f33436w;
        int i28 = this.f33438x;
        if (f9 > 0.0f) {
            i8 = i24;
            if (this.f33429s0 != 8) {
                i9 = (bVar3 == bVar4 && i27 == 0) ? 3 : i27;
                int i29 = (bVar5 == bVar4 && i28 == 0) ? 3 : i28;
                if (bVar3 == bVar4 && bVar5 == bVar4) {
                    c7414i = c7414iM34900q2;
                    i19 = 3;
                    if (i9 == 3 && i29 == 3) {
                        m35765p1(z10, z9, z20, z21);
                    }
                    i10 = i29;
                    z13 = true;
                    int[] iArr = this.f33440y;
                    iArr[0] = i9;
                    iArr[1] = i10;
                    this.f33406h = z13;
                    if (z13) {
                        int i30 = this.f33366F;
                        i11 = -1;
                        boolean z22 = i30 != 0 || i30 == -1;
                        if (z13 || !((i18 = this.f33366F) == 1 || i18 == i11)) {
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        bVar = this.f33391Z[0];
                        bVar2 = b.WRAP_CONTENT;
                        if (bVar == bVar2 || !(this instanceof C7742f)) {
                            z15 = false;
                        } else {
                            z15 = true;
                        }
                        if (z15) {
                            i12 = 0;
                        } else {
                            i12 = i26;
                        }
                        boolean z23 = !this.f33387V.m35662o();
                        boolean[] zArr2 = this.f33390Y;
                        boolean z24 = zArr2[0];
                        boolean z25 = zArr2[1];
                        if (this.f33430t != 2 || this.f33422p) {
                            i13 = i9;
                            z16 = z10;
                        } else {
                            if (z8 && (c7838l = this.f33400e) != null) {
                                C7832f c7832f2 = c7838l.f34172h;
                                if (c7832f2.f34122j && c7838l.f34173i.f34122j) {
                                    if (z8) {
                                        c7409d3.m34891f(c7414iM34900q, c7832f2.f34119g);
                                        C7414i c7414i5 = c7414i;
                                        c7409d3.m34891f(c7414i5, this.f33400e.f34173i.f34119g);
                                        if (this.f33393a0 != null && z10 && this.f33404g[0] && !m35745i0()) {
                                            c7409d3.m34893h(c7409d3.m34900q(this.f33393a0.f33382Q), c7414i5, 0, 8);
                                        }
                                        c7414i = c7414i5;
                                    }
                                    i13 = i9;
                                    z16 = z10;
                                }
                            }
                            C7414i c7414i6 = c7414i;
                            C7741e c7741e4 = this.f33393a0;
                            C7414i c7414iM34900q6 = c7741e4 != null ? c7409d3.m34900q(c7741e4.f33382Q) : null;
                            C7741e c7741e5 = this.f33393a0;
                            C7414i c7414iM34900q7 = c7741e5 != null ? c7409d3.m34900q(c7741e5.f33380O) : null;
                            boolean z26 = this.f33404g[0];
                            b[] bVarArr2 = this.f33391Z;
                            c7414i = c7414i6;
                            b bVar6 = bVarArr2[0];
                            C7740d c7740d = this.f33380O;
                            C7414i c7414i7 = c7414iM34900q7;
                            C7740d c7740d2 = this.f33382Q;
                            z13 = z13;
                            z16 = z10;
                            int i31 = this.f33403f0;
                            int i32 = this.f33417m0;
                            int i33 = this.f33370H[0];
                            float f10 = this.f33421o0;
                            boolean z27 = bVarArr2[1] == bVar4;
                            c7414iM34900q = c7414iM34900q;
                            boolean z28 = z9;
                            C7414i c7414i8 = c7414iM34900q6;
                            z9 = z28;
                            i13 = i9;
                            bVar2 = bVar2;
                            c7409d3 = c7409d;
                            m35675i(c7409d3, true, z16, z9, z26, c7414i7, c7414i8, bVar6, z15, c7740d, c7740d2, i31, i12, i32, i33, f10, z22, z27, z11, z12, z24, i13, i10, this.f33442z, this.f33356A, this.f33358B, z23);
                        }
                        if (z8 || (c7840n = this.f33402f) == null) {
                            c7414i2 = r24;
                            c7414i3 = r25;
                            c7414i4 = r26;
                            i14 = 0;
                            i15 = 8;
                            c9 = 1;
                            i16 = 1;
                        } else {
                            C7832f c7832f3 = c7840n.f34172h;
                            if (c7832f3.f34122j && c7840n.f34173i.f34122j) {
                                int i34 = c7832f3.f34119g;
                                c7414i2 = c7414iM34900q3;
                                c7409d3.m34891f(c7414i2, i34);
                                c7414i3 = c7414iM34900q4;
                                c7409d3.m34891f(c7414i3, this.f33402f.f34173i.f34119g);
                                c7414i4 = c7414iM34900q5;
                                c7409d3.m34891f(c7414i4, this.f33402f.f34148k.f34119g);
                                C7741e c7741e6 = this.f33393a0;
                                if (c7741e6 == null || z12 || !z9) {
                                    i14 = 0;
                                    i15 = 8;
                                    c9 = 1;
                                } else {
                                    c9 = 1;
                                    if (this.f33404g[1]) {
                                        i14 = 0;
                                        i15 = 8;
                                        c7409d3.m34893h(c7409d3.m34900q(c7741e6.f33383R), c7414i3, 0, 8);
                                    } else {
                                        i14 = 0;
                                        i15 = 8;
                                    }
                                }
                                i16 = i14;
                            } else {
                                c7414i2 = r24;
                                c7414i3 = r25;
                                c7414i4 = r26;
                                i14 = 0;
                                i15 = 8;
                                c9 = 1;
                                i16 = 1;
                            }
                        }
                        if (this.f33432u == 2) {
                            i17 = i14;
                        } else {
                            i17 = i16;
                        }
                        if (i17 == 0 && !this.f33424q) {
                            boolean z29 = (this.f33391Z[c9] == bVar2 && (this instanceof C7742f)) ? c9 : i14;
                            int i35 = z29 != 0 ? i14 : i8;
                            C7741e c7741e7 = this.f33393a0;
                            C7414i c7414iM34900q8 = c7741e7 != null ? c7409d3.m34900q(c7741e7.f33383R) : null;
                            C7741e c7741e8 = this.f33393a0;
                            C7414i c7414iM34900q9 = c7741e8 != null ? c7409d3.m34900q(c7741e8.f33381P) : null;
                            if (this.f33415l0 > 0 || this.f33429s0 == i15) {
                                z17 = z23;
                                C7740d c7740d3 = this.f33384S;
                                if (c7740d3.f33341f != null) {
                                    c7409d3.m34890e(c7414i4, c7414i2, m35763p(), i15);
                                    c7409d3.m34890e(c7414i4, c7409d3.m34900q(this.f33384S.f33341f), this.f33384S.m35653f(), i15);
                                    if (z9) {
                                        c7409d3.m34893h(c7414iM34900q8, c7409d3.m34900q(this.f33383R), i14, 5);
                                    }
                                    z17 = i14;
                                } else if (this.f33429s0 == i15) {
                                    c7409d3.m34890e(c7414i4, c7414i2, c7740d3.m35653f(), i15);
                                    z17 = z23;
                                } else {
                                    c7409d3.m34890e(c7414i4, c7414i2, m35763p(), i15);
                                    z17 = z23;
                                }
                            }
                            z17 = z23;
                            boolean z30 = this.f33404g[c9];
                            b[] bVarArr3 = this.f33391Z;
                            int i36 = i14;
                            m35675i(c7409d, false, z9, z16, z30, c7414iM34900q9, c7414iM34900q8, bVarArr3[c9], z29, this.f33381P, this.f33383R, this.f33405g0, i35, this.f33419n0, this.f33370H[c9], this.f33423p0, z14, bVarArr3[i36] == bVar4 ? c9 : i36, z12, z11, z25, i10, i13, this.f33360C, this.f33362D, this.f33364E, z17);
                        }
                        if (!z13) {
                            c7409d2 = c7409d;
                        } else if (this.f33366F == 1) {
                            c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                            c7409d2 = c7409d;
                        } else {
                            c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                            c7409d2 = c7409d;
                        }
                        if (this.f33387V.m35662o()) {
                            c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
                        }
                        this.f33422p = false;
                        this.f33424q = false;
                    }
                    i11 = -1;
                    if (z13) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    bVar = this.f33391Z[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        i12 = 0;
                    } else {
                        i12 = i26;
                    }
                    boolean z210 = !this.f33387V.m35662o();
                    boolean[] zArr3 = this.f33390Y;
                    boolean z211 = zArr3[0];
                    boolean z212 = zArr3[1];
                    if (this.f33430t != 2) {
                        i13 = i9;
                        z16 = z10;
                    } else {
                        i13 = i9;
                        z16 = z10;
                    }
                    if (z8) {
                        c7414i2 = r24;
                        c7414i3 = r25;
                        c7414i4 = r26;
                        i14 = 0;
                        i15 = 8;
                        c9 = 1;
                        i16 = 1;
                    } else {
                        c7414i2 = r24;
                        c7414i3 = r25;
                        c7414i4 = r26;
                        i14 = 0;
                        i15 = 8;
                        c9 = 1;
                        i16 = 1;
                    }
                    if (this.f33432u == 2) {
                        i17 = i14;
                    } else {
                        i17 = i16;
                    }
                    if (i17 == 0) {
                    }
                    if (!z13) {
                        c7409d2 = c7409d;
                    } else if (this.f33366F == 1) {
                        c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                        c7409d2 = c7409d;
                    } else {
                        c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                        c7409d2 = c7409d;
                    }
                    if (this.f33387V.m35662o()) {
                        c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
                    }
                    this.f33422p = false;
                    this.f33424q = false;
                }
                c7414i = c7414iM34900q2;
                i19 = 3;
                if (bVar3 == bVar4 && i9 == i19) {
                    this.f33366F = 0;
                    i26 = (int) (i23 * f9);
                    if (bVar5 != bVar4) {
                        i9 = 4;
                        i10 = i29;
                    } else {
                        i10 = i29;
                        z13 = true;
                    }
                    int[] iArr2 = this.f33440y;
                    iArr2[0] = i9;
                    iArr2[1] = i10;
                    this.f33406h = z13;
                    if (z13) {
                        int i37 = this.f33366F;
                        i11 = -1;
                        if (i37 != 0) {
                        }
                        if (z13) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        bVar = this.f33391Z[0];
                        bVar2 = b.WRAP_CONTENT;
                        if (bVar == bVar2) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            i12 = 0;
                        } else {
                            i12 = i26;
                        }
                        boolean z213 = !this.f33387V.m35662o();
                        boolean[] zArr4 = this.f33390Y;
                        boolean z214 = zArr4[0];
                        boolean z215 = zArr4[1];
                        if (this.f33430t != 2) {
                            i13 = i9;
                            z16 = z10;
                        } else {
                            i13 = i9;
                            z16 = z10;
                        }
                        if (z8) {
                            c7414i2 = r24;
                            c7414i3 = r25;
                            c7414i4 = r26;
                            i14 = 0;
                            i15 = 8;
                            c9 = 1;
                            i16 = 1;
                        } else {
                            c7414i2 = r24;
                            c7414i3 = r25;
                            c7414i4 = r26;
                            i14 = 0;
                            i15 = 8;
                            c9 = 1;
                            i16 = 1;
                        }
                        if (this.f33432u == 2) {
                            i17 = i14;
                        } else {
                            i17 = i16;
                        }
                        if (i17 == 0) {
                        }
                        if (!z13) {
                            c7409d2 = c7409d;
                        } else if (this.f33366F == 1) {
                            c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                            c7409d2 = c7409d;
                        } else {
                            c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                            c7409d2 = c7409d;
                        }
                        if (this.f33387V.m35662o()) {
                            c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
                        }
                        this.f33422p = false;
                        this.f33424q = false;
                    }
                    i11 = -1;
                    if (z13) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    bVar = this.f33391Z[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        i12 = 0;
                    } else {
                        i12 = i26;
                    }
                    boolean z216 = !this.f33387V.m35662o();
                    boolean[] zArr5 = this.f33390Y;
                    boolean z217 = zArr5[0];
                    boolean z218 = zArr5[1];
                    if (this.f33430t != 2) {
                        i13 = i9;
                        z16 = z10;
                    } else {
                        i13 = i9;
                        z16 = z10;
                    }
                    if (z8) {
                        c7414i2 = r24;
                        c7414i3 = r25;
                        c7414i4 = r26;
                        i14 = 0;
                        i15 = 8;
                        c9 = 1;
                        i16 = 1;
                    } else {
                        c7414i2 = r24;
                        c7414i3 = r25;
                        c7414i4 = r26;
                        i14 = 0;
                        i15 = 8;
                        c9 = 1;
                        i16 = 1;
                    }
                    if (this.f33432u == 2) {
                        i17 = i14;
                    } else {
                        i17 = i16;
                    }
                    if (i17 == 0) {
                    }
                    if (!z13) {
                        c7409d2 = c7409d;
                    } else if (this.f33366F == 1) {
                        c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                        c7409d2 = c7409d;
                    } else {
                        c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                        c7409d2 = c7409d;
                    }
                    if (this.f33387V.m35662o()) {
                        c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
                    }
                    this.f33422p = false;
                    this.f33424q = false;
                }
                if (bVar5 == bVar4 && i29 == i19) {
                    this.f33366F = 1;
                    if (i25 == -1) {
                        this.f33368G = 1.0f / f9;
                    }
                    i8 = (int) (this.f33368G * i21);
                    if (bVar3 != bVar4) {
                        i10 = 4;
                    }
                    int[] iArr3 = this.f33440y;
                    iArr3[0] = i9;
                    iArr3[1] = i10;
                    this.f33406h = z13;
                    if (z13) {
                        int i38 = this.f33366F;
                        i11 = -1;
                        if (i38 != 0) {
                        }
                        if (z13) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        bVar = this.f33391Z[0];
                        bVar2 = b.WRAP_CONTENT;
                        if (bVar == bVar2) {
                            z15 = false;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            i12 = 0;
                        } else {
                            i12 = i26;
                        }
                        boolean z219 = !this.f33387V.m35662o();
                        boolean[] zArr6 = this.f33390Y;
                        boolean z2110 = zArr6[0];
                        boolean z2111 = zArr6[1];
                        if (this.f33430t != 2) {
                            i13 = i9;
                            z16 = z10;
                        } else {
                            i13 = i9;
                            z16 = z10;
                        }
                        if (z8) {
                            c7414i2 = r24;
                            c7414i3 = r25;
                            c7414i4 = r26;
                            i14 = 0;
                            i15 = 8;
                            c9 = 1;
                            i16 = 1;
                        } else {
                            c7414i2 = r24;
                            c7414i3 = r25;
                            c7414i4 = r26;
                            i14 = 0;
                            i15 = 8;
                            c9 = 1;
                            i16 = 1;
                        }
                        if (this.f33432u == 2) {
                            i17 = i14;
                        } else {
                            i17 = i16;
                        }
                        if (i17 == 0) {
                        }
                        if (!z13) {
                            c7409d2 = c7409d;
                        } else if (this.f33366F == 1) {
                            c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                            c7409d2 = c7409d;
                        } else {
                            c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                            c7409d2 = c7409d;
                        }
                        if (this.f33387V.m35662o()) {
                            c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
                        }
                        this.f33422p = false;
                        this.f33424q = false;
                    }
                    i11 = -1;
                    if (z13) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    bVar = this.f33391Z[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        i12 = 0;
                    } else {
                        i12 = i26;
                    }
                    boolean z2112 = !this.f33387V.m35662o();
                    boolean[] zArr7 = this.f33390Y;
                    boolean z2113 = zArr7[0];
                    boolean z2114 = zArr7[1];
                    if (this.f33430t != 2) {
                        i13 = i9;
                        z16 = z10;
                    } else {
                        i13 = i9;
                        z16 = z10;
                    }
                    if (z8) {
                        c7414i2 = r24;
                        c7414i3 = r25;
                        c7414i4 = r26;
                        i14 = 0;
                        i15 = 8;
                        c9 = 1;
                        i16 = 1;
                    } else {
                        c7414i2 = r24;
                        c7414i3 = r25;
                        c7414i4 = r26;
                        i14 = 0;
                        i15 = 8;
                        c9 = 1;
                        i16 = 1;
                    }
                    if (this.f33432u == 2) {
                        i17 = i14;
                    } else {
                        i17 = i16;
                    }
                    if (i17 == 0) {
                    }
                    if (!z13) {
                        c7409d2 = c7409d;
                    } else if (this.f33366F == 1) {
                        c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                        c7409d2 = c7409d;
                    } else {
                        c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                        c7409d2 = c7409d;
                    }
                    if (this.f33387V.m35662o()) {
                        c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
                    }
                    this.f33422p = false;
                    this.f33424q = false;
                }
                i10 = i29;
                z13 = true;
                int[] iArr4 = this.f33440y;
                iArr4[0] = i9;
                iArr4[1] = i10;
                this.f33406h = z13;
                if (z13) {
                    int i39 = this.f33366F;
                    i11 = -1;
                    if (i39 != 0) {
                    }
                    if (z13) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    bVar = this.f33391Z[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        i12 = 0;
                    } else {
                        i12 = i26;
                    }
                    boolean z2115 = !this.f33387V.m35662o();
                    boolean[] zArr8 = this.f33390Y;
                    boolean z2116 = zArr8[0];
                    boolean z2117 = zArr8[1];
                    if (this.f33430t != 2) {
                        i13 = i9;
                        z16 = z10;
                    } else {
                        i13 = i9;
                        z16 = z10;
                    }
                    if (z8) {
                        c7414i2 = r24;
                        c7414i3 = r25;
                        c7414i4 = r26;
                        i14 = 0;
                        i15 = 8;
                        c9 = 1;
                        i16 = 1;
                    } else {
                        c7414i2 = r24;
                        c7414i3 = r25;
                        c7414i4 = r26;
                        i14 = 0;
                        i15 = 8;
                        c9 = 1;
                        i16 = 1;
                    }
                    if (this.f33432u == 2) {
                        i17 = i14;
                    } else {
                        i17 = i16;
                    }
                    if (i17 == 0) {
                    }
                    if (!z13) {
                        c7409d2 = c7409d;
                    } else if (this.f33366F == 1) {
                        c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                        c7409d2 = c7409d;
                    } else {
                        c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                        c7409d2 = c7409d;
                    }
                    if (this.f33387V.m35662o()) {
                        c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
                    }
                    this.f33422p = false;
                    this.f33424q = false;
                }
                i11 = -1;
                if (z13) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                bVar = this.f33391Z[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                if (z15) {
                    i12 = 0;
                } else {
                    i12 = i26;
                }
                boolean z2118 = !this.f33387V.m35662o();
                boolean[] zArr9 = this.f33390Y;
                boolean z2119 = zArr9[0];
                boolean z21110 = zArr9[1];
                if (this.f33430t != 2) {
                    i13 = i9;
                    z16 = z10;
                } else {
                    i13 = i9;
                    z16 = z10;
                }
                if (z8) {
                    c7414i2 = r24;
                    c7414i3 = r25;
                    c7414i4 = r26;
                    i14 = 0;
                    i15 = 8;
                    c9 = 1;
                    i16 = 1;
                } else {
                    c7414i2 = r24;
                    c7414i3 = r25;
                    c7414i4 = r26;
                    i14 = 0;
                    i15 = 8;
                    c9 = 1;
                    i16 = 1;
                }
                if (this.f33432u == 2) {
                    i17 = i14;
                } else {
                    i17 = i16;
                }
                if (i17 == 0) {
                }
                if (!z13) {
                    c7409d2 = c7409d;
                } else if (this.f33366F == 1) {
                    c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                    c7409d2 = c7409d;
                } else {
                    c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                    c7409d2 = c7409d;
                }
                if (this.f33387V.m35662o()) {
                    c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
                }
                this.f33422p = false;
                this.f33424q = false;
            }
            z13 = false;
            int[] iArr5 = this.f33440y;
            iArr5[0] = i9;
            iArr5[1] = i10;
            this.f33406h = z13;
            if (z13) {
                int i310 = this.f33366F;
                i11 = -1;
                if (i310 != 0) {
                }
                if (z13) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                bVar = this.f33391Z[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                if (z15) {
                    i12 = 0;
                } else {
                    i12 = i26;
                }
                boolean z21111 = !this.f33387V.m35662o();
                boolean[] zArr10 = this.f33390Y;
                boolean z21112 = zArr10[0];
                boolean z21113 = zArr10[1];
                if (this.f33430t != 2) {
                    i13 = i9;
                    z16 = z10;
                } else {
                    i13 = i9;
                    z16 = z10;
                }
                if (z8) {
                    c7414i2 = r24;
                    c7414i3 = r25;
                    c7414i4 = r26;
                    i14 = 0;
                    i15 = 8;
                    c9 = 1;
                    i16 = 1;
                } else {
                    c7414i2 = r24;
                    c7414i3 = r25;
                    c7414i4 = r26;
                    i14 = 0;
                    i15 = 8;
                    c9 = 1;
                    i16 = 1;
                }
                if (this.f33432u == 2) {
                    i17 = i14;
                } else {
                    i17 = i16;
                }
                if (i17 == 0) {
                }
                if (!z13) {
                    c7409d2 = c7409d;
                } else if (this.f33366F == 1) {
                    c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                    c7409d2 = c7409d;
                } else {
                    c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                    c7409d2 = c7409d;
                }
                if (this.f33387V.m35662o()) {
                    c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
                }
                this.f33422p = false;
                this.f33424q = false;
            }
            i11 = -1;
            if (z13) {
                z14 = false;
            } else {
                z14 = false;
            }
            bVar = this.f33391Z[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z15 = false;
            } else {
                z15 = false;
            }
            if (z15) {
                i12 = 0;
            } else {
                i12 = i26;
            }
            boolean z21114 = !this.f33387V.m35662o();
            boolean[] zArr11 = this.f33390Y;
            boolean z21115 = zArr11[0];
            boolean z21116 = zArr11[1];
            if (this.f33430t != 2) {
                i13 = i9;
                z16 = z10;
            } else {
                i13 = i9;
                z16 = z10;
            }
            if (z8) {
                c7414i2 = r24;
                c7414i3 = r25;
                c7414i4 = r26;
                i14 = 0;
                i15 = 8;
                c9 = 1;
                i16 = 1;
            } else {
                c7414i2 = r24;
                c7414i3 = r25;
                c7414i4 = r26;
                i14 = 0;
                i15 = 8;
                c9 = 1;
                i16 = 1;
            }
            if (this.f33432u == 2) {
                i17 = i14;
            } else {
                i17 = i16;
            }
            if (i17 == 0) {
            }
            if (!z13) {
                c7409d2 = c7409d;
            } else if (this.f33366F == 1) {
                c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                c7409d2 = c7409d;
            } else {
                c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                c7409d2 = c7409d;
            }
            if (this.f33387V.m35662o()) {
                c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
            }
            this.f33422p = false;
            this.f33424q = false;
        }
        i8 = i24;
        c7414i = c7414iM34900q2;
        i9 = i27;
        i10 = i28;
        z13 = false;
        int[] iArr6 = this.f33440y;
        iArr6[0] = i9;
        iArr6[1] = i10;
        this.f33406h = z13;
        if (z13) {
            int i311 = this.f33366F;
            i11 = -1;
            if (i311 != 0) {
            }
            if (z13) {
                z14 = false;
            } else {
                z14 = false;
            }
            bVar = this.f33391Z[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
                z15 = false;
            } else {
                z15 = false;
            }
            if (z15) {
                i12 = 0;
            } else {
                i12 = i26;
            }
            boolean z21117 = !this.f33387V.m35662o();
            boolean[] zArr12 = this.f33390Y;
            boolean z21118 = zArr12[0];
            boolean z21119 = zArr12[1];
            if (this.f33430t != 2) {
                i13 = i9;
                z16 = z10;
            } else {
                i13 = i9;
                z16 = z10;
            }
            if (z8) {
                c7414i2 = r24;
                c7414i3 = r25;
                c7414i4 = r26;
                i14 = 0;
                i15 = 8;
                c9 = 1;
                i16 = 1;
            } else {
                c7414i2 = r24;
                c7414i3 = r25;
                c7414i4 = r26;
                i14 = 0;
                i15 = 8;
                c9 = 1;
                i16 = 1;
            }
            if (this.f33432u == 2) {
                i17 = i14;
            } else {
                i17 = i16;
            }
            if (i17 == 0) {
            }
            if (!z13) {
                c7409d2 = c7409d;
            } else if (this.f33366F == 1) {
                c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
                c7409d2 = c7409d;
            } else {
                c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
                c7409d2 = c7409d;
            }
            if (this.f33387V.m35662o()) {
                c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
            }
            this.f33422p = false;
            this.f33424q = false;
        }
        i11 = -1;
        if (z13) {
            z14 = false;
        } else {
            z14 = false;
        }
        bVar = this.f33391Z[0];
        bVar2 = b.WRAP_CONTENT;
        if (bVar == bVar2) {
            z15 = false;
        } else {
            z15 = false;
        }
        if (z15) {
            i12 = 0;
        } else {
            i12 = i26;
        }
        boolean z211110 = !this.f33387V.m35662o();
        boolean[] zArr13 = this.f33390Y;
        boolean z211111 = zArr13[0];
        boolean z211112 = zArr13[1];
        if (this.f33430t != 2) {
            i13 = i9;
            z16 = z10;
        } else {
            i13 = i9;
            z16 = z10;
        }
        if (z8) {
            c7414i2 = r24;
            c7414i3 = r25;
            c7414i4 = r26;
            i14 = 0;
            i15 = 8;
            c9 = 1;
            i16 = 1;
        } else {
            c7414i2 = r24;
            c7414i3 = r25;
            c7414i4 = r26;
            i14 = 0;
            i15 = 8;
            c9 = 1;
            i16 = 1;
        }
        if (this.f33432u == 2) {
            i17 = i14;
        } else {
            i17 = i16;
        }
        if (i17 == 0) {
        }
        if (!z13) {
            c7409d2 = c7409d;
        } else if (this.f33366F == 1) {
            c7409d.m34896k(c7414i3, c7414i2, c7414i, c7414iM34900q, this.f33368G, 8);
            c7409d2 = c7409d;
        } else {
            c7409d.m34896k(c7414i, c7414iM34900q, c7414i3, c7414i2, this.f33368G, 8);
            c7409d2 = c7409d;
        }
        if (this.f33387V.m35662o()) {
            c7409d2.m34887b(this, this.f33387V.m35657j().m35655h(), (float) Math.toRadians(this.f33372I + 90.0f), this.f33387V.m35653f());
        }
        this.f33422p = false;
        this.f33424q = false;
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m35741g0() {
        return this.f33426r;
    }

    /* JADX INFO: renamed from: g1 */
    public void m35742g1(int i8, int i9) {
        this.f33405g0 = i8;
        int i10 = i9 - i8;
        this.f33397c0 = i10;
        int i11 = this.f33419n0;
        if (i10 < i11) {
            this.f33397c0 = i11;
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean mo35634h() {
        return this.f33429s0 != 8;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m35743h0(int i8) {
        return this.f33390Y[i8];
    }

    /* JADX INFO: renamed from: h1 */
    public void m35744h1(b bVar) {
        this.f33391Z[1] = bVar;
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m35745i0() {
        C7740d c7740d = this.f33380O;
        C7740d c7740d2 = c7740d.f33341f;
        if (c7740d2 != null && c7740d2.f33341f == c7740d) {
            return true;
        }
        C7740d c7740d3 = this.f33382Q;
        C7740d c7740d4 = c7740d3.f33341f;
        return c7740d4 != null && c7740d4.f33341f == c7740d3;
    }

    /* JADX INFO: renamed from: i1 */
    public void m35746i1(int i8, int i9, int i10, float f9) {
        this.f33438x = i8;
        this.f33360C = i9;
        if (i10 == Integer.MAX_VALUE) {
            i10 = 0;
        }
        this.f33362D = i10;
        this.f33364E = f9;
        if (f9 <= 0.0f || f9 >= 1.0f || i8 != 0) {
            return;
        }
        this.f33438x = 2;
    }

    /* JADX INFO: renamed from: j */
    public void m35747j(C7740d.a aVar, C7741e c7741e, C7740d.a aVar2, int i8) {
        C7740d.a aVar3;
        C7740d.a aVar4;
        boolean z8;
        C7740d.a aVar5 = C7740d.a.CENTER;
        if (aVar == aVar5) {
            if (aVar2 != aVar5) {
                C7740d.a aVar6 = C7740d.a.LEFT;
                if (aVar2 == aVar6 || aVar2 == C7740d.a.RIGHT) {
                    m35747j(aVar6, c7741e, aVar2, 0);
                    m35747j(C7740d.a.RIGHT, c7741e, aVar2, 0);
                    mo35761o(aVar5).m35648a(c7741e.mo35761o(aVar2), 0);
                    return;
                }
                C7740d.a aVar7 = C7740d.a.TOP;
                if (aVar2 == aVar7 || aVar2 == C7740d.a.BOTTOM) {
                    m35747j(aVar7, c7741e, aVar2, 0);
                    m35747j(C7740d.a.BOTTOM, c7741e, aVar2, 0);
                    mo35761o(aVar5).m35648a(c7741e.mo35761o(aVar2), 0);
                    return;
                }
                return;
            }
            C7740d.a aVar8 = C7740d.a.LEFT;
            C7740d c7740dMo35761o = mo35761o(aVar8);
            C7740d.a aVar9 = C7740d.a.RIGHT;
            C7740d c7740dMo35761o2 = mo35761o(aVar9);
            C7740d.a aVar10 = C7740d.a.TOP;
            C7740d c7740dMo35761o3 = mo35761o(aVar10);
            C7740d.a aVar11 = C7740d.a.BOTTOM;
            C7740d c7740dMo35761o4 = mo35761o(aVar11);
            boolean z9 = true;
            if ((c7740dMo35761o == null || !c7740dMo35761o.m35662o()) && (c7740dMo35761o2 == null || !c7740dMo35761o2.m35662o())) {
                m35747j(aVar8, c7741e, aVar8, 0);
                m35747j(aVar9, c7741e, aVar9, 0);
                z8 = true;
            } else {
                z8 = false;
            }
            if ((c7740dMo35761o3 == null || !c7740dMo35761o3.m35662o()) && (c7740dMo35761o4 == null || !c7740dMo35761o4.m35662o())) {
                m35747j(aVar10, c7741e, aVar10, 0);
                m35747j(aVar11, c7741e, aVar11, 0);
            } else {
                z9 = false;
            }
            if (z8 && z9) {
                mo35761o(aVar5).m35648a(c7741e.mo35761o(aVar5), 0);
                return;
            }
            if (z8) {
                C7740d.a aVar12 = C7740d.a.CENTER_X;
                mo35761o(aVar12).m35648a(c7741e.mo35761o(aVar12), 0);
                return;
            } else {
                if (z9) {
                    C7740d.a aVar13 = C7740d.a.CENTER_Y;
                    mo35761o(aVar13).m35648a(c7741e.mo35761o(aVar13), 0);
                    return;
                }
                return;
            }
        }
        C7740d.a aVar14 = C7740d.a.CENTER_X;
        if (aVar == aVar14 && (aVar2 == (aVar4 = C7740d.a.LEFT) || aVar2 == C7740d.a.RIGHT)) {
            C7740d c7740dMo35761o5 = mo35761o(aVar4);
            C7740d c7740dMo35761o6 = c7741e.mo35761o(aVar2);
            C7740d c7740dMo35761o7 = mo35761o(C7740d.a.RIGHT);
            c7740dMo35761o5.m35648a(c7740dMo35761o6, 0);
            c7740dMo35761o7.m35648a(c7740dMo35761o6, 0);
            mo35761o(aVar14).m35648a(c7740dMo35761o6, 0);
            return;
        }
        C7740d.a aVar15 = C7740d.a.CENTER_Y;
        if (aVar == aVar15 && (aVar2 == (aVar3 = C7740d.a.TOP) || aVar2 == C7740d.a.BOTTOM)) {
            C7740d c7740dMo35761o8 = c7741e.mo35761o(aVar2);
            mo35761o(aVar3).m35648a(c7740dMo35761o8, 0);
            mo35761o(C7740d.a.BOTTOM).m35648a(c7740dMo35761o8, 0);
            mo35761o(aVar15).m35648a(c7740dMo35761o8, 0);
            return;
        }
        if (aVar == aVar14 && aVar2 == aVar14) {
            C7740d.a aVar16 = C7740d.a.LEFT;
            mo35761o(aVar16).m35648a(c7741e.mo35761o(aVar16), 0);
            C7740d.a aVar17 = C7740d.a.RIGHT;
            mo35761o(aVar17).m35648a(c7741e.mo35761o(aVar17), 0);
            mo35761o(aVar14).m35648a(c7741e.mo35761o(aVar2), 0);
            return;
        }
        if (aVar == aVar15 && aVar2 == aVar15) {
            C7740d.a aVar18 = C7740d.a.TOP;
            mo35761o(aVar18).m35648a(c7741e.mo35761o(aVar18), 0);
            C7740d.a aVar19 = C7740d.a.BOTTOM;
            mo35761o(aVar19).m35648a(c7741e.mo35761o(aVar19), 0);
            mo35761o(aVar15).m35648a(c7741e.mo35761o(aVar2), 0);
            return;
        }
        C7740d c7740dMo35761o9 = mo35761o(aVar);
        C7740d c7740dMo35761o10 = c7741e.mo35761o(aVar2);
        if (c7740dMo35761o9.m35663p(c7740dMo35761o10)) {
            C7740d.a aVar20 = C7740d.a.BASELINE;
            if (aVar == aVar20) {
                C7740d c7740dMo35761o11 = mo35761o(C7740d.a.TOP);
                C7740d c7740dMo35761o12 = mo35761o(C7740d.a.BOTTOM);
                if (c7740dMo35761o11 != null) {
                    c7740dMo35761o11.m35664q();
                }
                if (c7740dMo35761o12 != null) {
                    c7740dMo35761o12.m35664q();
                }
            } else if (aVar == C7740d.a.TOP || aVar == C7740d.a.BOTTOM) {
                C7740d c7740dMo35761o13 = mo35761o(aVar20);
                if (c7740dMo35761o13 != null) {
                    c7740dMo35761o13.m35664q();
                }
                C7740d c7740dMo35761o14 = mo35761o(aVar5);
                if (c7740dMo35761o14.m35657j() != c7740dMo35761o10) {
                    c7740dMo35761o14.m35664q();
                }
                C7740d c7740dM35654g = mo35761o(aVar).m35654g();
                C7740d c7740dMo35761o15 = mo35761o(aVar15);
                if (c7740dMo35761o15.m35662o()) {
                    c7740dM35654g.m35664q();
                    c7740dMo35761o15.m35664q();
                }
            } else if (aVar == C7740d.a.LEFT || aVar == C7740d.a.RIGHT) {
                C7740d c7740dMo35761o16 = mo35761o(aVar5);
                if (c7740dMo35761o16.m35657j() != c7740dMo35761o10) {
                    c7740dMo35761o16.m35664q();
                }
                C7740d c7740dM35654g2 = mo35761o(aVar).m35654g();
                C7740d c7740dMo35761o17 = mo35761o(aVar14);
                if (c7740dMo35761o17.m35662o()) {
                    c7740dM35654g2.m35664q();
                    c7740dMo35761o17.m35664q();
                }
            }
            c7740dMo35761o9.m35648a(c7740dMo35761o10, i8);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m35748j0() {
        return this.f33376K;
    }

    /* JADX INFO: renamed from: j1 */
    public void m35749j1(float f9) {
        this.f33363D0[1] = f9;
    }

    /* JADX INFO: renamed from: k */
    public void m35750k(C7740d c7740d, C7740d c7740d2, int i8) {
        if (c7740d.m35655h() == this) {
            m35747j(c7740d.m35658k(), c7740d2.m35655h(), c7740d2.m35658k(), i8);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m35751k0() {
        C7740d c7740d = this.f33381P;
        C7740d c7740d2 = c7740d.f33341f;
        if (c7740d2 != null && c7740d2.f33341f == c7740d) {
            return true;
        }
        C7740d c7740d3 = this.f33383R;
        C7740d c7740d4 = c7740d3.f33341f;
        return c7740d4 != null && c7740d4.f33341f == c7740d3;
    }

    /* JADX INFO: renamed from: k1 */
    public void m35752k1(int i8) {
        this.f33429s0 = i8;
    }

    /* JADX INFO: renamed from: l */
    public void m35753l(C7741e c7741e, float f9, int i8) {
        C7740d.a aVar = C7740d.a.CENTER;
        m35737e0(aVar, c7741e, aVar, i8, 0);
        this.f33372I = f9;
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m35754l0() {
        return this.f33377L;
    }

    /* JADX INFO: renamed from: l1 */
    public void m35755l1(int i8) {
        this.f33395b0 = i8;
        int i9 = this.f33417m0;
        if (i8 < i9) {
            this.f33395b0 = i9;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m35756m(C7409d c7409d) {
        c7409d.m34900q(this.f33380O);
        c7409d.m34900q(this.f33381P);
        c7409d.m34900q(this.f33382Q);
        c7409d.m34900q(this.f33383R);
        if (this.f33415l0 > 0) {
            c7409d.m34900q(this.f33384S);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m35757m0() {
        return this.f33408i && this.f33429s0 != 8;
    }

    /* JADX INFO: renamed from: m1 */
    public void m35758m1(int i8) {
        if (i8 < 0 || i8 > 3) {
            return;
        }
        this.f33434v = i8;
    }

    /* JADX INFO: renamed from: n */
    public void m35759n() {
        if (this.f33400e == null) {
            this.f33400e = new C7838l(this);
        }
        if (this.f33402f == null) {
            this.f33402f = new C7840n(this);
        }
    }

    /* JADX INFO: renamed from: n0 */
    public boolean mo35635n0() {
        if (this.f33422p) {
            return true;
        }
        return this.f33380O.m35661n() && this.f33382Q.m35661n();
    }

    /* JADX INFO: renamed from: n1 */
    public void m35760n1(int i8) {
        this.f33403f0 = i8;
    }

    /* JADX INFO: renamed from: o */
    public C7740d mo35761o(C7740d.a aVar) {
        switch (a.f33444a[aVar.ordinal()]) {
            case 1:
                return this.f33380O;
            case 2:
                return this.f33381P;
            case 3:
                return this.f33382Q;
            case 4:
                return this.f33383R;
            case 5:
                return this.f33384S;
            case 6:
                return this.f33387V;
            case 7:
                return this.f33385T;
            case 8:
                return this.f33386U;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return null;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    /* JADX INFO: renamed from: o0 */
    public boolean mo35636o0() {
        if (this.f33424q) {
            return true;
        }
        return this.f33381P.m35661n() && this.f33383R.m35661n();
    }

    /* JADX INFO: renamed from: o1 */
    public void m35762o1(int i8) {
        this.f33405g0 = i8;
    }

    /* JADX INFO: renamed from: p */
    public int m35763p() {
        return this.f33415l0;
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m35764p0() {
        return this.f33428s;
    }

    /* JADX INFO: renamed from: p1 */
    public void m35765p1(boolean z8, boolean z9, boolean z10, boolean z11) {
        if (this.f33366F == -1) {
            if (z10 && !z11) {
                this.f33366F = 0;
            } else if (!z10 && z11) {
                this.f33366F = 1;
                if (this.f33401e0 == -1) {
                    this.f33368G = 1.0f / this.f33368G;
                }
            }
        }
        if (this.f33366F == 0 && (!this.f33381P.m35662o() || !this.f33383R.m35662o())) {
            this.f33366F = 1;
        } else if (this.f33366F == 1 && (!this.f33380O.m35662o() || !this.f33382Q.m35662o())) {
            this.f33366F = 0;
        }
        if (this.f33366F == -1 && (!this.f33381P.m35662o() || !this.f33383R.m35662o() || !this.f33380O.m35662o() || !this.f33382Q.m35662o())) {
            if (this.f33381P.m35662o() && this.f33383R.m35662o()) {
                this.f33366F = 0;
            } else if (this.f33380O.m35662o() && this.f33382Q.m35662o()) {
                this.f33368G = 1.0f / this.f33368G;
                this.f33366F = 1;
            }
        }
        if (this.f33366F == -1) {
            int i8 = this.f33442z;
            if (i8 > 0 && this.f33360C == 0) {
                this.f33366F = 0;
            } else {
                if (i8 != 0 || this.f33360C <= 0) {
                    return;
                }
                this.f33368G = 1.0f / this.f33368G;
                this.f33366F = 1;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public float m35766q(int i8) {
        if (i8 == 0) {
            return this.f33421o0;
        }
        if (i8 == 1) {
            return this.f33423p0;
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: q0 */
    public void m35767q0() {
        this.f33426r = true;
    }

    /* JADX INFO: renamed from: q1 */
    public void mo35768q1(boolean z8, boolean z9) {
        int i8;
        int i9;
        boolean zM36592k = z8 & this.f33400e.m36592k();
        boolean zM36592k2 = z9 & this.f33402f.m36592k();
        C7838l c7838l = this.f33400e;
        int i10 = c7838l.f34172h.f34119g;
        C7840n c7840n = this.f33402f;
        int i11 = c7840n.f34172h.f34119g;
        int i12 = c7838l.f34173i.f34119g;
        int i13 = c7840n.f34173i.f34119g;
        int i14 = i13 - i11;
        if (i12 - i10 < 0 || i14 < 0 || i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE || i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE) {
            i12 = 0;
            i10 = 0;
            i13 = 0;
            i11 = 0;
        }
        int i15 = i12 - i10;
        int i16 = i13 - i11;
        if (zM36592k) {
            this.f33403f0 = i10;
        }
        if (zM36592k2) {
            this.f33405g0 = i11;
        }
        if (this.f33429s0 == 8) {
            this.f33395b0 = 0;
            this.f33397c0 = 0;
            return;
        }
        if (zM36592k) {
            if (this.f33391Z[0] == b.FIXED && i15 < (i9 = this.f33395b0)) {
                i15 = i9;
            }
            this.f33395b0 = i15;
            int i17 = this.f33417m0;
            if (i15 < i17) {
                this.f33395b0 = i17;
            }
        }
        if (zM36592k2) {
            if (this.f33391Z[1] == b.FIXED && i16 < (i8 = this.f33397c0)) {
                i16 = i8;
            }
            this.f33397c0 = i16;
            int i18 = this.f33419n0;
            if (i16 < i18) {
                this.f33397c0 = i18;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public int m35769r() {
        return m35724Y() + this.f33397c0;
    }

    /* JADX INFO: renamed from: r0 */
    public void m35770r0() {
        this.f33428s = true;
    }

    /* JADX INFO: renamed from: r1 */
    public void mo35771r1(C7409d c7409d, boolean z8) {
        C7840n c7840n;
        C7838l c7838l;
        int iM34905y = c7409d.m34905y(this.f33380O);
        int iM34905y2 = c7409d.m34905y(this.f33381P);
        int iM34905y3 = c7409d.m34905y(this.f33382Q);
        int iM34905y4 = c7409d.m34905y(this.f33383R);
        if (z8 && (c7838l = this.f33400e) != null) {
            C7832f c7832f = c7838l.f34172h;
            if (c7832f.f34122j) {
                C7832f c7832f2 = c7838l.f34173i;
                if (c7832f2.f34122j) {
                    iM34905y = c7832f.f34119g;
                    iM34905y3 = c7832f2.f34119g;
                }
            }
        }
        if (z8 && (c7840n = this.f33402f) != null) {
            C7832f c7832f3 = c7840n.f34172h;
            if (c7832f3.f34122j) {
                C7832f c7832f4 = c7840n.f34173i;
                if (c7832f4.f34122j) {
                    iM34905y2 = c7832f3.f34119g;
                    iM34905y4 = c7832f4.f34119g;
                }
            }
        }
        int i8 = iM34905y4 - iM34905y2;
        if (iM34905y3 - iM34905y < 0 || i8 < 0 || iM34905y == Integer.MIN_VALUE || iM34905y == Integer.MAX_VALUE || iM34905y2 == Integer.MIN_VALUE || iM34905y2 == Integer.MAX_VALUE || iM34905y3 == Integer.MIN_VALUE || iM34905y3 == Integer.MAX_VALUE || iM34905y4 == Integer.MIN_VALUE || iM34905y4 == Integer.MAX_VALUE) {
            iM34905y = 0;
            iM34905y4 = 0;
            iM34905y2 = 0;
            iM34905y3 = 0;
        }
        m35699K0(iM34905y, iM34905y2, iM34905y3, iM34905y4);
    }

    /* JADX INFO: renamed from: s */
    public Object m35772s() {
        return this.f33425q0;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m35773s0() {
        b[] bVarArr = this.f33391Z;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    /* JADX INFO: renamed from: t */
    public String m35774t() {
        return this.f33433u0;
    }

    /* JADX INFO: renamed from: t0 */
    public void mo35775t0() {
        this.f33380O.m35664q();
        this.f33381P.m35664q();
        this.f33382Q.m35664q();
        this.f33383R.m35664q();
        this.f33384S.m35664q();
        this.f33385T.m35664q();
        this.f33386U.m35664q();
        this.f33387V.m35664q();
        this.f33393a0 = null;
        this.f33372I = Float.NaN;
        this.f33395b0 = 0;
        this.f33397c0 = 0;
        this.f33399d0 = 0.0f;
        this.f33401e0 = -1;
        this.f33403f0 = 0;
        this.f33405g0 = 0;
        this.f33411j0 = 0;
        this.f33413k0 = 0;
        this.f33415l0 = 0;
        this.f33417m0 = 0;
        this.f33419n0 = 0;
        float f9 = f33355K0;
        this.f33421o0 = f9;
        this.f33423p0 = f9;
        b[] bVarArr = this.f33391Z;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f33425q0 = null;
        this.f33427r0 = 0;
        this.f33429s0 = 0;
        this.f33435v0 = null;
        this.f33437w0 = false;
        this.f33439x0 = false;
        this.f33443z0 = 0;
        this.f33357A0 = 0;
        this.f33359B0 = false;
        this.f33361C0 = false;
        float[] fArr = this.f33363D0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f33430t = -1;
        this.f33432u = -1;
        int[] iArr = this.f33370H;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f33436w = 0;
        this.f33438x = 0;
        this.f33358B = 1.0f;
        this.f33364E = 1.0f;
        this.f33356A = Integer.MAX_VALUE;
        this.f33362D = Integer.MAX_VALUE;
        this.f33442z = 0;
        this.f33360C = 0;
        this.f33406h = false;
        this.f33366F = -1;
        this.f33368G = 1.0f;
        this.f33441y0 = false;
        boolean[] zArr = this.f33404g;
        zArr[0] = true;
        zArr[1] = true;
        this.f33377L = false;
        boolean[] zArr2 = this.f33390Y;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f33408i = true;
        int[] iArr2 = this.f33440y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f33414l = -1;
        this.f33416m = -1;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f33435v0 != null) {
            str = "type: " + this.f33435v0 + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f33433u0 != null) {
            str2 = "id: " + this.f33433u0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f33403f0);
        sb.append(", ");
        sb.append(this.f33405g0);
        sb.append(") - (");
        sb.append(this.f33395b0);
        sb.append(" x ");
        sb.append(this.f33397c0);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public b m35776u(int i8) {
        if (i8 == 0) {
            return m35679A();
        }
        if (i8 == 1) {
            return m35714T();
        }
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public void m35777u0() {
        C7741e c7741eM35698K = m35698K();
        if (c7741eM35698K != null && (c7741eM35698K instanceof C7742f) && ((C7742f) m35698K()).m35802N1()) {
            return;
        }
        int size = this.f33389X.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C7740d) this.f33389X.get(i8)).m35664q();
        }
    }

    /* JADX INFO: renamed from: v */
    public float m35778v() {
        return this.f33399d0;
    }

    /* JADX INFO: renamed from: v0 */
    public void m35779v0() {
        this.f33422p = false;
        this.f33424q = false;
        this.f33426r = false;
        this.f33428s = false;
        int size = this.f33389X.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C7740d) this.f33389X.get(i8)).m35665r();
        }
    }

    /* JADX INFO: renamed from: w */
    public int m35780w() {
        return this.f33401e0;
    }

    /* JADX INFO: renamed from: w0 */
    public void mo35781w0(C7408c c7408c) {
        this.f33380O.m35666s(c7408c);
        this.f33381P.m35666s(c7408c);
        this.f33382Q.m35666s(c7408c);
        this.f33383R.m35666s(c7408c);
        this.f33384S.m35666s(c7408c);
        this.f33387V.m35666s(c7408c);
        this.f33385T.m35666s(c7408c);
        this.f33386U.m35666s(c7408c);
    }

    /* JADX INFO: renamed from: x */
    public int m35782x() {
        if (this.f33429s0 == 8) {
            return 0;
        }
        return this.f33397c0;
    }

    /* JADX INFO: renamed from: y */
    public float m35783y() {
        return this.f33421o0;
    }

    /* JADX INFO: renamed from: z */
    public int m35784z() {
        return this.f33443z0;
    }
}
