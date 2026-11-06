package p453x;

import p426u.C7409d;
import p426u.C7414i;

/* JADX INFO: renamed from: x.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7737a extends AbstractC7746j {

    /* JADX INFO: renamed from: N0 */
    private int f33310N0 = 0;

    /* JADX INFO: renamed from: O0 */
    private boolean f33311O0 = true;

    /* JADX INFO: renamed from: P0 */
    private int f33312P0 = 0;

    /* JADX INFO: renamed from: Q0 */
    boolean f33313Q0 = false;

    /* JADX INFO: renamed from: A1 */
    public void m35630A1(boolean z8) {
        this.f33311O0 = z8;
    }

    /* JADX INFO: renamed from: B1 */
    public void m35631B1(int i8) {
        this.f33310N0 = i8;
    }

    /* JADX INFO: renamed from: C1 */
    public void m35632C1(int i8) {
        this.f33312P0 = i8;
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: g */
    public void mo35633g(C7409d c7409d, boolean z8) {
        C7740d[] c7740dArr;
        boolean z9;
        int i8;
        int i9;
        int i10;
        C7740d[] c7740dArr2 = this.f33388W;
        c7740dArr2[0] = this.f33380O;
        c7740dArr2[2] = this.f33381P;
        c7740dArr2[1] = this.f33382Q;
        c7740dArr2[3] = this.f33383R;
        int i11 = 0;
        while (true) {
            c7740dArr = this.f33388W;
            if (i11 >= c7740dArr.length) {
                break;
            }
            C7740d c7740d = c7740dArr[i11];
            c7740d.f33344i = c7409d.m34900q(c7740d);
            i11++;
        }
        int i12 = this.f33310N0;
        if (i12 < 0 || i12 >= 4) {
            return;
        }
        C7740d c7740d2 = c7740dArr[i12];
        if (!this.f33313Q0) {
            m35637u1();
        }
        if (this.f33313Q0) {
            this.f33313Q0 = false;
            int i13 = this.f33310N0;
            if (i13 == 0 || i13 == 1) {
                c7409d.m34891f(this.f33380O.f33344i, this.f33403f0);
                c7409d.m34891f(this.f33382Q.f33344i, this.f33403f0);
                return;
            } else {
                if (i13 == 2 || i13 == 3) {
                    c7409d.m34891f(this.f33381P.f33344i, this.f33405g0);
                    c7409d.m34891f(this.f33383R.f33344i, this.f33405g0);
                    return;
                }
                return;
            }
        }
        int i14 = 0;
        while (true) {
            if (i14 >= this.f33533M0) {
                z9 = false;
                break;
            }
            C7741e c7741e = this.f33532L0[i14];
            if ((this.f33311O0 || c7741e.mo35634h()) && ((((i9 = this.f33310N0) == 0 || i9 == 1) && c7741e.m35679A() == C7741e.b.MATCH_CONSTRAINT && c7741e.f33380O.f33341f != null && c7741e.f33382Q.f33341f != null) || (((i10 = this.f33310N0) == 2 || i10 == 3) && c7741e.m35714T() == C7741e.b.MATCH_CONSTRAINT && c7741e.f33381P.f33341f != null && c7741e.f33383R.f33341f != null))) {
                z9 = true;
                break;
            }
            i14++;
        }
        boolean z10 = this.f33380O.m35659l() || this.f33382Q.m35659l();
        boolean z11 = this.f33381P.m35659l() || this.f33383R.m35659l();
        int i15 = !(!z9 && (((i8 = this.f33310N0) == 0 && z10) || ((i8 == 2 && z11) || ((i8 == 1 && z10) || (i8 == 3 && z11))))) ? 4 : 5;
        for (int i16 = 0; i16 < this.f33533M0; i16++) {
            C7741e c7741e2 = this.f33532L0[i16];
            if (this.f33311O0 || c7741e2.mo35634h()) {
                C7414i c7414iM34900q = c7409d.m34900q(c7741e2.f33388W[this.f33310N0]);
                C7740d[] c7740dArr3 = c7741e2.f33388W;
                int i17 = this.f33310N0;
                C7740d c7740d3 = c7740dArr3[i17];
                c7740d3.f33344i = c7414iM34900q;
                C7740d c7740d4 = c7740d3.f33341f;
                int i18 = (c7740d4 == null || c7740d4.f33339d != this) ? 0 : c7740d3.f33342g;
                if (i17 == 0 || i17 == 2) {
                    c7409d.m34894i(c7740d2.f33344i, c7414iM34900q, this.f33312P0 - i18, z9);
                } else {
                    c7409d.m34892g(c7740d2.f33344i, c7414iM34900q, this.f33312P0 + i18, z9);
                }
                c7409d.m34890e(c7740d2.f33344i, c7414iM34900q, this.f33312P0 + i18, i15);
            }
        }
        int i19 = this.f33310N0;
        if (i19 == 0) {
            c7409d.m34890e(this.f33382Q.f33344i, this.f33380O.f33344i, 0, 8);
            c7409d.m34890e(this.f33380O.f33344i, this.f33393a0.f33382Q.f33344i, 0, 4);
            c7409d.m34890e(this.f33380O.f33344i, this.f33393a0.f33380O.f33344i, 0, 0);
            return;
        }
        if (i19 == 1) {
            c7409d.m34890e(this.f33380O.f33344i, this.f33382Q.f33344i, 0, 8);
            c7409d.m34890e(this.f33380O.f33344i, this.f33393a0.f33380O.f33344i, 0, 4);
            c7409d.m34890e(this.f33380O.f33344i, this.f33393a0.f33382Q.f33344i, 0, 0);
        } else if (i19 == 2) {
            c7409d.m34890e(this.f33383R.f33344i, this.f33381P.f33344i, 0, 8);
            c7409d.m34890e(this.f33381P.f33344i, this.f33393a0.f33383R.f33344i, 0, 4);
            c7409d.m34890e(this.f33381P.f33344i, this.f33393a0.f33381P.f33344i, 0, 0);
        } else if (i19 == 3) {
            c7409d.m34890e(this.f33381P.f33344i, this.f33383R.f33344i, 0, 8);
            c7409d.m34890e(this.f33381P.f33344i, this.f33393a0.f33381P.f33344i, 0, 4);
            c7409d.m34890e(this.f33381P.f33344i, this.f33393a0.f33383R.f33344i, 0, 0);
        }
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: h */
    public boolean mo35634h() {
        return true;
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: n0 */
    public boolean mo35635n0() {
        return this.f33313Q0;
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: o0 */
    public boolean mo35636o0() {
        return this.f33313Q0;
    }

    @Override // p453x.C7741e
    public String toString() {
        String str = "[Barrier] " + m35774t() + " {";
        for (int i8 = 0; i8 < this.f33533M0; i8++) {
            C7741e c7741e = this.f33532L0[i8];
            if (i8 > 0) {
                str = str + ", ";
            }
            str = str + c7741e.m35774t();
        }
        return str + "}";
    }

    /* JADX INFO: renamed from: u1 */
    public boolean m35637u1() {
        int i8;
        int i9;
        int i10;
        boolean z8 = true;
        int i11 = 0;
        while (true) {
            i8 = this.f33533M0;
            if (i11 >= i8) {
                break;
            }
            C7741e c7741e = this.f33532L0[i11];
            if ((this.f33311O0 || c7741e.mo35634h()) && ((((i9 = this.f33310N0) == 0 || i9 == 1) && !c7741e.mo35635n0()) || (((i10 = this.f33310N0) == 2 || i10 == 3) && !c7741e.mo35636o0()))) {
                z8 = false;
            }
            i11++;
        }
        if (!z8 || i8 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z9 = false;
        for (int i12 = 0; i12 < this.f33533M0; i12++) {
            C7741e c7741e2 = this.f33532L0[i12];
            if (this.f33311O0 || c7741e2.mo35634h()) {
                if (!z9) {
                    int i13 = this.f33310N0;
                    if (i13 == 0) {
                        iMax = c7741e2.mo35761o(C7740d.a.LEFT).m35652e();
                    } else if (i13 == 1) {
                        iMax = c7741e2.mo35761o(C7740d.a.RIGHT).m35652e();
                    } else if (i13 == 2) {
                        iMax = c7741e2.mo35761o(C7740d.a.TOP).m35652e();
                    } else if (i13 == 3) {
                        iMax = c7741e2.mo35761o(C7740d.a.BOTTOM).m35652e();
                    }
                    z9 = true;
                }
                int i14 = this.f33310N0;
                if (i14 == 0) {
                    iMax = Math.min(iMax, c7741e2.mo35761o(C7740d.a.LEFT).m35652e());
                } else if (i14 == 1) {
                    iMax = Math.max(iMax, c7741e2.mo35761o(C7740d.a.RIGHT).m35652e());
                } else if (i14 == 2) {
                    iMax = Math.min(iMax, c7741e2.mo35761o(C7740d.a.TOP).m35652e());
                } else if (i14 == 3) {
                    iMax = Math.max(iMax, c7741e2.mo35761o(C7740d.a.BOTTOM).m35652e());
                }
            }
        }
        int i15 = iMax + this.f33312P0;
        int i16 = this.f33310N0;
        if (i16 == 0 || i16 == 1) {
            m35691G0(i15, i15);
        } else {
            m35697J0(i15, i15);
        }
        this.f33313Q0 = true;
        return true;
    }

    /* JADX INFO: renamed from: v1 */
    public boolean m35638v1() {
        return this.f33311O0;
    }

    /* JADX INFO: renamed from: w1 */
    public int m35639w1() {
        return this.f33310N0;
    }

    /* JADX INFO: renamed from: x1 */
    public int m35640x1() {
        return this.f33312P0;
    }

    /* JADX INFO: renamed from: y1 */
    public int m35641y1() {
        int i8 = this.f33310N0;
        if (i8 == 0 || i8 == 1) {
            return 0;
        }
        return (i8 == 2 || i8 == 3) ? 1 : -1;
    }

    /* JADX INFO: renamed from: z1 */
    protected void m35642z1() {
        for (int i8 = 0; i8 < this.f33533M0; i8++) {
            C7741e c7741e = this.f33532L0[i8];
            if (this.f33311O0 || c7741e.mo35634h()) {
                int i9 = this.f33310N0;
                if (i9 == 0 || i9 == 1) {
                    c7741e.m35715T0(0, true);
                } else if (i9 == 2 || i9 == 3) {
                    c7741e.m35715T0(1, true);
                }
            }
        }
    }
}
