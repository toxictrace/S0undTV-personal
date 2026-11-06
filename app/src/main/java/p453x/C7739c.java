package p453x;

import java.util.ArrayList;

/* JADX INFO: renamed from: x.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7739c {

    /* JADX INFO: renamed from: a */
    protected C7741e f33314a;

    /* JADX INFO: renamed from: b */
    protected C7741e f33315b;

    /* JADX INFO: renamed from: c */
    protected C7741e f33316c;

    /* JADX INFO: renamed from: d */
    protected C7741e f33317d;

    /* JADX INFO: renamed from: e */
    protected C7741e f33318e;

    /* JADX INFO: renamed from: f */
    protected C7741e f33319f;

    /* JADX INFO: renamed from: g */
    protected C7741e f33320g;

    /* JADX INFO: renamed from: h */
    protected ArrayList f33321h;

    /* JADX INFO: renamed from: i */
    protected int f33322i;

    /* JADX INFO: renamed from: j */
    protected int f33323j;

    /* JADX INFO: renamed from: k */
    protected float f33324k = 0.0f;

    /* JADX INFO: renamed from: l */
    int f33325l;

    /* JADX INFO: renamed from: m */
    int f33326m;

    /* JADX INFO: renamed from: n */
    int f33327n;

    /* JADX INFO: renamed from: o */
    boolean f33328o;

    /* JADX INFO: renamed from: p */
    private int f33329p;

    /* JADX INFO: renamed from: q */
    private boolean f33330q;

    /* JADX INFO: renamed from: r */
    protected boolean f33331r;

    /* JADX INFO: renamed from: s */
    protected boolean f33332s;

    /* JADX INFO: renamed from: t */
    protected boolean f33333t;

    /* JADX INFO: renamed from: u */
    protected boolean f33334u;

    /* JADX INFO: renamed from: v */
    private boolean f33335v;

    public C7739c(C7741e c7741e, int i8, boolean z8) {
        this.f33314a = c7741e;
        this.f33329p = i8;
        this.f33330q = z8;
    }

    /* JADX INFO: renamed from: b */
    private void m35645b() {
        int i8 = this.f33329p * 2;
        C7741e c7741e = this.f33314a;
        this.f33328o = true;
        C7741e c7741e2 = c7741e;
        boolean z8 = false;
        while (!z8) {
            this.f33322i++;
            C7741e[] c7741eArr = c7741e.f33367F0;
            int i9 = this.f33329p;
            C7741e c7741e3 = null;
            c7741eArr[i9] = null;
            c7741e.f33365E0[i9] = null;
            if (c7741e.m35718V() != 8) {
                this.f33325l++;
                C7741e.b bVarM35776u = c7741e.m35776u(this.f33329p);
                C7741e.b bVar = C7741e.b.MATCH_CONSTRAINT;
                if (bVarM35776u != bVar) {
                    this.f33326m += c7741e.m35686E(this.f33329p);
                }
                int iM35653f = this.f33326m + c7741e.f33388W[i8].m35653f();
                this.f33326m = iM35653f;
                int i10 = i8 + 1;
                this.f33326m = iM35653f + c7741e.f33388W[i10].m35653f();
                int iM35653f2 = this.f33327n + c7741e.f33388W[i8].m35653f();
                this.f33327n = iM35653f2;
                this.f33327n = iM35653f2 + c7741e.f33388W[i10].m35653f();
                if (this.f33315b == null) {
                    this.f33315b = c7741e;
                }
                this.f33317d = c7741e;
                C7741e.b[] bVarArr = c7741e.f33391Z;
                int i11 = this.f33329p;
                if (bVarArr[i11] == bVar) {
                    int i12 = c7741e.f33440y[i11];
                    if (i12 == 0 || i12 == 3 || i12 == 2) {
                        this.f33323j++;
                        float f9 = c7741e.f33363D0[i11];
                        if (f9 > 0.0f) {
                            this.f33324k += f9;
                        }
                        if (m35646c(c7741e, i11)) {
                            if (f9 < 0.0f) {
                                this.f33331r = true;
                            } else {
                                this.f33332s = true;
                            }
                            if (this.f33321h == null) {
                                this.f33321h = new ArrayList();
                            }
                            this.f33321h.add(c7741e);
                        }
                        if (this.f33319f == null) {
                            this.f33319f = c7741e;
                        }
                        C7741e c7741e4 = this.f33320g;
                        if (c7741e4 != null) {
                            c7741e4.f33365E0[this.f33329p] = c7741e;
                        }
                        this.f33320g = c7741e;
                    }
                    if (this.f33329p == 0) {
                        if (c7741e.f33436w != 0 || c7741e.f33442z != 0 || c7741e.f33356A != 0) {
                            this.f33328o = false;
                        }
                    } else if (c7741e.f33438x != 0 || c7741e.f33360C != 0 || c7741e.f33362D != 0) {
                        this.f33328o = false;
                    }
                    if (c7741e.f33399d0 != 0.0f) {
                        this.f33328o = false;
                        this.f33334u = true;
                    }
                }
            }
            if (c7741e2 != c7741e) {
                c7741e2.f33367F0[this.f33329p] = c7741e;
            }
            C7740d c7740d = c7741e.f33388W[i8 + 1].f33341f;
            if (c7740d != null) {
                C7741e c7741e5 = c7740d.f33339d;
                C7740d c7740d2 = c7741e5.f33388W[i8].f33341f;
                if (c7740d2 != null && c7740d2.f33339d == c7741e) {
                    c7741e3 = c7741e5;
                }
            }
            if (c7741e3 == null) {
                c7741e3 = c7741e;
                z8 = true;
            }
            c7741e2 = c7741e;
            c7741e = c7741e3;
        }
        C7741e c7741e6 = this.f33315b;
        if (c7741e6 != null) {
            this.f33326m -= c7741e6.f33388W[i8].m35653f();
        }
        C7741e c7741e7 = this.f33317d;
        if (c7741e7 != null) {
            this.f33326m -= c7741e7.f33388W[i8 + 1].m35653f();
        }
        this.f33316c = c7741e;
        if (this.f33329p == 0 && this.f33330q) {
            this.f33318e = c7741e;
        } else {
            this.f33318e = this.f33314a;
        }
        this.f33333t = this.f33332s && this.f33331r;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m35646c(C7741e c7741e, int i8) {
        if (c7741e.m35718V() == 8 || c7741e.f33391Z[i8] != C7741e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i9 = c7741e.f33440y[i8];
        return i9 == 0 || i9 == 3;
    }

    /* JADX INFO: renamed from: a */
    public void m35647a() {
        if (!this.f33335v) {
            m35645b();
        }
        this.f33335v = true;
    }
}
