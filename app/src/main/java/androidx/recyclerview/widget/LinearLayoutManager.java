package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
import p144Q.C2031y;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC4092q implements RecyclerView.AbstractC4070A.b {

    /* JADX INFO: renamed from: A */
    int f18759A;

    /* JADX INFO: renamed from: B */
    int f18760B;

    /* JADX INFO: renamed from: C */
    private boolean f18761C;

    /* JADX INFO: renamed from: D */
    C4069d f18762D;

    /* JADX INFO: renamed from: E */
    final C4066a f18763E;

    /* JADX INFO: renamed from: F */
    private final C4067b f18764F;

    /* JADX INFO: renamed from: G */
    private int f18765G;

    /* JADX INFO: renamed from: H */
    private int[] f18766H;

    /* JADX INFO: renamed from: s */
    int f18767s;

    /* JADX INFO: renamed from: t */
    private C4068c f18768t;

    /* JADX INFO: renamed from: u */
    AbstractC4120m f18769u;

    /* JADX INFO: renamed from: v */
    private boolean f18770v;

    /* JADX INFO: renamed from: w */
    private boolean f18771w;

    /* JADX INFO: renamed from: x */
    boolean f18772x;

    /* JADX INFO: renamed from: y */
    private boolean f18773y;

    /* JADX INFO: renamed from: z */
    private boolean f18774z;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4066a {

        /* JADX INFO: renamed from: a */
        AbstractC4120m f18775a;

        /* JADX INFO: renamed from: b */
        int f18776b;

        /* JADX INFO: renamed from: c */
        int f18777c;

        /* JADX INFO: renamed from: d */
        boolean f18778d;

        /* JADX INFO: renamed from: e */
        boolean f18779e;

        C4066a() {
            m20817e();
        }

        /* JADX INFO: renamed from: a */
        void m20813a() {
            this.f18777c = this.f18778d ? this.f18775a.mo21565i() : this.f18775a.mo21569m();
        }

        /* JADX INFO: renamed from: b */
        public void m20814b(View view, int i8) {
            if (this.f18778d) {
                this.f18777c = this.f18775a.mo21560d(view) + this.f18775a.m21571o();
            } else {
                this.f18777c = this.f18775a.mo21563g(view);
            }
            this.f18776b = i8;
        }

        /* JADX INFO: renamed from: c */
        public void m20815c(View view, int i8) {
            int iM21571o = this.f18775a.m21571o();
            if (iM21571o >= 0) {
                m20814b(view, i8);
                return;
            }
            this.f18776b = i8;
            if (this.f18778d) {
                int iMo21565i = (this.f18775a.mo21565i() - iM21571o) - this.f18775a.mo21560d(view);
                this.f18777c = this.f18775a.mo21565i() - iMo21565i;
                if (iMo21565i > 0) {
                    int iMo21561e = this.f18777c - this.f18775a.mo21561e(view);
                    int iMo21569m = this.f18775a.mo21569m();
                    int iMin = iMo21561e - (iMo21569m + Math.min(this.f18775a.mo21563g(view) - iMo21569m, 0));
                    if (iMin < 0) {
                        this.f18777c += Math.min(iMo21565i, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo21563g = this.f18775a.mo21563g(view);
            int iMo21569m2 = iMo21563g - this.f18775a.mo21569m();
            this.f18777c = iMo21563g;
            if (iMo21569m2 > 0) {
                int iMo21565i2 = (this.f18775a.mo21565i() - Math.min(0, (this.f18775a.mo21565i() - iM21571o) - this.f18775a.mo21560d(view))) - (iMo21563g + this.f18775a.mo21561e(view));
                if (iMo21565i2 < 0) {
                    this.f18777c -= Math.min(iMo21569m2, -iMo21565i2);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        boolean m20816d(View view, RecyclerView.C4071B c4071b) {
            RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
            return !c4093r.m21231d() && c4093r.m21229b() >= 0 && c4093r.m21229b() < c4071b.m20993c();
        }

        /* JADX INFO: renamed from: e */
        void m20817e() {
            this.f18776b = -1;
            this.f18777c = Integer.MIN_VALUE;
            this.f18778d = false;
            this.f18779e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f18776b + ", mCoordinate=" + this.f18777c + ", mLayoutFromEnd=" + this.f18778d + ", mValid=" + this.f18779e + '}';
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static class C4067b {

        /* JADX INFO: renamed from: a */
        public int f18780a;

        /* JADX INFO: renamed from: b */
        public boolean f18781b;

        /* JADX INFO: renamed from: c */
        public boolean f18782c;

        /* JADX INFO: renamed from: d */
        public boolean f18783d;

        protected C4067b() {
        }

        /* JADX INFO: renamed from: a */
        void m20818a() {
            this.f18780a = 0;
            this.f18781b = false;
            this.f18782c = false;
            this.f18783d = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4068c {

        /* JADX INFO: renamed from: b */
        int f18785b;

        /* JADX INFO: renamed from: c */
        int f18786c;

        /* JADX INFO: renamed from: d */
        int f18787d;

        /* JADX INFO: renamed from: e */
        int f18788e;

        /* JADX INFO: renamed from: f */
        int f18789f;

        /* JADX INFO: renamed from: g */
        int f18790g;

        /* JADX INFO: renamed from: k */
        int f18794k;

        /* JADX INFO: renamed from: m */
        boolean f18796m;

        /* JADX INFO: renamed from: a */
        boolean f18784a = true;

        /* JADX INFO: renamed from: h */
        int f18791h = 0;

        /* JADX INFO: renamed from: i */
        int f18792i = 0;

        /* JADX INFO: renamed from: j */
        boolean f18793j = false;

        /* JADX INFO: renamed from: l */
        List f18795l = null;

        C4068c() {
        }

        /* JADX INFO: renamed from: e */
        private View m20819e() {
            int size = this.f18795l.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = ((RecyclerView.AbstractC4075F) this.f18795l.get(i8)).f18936n;
                RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
                if (!c4093r.m21231d() && this.f18787d == c4093r.m21229b()) {
                    m20821b(view);
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public void m20820a() {
            m20821b(null);
        }

        /* JADX INFO: renamed from: b */
        public void m20821b(View view) {
            View viewM20824f = m20824f(view);
            if (viewM20824f == null) {
                this.f18787d = -1;
            } else {
                this.f18787d = ((RecyclerView.C4093r) viewM20824f.getLayoutParams()).m21229b();
            }
        }

        /* JADX INFO: renamed from: c */
        boolean m20822c(RecyclerView.C4071B c4071b) {
            int i8 = this.f18787d;
            return i8 >= 0 && i8 < c4071b.m20993c();
        }

        /* JADX INFO: renamed from: d */
        View m20823d(RecyclerView.C4098w c4098w) {
            if (this.f18795l != null) {
                return m20819e();
            }
            View viewM21288o = c4098w.m21288o(this.f18787d);
            this.f18787d += this.f18788e;
            return viewM21288o;
        }

        /* JADX INFO: renamed from: f */
        public View m20824f(View view) {
            int iM21229b;
            int size = this.f18795l.size();
            View view2 = null;
            int i8 = Integer.MAX_VALUE;
            for (int i9 = 0; i9 < size; i9++) {
                View view3 = ((RecyclerView.AbstractC4075F) this.f18795l.get(i9)).f18936n;
                RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view3.getLayoutParams();
                if (view3 != view && !c4093r.m21231d() && (iM21229b = (c4093r.m21229b() - this.f18787d) * this.f18788e) >= 0 && iM21229b < i8) {
                    if (iM21229b == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i8 = iM21229b;
                }
            }
            return view2;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4069d implements Parcelable {
        public static final Parcelable.Creator<C4069d> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        int f18797n;

        /* JADX INFO: renamed from: o */
        int f18798o;

        /* JADX INFO: renamed from: p */
        boolean f18799p;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4069d createFromParcel(Parcel parcel) {
                return new C4069d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C4069d[] newArray(int i8) {
                return new C4069d[i8];
            }
        }

        public C4069d() {
        }

        /* JADX INFO: renamed from: a */
        boolean m20825a() {
            return this.f18797n >= 0;
        }

        /* JADX INFO: renamed from: c */
        void m20826c() {
            this.f18797n = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeInt(this.f18797n);
            parcel.writeInt(this.f18798o);
            parcel.writeInt(this.f18799p ? 1 : 0);
        }

        C4069d(Parcel parcel) {
            this.f18797n = parcel.readInt();
            this.f18798o = parcel.readInt();
            this.f18799p = parcel.readInt() == 1;
        }

        public C4069d(C4069d c4069d) {
            this.f18797n = c4069d.f18797n;
            this.f18798o = c4069d.f18798o;
            this.f18799p = c4069d.f18799p;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    /* JADX INFO: renamed from: A2 */
    private void m20758A2(RecyclerView.C4098w c4098w, int i8, int i9) {
        if (i8 == i9) {
            return;
        }
        if (i9 <= i8) {
            while (i8 > i9) {
                m21214u1(i8, c4098w);
                i8--;
            }
        } else {
            for (int i10 = i9 - 1; i10 >= i8; i10--) {
                m21214u1(i10, c4098w);
            }
        }
    }

    /* JADX INFO: renamed from: B2 */
    private void m20759B2(RecyclerView.C4098w c4098w, int i8, int i9) {
        int iM21172P = m21172P();
        if (i8 < 0) {
            return;
        }
        int iMo21564h = (this.f18769u.mo21564h() - i8) + i9;
        if (this.f18772x) {
            for (int i10 = 0; i10 < iM21172P; i10++) {
                View viewM21170O = m21170O(i10);
                if (this.f18769u.mo21563g(viewM21170O) < iMo21564h || this.f18769u.mo21573q(viewM21170O) < iMo21564h) {
                    m20758A2(c4098w, 0, i10);
                    return;
                }
            }
            return;
        }
        int i11 = iM21172P - 1;
        for (int i12 = i11; i12 >= 0; i12--) {
            View viewM21170O2 = m21170O(i12);
            if (this.f18769u.mo21563g(viewM21170O2) < iMo21564h || this.f18769u.mo21573q(viewM21170O2) < iMo21564h) {
                m20758A2(c4098w, i11, i12);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: C2 */
    private void m20760C2(RecyclerView.C4098w c4098w, int i8, int i9) {
        if (i8 < 0) {
            return;
        }
        int i10 = i8 - i9;
        int iM21172P = m21172P();
        if (!this.f18772x) {
            for (int i11 = 0; i11 < iM21172P; i11++) {
                View viewM21170O = m21170O(i11);
                if (this.f18769u.mo21560d(viewM21170O) > i10 || this.f18769u.mo21572p(viewM21170O) > i10) {
                    m20758A2(c4098w, 0, i11);
                    return;
                }
            }
            return;
        }
        int i12 = iM21172P - 1;
        for (int i13 = i12; i13 >= 0; i13--) {
            View viewM21170O2 = m21170O(i13);
            if (this.f18769u.mo21560d(viewM21170O2) > i10 || this.f18769u.mo21572p(viewM21170O2) > i10) {
                m20758A2(c4098w, i12, i13);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: E2 */
    private void m20761E2() {
        if (this.f18767s == 1 || !m20808u2()) {
            this.f18772x = this.f18771w;
        } else {
            this.f18772x = !this.f18771w;
        }
    }

    /* JADX INFO: renamed from: K2 */
    private boolean m20762K2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, C4066a c4066a) {
        View viewMo20739n2;
        boolean z8 = false;
        if (m21172P() == 0) {
            return false;
        }
        View viewM21181b0 = m21181b0();
        if (viewM21181b0 != null && c4066a.m20816d(viewM21181b0, c4071b)) {
            c4066a.m20815c(viewM21181b0, m21200m0(viewM21181b0));
            return true;
        }
        boolean z9 = this.f18770v;
        boolean z10 = this.f18773y;
        if (z9 != z10 || (viewMo20739n2 = mo20739n2(c4098w, c4071b, c4066a.f18778d, z10)) == null) {
            return false;
        }
        c4066a.m20814b(viewMo20739n2, m21200m0(viewMo20739n2));
        if (!c4071b.m20998h() && mo18152T1()) {
            int iMo21563g = this.f18769u.mo21563g(viewMo20739n2);
            int iMo21560d = this.f18769u.mo21560d(viewMo20739n2);
            int iMo21569m = this.f18769u.mo21569m();
            int iMo21565i = this.f18769u.mo21565i();
            boolean z11 = iMo21560d <= iMo21569m && iMo21563g < iMo21569m;
            if (iMo21563g >= iMo21565i && iMo21560d > iMo21565i) {
                z8 = true;
            }
            if (z11 || z8) {
                if (c4066a.f18778d) {
                    iMo21569m = iMo21565i;
                }
                c4066a.f18777c = iMo21569m;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: L2 */
    private boolean m20763L2(RecyclerView.C4071B c4071b, C4066a c4066a) {
        int i8;
        if (!c4071b.m20998h() && (i8 = this.f18759A) != -1) {
            if (i8 >= 0 && i8 < c4071b.m20993c()) {
                c4066a.f18776b = this.f18759A;
                C4069d c4069d = this.f18762D;
                if (c4069d != null && c4069d.m20825a()) {
                    boolean z8 = this.f18762D.f18799p;
                    c4066a.f18778d = z8;
                    if (z8) {
                        c4066a.f18777c = this.f18769u.mo21565i() - this.f18762D.f18798o;
                    } else {
                        c4066a.f18777c = this.f18769u.mo21569m() + this.f18762D.f18798o;
                    }
                    return true;
                }
                if (this.f18760B != Integer.MIN_VALUE) {
                    boolean z9 = this.f18772x;
                    c4066a.f18778d = z9;
                    if (z9) {
                        c4066a.f18777c = this.f18769u.mo21565i() - this.f18760B;
                    } else {
                        c4066a.f18777c = this.f18769u.mo21569m() + this.f18760B;
                    }
                    return true;
                }
                View viewMo20788I = mo20788I(this.f18759A);
                if (viewMo20788I == null) {
                    if (m21172P() > 0) {
                        c4066a.f18778d = (this.f18759A < m21200m0(m21170O(0))) == this.f18772x;
                    }
                    c4066a.m20813a();
                } else {
                    if (this.f18769u.mo21561e(viewMo20788I) > this.f18769u.mo21570n()) {
                        c4066a.m20813a();
                        return true;
                    }
                    if (this.f18769u.mo21563g(viewMo20788I) - this.f18769u.mo21569m() < 0) {
                        c4066a.f18777c = this.f18769u.mo21569m();
                        c4066a.f18778d = false;
                        return true;
                    }
                    if (this.f18769u.mo21565i() - this.f18769u.mo21560d(viewMo20788I) < 0) {
                        c4066a.f18777c = this.f18769u.mo21565i();
                        c4066a.f18778d = true;
                        return true;
                    }
                    c4066a.f18777c = c4066a.f18778d ? this.f18769u.mo21560d(viewMo20788I) + this.f18769u.m21571o() : this.f18769u.mo21563g(viewMo20788I);
                }
                return true;
            }
            this.f18759A = -1;
            this.f18760B = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: M2 */
    private void m20764M2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, C4066a c4066a) {
        if (m20763L2(c4071b, c4066a) || m20762K2(c4098w, c4071b, c4066a)) {
            return;
        }
        c4066a.m20813a();
        c4066a.f18776b = this.f18773y ? c4071b.m20993c() - 1 : 0;
    }

    /* JADX INFO: renamed from: N2 */
    private void m20765N2(int i8, int i9, boolean z8, RecyclerView.C4071B c4071b) {
        int iMo21569m;
        this.f18768t.f18796m = m20784D2();
        this.f18768t.f18789f = i8;
        int[] iArr = this.f18766H;
        iArr[0] = 0;
        iArr[1] = 0;
        mo20793U1(c4071b, iArr);
        int iMax = Math.max(0, this.f18766H[0]);
        int iMax2 = Math.max(0, this.f18766H[1]);
        boolean z9 = i8 == 1;
        C4068c c4068c = this.f18768t;
        int i10 = z9 ? iMax2 : iMax;
        c4068c.f18791h = i10;
        if (!z9) {
            iMax = iMax2;
        }
        c4068c.f18792i = iMax;
        if (z9) {
            c4068c.f18791h = i10 + this.f18769u.mo21566j();
            View viewM20779q2 = m20779q2();
            C4068c c4068c2 = this.f18768t;
            c4068c2.f18788e = this.f18772x ? -1 : 1;
            int iM21200m0 = m21200m0(viewM20779q2);
            C4068c c4068c3 = this.f18768t;
            c4068c2.f18787d = iM21200m0 + c4068c3.f18788e;
            c4068c3.f18785b = this.f18769u.mo21560d(viewM20779q2);
            iMo21569m = this.f18769u.mo21560d(viewM20779q2) - this.f18769u.mo21565i();
        } else {
            View viewM20780r2 = m20780r2();
            this.f18768t.f18791h += this.f18769u.mo21569m();
            C4068c c4068c4 = this.f18768t;
            c4068c4.f18788e = this.f18772x ? 1 : -1;
            int iM21200m1 = m21200m0(viewM20780r2);
            C4068c c4068c5 = this.f18768t;
            c4068c4.f18787d = iM21200m1 + c4068c5.f18788e;
            c4068c5.f18785b = this.f18769u.mo21563g(viewM20780r2);
            iMo21569m = (-this.f18769u.mo21563g(viewM20780r2)) + this.f18769u.mo21569m();
        }
        C4068c c4068c6 = this.f18768t;
        c4068c6.f18786c = i9;
        if (z8) {
            c4068c6.f18786c = i9 - iMo21569m;
        }
        c4068c6.f18790g = iMo21569m;
    }

    /* JADX INFO: renamed from: O2 */
    private void m20766O2(int i8, int i9) {
        this.f18768t.f18786c = this.f18769u.mo21565i() - i9;
        C4068c c4068c = this.f18768t;
        c4068c.f18788e = this.f18772x ? -1 : 1;
        c4068c.f18787d = i8;
        c4068c.f18789f = 1;
        c4068c.f18785b = i9;
        c4068c.f18790g = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: P2 */
    private void m20767P2(C4066a c4066a) {
        m20766O2(c4066a.f18776b, c4066a.f18777c);
    }

    /* JADX INFO: renamed from: Q2 */
    private void m20768Q2(int i8, int i9) {
        this.f18768t.f18786c = i9 - this.f18769u.mo21569m();
        C4068c c4068c = this.f18768t;
        c4068c.f18787d = i8;
        c4068c.f18788e = this.f18772x ? 1 : -1;
        c4068c.f18789f = -1;
        c4068c.f18785b = i9;
        c4068c.f18790g = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: R2 */
    private void m20769R2(C4066a c4066a) {
        m20768Q2(c4066a.f18776b, c4066a.f18777c);
    }

    /* JADX INFO: renamed from: W1 */
    private int m20770W1(RecyclerView.C4071B c4071b) {
        if (m21172P() == 0) {
            return 0;
        }
        m20796b2();
        return AbstractC4123p.m21590a(c4071b, this.f18769u, m20800f2(!this.f18774z, true), m20799e2(!this.f18774z, true), this, this.f18774z);
    }

    /* JADX INFO: renamed from: X1 */
    private int m20771X1(RecyclerView.C4071B c4071b) {
        if (m21172P() == 0) {
            return 0;
        }
        m20796b2();
        return AbstractC4123p.m21591b(c4071b, this.f18769u, m20800f2(!this.f18774z, true), m20799e2(!this.f18774z, true), this, this.f18774z, this.f18772x);
    }

    /* JADX INFO: renamed from: Y1 */
    private int m20772Y1(RecyclerView.C4071B c4071b) {
        if (m21172P() == 0) {
            return 0;
        }
        m20796b2();
        return AbstractC4123p.m21592c(c4071b, this.f18769u, m20800f2(!this.f18774z, true), m20799e2(!this.f18774z, true), this, this.f18774z);
    }

    /* JADX INFO: renamed from: d2 */
    private View m20773d2() {
        return m20803j2(0, m21172P());
    }

    /* JADX INFO: renamed from: h2 */
    private View m20774h2() {
        return m20803j2(m21172P() - 1, -1);
    }

    /* JADX INFO: renamed from: l2 */
    private View m20775l2() {
        return this.f18772x ? m20773d2() : m20774h2();
    }

    /* JADX INFO: renamed from: m2 */
    private View m20776m2() {
        return this.f18772x ? m20774h2() : m20773d2();
    }

    /* JADX INFO: renamed from: o2 */
    private int m20777o2(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, boolean z8) {
        int iMo21565i;
        int iMo21565i2 = this.f18769u.mo21565i() - i8;
        if (iMo21565i2 <= 0) {
            return 0;
        }
        int i9 = -m20785F2(-iMo21565i2, c4098w, c4071b);
        int i10 = i8 + i9;
        if (!z8 || (iMo21565i = this.f18769u.mo21565i() - i10) <= 0) {
            return i9;
        }
        this.f18769u.mo21574r(iMo21565i);
        return iMo21565i + i9;
    }

    /* JADX INFO: renamed from: p2 */
    private int m20778p2(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, boolean z8) {
        int iMo21569m;
        int iMo21569m2 = i8 - this.f18769u.mo21569m();
        if (iMo21569m2 <= 0) {
            return 0;
        }
        int i9 = -m20785F2(iMo21569m2, c4098w, c4071b);
        int i10 = i8 + i9;
        if (!z8 || (iMo21569m = i10 - this.f18769u.mo21569m()) <= 0) {
            return i9;
        }
        this.f18769u.mo21574r(-iMo21569m);
        return i9 - iMo21569m;
    }

    /* JADX INFO: renamed from: q2 */
    private View m20779q2() {
        return m21170O(this.f18772x ? 0 : m21172P() - 1);
    }

    /* JADX INFO: renamed from: r2 */
    private View m20780r2() {
        return m21170O(this.f18772x ? m21172P() - 1 : 0);
    }

    /* JADX INFO: renamed from: x2 */
    private void m20781x2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, int i8, int i9) {
        if (!c4071b.m21000j() || m21172P() == 0 || c4071b.m20998h() || !mo18152T1()) {
            return;
        }
        List listM21284k = c4098w.m21284k();
        int size = listM21284k.size();
        int iM21200m0 = m21200m0(m21170O(0));
        int iMo21561e = 0;
        int iMo21561e2 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            RecyclerView.AbstractC4075F abstractC4075F = (RecyclerView.AbstractC4075F) listM21284k.get(i10);
            if (!abstractC4075F.m21044x()) {
                if ((abstractC4075F.m21035o() < iM21200m0) != this.f18772x) {
                    iMo21561e += this.f18769u.mo21561e(abstractC4075F.f18936n);
                } else {
                    iMo21561e2 += this.f18769u.mo21561e(abstractC4075F.f18936n);
                }
            }
        }
        this.f18768t.f18795l = listM21284k;
        if (iMo21561e > 0) {
            m20768Q2(m21200m0(m20780r2()), i8);
            C4068c c4068c = this.f18768t;
            c4068c.f18791h = iMo21561e;
            c4068c.f18786c = 0;
            c4068c.m20820a();
            m20798c2(c4098w, this.f18768t, c4071b, false);
        }
        if (iMo21561e2 > 0) {
            m20766O2(m21200m0(m20779q2()), i9);
            C4068c c4068c2 = this.f18768t;
            c4068c2.f18791h = iMo21561e2;
            c4068c2.f18786c = 0;
            c4068c2.m20820a();
            m20798c2(c4098w, this.f18768t, c4071b, false);
        }
        this.f18768t.f18795l = null;
    }

    /* JADX INFO: renamed from: z2 */
    private void m20782z2(RecyclerView.C4098w c4098w, C4068c c4068c) {
        if (!c4068c.f18784a || c4068c.f18796m) {
            return;
        }
        int i8 = c4068c.f18790g;
        int i9 = c4068c.f18792i;
        if (c4068c.f18789f == -1) {
            m20759B2(c4098w, i8, i9);
        } else {
            m20760C2(c4098w, i8, i9);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: A */
    public int mo20730A(RecyclerView.C4071B c4071b) {
        return m20772Y1(c4071b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: C0 */
    public boolean mo20783C0() {
        return this.f18771w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: D1 */
    public int mo18123D1(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (this.f18767s == 1) {
            return 0;
        }
        return m20785F2(i8, c4098w, c4071b);
    }

    /* JADX INFO: renamed from: D2 */
    boolean m20784D2() {
        return this.f18769u.mo21567k() == 0 && this.f18769u.mo21564h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: E1 */
    public void mo18126E1(int i8) {
        this.f18759A = i8;
        this.f18760B = Integer.MIN_VALUE;
        C4069d c4069d = this.f18762D;
        if (c4069d != null) {
            c4069d.m20826c();
        }
        m21144A1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: F1 */
    public int mo18127F1(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (this.f18767s == 0) {
            return 0;
        }
        return m20785F2(i8, c4098w, c4071b);
    }

    /* JADX INFO: renamed from: F2 */
    int m20785F2(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (m21172P() == 0 || i8 == 0) {
            return 0;
        }
        m20796b2();
        this.f18768t.f18784a = true;
        int i9 = i8 > 0 ? 1 : -1;
        int iAbs = Math.abs(i8);
        m20765N2(i9, iAbs, true, c4071b);
        C4068c c4068c = this.f18768t;
        int iM20798c2 = c4068c.f18790g + m20798c2(c4098w, c4068c, c4071b, false);
        if (iM20798c2 < 0) {
            return 0;
        }
        if (iAbs > iM20798c2) {
            i8 = i9 * iM20798c2;
        }
        this.f18769u.mo21574r(-i8);
        this.f18768t.f18794k = i8;
        return i8;
    }

    /* JADX INFO: renamed from: G2 */
    public void m20786G2(int i8, int i9) {
        this.f18759A = i8;
        this.f18760B = i9;
        C4069d c4069d = this.f18762D;
        if (c4069d != null) {
            c4069d.m20826c();
        }
        m21144A1();
    }

    /* JADX INFO: renamed from: H2 */
    public void m20787H2(int i8) {
        if (i8 != 0 && i8 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i8);
        }
        mo20805l(null);
        if (i8 != this.f18767s || this.f18769u == null) {
            AbstractC4120m abstractC4120mM21558b = AbstractC4120m.m21558b(this, i8);
            this.f18769u = abstractC4120mM21558b;
            this.f18763E.f18775a = abstractC4120mM21558b;
            this.f18767s = i8;
            m21144A1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: I */
    public View mo20788I(int i8) {
        int iM21172P = m21172P();
        if (iM21172P == 0) {
            return null;
        }
        int iM21200m0 = i8 - m21200m0(m21170O(0));
        if (iM21200m0 >= 0 && iM21200m0 < iM21172P) {
            View viewM21170O = m21170O(iM21200m0);
            if (m21200m0(viewM21170O) == i8) {
                return viewM21170O;
            }
        }
        return super.mo20788I(i8);
    }

    /* JADX INFO: renamed from: I2 */
    public void m20789I2(boolean z8) {
        mo20805l(null);
        if (z8 == this.f18771w) {
            return;
        }
        this.f18771w = z8;
        m21144A1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: J */
    public RecyclerView.C4093r mo18132J() {
        return new RecyclerView.C4093r(-2, -2);
    }

    /* JADX INFO: renamed from: J2 */
    public void mo20731J2(boolean z8) {
        mo20805l(null);
        if (this.f18773y == z8) {
            return;
        }
        this.f18773y = z8;
        m21144A1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: O1 */
    boolean mo20790O1() {
        return (m21183d0() == 1073741824 || m21213u0() == 1073741824 || !m21215v0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: P0 */
    public void mo20791P0(RecyclerView recyclerView, RecyclerView.C4098w c4098w) {
        super.mo20791P0(recyclerView, c4098w);
        if (this.f18761C) {
            mo18229r1(c4098w);
            c4098w.m21276c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Q0 */
    public View mo20733Q0(View view, int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        int iM20794Z1;
        m20761E2();
        if (m21172P() == 0 || (iM20794Z1 = m20794Z1(i8)) == Integer.MIN_VALUE) {
            return null;
        }
        m20796b2();
        m20765N2(iM20794Z1, (int) (this.f18769u.mo21570n() * 0.33333334f), false, c4071b);
        C4068c c4068c = this.f18768t;
        c4068c.f18790g = Integer.MIN_VALUE;
        c4068c.f18784a = false;
        m20798c2(c4098w, c4068c, c4071b, true);
        View viewM20776m2 = iM20794Z1 == -1 ? m20776m2() : m20775l2();
        View viewM20780r2 = iM20794Z1 == -1 ? m20780r2() : m20779q2();
        if (!viewM20780r2.hasFocusable()) {
            return viewM20776m2;
        }
        if (viewM20776m2 == null) {
            return null;
        }
        return viewM20780r2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Q1 */
    public void mo18146Q1(RecyclerView recyclerView, RecyclerView.C4071B c4071b, int i8) {
        C4117j c4117j = new C4117j(recyclerView.getContext());
        c4117j.m20983p(i8);
        mo18148R1(c4117j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: R0 */
    public void mo20792R0(AccessibilityEvent accessibilityEvent) {
        super.mo20792R0(accessibilityEvent);
        if (m21172P() > 0) {
            accessibilityEvent.setFromIndex(m20801g2());
            accessibilityEvent.setToIndex(m20802i2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: T1 */
    public boolean mo18152T1() {
        return this.f18762D == null && this.f18770v == this.f18773y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: U0 */
    public void mo18156U0(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, C2031y c2031y) {
        super.mo18156U0(c4098w, c4071b, c2031y);
        RecyclerView.AbstractC4083h abstractC4083h = this.f18974b.f18888z;
        if (abstractC4083h == null || abstractC4083h.mo5153m() <= 0) {
            return;
        }
        c2031y.m9555b(C2031y.a.f8535B);
    }

    /* JADX INFO: renamed from: U1 */
    protected void mo20793U1(RecyclerView.C4071B c4071b, int[] iArr) {
        int i8;
        int iM20806s2 = m20806s2(c4071b);
        if (this.f18768t.f18789f == -1) {
            i8 = 0;
        } else {
            i8 = iM20806s2;
            iM20806s2 = 0;
        }
        iArr[0] = iM20806s2;
        iArr[1] = i8;
    }

    /* JADX INFO: renamed from: V1 */
    void mo20734V1(RecyclerView.C4071B c4071b, C4068c c4068c, RecyclerView.AbstractC4092q.c cVar) {
        int i8 = c4068c.f18787d;
        if (i8 < 0 || i8 >= c4071b.m20993c()) {
            return;
        }
        cVar.mo21227a(i8, Math.max(0, c4068c.f18790g));
    }

    /* JADX INFO: renamed from: Z1 */
    int m20794Z1(int i8) {
        if (i8 == 1) {
            return (this.f18767s != 1 && m20808u2()) ? 1 : -1;
        }
        if (i8 == 2) {
            return (this.f18767s != 1 && m20808u2()) ? -1 : 1;
        }
        if (i8 == 17) {
            return this.f18767s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i8 == 33) {
            return this.f18767s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i8 != 66) {
            return (i8 == 130 && this.f18767s == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f18767s == 0 ? 1 : Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: a2 */
    C4068c m20795a2() {
        return new C4068c();
    }

    /* JADX INFO: renamed from: b2 */
    void m20796b2() {
        if (this.f18768t == null) {
            this.f18768t = m20795a2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4070A.b
    /* JADX INFO: renamed from: c */
    public PointF mo20797c(int i8) {
        if (m21172P() == 0) {
            return null;
        }
        int i9 = (i8 < m21200m0(m21170O(0))) != this.f18772x ? -1 : 1;
        return this.f18767s == 0 ? new PointF(i9, 0.0f) : new PointF(0.0f, i9);
    }

    /* JADX INFO: renamed from: c2 */
    int m20798c2(RecyclerView.C4098w c4098w, C4068c c4068c, RecyclerView.C4071B c4071b, boolean z8) {
        int i8 = c4068c.f18786c;
        int i9 = c4068c.f18790g;
        if (i9 != Integer.MIN_VALUE) {
            if (i8 < 0) {
                c4068c.f18790g = i9 + i8;
            }
            m20782z2(c4098w, c4068c);
        }
        int i10 = c4068c.f18786c + c4068c.f18791h;
        C4067b c4067b = this.f18764F;
        while (true) {
            if ((!c4068c.f18796m && i10 <= 0) || !c4068c.m20822c(c4071b)) {
                break;
            }
            c4067b.m20818a();
            mo20743w2(c4098w, c4071b, c4068c, c4067b);
            if (!c4067b.f18781b) {
                c4068c.f18785b += c4067b.f18780a * c4068c.f18789f;
                if (!c4067b.f18782c || c4068c.f18795l != null || !c4071b.m20998h()) {
                    int i11 = c4068c.f18786c;
                    int i12 = c4067b.f18780a;
                    c4068c.f18786c = i11 - i12;
                    i10 -= i12;
                }
                int i13 = c4068c.f18790g;
                if (i13 != Integer.MIN_VALUE) {
                    int i14 = i13 + c4067b.f18780a;
                    c4068c.f18790g = i14;
                    int i15 = c4068c.f18786c;
                    if (i15 < 0) {
                        c4068c.f18790g = i14 + i15;
                    }
                    m20782z2(c4098w, c4068c);
                }
                if (z8 && c4067b.f18783d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i8 - c4068c.f18786c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: e1 */
    public void mo18190e1(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        int i8;
        int i9;
        int i10;
        int i11;
        int iM20777o2;
        int i12;
        View viewMo20788I;
        int iMo21563g;
        int iMo21565i;
        int i13 = -1;
        if (!(this.f18762D == null && this.f18759A == -1) && c4071b.m20993c() == 0) {
            mo18229r1(c4098w);
            return;
        }
        C4069d c4069d = this.f18762D;
        if (c4069d != null && c4069d.m20825a()) {
            this.f18759A = this.f18762D.f18797n;
        }
        m20796b2();
        this.f18768t.f18784a = false;
        m20761E2();
        View viewM21181b0 = m21181b0();
        C4066a c4066a = this.f18763E;
        if (!c4066a.f18779e || this.f18759A != -1 || this.f18762D != null) {
            c4066a.m20817e();
            C4066a c4066a2 = this.f18763E;
            c4066a2.f18778d = this.f18772x ^ this.f18773y;
            m20764M2(c4098w, c4071b, c4066a2);
            this.f18763E.f18779e = true;
        } else if (viewM21181b0 != null && (this.f18769u.mo21563g(viewM21181b0) >= this.f18769u.mo21565i() || this.f18769u.mo21560d(viewM21181b0) <= this.f18769u.mo21569m())) {
            this.f18763E.m20815c(viewM21181b0, m21200m0(viewM21181b0));
        }
        C4068c c4068c = this.f18768t;
        c4068c.f18789f = c4068c.f18794k >= 0 ? 1 : -1;
        int[] iArr = this.f18766H;
        iArr[0] = 0;
        iArr[1] = 0;
        mo20793U1(c4071b, iArr);
        int iMax = Math.max(0, this.f18766H[0]) + this.f18769u.mo21569m();
        int iMax2 = Math.max(0, this.f18766H[1]) + this.f18769u.mo21566j();
        if (c4071b.m20998h() && (i12 = this.f18759A) != -1 && this.f18760B != Integer.MIN_VALUE && (viewMo20788I = mo20788I(i12)) != null) {
            if (this.f18772x) {
                iMo21565i = this.f18769u.mo21565i() - this.f18769u.mo21560d(viewMo20788I);
                iMo21563g = this.f18760B;
            } else {
                iMo21563g = this.f18769u.mo21563g(viewMo20788I) - this.f18769u.mo21569m();
                iMo21565i = this.f18760B;
            }
            int i14 = iMo21565i - iMo21563g;
            if (i14 > 0) {
                iMax += i14;
            } else {
                iMax2 -= i14;
            }
        }
        C4066a c4066a3 = this.f18763E;
        if (!c4066a3.f18778d ? !this.f18772x : this.f18772x) {
            i13 = 1;
        }
        mo20745y2(c4098w, c4071b, c4066a3, i13);
        m21145B(c4098w);
        this.f18768t.f18796m = m20784D2();
        this.f18768t.f18793j = c4071b.m20998h();
        this.f18768t.f18792i = 0;
        C4066a c4066a4 = this.f18763E;
        if (c4066a4.f18778d) {
            m20769R2(c4066a4);
            C4068c c4068c2 = this.f18768t;
            c4068c2.f18791h = iMax;
            m20798c2(c4098w, c4068c2, c4071b, false);
            C4068c c4068c3 = this.f18768t;
            i9 = c4068c3.f18785b;
            int i15 = c4068c3.f18787d;
            int i16 = c4068c3.f18786c;
            if (i16 > 0) {
                iMax2 += i16;
            }
            m20767P2(this.f18763E);
            C4068c c4068c4 = this.f18768t;
            c4068c4.f18791h = iMax2;
            c4068c4.f18787d += c4068c4.f18788e;
            m20798c2(c4098w, c4068c4, c4071b, false);
            C4068c c4068c5 = this.f18768t;
            i8 = c4068c5.f18785b;
            int i17 = c4068c5.f18786c;
            if (i17 > 0) {
                m20768Q2(i15, i9);
                C4068c c4068c6 = this.f18768t;
                c4068c6.f18791h = i17;
                m20798c2(c4098w, c4068c6, c4071b, false);
                i9 = this.f18768t.f18785b;
            }
        } else {
            m20767P2(c4066a4);
            C4068c c4068c7 = this.f18768t;
            c4068c7.f18791h = iMax2;
            m20798c2(c4098w, c4068c7, c4071b, false);
            C4068c c4068c8 = this.f18768t;
            i8 = c4068c8.f18785b;
            int i18 = c4068c8.f18787d;
            int i19 = c4068c8.f18786c;
            if (i19 > 0) {
                iMax += i19;
            }
            m20769R2(this.f18763E);
            C4068c c4068c9 = this.f18768t;
            c4068c9.f18791h = iMax;
            c4068c9.f18787d += c4068c9.f18788e;
            m20798c2(c4098w, c4068c9, c4071b, false);
            C4068c c4068c10 = this.f18768t;
            i9 = c4068c10.f18785b;
            int i20 = c4068c10.f18786c;
            if (i20 > 0) {
                m20766O2(i18, i8);
                C4068c c4068c11 = this.f18768t;
                c4068c11.f18791h = i20;
                m20798c2(c4098w, c4068c11, c4071b, false);
                i8 = this.f18768t.f18785b;
            }
        }
        if (m21172P() > 0) {
            if (this.f18772x ^ this.f18773y) {
                int iM20777o3 = m20777o2(i8, c4098w, c4071b, true);
                i10 = i9 + iM20777o3;
                i11 = i8 + iM20777o3;
                iM20777o2 = m20778p2(i10, c4098w, c4071b, false);
            } else {
                int iM20778p2 = m20778p2(i9, c4098w, c4071b, true);
                i10 = i9 + iM20778p2;
                i11 = i8 + iM20778p2;
                iM20777o2 = m20777o2(i11, c4098w, c4071b, false);
            }
            i9 = i10 + iM20777o2;
            i8 = i11 + iM20777o2;
        }
        m20781x2(c4098w, c4071b, i9, i8);
        if (c4071b.m20998h()) {
            this.f18763E.m20817e();
        } else {
            this.f18769u.m21575s();
        }
        this.f18770v = this.f18773y;
    }

    /* JADX INFO: renamed from: e2 */
    View m20799e2(boolean z8, boolean z9) {
        return this.f18772x ? m20804k2(0, m21172P(), z8, z9) : m20804k2(m21172P() - 1, -1, z8, z9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: f1 */
    public void mo18194f1(RecyclerView.C4071B c4071b) {
        super.mo18194f1(c4071b);
        this.f18762D = null;
        this.f18759A = -1;
        this.f18760B = Integer.MIN_VALUE;
        this.f18763E.m20817e();
    }

    /* JADX INFO: renamed from: f2 */
    View m20800f2(boolean z8, boolean z9) {
        return this.f18772x ? m20804k2(m21172P() - 1, -1, z8, z9) : m20804k2(0, m21172P(), z8, z9);
    }

    /* JADX INFO: renamed from: g2 */
    public int m20801g2() {
        View viewM20804k2 = m20804k2(0, m21172P(), false, true);
        if (viewM20804k2 == null) {
            return -1;
        }
        return m21200m0(viewM20804k2);
    }

    /* JADX INFO: renamed from: i2 */
    public int m20802i2() {
        View viewM20804k2 = m20804k2(m21172P() - 1, -1, false, true);
        if (viewM20804k2 == null) {
            return -1;
        }
        return m21200m0(viewM20804k2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: j1 */
    public void mo18206j1(Parcelable parcelable) {
        if (parcelable instanceof C4069d) {
            C4069d c4069d = (C4069d) parcelable;
            this.f18762D = c4069d;
            if (this.f18759A != -1) {
                c4069d.m20826c();
            }
            m21144A1();
        }
    }

    /* JADX INFO: renamed from: j2 */
    View m20803j2(int i8, int i9) {
        int i10;
        int i11;
        m20796b2();
        if (i9 <= i8 && i9 >= i8) {
            return m21170O(i8);
        }
        if (this.f18769u.mo21563g(m21170O(i8)) < this.f18769u.mo21569m()) {
            i10 = 16644;
            i11 = 16388;
        } else {
            i10 = 4161;
            i11 = 4097;
        }
        return this.f18767s == 0 ? this.f18977e.m21615a(i8, i9, i10, i11) : this.f18978f.m21615a(i8, i9, i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: k1 */
    public Parcelable mo18209k1() {
        if (this.f18762D != null) {
            return new C4069d(this.f18762D);
        }
        C4069d c4069d = new C4069d();
        if (m21172P() <= 0) {
            c4069d.m20826c();
            return c4069d;
        }
        m20796b2();
        boolean z8 = this.f18770v ^ this.f18772x;
        c4069d.f18799p = z8;
        if (z8) {
            View viewM20779q2 = m20779q2();
            c4069d.f18798o = this.f18769u.mo21565i() - this.f18769u.mo21560d(viewM20779q2);
            c4069d.f18797n = m21200m0(viewM20779q2);
            return c4069d;
        }
        View viewM20780r2 = m20780r2();
        c4069d.f18797n = m21200m0(viewM20780r2);
        c4069d.f18798o = this.f18769u.mo21563g(viewM20780r2) - this.f18769u.mo21569m();
        return c4069d;
    }

    /* JADX INFO: renamed from: k2 */
    View m20804k2(int i8, int i9, boolean z8, boolean z9) {
        m20796b2();
        int i10 = z8 ? 24579 : 320;
        int i11 = z9 ? 320 : 0;
        return this.f18767s == 0 ? this.f18977e.m21615a(i8, i9, i10, i11) : this.f18978f.m21615a(i8, i9, i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: l */
    public void mo20805l(String str) {
        if (this.f18762D == null) {
            super.mo20805l(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: n1 */
    boolean mo20738n1(int i8, Bundle bundle) {
        int iMin;
        if (super.mo20738n1(i8, bundle)) {
            return true;
        }
        if (i8 == 16908343 && bundle != null) {
            if (this.f18767s == 1) {
                int i9 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i9 < 0) {
                    return false;
                }
                RecyclerView recyclerView = this.f18974b;
                iMin = Math.min(i9, mo18221p0(recyclerView.f18868p, recyclerView.f18883w0) - 1);
            } else {
                int i10 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i10 < 0) {
                    return false;
                }
                RecyclerView recyclerView2 = this.f18974b;
                iMin = Math.min(i10, mo18151T(recyclerView2.f18868p, recyclerView2.f18883w0) - 1);
            }
            if (iMin >= 0) {
                m20786G2(iMin, 0);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX INFO: renamed from: n2 */
    View mo20739n2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, boolean z8, boolean z9) {
        int i8;
        int iM21172P;
        int i9;
        m20796b2();
        int iM21172P2 = m21172P();
        if (z9) {
            iM21172P = m21172P() - 1;
            i8 = -1;
            i9 = -1;
        } else {
            i8 = iM21172P2;
            iM21172P = 0;
            i9 = 1;
        }
        int iM20993c = c4071b.m20993c();
        int iMo21569m = this.f18769u.mo21569m();
        int iMo21565i = this.f18769u.mo21565i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iM21172P != i8) {
            View viewM21170O = m21170O(iM21172P);
            int iM21200m0 = m21200m0(viewM21170O);
            int iMo21563g = this.f18769u.mo21563g(viewM21170O);
            int iMo21560d = this.f18769u.mo21560d(viewM21170O);
            if (iM21200m0 >= 0 && iM21200m0 < iM20993c) {
                if (!((RecyclerView.C4093r) viewM21170O.getLayoutParams()).m21231d()) {
                    boolean z10 = iMo21560d <= iMo21569m && iMo21563g < iMo21569m;
                    boolean z11 = iMo21563g >= iMo21565i && iMo21560d > iMo21565i;
                    if (!z10 && !z11) {
                        return viewM21170O;
                    }
                    if (z8) {
                        if (z11) {
                            view2 = viewM21170O;
                        } else if (view == null) {
                            view = viewM21170O;
                        }
                    } else if (z10) {
                        view2 = viewM21170O;
                    } else if (view == null) {
                        view = viewM21170O;
                    }
                } else if (view3 == null) {
                    view3 = viewM21170O;
                }
            }
            iM21172P += i9;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: p */
    public boolean mo18220p() {
        return this.f18767s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: q */
    public boolean mo18225q() {
        return this.f18767s == 1;
    }

    /* JADX INFO: renamed from: s2 */
    protected int m20806s2(RecyclerView.C4071B c4071b) {
        if (c4071b.m20997g()) {
            return this.f18769u.mo21570n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: t */
    public void mo18234t(int i8, int i9, RecyclerView.C4071B c4071b, RecyclerView.AbstractC4092q.c cVar) {
        if (this.f18767s != 0) {
            i8 = i9;
        }
        if (m21172P() == 0 || i8 == 0) {
            return;
        }
        m20796b2();
        m20765N2(i8 > 0 ? 1 : -1, Math.abs(i8), true, c4071b);
        mo20734V1(c4071b, this.f18768t, cVar);
    }

    /* JADX INFO: renamed from: t2 */
    public int m20807t2() {
        return this.f18767s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: u */
    public void mo18238u(int i8, RecyclerView.AbstractC4092q.c cVar) {
        boolean z8;
        int i9;
        C4069d c4069d = this.f18762D;
        if (c4069d == null || !c4069d.m20825a()) {
            m20761E2();
            z8 = this.f18772x;
            i9 = this.f18759A;
            if (i9 == -1) {
                i9 = z8 ? i8 - 1 : 0;
            }
        } else {
            C4069d c4069d2 = this.f18762D;
            z8 = c4069d2.f18799p;
            i9 = c4069d2.f18797n;
        }
        int i10 = z8 ? -1 : 1;
        for (int i11 = 0; i11 < this.f18765G && i9 >= 0 && i9 < i8; i11++) {
            cVar.mo21227a(i9, 0);
            i9 += i10;
        }
    }

    /* JADX INFO: renamed from: u2 */
    protected boolean m20808u2() {
        return m21185e0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: v */
    public int mo20809v(RecyclerView.C4071B c4071b) {
        return m20770W1(c4071b);
    }

    /* JADX INFO: renamed from: v2 */
    public boolean m20810v2() {
        return this.f18774z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: w */
    public int mo20742w(RecyclerView.C4071B c4071b) {
        return m20771X1(c4071b);
    }

    /* JADX INFO: renamed from: w2 */
    void mo20743w2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, C4068c c4068c, C4067b c4067b) {
        int iMo21562f;
        int i8;
        int i9;
        int i10;
        int iM21195j0;
        int iMo21562f2;
        int i11;
        int i12;
        View viewM20823d = c4068c.m20823d(c4098w);
        if (viewM20823d == null) {
            c4067b.f18781b = true;
            return;
        }
        RecyclerView.C4093r c4093r = (RecyclerView.C4093r) viewM20823d.getLayoutParams();
        if (c4068c.f18795l == null) {
            if (this.f18772x == (c4068c.f18789f == -1)) {
                m21192i(viewM20823d);
            } else {
                m21194j(viewM20823d, 0);
            }
        } else {
            if (this.f18772x == (c4068c.f18789f == -1)) {
                m21187g(viewM20823d);
            } else {
                m21189h(viewM20823d, 0);
            }
        }
        mo21157H0(viewM20823d, 0, 0);
        c4067b.f18780a = this.f18769u.mo21561e(viewM20823d);
        if (this.f18767s == 1) {
            if (m20808u2()) {
                iMo21562f2 = m21211t0() - m21196k0();
                iM21195j0 = iMo21562f2 - this.f18769u.mo21562f(viewM20823d);
            } else {
                iM21195j0 = m21195j0();
                iMo21562f2 = this.f18769u.mo21562f(viewM20823d) + iM21195j0;
            }
            if (c4068c.f18789f == -1) {
                i12 = c4068c.f18785b;
                i11 = i12 - c4067b.f18780a;
            } else {
                i11 = c4068c.f18785b;
                i12 = c4067b.f18780a + i11;
            }
            int i13 = iM21195j0;
            i10 = i11;
            i9 = i13;
            iMo21562f = i12;
            i8 = iMo21562f2;
        } else {
            int iM21197l0 = m21197l0();
            iMo21562f = this.f18769u.mo21562f(viewM20823d) + iM21197l0;
            if (c4068c.f18789f == -1) {
                int i14 = c4068c.f18785b;
                i9 = i14 - c4067b.f18780a;
                i8 = i14;
            } else {
                int i15 = c4068c.f18785b;
                i8 = c4067b.f18780a + i15;
                i9 = i15;
            }
            i10 = iM21197l0;
        }
        m21154G0(viewM20823d, i9, i10, i8, iMo21562f);
        if (c4093r.m21231d() || c4093r.m21230c()) {
            c4067b.f18782c = true;
        }
        c4067b.f18783d = viewM20823d.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: x */
    public int mo20744x(RecyclerView.C4071B c4071b) {
        return m20772Y1(c4071b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: y */
    public int mo20811y(RecyclerView.C4071B c4071b) {
        return m20770W1(c4071b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: y0 */
    public boolean mo20812y0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: z */
    public int mo20746z(RecyclerView.C4071B c4071b) {
        return m20771X1(c4071b);
    }

    public LinearLayoutManager(Context context, int i8, boolean z8) {
        this.f18767s = 1;
        this.f18771w = false;
        this.f18772x = false;
        this.f18773y = false;
        this.f18774z = true;
        this.f18759A = -1;
        this.f18760B = Integer.MIN_VALUE;
        this.f18762D = null;
        this.f18763E = new C4066a();
        this.f18764F = new C4067b();
        this.f18765G = 2;
        this.f18766H = new int[2];
        m20787H2(i8);
        m20789I2(z8);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i8, int i9) {
        this.f18767s = 1;
        this.f18771w = false;
        this.f18772x = false;
        this.f18773y = false;
        this.f18774z = true;
        this.f18759A = -1;
        this.f18760B = Integer.MIN_VALUE;
        this.f18762D = null;
        this.f18763E = new C4066a();
        this.f18764F = new C4067b();
        this.f18765G = 2;
        this.f18766H = new int[2];
        RecyclerView.AbstractC4092q.d dVarM21140n0 = RecyclerView.AbstractC4092q.m21140n0(context, attributeSet, i8, i9);
        m20787H2(dVarM21140n0.f18993a);
        m20789I2(dVarM21140n0.f18995c);
        mo20731J2(dVarM21140n0.f18996d);
    }

    /* JADX INFO: renamed from: y2 */
    void mo20745y2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, C4066a c4066a, int i8) {
    }
}
