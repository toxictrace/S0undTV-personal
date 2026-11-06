package p135P;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: P.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1837D {

    /* JADX INFO: renamed from: a */
    private ViewParent f8129a;

    /* JADX INFO: renamed from: b */
    private ViewParent f8130b;

    /* JADX INFO: renamed from: c */
    private final View f8131c;

    /* JADX INFO: renamed from: d */
    private boolean f8132d;

    /* JADX INFO: renamed from: e */
    private int[] f8133e;

    public C1837D(View view) {
        this.f8131c = view;
    }

    /* JADX INFO: renamed from: g */
    private boolean m8862g(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        ViewParent viewParentM8863h;
        int i13;
        int i14;
        int[] iArr3;
        if (!m8874l() || (viewParentM8863h = m8863h(i12)) == null) {
            return false;
        }
        if (i8 == 0 && i9 == 0 && i10 == 0 && i11 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f8131c.getLocationInWindow(iArr);
            i13 = iArr[0];
            i14 = iArr[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr2 == null) {
            int[] iArrM8864i = m8864i();
            iArrM8864i[0] = 0;
            iArrM8864i[1] = 0;
            iArr3 = iArrM8864i;
        } else {
            iArr3 = iArr2;
        }
        AbstractC1903i0.m9155d(viewParentM8863h, this.f8131c, i8, i9, i10, i11, i12, iArr3);
        if (iArr != null) {
            this.f8131c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i13;
            iArr[1] = iArr[1] - i14;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private ViewParent m8863h(int i8) {
        if (i8 == 0) {
            return this.f8129a;
        }
        if (i8 != 1) {
            return null;
        }
        return this.f8130b;
    }

    /* JADX INFO: renamed from: i */
    private int[] m8864i() {
        if (this.f8133e == null) {
            this.f8133e = new int[2];
        }
        return this.f8133e;
    }

    /* JADX INFO: renamed from: n */
    private void m8865n(int i8, ViewParent viewParent) {
        if (i8 == 0) {
            this.f8129a = viewParent;
        } else {
            if (i8 != 1) {
                return;
            }
            this.f8130b = viewParent;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m8866a(float f9, float f10, boolean z8) {
        ViewParent viewParentM8863h;
        if (!m8874l() || (viewParentM8863h = m8863h(0)) == null) {
            return false;
        }
        return AbstractC1903i0.m9152a(viewParentM8863h, this.f8131c, f9, f10, z8);
    }

    /* JADX INFO: renamed from: b */
    public boolean m8867b(float f9, float f10) {
        ViewParent viewParentM8863h;
        if (!m8874l() || (viewParentM8863h = m8863h(0)) == null) {
            return false;
        }
        return AbstractC1903i0.m9153b(viewParentM8863h, this.f8131c, f9, f10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m8868c(int i8, int i9, int[] iArr, int[] iArr2) {
        return m8869d(i8, i9, iArr, iArr2, 0);
    }

    /* JADX INFO: renamed from: d */
    public boolean m8869d(int i8, int i9, int[] iArr, int[] iArr2, int i10) {
        ViewParent viewParentM8863h;
        int i11;
        int i12;
        if (!m8874l() || (viewParentM8863h = m8863h(i10)) == null) {
            return false;
        }
        if (i8 == 0 && i9 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f8131c.getLocationInWindow(iArr2);
            i11 = iArr2[0];
            i12 = iArr2[1];
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (iArr == null) {
            iArr = m8864i();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        AbstractC1903i0.m9154c(viewParentM8863h, this.f8131c, i8, i9, iArr3, i10);
        if (iArr2 != null) {
            this.f8131c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i11;
            iArr2[1] = iArr2[1] - i12;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public void m8870e(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        m8862g(i8, i9, i10, i11, iArr, i12, iArr2);
    }

    /* JADX INFO: renamed from: f */
    public boolean m8871f(int i8, int i9, int i10, int i11, int[] iArr) {
        return m8862g(i8, i9, i10, i11, iArr, 0, null);
    }

    /* JADX INFO: renamed from: j */
    public boolean m8872j() {
        return m8873k(0);
    }

    /* JADX INFO: renamed from: k */
    public boolean m8873k(int i8) {
        return m8863h(i8) != null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m8874l() {
        return this.f8132d;
    }

    /* JADX INFO: renamed from: m */
    public void m8875m(boolean z8) {
        if (this.f8132d) {
            AbstractC1883a0.m9025u0(this.f8131c);
        }
        this.f8132d = z8;
    }

    /* JADX INFO: renamed from: o */
    public boolean m8876o(int i8) {
        return m8877p(i8, 0);
    }

    /* JADX INFO: renamed from: p */
    public boolean m8877p(int i8, int i9) {
        if (m8873k(i9)) {
            return true;
        }
        if (!m8874l()) {
            return false;
        }
        View view = this.f8131c;
        for (ViewParent parent = this.f8131c.getParent(); parent != null; parent = parent.getParent()) {
            if (AbstractC1903i0.m9157f(parent, view, this.f8131c, i8, i9)) {
                m8865n(i9, parent);
                AbstractC1903i0.m9156e(parent, view, this.f8131c, i8, i9);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public void m8878q() {
        m8879r(0);
    }

    /* JADX INFO: renamed from: r */
    public void m8879r(int i8) {
        ViewParent viewParentM8863h = m8863h(i8);
        if (viewParentM8863h != null) {
            AbstractC1903i0.m9158g(viewParentM8863h, this.f8131c, i8);
            m8865n(i8, null);
        }
    }
}
