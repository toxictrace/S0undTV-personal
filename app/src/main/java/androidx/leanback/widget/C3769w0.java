package androidx.leanback.widget;

import androidx.recyclerview.widget.RecyclerView;
import p408s.C7166f;

/* JADX INFO: renamed from: androidx.leanback.widget.w0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3769w0 extends AbstractC3768w {

    /* JADX INFO: renamed from: j */
    private final AbstractC3768w.a f17142j = new AbstractC3768w.a(0);

    C3769w0() {
        m18794C(1);
    }

    /* JADX INFO: renamed from: H */
    int m18824H() {
        int i8 = this.f17138g;
        if (i8 >= 0) {
            return i8 + 1;
        }
        int i9 = this.f17140i;
        if (i9 != -1) {
            return Math.min(i9, this.f17133b.getCount() - 1);
        }
        return 0;
    }

    /* JADX INFO: renamed from: I */
    int m18825I() {
        int i8 = this.f17137f;
        if (i8 >= 0) {
            return i8 - 1;
        }
        int i9 = this.f17140i;
        return i9 != -1 ? Math.min(i9, this.f17133b.getCount() - 1) : this.f17133b.getCount() - 1;
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: c */
    protected final boolean mo18801c(int i8, boolean z8) {
        int iMo18254c;
        if (this.f17133b.getCount() == 0) {
            return false;
        }
        if (!z8 && m18802d(i8)) {
            return false;
        }
        int iM18824H = m18824H();
        boolean z9 = false;
        while (iM18824H < this.f17133b.getCount()) {
            int iMo18256e = this.f17133b.mo18256e(iM18824H, true, this.f17132a, false);
            if (this.f17137f < 0 || this.f17138g < 0) {
                iMo18254c = this.f17134c ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                this.f17137f = iM18824H;
                this.f17138g = iM18824H;
            } else {
                if (this.f17134c) {
                    int i9 = iM18824H - 1;
                    iMo18254c = (this.f17133b.mo18254c(i9) - this.f17133b.mo18253b(i9)) - this.f17135d;
                } else {
                    int i10 = iM18824H - 1;
                    iMo18254c = this.f17133b.mo18254c(i10) + this.f17133b.mo18253b(i10) + this.f17135d;
                }
                this.f17138g = iM18824H;
            }
            this.f17133b.mo18255d(this.f17132a[0], iM18824H, iMo18256e, 0, iMo18254c);
            if (z8 || m18802d(i8)) {
                return true;
            }
            iM18824H++;
            z9 = true;
        }
        return z9;
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: f */
    public void mo18804f(int i8, int i9, RecyclerView.AbstractC4092q.c cVar) {
        int iM18825I;
        int iMo18254c;
        if (!this.f17134c ? i9 < 0 : i9 > 0) {
            if (m18813p() == this.f17133b.getCount() - 1) {
                return;
            }
            iM18825I = m18824H();
            int iMo18253b = this.f17133b.mo18253b(this.f17138g) + this.f17135d;
            int iMo18254c2 = this.f17133b.mo18254c(this.f17138g);
            if (this.f17134c) {
                iMo18253b = -iMo18253b;
            }
            iMo18254c = iMo18253b + iMo18254c2;
        } else {
            if (m18810m() == 0) {
                return;
            }
            iM18825I = m18825I();
            iMo18254c = this.f17133b.mo18254c(this.f17137f) + (this.f17134c ? this.f17135d : -this.f17135d);
        }
        cVar.mo21227a(iM18825I, Math.abs(iMo18254c - i8));
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: i */
    protected final int mo18806i(boolean z8, int i8, int[] iArr) {
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i8;
        }
        return this.f17134c ? this.f17133b.mo18254c(i8) : this.f17133b.mo18254c(i8) + this.f17133b.mo18253b(i8);
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: k */
    protected final int mo18808k(boolean z8, int i8, int[] iArr) {
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i8;
        }
        return this.f17134c ? this.f17133b.mo18254c(i8) - this.f17133b.mo18253b(i8) : this.f17133b.mo18254c(i8);
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: o */
    public final C7166f[] mo18812o(int i8, int i9) {
        this.f17139h[0].m33822b();
        this.f17139h[0].m33821a(i8);
        this.f17139h[0].m33821a(i9);
        return this.f17139h;
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: q */
    public final AbstractC3768w.a mo18814q(int i8) {
        return this.f17142j;
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: x */
    protected final boolean mo18821x(int i8, boolean z8) {
        int iMo18254c;
        if (this.f17133b.getCount() == 0) {
            return false;
        }
        if (!z8 && m18803e(i8)) {
            return false;
        }
        int iMo18252a = this.f17133b.mo18252a();
        boolean z9 = false;
        for (int iM18825I = m18825I(); iM18825I >= iMo18252a; iM18825I--) {
            int iMo18256e = this.f17133b.mo18256e(iM18825I, false, this.f17132a, false);
            if (this.f17137f < 0 || this.f17138g < 0) {
                iMo18254c = this.f17134c ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                this.f17137f = iM18825I;
                this.f17138g = iM18825I;
            } else {
                iMo18254c = this.f17134c ? this.f17133b.mo18254c(iM18825I + 1) + this.f17135d + iMo18256e : (this.f17133b.mo18254c(iM18825I + 1) - this.f17135d) - iMo18256e;
                this.f17137f = iM18825I;
            }
            this.f17133b.mo18255d(this.f17132a[0], iM18825I, iMo18256e, 0, iMo18254c);
            z9 = true;
            if (z8 || m18803e(i8)) {
                break;
            }
        }
        return z9;
    }
}
