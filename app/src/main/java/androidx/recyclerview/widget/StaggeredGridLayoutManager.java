package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import p144Q.C2031y;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC4092q implements RecyclerView.AbstractC4070A.b {

    /* JADX INFO: renamed from: B */
    private BitSet f19019B;

    /* JADX INFO: renamed from: G */
    private boolean f19024G;

    /* JADX INFO: renamed from: H */
    private boolean f19025H;

    /* JADX INFO: renamed from: I */
    private C4106e f19026I;

    /* JADX INFO: renamed from: J */
    private int f19027J;

    /* JADX INFO: renamed from: O */
    private int[] f19032O;

    /* JADX INFO: renamed from: t */
    C4107f[] f19035t;

    /* JADX INFO: renamed from: u */
    AbstractC4120m f19036u;

    /* JADX INFO: renamed from: v */
    AbstractC4120m f19037v;

    /* JADX INFO: renamed from: w */
    private int f19038w;

    /* JADX INFO: renamed from: x */
    private int f19039x;

    /* JADX INFO: renamed from: y */
    private final C4116i f19040y;

    /* JADX INFO: renamed from: s */
    private int f19034s = -1;

    /* JADX INFO: renamed from: z */
    boolean f19041z = false;

    /* JADX INFO: renamed from: A */
    boolean f19018A = false;

    /* JADX INFO: renamed from: C */
    int f19020C = -1;

    /* JADX INFO: renamed from: D */
    int f19021D = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: E */
    C4105d f19022E = new C4105d();

    /* JADX INFO: renamed from: F */
    private int f19023F = 2;

    /* JADX INFO: renamed from: K */
    private final Rect f19028K = new Rect();

    /* JADX INFO: renamed from: L */
    private final C4103b f19029L = new C4103b();

    /* JADX INFO: renamed from: M */
    private boolean f19030M = false;

    /* JADX INFO: renamed from: N */
    private boolean f19031N = true;

    /* JADX INFO: renamed from: P */
    private final Runnable f19033P = new RunnableC4102a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC4102a implements Runnable {
        RunnableC4102a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m21353a2();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C4103b {

        /* JADX INFO: renamed from: a */
        int f19043a;

        /* JADX INFO: renamed from: b */
        int f19044b;

        /* JADX INFO: renamed from: c */
        boolean f19045c;

        /* JADX INFO: renamed from: d */
        boolean f19046d;

        /* JADX INFO: renamed from: e */
        boolean f19047e;

        /* JADX INFO: renamed from: f */
        int[] f19048f;

        C4103b() {
            m21362c();
        }

        /* JADX INFO: renamed from: a */
        void m21360a() {
            this.f19044b = this.f19045c ? StaggeredGridLayoutManager.this.f19036u.mo21565i() : StaggeredGridLayoutManager.this.f19036u.mo21569m();
        }

        /* JADX INFO: renamed from: b */
        void m21361b(int i8) {
            if (this.f19045c) {
                this.f19044b = StaggeredGridLayoutManager.this.f19036u.mo21565i() - i8;
            } else {
                this.f19044b = StaggeredGridLayoutManager.this.f19036u.mo21569m() + i8;
            }
        }

        /* JADX INFO: renamed from: c */
        void m21362c() {
            this.f19043a = -1;
            this.f19044b = Integer.MIN_VALUE;
            this.f19045c = false;
            this.f19046d = false;
            this.f19047e = false;
            int[] iArr = this.f19048f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        void m21363d(C4107f[] c4107fArr) {
            int length = c4107fArr.length;
            int[] iArr = this.f19048f;
            if (iArr == null || iArr.length < length) {
                this.f19048f = new int[StaggeredGridLayoutManager.this.f19035t.length];
            }
            for (int i8 = 0; i8 < length; i8++) {
                this.f19048f[i8] = c4107fArr[i8].m21403p(Integer.MIN_VALUE);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4104c extends RecyclerView.C4093r {

        /* JADX INFO: renamed from: e */
        C4107f f19050e;

        /* JADX INFO: renamed from: f */
        boolean f19051f;

        public C4104c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: renamed from: g */
        public final int m21364g() {
            C4107f c4107f = this.f19050e;
            if (c4107f == null) {
                return -1;
            }
            return c4107f.f19072e;
        }

        /* JADX INFO: renamed from: h */
        public boolean m21365h() {
            return this.f19051f;
        }

        public C4104c(int i8, int i9) {
            super(i8, i9);
        }

        public C4104c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C4104c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4106e implements Parcelable {
        public static final Parcelable.Creator<C4106e> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        int f19058n;

        /* JADX INFO: renamed from: o */
        int f19059o;

        /* JADX INFO: renamed from: p */
        int f19060p;

        /* JADX INFO: renamed from: q */
        int[] f19061q;

        /* JADX INFO: renamed from: r */
        int f19062r;

        /* JADX INFO: renamed from: s */
        int[] f19063s;

        /* JADX INFO: renamed from: t */
        List f19064t;

        /* JADX INFO: renamed from: u */
        boolean f19065u;

        /* JADX INFO: renamed from: v */
        boolean f19066v;

        /* JADX INFO: renamed from: w */
        boolean f19067w;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$e$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4106e createFromParcel(Parcel parcel) {
                return new C4106e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C4106e[] newArray(int i8) {
                return new C4106e[i8];
            }
        }

        public C4106e() {
        }

        /* JADX INFO: renamed from: a */
        void m21384a() {
            this.f19061q = null;
            this.f19060p = 0;
            this.f19058n = -1;
            this.f19059o = -1;
        }

        /* JADX INFO: renamed from: c */
        void m21385c() {
            this.f19061q = null;
            this.f19060p = 0;
            this.f19062r = 0;
            this.f19063s = null;
            this.f19064t = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeInt(this.f19058n);
            parcel.writeInt(this.f19059o);
            parcel.writeInt(this.f19060p);
            if (this.f19060p > 0) {
                parcel.writeIntArray(this.f19061q);
            }
            parcel.writeInt(this.f19062r);
            if (this.f19062r > 0) {
                parcel.writeIntArray(this.f19063s);
            }
            parcel.writeInt(this.f19065u ? 1 : 0);
            parcel.writeInt(this.f19066v ? 1 : 0);
            parcel.writeInt(this.f19067w ? 1 : 0);
            parcel.writeList(this.f19064t);
        }

        C4106e(Parcel parcel) {
            this.f19058n = parcel.readInt();
            this.f19059o = parcel.readInt();
            int i8 = parcel.readInt();
            this.f19060p = i8;
            if (i8 > 0) {
                int[] iArr = new int[i8];
                this.f19061q = iArr;
                parcel.readIntArray(iArr);
            }
            int i9 = parcel.readInt();
            this.f19062r = i9;
            if (i9 > 0) {
                int[] iArr2 = new int[i9];
                this.f19063s = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f19065u = parcel.readInt() == 1;
            this.f19066v = parcel.readInt() == 1;
            this.f19067w = parcel.readInt() == 1;
            this.f19064t = parcel.readArrayList(C4105d.a.class.getClassLoader());
        }

        public C4106e(C4106e c4106e) {
            this.f19060p = c4106e.f19060p;
            this.f19058n = c4106e.f19058n;
            this.f19059o = c4106e.f19059o;
            this.f19061q = c4106e.f19061q;
            this.f19062r = c4106e.f19062r;
            this.f19063s = c4106e.f19063s;
            this.f19065u = c4106e.f19065u;
            this.f19066v = c4106e.f19066v;
            this.f19067w = c4106e.f19067w;
            this.f19064t = c4106e.f19064t;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C4107f {

        /* JADX INFO: renamed from: a */
        ArrayList f19068a = new ArrayList();

        /* JADX INFO: renamed from: b */
        int f19069b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c */
        int f19070c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d */
        int f19071d = 0;

        /* JADX INFO: renamed from: e */
        final int f19072e;

        C4107f(int i8) {
            this.f19072e = i8;
        }

        /* JADX INFO: renamed from: a */
        void m21388a(View view) {
            C4104c c4104cM21401n = m21401n(view);
            c4104cM21401n.f19050e = this;
            this.f19068a.add(view);
            this.f19070c = Integer.MIN_VALUE;
            if (this.f19068a.size() == 1) {
                this.f19069b = Integer.MIN_VALUE;
            }
            if (c4104cM21401n.m21231d() || c4104cM21401n.m21230c()) {
                this.f19071d += StaggeredGridLayoutManager.this.f19036u.mo21561e(view);
            }
        }

        /* JADX INFO: renamed from: b */
        void m21389b(boolean z8, int i8) {
            int iM21399l = z8 ? m21399l(Integer.MIN_VALUE) : m21403p(Integer.MIN_VALUE);
            m21392e();
            if (iM21399l == Integer.MIN_VALUE) {
                return;
            }
            if (!z8 || iM21399l >= StaggeredGridLayoutManager.this.f19036u.mo21565i()) {
                if (z8 || iM21399l <= StaggeredGridLayoutManager.this.f19036u.mo21569m()) {
                    if (i8 != Integer.MIN_VALUE) {
                        iM21399l += i8;
                    }
                    this.f19070c = iM21399l;
                    this.f19069b = iM21399l;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m21390c() {
            C4105d.a aVarM21374f;
            ArrayList arrayList = this.f19068a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            C4104c c4104cM21401n = m21401n(view);
            this.f19070c = StaggeredGridLayoutManager.this.f19036u.mo21560d(view);
            if (c4104cM21401n.f19051f && (aVarM21374f = StaggeredGridLayoutManager.this.f19022E.m21374f(c4104cM21401n.m21229b())) != null && aVarM21374f.f19055o == 1) {
                this.f19070c += aVarM21374f.m21381a(this.f19072e);
            }
        }

        /* JADX INFO: renamed from: d */
        void m21391d() {
            C4105d.a aVarM21374f;
            View view = (View) this.f19068a.get(0);
            C4104c c4104cM21401n = m21401n(view);
            this.f19069b = StaggeredGridLayoutManager.this.f19036u.mo21563g(view);
            if (c4104cM21401n.f19051f && (aVarM21374f = StaggeredGridLayoutManager.this.f19022E.m21374f(c4104cM21401n.m21229b())) != null && aVarM21374f.f19055o == -1) {
                this.f19069b -= aVarM21374f.m21381a(this.f19072e);
            }
        }

        /* JADX INFO: renamed from: e */
        void m21392e() {
            this.f19068a.clear();
            m21404q();
            this.f19071d = 0;
        }

        /* JADX INFO: renamed from: f */
        public int m21393f() {
            return StaggeredGridLayoutManager.this.f19041z ? m21396i(this.f19068a.size() - 1, -1, true) : m21396i(0, this.f19068a.size(), true);
        }

        /* JADX INFO: renamed from: g */
        public int m21394g() {
            return StaggeredGridLayoutManager.this.f19041z ? m21396i(0, this.f19068a.size(), true) : m21396i(this.f19068a.size() - 1, -1, true);
        }

        /* JADX INFO: renamed from: h */
        int m21395h(int i8, int i9, boolean z8, boolean z9, boolean z10) {
            int iMo21569m = StaggeredGridLayoutManager.this.f19036u.mo21569m();
            int iMo21565i = StaggeredGridLayoutManager.this.f19036u.mo21565i();
            int i10 = i9 > i8 ? 1 : -1;
            while (i8 != i9) {
                View view = (View) this.f19068a.get(i8);
                int iMo21563g = StaggeredGridLayoutManager.this.f19036u.mo21563g(view);
                int iMo21560d = StaggeredGridLayoutManager.this.f19036u.mo21560d(view);
                boolean z11 = false;
                boolean z12 = !z10 ? iMo21563g >= iMo21565i : iMo21563g > iMo21565i;
                if (!z10 ? iMo21560d > iMo21569m : iMo21560d >= iMo21569m) {
                    z11 = true;
                }
                if (z12 && z11) {
                    if (z8 && z9) {
                        if (iMo21563g >= iMo21569m && iMo21560d <= iMo21565i) {
                            return StaggeredGridLayoutManager.this.m21200m0(view);
                        }
                    } else {
                        if (z9) {
                            return StaggeredGridLayoutManager.this.m21200m0(view);
                        }
                        if (iMo21563g < iMo21569m || iMo21560d > iMo21565i) {
                            return StaggeredGridLayoutManager.this.m21200m0(view);
                        }
                    }
                }
                i8 += i10;
            }
            return -1;
        }

        /* JADX INFO: renamed from: i */
        int m21396i(int i8, int i9, boolean z8) {
            return m21395h(i8, i9, false, false, z8);
        }

        /* JADX INFO: renamed from: j */
        public int m21397j() {
            return this.f19071d;
        }

        /* JADX INFO: renamed from: k */
        int m21398k() {
            int i8 = this.f19070c;
            if (i8 != Integer.MIN_VALUE) {
                return i8;
            }
            m21390c();
            return this.f19070c;
        }

        /* JADX INFO: renamed from: l */
        int m21399l(int i8) {
            int i9 = this.f19070c;
            if (i9 != Integer.MIN_VALUE) {
                return i9;
            }
            if (this.f19068a.size() == 0) {
                return i8;
            }
            m21390c();
            return this.f19070c;
        }

        /* JADX INFO: renamed from: m */
        public View m21400m(int i8, int i9) {
            View view = null;
            if (i9 != -1) {
                int size = this.f19068a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f19068a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f19041z && staggeredGridLayoutManager.m21200m0(view2) >= i8) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f19041z && staggeredGridLayoutManager2.m21200m0(view2) <= i8) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f19068a.size();
            int i10 = 0;
            while (i10 < size2) {
                View view3 = (View) this.f19068a.get(i10);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f19041z && staggeredGridLayoutManager3.m21200m0(view3) <= i8) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f19041z && staggeredGridLayoutManager4.m21200m0(view3) >= i8) || !view3.hasFocusable()) {
                    break;
                }
                i10++;
                view = view3;
            }
            return view;
        }

        /* JADX INFO: renamed from: n */
        C4104c m21401n(View view) {
            return (C4104c) view.getLayoutParams();
        }

        /* JADX INFO: renamed from: o */
        int m21402o() {
            int i8 = this.f19069b;
            if (i8 != Integer.MIN_VALUE) {
                return i8;
            }
            m21391d();
            return this.f19069b;
        }

        /* JADX INFO: renamed from: p */
        int m21403p(int i8) {
            int i9 = this.f19069b;
            if (i9 != Integer.MIN_VALUE) {
                return i9;
            }
            if (this.f19068a.size() == 0) {
                return i8;
            }
            m21391d();
            return this.f19069b;
        }

        /* JADX INFO: renamed from: q */
        void m21404q() {
            this.f19069b = Integer.MIN_VALUE;
            this.f19070c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: r */
        void m21405r(int i8) {
            int i9 = this.f19069b;
            if (i9 != Integer.MIN_VALUE) {
                this.f19069b = i9 + i8;
            }
            int i10 = this.f19070c;
            if (i10 != Integer.MIN_VALUE) {
                this.f19070c = i10 + i8;
            }
        }

        /* JADX INFO: renamed from: s */
        void m21406s() {
            int size = this.f19068a.size();
            View view = (View) this.f19068a.remove(size - 1);
            C4104c c4104cM21401n = m21401n(view);
            c4104cM21401n.f19050e = null;
            if (c4104cM21401n.m21231d() || c4104cM21401n.m21230c()) {
                this.f19071d -= StaggeredGridLayoutManager.this.f19036u.mo21561e(view);
            }
            if (size == 1) {
                this.f19069b = Integer.MIN_VALUE;
            }
            this.f19070c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: t */
        void m21407t() {
            View view = (View) this.f19068a.remove(0);
            C4104c c4104cM21401n = m21401n(view);
            c4104cM21401n.f19050e = null;
            if (this.f19068a.size() == 0) {
                this.f19070c = Integer.MIN_VALUE;
            }
            if (c4104cM21401n.m21231d() || c4104cM21401n.m21230c()) {
                this.f19071d -= StaggeredGridLayoutManager.this.f19036u.mo21561e(view);
            }
            this.f19069b = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: u */
        void m21408u(View view) {
            C4104c c4104cM21401n = m21401n(view);
            c4104cM21401n.f19050e = this;
            this.f19068a.add(0, view);
            this.f19069b = Integer.MIN_VALUE;
            if (this.f19068a.size() == 1) {
                this.f19070c = Integer.MIN_VALUE;
            }
            if (c4104cM21401n.m21231d() || c4104cM21401n.m21230c()) {
                this.f19071d += StaggeredGridLayoutManager.this.f19036u.mo21561e(view);
            }
        }

        /* JADX INFO: renamed from: v */
        void m21409v(int i8) {
            this.f19069b = i8;
            this.f19070c = i8;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i8, int i9) {
        RecyclerView.AbstractC4092q.d dVarM21140n0 = RecyclerView.AbstractC4092q.m21140n0(context, attributeSet, i8, i9);
        m21345P2(dVarM21140n0.f18993a);
        m21347R2(dVarM21140n0.f18994b);
        m21346Q2(dVarM21140n0.f18995c);
        this.f19040y = new C4116i();
        m21329i2();
    }

    /* JADX INFO: renamed from: C2 */
    private void m21302C2(View view, int i8, int i9, boolean z8) {
        m21203o(view, this.f19028K);
        C4104c c4104c = (C4104c) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) c4104c).leftMargin;
        Rect rect = this.f19028K;
        int iM21321Z2 = m21321Z2(i8, i10 + rect.left, ((ViewGroup.MarginLayoutParams) c4104c).rightMargin + rect.right);
        int i11 = ((ViewGroup.MarginLayoutParams) c4104c).topMargin;
        Rect rect2 = this.f19028K;
        int iM21321Z3 = m21321Z2(i9, i11 + rect2.top, ((ViewGroup.MarginLayoutParams) c4104c).bottomMargin + rect2.bottom);
        if (z8 ? m21173P1(view, iM21321Z2, iM21321Z3, c4104c) : m21169N1(view, iM21321Z2, iM21321Z3, c4104c)) {
            view.measure(iM21321Z2, iM21321Z3);
        }
    }

    /* JADX INFO: renamed from: D2 */
    private void m21303D2(View view, C4104c c4104c, boolean z8) {
        if (c4104c.f19051f) {
            if (this.f19038w == 1) {
                m21302C2(view, this.f19027J, RecyclerView.AbstractC4092q.m21137Q(m21182c0(), m21183d0(), m21197l0() + m21193i0(), ((ViewGroup.MarginLayoutParams) c4104c).height, true), z8);
                return;
            } else {
                m21302C2(view, RecyclerView.AbstractC4092q.m21137Q(m21211t0(), m21213u0(), m21195j0() + m21196k0(), ((ViewGroup.MarginLayoutParams) c4104c).width, true), this.f19027J, z8);
                return;
            }
        }
        if (this.f19038w == 1) {
            m21302C2(view, RecyclerView.AbstractC4092q.m21137Q(this.f19039x, m21213u0(), 0, ((ViewGroup.MarginLayoutParams) c4104c).width, false), RecyclerView.AbstractC4092q.m21137Q(m21182c0(), m21183d0(), m21197l0() + m21193i0(), ((ViewGroup.MarginLayoutParams) c4104c).height, true), z8);
        } else {
            m21302C2(view, RecyclerView.AbstractC4092q.m21137Q(m21211t0(), m21213u0(), m21195j0() + m21196k0(), ((ViewGroup.MarginLayoutParams) c4104c).width, true), RecyclerView.AbstractC4092q.m21137Q(this.f19039x, m21183d0(), 0, ((ViewGroup.MarginLayoutParams) c4104c).height, false), z8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    /* JADX INFO: renamed from: E2 */
    private void m21304E2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, boolean z8) {
        boolean z9;
        C4106e c4106e;
        C4103b c4103b = this.f19029L;
        if (!(this.f19026I == null && this.f19020C == -1) && c4071b.m20993c() == 0) {
            mo18229r1(c4098w);
            c4103b.m21362c();
            return;
        }
        boolean z10 = (c4103b.f19047e && this.f19020C == -1 && this.f19026I == null) ? false : true;
        if (z10) {
            c4103b.m21362c();
            if (this.f19026I != null) {
                m21316V1(c4103b);
            } else {
                m21311M2();
                c4103b.f19045c = this.f19018A;
            }
            m21349V2(c4071b, c4103b);
            c4103b.f19047e = true;
        }
        if (this.f19026I == null && this.f19020C == -1 && (c4103b.f19045c != this.f19024G || m21342B2() != this.f19025H)) {
            this.f19022E.m21370b();
            c4103b.f19046d = true;
        }
        if (m21172P() > 0 && ((c4106e = this.f19026I) == null || c4106e.f19060p < 1)) {
            if (c4103b.f19046d) {
                for (int i8 = 0; i8 < this.f19034s; i8++) {
                    this.f19035t[i8].m21392e();
                    int i9 = c4103b.f19044b;
                    if (i9 != Integer.MIN_VALUE) {
                        this.f19035t[i8].m21409v(i9);
                    }
                }
            } else if (z10 || this.f19029L.f19048f == null) {
                for (int i10 = 0; i10 < this.f19034s; i10++) {
                    this.f19035t[i10].m21389b(this.f19018A, c4103b.f19044b);
                }
                this.f19029L.m21363d(this.f19035t);
            } else {
                for (int i11 = 0; i11 < this.f19034s; i11++) {
                    C4107f c4107f = this.f19035t[i11];
                    c4107f.m21392e();
                    c4107f.m21409v(this.f19029L.f19048f[i11]);
                }
            }
        }
        m21145B(c4098w);
        this.f19040y.f19226a = false;
        this.f19030M = false;
        m21352X2(this.f19037v.mo21570n());
        m21317W2(c4103b.f19043a, c4071b);
        if (c4103b.f19045c) {
            m21312O2(-1);
            m21330j2(c4098w, this.f19040y, c4071b);
            m21312O2(1);
            C4116i c4116i = this.f19040y;
            c4116i.f19228c = c4103b.f19043a + c4116i.f19229d;
            m21330j2(c4098w, c4116i, c4071b);
        } else {
            m21312O2(1);
            m21330j2(c4098w, this.f19040y, c4071b);
            m21312O2(-1);
            C4116i c4116i2 = this.f19040y;
            c4116i2.f19228c = c4103b.f19043a + c4116i2.f19229d;
            m21330j2(c4098w, c4116i2, c4071b);
        }
        m21310L2();
        if (m21172P() > 0) {
            if (this.f19018A) {
                m21333p2(c4098w, c4071b, true);
                m21334q2(c4098w, c4071b, false);
            } else {
                m21334q2(c4098w, c4071b, true);
                m21333p2(c4098w, c4071b, false);
            }
        }
        if (z8 && !c4071b.m20998h() && this.f19023F != 0 && m21172P() > 0 && (this.f19030M || m21359z2() != null)) {
            m21216v1(this.f19033P);
            z9 = m21353a2();
        }
        if (c4071b.m20998h()) {
            this.f19029L.m21362c();
        }
        this.f19024G = c4103b.f19045c;
        this.f19025H = m21342B2();
        if (z9) {
            this.f19029L.m21362c();
            m21304E2(c4098w, c4071b, false);
        }
    }

    /* JADX INFO: renamed from: F2 */
    private boolean m21305F2(int i8) {
        if (this.f19038w == 0) {
            return (i8 == -1) != this.f19018A;
        }
        return ((i8 == -1) == this.f19018A) == m21342B2();
    }

    /* JADX INFO: renamed from: H2 */
    private void m21306H2(View view) {
        for (int i8 = this.f19034s - 1; i8 >= 0; i8--) {
            this.f19035t[i8].m21408u(view);
        }
    }

    /* JADX INFO: renamed from: I2 */
    private void m21307I2(RecyclerView.C4098w c4098w, C4116i c4116i) {
        int iMin;
        if (!c4116i.f19226a || c4116i.f19234i) {
            return;
        }
        if (c4116i.f19227b == 0) {
            if (c4116i.f19230e == -1) {
                m21308J2(c4098w, c4116i.f19232g);
                return;
            } else {
                m21309K2(c4098w, c4116i.f19231f);
                return;
            }
        }
        if (c4116i.f19230e == -1) {
            int i8 = c4116i.f19231f;
            int iM21336u2 = i8 - m21336u2(i8);
            m21308J2(c4098w, iM21336u2 < 0 ? c4116i.f19232g : c4116i.f19232g - Math.min(iM21336u2, c4116i.f19227b));
        } else {
            int iM21337v2 = m21337v2(c4116i.f19232g) - c4116i.f19232g;
            if (iM21337v2 < 0) {
                iMin = c4116i.f19231f;
            } else {
                iMin = Math.min(iM21337v2, c4116i.f19227b) + c4116i.f19231f;
            }
            m21309K2(c4098w, iMin);
        }
    }

    /* JADX INFO: renamed from: J2 */
    private void m21308J2(RecyclerView.C4098w c4098w, int i8) {
        for (int iM21172P = m21172P() - 1; iM21172P >= 0; iM21172P--) {
            View viewM21170O = m21170O(iM21172P);
            if (this.f19036u.mo21563g(viewM21170O) < i8 || this.f19036u.mo21573q(viewM21170O) < i8) {
                return;
            }
            C4104c c4104c = (C4104c) viewM21170O.getLayoutParams();
            if (c4104c.f19051f) {
                for (int i9 = 0; i9 < this.f19034s; i9++) {
                    if (this.f19035t[i9].f19068a.size() == 1) {
                        return;
                    }
                }
                for (int i10 = 0; i10 < this.f19034s; i10++) {
                    this.f19035t[i10].m21406s();
                }
            } else if (c4104c.f19050e.f19068a.size() == 1) {
                return;
            } else {
                c4104c.f19050e.m21406s();
            }
            m21212t1(viewM21170O, c4098w);
        }
    }

    /* JADX INFO: renamed from: K2 */
    private void m21309K2(RecyclerView.C4098w c4098w, int i8) {
        while (m21172P() > 0) {
            View viewM21170O = m21170O(0);
            if (this.f19036u.mo21560d(viewM21170O) > i8 || this.f19036u.mo21572p(viewM21170O) > i8) {
                return;
            }
            C4104c c4104c = (C4104c) viewM21170O.getLayoutParams();
            if (c4104c.f19051f) {
                for (int i9 = 0; i9 < this.f19034s; i9++) {
                    if (this.f19035t[i9].f19068a.size() == 1) {
                        return;
                    }
                }
                for (int i10 = 0; i10 < this.f19034s; i10++) {
                    this.f19035t[i10].m21407t();
                }
            } else if (c4104c.f19050e.f19068a.size() == 1) {
                return;
            } else {
                c4104c.f19050e.m21407t();
            }
            m21212t1(viewM21170O, c4098w);
        }
    }

    /* JADX INFO: renamed from: L2 */
    private void m21310L2() {
        if (this.f19037v.mo21567k() == 1073741824) {
            return;
        }
        int iM21172P = m21172P();
        float fMax = 0.0f;
        for (int i8 = 0; i8 < iM21172P; i8++) {
            View viewM21170O = m21170O(i8);
            float fMo21561e = this.f19037v.mo21561e(viewM21170O);
            if (fMo21561e >= fMax) {
                if (((C4104c) viewM21170O.getLayoutParams()).m21365h()) {
                    fMo21561e = (fMo21561e * 1.0f) / this.f19034s;
                }
                fMax = Math.max(fMax, fMo21561e);
            }
        }
        int i9 = this.f19039x;
        int iRound = Math.round(fMax * this.f19034s);
        if (this.f19037v.mo21567k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f19037v.mo21570n());
        }
        m21352X2(iRound);
        if (this.f19039x == i9) {
            return;
        }
        for (int i10 = 0; i10 < iM21172P; i10++) {
            View viewM21170O2 = m21170O(i10);
            C4104c c4104c = (C4104c) viewM21170O2.getLayoutParams();
            if (!c4104c.f19051f) {
                if (m21342B2() && this.f19038w == 1) {
                    int i11 = this.f19034s;
                    int i12 = c4104c.f19050e.f19072e;
                    viewM21170O2.offsetLeftAndRight(((-((i11 - 1) - i12)) * this.f19039x) - ((-((i11 - 1) - i12)) * i9));
                } else {
                    int i13 = c4104c.f19050e.f19072e;
                    int i14 = this.f19039x * i13;
                    int i15 = i13 * i9;
                    if (this.f19038w == 1) {
                        viewM21170O2.offsetLeftAndRight(i14 - i15);
                    } else {
                        viewM21170O2.offsetTopAndBottom(i14 - i15);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: M2 */
    private void m21311M2() {
        if (this.f19038w == 1 || !m21342B2()) {
            this.f19018A = this.f19041z;
        } else {
            this.f19018A = !this.f19041z;
        }
    }

    /* JADX INFO: renamed from: O2 */
    private void m21312O2(int i8) {
        C4116i c4116i = this.f19040y;
        c4116i.f19230e = i8;
        c4116i.f19229d = this.f19018A != (i8 == -1) ? -1 : 1;
    }

    /* JADX INFO: renamed from: S2 */
    private void m21313S2(int i8, int i9) {
        for (int i10 = 0; i10 < this.f19034s; i10++) {
            if (!this.f19035t[i10].f19068a.isEmpty()) {
                m21319Y2(this.f19035t[i10], i8, i9);
            }
        }
    }

    /* JADX INFO: renamed from: T2 */
    private boolean m21314T2(RecyclerView.C4071B c4071b, C4103b c4103b) {
        c4103b.f19043a = this.f19024G ? m21332o2(c4071b.m20993c()) : m21331k2(c4071b.m20993c());
        c4103b.f19044b = Integer.MIN_VALUE;
        return true;
    }

    /* JADX INFO: renamed from: U1 */
    private void m21315U1(View view) {
        for (int i8 = this.f19034s - 1; i8 >= 0; i8--) {
            this.f19035t[i8].m21388a(view);
        }
    }

    /* JADX INFO: renamed from: V1 */
    private void m21316V1(C4103b c4103b) {
        C4106e c4106e = this.f19026I;
        int i8 = c4106e.f19060p;
        if (i8 > 0) {
            if (i8 == this.f19034s) {
                for (int i9 = 0; i9 < this.f19034s; i9++) {
                    this.f19035t[i9].m21392e();
                    C4106e c4106e2 = this.f19026I;
                    int iMo21565i = c4106e2.f19061q[i9];
                    if (iMo21565i != Integer.MIN_VALUE) {
                        iMo21565i += c4106e2.f19066v ? this.f19036u.mo21565i() : this.f19036u.mo21569m();
                    }
                    this.f19035t[i9].m21409v(iMo21565i);
                }
            } else {
                c4106e.m21385c();
                C4106e c4106e3 = this.f19026I;
                c4106e3.f19058n = c4106e3.f19059o;
            }
        }
        C4106e c4106e4 = this.f19026I;
        this.f19025H = c4106e4.f19067w;
        m21346Q2(c4106e4.f19065u);
        m21311M2();
        C4106e c4106e5 = this.f19026I;
        int i10 = c4106e5.f19058n;
        if (i10 != -1) {
            this.f19020C = i10;
            c4103b.f19045c = c4106e5.f19066v;
        } else {
            c4103b.f19045c = this.f19018A;
        }
        if (c4106e5.f19062r > 1) {
            C4105d c4105d = this.f19022E;
            c4105d.f19052a = c4106e5.f19063s;
            c4105d.f19053b = c4106e5.f19064t;
        }
    }

    /* JADX INFO: renamed from: W2 */
    private void m21317W2(int i8, RecyclerView.C4071B c4071b) {
        int iMo21570n;
        int iMo21570n2;
        int iM20996f;
        C4116i c4116i = this.f19040y;
        boolean z8 = false;
        c4116i.f19227b = 0;
        c4116i.f19228c = i8;
        if (!m21150E0() || (iM20996f = c4071b.m20996f()) == -1) {
            iMo21570n = 0;
            iMo21570n2 = 0;
        } else {
            if (this.f19018A == (iM20996f < i8)) {
                iMo21570n = this.f19036u.mo21570n();
                iMo21570n2 = 0;
            } else {
                iMo21570n2 = this.f19036u.mo21570n();
                iMo21570n = 0;
            }
        }
        if (m21174S()) {
            this.f19040y.f19231f = this.f19036u.mo21569m() - iMo21570n2;
            this.f19040y.f19232g = this.f19036u.mo21565i() + iMo21570n;
        } else {
            this.f19040y.f19232g = this.f19036u.mo21564h() + iMo21570n;
            this.f19040y.f19231f = -iMo21570n2;
        }
        C4116i c4116i2 = this.f19040y;
        c4116i2.f19233h = false;
        c4116i2.f19226a = true;
        if (this.f19036u.mo21567k() == 0 && this.f19036u.mo21564h() == 0) {
            z8 = true;
        }
        c4116i2.f19234i = z8;
    }

    /* JADX INFO: renamed from: Y1 */
    private void m21318Y1(View view, C4104c c4104c, C4116i c4116i) {
        if (c4116i.f19230e == 1) {
            if (c4104c.f19051f) {
                m21315U1(view);
                return;
            } else {
                c4104c.f19050e.m21388a(view);
                return;
            }
        }
        if (c4104c.f19051f) {
            m21306H2(view);
        } else {
            c4104c.f19050e.m21408u(view);
        }
    }

    /* JADX INFO: renamed from: Y2 */
    private void m21319Y2(C4107f c4107f, int i8, int i9) {
        int iM21397j = c4107f.m21397j();
        if (i8 == -1) {
            if (c4107f.m21402o() + iM21397j <= i9) {
                this.f19019B.set(c4107f.f19072e, false);
            }
        } else if (c4107f.m21398k() - iM21397j >= i9) {
            this.f19019B.set(c4107f.f19072e, false);
        }
    }

    /* JADX INFO: renamed from: Z1 */
    private int m21320Z1(int i8) {
        if (m21172P() == 0) {
            return this.f19018A ? 1 : -1;
        }
        return (i8 < m21357r2()) != this.f19018A ? -1 : 1;
    }

    /* JADX INFO: renamed from: Z2 */
    private int m21321Z2(int i8, int i9, int i10) {
        int mode;
        return (!(i9 == 0 && i10 == 0) && ((mode = View.MeasureSpec.getMode(i8)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i8) - i9) - i10), mode) : i8;
    }

    /* JADX INFO: renamed from: b2 */
    private boolean m21322b2(C4107f c4107f) {
        boolean z8;
        if (!this.f19018A) {
            if (c4107f.m21402o() > this.f19036u.mo21569m()) {
                z8 = c4107f.m21401n((View) c4107f.f19068a.get(0)).f19051f;
                return !z8;
            }
            return false;
        }
        if (c4107f.m21398k() < this.f19036u.mo21565i()) {
            ArrayList arrayList = c4107f.f19068a;
            z8 = c4107f.m21401n((View) arrayList.get(arrayList.size() - 1)).f19051f;
            return !z8;
        }
        return false;
    }

    /* JADX INFO: renamed from: c2 */
    private int m21323c2(RecyclerView.C4071B c4071b) {
        if (m21172P() == 0) {
            return 0;
        }
        return AbstractC4123p.m21590a(c4071b, this.f19036u, m21355m2(!this.f19031N), m21354l2(!this.f19031N), this, this.f19031N);
    }

    /* JADX INFO: renamed from: d2 */
    private int m21324d2(RecyclerView.C4071B c4071b) {
        if (m21172P() == 0) {
            return 0;
        }
        return AbstractC4123p.m21591b(c4071b, this.f19036u, m21355m2(!this.f19031N), m21354l2(!this.f19031N), this, this.f19031N, this.f19018A);
    }

    /* JADX INFO: renamed from: e2 */
    private int m21325e2(RecyclerView.C4071B c4071b) {
        if (m21172P() == 0) {
            return 0;
        }
        return AbstractC4123p.m21592c(c4071b, this.f19036u, m21355m2(!this.f19031N), m21354l2(!this.f19031N), this, this.f19031N);
    }

    /* JADX INFO: renamed from: f2 */
    private int m21326f2(int i8) {
        if (i8 == 1) {
            return (this.f19038w != 1 && m21342B2()) ? 1 : -1;
        }
        if (i8 == 2) {
            return (this.f19038w != 1 && m21342B2()) ? -1 : 1;
        }
        if (i8 == 17) {
            return this.f19038w == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i8 == 33) {
            return this.f19038w == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i8 != 66) {
            return (i8 == 130 && this.f19038w == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f19038w == 0 ? 1 : Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: g2 */
    private C4105d.a m21327g2(int i8) {
        C4105d.a aVar = new C4105d.a();
        aVar.f19056p = new int[this.f19034s];
        for (int i9 = 0; i9 < this.f19034s; i9++) {
            aVar.f19056p[i9] = i8 - this.f19035t[i9].m21399l(i8);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: h2 */
    private C4105d.a m21328h2(int i8) {
        C4105d.a aVar = new C4105d.a();
        aVar.f19056p = new int[this.f19034s];
        for (int i9 = 0; i9 < this.f19034s; i9++) {
            aVar.f19056p[i9] = this.f19035t[i9].m21403p(i8) - i8;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: i2 */
    private void m21329i2() {
        this.f19036u = AbstractC4120m.m21558b(this, this.f19038w);
        this.f19037v = AbstractC4120m.m21558b(this, 1 - this.f19038w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$q, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: j2 */
    private int m21330j2(RecyclerView.C4098w c4098w, C4116i c4116i, RecyclerView.C4071B c4071b) {
        int i8;
        int iM21335t2;
        C4107f c4107fM21339x2;
        int iM21338w2;
        int iMo21561e;
        int iMo21569m;
        int iMo21561e2;
        StaggeredGridLayoutManager r8;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        int r9 = 0;
        staggeredGridLayoutManager.f19019B.set(0, staggeredGridLayoutManager.f19034s, true);
        if (staggeredGridLayoutManager.f19040y.f19234i) {
            i8 = c4116i.f19230e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i8 = c4116i.f19230e == 1 ? c4116i.f19232g + c4116i.f19227b : c4116i.f19231f - c4116i.f19227b;
        }
        int i9 = i8;
        staggeredGridLayoutManager.m21313S2(c4116i.f19230e, i9);
        int iMo21565i = staggeredGridLayoutManager.f19018A ? staggeredGridLayoutManager.f19036u.mo21565i() : staggeredGridLayoutManager.f19036u.mo21569m();
        boolean z8 = false;
        StaggeredGridLayoutManager r10 = staggeredGridLayoutManager;
        while (c4116i.m21540a(c4071b) && (r10.f19040y.f19234i || !r10.f19019B.isEmpty())) {
            View viewM21541b = c4116i.m21541b(c4098w);
            C4104c c4104c = (C4104c) viewM21541b.getLayoutParams();
            int iM21229b = c4104c.m21229b();
            int iM21375g = r10.f19022E.m21375g(iM21229b);
            int r11 = iM21375g == -1 ? 1 : r9;
            if (r11 != 0) {
                c4107fM21339x2 = c4104c.f19051f ? r10.f19035t[r9] : r10.m21339x2(c4116i);
                r10.f19022E.m21379n(iM21229b, c4107fM21339x2);
            } else {
                c4107fM21339x2 = r10.f19035t[iM21375g];
            }
            C4107f c4107f = c4107fM21339x2;
            c4104c.f19050e = c4107f;
            if (c4116i.f19230e == 1) {
                r10.m21192i(viewM21541b);
            } else {
                r10.m21194j(viewM21541b, r9);
            }
            r10.m21303D2(viewM21541b, c4104c, r9);
            if (c4116i.f19230e == 1) {
                iMo21561e = c4104c.f19051f ? r10.m21335t2(iMo21565i) : c4107f.m21399l(iMo21565i);
                iM21338w2 = r10.f19036u.mo21561e(viewM21541b) + iMo21561e;
                if (r11 != 0 && c4104c.f19051f) {
                    C4105d.a aVarM21327g2 = r10.m21327g2(iMo21561e);
                    aVarM21327g2.f19055o = -1;
                    aVarM21327g2.f19054n = iM21229b;
                    r10.f19022E.m21369a(aVarM21327g2);
                }
            } else {
                iM21338w2 = c4104c.f19051f ? r10.m21338w2(iMo21565i) : c4107f.m21403p(iMo21565i);
                iMo21561e = iM21338w2 - r10.f19036u.mo21561e(viewM21541b);
                if (r11 != 0 && c4104c.f19051f) {
                    C4105d.a aVarM21328h2 = r10.m21328h2(iM21338w2);
                    aVarM21328h2.f19055o = 1;
                    aVarM21328h2.f19054n = iM21229b;
                    r10.f19022E.m21369a(aVarM21328h2);
                }
            }
            if (c4104c.f19051f && c4116i.f19229d == -1) {
                if (r11 != 0) {
                    r10.f19030M = true;
                } else {
                    if (!(c4116i.f19230e == 1 ? r10.m21350W1() : r10.m21351X1())) {
                        C4105d.a aVarM21374f = r10.f19022E.m21374f(iM21229b);
                        if (aVarM21374f != null) {
                            aVarM21374f.f19057q = true;
                        }
                        r10.f19030M = true;
                    }
                }
            }
            r10.m21318Y1(viewM21541b, c4104c, c4116i);
            if (r10.m21342B2() && r10.f19038w == 1) {
                iMo21561e2 = c4104c.f19051f ? r10.f19037v.mo21565i() : r10.f19037v.mo21565i() - (((r10.f19034s - 1) - c4107f.f19072e) * r10.f19039x);
                iMo21569m = iMo21561e2 - r10.f19037v.mo21561e(viewM21541b);
            } else {
                iMo21569m = c4104c.f19051f ? r10.f19037v.mo21569m() : (c4107f.f19072e * r10.f19039x) + r10.f19037v.mo21569m();
                iMo21561e2 = r10.f19037v.mo21561e(viewM21541b) + iMo21569m;
            }
            int i10 = iMo21561e2;
            int i11 = iMo21569m;
            if (r10.f19038w == 1) {
                r10.m21154G0(viewM21541b, i11, iMo21561e, i10, iM21338w2);
                r8 = this;
            } else {
                r10.m21154G0(viewM21541b, iMo21561e, i11, iM21338w2, i10);
                r8 = r10;
            }
            if (c4104c.f19051f) {
                r8.m21313S2(r8.f19040y.f19230e, i9);
            } else {
                r8.m21319Y2(c4107f, r8.f19040y.f19230e, i9);
            }
            r8.m21307I2(c4098w, r8.f19040y);
            if (r8.f19040y.f19233h && viewM21541b.hasFocusable()) {
                if (c4104c.f19051f) {
                    r8.f19019B.clear();
                } else {
                    r8.f19019B.set(c4107f.f19072e, false);
                }
            }
            z8 = true;
            r9 = 0;
            r10 = r8;
        }
        if (!z8) {
            r10.m21307I2(c4098w, r10.f19040y);
        }
        if (r10.f19040y.f19230e == -1) {
            iM21335t2 = r10.f19036u.mo21569m() - r10.m21338w2(r10.f19036u.mo21569m());
        } else {
            iM21335t2 = r10.m21335t2(r10.f19036u.mo21565i()) - r10.f19036u.mo21565i();
        }
        if (iM21335t2 > 0) {
            return Math.min(c4116i.f19227b, iM21335t2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: k2 */
    private int m21331k2(int i8) {
        int iM21172P = m21172P();
        for (int i9 = 0; i9 < iM21172P; i9++) {
            int iM21200m0 = m21200m0(m21170O(i9));
            if (iM21200m0 >= 0 && iM21200m0 < i8) {
                return iM21200m0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: o2 */
    private int m21332o2(int i8) {
        for (int iM21172P = m21172P() - 1; iM21172P >= 0; iM21172P--) {
            int iM21200m0 = m21200m0(m21170O(iM21172P));
            if (iM21200m0 >= 0 && iM21200m0 < i8) {
                return iM21200m0;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: p2 */
    private void m21333p2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, boolean z8) {
        int iMo21565i;
        int iM21335t2 = m21335t2(Integer.MIN_VALUE);
        if (iM21335t2 != Integer.MIN_VALUE && (iMo21565i = this.f19036u.mo21565i() - iM21335t2) > 0) {
            int i8 = iMo21565i - (-m21344N2(-iMo21565i, c4098w, c4071b));
            if (!z8 || i8 <= 0) {
                return;
            }
            this.f19036u.mo21574r(i8);
        }
    }

    /* JADX INFO: renamed from: q2 */
    private void m21334q2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, boolean z8) {
        int iMo21569m;
        int iM21338w2 = m21338w2(Integer.MAX_VALUE);
        if (iM21338w2 != Integer.MAX_VALUE && (iMo21569m = iM21338w2 - this.f19036u.mo21569m()) > 0) {
            int iM21344N2 = iMo21569m - m21344N2(iMo21569m, c4098w, c4071b);
            if (!z8 || iM21344N2 <= 0) {
                return;
            }
            this.f19036u.mo21574r(-iM21344N2);
        }
    }

    /* JADX INFO: renamed from: t2 */
    private int m21335t2(int i8) {
        int iM21399l = this.f19035t[0].m21399l(i8);
        for (int i9 = 1; i9 < this.f19034s; i9++) {
            int iM21399l2 = this.f19035t[i9].m21399l(i8);
            if (iM21399l2 > iM21399l) {
                iM21399l = iM21399l2;
            }
        }
        return iM21399l;
    }

    /* JADX INFO: renamed from: u2 */
    private int m21336u2(int i8) {
        int iM21403p = this.f19035t[0].m21403p(i8);
        for (int i9 = 1; i9 < this.f19034s; i9++) {
            int iM21403p2 = this.f19035t[i9].m21403p(i8);
            if (iM21403p2 > iM21403p) {
                iM21403p = iM21403p2;
            }
        }
        return iM21403p;
    }

    /* JADX INFO: renamed from: v2 */
    private int m21337v2(int i8) {
        int iM21399l = this.f19035t[0].m21399l(i8);
        for (int i9 = 1; i9 < this.f19034s; i9++) {
            int iM21399l2 = this.f19035t[i9].m21399l(i8);
            if (iM21399l2 < iM21399l) {
                iM21399l = iM21399l2;
            }
        }
        return iM21399l;
    }

    /* JADX INFO: renamed from: w2 */
    private int m21338w2(int i8) {
        int iM21403p = this.f19035t[0].m21403p(i8);
        for (int i9 = 1; i9 < this.f19034s; i9++) {
            int iM21403p2 = this.f19035t[i9].m21403p(i8);
            if (iM21403p2 < iM21403p) {
                iM21403p = iM21403p2;
            }
        }
        return iM21403p;
    }

    /* JADX INFO: renamed from: x2 */
    private C4107f m21339x2(C4116i c4116i) {
        int i8;
        int i9;
        int i10;
        if (m21305F2(c4116i.f19230e)) {
            i9 = this.f19034s - 1;
            i8 = -1;
            i10 = -1;
        } else {
            i8 = this.f19034s;
            i9 = 0;
            i10 = 1;
        }
        C4107f c4107f = null;
        if (c4116i.f19230e == 1) {
            int iMo21569m = this.f19036u.mo21569m();
            int i11 = Integer.MAX_VALUE;
            while (i9 != i8) {
                C4107f c4107f2 = this.f19035t[i9];
                int iM21399l = c4107f2.m21399l(iMo21569m);
                if (iM21399l < i11) {
                    c4107f = c4107f2;
                    i11 = iM21399l;
                }
                i9 += i10;
            }
            return c4107f;
        }
        int iMo21565i = this.f19036u.mo21565i();
        int i12 = Integer.MIN_VALUE;
        while (i9 != i8) {
            C4107f c4107f3 = this.f19035t[i9];
            int iM21403p = c4107f3.m21403p(iMo21565i);
            if (iM21403p > i12) {
                c4107f = c4107f3;
                i12 = iM21403p;
            }
            i9 += i10;
        }
        return c4107f;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: y2 */
    private void m21340y2(int i8, int i9, int i10) {
        int i11;
        int i12;
        int iM21358s2;
        int iM21358s3 = this.f19018A ? m21358s2() : m21357r2();
        if (i10 == 8) {
            if (i8 < i9) {
                i11 = i9 + 1;
            } else {
                i11 = i8 + 1;
                i12 = i9;
            }
            this.f19022E.m21376h(i12);
            if (i10 != 1) {
                this.f19022E.m21377j(i8, i9);
            } else if (i10 != 2) {
                this.f19022E.m21378k(i8, i9);
            } else if (i10 == 8) {
                this.f19022E.m21378k(i8, 1);
                this.f19022E.m21377j(i9, 1);
            }
            if (i11 <= iM21358s3) {
                return;
            }
            if (this.f19018A) {
                iM21358s2 = m21357r2();
            } else {
                iM21358s2 = m21358s2();
            }
            if (i12 <= iM21358s2) {
                m21144A1();
            }
        }
        i11 = i8 + i9;
        i12 = i8;
        this.f19022E.m21376h(i12);
        if (i10 != 1) {
            this.f19022E.m21377j(i8, i9);
        } else if (i10 != 2) {
            this.f19022E.m21378k(i8, i9);
        } else if (i10 == 8) {
            this.f19022E.m21378k(i8, 1);
            this.f19022E.m21377j(i9, 1);
        }
        if (i11 <= iM21358s3) {
            return;
        }
        if (this.f19018A) {
            iM21358s2 = m21357r2();
        } else {
            iM21358s2 = m21358s2();
        }
        if (i12 <= iM21358s2) {
            m21144A1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: A */
    public int mo20730A(RecyclerView.C4071B c4071b) {
        return m21325e2(c4071b);
    }

    /* JADX INFO: renamed from: A2 */
    public void m21341A2() {
        this.f19022E.m21370b();
        m21144A1();
    }

    /* JADX INFO: renamed from: B2 */
    boolean m21342B2() {
        return m21185e0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: C0 */
    public boolean mo20783C0() {
        return this.f19041z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: D1 */
    public int mo18123D1(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        return m21344N2(i8, c4098w, c4071b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: E1 */
    public void mo18126E1(int i8) {
        C4106e c4106e = this.f19026I;
        if (c4106e != null && c4106e.f19058n != i8) {
            c4106e.m21384a();
        }
        this.f19020C = i8;
        this.f19021D = Integer.MIN_VALUE;
        m21144A1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: F1 */
    public int mo18127F1(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        return m21344N2(i8, c4098w, c4071b);
    }

    /* JADX INFO: renamed from: G2 */
    void m21343G2(int i8, RecyclerView.C4071B c4071b) {
        int iM21357r2;
        int i9;
        if (i8 > 0) {
            iM21357r2 = m21358s2();
            i9 = 1;
        } else {
            iM21357r2 = m21357r2();
            i9 = -1;
        }
        this.f19040y.f19226a = true;
        m21317W2(iM21357r2, c4071b);
        m21312O2(i9);
        C4116i c4116i = this.f19040y;
        c4116i.f19228c = iM21357r2 + c4116i.f19229d;
        c4116i.f19227b = Math.abs(i8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: J */
    public RecyclerView.C4093r mo18132J() {
        return this.f19038w == 0 ? new C4104c(-2, -1) : new C4104c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: J0 */
    public void mo21161J0(int i8) {
        super.mo21161J0(i8);
        for (int i9 = 0; i9 < this.f19034s; i9++) {
            this.f19035t[i9].m21405r(i8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: K */
    public RecyclerView.C4093r mo18133K(Context context, AttributeSet attributeSet) {
        return new C4104c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: K0 */
    public void mo21163K0(int i8) {
        super.mo21163K0(i8);
        for (int i9 = 0; i9 < this.f19034s; i9++) {
            this.f19035t[i9].m21405r(i8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: K1 */
    public void mo20732K1(Rect rect, int i8, int i9) {
        int iM21141s;
        int iM21141s2;
        int iM21195j0 = m21195j0() + m21196k0();
        int iM21197l0 = m21197l0() + m21193i0();
        if (this.f19038w == 1) {
            iM21141s2 = RecyclerView.AbstractC4092q.m21141s(i9, rect.height() + iM21197l0, m21188g0());
            iM21141s = RecyclerView.AbstractC4092q.m21141s(i8, (this.f19039x * this.f19034s) + iM21195j0, m21190h0());
        } else {
            iM21141s = RecyclerView.AbstractC4092q.m21141s(i8, rect.width() + iM21195j0, m21190h0());
            iM21141s2 = RecyclerView.AbstractC4092q.m21141s(i9, (this.f19039x * this.f19034s) + iM21197l0, m21188g0());
        }
        m21162J1(iM21141s, iM21141s2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: L */
    public RecyclerView.C4093r mo18135L(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4104c((ViewGroup.MarginLayoutParams) layoutParams) : new C4104c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: L0 */
    public void mo18136L0(RecyclerView.AbstractC4083h abstractC4083h, RecyclerView.AbstractC4083h abstractC4083h2) {
        this.f19022E.m21370b();
        for (int i8 = 0; i8 < this.f19034s; i8++) {
            this.f19035t[i8].m21392e();
        }
    }

    /* JADX INFO: renamed from: N2 */
    int m21344N2(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (m21172P() == 0 || i8 == 0) {
            return 0;
        }
        m21343G2(i8, c4071b);
        int iM21330j2 = m21330j2(c4098w, this.f19040y, c4071b);
        if (this.f19040y.f19227b >= iM21330j2) {
            i8 = i8 < 0 ? -iM21330j2 : iM21330j2;
        }
        this.f19036u.mo21574r(-i8);
        this.f19024G = this.f19018A;
        C4116i c4116i = this.f19040y;
        c4116i.f19227b = 0;
        m21307I2(c4098w, c4116i);
        return i8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: P0 */
    public void mo20791P0(RecyclerView recyclerView, RecyclerView.C4098w c4098w) {
        super.mo20791P0(recyclerView, c4098w);
        m21216v1(this.f19033P);
        for (int i8 = 0; i8 < this.f19034s; i8++) {
            this.f19035t[i8].m21392e();
        }
        recyclerView.requestLayout();
    }

    /* JADX INFO: renamed from: P2 */
    public void m21345P2(int i8) {
        if (i8 != 0 && i8 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo20805l(null);
        if (i8 == this.f19038w) {
            return;
        }
        this.f19038w = i8;
        AbstractC4120m abstractC4120m = this.f19036u;
        this.f19036u = this.f19037v;
        this.f19037v = abstractC4120m;
        m21144A1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Q0 */
    public View mo20733Q0(View view, int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        View viewM21156H;
        View viewM21400m;
        if (m21172P() == 0 || (viewM21156H = m21156H(view)) == null) {
            return null;
        }
        m21311M2();
        int iM21326f2 = m21326f2(i8);
        if (iM21326f2 == Integer.MIN_VALUE) {
            return null;
        }
        C4104c c4104c = (C4104c) viewM21156H.getLayoutParams();
        boolean z8 = c4104c.f19051f;
        C4107f c4107f = c4104c.f19050e;
        int iM21358s2 = iM21326f2 == 1 ? m21358s2() : m21357r2();
        m21317W2(iM21358s2, c4071b);
        m21312O2(iM21326f2);
        C4116i c4116i = this.f19040y;
        c4116i.f19228c = c4116i.f19229d + iM21358s2;
        c4116i.f19227b = (int) (this.f19036u.mo21570n() * 0.33333334f);
        C4116i c4116i2 = this.f19040y;
        c4116i2.f19233h = true;
        c4116i2.f19226a = false;
        m21330j2(c4098w, c4116i2, c4071b);
        this.f19024G = this.f19018A;
        if (!z8 && (viewM21400m = c4107f.m21400m(iM21358s2, iM21326f2)) != null && viewM21400m != viewM21156H) {
            return viewM21400m;
        }
        if (m21305F2(iM21326f2)) {
            for (int i9 = this.f19034s - 1; i9 >= 0; i9--) {
                View viewM21400m2 = this.f19035t[i9].m21400m(iM21358s2, iM21326f2);
                if (viewM21400m2 != null && viewM21400m2 != viewM21156H) {
                    return viewM21400m2;
                }
            }
        } else {
            for (int i10 = 0; i10 < this.f19034s; i10++) {
                View viewM21400m3 = this.f19035t[i10].m21400m(iM21358s2, iM21326f2);
                if (viewM21400m3 != null && viewM21400m3 != viewM21156H) {
                    return viewM21400m3;
                }
            }
        }
        boolean z9 = (this.f19041z ^ true) == (iM21326f2 == -1);
        if (!z8) {
            View viewMo20788I = mo20788I(z9 ? c4107f.m21393f() : c4107f.m21394g());
            if (viewMo20788I != null && viewMo20788I != viewM21156H) {
                return viewMo20788I;
            }
        }
        if (m21305F2(iM21326f2)) {
            for (int i11 = this.f19034s - 1; i11 >= 0; i11--) {
                if (i11 != c4107f.f19072e) {
                    View viewMo20788I2 = mo20788I(z9 ? this.f19035t[i11].m21393f() : this.f19035t[i11].m21394g());
                    if (viewMo20788I2 != null && viewMo20788I2 != viewM21156H) {
                        return viewMo20788I2;
                    }
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f19034s; i12++) {
                View viewMo20788I3 = mo20788I(z9 ? this.f19035t[i12].m21393f() : this.f19035t[i12].m21394g());
                if (viewMo20788I3 != null && viewMo20788I3 != viewM21156H) {
                    return viewMo20788I3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Q1 */
    public void mo18146Q1(RecyclerView recyclerView, RecyclerView.C4071B c4071b, int i8) {
        C4117j c4117j = new C4117j(recyclerView.getContext());
        c4117j.m20983p(i8);
        mo18148R1(c4117j);
    }

    /* JADX INFO: renamed from: Q2 */
    public void m21346Q2(boolean z8) {
        mo20805l(null);
        C4106e c4106e = this.f19026I;
        if (c4106e != null && c4106e.f19065u != z8) {
            c4106e.f19065u = z8;
        }
        this.f19041z = z8;
        m21144A1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: R0 */
    public void mo20792R0(AccessibilityEvent accessibilityEvent) {
        super.mo20792R0(accessibilityEvent);
        if (m21172P() > 0) {
            View viewM21355m2 = m21355m2(false);
            View viewM21354l2 = m21354l2(false);
            if (viewM21355m2 == null || viewM21354l2 == null) {
                return;
            }
            int iM21200m0 = m21200m0(viewM21355m2);
            int iM21200m1 = m21200m0(viewM21354l2);
            if (iM21200m0 < iM21200m1) {
                accessibilityEvent.setFromIndex(iM21200m0);
                accessibilityEvent.setToIndex(iM21200m1);
            } else {
                accessibilityEvent.setFromIndex(iM21200m1);
                accessibilityEvent.setToIndex(iM21200m0);
            }
        }
    }

    /* JADX INFO: renamed from: R2 */
    public void m21347R2(int i8) {
        mo20805l(null);
        if (i8 != this.f19034s) {
            m21341A2();
            this.f19034s = i8;
            this.f19019B = new BitSet(this.f19034s);
            this.f19035t = new C4107f[this.f19034s];
            for (int i9 = 0; i9 < this.f19034s; i9++) {
                this.f19035t[i9] = new C4107f(i9);
            }
            m21144A1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: T */
    public int mo18151T(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (this.f19038w == 1) {
            return Math.min(this.f19034s, c4071b.m20993c());
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: T1 */
    public boolean mo18152T1() {
        return this.f19026I == null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: U0 */
    public void mo18156U0(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, C2031y c2031y) {
        super.mo18156U0(c4098w, c4071b, c2031y);
        c2031y.m9575q0("androidx.recyclerview.widget.StaggeredGridLayoutManager");
    }

    /* JADX INFO: renamed from: U2 */
    boolean m21348U2(RecyclerView.C4071B c4071b, C4103b c4103b) {
        int i8;
        if (!c4071b.m20998h() && (i8 = this.f19020C) != -1) {
            if (i8 >= 0 && i8 < c4071b.m20993c()) {
                C4106e c4106e = this.f19026I;
                if (c4106e == null || c4106e.f19058n == -1 || c4106e.f19060p < 1) {
                    View viewMo20788I = mo20788I(this.f19020C);
                    if (viewMo20788I != null) {
                        c4103b.f19043a = this.f19018A ? m21358s2() : m21357r2();
                        if (this.f19021D != Integer.MIN_VALUE) {
                            if (c4103b.f19045c) {
                                c4103b.f19044b = (this.f19036u.mo21565i() - this.f19021D) - this.f19036u.mo21560d(viewMo20788I);
                            } else {
                                c4103b.f19044b = (this.f19036u.mo21569m() + this.f19021D) - this.f19036u.mo21563g(viewMo20788I);
                            }
                            return true;
                        }
                        if (this.f19036u.mo21561e(viewMo20788I) > this.f19036u.mo21570n()) {
                            c4103b.f19044b = c4103b.f19045c ? this.f19036u.mo21565i() : this.f19036u.mo21569m();
                            return true;
                        }
                        int iMo21563g = this.f19036u.mo21563g(viewMo20788I) - this.f19036u.mo21569m();
                        if (iMo21563g < 0) {
                            c4103b.f19044b = -iMo21563g;
                            return true;
                        }
                        int iMo21565i = this.f19036u.mo21565i() - this.f19036u.mo21560d(viewMo20788I);
                        if (iMo21565i < 0) {
                            c4103b.f19044b = iMo21565i;
                            return true;
                        }
                        c4103b.f19044b = Integer.MIN_VALUE;
                    } else {
                        int i9 = this.f19020C;
                        c4103b.f19043a = i9;
                        int i10 = this.f19021D;
                        if (i10 == Integer.MIN_VALUE) {
                            c4103b.f19045c = m21320Z1(i9) == 1;
                            c4103b.m21360a();
                        } else {
                            c4103b.m21361b(i10);
                        }
                        c4103b.f19046d = true;
                    }
                } else {
                    c4103b.f19044b = Integer.MIN_VALUE;
                    c4103b.f19043a = this.f19020C;
                }
                return true;
            }
            this.f19020C = -1;
            this.f19021D = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: V2 */
    void m21349V2(RecyclerView.C4071B c4071b, C4103b c4103b) {
        if (m21348U2(c4071b, c4103b) || m21314T2(c4071b, c4103b)) {
            return;
        }
        c4103b.m21360a();
        c4103b.f19043a = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: W0 */
    public void mo18163W0(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, View view, C2031y c2031y) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C4104c)) {
            super.m21178V0(view, c2031y);
            return;
        }
        C4104c c4104c = (C4104c) layoutParams;
        if (this.f19038w == 0) {
            c2031y.m9580t0(C2031y.h.m9611f(c4104c.m21364g(), c4104c.f19051f ? this.f19034s : 1, -1, -1, false, false));
        } else {
            c2031y.m9580t0(C2031y.h.m9611f(-1, -1, c4104c.m21364g(), c4104c.f19051f ? this.f19034s : 1, false, false));
        }
    }

    /* JADX INFO: renamed from: W1 */
    boolean m21350W1() {
        int iM21399l = this.f19035t[0].m21399l(Integer.MIN_VALUE);
        for (int i8 = 1; i8 < this.f19034s; i8++) {
            if (this.f19035t[i8].m21399l(Integer.MIN_VALUE) != iM21399l) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: X1 */
    boolean m21351X1() {
        int iM21403p = this.f19035t[0].m21403p(Integer.MIN_VALUE);
        for (int i8 = 1; i8 < this.f19034s; i8++) {
            if (this.f19035t[i8].m21403p(Integer.MIN_VALUE) != iM21403p) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: X2 */
    void m21352X2(int i8) {
        this.f19039x = i8 / this.f19034s;
        this.f19027J = View.MeasureSpec.makeMeasureSpec(i8, this.f19037v.mo21567k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Y0 */
    public void mo18170Y0(RecyclerView recyclerView, int i8, int i9) {
        m21340y2(i8, i9, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Z0 */
    public void mo18174Z0(RecyclerView recyclerView) {
        this.f19022E.m21370b();
        m21144A1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: a1 */
    public void mo18179a1(RecyclerView recyclerView, int i8, int i9, int i10) {
        m21340y2(i8, i9, 8);
    }

    /* JADX INFO: renamed from: a2 */
    boolean m21353a2() {
        int iM21357r2;
        int iM21358s2;
        if (m21172P() == 0 || this.f19023F == 0 || !m21219x0()) {
            return false;
        }
        if (this.f19018A) {
            iM21357r2 = m21358s2();
            iM21358s2 = m21357r2();
        } else {
            iM21357r2 = m21357r2();
            iM21358s2 = m21358s2();
        }
        if (iM21357r2 == 0 && m21359z2() != null) {
            this.f19022E.m21370b();
            m21147B1();
            m21144A1();
            return true;
        }
        if (!this.f19030M) {
            return false;
        }
        int i8 = this.f19018A ? -1 : 1;
        int i9 = iM21358s2 + 1;
        C4105d.a aVarM21373e = this.f19022E.m21373e(iM21357r2, i9, i8, true);
        if (aVarM21373e == null) {
            this.f19030M = false;
            this.f19022E.m21372d(i9);
            return false;
        }
        C4105d.a aVarM21373e2 = this.f19022E.m21373e(iM21357r2, aVarM21373e.f19054n, i8 * (-1), true);
        if (aVarM21373e2 == null) {
            this.f19022E.m21372d(aVarM21373e.f19054n);
        } else {
            this.f19022E.m21372d(aVarM21373e2.f19054n + 1);
        }
        m21147B1();
        m21144A1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: b1 */
    public void mo18182b1(RecyclerView recyclerView, int i8, int i9) {
        m21340y2(i8, i9, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4070A.b
    /* JADX INFO: renamed from: c */
    public PointF mo20797c(int i8) {
        int iM21320Z1 = m21320Z1(i8);
        PointF pointF = new PointF();
        if (iM21320Z1 == 0) {
            return null;
        }
        if (this.f19038w == 0) {
            pointF.x = iM21320Z1;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iM21320Z1;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: d1 */
    public void mo20736d1(RecyclerView recyclerView, int i8, int i9, Object obj) {
        m21340y2(i8, i9, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: e1 */
    public void mo18190e1(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        m21304E2(c4098w, c4071b, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: f1 */
    public void mo18194f1(RecyclerView.C4071B c4071b) {
        super.mo18194f1(c4071b);
        this.f19020C = -1;
        this.f19021D = Integer.MIN_VALUE;
        this.f19026I = null;
        this.f19029L.m21362c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: j1 */
    public void mo18206j1(Parcelable parcelable) {
        if (parcelable instanceof C4106e) {
            C4106e c4106e = (C4106e) parcelable;
            this.f19026I = c4106e;
            if (this.f19020C != -1) {
                c4106e.m21384a();
                this.f19026I.m21385c();
            }
            m21144A1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: k1 */
    public Parcelable mo18209k1() {
        int iM21403p;
        int iMo21569m;
        int[] iArr;
        if (this.f19026I != null) {
            return new C4106e(this.f19026I);
        }
        C4106e c4106e = new C4106e();
        c4106e.f19065u = this.f19041z;
        c4106e.f19066v = this.f19024G;
        c4106e.f19067w = this.f19025H;
        C4105d c4105d = this.f19022E;
        if (c4105d == null || (iArr = c4105d.f19052a) == null) {
            c4106e.f19062r = 0;
        } else {
            c4106e.f19063s = iArr;
            c4106e.f19062r = iArr.length;
            c4106e.f19064t = c4105d.f19053b;
        }
        if (m21172P() <= 0) {
            c4106e.f19058n = -1;
            c4106e.f19059o = -1;
            c4106e.f19060p = 0;
            return c4106e;
        }
        c4106e.f19058n = this.f19024G ? m21358s2() : m21357r2();
        c4106e.f19059o = m21356n2();
        int i8 = this.f19034s;
        c4106e.f19060p = i8;
        c4106e.f19061q = new int[i8];
        for (int i9 = 0; i9 < this.f19034s; i9++) {
            if (this.f19024G) {
                iM21403p = this.f19035t[i9].m21399l(Integer.MIN_VALUE);
                if (iM21403p != Integer.MIN_VALUE) {
                    iMo21569m = this.f19036u.mo21565i();
                    iM21403p -= iMo21569m;
                }
            } else {
                iM21403p = this.f19035t[i9].m21403p(Integer.MIN_VALUE);
                if (iM21403p != Integer.MIN_VALUE) {
                    iMo21569m = this.f19036u.mo21569m();
                    iM21403p -= iMo21569m;
                }
            }
            c4106e.f19061q[i9] = iM21403p;
        }
        return c4106e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: l */
    public void mo20805l(String str) {
        if (this.f19026I == null) {
            super.mo20805l(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: l1 */
    public void mo21198l1(int i8) {
        if (i8 == 0) {
            m21353a2();
        }
    }

    /* JADX INFO: renamed from: l2 */
    View m21354l2(boolean z8) {
        int iMo21569m = this.f19036u.mo21569m();
        int iMo21565i = this.f19036u.mo21565i();
        View view = null;
        for (int iM21172P = m21172P() - 1; iM21172P >= 0; iM21172P--) {
            View viewM21170O = m21170O(iM21172P);
            int iMo21563g = this.f19036u.mo21563g(viewM21170O);
            int iMo21560d = this.f19036u.mo21560d(viewM21170O);
            if (iMo21560d > iMo21569m && iMo21563g < iMo21565i) {
                if (iMo21560d <= iMo21565i || !z8) {
                    return viewM21170O;
                }
                if (view == null) {
                    view = viewM21170O;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: m2 */
    View m21355m2(boolean z8) {
        int iMo21569m = this.f19036u.mo21569m();
        int iMo21565i = this.f19036u.mo21565i();
        int iM21172P = m21172P();
        View view = null;
        for (int i8 = 0; i8 < iM21172P; i8++) {
            View viewM21170O = m21170O(i8);
            int iMo21563g = this.f19036u.mo21563g(viewM21170O);
            if (this.f19036u.mo21560d(viewM21170O) > iMo21569m && iMo21563g < iMo21565i) {
                if (iMo21563g >= iMo21569m || !z8) {
                    return viewM21170O;
                }
                if (view == null) {
                    view = viewM21170O;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: n2 */
    int m21356n2() {
        View viewM21354l2 = this.f19018A ? m21354l2(true) : m21355m2(true);
        if (viewM21354l2 == null) {
            return -1;
        }
        return m21200m0(viewM21354l2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: p */
    public boolean mo18220p() {
        return this.f19038w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: p0 */
    public int mo18221p0(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (this.f19038w == 0) {
            return Math.min(this.f19034s, c4071b.m20993c());
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: q */
    public boolean mo18225q() {
        return this.f19038w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: r */
    public boolean mo18228r(RecyclerView.C4093r c4093r) {
        return c4093r instanceof C4104c;
    }

    /* JADX INFO: renamed from: r2 */
    int m21357r2() {
        if (m21172P() == 0) {
            return 0;
        }
        return m21200m0(m21170O(0));
    }

    /* JADX INFO: renamed from: s2 */
    int m21358s2() {
        int iM21172P = m21172P();
        if (iM21172P == 0) {
            return 0;
        }
        return m21200m0(m21170O(iM21172P - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: t */
    public void mo18234t(int i8, int i9, RecyclerView.C4071B c4071b, RecyclerView.AbstractC4092q.c cVar) {
        int iM21399l;
        int iM21403p;
        if (this.f19038w != 0) {
            i8 = i9;
        }
        if (m21172P() == 0 || i8 == 0) {
            return;
        }
        m21343G2(i8, c4071b);
        int[] iArr = this.f19032O;
        if (iArr == null || iArr.length < this.f19034s) {
            this.f19032O = new int[this.f19034s];
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f19034s; i11++) {
            C4116i c4116i = this.f19040y;
            if (c4116i.f19229d == -1) {
                iM21399l = c4116i.f19231f;
                iM21403p = this.f19035t[i11].m21403p(iM21399l);
            } else {
                iM21399l = this.f19035t[i11].m21399l(c4116i.f19232g);
                iM21403p = this.f19040y.f19232g;
            }
            int i12 = iM21399l - iM21403p;
            if (i12 >= 0) {
                this.f19032O[i10] = i12;
                i10++;
            }
        }
        Arrays.sort(this.f19032O, 0, i10);
        for (int i13 = 0; i13 < i10 && this.f19040y.m21540a(c4071b); i13++) {
            cVar.mo21227a(this.f19040y.f19228c, this.f19032O[i13]);
            C4116i c4116i2 = this.f19040y;
            c4116i2.f19228c += c4116i2.f19229d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: v */
    public int mo20809v(RecyclerView.C4071B c4071b) {
        return m21323c2(c4071b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: w */
    public int mo20742w(RecyclerView.C4071B c4071b) {
        return m21324d2(c4071b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: x */
    public int mo20744x(RecyclerView.C4071B c4071b) {
        return m21325e2(c4071b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: y */
    public int mo20811y(RecyclerView.C4071B c4071b) {
        return m21323c2(c4071b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: y0 */
    public boolean mo20812y0() {
        return this.f19023F != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: z */
    public int mo20746z(RecyclerView.C4071B c4071b) {
        return m21324d2(c4071b);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    /* JADX INFO: renamed from: z2 */
    View m21359z2() {
        int i8;
        View viewM21170O;
        int iMo21563g;
        int iMo21563g2;
        boolean z8;
        boolean z9;
        int iMo21560d;
        int iMo21560d2;
        int iM21172P = m21172P();
        int i9 = iM21172P - 1;
        BitSet bitSet = new BitSet(this.f19034s);
        bitSet.set(0, this.f19034s, true);
        byte b9 = (this.f19038w == 1 && m21342B2()) ? (byte) 1 : (byte) -1;
        if (this.f19018A) {
            iM21172P = -1;
        } else {
            i9 = 0;
        }
        int i10 = i9 < iM21172P ? 1 : -1;
        while (i9 != iM21172P) {
            View viewM21170O2 = m21170O(i9);
            C4104c c4104c = (C4104c) viewM21170O2.getLayoutParams();
            if (!bitSet.get(c4104c.f19050e.f19072e)) {
                if (!c4104c.f19051f && (i8 = i9 + i10) != iM21172P) {
                    viewM21170O = m21170O(i8);
                    if (this.f19018A) {
                        iMo21560d = this.f19036u.mo21560d(viewM21170O2);
                        iMo21560d2 = this.f19036u.mo21560d(viewM21170O);
                        if (iMo21560d >= iMo21560d2) {
                            if (iMo21560d == iMo21560d2) {
                                if (c4104c.f19050e.f19072e - ((C4104c) viewM21170O.getLayoutParams()).f19050e.f19072e < 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (b9 < 0) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (z8 != z9) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo21563g = this.f19036u.mo21563g(viewM21170O2);
                        iMo21563g2 = this.f19036u.mo21563g(viewM21170O);
                        if (iMo21563g <= iMo21563g2) {
                            if (iMo21563g == iMo21563g2) {
                                if (c4104c.f19050e.f19072e - ((C4104c) viewM21170O.getLayoutParams()).f19050e.f19072e < 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (b9 < 0) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (z8 != z9) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i9 += i10;
            } else if (!m21322b2(c4104c.f19050e)) {
                bitSet.clear(c4104c.f19050e.f19072e);
                if (!c4104c.f19051f) {
                    viewM21170O = m21170O(i8);
                    if (this.f19018A) {
                        iMo21560d = this.f19036u.mo21560d(viewM21170O2);
                        iMo21560d2 = this.f19036u.mo21560d(viewM21170O);
                        if (iMo21560d >= iMo21560d2) {
                            if (iMo21560d == iMo21560d2) {
                                if (c4104c.f19050e.f19072e - ((C4104c) viewM21170O.getLayoutParams()).f19050e.f19072e < 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (b9 < 0) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (z8 != z9) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo21563g = this.f19036u.mo21563g(viewM21170O2);
                        iMo21563g2 = this.f19036u.mo21563g(viewM21170O);
                        if (iMo21563g <= iMo21563g2) {
                            if (iMo21563g == iMo21563g2) {
                                if (c4104c.f19050e.f19072e - ((C4104c) viewM21170O.getLayoutParams()).f19050e.f19072e < 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (b9 < 0) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (z8 != z9) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i9 += i10;
            }
            return viewM21170O2;
        }
        return null;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4105d {

        /* JADX INFO: renamed from: a */
        int[] f19052a;

        /* JADX INFO: renamed from: b */
        List f19053b;

        C4105d() {
        }

        /* JADX INFO: renamed from: i */
        private int m21366i(int i8) {
            if (this.f19053b == null) {
                return -1;
            }
            a aVarM21374f = m21374f(i8);
            if (aVarM21374f != null) {
                this.f19053b.remove(aVarM21374f);
            }
            int size = this.f19053b.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    i9 = -1;
                    break;
                }
                if (((a) this.f19053b.get(i9)).f19054n >= i8) {
                    break;
                }
                i9++;
            }
            if (i9 == -1) {
                return -1;
            }
            a aVar = (a) this.f19053b.get(i9);
            this.f19053b.remove(i9);
            return aVar.f19054n;
        }

        /* JADX INFO: renamed from: l */
        private void m21367l(int i8, int i9) {
            List list = this.f19053b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f19053b.get(size);
                int i10 = aVar.f19054n;
                if (i10 >= i8) {
                    aVar.f19054n = i10 + i9;
                }
            }
        }

        /* JADX INFO: renamed from: m */
        private void m21368m(int i8, int i9) {
            List list = this.f19053b;
            if (list == null) {
                return;
            }
            int i10 = i8 + i9;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f19053b.get(size);
                int i11 = aVar.f19054n;
                if (i11 >= i8) {
                    if (i11 < i10) {
                        this.f19053b.remove(size);
                    } else {
                        aVar.f19054n = i11 - i9;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m21369a(a aVar) {
            if (this.f19053b == null) {
                this.f19053b = new ArrayList();
            }
            int size = this.f19053b.size();
            for (int i8 = 0; i8 < size; i8++) {
                a aVar2 = (a) this.f19053b.get(i8);
                if (aVar2.f19054n == aVar.f19054n) {
                    this.f19053b.remove(i8);
                }
                if (aVar2.f19054n >= aVar.f19054n) {
                    this.f19053b.add(i8, aVar);
                    return;
                }
            }
            this.f19053b.add(aVar);
        }

        /* JADX INFO: renamed from: b */
        void m21370b() {
            int[] iArr = this.f19052a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f19053b = null;
        }

        /* JADX INFO: renamed from: c */
        void m21371c(int i8) {
            int[] iArr = this.f19052a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i8, 10) + 1];
                this.f19052a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i8 >= iArr.length) {
                int[] iArr3 = new int[m21380o(i8)];
                this.f19052a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f19052a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        int m21372d(int i8) {
            List list = this.f19053b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((a) this.f19053b.get(size)).f19054n >= i8) {
                        this.f19053b.remove(size);
                    }
                }
            }
            return m21376h(i8);
        }

        /* JADX INFO: renamed from: e */
        public a m21373e(int i8, int i9, int i10, boolean z8) {
            List list = this.f19053b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = (a) this.f19053b.get(i11);
                int i12 = aVar.f19054n;
                if (i12 >= i9) {
                    return null;
                }
                if (i12 >= i8 && (i10 == 0 || aVar.f19055o == i10 || (z8 && aVar.f19057q))) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public a m21374f(int i8) {
            List list = this.f19053b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f19053b.get(size);
                if (aVar.f19054n == i8) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        int m21375g(int i8) {
            int[] iArr = this.f19052a;
            if (iArr == null || i8 >= iArr.length) {
                return -1;
            }
            return iArr[i8];
        }

        /* JADX INFO: renamed from: h */
        int m21376h(int i8) {
            int[] iArr = this.f19052a;
            if (iArr == null || i8 >= iArr.length) {
                return -1;
            }
            int iM21366i = m21366i(i8);
            if (iM21366i == -1) {
                int[] iArr2 = this.f19052a;
                Arrays.fill(iArr2, i8, iArr2.length, -1);
                return this.f19052a.length;
            }
            int iMin = Math.min(iM21366i + 1, this.f19052a.length);
            Arrays.fill(this.f19052a, i8, iMin, -1);
            return iMin;
        }

        /* JADX INFO: renamed from: j */
        void m21377j(int i8, int i9) {
            int[] iArr = this.f19052a;
            if (iArr == null || i8 >= iArr.length) {
                return;
            }
            int i10 = i8 + i9;
            m21371c(i10);
            int[] iArr2 = this.f19052a;
            System.arraycopy(iArr2, i8, iArr2, i10, (iArr2.length - i8) - i9);
            Arrays.fill(this.f19052a, i8, i10, -1);
            m21367l(i8, i9);
        }

        /* JADX INFO: renamed from: k */
        void m21378k(int i8, int i9) {
            int[] iArr = this.f19052a;
            if (iArr == null || i8 >= iArr.length) {
                return;
            }
            int i10 = i8 + i9;
            m21371c(i10);
            int[] iArr2 = this.f19052a;
            System.arraycopy(iArr2, i10, iArr2, i8, (iArr2.length - i8) - i9);
            int[] iArr3 = this.f19052a;
            Arrays.fill(iArr3, iArr3.length - i9, iArr3.length, -1);
            m21368m(i8, i9);
        }

        /* JADX INFO: renamed from: n */
        void m21379n(int i8, C4107f c4107f) {
            m21371c(i8);
            this.f19052a[i8] = c4107f.f19072e;
        }

        /* JADX INFO: renamed from: o */
        int m21380o(int i8) {
            int length = this.f19052a.length;
            while (length <= i8) {
                length *= 2;
            }
            return length;
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C8100a();

            /* JADX INFO: renamed from: n */
            int f19054n;

            /* JADX INFO: renamed from: o */
            int f19055o;

            /* JADX INFO: renamed from: p */
            int[] f19056p;

            /* JADX INFO: renamed from: q */
            boolean f19057q;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            class C8100a implements Parcelable.Creator {
                C8100a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i8) {
                    return new a[i8];
                }
            }

            a(Parcel parcel) {
                this.f19054n = parcel.readInt();
                this.f19055o = parcel.readInt();
                this.f19057q = parcel.readInt() == 1;
                int i8 = parcel.readInt();
                if (i8 > 0) {
                    int[] iArr = new int[i8];
                    this.f19056p = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            /* JADX INFO: renamed from: a */
            int m21381a(int i8) {
                int[] iArr = this.f19056p;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i8];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f19054n + ", mGapDir=" + this.f19055o + ", mHasUnwantedGapAfter=" + this.f19057q + ", mGapPerSpan=" + Arrays.toString(this.f19056p) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i8) {
                parcel.writeInt(this.f19054n);
                parcel.writeInt(this.f19055o);
                parcel.writeInt(this.f19057q ? 1 : 0);
                int[] iArr = this.f19056p;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f19056p);
                }
            }

            a() {
            }
        }
    }
}
