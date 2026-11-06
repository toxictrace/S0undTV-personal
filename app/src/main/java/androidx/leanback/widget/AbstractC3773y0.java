package androidx.leanback.widget;

import p408s.C7165e;
import p408s.C7166f;

/* JADX INFO: renamed from: androidx.leanback.widget.y0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3773y0 extends AbstractC3768w {

    /* JADX INFO: renamed from: j */
    protected C7165e f17181j = new C7165e(64);

    /* JADX INFO: renamed from: k */
    protected int f17182k = -1;

    /* JADX INFO: renamed from: l */
    protected Object f17183l;

    /* JADX INFO: renamed from: m */
    protected int f17184m;

    /* JADX INFO: renamed from: androidx.leanback.widget.y0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends AbstractC3768w.a {

        /* JADX INFO: renamed from: b */
        int f17185b;

        /* JADX INFO: renamed from: c */
        int f17186c;

        a(int i8, int i9, int i10) {
            super(i8);
            this.f17185b = i9;
            this.f17186c = i10;
        }
    }

    AbstractC3773y0() {
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0039 -> B:17:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    /* JADX INFO: renamed from: K */
    private int m18874K(int r3) {
        /*
            r2 = this;
            int r0 = r2.m18879M()
        L4:
            int r1 = r2.f17182k
            if (r0 < r1) goto L14
            androidx.leanback.widget.y0$a r1 = r2.mo18814q(r0)
            int r1 = r1.f17141a
            if (r1 != r3) goto L11
            goto L18
        L11:
            int r0 = r0 + (-1)
            goto L4
        L14:
            int r0 = r2.m18879M()
        L18:
            boolean r3 = r2.m18818u()
            if (r3 == 0) goto L28
            androidx.leanback.widget.y0$a r3 = r2.mo18814q(r0)
            int r3 = r3.f17186c
            int r3 = -r3
            int r1 = r2.f17135d
            goto L3f
        L28:
            androidx.leanback.widget.y0$a r3 = r2.mo18814q(r0)
            int r3 = r3.f17186c
            int r1 = r2.f17135d
            int r3 = r3 + r1
        L31:
            int r0 = r0 + 1
            int r1 = r2.m18879M()
            if (r0 > r1) goto L41
            androidx.leanback.widget.y0$a r1 = r2.mo18814q(r0)
            int r1 = r1.f17185b
        L3f:
            int r3 = r3 - r1
            goto L31
        L41:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.leanback.widget.AbstractC3773y0.m18874K(int):int");
    }

    /* JADX INFO: renamed from: H */
    protected final boolean m18875H(int i8, boolean z8) {
        int i9;
        int iMo18254c;
        int i10;
        if (this.f17181j.m33819h() == 0) {
            return false;
        }
        int count = this.f17133b.getCount();
        int i11 = this.f17138g;
        if (i11 >= 0) {
            i9 = i11 + 1;
            iMo18254c = this.f17133b.mo18254c(i11);
        } else {
            int i12 = this.f17140i;
            i9 = i12 != -1 ? i12 : 0;
            if (i9 > m18879M() + 1 || i9 < m18878L()) {
                this.f17181j.m33815c();
                return false;
            }
            if (i9 > m18879M()) {
                return false;
            }
            iMo18254c = Integer.MAX_VALUE;
        }
        int iM18879M = m18879M();
        int i13 = i9;
        while (i13 < count && i13 <= iM18879M) {
            a aVarMo18814q = mo18814q(i13);
            if (iMo18254c != Integer.MAX_VALUE) {
                iMo18254c += aVarMo18814q.f17185b;
            }
            int i14 = iMo18254c;
            int i15 = aVarMo18814q.f17141a;
            int iMo18256e = this.f17133b.mo18256e(i13, true, this.f17132a, false);
            if (iMo18256e != aVarMo18814q.f17186c) {
                aVarMo18814q.f17186c = iMo18256e;
                this.f17181j.m33817f(iM18879M - i13);
                i10 = i13;
            } else {
                i10 = iM18879M;
            }
            this.f17138g = i13;
            if (this.f17137f < 0) {
                this.f17137f = i13;
            }
            this.f17133b.mo18255d(this.f17132a[0], i13, iMo18256e, i15, i14);
            if (!z8 && m18802d(i8)) {
                return true;
            }
            int iMo18254c2 = i14 == Integer.MAX_VALUE ? this.f17133b.mo18254c(i13) : i14;
            if (i15 == this.f17136e - 1 && z8) {
                return true;
            }
            i13++;
            iM18879M = i10;
            iMo18254c = iMo18254c2;
        }
        return false;
    }

    /* JADX INFO: renamed from: I */
    protected final int m18876I(int i8, int i9, int i10) {
        int iMo18254c;
        int i11 = this.f17138g;
        if (i11 >= 0 && (i11 != m18879M() || this.f17138g != i8 - 1)) {
            throw new IllegalStateException();
        }
        int i12 = this.f17138g;
        if (i12 < 0) {
            iMo18254c = (this.f17181j.m33819h() <= 0 || i8 != m18879M() + 1) ? 0 : m18874K(i9);
        } else {
            iMo18254c = i10 - this.f17133b.mo18254c(i12);
        }
        a aVar = new a(i9, iMo18254c, 0);
        this.f17181j.m33814b(aVar);
        Object obj = this.f17183l;
        if (obj != null) {
            aVar.f17186c = this.f17184m;
            this.f17183l = null;
        } else {
            aVar.f17186c = this.f17133b.mo18256e(i8, true, this.f17132a, false);
            obj = this.f17132a[0];
        }
        Object obj2 = obj;
        if (this.f17181j.m33819h() == 1) {
            this.f17138g = i8;
            this.f17137f = i8;
            this.f17182k = i8;
        } else {
            int i13 = this.f17138g;
            if (i13 < 0) {
                this.f17138g = i8;
                this.f17137f = i8;
            } else {
                this.f17138g = i13 + 1;
            }
        }
        this.f17133b.mo18255d(obj2, i8, aVar.f17186c, i9, i10);
        return aVar.f17186c;
    }

    /* JADX INFO: renamed from: J */
    protected abstract boolean mo18877J(int i8, boolean z8);

    /* JADX INFO: renamed from: L */
    public final int m18878L() {
        return this.f17182k;
    }

    /* JADX INFO: renamed from: M */
    public final int m18879M() {
        return (this.f17182k + this.f17181j.m33819h()) - 1;
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final a mo18814q(int i8) {
        int i9 = i8 - this.f17182k;
        if (i9 < 0 || i9 >= this.f17181j.m33819h()) {
            return null;
        }
        return (a) this.f17181j.m33816e(i9);
    }

    /* JADX INFO: renamed from: O */
    protected final boolean m18881O(int i8, boolean z8) {
        int i9;
        int iMo18254c;
        int i10;
        if (this.f17181j.m33819h() == 0) {
            return false;
        }
        int i11 = this.f17137f;
        if (i11 >= 0) {
            iMo18254c = this.f17133b.mo18254c(i11);
            i10 = mo18814q(this.f17137f).f17185b;
            i9 = this.f17137f - 1;
        } else {
            int i12 = this.f17140i;
            i9 = i12 != -1 ? i12 : 0;
            if (i9 > m18879M() || i9 < m18878L() - 1) {
                this.f17181j.m33815c();
                return false;
            }
            if (i9 < m18878L()) {
                return false;
            }
            iMo18254c = Integer.MAX_VALUE;
            i10 = 0;
        }
        int iMax = Math.max(this.f17133b.mo18252a(), this.f17182k);
        for (int i13 = i9; i13 >= iMax; i13--) {
            a aVarMo18814q = mo18814q(i13);
            int i14 = aVarMo18814q.f17141a;
            int iMo18256e = this.f17133b.mo18256e(i13, false, this.f17132a, false);
            if (iMo18256e != aVarMo18814q.f17186c) {
                this.f17181j.m33818g((i13 + 1) - this.f17182k);
                this.f17182k = this.f17137f;
                this.f17183l = this.f17132a[0];
                this.f17184m = iMo18256e;
                return false;
            }
            this.f17137f = i13;
            if (this.f17138g < 0) {
                this.f17138g = i13;
            }
            this.f17133b.mo18255d(this.f17132a[0], i13, iMo18256e, i14, iMo18254c - i10);
            if (!z8 && m18803e(i8)) {
                return true;
            }
            iMo18254c = this.f17133b.mo18254c(i13);
            i10 = aVarMo18814q.f17185b;
            if (i14 == 0 && z8) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    protected final int m18882P(int i8, int i9, int i10) {
        int i11 = this.f17137f;
        if (i11 >= 0 && (i11 != m18878L() || this.f17137f != i8 + 1)) {
            throw new IllegalStateException();
        }
        int i12 = this.f17182k;
        a aVarMo18814q = i12 >= 0 ? mo18814q(i12) : null;
        int iMo18254c = this.f17133b.mo18254c(this.f17182k);
        a aVar = new a(i9, 0, 0);
        this.f17181j.m33813a(aVar);
        Object obj = this.f17183l;
        if (obj != null) {
            aVar.f17186c = this.f17184m;
            this.f17183l = null;
        } else {
            aVar.f17186c = this.f17133b.mo18256e(i8, false, this.f17132a, false);
            obj = this.f17132a[0];
        }
        Object obj2 = obj;
        this.f17137f = i8;
        this.f17182k = i8;
        if (this.f17138g < 0) {
            this.f17138g = i8;
        }
        int i13 = !this.f17134c ? i10 - aVar.f17186c : i10 + aVar.f17186c;
        if (aVarMo18814q != null) {
            aVarMo18814q.f17185b = iMo18254c - i13;
        }
        this.f17133b.mo18255d(obj2, i8, aVar.f17186c, i9, i13);
        return aVar.f17186c;
    }

    /* JADX INFO: renamed from: Q */
    protected abstract boolean mo18883Q(int i8, boolean z8);

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: c */
    protected final boolean mo18801c(int i8, boolean z8) {
        if (this.f17133b.getCount() == 0) {
            return false;
        }
        if (!z8 && m18802d(i8)) {
            return false;
        }
        try {
            if (m18875H(i8, z8)) {
                return true;
            }
            return mo18877J(i8, z8);
        } finally {
            this.f17132a[0] = null;
            this.f17183l = null;
        }
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: o */
    public final C7166f[] mo18812o(int i8, int i9) {
        for (int i10 = 0; i10 < this.f17136e; i10++) {
            this.f17139h[i10].m33822b();
        }
        if (i8 >= 0) {
            while (i8 <= i9) {
                C7166f c7166f = this.f17139h[mo18814q(i8).f17141a];
                if (c7166f.m33826g() <= 0 || c7166f.m33824e() != i8 - 1) {
                    c7166f.m33821a(i8);
                    c7166f.m33821a(i8);
                } else {
                    c7166f.m33825f();
                    c7166f.m33821a(i8);
                }
                i8++;
            }
        }
        return this.f17139h;
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: t */
    public void mo18817t(int i8) {
        super.mo18817t(i8);
        this.f17181j.m33817f((m18879M() - i8) + 1);
        if (this.f17181j.m33819h() == 0) {
            this.f17182k = -1;
        }
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: x */
    protected final boolean mo18821x(int i8, boolean z8) {
        if (this.f17133b.getCount() == 0) {
            return false;
        }
        if (!z8 && m18803e(i8)) {
            return false;
        }
        try {
            if (m18881O(i8, z8)) {
                return true;
            }
            return mo18883Q(i8, z8);
        } finally {
            this.f17132a[0] = null;
            this.f17183l = null;
        }
    }
}
