package p453x;

import p426u.C7409d;
import p426u.C7414i;

/* JADX INFO: renamed from: x.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7744h extends C7741e {

    /* JADX INFO: renamed from: L0 */
    protected float f33523L0 = -1.0f;

    /* JADX INFO: renamed from: M0 */
    protected int f33524M0 = -1;

    /* JADX INFO: renamed from: N0 */
    protected int f33525N0 = -1;

    /* JADX INFO: renamed from: O0 */
    protected boolean f33526O0 = true;

    /* JADX INFO: renamed from: P0 */
    private C7740d f33527P0 = this.f33381P;

    /* JADX INFO: renamed from: Q0 */
    private int f33528Q0 = 0;

    /* JADX INFO: renamed from: R0 */
    private int f33529R0 = 0;

    /* JADX INFO: renamed from: S0 */
    private boolean f33530S0;

    /* JADX INFO: renamed from: x.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33531a;

        static {
            int[] iArr = new int[C7740d.a.values().length];
            f33531a = iArr;
            try {
                iArr[C7740d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33531a[C7740d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33531a[C7740d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33531a[C7740d.a.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33531a[C7740d.a.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33531a[C7740d.a.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33531a[C7740d.a.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33531a[C7740d.a.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f33531a[C7740d.a.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C7744h() {
        this.f33389X.clear();
        this.f33389X.add(this.f33527P0);
        int length = this.f33388W.length;
        for (int i8 = 0; i8 < length; i8++) {
            this.f33388W[i8] = this.f33527P0;
        }
    }

    /* JADX INFO: renamed from: A1 */
    public void m35877A1(float f9) {
        if (f9 > -1.0f) {
            this.f33523L0 = f9;
            this.f33524M0 = -1;
            this.f33525N0 = -1;
        }
    }

    /* JADX INFO: renamed from: B1 */
    public void m35878B1(int i8) {
        if (this.f33528Q0 == i8) {
            return;
        }
        this.f33528Q0 = i8;
        this.f33389X.clear();
        if (this.f33528Q0 == 1) {
            this.f33527P0 = this.f33380O;
        } else {
            this.f33527P0 = this.f33381P;
        }
        this.f33389X.add(this.f33527P0);
        int length = this.f33388W.length;
        for (int i9 = 0; i9 < length; i9++) {
            this.f33388W[i9] = this.f33527P0;
        }
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: g */
    public void mo35633g(C7409d c7409d, boolean z8) {
        C7742f c7742f = (C7742f) m35698K();
        if (c7742f == null) {
            return;
        }
        C7740d c7740dMo35761o = c7742f.mo35761o(C7740d.a.LEFT);
        C7740d c7740dMo35761o2 = c7742f.mo35761o(C7740d.a.RIGHT);
        C7741e c7741e = this.f33393a0;
        boolean z9 = c7741e != null && c7741e.f33391Z[0] == C7741e.b.WRAP_CONTENT;
        if (this.f33528Q0 == 0) {
            c7740dMo35761o = c7742f.mo35761o(C7740d.a.TOP);
            c7740dMo35761o2 = c7742f.mo35761o(C7740d.a.BOTTOM);
            C7741e c7741e2 = this.f33393a0;
            z9 = c7741e2 != null && c7741e2.f33391Z[1] == C7741e.b.WRAP_CONTENT;
        }
        if (this.f33530S0 && this.f33527P0.m35661n()) {
            C7414i c7414iM34900q = c7409d.m34900q(this.f33527P0);
            c7409d.m34891f(c7414iM34900q, this.f33527P0.m35652e());
            if (this.f33524M0 != -1) {
                if (z9) {
                    c7409d.m34893h(c7409d.m34900q(c7740dMo35761o2), c7414iM34900q, 0, 5);
                }
            } else if (this.f33525N0 != -1 && z9) {
                C7414i c7414iM34900q2 = c7409d.m34900q(c7740dMo35761o2);
                c7409d.m34893h(c7414iM34900q, c7409d.m34900q(c7740dMo35761o), 0, 5);
                c7409d.m34893h(c7414iM34900q2, c7414iM34900q, 0, 5);
            }
            this.f33530S0 = false;
            return;
        }
        if (this.f33524M0 != -1) {
            C7414i c7414iM34900q3 = c7409d.m34900q(this.f33527P0);
            c7409d.m34890e(c7414iM34900q3, c7409d.m34900q(c7740dMo35761o), this.f33524M0, 8);
            if (z9) {
                c7409d.m34893h(c7409d.m34900q(c7740dMo35761o2), c7414iM34900q3, 0, 5);
                return;
            }
            return;
        }
        if (this.f33525N0 == -1) {
            if (this.f33523L0 != -1.0f) {
                c7409d.m34889d(C7409d.m34880s(c7409d, c7409d.m34900q(this.f33527P0), c7409d.m34900q(c7740dMo35761o2), this.f33523L0));
                return;
            }
            return;
        }
        C7414i c7414iM34900q4 = c7409d.m34900q(this.f33527P0);
        C7414i c7414iM34900q5 = c7409d.m34900q(c7740dMo35761o2);
        c7409d.m34890e(c7414iM34900q4, c7414iM34900q5, -this.f33525N0, 8);
        if (z9) {
            c7409d.m34893h(c7414iM34900q4, c7409d.m34900q(c7740dMo35761o), 0, 5);
            c7409d.m34893h(c7414iM34900q5, c7414iM34900q4, 0, 5);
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
        return this.f33530S0;
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: o */
    public C7740d mo35761o(C7740d.a aVar) {
        int i8 = a.f33531a[aVar.ordinal()];
        if (i8 == 1 || i8 == 2) {
            if (this.f33528Q0 == 1) {
                return this.f33527P0;
            }
            return null;
        }
        if ((i8 == 3 || i8 == 4) && this.f33528Q0 == 0) {
            return this.f33527P0;
        }
        return null;
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: o0 */
    public boolean mo35636o0() {
        return this.f33530S0;
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: r1 */
    public void mo35771r1(C7409d c7409d, boolean z8) {
        if (m35698K() == null) {
            return;
        }
        int iM34905y = c7409d.m34905y(this.f33527P0);
        if (this.f33528Q0 == 1) {
            m35760n1(iM34905y);
            m35762o1(0);
            m35703M0(m35698K().m35782x());
            m35755l1(0);
            return;
        }
        m35760n1(0);
        m35762o1(iM34905y);
        m35755l1(m35698K().m35720W());
        m35703M0(0);
    }

    /* JADX INFO: renamed from: s1 */
    public C7740d m35879s1() {
        return this.f33527P0;
    }

    /* JADX INFO: renamed from: t1 */
    public int m35880t1() {
        return this.f33528Q0;
    }

    /* JADX INFO: renamed from: u1 */
    public int m35881u1() {
        return this.f33524M0;
    }

    /* JADX INFO: renamed from: v1 */
    public int m35882v1() {
        return this.f33525N0;
    }

    /* JADX INFO: renamed from: w1 */
    public float m35883w1() {
        return this.f33523L0;
    }

    /* JADX INFO: renamed from: x1 */
    public void m35884x1(int i8) {
        this.f33527P0.m35667t(i8);
        this.f33530S0 = true;
    }

    /* JADX INFO: renamed from: y1 */
    public void m35885y1(int i8) {
        if (i8 > -1) {
            this.f33523L0 = -1.0f;
            this.f33524M0 = i8;
            this.f33525N0 = -1;
        }
    }

    /* JADX INFO: renamed from: z1 */
    public void m35886z1(int i8) {
        if (i8 > -1) {
            this.f33523L0 = -1.0f;
            this.f33524M0 = -1;
            this.f33525N0 = i8;
        }
    }
}
