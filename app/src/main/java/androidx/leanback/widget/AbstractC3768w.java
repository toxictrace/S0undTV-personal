package androidx.leanback.widget;

import android.util.SparseIntArray;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import p408s.C7166f;

/* JADX INFO: renamed from: androidx.leanback.widget.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3768w {

    /* JADX INFO: renamed from: b */
    protected b f17133b;

    /* JADX INFO: renamed from: c */
    protected boolean f17134c;

    /* JADX INFO: renamed from: d */
    protected int f17135d;

    /* JADX INFO: renamed from: e */
    protected int f17136e;

    /* JADX INFO: renamed from: h */
    protected C7166f[] f17139h;

    /* JADX INFO: renamed from: a */
    Object[] f17132a = new Object[1];

    /* JADX INFO: renamed from: f */
    protected int f17137f = -1;

    /* JADX INFO: renamed from: g */
    protected int f17138g = -1;

    /* JADX INFO: renamed from: i */
    protected int f17140i = -1;

    /* JADX INFO: renamed from: androidx.leanback.widget.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        int f17141a;

        a(int i8) {
            this.f17141a = i8;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.w$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
        /* JADX INFO: renamed from: a */
        int mo18252a();

        /* JADX INFO: renamed from: b */
        int mo18253b(int i8);

        /* JADX INFO: renamed from: c */
        int mo18254c(int i8);

        /* JADX INFO: renamed from: d */
        void mo18255d(Object obj, int i8, int i9, int i10, int i11);

        /* JADX INFO: renamed from: e */
        int mo18256e(int i8, boolean z8, Object[] objArr, boolean z9);

        int getCount();

        void removeItem(int i8);
    }

    AbstractC3768w() {
    }

    /* JADX INFO: renamed from: B */
    private void m18791B() {
        if (this.f17138g < this.f17137f) {
            m18793A();
        }
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC3768w m18792g(int i8) {
        if (i8 == 1) {
            return new C3769w0();
        }
        C3775z0 c3775z0 = new C3775z0();
        c3775z0.m18794C(i8);
        return c3775z0;
    }

    /* JADX INFO: renamed from: A */
    public void m18793A() {
        this.f17138g = -1;
        this.f17137f = -1;
    }

    /* JADX INFO: renamed from: C */
    void m18794C(int i8) {
        if (i8 <= 0) {
            throw new IllegalArgumentException();
        }
        if (this.f17136e == i8) {
            return;
        }
        this.f17136e = i8;
        this.f17139h = new C7166f[i8];
        for (int i9 = 0; i9 < this.f17136e; i9++) {
            this.f17139h[i9] = new C7166f();
        }
    }

    /* JADX INFO: renamed from: D */
    public void m18795D(b bVar) {
        this.f17133b = bVar;
    }

    /* JADX INFO: renamed from: E */
    public final void m18796E(boolean z8) {
        this.f17134c = z8;
    }

    /* JADX INFO: renamed from: F */
    public final void m18797F(int i8) {
        this.f17135d = i8;
    }

    /* JADX INFO: renamed from: G */
    public void m18798G(int i8) {
        this.f17140i = i8;
    }

    /* JADX INFO: renamed from: a */
    public boolean m18799a() {
        return mo18801c(this.f17134c ? Integer.MAX_VALUE : Integer.MIN_VALUE, true);
    }

    /* JADX INFO: renamed from: b */
    public final void m18800b(int i8) {
        mo18801c(i8, false);
    }

    /* JADX INFO: renamed from: c */
    protected abstract boolean mo18801c(int i8, boolean z8);

    /* JADX INFO: renamed from: d */
    protected final boolean m18802d(int i8) {
        if (this.f17138g < 0) {
            return false;
        }
        if (this.f17134c) {
            return m18809l(true, null) <= i8 + this.f17135d;
        }
        return m18807j(false, null) >= i8 - this.f17135d;
    }

    /* JADX INFO: renamed from: e */
    protected final boolean m18803e(int i8) {
        if (this.f17138g < 0) {
            return false;
        }
        if (this.f17134c) {
            return m18807j(false, null) >= i8 - this.f17135d;
        }
        return m18809l(true, null) <= i8 + this.f17135d;
    }

    /* JADX INFO: renamed from: h */
    public void m18805h(int[] iArr, int i8, SparseIntArray sparseIntArray) {
        int iM18813p = m18813p();
        int iBinarySearch = iM18813p >= 0 ? Arrays.binarySearch(iArr, 0, i8, iM18813p) : 0;
        if (iBinarySearch < 0) {
            int iMo18254c = this.f17134c ? (this.f17133b.mo18254c(iM18813p) - this.f17133b.mo18253b(iM18813p)) - this.f17135d : this.f17133b.mo18254c(iM18813p) + this.f17133b.mo18253b(iM18813p) + this.f17135d;
            for (int i9 = (-iBinarySearch) - 1; i9 < i8; i9++) {
                int i10 = iArr[i9];
                int i11 = sparseIntArray.get(i10);
                int i12 = i11 < 0 ? 0 : i11;
                int iMo18256e = this.f17133b.mo18256e(i10, true, this.f17132a, true);
                this.f17133b.mo18255d(this.f17132a[0], i10, iMo18256e, i12, iMo18254c);
                iMo18254c = this.f17134c ? (iMo18254c - iMo18256e) - this.f17135d : iMo18254c + iMo18256e + this.f17135d;
            }
        }
        int iM18810m = m18810m();
        int iBinarySearch2 = iM18810m >= 0 ? Arrays.binarySearch(iArr, 0, i8, iM18810m) : 0;
        if (iBinarySearch2 < 0) {
            int i13 = (-iBinarySearch2) - 2;
            int iMo18254c2 = this.f17134c ? this.f17133b.mo18254c(iM18810m) : this.f17133b.mo18254c(iM18810m);
            while (i13 >= 0) {
                int i14 = iArr[i13];
                int i15 = sparseIntArray.get(i14);
                int i16 = i15 < 0 ? 0 : i15;
                int iMo18256e2 = this.f17133b.mo18256e(i14, false, this.f17132a, true);
                int i17 = this.f17134c ? iMo18254c2 + this.f17135d + iMo18256e2 : (iMo18254c2 - this.f17135d) - iMo18256e2;
                this.f17133b.mo18255d(this.f17132a[0], i14, iMo18256e2, i16, i17);
                i13--;
                iMo18254c2 = i17;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    protected abstract int mo18806i(boolean z8, int i8, int[] iArr);

    /* JADX INFO: renamed from: j */
    public final int m18807j(boolean z8, int[] iArr) {
        return mo18806i(z8, this.f17134c ? this.f17137f : this.f17138g, iArr);
    }

    /* JADX INFO: renamed from: k */
    protected abstract int mo18808k(boolean z8, int i8, int[] iArr);

    /* JADX INFO: renamed from: l */
    public final int m18809l(boolean z8, int[] iArr) {
        return mo18808k(z8, this.f17134c ? this.f17138g : this.f17137f, iArr);
    }

    /* JADX INFO: renamed from: m */
    public final int m18810m() {
        return this.f17137f;
    }

    /* JADX INFO: renamed from: n */
    public final C7166f[] m18811n() {
        return mo18812o(m18810m(), m18813p());
    }

    /* JADX INFO: renamed from: o */
    public abstract C7166f[] mo18812o(int i8, int i9);

    /* JADX INFO: renamed from: p */
    public final int m18813p() {
        return this.f17138g;
    }

    /* JADX INFO: renamed from: q */
    public abstract a mo18814q(int i8);

    /* JADX INFO: renamed from: r */
    public int m18815r() {
        return this.f17136e;
    }

    /* JADX INFO: renamed from: s */
    public final int m18816s(int i8) {
        a aVarMo18814q = mo18814q(i8);
        if (aVarMo18814q == null) {
            return -1;
        }
        return aVarMo18814q.f17141a;
    }

    /* JADX INFO: renamed from: t */
    public void mo18817t(int i8) {
        int i9;
        if (i8 >= 0 && (i9 = this.f17138g) >= 0) {
            if (i9 >= i8) {
                this.f17138g = i8 - 1;
            }
            m18791B();
            if (m18810m() < 0) {
                m18798G(i8);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public boolean m18818u() {
        return this.f17134c;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m18819v() {
        return mo18821x(this.f17134c ? Integer.MIN_VALUE : Integer.MAX_VALUE, true);
    }

    /* JADX INFO: renamed from: w */
    public final void m18820w(int i8) {
        mo18821x(i8, false);
    }

    /* JADX INFO: renamed from: x */
    protected abstract boolean mo18821x(int i8, boolean z8);

    /* JADX INFO: renamed from: y */
    public void m18822y(int i8, int i9) {
        while (true) {
            int i10 = this.f17138g;
            if (i10 >= this.f17137f && i10 > i8) {
                if (!this.f17134c) {
                    if (this.f17133b.mo18254c(i10) < i9) {
                        break;
                    }
                    this.f17133b.removeItem(this.f17138g);
                    this.f17138g--;
                } else {
                    if (this.f17133b.mo18254c(i10) > i9) {
                        break;
                    }
                    this.f17133b.removeItem(this.f17138g);
                    this.f17138g--;
                }
            } else {
                break;
            }
        }
        m18791B();
    }

    /* JADX INFO: renamed from: z */
    public void m18823z(int i8, int i9) {
        while (true) {
            int i10 = this.f17138g;
            int i11 = this.f17137f;
            if (i10 >= i11 && i11 < i8) {
                int iMo18253b = this.f17133b.mo18253b(i11);
                if (!this.f17134c) {
                    if (this.f17133b.mo18254c(this.f17137f) + iMo18253b > i9) {
                        break;
                    }
                    this.f17133b.removeItem(this.f17137f);
                    this.f17137f++;
                } else {
                    if (this.f17133b.mo18254c(this.f17137f) - iMo18253b < i9) {
                        break;
                    }
                    this.f17133b.removeItem(this.f17137f);
                    this.f17137f++;
                }
            } else {
                break;
            }
        }
        m18791B();
    }

    /* JADX INFO: renamed from: f */
    public void mo18804f(int i8, int i9, RecyclerView.AbstractC4092q.c cVar) {
    }
}
