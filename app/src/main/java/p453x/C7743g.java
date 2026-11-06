package p453x;

import java.util.ArrayList;
import p426u.C7409d;

/* JADX INFO: renamed from: x.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7743g extends AbstractC7748l {

    /* JADX INFO: renamed from: x1 */
    private C7741e[] f33503x1;

    /* JADX INFO: renamed from: a1 */
    private int f33480a1 = -1;

    /* JADX INFO: renamed from: b1 */
    private int f33481b1 = -1;

    /* JADX INFO: renamed from: c1 */
    private int f33482c1 = -1;

    /* JADX INFO: renamed from: d1 */
    private int f33483d1 = -1;

    /* JADX INFO: renamed from: e1 */
    private int f33484e1 = -1;

    /* JADX INFO: renamed from: f1 */
    private int f33485f1 = -1;

    /* JADX INFO: renamed from: g1 */
    private float f33486g1 = 0.5f;

    /* JADX INFO: renamed from: h1 */
    private float f33487h1 = 0.5f;

    /* JADX INFO: renamed from: i1 */
    private float f33488i1 = 0.5f;

    /* JADX INFO: renamed from: j1 */
    private float f33489j1 = 0.5f;

    /* JADX INFO: renamed from: k1 */
    private float f33490k1 = 0.5f;

    /* JADX INFO: renamed from: l1 */
    private float f33491l1 = 0.5f;

    /* JADX INFO: renamed from: m1 */
    private int f33492m1 = 0;

    /* JADX INFO: renamed from: n1 */
    private int f33493n1 = 0;

    /* JADX INFO: renamed from: o1 */
    private int f33494o1 = 2;

    /* JADX INFO: renamed from: p1 */
    private int f33495p1 = 2;

    /* JADX INFO: renamed from: q1 */
    private int f33496q1 = 0;

    /* JADX INFO: renamed from: r1 */
    private int f33497r1 = -1;

    /* JADX INFO: renamed from: s1 */
    private int f33498s1 = 0;

    /* JADX INFO: renamed from: t1 */
    private ArrayList f33499t1 = new ArrayList();

    /* JADX INFO: renamed from: u1 */
    private C7741e[] f33500u1 = null;

    /* JADX INFO: renamed from: v1 */
    private C7741e[] f33501v1 = null;

    /* JADX INFO: renamed from: w1 */
    private int[] f33502w1 = null;

    /* JADX INFO: renamed from: y1 */
    private int f33504y1 = 0;

    /* JADX INFO: renamed from: x.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class a {

        /* JADX INFO: renamed from: a */
        private int f33505a;

        /* JADX INFO: renamed from: d */
        private C7740d f33508d;

        /* JADX INFO: renamed from: e */
        private C7740d f33509e;

        /* JADX INFO: renamed from: f */
        private C7740d f33510f;

        /* JADX INFO: renamed from: g */
        private C7740d f33511g;

        /* JADX INFO: renamed from: h */
        private int f33512h;

        /* JADX INFO: renamed from: i */
        private int f33513i;

        /* JADX INFO: renamed from: j */
        private int f33514j;

        /* JADX INFO: renamed from: k */
        private int f33515k;

        /* JADX INFO: renamed from: q */
        private int f33521q;

        /* JADX INFO: renamed from: b */
        private C7741e f33506b = null;

        /* JADX INFO: renamed from: c */
        int f33507c = 0;

        /* JADX INFO: renamed from: l */
        private int f33516l = 0;

        /* JADX INFO: renamed from: m */
        private int f33517m = 0;

        /* JADX INFO: renamed from: n */
        private int f33518n = 0;

        /* JADX INFO: renamed from: o */
        private int f33519o = 0;

        /* JADX INFO: renamed from: p */
        private int f33520p = 0;

        a(int i8, C7740d c7740d, C7740d c7740d2, C7740d c7740d3, C7740d c7740d4, int i9) {
            this.f33512h = 0;
            this.f33513i = 0;
            this.f33514j = 0;
            this.f33515k = 0;
            this.f33521q = 0;
            this.f33505a = i8;
            this.f33508d = c7740d;
            this.f33509e = c7740d2;
            this.f33510f = c7740d3;
            this.f33511g = c7740d4;
            this.f33512h = C7743g.this.m35894A1();
            this.f33513i = C7743g.this.m35896C1();
            this.f33514j = C7743g.this.m35895B1();
            this.f33515k = C7743g.this.m35914z1();
            this.f33521q = i9;
        }

        /* JADX INFO: renamed from: h */
        private void m35868h() {
            this.f33516l = 0;
            this.f33517m = 0;
            this.f33506b = null;
            this.f33507c = 0;
            int i8 = this.f33519o;
            for (int i9 = 0; i9 < i8 && this.f33518n + i9 < C7743g.this.f33504y1; i9++) {
                C7741e c7741e = C7743g.this.f33503x1[this.f33518n + i9];
                if (this.f33505a == 0) {
                    int iM35720W = c7741e.m35720W();
                    int i10 = C7743g.this.f33492m1;
                    if (c7741e.m35718V() == 8) {
                        i10 = 0;
                    }
                    this.f33516l += iM35720W + i10;
                    int iM35841l2 = C7743g.this.m35841l2(c7741e, this.f33521q);
                    if (this.f33506b == null || this.f33507c < iM35841l2) {
                        this.f33506b = c7741e;
                        this.f33507c = iM35841l2;
                        this.f33517m = iM35841l2;
                    }
                } else {
                    int iM35842m2 = C7743g.this.m35842m2(c7741e, this.f33521q);
                    int iM35841l3 = C7743g.this.m35841l2(c7741e, this.f33521q);
                    int i11 = C7743g.this.f33493n1;
                    if (c7741e.m35718V() == 8) {
                        i11 = 0;
                    }
                    this.f33517m += iM35841l3 + i11;
                    if (this.f33506b == null || this.f33507c < iM35842m2) {
                        this.f33506b = c7741e;
                        this.f33507c = iM35842m2;
                        this.f33516l = iM35842m2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m35869b(C7741e c7741e) {
            if (this.f33505a == 0) {
                int iM35842m2 = C7743g.this.m35842m2(c7741e, this.f33521q);
                if (c7741e.m35679A() == C7741e.b.MATCH_CONSTRAINT) {
                    this.f33520p++;
                    iM35842m2 = 0;
                }
                this.f33516l += iM35842m2 + (c7741e.m35718V() != 8 ? C7743g.this.f33492m1 : 0);
                int iM35841l2 = C7743g.this.m35841l2(c7741e, this.f33521q);
                if (this.f33506b == null || this.f33507c < iM35841l2) {
                    this.f33506b = c7741e;
                    this.f33507c = iM35841l2;
                    this.f33517m = iM35841l2;
                }
            } else {
                int iM35842m3 = C7743g.this.m35842m2(c7741e, this.f33521q);
                int iM35841l3 = C7743g.this.m35841l2(c7741e, this.f33521q);
                if (c7741e.m35714T() == C7741e.b.MATCH_CONSTRAINT) {
                    this.f33520p++;
                    iM35841l3 = 0;
                }
                this.f33517m += iM35841l3 + (c7741e.m35718V() != 8 ? C7743g.this.f33493n1 : 0);
                if (this.f33506b == null || this.f33507c < iM35842m3) {
                    this.f33506b = c7741e;
                    this.f33507c = iM35842m3;
                    this.f33516l = iM35842m3;
                }
            }
            this.f33519o++;
        }

        /* JADX INFO: renamed from: c */
        public void m35870c() {
            this.f33507c = 0;
            this.f33506b = null;
            this.f33516l = 0;
            this.f33517m = 0;
            this.f33518n = 0;
            this.f33519o = 0;
            this.f33520p = 0;
        }

        /* JADX INFO: renamed from: d */
        public void m35871d(boolean z8, int i8, boolean z9) {
            C7741e c7741e;
            int i9;
            char c9;
            float f9;
            float f10;
            int i10 = this.f33519o;
            for (int i11 = 0; i11 < i10 && this.f33518n + i11 < C7743g.this.f33504y1; i11++) {
                C7741e c7741e2 = C7743g.this.f33503x1[this.f33518n + i11];
                if (c7741e2 != null) {
                    c7741e2.m35777u0();
                }
            }
            if (i10 == 0 || this.f33506b == null) {
                return;
            }
            boolean z10 = z9 && i8 == 0;
            int i12 = -1;
            int i13 = -1;
            for (int i14 = 0; i14 < i10; i14++) {
                int i15 = z8 ? (i10 - 1) - i14 : i14;
                if (this.f33518n + i15 >= C7743g.this.f33504y1) {
                    break;
                }
                C7741e c7741e3 = C7743g.this.f33503x1[this.f33518n + i15];
                if (c7741e3 != null && c7741e3.m35718V() == 0) {
                    if (i12 == -1) {
                        i12 = i14;
                    }
                    i13 = i14;
                }
            }
            C7741e c7741e4 = null;
            if (this.f33505a != 0) {
                C7741e c7741e5 = this.f33506b;
                c7741e5.m35707O0(C7743g.this.f33480a1);
                int i16 = this.f33512h;
                if (i8 > 0) {
                    i16 += C7743g.this.f33492m1;
                }
                if (z8) {
                    c7741e5.f33382Q.m35648a(this.f33510f, i16);
                    if (z9) {
                        c7741e5.f33380O.m35648a(this.f33508d, this.f33514j);
                    }
                    if (i8 > 0) {
                        this.f33510f.f33339d.f33380O.m35648a(c7741e5.f33382Q, 0);
                    }
                } else {
                    c7741e5.f33380O.m35648a(this.f33508d, i16);
                    if (z9) {
                        c7741e5.f33382Q.m35648a(this.f33510f, this.f33514j);
                    }
                    if (i8 > 0) {
                        this.f33508d.f33339d.f33382Q.m35648a(c7741e5.f33380O, 0);
                    }
                }
                for (int i17 = 0; i17 < i10 && this.f33518n + i17 < C7743g.this.f33504y1; i17++) {
                    C7741e c7741e6 = C7743g.this.f33503x1[this.f33518n + i17];
                    if (c7741e6 != null) {
                        if (i17 == 0) {
                            c7741e6.m35750k(c7741e6.f33381P, this.f33509e, this.f33513i);
                            int i18 = C7743g.this.f33481b1;
                            float f11 = C7743g.this.f33487h1;
                            if (this.f33518n == 0 && C7743g.this.f33483d1 != -1) {
                                i18 = C7743g.this.f33483d1;
                                f11 = C7743g.this.f33489j1;
                            } else if (z9 && C7743g.this.f33485f1 != -1) {
                                i18 = C7743g.this.f33485f1;
                                f11 = C7743g.this.f33491l1;
                            }
                            c7741e6.m35740f1(i18);
                            c7741e6.m35738e1(f11);
                        }
                        if (i17 == i10 - 1) {
                            c7741e6.m35750k(c7741e6.f33383R, this.f33511g, this.f33515k);
                        }
                        if (c7741e4 != null) {
                            c7741e6.f33381P.m35648a(c7741e4.f33383R, C7743g.this.f33493n1);
                            if (i17 == i12) {
                                c7741e6.f33381P.m35668u(this.f33513i);
                            }
                            c7741e4.f33383R.m35648a(c7741e6.f33381P, 0);
                            if (i17 == i13 + 1) {
                                c7741e4.f33383R.m35668u(this.f33515k);
                            }
                        }
                        if (c7741e6 != c7741e5) {
                            if (z8) {
                                int i19 = C7743g.this.f33494o1;
                                if (i19 == 0) {
                                    c7741e6.f33382Q.m35648a(c7741e5.f33382Q, 0);
                                } else if (i19 == 1) {
                                    c7741e6.f33380O.m35648a(c7741e5.f33380O, 0);
                                } else if (i19 == 2) {
                                    c7741e6.f33380O.m35648a(c7741e5.f33380O, 0);
                                    c7741e6.f33382Q.m35648a(c7741e5.f33382Q, 0);
                                }
                            } else {
                                int i20 = C7743g.this.f33494o1;
                                if (i20 == 0) {
                                    c7741e6.f33380O.m35648a(c7741e5.f33380O, 0);
                                } else if (i20 == 1) {
                                    c7741e6.f33382Q.m35648a(c7741e5.f33382Q, 0);
                                } else if (i20 == 2) {
                                    if (z10) {
                                        c7741e6.f33380O.m35648a(this.f33508d, this.f33512h);
                                        c7741e6.f33382Q.m35648a(this.f33510f, this.f33514j);
                                    } else {
                                        c7741e6.f33380O.m35648a(c7741e5.f33380O, 0);
                                        c7741e6.f33382Q.m35648a(c7741e5.f33382Q, 0);
                                    }
                                }
                            }
                        }
                        c7741e4 = c7741e6;
                    }
                }
                return;
            }
            C7741e c7741e7 = this.f33506b;
            c7741e7.m35740f1(C7743g.this.f33481b1);
            int i21 = this.f33513i;
            if (i8 > 0) {
                i21 += C7743g.this.f33493n1;
            }
            c7741e7.f33381P.m35648a(this.f33509e, i21);
            if (z9) {
                c7741e7.f33383R.m35648a(this.f33511g, this.f33515k);
            }
            if (i8 > 0) {
                this.f33509e.f33339d.f33383R.m35648a(c7741e7.f33381P, 0);
            }
            char c10 = 3;
            if (C7743g.this.f33495p1 != 3 || c7741e7.m35726Z()) {
                c7741e = c7741e7;
                break;
            }
            int i22 = 0;
            while (true) {
                if (i22 < i10) {
                    int i23 = z8 ? (i10 - 1) - i22 : i22;
                    if (this.f33518n + i23 < C7743g.this.f33504y1) {
                        c7741e = C7743g.this.f33503x1[this.f33518n + i23];
                        if (c7741e.m35726Z()) {
                            break;
                        } else {
                            i22++;
                        }
                    }
                }
                c7741e = c7741e7;
                break;
            }
            int i24 = 0;
            while (i24 < i10) {
                int i25 = z8 ? (i10 - 1) - i24 : i24;
                if (this.f33518n + i25 >= C7743g.this.f33504y1) {
                    return;
                }
                C7741e c7741e8 = C7743g.this.f33503x1[this.f33518n + i25];
                if (c7741e8 == null) {
                    c7741e8 = c7741e4;
                    c9 = c10;
                } else {
                    if (i24 == 0) {
                        i9 = 1;
                        c7741e8.m35750k(c7741e8.f33380O, this.f33508d, this.f33512h);
                    } else {
                        i9 = 1;
                    }
                    if (i25 == 0) {
                        int i26 = C7743g.this.f33480a1;
                        float f12 = C7743g.this.f33486g1;
                        if (z8) {
                            f12 = 1.0f - f12;
                        }
                        if (this.f33518n == 0 && C7743g.this.f33482c1 != -1) {
                            i26 = C7743g.this.f33482c1;
                            if (z8) {
                                f10 = C7743g.this.f33488i1;
                                f9 = 1.0f - f10;
                            } else {
                                f9 = C7743g.this.f33488i1;
                            }
                            f12 = f9;
                        } else if (z9 && C7743g.this.f33484e1 != -1) {
                            i26 = C7743g.this.f33484e1;
                            if (z8) {
                                f10 = C7743g.this.f33490k1;
                                f9 = 1.0f - f10;
                            } else {
                                f9 = C7743g.this.f33490k1;
                            }
                            f12 = f9;
                        }
                        c7741e8.m35707O0(i26);
                        c7741e8.m35705N0(f12);
                    }
                    if (i24 == i10 - 1) {
                        c7741e8.m35750k(c7741e8.f33382Q, this.f33510f, this.f33514j);
                    }
                    if (c7741e4 != null) {
                        c7741e8.f33380O.m35648a(c7741e4.f33382Q, C7743g.this.f33492m1);
                        if (i24 == i12) {
                            c7741e8.f33380O.m35668u(this.f33512h);
                        }
                        c7741e4.f33382Q.m35648a(c7741e8.f33380O, 0);
                        if (i24 == i13 + 1) {
                            c7741e4.f33382Q.m35668u(this.f33514j);
                        }
                    }
                    if (c7741e8 != c7741e7) {
                        c9 = 3;
                        if (C7743g.this.f33495p1 == 3 && c7741e.m35726Z() && c7741e8 != c7741e && c7741e8.m35726Z()) {
                            c7741e8.f33384S.m35648a(c7741e.f33384S, 0);
                        } else {
                            int i27 = C7743g.this.f33495p1;
                            if (i27 == 0) {
                                c7741e8.f33381P.m35648a(c7741e7.f33381P, 0);
                            } else if (i27 == i9) {
                                c7741e8.f33383R.m35648a(c7741e7.f33383R, 0);
                            } else if (z10) {
                                c7741e8.f33381P.m35648a(this.f33509e, this.f33513i);
                                c7741e8.f33383R.m35648a(this.f33511g, this.f33515k);
                            } else {
                                c7741e8.f33381P.m35648a(c7741e7.f33381P, 0);
                                c7741e8.f33383R.m35648a(c7741e7.f33383R, 0);
                            }
                        }
                    } else {
                        c9 = 3;
                    }
                }
                i24++;
                c10 = c9;
                c7741e4 = c7741e8;
            }
        }

        /* JADX INFO: renamed from: e */
        public int m35872e() {
            return this.f33505a == 1 ? this.f33517m - C7743g.this.f33493n1 : this.f33517m;
        }

        /* JADX INFO: renamed from: f */
        public int m35873f() {
            return this.f33505a == 0 ? this.f33516l - C7743g.this.f33492m1 : this.f33516l;
        }

        /* JADX INFO: renamed from: g */
        public void m35874g(int i8) {
            int i9 = this.f33520p;
            if (i9 == 0) {
                return;
            }
            int i10 = this.f33519o;
            int i11 = i8 / i9;
            for (int i12 = 0; i12 < i10 && this.f33518n + i12 < C7743g.this.f33504y1; i12++) {
                C7741e c7741e = C7743g.this.f33503x1[this.f33518n + i12];
                if (this.f33505a == 0) {
                    if (c7741e != null && c7741e.m35679A() == C7741e.b.MATCH_CONSTRAINT && c7741e.f33436w == 0) {
                        C7743g.this.m35897E1(c7741e, C7741e.b.FIXED, i11, c7741e.m35714T(), c7741e.m35782x());
                    }
                } else if (c7741e != null && c7741e.m35714T() == C7741e.b.MATCH_CONSTRAINT && c7741e.f33438x == 0) {
                    int i13 = i11;
                    C7743g.this.m35897E1(c7741e, c7741e.m35679A(), c7741e.m35720W(), C7741e.b.FIXED, i13);
                    i11 = i13;
                }
            }
            m35868h();
        }

        /* JADX INFO: renamed from: i */
        public void m35875i(int i8) {
            this.f33518n = i8;
        }

        /* JADX INFO: renamed from: j */
        public void m35876j(int i8, C7740d c7740d, C7740d c7740d2, C7740d c7740d3, C7740d c7740d4, int i9, int i10, int i11, int i12, int i13) {
            this.f33505a = i8;
            this.f33508d = c7740d;
            this.f33509e = c7740d2;
            this.f33510f = c7740d3;
            this.f33511g = c7740d4;
            this.f33512h = i9;
            this.f33513i = i10;
            this.f33514j = i11;
            this.f33515k = i12;
            this.f33521q = i13;
        }
    }

    /* JADX INFO: renamed from: k2 */
    private void m35840k2(boolean z8) {
        C7741e c7741e;
        float f9;
        int i8;
        if (this.f33502w1 == null || this.f33501v1 == null || this.f33500u1 == null) {
            return;
        }
        for (int i9 = 0; i9 < this.f33504y1; i9++) {
            this.f33503x1[i9].m35777u0();
        }
        int[] iArr = this.f33502w1;
        int i10 = iArr[0];
        int i11 = iArr[1];
        float f10 = this.f33486g1;
        C7741e c7741e2 = null;
        int i12 = 0;
        while (i12 < i10) {
            if (z8) {
                i8 = (i10 - i12) - 1;
                f9 = 1.0f - this.f33486g1;
            } else {
                f9 = f10;
                i8 = i12;
            }
            C7741e c7741e3 = this.f33501v1[i8];
            if (c7741e3 != null && c7741e3.m35718V() != 8) {
                if (i12 == 0) {
                    c7741e3.m35750k(c7741e3.f33380O, this.f33380O, m35894A1());
                    c7741e3.m35707O0(this.f33480a1);
                    c7741e3.m35705N0(f9);
                }
                if (i12 == i10 - 1) {
                    c7741e3.m35750k(c7741e3.f33382Q, this.f33382Q, m35895B1());
                }
                if (i12 > 0 && c7741e2 != null) {
                    c7741e3.m35750k(c7741e3.f33380O, c7741e2.f33382Q, this.f33492m1);
                    c7741e2.m35750k(c7741e2.f33382Q, c7741e3.f33380O, 0);
                }
                c7741e2 = c7741e3;
            }
            i12++;
            f10 = f9;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            C7741e c7741e4 = this.f33500u1[i13];
            if (c7741e4 != null && c7741e4.m35718V() != 8) {
                if (i13 == 0) {
                    c7741e4.m35750k(c7741e4.f33381P, this.f33381P, m35896C1());
                    c7741e4.m35740f1(this.f33481b1);
                    c7741e4.m35738e1(this.f33487h1);
                }
                if (i13 == i11 - 1) {
                    c7741e4.m35750k(c7741e4.f33383R, this.f33383R, m35914z1());
                }
                if (i13 > 0 && c7741e2 != null) {
                    c7741e4.m35750k(c7741e4.f33381P, c7741e2.f33383R, this.f33493n1);
                    c7741e2.m35750k(c7741e2.f33383R, c7741e4.f33381P, 0);
                }
                c7741e2 = c7741e4;
            }
        }
        for (int i14 = 0; i14 < i10; i14++) {
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = (i15 * i10) + i14;
                if (this.f33498s1 == 1) {
                    i16 = (i14 * i11) + i15;
                }
                C7741e[] c7741eArr = this.f33503x1;
                if (i16 < c7741eArr.length && (c7741e = c7741eArr[i16]) != null && c7741e.m35718V() != 8) {
                    C7741e c7741e5 = this.f33501v1[i14];
                    C7741e c7741e6 = this.f33500u1[i15];
                    if (c7741e != c7741e5) {
                        c7741e.m35750k(c7741e.f33380O, c7741e5.f33380O, 0);
                        c7741e.m35750k(c7741e.f33382Q, c7741e5.f33382Q, 0);
                    }
                    if (c7741e != c7741e6) {
                        c7741e.m35750k(c7741e.f33381P, c7741e6.f33381P, 0);
                        c7741e.m35750k(c7741e.f33383R, c7741e6.f33383R, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l2 */
    public int m35841l2(C7741e c7741e, int i8) {
        C7741e c7741e2;
        if (c7741e == null) {
            return 0;
        }
        if (c7741e.m35714T() == C7741e.b.MATCH_CONSTRAINT) {
            int i9 = c7741e.f33438x;
            if (i9 == 0) {
                return 0;
            }
            if (i9 == 2) {
                int i10 = (int) (c7741e.f33364E * i8);
                if (i10 != c7741e.m35782x()) {
                    c7741e.m35727Z0(true);
                    m35897E1(c7741e, c7741e.m35679A(), c7741e.m35720W(), C7741e.b.FIXED, i10);
                }
                return i10;
            }
            c7741e2 = c7741e;
            if (i9 == 1) {
                return c7741e2.m35782x();
            }
            if (i9 == 3) {
                return (int) ((c7741e2.m35720W() * c7741e2.f33399d0) + 0.5f);
            }
        } else {
            c7741e2 = c7741e;
        }
        return c7741e2.m35782x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m2 */
    public int m35842m2(C7741e c7741e, int i8) {
        C7741e c7741e2;
        if (c7741e == null) {
            return 0;
        }
        if (c7741e.m35679A() == C7741e.b.MATCH_CONSTRAINT) {
            int i9 = c7741e.f33436w;
            if (i9 == 0) {
                return 0;
            }
            if (i9 == 2) {
                int i10 = (int) (c7741e.f33358B * i8);
                if (i10 != c7741e.m35720W()) {
                    c7741e.m35727Z0(true);
                    m35897E1(c7741e, C7741e.b.FIXED, i10, c7741e.m35714T(), c7741e.m35782x());
                }
                return i10;
            }
            c7741e2 = c7741e;
            if (i9 == 1) {
                return c7741e2.m35720W();
            }
            if (i9 == 3) {
                return (int) ((c7741e2.m35782x() * c7741e2.f33399d0) + 0.5f);
            }
        } else {
            c7741e2 = c7741e;
        }
        return c7741e2.m35720W();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: n2 */
    private void m35843n2(p453x.C7741e[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p453x.C7743g.m35843n2(x.e[], int, int, int, int[]):void");
    }

    /* JADX INFO: renamed from: o2 */
    private void m35844o2(C7741e[] c7741eArr, int i8, int i9, int i10, int[] iArr) {
        int i11;
        C7743g c7743g;
        int i12;
        C7740d c7740d;
        int i13;
        C7743g c7743g2 = this;
        if (i8 == 0) {
            return;
        }
        c7743g2.f33499t1.clear();
        int i14 = i10;
        a aVar = c7743g2.new a(i9, c7743g2.f33380O, c7743g2.f33381P, c7743g2.f33382Q, c7743g2.f33383R, i14);
        c7743g2.f33499t1.add(aVar);
        if (i9 == 0) {
            i11 = 0;
            int i15 = 0;
            int i16 = 0;
            while (i16 < i8) {
                C7741e c7741e = c7741eArr[i16];
                int iM35842m2 = c7743g2.m35842m2(c7741e, i14);
                if (c7741e.m35679A() == C7741e.b.MATCH_CONSTRAINT) {
                    i11++;
                }
                int i17 = i11;
                boolean z8 = (i15 == i14 || (c7743g2.f33492m1 + i15) + iM35842m2 > i14) && aVar.f33506b != null;
                if (!z8 && i16 > 0 && (i13 = c7743g2.f33497r1) > 0 && i16 % i13 == 0) {
                    z8 = true;
                }
                if (z8) {
                    aVar = c7743g2.new a(i9, c7743g2.f33380O, c7743g2.f33381P, c7743g2.f33382Q, c7743g2.f33383R, i14);
                    aVar.m35875i(i16);
                    c7743g2.f33499t1.add(aVar);
                } else {
                    if (i16 > 0) {
                        i15 += c7743g2.f33492m1 + iM35842m2;
                    }
                    aVar.m35869b(c7741e);
                    i16++;
                    i11 = i17;
                }
                i15 = iM35842m2;
                aVar.m35869b(c7741e);
                i16++;
                i11 = i17;
            }
        } else {
            i11 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i19 < i8) {
                C7741e c7741e2 = c7741eArr[i19];
                int iM35841l2 = c7743g2.m35841l2(c7741e2, i14);
                if (c7741e2.m35714T() == C7741e.b.MATCH_CONSTRAINT) {
                    i11++;
                }
                int i20 = i11;
                boolean z9 = (i18 == i14 || (c7743g2.f33493n1 + i18) + iM35841l2 > i14) && aVar.f33506b != null;
                if (!z9 && i19 > 0 && (i12 = c7743g2.f33497r1) > 0 && i19 % i12 == 0) {
                    z9 = true;
                }
                if (z9) {
                    aVar = c7743g2.new a(i9, c7743g2.f33380O, c7743g2.f33381P, c7743g2.f33382Q, c7743g2.f33383R, i14);
                    c7743g = c7743g2;
                    aVar.m35875i(i19);
                    c7743g.f33499t1.add(aVar);
                } else {
                    c7743g = c7743g2;
                    if (i19 > 0) {
                        i18 += c7743g.f33493n1 + iM35841l2;
                    }
                    aVar.m35869b(c7741e2);
                    i19++;
                    i14 = i10;
                    i11 = i20;
                    c7743g2 = c7743g;
                }
                i18 = iM35841l2;
                aVar.m35869b(c7741e2);
                i19++;
                i14 = i10;
                i11 = i20;
                c7743g2 = c7743g;
            }
        }
        C7743g c7743g3 = c7743g2;
        int size = c7743g3.f33499t1.size();
        C7740d c7740d2 = c7743g3.f33380O;
        C7740d c7740d3 = c7743g3.f33381P;
        C7740d c7740d4 = c7743g3.f33382Q;
        C7740d c7740d5 = c7743g3.f33383R;
        int iM35894A1 = c7743g3.m35894A1();
        int iM35896C1 = c7743g3.m35896C1();
        int iM35895B1 = c7743g3.m35895B1();
        int iM35914z1 = c7743g3.m35914z1();
        C7741e.b bVarM35679A = c7743g3.m35679A();
        C7741e.b bVar = C7741e.b.WRAP_CONTENT;
        boolean z10 = bVarM35679A == bVar || c7743g3.m35714T() == bVar;
        if (i11 > 0 && z10) {
            for (int i21 = 0; i21 < size; i21++) {
                a aVar2 = (a) c7743g3.f33499t1.get(i21);
                if (i9 == 0) {
                    aVar2.m35874g(i10 - aVar2.m35873f());
                } else {
                    aVar2.m35874g(i10 - aVar2.m35872e());
                }
            }
        }
        C7740d c7740d6 = c7740d2;
        int iM35914z2 = iM35914z1;
        int i22 = 0;
        int iM35895B2 = iM35895B1;
        int i23 = iM35896C1;
        int i24 = iM35894A1;
        C7740d c7740d7 = c7740d5;
        C7740d c7740d8 = c7740d4;
        C7740d c7740d9 = c7740d3;
        int i25 = 0;
        for (int i26 = 0; i26 < size; i26++) {
            a aVar3 = (a) c7743g3.f33499t1.get(i26);
            if (i9 == 0) {
                if (i26 < size - 1) {
                    c7740d7 = ((a) c7743g3.f33499t1.get(i26 + 1)).f33506b.f33381P;
                    iM35914z2 = 0;
                } else {
                    c7740d7 = c7743g3.f33383R;
                    iM35914z2 = c7743g3.m35914z1();
                }
                C7740d c7740d10 = aVar3.f33506b.f33383R;
                int i27 = i25;
                aVar3.m35876j(i9, c7740d6, c7740d9, c7740d8, c7740d7, i24, i23, iM35895B2, iM35914z2, i10);
                int iMax = Math.max(i22, aVar3.m35873f());
                int iM35872e = aVar3.m35872e() + i27;
                if (i26 > 0) {
                    iM35872e += c7743g3.f33493n1;
                }
                i25 = iM35872e;
                i22 = iMax;
                c7740d9 = c7740d10;
                i23 = 0;
            } else {
                int i28 = i22;
                int i29 = i25;
                if (i26 < size - 1) {
                    c7740d = ((a) c7743g3.f33499t1.get(i26 + 1)).f33506b.f33380O;
                    iM35895B2 = 0;
                } else {
                    c7740d = c7743g3.f33382Q;
                    iM35895B2 = c7743g3.m35895B1();
                }
                c7740d8 = c7740d;
                C7740d c7740d11 = aVar3.f33506b.f33382Q;
                aVar3.m35876j(i9, c7740d6, c7740d9, c7740d8, c7740d7, i24, i23, iM35895B2, iM35914z2, i10);
                int iM35873f = aVar3.m35873f() + i28;
                int iMax2 = Math.max(i29, aVar3.m35872e());
                if (i26 > 0) {
                    iM35873f += c7743g3.f33492m1;
                }
                int i30 = iM35873f;
                i25 = iMax2;
                i22 = i30;
                i24 = 0;
                c7740d6 = c7740d11;
            }
        }
        iArr[0] = i22;
        iArr[1] = i25;
    }

    /* JADX INFO: renamed from: p2 */
    private void m35845p2(C7741e[] c7741eArr, int i8, int i9, int i10, int[] iArr) {
        int i11;
        C7743g c7743g;
        int i12;
        C7740d c7740d;
        int i13;
        C7743g c7743g2 = this;
        if (i8 == 0) {
            return;
        }
        c7743g2.f33499t1.clear();
        int i14 = i10;
        a aVar = c7743g2.new a(i9, c7743g2.f33380O, c7743g2.f33381P, c7743g2.f33382Q, c7743g2.f33383R, i14);
        c7743g2.f33499t1.add(aVar);
        boolean z8 = true;
        if (i9 == 0) {
            int i15 = 0;
            i11 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i17 < i8) {
                i15++;
                C7741e c7741e = c7741eArr[i17];
                int iM35842m2 = c7743g2.m35842m2(c7741e, i14);
                if (c7741e.m35679A() == C7741e.b.MATCH_CONSTRAINT) {
                    i11++;
                }
                int i18 = i11;
                boolean z9 = (i16 == i14 || (c7743g2.f33492m1 + i16) + iM35842m2 > i14) && aVar.f33506b != null;
                if (!z9 && i17 > 0 && (i13 = c7743g2.f33497r1) > 0 && i15 > i13) {
                    z9 = true;
                }
                if (z9) {
                    aVar = c7743g2.new a(i9, c7743g2.f33380O, c7743g2.f33381P, c7743g2.f33382Q, c7743g2.f33383R, i14);
                    aVar.m35875i(i17);
                    c7743g2.f33499t1.add(aVar);
                    i15 = 1;
                } else {
                    if (i17 > 0) {
                        i16 += c7743g2.f33492m1 + iM35842m2;
                    }
                    aVar.m35869b(c7741e);
                    i17++;
                    i11 = i18;
                }
                i16 = iM35842m2;
                aVar.m35869b(c7741e);
                i17++;
                i11 = i18;
            }
        } else {
            int i19 = 0;
            i11 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i21 < i8) {
                i19++;
                C7741e c7741e2 = c7741eArr[i21];
                int iM35841l2 = c7743g2.m35841l2(c7741e2, i14);
                if (c7741e2.m35714T() == C7741e.b.MATCH_CONSTRAINT) {
                    i11++;
                }
                int i22 = i11;
                boolean z10 = (i20 == i14 || (c7743g2.f33493n1 + i20) + iM35841l2 > i14) && aVar.f33506b != null;
                if (!z10 && i21 > 0 && (i12 = c7743g2.f33497r1) > 0 && i19 > i12) {
                    z10 = true;
                }
                if (z10) {
                    aVar = c7743g2.new a(i9, c7743g2.f33380O, c7743g2.f33381P, c7743g2.f33382Q, c7743g2.f33383R, i14);
                    c7743g = c7743g2;
                    aVar.m35875i(i21);
                    c7743g.f33499t1.add(aVar);
                    i19 = 1;
                } else {
                    c7743g = c7743g2;
                    if (i21 > 0) {
                        i20 += c7743g.f33493n1 + iM35841l2;
                    }
                    aVar.m35869b(c7741e2);
                    i21++;
                    i14 = i10;
                    i11 = i22;
                    c7743g2 = c7743g;
                }
                i20 = iM35841l2;
                aVar.m35869b(c7741e2);
                i21++;
                i14 = i10;
                i11 = i22;
                c7743g2 = c7743g;
            }
        }
        C7743g c7743g3 = c7743g2;
        int size = c7743g3.f33499t1.size();
        C7740d c7740d2 = c7743g3.f33380O;
        C7740d c7740d3 = c7743g3.f33381P;
        C7740d c7740d4 = c7743g3.f33382Q;
        C7740d c7740d5 = c7743g3.f33383R;
        int iM35894A1 = c7743g3.m35894A1();
        int iM35896C1 = c7743g3.m35896C1();
        int iM35895B1 = c7743g3.m35895B1();
        int iM35914z1 = c7743g3.m35914z1();
        C7741e.b bVarM35679A = c7743g3.m35679A();
        C7741e.b bVar = C7741e.b.WRAP_CONTENT;
        boolean z11 = bVarM35679A == bVar || c7743g3.m35714T() == bVar;
        if (i11 > 0 && z11) {
            for (int i23 = 0; i23 < size; i23++) {
                a aVar2 = (a) c7743g3.f33499t1.get(i23);
                if (i9 == 0) {
                    aVar2.m35874g(i10 - aVar2.m35873f());
                } else {
                    aVar2.m35874g(i10 - aVar2.m35872e());
                }
            }
        }
        C7740d c7740d6 = c7740d3;
        int iM35914z2 = iM35914z1;
        int i24 = 0;
        int i25 = 0;
        int iM35895B2 = iM35895B1;
        int i26 = iM35896C1;
        int i27 = iM35894A1;
        C7740d c7740d7 = c7740d5;
        C7740d c7740d8 = c7740d4;
        C7740d c7740d9 = c7740d2;
        int i28 = 0;
        while (i25 < size) {
            a aVar3 = (a) c7743g3.f33499t1.get(i25);
            if (i9 == 0) {
                if (i25 < size - 1) {
                    c7740d7 = ((a) c7743g3.f33499t1.get(i25 + 1)).f33506b.f33381P;
                    iM35914z2 = 0;
                } else {
                    c7740d7 = c7743g3.f33383R;
                    iM35914z2 = c7743g3.m35914z1();
                }
                C7740d c7740d10 = aVar3.f33506b.f33383R;
                int i29 = i24;
                aVar3.m35876j(i9, c7740d9, c7740d6, c7740d8, c7740d7, i27, i26, iM35895B2, iM35914z2, i10);
                int iMax = Math.max(i28, aVar3.m35873f());
                int iM35872e = aVar3.m35872e() + i29;
                if (i25 > 0) {
                    iM35872e += c7743g3.f33493n1;
                }
                i24 = iM35872e;
                i28 = iMax;
                c7740d6 = c7740d10;
                i26 = 0;
            } else {
                int i30 = i24;
                int i31 = i28;
                if (i25 < size - 1) {
                    c7740d = ((a) c7743g3.f33499t1.get(i25 + 1)).f33506b.f33380O;
                    iM35895B2 = 0;
                } else {
                    c7740d = c7743g3.f33382Q;
                    iM35895B2 = c7743g3.m35895B1();
                }
                c7740d8 = c7740d;
                C7740d c7740d11 = aVar3.f33506b.f33382Q;
                aVar3.m35876j(i9, c7740d9, c7740d6, c7740d8, c7740d7, i27, i26, iM35895B2, iM35914z2, i10);
                int iM35873f = aVar3.m35873f() + i31;
                int iMax2 = Math.max(i30, aVar3.m35872e());
                if (i25 > 0) {
                    iM35873f += c7743g3.f33492m1;
                }
                int i32 = iM35873f;
                i24 = iMax2;
                i28 = i32;
                i27 = 0;
                c7740d9 = c7740d11;
            }
            i25++;
            z8 = z8;
        }
        iArr[0] = i28;
        iArr[z8 ? 1 : 0] = i24;
    }

    /* JADX INFO: renamed from: q2 */
    private void m35846q2(C7741e[] c7741eArr, int i8, int i9, int i10, int[] iArr) {
        a aVar;
        if (i8 == 0) {
            return;
        }
        if (this.f33499t1.size() == 0) {
            aVar = new a(i9, this.f33380O, this.f33381P, this.f33382Q, this.f33383R, i10);
            this.f33499t1.add(aVar);
        } else {
            a aVar2 = (a) this.f33499t1.get(0);
            aVar2.m35870c();
            aVar2.m35876j(i9, this.f33380O, this.f33381P, this.f33382Q, this.f33383R, m35894A1(), m35896C1(), m35895B1(), m35914z1(), i10);
            aVar = aVar2;
        }
        for (int i11 = 0; i11 < i8; i11++) {
            aVar.m35869b(c7741eArr[i11]);
        }
        iArr[0] = aVar.m35873f();
        iArr[1] = aVar.m35872e();
    }

    /* JADX INFO: renamed from: A2 */
    public void m35847A2(int i8) {
        this.f33484e1 = i8;
    }

    /* JADX INFO: renamed from: B2 */
    public void m35848B2(float f9) {
        this.f33491l1 = f9;
    }

    /* JADX INFO: renamed from: C2 */
    public void m35849C2(int i8) {
        this.f33485f1 = i8;
    }

    @Override // p453x.AbstractC7748l
    /* JADX INFO: renamed from: D1 */
    public void mo35850D1(int i8, int i9, int i10, int i11) {
        int i12;
        C7741e[] c7741eArr;
        if (this.f33533M0 > 0 && !m35898F1()) {
            m35901I1(0, 0);
            m35900H1(false);
            return;
        }
        int iM35894A1 = m35894A1();
        int iM35895B1 = m35895B1();
        int iM35896C1 = m35896C1();
        int iM35914z1 = m35914z1();
        int[] iArr = new int[2];
        int i13 = (i9 - iM35894A1) - iM35895B1;
        int i14 = this.f33498s1;
        if (i14 == 1) {
            i13 = (i11 - iM35896C1) - iM35914z1;
        }
        int i15 = i13;
        if (i14 == 0) {
            if (this.f33480a1 == -1) {
                this.f33480a1 = 0;
            }
            if (this.f33481b1 == -1) {
                this.f33481b1 = 0;
            }
        } else {
            if (this.f33480a1 == -1) {
                this.f33480a1 = 0;
            }
            if (this.f33481b1 == -1) {
                this.f33481b1 = 0;
            }
        }
        C7741e[] c7741eArr2 = this.f33532L0;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            i12 = this.f33533M0;
            if (i16 >= i12) {
                break;
            }
            if (this.f33532L0[i16].m35718V() == 8) {
                i17++;
            }
            i16++;
        }
        if (i17 > 0) {
            C7741e[] c7741eArr3 = new C7741e[i12 - i17];
            int i18 = 0;
            i12 = 0;
            while (i18 < this.f33533M0) {
                C7741e c7741e = this.f33532L0[i18];
                C7741e[] c7741eArr4 = c7741eArr3;
                if (c7741e.m35718V() != 8) {
                    c7741eArr4[i12] = c7741e;
                    i12++;
                }
                i18++;
                c7741eArr3 = c7741eArr4;
            }
            c7741eArr = c7741eArr3;
        } else {
            c7741eArr = c7741eArr2;
        }
        int i19 = i12;
        this.f33503x1 = c7741eArr;
        this.f33504y1 = i19;
        int i20 = this.f33496q1;
        if (i20 == 0) {
            m35846q2(c7741eArr, i19, this.f33498s1, i15, iArr);
        } else if (i20 == 1) {
            m35844o2(c7741eArr, i19, this.f33498s1, i15, iArr);
        } else if (i20 == 2) {
            m35843n2(c7741eArr, i19, this.f33498s1, i15, iArr);
        } else if (i20 == 3) {
            m35845p2(c7741eArr, i19, this.f33498s1, i15, iArr);
        }
        int iMin = iArr[0] + iM35894A1 + iM35895B1;
        int iMin2 = iArr[1] + iM35896C1 + iM35914z1;
        if (i8 == 1073741824) {
            iMin = i9;
        } else if (i8 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i9);
        } else if (i8 != 0) {
            iMin = 0;
        }
        if (i10 == 1073741824) {
            iMin2 = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i11);
        } else if (i10 != 0) {
            iMin2 = 0;
        }
        m35901I1(iMin, iMin2);
        m35755l1(iMin);
        m35703M0(iMin2);
        m35900H1(this.f33533M0 > 0);
    }

    /* JADX INFO: renamed from: D2 */
    public void m35851D2(int i8) {
        this.f33497r1 = i8;
    }

    /* JADX INFO: renamed from: E2 */
    public void m35852E2(int i8) {
        this.f33498s1 = i8;
    }

    /* JADX INFO: renamed from: F2 */
    public void m35853F2(int i8) {
        this.f33495p1 = i8;
    }

    /* JADX INFO: renamed from: G2 */
    public void m35854G2(float f9) {
        this.f33487h1 = f9;
    }

    /* JADX INFO: renamed from: H2 */
    public void m35855H2(int i8) {
        this.f33493n1 = i8;
    }

    /* JADX INFO: renamed from: I2 */
    public void m35856I2(int i8) {
        this.f33481b1 = i8;
    }

    /* JADX INFO: renamed from: J2 */
    public void m35857J2(int i8) {
        this.f33496q1 = i8;
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: g */
    public void mo35633g(C7409d c7409d, boolean z8) {
        super.mo35633g(c7409d, z8);
        boolean z9 = m35698K() != null && ((C7742f) m35698K()).m35806R1();
        int i8 = this.f33496q1;
        if (i8 != 0) {
            if (i8 == 1) {
                int size = this.f33499t1.size();
                int i9 = 0;
                while (i9 < size) {
                    ((a) this.f33499t1.get(i9)).m35871d(z9, i9, i9 == size + (-1));
                    i9++;
                }
            } else if (i8 == 2) {
                m35840k2(z9);
            } else if (i8 == 3) {
                int size2 = this.f33499t1.size();
                int i10 = 0;
                while (i10 < size2) {
                    ((a) this.f33499t1.get(i10)).m35871d(z9, i10, i10 == size2 + (-1));
                    i10++;
                }
            }
        } else if (this.f33499t1.size() > 0) {
            ((a) this.f33499t1.get(0)).m35871d(z9, 0, true);
        }
        m35900H1(false);
    }

    /* JADX INFO: renamed from: r2 */
    public void m35858r2(float f9) {
        this.f33488i1 = f9;
    }

    /* JADX INFO: renamed from: s2 */
    public void m35859s2(int i8) {
        this.f33482c1 = i8;
    }

    /* JADX INFO: renamed from: t2 */
    public void m35860t2(float f9) {
        this.f33489j1 = f9;
    }

    /* JADX INFO: renamed from: u2 */
    public void m35861u2(int i8) {
        this.f33483d1 = i8;
    }

    /* JADX INFO: renamed from: v2 */
    public void m35862v2(int i8) {
        this.f33494o1 = i8;
    }

    /* JADX INFO: renamed from: w2 */
    public void m35863w2(float f9) {
        this.f33486g1 = f9;
    }

    /* JADX INFO: renamed from: x2 */
    public void m35864x2(int i8) {
        this.f33492m1 = i8;
    }

    /* JADX INFO: renamed from: y2 */
    public void m35865y2(int i8) {
        this.f33480a1 = i8;
    }

    /* JADX INFO: renamed from: z2 */
    public void m35866z2(float f9) {
        this.f33490k1 = f9;
    }
}
