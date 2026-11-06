package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.widget.AbstractC3482c;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import org.joda.time.DateTimeConstants;
import p099L.AbstractC1512t;
import p126O.AbstractC1770h;
import p135P.AbstractC1835C;
import p135P.AbstractC1883a0;
import p135P.AbstractC1892d0;
import p135P.C1837D;
import p135P.C1882a;
import p135P.C1914o;
import p135P.InterfaceC1916p;
import p144Q.AbstractC2008b;
import p144Q.C2031y;
import p146Q1.AbstractC2104a;
import p146Q1.AbstractC2105b;
import p146Q1.AbstractC2106c;
import p180U.AbstractC2503a;
import p189V.AbstractC2569a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup {

    /* JADX INFO: renamed from: S0 */
    static boolean f18800S0 = false;

    /* JADX INFO: renamed from: T0 */
    static boolean f18801T0 = false;

    /* JADX INFO: renamed from: U0 */
    private static final int[] f18802U0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: V0 */
    private static final float f18803V0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: W0 */
    static final boolean f18804W0 = false;

    /* JADX INFO: renamed from: X0 */
    static final boolean f18805X0 = true;

    /* JADX INFO: renamed from: Y0 */
    static final boolean f18806Y0 = true;

    /* JADX INFO: renamed from: Z0 */
    private static final Class[] f18807Z0;

    /* JADX INFO: renamed from: a1 */
    static final Interpolator f18808a1;

    /* JADX INFO: renamed from: b1 */
    static final C4072C f18809b1;

    /* JADX INFO: renamed from: A */
    AbstractC4092q f18810A;

    /* JADX INFO: renamed from: A0 */
    boolean f18811A0;

    /* JADX INFO: renamed from: B */
    InterfaceC4099x f18812B;

    /* JADX INFO: renamed from: B0 */
    private AbstractC4089n.a f18813B0;

    /* JADX INFO: renamed from: C */
    final List f18814C;

    /* JADX INFO: renamed from: C0 */
    boolean f18815C0;

    /* JADX INFO: renamed from: D */
    final ArrayList f18816D;

    /* JADX INFO: renamed from: D0 */
    C4122o f18817D0;

    /* JADX INFO: renamed from: E */
    private final ArrayList f18818E;

    /* JADX INFO: renamed from: E0 */
    private final int[] f18819E0;

    /* JADX INFO: renamed from: F */
    private InterfaceC4095t f18820F;

    /* JADX INFO: renamed from: F0 */
    private C1837D f18821F0;

    /* JADX INFO: renamed from: G */
    boolean f18822G;

    /* JADX INFO: renamed from: G0 */
    private final int[] f18823G0;

    /* JADX INFO: renamed from: H */
    boolean f18824H;

    /* JADX INFO: renamed from: H0 */
    private final int[] f18825H0;

    /* JADX INFO: renamed from: I */
    boolean f18826I;

    /* JADX INFO: renamed from: I0 */
    final int[] f18827I0;

    /* JADX INFO: renamed from: J */
    boolean f18828J;

    /* JADX INFO: renamed from: J0 */
    final List f18829J0;

    /* JADX INFO: renamed from: K */
    private int f18830K;

    /* JADX INFO: renamed from: K0 */
    private Runnable f18831K0;

    /* JADX INFO: renamed from: L */
    boolean f18832L;

    /* JADX INFO: renamed from: L0 */
    private boolean f18833L0;

    /* JADX INFO: renamed from: M */
    boolean f18834M;

    /* JADX INFO: renamed from: M0 */
    private int f18835M0;

    /* JADX INFO: renamed from: N */
    private boolean f18836N;

    /* JADX INFO: renamed from: N0 */
    private int f18837N0;

    /* JADX INFO: renamed from: O */
    private int f18838O;

    /* JADX INFO: renamed from: O0 */
    boolean f18839O0;

    /* JADX INFO: renamed from: P */
    boolean f18840P;

    /* JADX INFO: renamed from: P0 */
    private final C4127t.b f18841P0;

    /* JADX INFO: renamed from: Q */
    private final AccessibilityManager f18842Q;

    /* JADX INFO: renamed from: Q0 */
    private final InterfaceC1916p f18843Q0;

    /* JADX INFO: renamed from: R */
    private List f18844R;

    /* JADX INFO: renamed from: R0 */
    C1914o f18845R0;

    /* JADX INFO: renamed from: S */
    boolean f18846S;

    /* JADX INFO: renamed from: T */
    boolean f18847T;

    /* JADX INFO: renamed from: U */
    private int f18848U;

    /* JADX INFO: renamed from: V */
    private int f18849V;

    /* JADX INFO: renamed from: W */
    private C4088m f18850W;

    /* JADX INFO: renamed from: a0 */
    private EdgeEffect f18851a0;

    /* JADX INFO: renamed from: b0 */
    private EdgeEffect f18852b0;

    /* JADX INFO: renamed from: c0 */
    private EdgeEffect f18853c0;

    /* JADX INFO: renamed from: d0 */
    private EdgeEffect f18854d0;

    /* JADX INFO: renamed from: e0 */
    AbstractC4089n f18855e0;

    /* JADX INFO: renamed from: f0 */
    private int f18856f0;

    /* JADX INFO: renamed from: g0 */
    private int f18857g0;

    /* JADX INFO: renamed from: h0 */
    private VelocityTracker f18858h0;

    /* JADX INFO: renamed from: i0 */
    private int f18859i0;

    /* JADX INFO: renamed from: j0 */
    private int f18860j0;

    /* JADX INFO: renamed from: k0 */
    private int f18861k0;

    /* JADX INFO: renamed from: l0 */
    private int f18862l0;

    /* JADX INFO: renamed from: m0 */
    private int f18863m0;

    /* JADX INFO: renamed from: n */
    private final float f18864n;

    /* JADX INFO: renamed from: n0 */
    private AbstractC4094s f18865n0;

    /* JADX INFO: renamed from: o */
    private final C4100y f18866o;

    /* JADX INFO: renamed from: o0 */
    private final int f18867o0;

    /* JADX INFO: renamed from: p */
    final C4098w f18868p;

    /* JADX INFO: renamed from: p0 */
    private final int f18869p0;

    /* JADX INFO: renamed from: q */
    C4101z f18870q;

    /* JADX INFO: renamed from: q0 */
    float f18871q0;

    /* JADX INFO: renamed from: r */
    C4108a f18872r;

    /* JADX INFO: renamed from: r0 */
    float f18873r0;

    /* JADX INFO: renamed from: s */
    C4111d f18874s;

    /* JADX INFO: renamed from: s0 */
    private boolean f18875s0;

    /* JADX INFO: renamed from: t */
    final C4127t f18876t;

    /* JADX INFO: renamed from: t0 */
    final RunnableC4074E f18877t0;

    /* JADX INFO: renamed from: u */
    boolean f18878u;

    /* JADX INFO: renamed from: u0 */
    RunnableC4115h f18879u0;

    /* JADX INFO: renamed from: v */
    final Runnable f18880v;

    /* JADX INFO: renamed from: v0 */
    RunnableC4115h.b f18881v0;

    /* JADX INFO: renamed from: w */
    final Rect f18882w;

    /* JADX INFO: renamed from: w0 */
    final C4071B f18883w0;

    /* JADX INFO: renamed from: x */
    private final Rect f18884x;

    /* JADX INFO: renamed from: x0 */
    private AbstractC4096u f18885x0;

    /* JADX INFO: renamed from: y */
    final RectF f18886y;

    /* JADX INFO: renamed from: y0 */
    private List f18887y0;

    /* JADX INFO: renamed from: z */
    AbstractC4083h f18888z;

    /* JADX INFO: renamed from: z0 */
    boolean f18889z0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$A */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4070A {

        /* JADX INFO: renamed from: b */
        private RecyclerView f18891b;

        /* JADX INFO: renamed from: c */
        private AbstractC4092q f18892c;

        /* JADX INFO: renamed from: d */
        private boolean f18893d;

        /* JADX INFO: renamed from: e */
        private boolean f18894e;

        /* JADX INFO: renamed from: f */
        private View f18895f;

        /* JADX INFO: renamed from: h */
        private boolean f18897h;

        /* JADX INFO: renamed from: a */
        private int f18890a = -1;

        /* JADX INFO: renamed from: g */
        private final a f18896g = new a(0, 0);

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$A$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static class a {

            /* JADX INFO: renamed from: a */
            private int f18898a;

            /* JADX INFO: renamed from: b */
            private int f18899b;

            /* JADX INFO: renamed from: c */
            private int f18900c;

            /* JADX INFO: renamed from: d */
            private int f18901d;

            /* JADX INFO: renamed from: e */
            private Interpolator f18902e;

            /* JADX INFO: renamed from: f */
            private boolean f18903f;

            /* JADX INFO: renamed from: g */
            private int f18904g;

            public a(int i8, int i9) {
                this(i8, i9, Integer.MIN_VALUE, null);
            }

            /* JADX INFO: renamed from: e */
            private void m20986e() {
                if (this.f18902e != null && this.f18900c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f18900c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            /* JADX INFO: renamed from: a */
            boolean m20987a() {
                return this.f18901d >= 0;
            }

            /* JADX INFO: renamed from: b */
            public void m20988b(int i8) {
                this.f18901d = i8;
            }

            /* JADX INFO: renamed from: c */
            void m20989c(RecyclerView recyclerView) {
                int i8 = this.f18901d;
                if (i8 >= 0) {
                    this.f18901d = -1;
                    recyclerView.m20895I0(i8);
                    this.f18903f = false;
                } else {
                    if (!this.f18903f) {
                        this.f18904g = 0;
                        return;
                    }
                    m20986e();
                    recyclerView.f18877t0.m21006e(this.f18898a, this.f18899b, this.f18900c, this.f18902e);
                    int i9 = this.f18904g + 1;
                    this.f18904g = i9;
                    if (i9 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f18903f = false;
                }
            }

            /* JADX INFO: renamed from: d */
            public void m20990d(int i8, int i9, int i10, Interpolator interpolator) {
                this.f18898a = i8;
                this.f18899b = i9;
                this.f18900c = i10;
                this.f18902e = interpolator;
                this.f18903f = true;
            }

            public a(int i8, int i9, int i10, Interpolator interpolator) {
                this.f18901d = -1;
                this.f18903f = false;
                this.f18904g = 0;
                this.f18898a = i8;
                this.f18899b = i9;
                this.f18900c = i10;
                this.f18902e = interpolator;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$A$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public interface b {
            /* JADX INFO: renamed from: c */
            PointF mo20797c(int i8);
        }

        /* JADX INFO: renamed from: a */
        public PointF mo18257a(int i8) {
            Object objM20974e = m20974e();
            if (objM20974e instanceof b) {
                return ((b) objM20974e).mo20797c(i8);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        /* JADX INFO: renamed from: b */
        public View m20971b(int i8) {
            return this.f18891b.f18810A.mo20788I(i8);
        }

        /* JADX INFO: renamed from: c */
        public int m20972c() {
            return this.f18891b.f18810A.m21172P();
        }

        /* JADX INFO: renamed from: d */
        public int m20973d(View view) {
            return this.f18891b.m20949m0(view);
        }

        /* JADX INFO: renamed from: e */
        public AbstractC4092q m20974e() {
            return this.f18892c;
        }

        /* JADX INFO: renamed from: f */
        public int m20975f() {
            return this.f18890a;
        }

        /* JADX INFO: renamed from: g */
        public boolean m20976g() {
            return this.f18893d;
        }

        /* JADX INFO: renamed from: h */
        public boolean m20977h() {
            return this.f18894e;
        }

        /* JADX INFO: renamed from: i */
        protected void m20978i(PointF pointF) {
            float f9 = pointF.x;
            float f10 = pointF.y;
            float fSqrt = (float) Math.sqrt((f9 * f9) + (f10 * f10));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        /* JADX INFO: renamed from: j */
        void m20979j(int i8, int i9) {
            PointF pointFMo18257a;
            RecyclerView recyclerView = this.f18891b;
            if (this.f18890a == -1 || recyclerView == null) {
                m20985r();
            }
            if (this.f18893d && this.f18895f == null && this.f18892c != null && (pointFMo18257a = mo18257a(this.f18890a)) != null) {
                float f9 = pointFMo18257a.x;
                if (f9 != 0.0f || pointFMo18257a.y != 0.0f) {
                    recyclerView.m20964v1((int) Math.signum(f9), (int) Math.signum(pointFMo18257a.y), null);
                }
            }
            this.f18893d = false;
            View view = this.f18895f;
            if (view != null) {
                if (m20973d(view) == this.f18890a) {
                    mo18260o(this.f18895f, recyclerView.f18883w0, this.f18896g);
                    this.f18896g.m20989c(recyclerView);
                    m20985r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f18895f = null;
                }
            }
            if (this.f18894e) {
                mo20981l(i8, i9, recyclerView.f18883w0, this.f18896g);
                boolean zM20987a = this.f18896g.m20987a();
                this.f18896g.m20989c(recyclerView);
                if (zM20987a && this.f18894e) {
                    this.f18893d = true;
                    recyclerView.f18877t0.m21005d();
                }
            }
        }

        /* JADX INFO: renamed from: k */
        protected void m20980k(View view) {
            if (m20973d(view) == m20975f()) {
                this.f18895f = view;
                if (RecyclerView.f18801T0) {
                    Log.d("RecyclerView", "smooth scroll target view has been attached");
                }
            }
        }

        /* JADX INFO: renamed from: l */
        protected abstract void mo20981l(int i8, int i9, C4071B c4071b, a aVar);

        /* JADX INFO: renamed from: m */
        protected abstract void mo20982m();

        /* JADX INFO: renamed from: n */
        protected abstract void mo18259n();

        /* JADX INFO: renamed from: o */
        protected abstract void mo18260o(View view, C4071B c4071b, a aVar);

        /* JADX INFO: renamed from: p */
        public void m20983p(int i8) {
            this.f18890a = i8;
        }

        /* JADX INFO: renamed from: q */
        void m20984q(RecyclerView recyclerView, AbstractC4092q abstractC4092q) {
            recyclerView.f18877t0.m21007f();
            if (this.f18897h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f18891b = recyclerView;
            this.f18892c = abstractC4092q;
            int i8 = this.f18890a;
            if (i8 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f18883w0.f18905a = i8;
            this.f18894e = true;
            this.f18893d = true;
            this.f18895f = m20971b(m20975f());
            mo20982m();
            this.f18891b.f18877t0.m21005d();
            this.f18897h = true;
        }

        /* JADX INFO: renamed from: r */
        protected final void m20985r() {
            if (this.f18894e) {
                this.f18894e = false;
                mo18259n();
                this.f18891b.f18883w0.f18905a = -1;
                this.f18895f = null;
                this.f18890a = -1;
                this.f18893d = false;
                this.f18892c.m21201m1(this);
                this.f18892c = null;
                this.f18891b = null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$B */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4071B {

        /* JADX INFO: renamed from: b */
        private SparseArray f18906b;

        /* JADX INFO: renamed from: m */
        int f18917m;

        /* JADX INFO: renamed from: n */
        long f18918n;

        /* JADX INFO: renamed from: o */
        int f18919o;

        /* JADX INFO: renamed from: p */
        int f18920p;

        /* JADX INFO: renamed from: q */
        int f18921q;

        /* JADX INFO: renamed from: a */
        int f18905a = -1;

        /* JADX INFO: renamed from: c */
        int f18907c = 0;

        /* JADX INFO: renamed from: d */
        int f18908d = 0;

        /* JADX INFO: renamed from: e */
        int f18909e = 1;

        /* JADX INFO: renamed from: f */
        int f18910f = 0;

        /* JADX INFO: renamed from: g */
        boolean f18911g = false;

        /* JADX INFO: renamed from: h */
        boolean f18912h = false;

        /* JADX INFO: renamed from: i */
        boolean f18913i = false;

        /* JADX INFO: renamed from: j */
        boolean f18914j = false;

        /* JADX INFO: renamed from: k */
        boolean f18915k = false;

        /* JADX INFO: renamed from: l */
        boolean f18916l = false;

        /* JADX INFO: renamed from: a */
        void m20991a(int i8) {
            if ((this.f18909e & i8) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i8) + " but it is " + Integer.toBinaryString(this.f18909e));
        }

        /* JADX INFO: renamed from: b */
        public boolean m20992b() {
            return this.f18911g;
        }

        /* JADX INFO: renamed from: c */
        public int m20993c() {
            return this.f18912h ? this.f18907c - this.f18908d : this.f18910f;
        }

        /* JADX INFO: renamed from: d */
        public int m20994d() {
            return this.f18920p;
        }

        /* JADX INFO: renamed from: e */
        public int m20995e() {
            return this.f18921q;
        }

        /* JADX INFO: renamed from: f */
        public int m20996f() {
            return this.f18905a;
        }

        /* JADX INFO: renamed from: g */
        public boolean m20997g() {
            return this.f18905a != -1;
        }

        /* JADX INFO: renamed from: h */
        public boolean m20998h() {
            return this.f18912h;
        }

        /* JADX INFO: renamed from: i */
        void m20999i(AbstractC4083h abstractC4083h) {
            this.f18909e = 1;
            this.f18910f = abstractC4083h.mo5153m();
            this.f18912h = false;
            this.f18913i = false;
            this.f18914j = false;
        }

        /* JADX INFO: renamed from: j */
        public boolean m21000j() {
            return this.f18916l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f18905a + ", mData=" + this.f18906b + ", mItemCount=" + this.f18910f + ", mIsMeasuring=" + this.f18914j + ", mPreviousLayoutItemCount=" + this.f18907c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f18908d + ", mStructureChanged=" + this.f18911g + ", mInPreLayout=" + this.f18912h + ", mRunSimpleAnimations=" + this.f18915k + ", mRunPredictiveAnimations=" + this.f18916l + '}';
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$C */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4072C extends C4088m {
        C4072C() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.C4088m
        /* JADX INFO: renamed from: a */
        protected EdgeEffect mo21001a(RecyclerView recyclerView, int i8) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$D */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4073D {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$E */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC4074E implements Runnable {

        /* JADX INFO: renamed from: n */
        private int f18922n;

        /* JADX INFO: renamed from: o */
        private int f18923o;

        /* JADX INFO: renamed from: p */
        OverScroller f18924p;

        /* JADX INFO: renamed from: q */
        Interpolator f18925q;

        /* JADX INFO: renamed from: r */
        private boolean f18926r;

        /* JADX INFO: renamed from: s */
        private boolean f18927s;

        RunnableC4074E() {
            Interpolator interpolator = RecyclerView.f18808a1;
            this.f18925q = interpolator;
            this.f18926r = false;
            this.f18927s = false;
            this.f18924p = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        /* JADX INFO: renamed from: a */
        private int m21002a(int i8, int i9) {
            int iAbs = Math.abs(i8);
            int iAbs2 = Math.abs(i9);
            boolean z8 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z8 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z8) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        /* JADX INFO: renamed from: c */
        private void m21003c() {
            RecyclerView.this.removeCallbacks(this);
            AbstractC1883a0.m8979V(RecyclerView.this, this);
        }

        /* JADX INFO: renamed from: b */
        public void m21004b(int i8, int i9) {
            RecyclerView.this.setScrollState(2);
            this.f18923o = 0;
            this.f18922n = 0;
            Interpolator interpolator = this.f18925q;
            Interpolator interpolator2 = RecyclerView.f18808a1;
            if (interpolator != interpolator2) {
                this.f18925q = interpolator2;
                this.f18924p = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f18924p.fling(0, 0, i8, i9, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m21005d();
        }

        /* JADX INFO: renamed from: d */
        void m21005d() {
            if (this.f18926r) {
                this.f18927s = true;
            } else {
                m21003c();
            }
        }

        /* JADX INFO: renamed from: e */
        public void m21006e(int i8, int i9, int i10, Interpolator interpolator) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = m21002a(i8, i9);
            }
            int i11 = i10;
            if (interpolator == null) {
                interpolator = RecyclerView.f18808a1;
            }
            if (this.f18925q != interpolator) {
                this.f18925q = interpolator;
                this.f18924p = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f18923o = 0;
            this.f18922n = 0;
            RecyclerView.this.setScrollState(2);
            this.f18924p.startScroll(0, 0, i8, i9, i11);
            m21005d();
        }

        /* JADX INFO: renamed from: f */
        public void m21007f() {
            RecyclerView.this.removeCallbacks(this);
            this.f18924p.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i8;
            int i9;
            int i10;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f18810A == null) {
                m21007f();
                return;
            }
            this.f18927s = false;
            this.f18926r = true;
            recyclerView.m20970z();
            OverScroller overScroller = this.f18924p;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i11 = currX - this.f18922n;
                int i12 = currY - this.f18923o;
                this.f18922n = currX;
                this.f18923o = currY;
                int iM20965w = RecyclerView.this.m20965w(i11);
                int iM20967y = RecyclerView.this.m20967y(i12);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f18827I0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.m20897K(iM20965w, iM20967y, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f18827I0;
                    iM20965w -= iArr2[0];
                    iM20967y -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m20962v(iM20965w, iM20967y);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f18888z != null) {
                    int[] iArr3 = recyclerView3.f18827I0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m20964v1(iM20965w, iM20967y, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f18827I0;
                    int i13 = iArr4[0];
                    int i14 = iArr4[1];
                    iM20965w -= i13;
                    iM20967y -= i14;
                    AbstractC4070A abstractC4070A = recyclerView4.f18810A.f18979g;
                    if (abstractC4070A != null && !abstractC4070A.m20976g() && abstractC4070A.m20977h()) {
                        int iM20993c = RecyclerView.this.f18883w0.m20993c();
                        if (iM20993c == 0) {
                            abstractC4070A.m20985r();
                        } else if (abstractC4070A.m20975f() >= iM20993c) {
                            abstractC4070A.m20983p(iM20993c - 1);
                            abstractC4070A.m20979j(i13, i14);
                        } else {
                            abstractC4070A.m20979j(i13, i14);
                        }
                    }
                    i9 = i14;
                    i8 = i13;
                } else {
                    i8 = 0;
                    i9 = 0;
                }
                int i15 = iM20965w;
                int i16 = iM20967y;
                if (!RecyclerView.this.f18816D.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f18827I0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.m20900L(i8, i9, i15, i16, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f18827I0;
                int i17 = i15 - iArr6[0];
                int i18 = i16 - iArr6[1];
                if (i8 != 0 || i9 != 0) {
                    recyclerView6.m20905N(i8, i9);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z8 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i17 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i18 != 0));
                AbstractC4070A abstractC4070A2 = RecyclerView.this.f18810A.f18979g;
                if ((abstractC4070A2 == null || !abstractC4070A2.m20976g()) && z8) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i17 < 0) {
                            i10 = -currVelocity;
                        } else {
                            i10 = i17 > 0 ? currVelocity : 0;
                        }
                        if (i18 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i18 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.m20929a(i10, currVelocity);
                    }
                    if (RecyclerView.f18806Y0) {
                        RecyclerView.this.f18881v0.m21535b();
                    }
                } else {
                    m21005d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC4115h runnableC4115h = recyclerView7.f18879u0;
                    if (runnableC4115h != null) {
                        runnableC4115h.m21531f(recyclerView7, i8, i9);
                    }
                }
                if (Build.VERSION.SDK_INT >= 35) {
                    C4086k.m21104a(RecyclerView.this, Math.abs(overScroller.getCurrVelocity()));
                }
            }
            AbstractC4070A abstractC4070A3 = RecyclerView.this.f18810A.f18979g;
            if (abstractC4070A3 != null && abstractC4070A3.m20976g()) {
                abstractC4070A3.m20979j(0, 0);
            }
            this.f18926r = false;
            if (this.f18927s) {
                m21003c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.m20901L1(1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$F */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4075F {

        /* JADX INFO: renamed from: G */
        private static final List f18929G = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: E */
        RecyclerView f18934E;

        /* JADX INFO: renamed from: F */
        AbstractC4083h f18935F;

        /* JADX INFO: renamed from: n */
        public final View f18936n;

        /* JADX INFO: renamed from: o */
        WeakReference f18937o;

        /* JADX INFO: renamed from: w */
        int f18945w;

        /* JADX INFO: renamed from: p */
        int f18938p = -1;

        /* JADX INFO: renamed from: q */
        int f18939q = -1;

        /* JADX INFO: renamed from: r */
        long f18940r = -1;

        /* JADX INFO: renamed from: s */
        int f18941s = -1;

        /* JADX INFO: renamed from: t */
        int f18942t = -1;

        /* JADX INFO: renamed from: u */
        AbstractC4075F f18943u = null;

        /* JADX INFO: renamed from: v */
        AbstractC4075F f18944v = null;

        /* JADX INFO: renamed from: x */
        List f18946x = null;

        /* JADX INFO: renamed from: y */
        List f18947y = null;

        /* JADX INFO: renamed from: z */
        private int f18948z = 0;

        /* JADX INFO: renamed from: A */
        C4098w f18930A = null;

        /* JADX INFO: renamed from: B */
        boolean f18931B = false;

        /* JADX INFO: renamed from: C */
        private int f18932C = 0;

        /* JADX INFO: renamed from: D */
        int f18933D = -1;

        public AbstractC4075F(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f18936n = view;
        }

        /* JADX INFO: renamed from: h */
        private void m21008h() {
            if (this.f18946x == null) {
                ArrayList arrayList = new ArrayList();
                this.f18946x = arrayList;
                this.f18947y = Collections.unmodifiableList(arrayList);
            }
        }

        /* JADX INFO: renamed from: A */
        boolean m21009A() {
            return (this.f18945w & 2) != 0;
        }

        /* JADX INFO: renamed from: B */
        boolean m21010B() {
            return (this.f18945w & 2) != 0;
        }

        /* JADX INFO: renamed from: C */
        void m21011C(int i8, boolean z8) {
            if (this.f18939q == -1) {
                this.f18939q = this.f18938p;
            }
            if (this.f18942t == -1) {
                this.f18942t = this.f18938p;
            }
            if (z8) {
                this.f18942t += i8;
            }
            this.f18938p += i8;
            if (this.f18936n.getLayoutParams() != null) {
                ((C4093r) this.f18936n.getLayoutParams()).f18999c = true;
            }
        }

        /* JADX INFO: renamed from: D */
        void m21012D(RecyclerView recyclerView) {
            int i8 = this.f18933D;
            if (i8 != -1) {
                this.f18932C = i8;
            } else {
                this.f18932C = this.f18936n.getImportantForAccessibility();
            }
            recyclerView.m20969y1(this, 4);
        }

        /* JADX INFO: renamed from: E */
        void m21013E(RecyclerView recyclerView) {
            recyclerView.m20969y1(this, this.f18932C);
            this.f18932C = 0;
        }

        /* JADX INFO: renamed from: F */
        void m21014F() {
            if (RecyclerView.f18800S0 && m21046z()) {
                throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
            }
            this.f18945w = 0;
            this.f18938p = -1;
            this.f18939q = -1;
            this.f18940r = -1L;
            this.f18942t = -1;
            this.f18948z = 0;
            this.f18943u = null;
            this.f18944v = null;
            m21026e();
            this.f18932C = 0;
            this.f18933D = -1;
            RecyclerView.m20872t(this);
        }

        /* JADX INFO: renamed from: G */
        void m21015G() {
            if (this.f18939q == -1) {
                this.f18939q = this.f18938p;
            }
        }

        /* JADX INFO: renamed from: H */
        void m21016H(int i8, int i9) {
            this.f18945w = (i8 & i9) | (this.f18945w & (~i9));
        }

        /* JADX INFO: renamed from: I */
        public final void m21017I(boolean z8) {
            int i8 = this.f18948z;
            int i9 = z8 ? i8 - 1 : i8 + 1;
            this.f18948z = i9;
            if (i9 < 0) {
                this.f18948z = 0;
                if (RecyclerView.f18800S0) {
                    throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                }
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z8 && i9 == 1) {
                this.f18945w |= 16;
            } else if (z8 && i9 == 0) {
                this.f18945w &= -17;
            }
            if (RecyclerView.f18801T0) {
                Log.d("RecyclerView", "setIsRecyclable val:" + z8 + ":" + this);
            }
        }

        /* JADX INFO: renamed from: J */
        void m21018J(C4098w c4098w, boolean z8) {
            this.f18930A = c4098w;
            this.f18931B = z8;
        }

        /* JADX INFO: renamed from: K */
        boolean m21019K() {
            return (this.f18945w & 16) != 0;
        }

        /* JADX INFO: renamed from: L */
        boolean m21020L() {
            return (this.f18945w & 128) != 0;
        }

        /* JADX INFO: renamed from: M */
        void m21021M() {
            this.f18930A.m21271O(this);
        }

        /* JADX INFO: renamed from: N */
        boolean m21022N() {
            return (this.f18945w & 32) != 0;
        }

        /* JADX INFO: renamed from: b */
        void m21023b(Object obj) {
            if (obj == null) {
                m21024c(1024);
            } else if ((1024 & this.f18945w) == 0) {
                m21008h();
                this.f18946x.add(obj);
            }
        }

        /* JADX INFO: renamed from: c */
        void m21024c(int i8) {
            this.f18945w = i8 | this.f18945w;
        }

        /* JADX INFO: renamed from: d */
        void m21025d() {
            this.f18939q = -1;
            this.f18942t = -1;
        }

        /* JADX INFO: renamed from: e */
        void m21026e() {
            List list = this.f18946x;
            if (list != null) {
                list.clear();
            }
            this.f18945w &= -1025;
        }

        /* JADX INFO: renamed from: f */
        void m21027f() {
            this.f18945w &= -33;
        }

        /* JADX INFO: renamed from: g */
        void m21028g() {
            this.f18945w &= -257;
        }

        /* JADX INFO: renamed from: i */
        boolean m21029i() {
            return (this.f18945w & 16) == 0 && AbstractC1883a0.m8966I(this.f18936n);
        }

        /* JADX INFO: renamed from: j */
        void m21030j(int i8, int i9, boolean z8) {
            m21024c(8);
            m21011C(i9, z8);
            this.f18938p = i8;
        }

        /* JADX INFO: renamed from: k */
        public final int m21031k() {
            RecyclerView recyclerView = this.f18934E;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m20940j0(this);
        }

        /* JADX INFO: renamed from: l */
        public final int m21032l() {
            RecyclerView recyclerView;
            AbstractC4083h adapter;
            int iM20940j0;
            if (this.f18935F == null || (recyclerView = this.f18934E) == null || (adapter = recyclerView.getAdapter()) == null || (iM20940j0 = this.f18934E.m20940j0(this)) == -1) {
                return -1;
            }
            return adapter.m21080l(this.f18935F, this, iM20940j0);
        }

        /* JADX INFO: renamed from: m */
        public final long m21033m() {
            return this.f18940r;
        }

        /* JADX INFO: renamed from: n */
        public final int m21034n() {
            return this.f18941s;
        }

        /* JADX INFO: renamed from: o */
        public final int m21035o() {
            int i8 = this.f18942t;
            return i8 == -1 ? this.f18938p : i8;
        }

        /* JADX INFO: renamed from: p */
        public final int m21036p() {
            return this.f18939q;
        }

        /* JADX INFO: renamed from: q */
        List m21037q() {
            if ((this.f18945w & 1024) != 0) {
                return f18929G;
            }
            List list = this.f18946x;
            return (list == null || list.size() == 0) ? f18929G : this.f18947y;
        }

        /* JADX INFO: renamed from: r */
        boolean m21038r(int i8) {
            return (i8 & this.f18945w) != 0;
        }

        /* JADX INFO: renamed from: s */
        boolean m21039s() {
            return (this.f18945w & 512) != 0 || m21042v();
        }

        /* JADX INFO: renamed from: t */
        boolean m21040t() {
            return (this.f18936n.getParent() == null || this.f18936n.getParent() == this.f18934E) ? false : true;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f18938p + " id=" + this.f18940r + ", oldPos=" + this.f18939q + ", pLpos:" + this.f18942t);
            if (m21045y()) {
                sb.append(" scrap ");
                sb.append(this.f18931B ? "[changeScrap]" : "[attachedScrap]");
            }
            if (m21042v()) {
                sb.append(" invalid");
            }
            if (!m21041u()) {
                sb.append(" unbound");
            }
            if (m21010B()) {
                sb.append(" update");
            }
            if (m21044x()) {
                sb.append(" removed");
            }
            if (m21020L()) {
                sb.append(" ignored");
            }
            if (m21046z()) {
                sb.append(" tmpDetached");
            }
            if (!m21043w()) {
                sb.append(" not recyclable(" + this.f18948z + ")");
            }
            if (m21039s()) {
                sb.append(" undefined adapter position");
            }
            if (this.f18936n.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        /* JADX INFO: renamed from: u */
        boolean m21041u() {
            return (this.f18945w & 1) != 0;
        }

        /* JADX INFO: renamed from: v */
        boolean m21042v() {
            return (this.f18945w & 4) != 0;
        }

        /* JADX INFO: renamed from: w */
        public final boolean m21043w() {
            return (this.f18945w & 16) == 0 && !AbstractC1883a0.m8966I(this.f18936n);
        }

        /* JADX INFO: renamed from: x */
        boolean m21044x() {
            return (this.f18945w & 8) != 0;
        }

        /* JADX INFO: renamed from: y */
        boolean m21045y() {
            return this.f18930A != null;
        }

        /* JADX INFO: renamed from: z */
        boolean m21046z() {
            return (this.f18945w & 256) != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC4076a implements Runnable {
        RunnableC4076a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f18828J || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f18822G) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f18834M) {
                recyclerView2.f18832L = true;
            } else {
                recyclerView2.m20970z();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC4077b implements Runnable {
        RunnableC4077b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4089n abstractC4089n = RecyclerView.this.f18855e0;
            if (abstractC4089n != null) {
                abstractC4089n.mo21125u();
            }
            RecyclerView.this.f18815C0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class InterpolatorC4078c implements Interpolator {
        InterpolatorC4078c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f9) {
            float f10 = f9 - 1.0f;
            return (f10 * f10 * f10 * f10 * f10) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C4079d implements C4127t.b {
        C4079d() {
        }

        @Override // androidx.recyclerview.widget.C4127t.b
        /* JADX INFO: renamed from: a */
        public void mo21047a(AbstractC4075F abstractC4075F) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f18810A.m21212t1(abstractC4075F.f18936n, recyclerView.f18868p);
        }

        @Override // androidx.recyclerview.widget.C4127t.b
        /* JADX INFO: renamed from: b */
        public void mo21048b(AbstractC4075F abstractC4075F, AbstractC4089n.b bVar, AbstractC4089n.b bVar2) {
            RecyclerView.this.m20951n(abstractC4075F, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.C4127t.b
        /* JADX INFO: renamed from: c */
        public void mo21049c(AbstractC4075F abstractC4075F, AbstractC4089n.b bVar, AbstractC4089n.b bVar2) {
            RecyclerView.this.f18868p.m21271O(abstractC4075F);
            RecyclerView.this.m20955p(abstractC4075F, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.C4127t.b
        /* JADX INFO: renamed from: d */
        public void mo21050d(AbstractC4075F abstractC4075F, AbstractC4089n.b bVar, AbstractC4089n.b bVar2) {
            abstractC4075F.m21017I(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f18846S) {
                if (recyclerView.f18855e0.mo21107b(abstractC4075F, abstractC4075F, bVar, bVar2)) {
                    RecyclerView.this.m20928Z0();
                }
            } else if (recyclerView.f18855e0.mo21109d(abstractC4075F, bVar, bVar2)) {
                RecyclerView.this.m20928Z0();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C4080e implements InterfaceC1916p {
        C4080e() {
        }

        @Override // p135P.InterfaceC1916p
        /* JADX INFO: renamed from: a */
        public boolean mo9218a(float f9) {
            int i8;
            int i9;
            if (RecyclerView.this.f18810A.mo18225q()) {
                i9 = (int) f9;
                i8 = 0;
            } else if (RecyclerView.this.f18810A.mo18220p()) {
                i8 = (int) f9;
                i9 = 0;
            } else {
                i8 = 0;
                i9 = 0;
            }
            if (i8 == 0 && i9 == 0) {
                return false;
            }
            RecyclerView.this.m20904M1();
            return RecyclerView.this.m20938i0(i8, i9);
        }

        @Override // p135P.InterfaceC1916p
        /* JADX INFO: renamed from: b */
        public float mo9219b() {
            float f9;
            if (RecyclerView.this.f18810A.mo18225q()) {
                f9 = RecyclerView.this.f18873r0;
            } else {
                if (!RecyclerView.this.f18810A.mo18220p()) {
                    return 0.0f;
                }
                f9 = RecyclerView.this.f18871q0;
            }
            return -f9;
        }

        @Override // p135P.InterfaceC1916p
        /* JADX INFO: renamed from: c */
        public void mo9220c() {
            RecyclerView.this.m20904M1();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C4081f implements C4111d.b {
        C4081f() {
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: a */
        public View mo21051a(int i8) {
            return RecyclerView.this.getChildAt(i8);
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: b */
        public void mo21052b(View view) {
            AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(view);
            if (abstractC4075FM20863o0 != null) {
                abstractC4075FM20863o0.m21012D(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: c */
        public int mo21053c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: d */
        public void mo21054d() {
            int iMo21053c = mo21053c();
            for (int i8 = 0; i8 < iMo21053c; i8++) {
                View viewMo21051a = mo21051a(i8);
                RecyclerView.this.m20887E(viewMo21051a);
                viewMo21051a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: e */
        public int mo21055e(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: f */
        public AbstractC4075F mo21056f(View view) {
            return RecyclerView.m20863o0(view);
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: g */
        public void mo21057g(int i8) {
            View viewMo21051a = mo21051a(i8);
            if (viewMo21051a != null) {
                AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(viewMo21051a);
                if (abstractC4075FM20863o0 != null) {
                    if (abstractC4075FM20863o0.m21046z() && !abstractC4075FM20863o0.m21020L()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + abstractC4075FM20863o0 + RecyclerView.this.m20920U());
                    }
                    if (RecyclerView.f18801T0) {
                        Log.d("RecyclerView", "tmpDetach " + abstractC4075FM20863o0);
                    }
                    abstractC4075FM20863o0.m21024c(256);
                }
            } else if (RecyclerView.f18800S0) {
                throw new IllegalArgumentException("No view at offset " + i8 + RecyclerView.this.m20920U());
            }
            RecyclerView.this.detachViewFromParent(i8);
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: h */
        public void mo21058h(View view) {
            AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(view);
            if (abstractC4075FM20863o0 != null) {
                abstractC4075FM20863o0.m21013E(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: i */
        public void mo21059i(View view, int i8) {
            RecyclerView.this.addView(view, i8);
            RecyclerView.this.m20884D(view);
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: j */
        public void mo21060j(int i8) {
            View childAt = RecyclerView.this.getChildAt(i8);
            if (childAt != null) {
                RecyclerView.this.m20887E(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i8);
        }

        @Override // androidx.recyclerview.widget.C4111d.b
        /* JADX INFO: renamed from: k */
        public void mo21061k(View view, int i8, ViewGroup.LayoutParams layoutParams) {
            AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(view);
            if (abstractC4075FM20863o0 != null) {
                if (!abstractC4075FM20863o0.m21046z() && !abstractC4075FM20863o0.m21020L()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + abstractC4075FM20863o0 + RecyclerView.this.m20920U());
                }
                if (RecyclerView.f18801T0) {
                    Log.d("RecyclerView", "reAttach " + abstractC4075FM20863o0);
                }
                abstractC4075FM20863o0.m21028g();
            } else if (RecyclerView.f18800S0) {
                throw new IllegalArgumentException("No ViewHolder found for child: " + view + ", index: " + i8 + RecyclerView.this.m20920U());
            }
            RecyclerView.this.attachViewToParent(view, i8, layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C4082g implements C4108a.a {
        C4082g() {
        }

        @Override // androidx.recyclerview.widget.C4108a.a
        /* JADX INFO: renamed from: a */
        public void mo21062a(int i8, int i9) {
            RecyclerView.this.m20910P0(i8, i9);
            RecyclerView.this.f18889z0 = true;
        }

        @Override // androidx.recyclerview.widget.C4108a.a
        /* JADX INFO: renamed from: b */
        public void mo21063b(C4108a.b bVar) {
            m21070i(bVar);
        }

        @Override // androidx.recyclerview.widget.C4108a.a
        /* JADX INFO: renamed from: c */
        public void mo21064c(int i8, int i9, Object obj) {
            RecyclerView.this.m20911P1(i8, i9, obj);
            RecyclerView.this.f18811A0 = true;
        }

        @Override // androidx.recyclerview.widget.C4108a.a
        /* JADX INFO: renamed from: d */
        public void mo21065d(C4108a.b bVar) {
            m21070i(bVar);
        }

        @Override // androidx.recyclerview.widget.C4108a.a
        /* JADX INFO: renamed from: e */
        public AbstractC4075F mo21066e(int i8) {
            AbstractC4075F abstractC4075FM20935f0 = RecyclerView.this.m20935f0(i8, true);
            if (abstractC4075FM20935f0 == null) {
                return null;
            }
            if (!RecyclerView.this.f18874s.m21452n(abstractC4075FM20935f0.f18936n)) {
                return abstractC4075FM20935f0;
            }
            if (RecyclerView.f18801T0) {
                Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.C4108a.a
        /* JADX INFO: renamed from: f */
        public void mo21067f(int i8, int i9) {
            RecyclerView.this.m20913Q0(i8, i9, false);
            RecyclerView.this.f18889z0 = true;
        }

        @Override // androidx.recyclerview.widget.C4108a.a
        /* JADX INFO: renamed from: g */
        public void mo21068g(int i8, int i9) {
            RecyclerView.this.m20908O0(i8, i9);
            RecyclerView.this.f18889z0 = true;
        }

        @Override // androidx.recyclerview.widget.C4108a.a
        /* JADX INFO: renamed from: h */
        public void mo21069h(int i8, int i9) {
            RecyclerView.this.m20913Q0(i8, i9, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f18889z0 = true;
            recyclerView.f18883w0.f18908d += i9;
        }

        /* JADX INFO: renamed from: i */
        void m21070i(C4108a.b bVar) {
            int i8 = bVar.f19082a;
            if (i8 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f18810A.mo18170Y0(recyclerView, bVar.f19083b, bVar.f19085d);
                return;
            }
            if (i8 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f18810A.mo18182b1(recyclerView2, bVar.f19083b, bVar.f19085d);
            } else if (i8 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f18810A.mo20736d1(recyclerView3, bVar.f19083b, bVar.f19085d, bVar.f19084c);
            } else {
                if (i8 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f18810A.mo18179a1(recyclerView4, bVar.f19083b, bVar.f19085d, 1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4084i extends Observable {
        C4084i() {
        }

        /* JADX INFO: renamed from: a */
        public boolean m21093a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* JADX INFO: renamed from: b */
        public void m21094b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4085j) ((Observable) this).mObservers.get(size)).mo17598a();
            }
        }

        /* JADX INFO: renamed from: c */
        public void m21095c(int i8, int i9) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4085j) ((Observable) this).mObservers.get(size)).mo21102e(i8, i9, 1);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m21096d(int i8, int i9) {
            m21097e(i8, i9, null);
        }

        /* JADX INFO: renamed from: e */
        public void m21097e(int i8, int i9, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4085j) ((Observable) this).mObservers.get(size)).mo21101c(i8, i9, obj);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m21098f(int i8, int i9) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4085j) ((Observable) this).mObservers.get(size)).mo17599d(i8, i9);
            }
        }

        /* JADX INFO: renamed from: g */
        public void m21099g(int i8, int i9) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4085j) ((Observable) this).mObservers.get(size)).mo21103f(i8, i9);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class C4086k {
        /* JADX INFO: renamed from: a */
        public static void m21104a(View view, float f9) {
            try {
                view.setFrameContentVelocity(f9);
            } catch (LinkageError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC4087l {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4088m {
        /* JADX INFO: renamed from: a */
        protected abstract EdgeEffect mo21001a(RecyclerView recyclerView, int i8);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C4090o implements AbstractC4089n.a {
        C4090o() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4089n.a
        /* JADX INFO: renamed from: a */
        public void mo21127a(AbstractC4075F abstractC4075F) {
            abstractC4075F.m21017I(true);
            if (abstractC4075F.f18943u != null && abstractC4075F.f18944v == null) {
                abstractC4075F.f18943u = null;
            }
            abstractC4075F.f18944v = null;
            if (abstractC4075F.m21019K() || RecyclerView.this.m20944k1(abstractC4075F.f18936n) || !abstractC4075F.m21046z()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC4075F.f18936n, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$s */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4094s {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo21234a(int i8, int i9);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$t */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC4095t {
        /* JADX INFO: renamed from: a */
        void mo21235a(RecyclerView recyclerView, MotionEvent motionEvent);

        /* JADX INFO: renamed from: b */
        boolean mo21236b(RecyclerView recyclerView, MotionEvent motionEvent);

        /* JADX INFO: renamed from: c */
        void mo21237c(boolean z8);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$v */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4097v {

        /* JADX INFO: renamed from: a */
        SparseArray f19001a = new SparseArray();

        /* JADX INFO: renamed from: b */
        int f19002b = 0;

        /* JADX INFO: renamed from: c */
        Set f19003c = Collections.newSetFromMap(new IdentityHashMap());

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$v$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a {

            /* JADX INFO: renamed from: a */
            final ArrayList f19004a = new ArrayList();

            /* JADX INFO: renamed from: b */
            int f19005b = 5;

            /* JADX INFO: renamed from: c */
            long f19006c = 0;

            /* JADX INFO: renamed from: d */
            long f19007d = 0;

            a() {
            }
        }

        /* JADX INFO: renamed from: i */
        private a m21238i(int i8) {
            a aVar = (a) this.f19001a.get(i8);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f19001a.put(i8, aVar2);
            return aVar2;
        }

        /* JADX INFO: renamed from: a */
        void m21239a() {
            this.f19002b++;
        }

        /* JADX INFO: renamed from: b */
        void m21240b(AbstractC4083h abstractC4083h) {
            this.f19003c.add(abstractC4083h);
        }

        /* JADX INFO: renamed from: c */
        public void m21241c() {
            for (int i8 = 0; i8 < this.f19001a.size(); i8++) {
                a aVar = (a) this.f19001a.valueAt(i8);
                ArrayList arrayList = aVar.f19004a;
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList.get(i9);
                    i9++;
                    AbstractC2503a.m11955a(((AbstractC4075F) obj).f18936n);
                }
                aVar.f19004a.clear();
            }
        }

        /* JADX INFO: renamed from: d */
        void m21242d() {
            this.f19002b--;
        }

        /* JADX INFO: renamed from: e */
        void m21243e(AbstractC4083h abstractC4083h, boolean z8) {
            this.f19003c.remove(abstractC4083h);
            if (this.f19003c.size() != 0 || z8) {
                return;
            }
            for (int i8 = 0; i8 < this.f19001a.size(); i8++) {
                SparseArray sparseArray = this.f19001a;
                ArrayList arrayList = ((a) sparseArray.get(sparseArray.keyAt(i8))).f19004a;
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    AbstractC2503a.m11955a(((AbstractC4075F) arrayList.get(i9)).f18936n);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        void m21244f(int i8, long j8) {
            a aVarM21238i = m21238i(i8);
            aVarM21238i.f19007d = m21249l(aVarM21238i.f19007d, j8);
        }

        /* JADX INFO: renamed from: g */
        void m21245g(int i8, long j8) {
            a aVarM21238i = m21238i(i8);
            aVarM21238i.f19006c = m21249l(aVarM21238i.f19006c, j8);
        }

        /* JADX INFO: renamed from: h */
        public AbstractC4075F m21246h(int i8) {
            a aVar = (a) this.f19001a.get(i8);
            if (aVar == null || aVar.f19004a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = aVar.f19004a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((AbstractC4075F) arrayList.get(size)).m21040t()) {
                    return (AbstractC4075F) arrayList.remove(size);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: j */
        void m21247j(AbstractC4083h abstractC4083h, AbstractC4083h abstractC4083h2, boolean z8) {
            if (abstractC4083h != null) {
                m21242d();
            }
            if (!z8 && this.f19002b == 0) {
                m21241c();
            }
            if (abstractC4083h2 != null) {
                m21239a();
            }
        }

        /* JADX INFO: renamed from: k */
        public void m21248k(AbstractC4075F abstractC4075F) {
            int iM21034n = abstractC4075F.m21034n();
            ArrayList arrayList = m21238i(iM21034n).f19004a;
            if (((a) this.f19001a.get(iM21034n)).f19005b <= arrayList.size()) {
                AbstractC2503a.m11955a(abstractC4075F.f18936n);
            } else {
                if (RecyclerView.f18800S0 && arrayList.contains(abstractC4075F)) {
                    throw new IllegalArgumentException("this scrap item already exists");
                }
                abstractC4075F.m21014F();
                arrayList.add(abstractC4075F);
            }
        }

        /* JADX INFO: renamed from: l */
        long m21249l(long j8, long j9) {
            return j8 == 0 ? j9 : ((j8 / 4) * 3) + (j9 / 4);
        }

        /* JADX INFO: renamed from: m */
        public void m21250m(int i8, int i9) {
            a aVarM21238i = m21238i(i8);
            aVarM21238i.f19005b = i9;
            ArrayList arrayList = aVarM21238i.f19004a;
            while (arrayList.size() > i9) {
                arrayList.remove(arrayList.size() - 1);
            }
        }

        /* JADX INFO: renamed from: n */
        boolean m21251n(int i8, long j8, long j9) {
            long j10 = m21238i(i8).f19007d;
            return j10 == 0 || j8 + j10 < j9;
        }

        /* JADX INFO: renamed from: o */
        boolean m21252o(int i8, long j8, long j9) {
            long j10 = m21238i(i8).f19006c;
            return j10 == 0 || j8 + j10 < j9;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$x */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC4099x {
        /* JADX INFO: renamed from: a */
        void mo18584a(AbstractC4075F abstractC4075F);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$y */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C4100y extends AbstractC4085j {
        C4100y() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4085j
        /* JADX INFO: renamed from: a */
        public void mo17598a() {
            RecyclerView.this.m20956q(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f18883w0.f18911g = true;
            recyclerView.m20931c1(true);
            if (RecyclerView.this.f18872r.m21427p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4085j
        /* JADX INFO: renamed from: c */
        public void mo21101c(int i8, int i9, Object obj) {
            RecyclerView.this.m20956q(null);
            if (RecyclerView.this.f18872r.m21429r(i8, i9, obj)) {
                m21297g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4085j
        /* JADX INFO: renamed from: d */
        public void mo17599d(int i8, int i9) {
            RecyclerView.this.m20956q(null);
            if (RecyclerView.this.f18872r.m21430s(i8, i9)) {
                m21297g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4085j
        /* JADX INFO: renamed from: e */
        public void mo21102e(int i8, int i9, int i10) {
            RecyclerView.this.m20956q(null);
            if (RecyclerView.this.f18872r.m21431t(i8, i9, i10)) {
                m21297g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4085j
        /* JADX INFO: renamed from: f */
        public void mo21103f(int i8, int i9) {
            RecyclerView.this.m20956q(null);
            if (RecyclerView.this.f18872r.m21432u(i8, i9)) {
                m21297g();
            }
        }

        /* JADX INFO: renamed from: g */
        void m21297g() {
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f18824H && recyclerView.f18822G) {
                AbstractC1883a0.m8979V(recyclerView, recyclerView.f18880v);
            } else {
                recyclerView.f18840P = true;
                recyclerView.requestLayout();
            }
        }
    }

    static {
        Class cls = Integer.TYPE;
        f18807Z0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f18808a1 = new InterpolatorC4078c();
        f18809b1 = new C4072C();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2104a.f9053a);
    }

    /* JADX INFO: renamed from: A */
    private void m20829A(Context context, String str, AttributeSet attributeSet, int i8, int i9) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strM20868r0 = m20868r0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strM20868r0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC4092q.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f18807Z0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i8), Integer.valueOf(i9)};
                } catch (NoSuchMethodException e9) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e10) {
                        e10.initCause(e9);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strM20868r0, e10);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((AbstractC4092q) constructor.newInstance(objArr));
            } catch (ClassCastException e11) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strM20868r0, e11);
            } catch (ClassNotFoundException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strM20868r0, e12);
            } catch (IllegalAccessException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strM20868r0, e13);
            } catch (InstantiationException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM20868r0, e14);
            } catch (InvocationTargetException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM20868r0, e15);
            }
        }
    }

    /* JADX INFO: renamed from: A0 */
    private void m20830A0() {
        this.f18874s = new C4111d(new C4081f());
    }

    /* JADX INFO: renamed from: C */
    private boolean m20831C(int i8, int i9) {
        m20844Z(this.f18819E0);
        int[] iArr = this.f18819E0;
        return (iArr[0] == i8 && iArr[1] == i9) ? false : true;
    }

    /* JADX INFO: renamed from: F */
    private void m20832F() {
        int i8 = this.f18838O;
        this.f18838O = 0;
        if (i8 == 0 || !m20888E0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        AbstractC2008b.m9472b(accessibilityEventObtain, i8);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    /* JADX INFO: renamed from: H */
    private void m20833H() {
        this.f18883w0.m20991a(1);
        m20922V(this.f18883w0);
        this.f18883w0.f18914j = false;
        m20893G1();
        this.f18876t.m21628f();
        m20919T0();
        m20849b1();
        m20871s1();
        C4071B c4071b = this.f18883w0;
        c4071b.f18913i = c4071b.f18915k && this.f18811A0;
        this.f18811A0 = false;
        this.f18889z0 = false;
        c4071b.f18912h = c4071b.f18916l;
        c4071b.f18910f = this.f18888z.mo5153m();
        m20844Z(this.f18819E0);
        if (this.f18883w0.f18915k) {
            int iM21447g = this.f18874s.m21447g();
            for (int i8 = 0; i8 < iM21447g; i8++) {
                AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21446f(i8));
                if (!abstractC4075FM20863o0.m21020L() && (!abstractC4075FM20863o0.m21042v() || this.f18888z.m21082q())) {
                    this.f18876t.m21627e(abstractC4075FM20863o0, this.f18855e0.m21124t(this.f18883w0, abstractC4075FM20863o0, AbstractC4089n.m21105e(abstractC4075FM20863o0), abstractC4075FM20863o0.m21037q()));
                    if (this.f18883w0.f18913i && abstractC4075FM20863o0.m21009A() && !abstractC4075FM20863o0.m21044x() && !abstractC4075FM20863o0.m21020L() && !abstractC4075FM20863o0.m21042v()) {
                        this.f18876t.m21625c(m20943k0(abstractC4075FM20863o0), abstractC4075FM20863o0);
                    }
                }
            }
        }
        if (this.f18883w0.f18916l) {
            m20959t1();
            C4071B c4071b2 = this.f18883w0;
            boolean z8 = c4071b2.f18911g;
            c4071b2.f18911g = false;
            this.f18810A.mo18190e1(this.f18868p, c4071b2);
            this.f18883w0.f18911g = z8;
            for (int i9 = 0; i9 < this.f18874s.m21447g(); i9++) {
                AbstractC4075F abstractC4075FM20863o1 = m20863o0(this.f18874s.m21446f(i9));
                if (!abstractC4075FM20863o1.m21020L() && !this.f18876t.m21631i(abstractC4075FM20863o1)) {
                    int iM21105e = AbstractC4089n.m21105e(abstractC4075FM20863o1);
                    boolean zM21038r = abstractC4075FM20863o1.m21038r(8192);
                    if (!zM21038r) {
                        iM21105e |= 4096;
                    }
                    AbstractC4089n.b bVarM21124t = this.f18855e0.m21124t(this.f18883w0, abstractC4075FM20863o1, iM21105e, abstractC4075FM20863o1.m21037q());
                    if (zM21038r) {
                        m20934e1(abstractC4075FM20863o1, bVarM21124t);
                    } else {
                        this.f18876t.m21623a(abstractC4075FM20863o1, bVarM21124t);
                    }
                }
            }
            m20960u();
        } else {
            m20960u();
        }
        m20921U0();
        m20899K1(false);
        this.f18883w0.f18909e = 2;
    }

    /* JADX INFO: renamed from: H0 */
    private boolean m20834H0(View view, View view2, int i8) {
        int i9;
        if (view2 == null || view2 == this || view2 == view || m20924W(view2) == null) {
            return false;
        }
        if (view == null || m20924W(view) == null) {
            return true;
        }
        this.f18882w.set(0, 0, view.getWidth(), view.getHeight());
        this.f18884x.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f18882w);
        offsetDescendantRectToMyCoords(view2, this.f18884x);
        byte b9 = -1;
        int i10 = this.f18810A.m21185e0() == 1 ? -1 : 1;
        Rect rect = this.f18882w;
        int i11 = rect.left;
        Rect rect2 = this.f18884x;
        int i12 = rect2.left;
        if ((i11 < i12 || rect.right <= i12) && rect.right < rect2.right) {
            i9 = 1;
        } else {
            int i13 = rect.right;
            int i14 = rect2.right;
            i9 = ((i13 > i14 || i11 >= i14) && i11 > i12) ? -1 : 0;
        }
        int i15 = rect.top;
        int i16 = rect2.top;
        if ((i15 < i16 || rect.bottom <= i16) && rect.bottom < rect2.bottom) {
            b9 = 1;
        } else {
            int i17 = rect.bottom;
            int i18 = rect2.bottom;
            if ((i17 <= i18 && i15 < i18) || i15 <= i16) {
                b9 = 0;
            }
        }
        if (i8 == 1) {
            return b9 < 0 || (b9 == 0 && i9 * i10 < 0);
        }
        if (i8 == 2) {
            return b9 > 0 || (b9 == 0 && i9 * i10 > 0);
        }
        if (i8 == 17) {
            return i9 < 0;
        }
        if (i8 == 33) {
            return b9 < 0;
        }
        if (i8 == 66) {
            return i9 > 0;
        }
        if (i8 == 130) {
            return b9 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i8 + m20920U());
    }

    /* JADX INFO: renamed from: I */
    private void m20835I() {
        m20893G1();
        m20919T0();
        this.f18883w0.m20991a(6);
        this.f18872r.m21422j();
        this.f18883w0.f18910f = this.f18888z.mo5153m();
        this.f18883w0.f18908d = 0;
        if (this.f18870q != null && this.f18888z.m21078j()) {
            Parcelable parcelable = this.f18870q.f19017p;
            if (parcelable != null) {
                this.f18810A.mo18206j1(parcelable);
            }
            this.f18870q = null;
        }
        C4071B c4071b = this.f18883w0;
        c4071b.f18912h = false;
        this.f18810A.mo18190e1(this.f18868p, c4071b);
        C4071B c4071b2 = this.f18883w0;
        c4071b2.f18911g = false;
        c4071b2.f18915k = c4071b2.f18915k && this.f18855e0 != null;
        c4071b2.f18909e = 4;
        m20921U0();
        m20899K1(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I1 */
    private void m20836I1(int i8) {
        boolean zMo18220p = this.f18810A.mo18220p();
        int i9 = zMo18220p;
        if (this.f18810A.mo18225q()) {
            i9 = (zMo18220p ? 1 : 0) | 2;
        }
        m20894H1(i9, i8);
    }

    /* JADX INFO: renamed from: J */
    private void m20837J() {
        RecyclerView recyclerView;
        this.f18883w0.m20991a(4);
        m20893G1();
        m20919T0();
        C4071B c4071b = this.f18883w0;
        c4071b.f18909e = 1;
        if (c4071b.f18915k) {
            for (int iM21447g = this.f18874s.m21447g() - 1; iM21447g >= 0; iM21447g--) {
                AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21446f(iM21447g));
                if (!abstractC4075FM20863o0.m21020L()) {
                    long jM20943k0 = m20943k0(abstractC4075FM20863o0);
                    AbstractC4089n.b bVarM21123s = this.f18855e0.m21123s(this.f18883w0, abstractC4075FM20863o0);
                    AbstractC4075F abstractC4075FM21629g = this.f18876t.m21629g(jM20943k0);
                    if (abstractC4075FM21629g == null || abstractC4075FM21629g.m21020L()) {
                        this.f18876t.m21626d(abstractC4075FM20863o0, bVarM21123s);
                    } else {
                        boolean zM21630h = this.f18876t.m21630h(abstractC4075FM21629g);
                        boolean zM21630h2 = this.f18876t.m21630h(abstractC4075FM20863o0);
                        if (zM21630h && abstractC4075FM21629g == abstractC4075FM20863o0) {
                            this.f18876t.m21626d(abstractC4075FM20863o0, bVarM21123s);
                        } else {
                            AbstractC4089n.b bVarM21635n = this.f18876t.m21635n(abstractC4075FM21629g);
                            this.f18876t.m21626d(abstractC4075FM20863o0, bVarM21123s);
                            AbstractC4089n.b bVarM21634m = this.f18876t.m21634m(abstractC4075FM20863o0);
                            if (bVarM21635n == null) {
                                m20874u0(jM20943k0, abstractC4075FM20863o0, abstractC4075FM21629g);
                            } else {
                                m20862o(abstractC4075FM21629g, abstractC4075FM20863o0, bVarM21635n, bVarM21634m, zM21630h, zM21630h2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f18876t.m21636o(recyclerView.f18841P0);
        } else {
            recyclerView = this;
        }
        recyclerView.f18810A.m21210s1(recyclerView.f18868p);
        C4071B c4071b2 = recyclerView.f18883w0;
        c4071b2.f18907c = c4071b2.f18910f;
        recyclerView.f18846S = false;
        recyclerView.f18847T = false;
        c4071b2.f18915k = false;
        c4071b2.f18916l = false;
        recyclerView.f18810A.f18980h = false;
        ArrayList arrayList = recyclerView.f18868p.f19009b;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC4092q abstractC4092q = recyclerView.f18810A;
        if (abstractC4092q.f18986n) {
            abstractC4092q.f18985m = 0;
            abstractC4092q.f18986n = false;
            recyclerView.f18868p.m21272P();
        }
        recyclerView.f18810A.mo18194f1(recyclerView.f18883w0);
        m20921U0();
        m20899K1(false);
        recyclerView.f18876t.m21628f();
        int[] iArr = recyclerView.f18819E0;
        if (m20831C(iArr[0], iArr[1])) {
            m20905N(0, 0);
        }
        m20855f1();
        m20867q1();
    }

    /* JADX INFO: renamed from: J1 */
    private boolean m20838J1(MotionEvent motionEvent) {
        boolean z8;
        EdgeEffect edgeEffect = this.f18851a0;
        if (edgeEffect == null || AbstractC3482c.m15966b(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z8 = false;
        } else {
            AbstractC3482c.m15968d(this.f18851a0, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z8 = true;
        }
        EdgeEffect edgeEffect2 = this.f18853c0;
        if (edgeEffect2 != null && AbstractC3482c.m15966b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            AbstractC3482c.m15968d(this.f18853c0, 0.0f, motionEvent.getY() / getHeight());
            z8 = true;
        }
        EdgeEffect edgeEffect3 = this.f18852b0;
        if (edgeEffect3 != null && AbstractC3482c.m15966b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            AbstractC3482c.m15968d(this.f18852b0, 0.0f, motionEvent.getX() / getWidth());
            z8 = true;
        }
        EdgeEffect edgeEffect4 = this.f18854d0;
        if (edgeEffect4 == null || AbstractC3482c.m15966b(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z8;
        }
        AbstractC3482c.m15968d(this.f18854d0, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* JADX INFO: renamed from: L0 */
    private void m20839L0(int i8, int i9, MotionEvent motionEvent, int i10) {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f18834M) {
            return;
        }
        int[] iArr = this.f18827I0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zMo18220p = abstractC4092q.mo18220p();
        boolean zMo18225q = this.f18810A.mo18225q();
        int i11 = zMo18225q ? (zMo18220p ? 1 : 0) | 2 : zMo18220p ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iM20860h1 = i8 - m20860h1(i8, height);
        int iM20861i1 = i9 - m20861i1(i9, width);
        m20894H1(i11, i10);
        if (m20897K(zMo18220p ? iM20860h1 : 0, zMo18225q ? iM20861i1 : 0, this.f18827I0, this.f18823G0, i10)) {
            int[] iArr2 = this.f18827I0;
            iM20860h1 -= iArr2[0];
            iM20861i1 -= iArr2[1];
        }
        m20961u1(zMo18220p ? iM20860h1 : 0, zMo18225q ? iM20861i1 : 0, motionEvent, i10);
        RunnableC4115h runnableC4115h = this.f18879u0;
        if (runnableC4115h != null && (iM20860h1 != 0 || iM20861i1 != 0)) {
            runnableC4115h.m21531f(this, iM20860h1, iM20861i1);
        }
        m20901L1(i10);
    }

    /* JADX INFO: renamed from: N1 */
    private void m20840N1() {
        this.f18877t0.m21007f();
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            abstractC4092q.m21176S1();
        }
    }

    /* JADX INFO: renamed from: P */
    private boolean m20841P(MotionEvent motionEvent) {
        InterfaceC4095t interfaceC4095t = this.f18820F;
        if (interfaceC4095t == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return m20843Y(motionEvent);
        }
        interfaceC4095t.mo21235a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f18820F = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: W0 */
    private void m20842W0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f18857g0) {
            int i8 = actionIndex == 0 ? 1 : 0;
            this.f18857g0 = motionEvent.getPointerId(i8);
            int x8 = (int) (motionEvent.getX(i8) + 0.5f);
            this.f18861k0 = x8;
            this.f18859i0 = x8;
            int y8 = (int) (motionEvent.getY(i8) + 0.5f);
            this.f18862l0 = y8;
            this.f18860j0 = y8;
        }
    }

    /* JADX INFO: renamed from: Y */
    private boolean m20843Y(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f18818E.size();
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC4095t interfaceC4095t = (InterfaceC4095t) this.f18818E.get(i8);
            if (interfaceC4095t.mo21236b(this, motionEvent) && action != 3) {
                this.f18820F = interfaceC4095t;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Z */
    private void m20844Z(int[] iArr) {
        int iM21447g = this.f18874s.m21447g();
        if (iM21447g == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i8 = Integer.MAX_VALUE;
        int i9 = Integer.MIN_VALUE;
        for (int i10 = 0; i10 < iM21447g; i10++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21446f(i10));
            if (!abstractC4075FM20863o0.m21020L()) {
                int iM21035o = abstractC4075FM20863o0.m21035o();
                if (iM21035o < i8) {
                    i8 = iM21035o;
                }
                if (iM21035o > i9) {
                    i9 = iM21035o;
                }
            }
        }
        iArr[0] = i8;
        iArr[1] = i9;
    }

    /* JADX INFO: renamed from: a0 */
    static RecyclerView m20845a0(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            RecyclerView recyclerViewM20845a0 = m20845a0(viewGroup.getChildAt(i8));
            if (recyclerViewM20845a0 != null) {
                return recyclerViewM20845a0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a1 */
    private boolean m20846a1() {
        return this.f18855e0 != null && this.f18810A.mo18152T1();
    }

    /* JADX INFO: renamed from: b0 */
    private View m20848b0() {
        AbstractC4075F abstractC4075FM20930c0;
        C4071B c4071b = this.f18883w0;
        int i8 = c4071b.f18917m;
        if (i8 == -1) {
            i8 = 0;
        }
        int iM20993c = c4071b.m20993c();
        for (int i9 = i8; i9 < iM20993c; i9++) {
            AbstractC4075F abstractC4075FM20930c1 = m20930c0(i9);
            if (abstractC4075FM20930c1 == null) {
                break;
            }
            if (abstractC4075FM20930c1.f18936n.hasFocusable()) {
                return abstractC4075FM20930c1.f18936n;
            }
        }
        int iMin = Math.min(iM20993c, i8);
        do {
            iMin--;
            if (iMin < 0 || (abstractC4075FM20930c0 = m20930c0(iMin)) == null) {
                return null;
            }
        } while (!abstractC4075FM20930c0.f18936n.hasFocusable());
        return abstractC4075FM20930c0.f18936n;
    }

    /* JADX INFO: renamed from: b1 */
    private void m20849b1() {
        boolean z8;
        if (this.f18846S) {
            this.f18872r.m21435y();
            if (this.f18847T) {
                this.f18810A.mo18174Z0(this);
            }
        }
        if (m20846a1()) {
            this.f18872r.m21433w();
        } else {
            this.f18872r.m21422j();
        }
        boolean z9 = this.f18889z0 || this.f18811A0;
        this.f18883w0.f18915k = this.f18828J && this.f18855e0 != null && ((z8 = this.f18846S) || z9 || this.f18810A.f18980h) && (!z8 || this.f18888z.m21082q());
        C4071B c4071b = this.f18883w0;
        c4071b.f18916l = c4071b.f18915k && z9 && !this.f18846S && m20846a1();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX INFO: renamed from: d1 */
    private void m20852d1(float f9, float f10, float f11, float f12) {
        boolean z8;
        boolean z9 = true;
        if (f10 >= 0.0f) {
            if (f10 > 0.0f) {
                m20916S();
                AbstractC3482c.m15968d(this.f18853c0, f10 / getWidth(), f11 / getHeight());
            } else {
                z8 = false;
            }
            if (f12 < 0.0f) {
                m20918T();
                AbstractC3482c.m15968d(this.f18852b0, (-f12) / getHeight(), f9 / getWidth());
            } else if (f12 > 0.0f) {
                m20912Q();
                AbstractC3482c.m15968d(this.f18854d0, f12 / getHeight(), 1.0f - (f9 / getWidth()));
            } else {
                z9 = z8;
            }
            if (z9 && f10 == 0.0f && f12 == 0.0f) {
                return;
            }
            postInvalidateOnAnimation();
        }
        m20914R();
        AbstractC3482c.m15968d(this.f18851a0, (-f10) / getWidth(), 1.0f - (f11 / getHeight()));
        z8 = true;
        if (f12 < 0.0f) {
            m20918T();
            AbstractC3482c.m15968d(this.f18852b0, (-f12) / getHeight(), f9 / getWidth());
        } else if (f12 > 0.0f) {
            m20912Q();
            AbstractC3482c.m15968d(this.f18854d0, f12 / getHeight(), 1.0f - (f9 / getWidth()));
        } else {
            z9 = z8;
        }
        if (z9) {
        }
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: f1 */
    private void m20855f1() {
        View viewFindViewById;
        if (!this.f18875s0 || this.f18888z == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            if (!this.f18874s.m21452n(getFocusedChild())) {
                return;
            }
        }
        View viewM20848b0 = null;
        AbstractC4075F abstractC4075FM20932d0 = (this.f18883w0.f18918n == -1 || !this.f18888z.m21082q()) ? null : m20932d0(this.f18883w0.f18918n);
        if (abstractC4075FM20932d0 != null && !this.f18874s.m21452n(abstractC4075FM20932d0.f18936n) && abstractC4075FM20932d0.f18936n.hasFocusable()) {
            viewM20848b0 = abstractC4075FM20932d0.f18936n;
        } else if (this.f18874s.m21447g() > 0) {
            viewM20848b0 = m20848b0();
        }
        if (viewM20848b0 != null) {
            int i8 = this.f18883w0.f18919o;
            if (i8 != -1 && (viewFindViewById = viewM20848b0.findViewById(i8)) != null && viewFindViewById.isFocusable()) {
                viewM20848b0 = viewFindViewById;
            }
            viewM20848b0.requestFocus();
        }
    }

    /* JADX INFO: renamed from: g1 */
    private void m20857g1() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f18851a0;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f18851a0.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f18852b0;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f18852b0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f18853c0;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f18853c0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f18854d0;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f18854d0.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    private C1837D getScrollingChildHelper() {
        if (this.f18821F0 == null) {
            this.f18821F0 = new C1837D(this);
        }
        return this.f18821F0;
    }

    /* JADX INFO: renamed from: h */
    private void m20858h(AbstractC4075F abstractC4075F) {
        View view = abstractC4075F.f18936n;
        boolean z8 = view.getParent() == this;
        this.f18868p.m21271O(m20952n0(view));
        if (abstractC4075F.m21046z()) {
            this.f18874s.m21443c(view, -1, view.getLayoutParams(), true);
        } else if (z8) {
            this.f18874s.m21450k(view);
        } else {
            this.f18874s.m21442b(view, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8  */
    /* JADX INFO: renamed from: h0 */
    private boolean m20859h0(int i8, int i9, int i10, int i11) {
        int iMax;
        int i12;
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f18834M) {
            return false;
        }
        boolean zMo18220p = abstractC4092q.mo18220p();
        boolean zMo18225q = this.f18810A.mo18225q();
        if (!zMo18220p || Math.abs(i8) < i10) {
            i8 = 0;
        }
        if (!zMo18225q || Math.abs(i9) < i10) {
            i9 = 0;
        }
        if (i8 == 0 && i9 == 0) {
            return false;
        }
        if (i8 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.f18851a0;
            if (edgeEffect == null || AbstractC3482c.m15966b(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.f18853c0;
                if (edgeEffect2 == null || AbstractC3482c.m15966b(edgeEffect2) == 0.0f) {
                    iMax = 0;
                } else if (m20879z1(this.f18853c0, i8, getWidth())) {
                    this.f18853c0.onAbsorb(i8);
                    i8 = 0;
                }
            } else {
                int i13 = -i8;
                if (m20879z1(this.f18851a0, i13, getWidth())) {
                    this.f18851a0.onAbsorb(i13);
                    i8 = 0;
                }
            }
            iMax = i8;
            i8 = 0;
        }
        if (i9 == 0) {
            i12 = i9;
            i9 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.f18852b0;
            if (edgeEffect3 == null || AbstractC3482c.m15966b(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.f18854d0;
                if (edgeEffect4 == null || AbstractC3482c.m15966b(edgeEffect4) == 0.0f) {
                    i12 = i9;
                    i9 = 0;
                } else if (m20879z1(this.f18854d0, i9, getHeight())) {
                    this.f18854d0.onAbsorb(i9);
                    i9 = 0;
                }
            } else {
                int i14 = -i9;
                if (m20879z1(this.f18852b0, i14, getHeight())) {
                    this.f18852b0.onAbsorb(i14);
                    i9 = 0;
                }
            }
            i12 = 0;
        }
        if (iMax != 0 || i9 != 0) {
            int i15 = -i11;
            iMax = Math.max(i15, Math.min(iMax, i11));
            i9 = Math.max(i15, Math.min(i9, i11));
            m20836I1(1);
            this.f18877t0.m21004b(iMax, i9);
        }
        if (i8 == 0 && i12 == 0) {
            return (iMax == 0 && i9 == 0) ? false : true;
        }
        float f9 = i8;
        float f10 = i12;
        if (!dispatchNestedPreFling(f9, f10)) {
            boolean z8 = zMo18220p || zMo18225q;
            dispatchNestedFling(f9, f10, z8);
            AbstractC4094s abstractC4094s = this.f18865n0;
            if (abstractC4094s != null && abstractC4094s.mo21234a(i8, i12)) {
                return true;
            }
            if (z8) {
                m20836I1(1);
                int i16 = -i11;
                this.f18877t0.m21004b(Math.max(i16, Math.min(i8, i11)), Math.max(i16, Math.min(i12, i11)));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h1 */
    private int m20860h1(int i8, float f9) {
        float height = f9 / getHeight();
        float width = i8 / getWidth();
        EdgeEffect edgeEffect = this.f18851a0;
        float f10 = 0.0f;
        if (edgeEffect == null || AbstractC3482c.m15966b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f18853c0;
            if (edgeEffect2 != null && AbstractC3482c.m15966b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f18853c0.onRelease();
                } else {
                    float fM15968d = AbstractC3482c.m15968d(this.f18853c0, width, height);
                    if (AbstractC3482c.m15966b(this.f18853c0) == 0.0f) {
                        this.f18853c0.onRelease();
                    }
                    f10 = fM15968d;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f18851a0.onRelease();
            } else {
                float f11 = -AbstractC3482c.m15968d(this.f18851a0, -width, 1.0f - height);
                if (AbstractC3482c.m15966b(this.f18851a0) == 0.0f) {
                    this.f18851a0.onRelease();
                }
                f10 = f11;
            }
            invalidate();
        }
        return Math.round(f10 * getWidth());
    }

    /* JADX INFO: renamed from: i1 */
    private int m20861i1(int i8, float f9) {
        float width = f9 / getWidth();
        float height = i8 / getHeight();
        EdgeEffect edgeEffect = this.f18852b0;
        float f10 = 0.0f;
        if (edgeEffect == null || AbstractC3482c.m15966b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f18854d0;
            if (edgeEffect2 != null && AbstractC3482c.m15966b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f18854d0.onRelease();
                } else {
                    float fM15968d = AbstractC3482c.m15968d(this.f18854d0, height, 1.0f - width);
                    if (AbstractC3482c.m15966b(this.f18854d0) == 0.0f) {
                        this.f18854d0.onRelease();
                    }
                    f10 = fM15968d;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f18852b0.onRelease();
            } else {
                float f11 = -AbstractC3482c.m15968d(this.f18852b0, -height, width);
                if (AbstractC3482c.m15966b(this.f18852b0) == 0.0f) {
                    this.f18852b0.onRelease();
                }
                f10 = f11;
            }
            invalidate();
        }
        return Math.round(f10 * getHeight());
    }

    /* JADX INFO: renamed from: o */
    private void m20862o(AbstractC4075F abstractC4075F, AbstractC4075F abstractC4075F2, AbstractC4089n.b bVar, AbstractC4089n.b bVar2, boolean z8, boolean z9) {
        abstractC4075F.m21017I(false);
        if (z8) {
            m20858h(abstractC4075F);
        }
        if (abstractC4075F != abstractC4075F2) {
            if (z9) {
                m20858h(abstractC4075F2);
            }
            abstractC4075F.f18943u = abstractC4075F2;
            m20858h(abstractC4075F);
            this.f18868p.m21271O(abstractC4075F);
            abstractC4075F2.m21017I(false);
            abstractC4075F2.f18944v = abstractC4075F;
        }
        if (this.f18855e0.mo21107b(abstractC4075F, abstractC4075F2, bVar, bVar2)) {
            m20928Z0();
        }
    }

    /* JADX INFO: renamed from: o0 */
    static AbstractC4075F m20863o0(View view) {
        if (view == null) {
            return null;
        }
        return ((C4093r) view.getLayoutParams()).f18997a;
    }

    /* JADX INFO: renamed from: p0 */
    static void m20864p0(View view, Rect rect) {
        C4093r c4093r = (C4093r) view.getLayoutParams();
        Rect rect2 = c4093r.f18998b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c4093r).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c4093r).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c4093r).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c4093r).bottomMargin);
    }

    /* JADX INFO: renamed from: p1 */
    private void m20865p1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f18882w.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C4093r) {
            C4093r c4093r = (C4093r) layoutParams;
            if (!c4093r.f18999c) {
                Rect rect = c4093r.f18998b;
                Rect rect2 = this.f18882w;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f18882w);
            offsetRectIntoDescendantCoords(view, this.f18882w);
        }
        this.f18810A.mo21221z1(this, view, this.f18882w, !this.f18828J, view2 == null);
    }

    /* JADX INFO: renamed from: q0 */
    private int m20866q0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    /* JADX INFO: renamed from: q1 */
    private void m20867q1() {
        C4071B c4071b = this.f18883w0;
        c4071b.f18918n = -1L;
        c4071b.f18917m = -1;
        c4071b.f18919o = -1;
    }

    /* JADX INFO: renamed from: r0 */
    private String m20868r0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    /* JADX INFO: renamed from: r1 */
    private void m20869r1() {
        VelocityTracker velocityTracker = this.f18858h0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        m20901L1(0);
        m20857g1();
    }

    /* JADX INFO: renamed from: s */
    private void m20870s() {
        m20869r1();
        setScrollState(0);
    }

    /* JADX INFO: renamed from: s1 */
    private void m20871s1() {
        int iM21031k;
        View focusedChild = (this.f18875s0 && hasFocus() && this.f18888z != null) ? getFocusedChild() : null;
        AbstractC4075F abstractC4075FM20925X = focusedChild != null ? m20925X(focusedChild) : null;
        if (abstractC4075FM20925X == null) {
            m20867q1();
            return;
        }
        this.f18883w0.f18918n = this.f18888z.m21082q() ? abstractC4075FM20925X.m21033m() : -1L;
        C4071B c4071b = this.f18883w0;
        if (this.f18846S) {
            iM21031k = -1;
        } else {
            iM21031k = abstractC4075FM20925X.m21044x() ? abstractC4075FM20925X.f18939q : abstractC4075FM20925X.m21031k();
        }
        c4071b.f18917m = iM21031k;
        this.f18883w0.f18919o = m20866q0(abstractC4075FM20925X.f18936n);
    }

    public static void setDebugAssertionsEnabled(boolean z8) {
        f18800S0 = z8;
    }

    public static void setVerboseLoggingEnabled(boolean z8) {
        f18801T0 = z8;
    }

    /* JADX INFO: renamed from: t */
    static void m20872t(AbstractC4075F abstractC4075F) {
        WeakReference weakReference = abstractC4075F.f18937o;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == abstractC4075F.f18936n) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            abstractC4075F.f18937o = null;
        }
    }

    /* JADX INFO: renamed from: t0 */
    private float m20873t0(int i8) {
        double dLog = Math.log((Math.abs(i8) * 0.35f) / (this.f18864n * 0.015f));
        float f9 = f18803V0;
        return (float) (((double) (this.f18864n * 0.015f)) * Math.exp((((double) f9) / (((double) f9) - 1.0d)) * dLog));
    }

    /* JADX INFO: renamed from: u0 */
    private void m20874u0(long j8, AbstractC4075F abstractC4075F, AbstractC4075F abstractC4075F2) {
        int iM21447g = this.f18874s.m21447g();
        for (int i8 = 0; i8 < iM21447g; i8++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21446f(i8));
            if (abstractC4075FM20863o0 != abstractC4075F && m20943k0(abstractC4075FM20863o0) == j8) {
                AbstractC4083h abstractC4083h = this.f18888z;
                if (abstractC4083h == null || !abstractC4083h.m21082q()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + abstractC4075FM20863o0 + " \n View Holder 2:" + abstractC4075F + m20920U());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + abstractC4075FM20863o0 + " \n View Holder 2:" + abstractC4075F + m20920U());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC4075F2 + " cannot be found but it is necessary for " + abstractC4075F + m20920U());
    }

    /* JADX INFO: renamed from: x */
    private int m20875x(int i8, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i9) {
        if (i8 > 0 && edgeEffect != null && AbstractC3482c.m15966b(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i9) / 4.0f) * AbstractC3482c.m15968d(edgeEffect, ((-i8) * 4.0f) / i9, 0.5f));
            if (iRound != i8) {
                edgeEffect.finish();
            }
            return i8 - iRound;
        }
        if (i8 >= 0 || edgeEffect2 == null || AbstractC3482c.m15966b(edgeEffect2) == 0.0f) {
            return i8;
        }
        float f9 = i9;
        int iRound2 = Math.round((f9 / 4.0f) * AbstractC3482c.m15968d(edgeEffect2, (i8 * 4.0f) / f9, 0.5f));
        if (iRound2 != i8) {
            edgeEffect2.finish();
        }
        return i8 - iRound2;
    }

    /* JADX INFO: renamed from: x0 */
    private boolean m20876x0() {
        int iM21447g = this.f18874s.m21447g();
        for (int i8 = 0; i8 < iM21447g; i8++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21446f(i8));
            if (abstractC4075FM20863o0 != null && !abstractC4075FM20863o0.m21020L() && abstractC4075FM20863o0.m21009A()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x1 */
    private void m20877x1(AbstractC4083h abstractC4083h, boolean z8, boolean z9) {
        AbstractC4083h abstractC4083h2 = this.f18888z;
        if (abstractC4083h2 != null) {
            abstractC4083h2.m21076M(this.f18866o);
            this.f18888z.m21073F(this);
        }
        if (!z8 || z9) {
            m20941j1();
        }
        this.f18872r.m21435y();
        AbstractC4083h abstractC4083h3 = this.f18888z;
        this.f18888z = abstractC4083h;
        if (abstractC4083h != null) {
            abstractC4083h.m21074K(this.f18866o);
            abstractC4083h.m21072B(this);
        }
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            abstractC4092q.mo18136L0(abstractC4083h3, this.f18888z);
        }
        this.f18868p.m21295y(abstractC4083h3, this.f18888z, z8);
        this.f18883w0.f18911g = true;
    }

    /* JADX INFO: renamed from: z0 */
    private void m20878z0() {
        if (AbstractC1883a0.m9026v(this) == 0) {
            AbstractC1883a0.m9009m0(this, 8);
        }
    }

    /* JADX INFO: renamed from: z1 */
    private boolean m20879z1(EdgeEffect edgeEffect, int i8, int i9) {
        if (i8 > 0) {
            return true;
        }
        return m20873t0(-i8) < AbstractC3482c.m15966b(edgeEffect) * ((float) i9);
    }

    /* JADX INFO: renamed from: A1 */
    boolean m20880A1(AccessibilityEvent accessibilityEvent) {
        if (!m20892G0()) {
            return false;
        }
        int iM9471a = accessibilityEvent != null ? AbstractC2008b.m9471a(accessibilityEvent) : 0;
        this.f18838O |= iM9471a != 0 ? iM9471a : 0;
        return true;
    }

    /* JADX INFO: renamed from: B */
    void m20881B(int i8, int i9) {
        setMeasuredDimension(AbstractC4092q.m21141s(i8, getPaddingLeft() + getPaddingRight(), AbstractC1883a0.m9029y(this)), AbstractC4092q.m21141s(i9, getPaddingTop() + getPaddingBottom(), AbstractC1883a0.m9028x(this)));
    }

    /* JADX INFO: renamed from: B0 */
    void m20882B0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new C4114g(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(AbstractC2105b.f9054a), resources.getDimensionPixelSize(AbstractC2105b.f9056c), resources.getDimensionPixelOffset(AbstractC2105b.f9055b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m20920U());
        }
    }

    /* JADX INFO: renamed from: B1 */
    public void mo18572B1(int i8, int i9) {
        mo18573C1(i8, i9, null);
    }

    /* JADX INFO: renamed from: C0 */
    void m20883C0() {
        this.f18854d0 = null;
        this.f18852b0 = null;
        this.f18853c0 = null;
        this.f18851a0 = null;
    }

    /* JADX INFO: renamed from: C1 */
    public void mo18573C1(int i8, int i9, Interpolator interpolator) {
        m20886D1(i8, i9, interpolator, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: D */
    void m20884D(View view) {
        int size;
        AbstractC4075F abstractC4075FM20863o0 = m20863o0(view);
        m20915R0(view);
        AbstractC4083h abstractC4083h = this.f18888z;
        if (abstractC4083h != null && abstractC4075FM20863o0 != null) {
            abstractC4083h.mo6816H(abstractC4075FM20863o0);
        }
        List list = this.f18844R;
        if (list == null || (size = list.size() - 1) < 0) {
            return;
        }
        AbstractC3307b.m14783a(this.f18844R.get(size));
        throw null;
    }

    /* JADX INFO: renamed from: D0 */
    public void m20885D0() {
        if (this.f18816D.size() == 0) {
            return;
        }
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            abstractC4092q.mo20805l("Cannot invalidate item decorations during a scroll or layout");
        }
        m20896J0();
        requestLayout();
    }

    /* JADX INFO: renamed from: D1 */
    public void m20886D1(int i8, int i9, Interpolator interpolator, int i10) {
        m20889E1(i8, i9, interpolator, i10, false);
    }

    /* JADX INFO: renamed from: E */
    void m20887E(View view) {
        int size;
        AbstractC4075F abstractC4075FM20863o0 = m20863o0(view);
        m20917S0(view);
        AbstractC4083h abstractC4083h = this.f18888z;
        if (abstractC4083h != null && abstractC4075FM20863o0 != null) {
            abstractC4083h.mo18346I(abstractC4075FM20863o0);
        }
        List list = this.f18844R;
        if (list == null || (size = list.size() - 1) < 0) {
            return;
        }
        AbstractC3307b.m14783a(this.f18844R.get(size));
        throw null;
    }

    /* JADX INFO: renamed from: E0 */
    boolean m20888E0() {
        AccessibilityManager accessibilityManager = this.f18842Q;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* JADX INFO: renamed from: E1 */
    void m20889E1(int i8, int i9, Interpolator interpolator, int i10, boolean z8) {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f18834M) {
            return;
        }
        if (!abstractC4092q.mo18220p()) {
            i8 = 0;
        }
        if (!this.f18810A.mo18225q()) {
            i9 = 0;
        }
        if (i8 == 0 && i9 == 0) {
            return;
        }
        if (i10 != Integer.MIN_VALUE && i10 <= 0) {
            scrollBy(i8, i9);
            return;
        }
        if (z8) {
            int i11 = i8 != 0 ? 1 : 0;
            if (i9 != 0) {
                i11 |= 2;
            }
            m20894H1(i11, 1);
        }
        this.f18877t0.m21006e(i8, i9, i10, interpolator);
    }

    /* JADX INFO: renamed from: F0 */
    public boolean m20890F0() {
        AbstractC4089n abstractC4089n = this.f18855e0;
        return abstractC4089n != null && abstractC4089n.mo21120p();
    }

    /* JADX INFO: renamed from: F1 */
    public void mo18574F1(int i8) {
        if (this.f18834M) {
            return;
        }
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC4092q.mo18146Q1(this, this.f18883w0, i8);
        }
    }

    /* JADX INFO: renamed from: G */
    void m20891G() {
        if (this.f18888z == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f18810A == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f18883w0.f18914j = false;
        boolean z8 = this.f18833L0 && !(this.f18835M0 == getWidth() && this.f18837N0 == getHeight());
        this.f18835M0 = 0;
        this.f18837N0 = 0;
        this.f18833L0 = false;
        if (this.f18883w0.f18909e == 1) {
            m20833H();
            this.f18810A.m21155G1(this);
            m20835I();
        } else if (this.f18872r.m21428q() || z8 || this.f18810A.m21211t0() != getWidth() || this.f18810A.m21182c0() != getHeight()) {
            this.f18810A.m21155G1(this);
            m20835I();
        } else {
            this.f18810A.m21155G1(this);
        }
        m20837J();
    }

    /* JADX INFO: renamed from: G0 */
    public boolean m20892G0() {
        return this.f18848U > 0;
    }

    /* JADX INFO: renamed from: G1 */
    void m20893G1() {
        int i8 = this.f18830K + 1;
        this.f18830K = i8;
        if (i8 != 1 || this.f18834M) {
            return;
        }
        this.f18832L = false;
    }

    /* JADX INFO: renamed from: H1 */
    public boolean m20894H1(int i8, int i9) {
        return getScrollingChildHelper().m8877p(i8, i9);
    }

    /* JADX INFO: renamed from: I0 */
    void m20895I0(int i8) {
        if (this.f18810A == null) {
            return;
        }
        setScrollState(2);
        this.f18810A.mo18126E1(i8);
        awakenScrollBars();
    }

    /* JADX INFO: renamed from: J0 */
    void m20896J0() {
        int iM21449j = this.f18874s.m21449j();
        for (int i8 = 0; i8 < iM21449j; i8++) {
            ((C4093r) this.f18874s.m21448i(i8).getLayoutParams()).f18999c = true;
        }
        this.f18868p.m21290s();
    }

    /* JADX INFO: renamed from: K */
    public boolean m20897K(int i8, int i9, int[] iArr, int[] iArr2, int i10) {
        return getScrollingChildHelper().m8869d(i8, i9, iArr, iArr2, i10);
    }

    /* JADX INFO: renamed from: K0 */
    void m20898K0() {
        int iM21449j = this.f18874s.m21449j();
        for (int i8 = 0; i8 < iM21449j; i8++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21448i(i8));
            if (abstractC4075FM20863o0 != null && !abstractC4075FM20863o0.m21020L()) {
                abstractC4075FM20863o0.m21024c(6);
            }
        }
        m20896J0();
        this.f18868p.m21291t();
    }

    /* JADX INFO: renamed from: K1 */
    void m20899K1(boolean z8) {
        if (this.f18830K < 1) {
            if (f18800S0) {
                throw new IllegalStateException("stopInterceptRequestLayout was called more times than startInterceptRequestLayout." + m20920U());
            }
            this.f18830K = 1;
        }
        if (!z8 && !this.f18834M) {
            this.f18832L = false;
        }
        if (this.f18830K == 1) {
            if (z8 && this.f18832L && !this.f18834M && this.f18810A != null && this.f18888z != null) {
                m20891G();
            }
            if (!this.f18834M) {
                this.f18832L = false;
            }
        }
        this.f18830K--;
    }

    /* JADX INFO: renamed from: L */
    public final void m20900L(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        getScrollingChildHelper().m8870e(i8, i9, i10, i11, iArr, i12, iArr2);
    }

    /* JADX INFO: renamed from: L1 */
    public void m20901L1(int i8) {
        getScrollingChildHelper().m8879r(i8);
    }

    /* JADX INFO: renamed from: M */
    void m20902M(int i8) {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            abstractC4092q.mo21198l1(i8);
        }
        m20926X0(i8);
        AbstractC4096u abstractC4096u = this.f18885x0;
        if (abstractC4096u != null) {
            abstractC4096u.mo9353a(this, i8);
        }
        List list = this.f18887y0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((AbstractC4096u) this.f18887y0.get(size)).mo9353a(this, i8);
            }
        }
    }

    /* JADX INFO: renamed from: M0 */
    public void m20903M0(int i8) {
        int iM21447g = this.f18874s.m21447g();
        for (int i9 = 0; i9 < iM21447g; i9++) {
            this.f18874s.m21446f(i9).offsetLeftAndRight(i8);
        }
    }

    /* JADX INFO: renamed from: M1 */
    public void m20904M1() {
        setScrollState(0);
        m20840N1();
    }

    /* JADX INFO: renamed from: N */
    void m20905N(int i8, int i9) {
        this.f18849V++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i8, scrollY - i9);
        m20927Y0(i8, i9);
        AbstractC4096u abstractC4096u = this.f18885x0;
        if (abstractC4096u != null) {
            abstractC4096u.mo9354b(this, i8, i9);
        }
        List list = this.f18887y0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((AbstractC4096u) this.f18887y0.get(size)).mo9354b(this, i8, i9);
            }
        }
        this.f18849V--;
    }

    /* JADX INFO: renamed from: N0 */
    public void m20906N0(int i8) {
        int iM21447g = this.f18874s.m21447g();
        for (int i9 = 0; i9 < iM21447g; i9++) {
            this.f18874s.m21446f(i9).offsetTopAndBottom(i8);
        }
    }

    /* JADX INFO: renamed from: O */
    void m20907O() {
        int i8;
        for (int size = this.f18829J0.size() - 1; size >= 0; size--) {
            AbstractC4075F abstractC4075F = (AbstractC4075F) this.f18829J0.get(size);
            if (abstractC4075F.f18936n.getParent() == this && !abstractC4075F.m21020L() && (i8 = abstractC4075F.f18933D) != -1) {
                abstractC4075F.f18936n.setImportantForAccessibility(i8);
                abstractC4075F.f18933D = -1;
            }
        }
        this.f18829J0.clear();
    }

    /* JADX INFO: renamed from: O0 */
    void m20908O0(int i8, int i9) {
        int iM21449j = this.f18874s.m21449j();
        for (int i10 = 0; i10 < iM21449j; i10++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21448i(i10));
            if (abstractC4075FM20863o0 != null && !abstractC4075FM20863o0.m21020L() && abstractC4075FM20863o0.f18938p >= i8) {
                if (f18801T0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + i10 + " holder " + abstractC4075FM20863o0 + " now at position " + (abstractC4075FM20863o0.f18938p + i9));
                }
                abstractC4075FM20863o0.m21011C(i9, false);
                this.f18883w0.f18911g = true;
            }
        }
        this.f18868p.m21292v(i8, i9);
        requestLayout();
    }

    /* JADX INFO: renamed from: O1 */
    public void m20909O1(AbstractC4083h abstractC4083h, boolean z8) {
        setLayoutFrozen(false);
        m20877x1(abstractC4083h, true, z8);
        m20931c1(true);
        requestLayout();
    }

    /* JADX INFO: renamed from: P0 */
    void m20910P0(int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iM21449j = this.f18874s.m21449j();
        if (i8 < i9) {
            i12 = -1;
            i11 = i8;
            i10 = i9;
        } else {
            i10 = i8;
            i11 = i9;
            i12 = 1;
        }
        for (int i14 = 0; i14 < iM21449j; i14++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21448i(i14));
            if (abstractC4075FM20863o0 != null && (i13 = abstractC4075FM20863o0.f18938p) >= i11 && i13 <= i10) {
                if (f18801T0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + i14 + " holder " + abstractC4075FM20863o0);
                }
                if (abstractC4075FM20863o0.f18938p == i8) {
                    abstractC4075FM20863o0.m21011C(i9 - i8, false);
                } else {
                    abstractC4075FM20863o0.m21011C(i12, false);
                }
                this.f18883w0.f18911g = true;
            }
        }
        this.f18868p.m21293w(i8, i9);
        requestLayout();
    }

    /* JADX INFO: renamed from: P1 */
    void m20911P1(int i8, int i9, Object obj) {
        int i10;
        int iM21449j = this.f18874s.m21449j();
        int i11 = i8 + i9;
        for (int i12 = 0; i12 < iM21449j; i12++) {
            View viewM21448i = this.f18874s.m21448i(i12);
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(viewM21448i);
            if (abstractC4075FM20863o0 != null && !abstractC4075FM20863o0.m21020L() && (i10 = abstractC4075FM20863o0.f18938p) >= i8 && i10 < i11) {
                abstractC4075FM20863o0.m21024c(2);
                abstractC4075FM20863o0.m21023b(obj);
                ((C4093r) viewM21448i.getLayoutParams()).f18999c = true;
            }
        }
        this.f18868p.m21274R(i8, i9);
    }

    /* JADX INFO: renamed from: Q */
    void m20912Q() {
        if (this.f18854d0 != null) {
            return;
        }
        EdgeEffect edgeEffectMo21001a = this.f18850W.mo21001a(this, 3);
        this.f18854d0 = edgeEffectMo21001a;
        if (this.f18878u) {
            edgeEffectMo21001a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectMo21001a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: Q0 */
    void m20913Q0(int i8, int i9, boolean z8) {
        int i10 = i8 + i9;
        int iM21449j = this.f18874s.m21449j();
        for (int i11 = 0; i11 < iM21449j; i11++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21448i(i11));
            if (abstractC4075FM20863o0 != null && !abstractC4075FM20863o0.m21020L()) {
                int i12 = abstractC4075FM20863o0.f18938p;
                if (i12 >= i10) {
                    if (f18801T0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i11 + " holder " + abstractC4075FM20863o0 + " now at position " + (abstractC4075FM20863o0.f18938p - i9));
                    }
                    abstractC4075FM20863o0.m21011C(-i9, z8);
                    this.f18883w0.f18911g = true;
                } else if (i12 >= i8) {
                    if (f18801T0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i11 + " holder " + abstractC4075FM20863o0 + " now REMOVED");
                    }
                    abstractC4075FM20863o0.m21030j(i8 - 1, -i9, z8);
                    this.f18883w0.f18911g = true;
                }
            }
        }
        this.f18868p.m21294x(i8, i9, z8);
        requestLayout();
    }

    /* JADX INFO: renamed from: R */
    void m20914R() {
        if (this.f18851a0 != null) {
            return;
        }
        EdgeEffect edgeEffectMo21001a = this.f18850W.mo21001a(this, 0);
        this.f18851a0 = edgeEffectMo21001a;
        if (this.f18878u) {
            edgeEffectMo21001a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectMo21001a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: S */
    void m20916S() {
        if (this.f18853c0 != null) {
            return;
        }
        EdgeEffect edgeEffectMo21001a = this.f18850W.mo21001a(this, 2);
        this.f18853c0 = edgeEffectMo21001a;
        if (this.f18878u) {
            edgeEffectMo21001a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectMo21001a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: T */
    void m20918T() {
        if (this.f18852b0 != null) {
            return;
        }
        EdgeEffect edgeEffectMo21001a = this.f18850W.mo21001a(this, 1);
        this.f18852b0 = edgeEffectMo21001a;
        if (this.f18878u) {
            edgeEffectMo21001a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectMo21001a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: T0 */
    void m20919T0() {
        this.f18848U++;
    }

    /* JADX INFO: renamed from: U */
    String m20920U() {
        return " " + super.toString() + ", adapter:" + this.f18888z + ", layout:" + this.f18810A + ", context:" + getContext();
    }

    /* JADX INFO: renamed from: U0 */
    void m20921U0() {
        m20923V0(true);
    }

    /* JADX INFO: renamed from: V */
    final void m20922V(C4071B c4071b) {
        if (getScrollState() != 2) {
            c4071b.f18920p = 0;
            c4071b.f18921q = 0;
        } else {
            OverScroller overScroller = this.f18877t0.f18924p;
            c4071b.f18920p = overScroller.getFinalX() - overScroller.getCurrX();
            c4071b.f18921q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    /* JADX INFO: renamed from: V0 */
    void m20923V0(boolean z8) {
        int i8 = this.f18848U - 1;
        this.f18848U = i8;
        if (i8 < 1) {
            if (f18800S0 && i8 < 0) {
                throw new IllegalStateException("layout or scroll counter cannot go below zero.Some calls are not matching" + m20920U());
            }
            this.f18848U = 0;
            if (z8) {
                m20832F();
                m20907O();
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public View m20924W(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    public AbstractC4075F m20925X(View view) {
        View viewM20924W = m20924W(view);
        if (viewM20924W == null) {
            return null;
        }
        return m20952n0(viewM20924W);
    }

    /* JADX INFO: renamed from: Z0 */
    void m20928Z0() {
        if (this.f18815C0 || !this.f18822G) {
            return;
        }
        AbstractC1883a0.m8979V(this, this.f18831K0);
        this.f18815C0 = true;
    }

    /* JADX INFO: renamed from: a */
    void m20929a(int i8, int i9) {
        if (i8 < 0) {
            m20914R();
            if (this.f18851a0.isFinished()) {
                this.f18851a0.onAbsorb(-i8);
            }
        } else if (i8 > 0) {
            m20916S();
            if (this.f18853c0.isFinished()) {
                this.f18853c0.onAbsorb(i8);
            }
        }
        if (i9 < 0) {
            m20918T();
            if (this.f18852b0.isFinished()) {
                this.f18852b0.onAbsorb(-i9);
            }
        } else if (i9 > 0) {
            m20912Q();
            if (this.f18854d0.isFinished()) {
                this.f18854d0.onAbsorb(i9);
            }
        }
        if (i8 == 0 && i9 == 0) {
            return;
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i8, int i9) {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q == null || !abstractC4092q.mo18139M0(this, arrayList, i8, i9)) {
            super.addFocusables(arrayList, i8, i9);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public AbstractC4075F m20930c0(int i8) {
        AbstractC4075F abstractC4075F = null;
        if (this.f18846S) {
            return null;
        }
        int iM21449j = this.f18874s.m21449j();
        for (int i9 = 0; i9 < iM21449j; i9++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21448i(i9));
            if (abstractC4075FM20863o0 != null && !abstractC4075FM20863o0.m21044x() && m20940j0(abstractC4075FM20863o0) == i8) {
                if (!this.f18874s.m21452n(abstractC4075FM20863o0.f18936n)) {
                    return abstractC4075FM20863o0;
                }
                abstractC4075F = abstractC4075FM20863o0;
            }
        }
        return abstractC4075F;
    }

    /* JADX INFO: renamed from: c1 */
    void m20931c1(boolean z8) {
        this.f18847T = z8 | this.f18847T;
        this.f18846S = true;
        m20898K0();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C4093r) && this.f18810A.mo18228r((C4093r) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null && abstractC4092q.mo18220p()) {
            return this.f18810A.mo20809v(this.f18883w0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null && abstractC4092q.mo18220p()) {
            return this.f18810A.mo20742w(this.f18883w0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null && abstractC4092q.mo18220p()) {
            return this.f18810A.mo20744x(this.f18883w0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null && abstractC4092q.mo18225q()) {
            return this.f18810A.mo20811y(this.f18883w0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null && abstractC4092q.mo18225q()) {
            return this.f18810A.mo20746z(this.f18883w0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null && abstractC4092q.mo18225q()) {
            return this.f18810A.mo20730A(this.f18883w0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d0 */
    public AbstractC4075F m20932d0(long j8) {
        AbstractC4083h abstractC4083h = this.f18888z;
        AbstractC4075F abstractC4075F = null;
        if (abstractC4083h != null && abstractC4083h.m21082q()) {
            int iM21449j = this.f18874s.m21449j();
            for (int i8 = 0; i8 < iM21449j; i8++) {
                AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21448i(i8));
                if (abstractC4075FM20863o0 != null && !abstractC4075FM20863o0.m21044x() && abstractC4075FM20863o0.m21033m() == j8) {
                    if (!this.f18874s.m21452n(abstractC4075FM20863o0.f18936n)) {
                        return abstractC4075FM20863o0;
                    }
                    abstractC4075F = abstractC4075FM20863o0;
                }
            }
        }
        return abstractC4075F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        AbstractC4092q layoutManager = getLayoutManager();
        int iMo5153m = 0;
        if (layoutManager == null) {
            return false;
        }
        if (layoutManager.mo18225q()) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 92 || keyCode == 93) {
                int measuredHeight = getMeasuredHeight();
                if (keyCode == 93) {
                    m20886D1(0, measuredHeight, null, Integer.MIN_VALUE);
                } else {
                    m20886D1(0, -measuredHeight, null, Integer.MIN_VALUE);
                }
                return true;
            }
            if (keyCode == 122 || keyCode == 123) {
                boolean zMo20783C0 = layoutManager.mo20783C0();
                if (keyCode == 122) {
                    if (zMo20783C0) {
                        iMo5153m = getAdapter().mo5153m();
                    }
                } else if (!zMo20783C0) {
                    iMo5153m = getAdapter().mo5153m();
                }
                mo18574F1(iMo5153m);
                return true;
            }
        } else if (layoutManager.mo18220p()) {
            int keyCode2 = keyEvent.getKeyCode();
            if (keyCode2 == 92 || keyCode2 == 93) {
                int measuredWidth = getMeasuredWidth();
                if (keyCode2 == 93) {
                    m20886D1(measuredWidth, 0, null, Integer.MIN_VALUE);
                } else {
                    m20886D1(-measuredWidth, 0, null, Integer.MIN_VALUE);
                }
                return true;
            }
            if (keyCode2 == 122 || keyCode2 == 123) {
                boolean zMo20783C1 = layoutManager.mo20783C0();
                if (keyCode2 == 122) {
                    if (zMo20783C1) {
                        iMo5153m = getAdapter().mo5153m();
                    }
                } else if (!zMo20783C1) {
                    iMo5153m = getAdapter().mo5153m();
                }
                mo18574F1(iMo5153m);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f9, float f10, boolean z8) {
        return getScrollingChildHelper().m8866a(f9, f10, z8);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f9, float f10) {
        return getScrollingChildHelper().m8867b(f9, f10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i8, int i9, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m8868c(i8, i9, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i8, int i9, int i10, int i11, int[] iArr) {
        return getScrollingChildHelper().m8871f(i8, i9, i10, i11, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z8;
        super.draw(canvas);
        int size = this.f18816D.size();
        boolean z9 = false;
        for (int i8 = 0; i8 < size; i8++) {
            ((AbstractC4091p) this.f18816D.get(i8)).mo20516i(canvas, this, this.f18883w0);
        }
        EdgeEffect edgeEffect = this.f18851a0;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z8 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f18878u ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f18851a0;
            z8 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f18852b0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f18878u) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f18852b0;
            z8 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f18853c0;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f18878u ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f18853c0;
            z8 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f18854d0;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f18878u) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f18854d0;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z9 = true;
            }
            z8 |= z9;
            canvas.restoreToCount(iSave4);
        }
        if ((z8 || this.f18855e0 == null || this.f18816D.size() <= 0 || !this.f18855e0.mo21120p()) ? z8 : true) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j8) {
        return super.drawChild(canvas, view, j8);
    }

    /* JADX INFO: renamed from: e0 */
    public AbstractC4075F m20933e0(int i8) {
        return m20935f0(i8, false);
    }

    /* JADX INFO: renamed from: e1 */
    void m20934e1(AbstractC4075F abstractC4075F, AbstractC4089n.b bVar) {
        abstractC4075F.m21016H(0, 8192);
        if (this.f18883w0.f18913i && abstractC4075F.m21009A() && !abstractC4075F.m21044x() && !abstractC4075F.m21020L()) {
            this.f18876t.m21625c(m20943k0(abstractC4075F), abstractC4075F);
        }
        this.f18876t.m21627e(abstractC4075F, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    /* JADX INFO: renamed from: f0 */
    AbstractC4075F m20935f0(int i8, boolean z8) {
        int iM21449j = this.f18874s.m21449j();
        AbstractC4075F abstractC4075F = null;
        for (int i9 = 0; i9 < iM21449j; i9++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21448i(i9));
            if (abstractC4075FM20863o0 != null && !abstractC4075FM20863o0.m21044x()) {
                if (z8) {
                    if (abstractC4075FM20863o0.f18938p != i8) {
                        continue;
                    } else {
                        if (this.f18874s.m21452n(abstractC4075FM20863o0.f18936n)) {
                            return abstractC4075FM20863o0;
                        }
                        abstractC4075F = abstractC4075FM20863o0;
                    }
                } else if (abstractC4075FM20863o0.m21035o() != i8) {
                    continue;
                } else {
                    if (this.f18874s.m21452n(abstractC4075FM20863o0.f18936n)) {
                        return abstractC4075FM20863o0;
                    }
                    abstractC4075F = abstractC4075FM20863o0;
                }
            }
        }
        return abstractC4075F;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0043  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i8) {
        View viewMo20733Q0;
        boolean z8;
        View viewMo18167X0 = this.f18810A.mo18167X0(view, i8);
        if (viewMo18167X0 != null) {
            return viewMo18167X0;
        }
        boolean z9 = (this.f18888z == null || this.f18810A == null || m20892G0() || this.f18834M) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z9 && (i8 == 2 || i8 == 1)) {
            if (this.f18810A.mo18225q()) {
                if (focusFinder.findNextFocus(this, view, i8 == 2 ? 130 : 33) == null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
            } else {
                z8 = false;
            }
            if (!z8 && this.f18810A.mo18220p()) {
                z8 = focusFinder.findNextFocus(this, view, (this.f18810A.m21185e0() == 1) ^ (i8 == 2) ? 66 : 17) == null;
            }
            if (z8) {
                m20970z();
                if (m20924W(view) == null) {
                    return null;
                }
                m20893G1();
                this.f18810A.mo20733Q0(view, i8, this.f18868p, this.f18883w0);
                m20899K1(false);
            }
            viewMo20733Q0 = focusFinder.findNextFocus(this, view, i8);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i8);
            if (viewFindNextFocus == null && z9) {
                m20970z();
                if (m20924W(view) == null) {
                    return null;
                }
                m20893G1();
                viewMo20733Q0 = this.f18810A.mo20733Q0(view, i8, this.f18868p, this.f18883w0);
                m20899K1(false);
            } else {
                viewMo20733Q0 = viewFindNextFocus;
            }
        }
        if (viewMo20733Q0 == null || viewMo20733Q0.hasFocusable()) {
            return m20834H0(view, viewMo20733Q0, i8) ? viewMo20733Q0 : super.focusSearch(view, i8);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i8);
        }
        m20865p1(viewMo20733Q0, null);
        return view;
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m20936g0(int i8, int i9) {
        return m20859h0(i8, i9, this.f18867o0, this.f18869p0);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            return abstractC4092q.mo18132J();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m20920U());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            return abstractC4092q.mo18133K(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m20920U());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC4083h getAdapter() {
        return this.f18888z;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC4092q abstractC4092q = this.f18810A;
        return abstractC4092q != null ? abstractC4092q.m21165M() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i8, int i9) {
        return super.getChildDrawingOrder(i8, i9);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f18878u;
    }

    public C4122o getCompatAccessibilityDelegate() {
        return this.f18817D0;
    }

    public C4088m getEdgeEffectFactory() {
        return this.f18850W;
    }

    public AbstractC4089n getItemAnimator() {
        return this.f18855e0;
    }

    public int getItemDecorationCount() {
        return this.f18816D.size();
    }

    public AbstractC4092q getLayoutManager() {
        return this.f18810A;
    }

    public int getMaxFlingVelocity() {
        return this.f18869p0;
    }

    public int getMinFlingVelocity() {
        return this.f18867o0;
    }

    long getNanoTime() {
        if (f18806Y0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC4094s getOnFlingListener() {
        return this.f18865n0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f18875s0;
    }

    public C4097v getRecycledViewPool() {
        return this.f18868p.m21282i();
    }

    public int getScrollState() {
        return this.f18856f0;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m8872j();
    }

    /* JADX INFO: renamed from: i */
    public void m20937i(AbstractC4091p abstractC4091p) {
        m20939j(abstractC4091p, -1);
    }

    /* JADX INFO: renamed from: i0 */
    boolean m20938i0(int i8, int i9) {
        return m20859h0(i8, i9, 0, Integer.MAX_VALUE);
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f18822G;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f18834M;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m8874l();
    }

    /* JADX INFO: renamed from: j */
    public void m20939j(AbstractC4091p abstractC4091p, int i8) {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            abstractC4092q.mo20805l("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f18816D.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i8 < 0) {
            this.f18816D.add(abstractC4091p);
        } else {
            this.f18816D.add(i8, abstractC4091p);
        }
        m20896J0();
        requestLayout();
    }

    /* JADX INFO: renamed from: j0 */
    int m20940j0(AbstractC4075F abstractC4075F) {
        if (abstractC4075F.m21038r(524) || !abstractC4075F.m21041u()) {
            return -1;
        }
        return this.f18872r.m21420e(abstractC4075F.f18938p);
    }

    /* JADX INFO: renamed from: j1 */
    void m20941j1() {
        AbstractC4089n abstractC4089n = this.f18855e0;
        if (abstractC4089n != null) {
            abstractC4089n.mo21115k();
        }
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            abstractC4092q.mo18229r1(this.f18868p);
            this.f18810A.m21210s1(this.f18868p);
        }
        this.f18868p.m21276c();
    }

    /* JADX INFO: renamed from: k */
    public void m20942k(InterfaceC4095t interfaceC4095t) {
        this.f18818E.add(interfaceC4095t);
    }

    /* JADX INFO: renamed from: k0 */
    long m20943k0(AbstractC4075F abstractC4075F) {
        return this.f18888z.m21082q() ? abstractC4075F.m21033m() : abstractC4075F.f18938p;
    }

    /* JADX INFO: renamed from: k1 */
    boolean m20944k1(View view) {
        m20893G1();
        boolean zM21456r = this.f18874s.m21456r(view);
        if (zM21456r) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(view);
            this.f18868p.m21271O(abstractC4075FM20863o0);
            this.f18868p.m21265H(abstractC4075FM20863o0);
            if (f18801T0) {
                Log.d("RecyclerView", "after removing animated view: " + view + ", " + this);
            }
        }
        m20899K1(!zM21456r);
        return zM21456r;
    }

    /* JADX INFO: renamed from: l */
    public void m20945l(AbstractC4096u abstractC4096u) {
        if (this.f18887y0 == null) {
            this.f18887y0 = new ArrayList();
        }
        this.f18887y0.add(abstractC4096u);
    }

    /* JADX INFO: renamed from: l0 */
    public int m20946l0(View view) {
        AbstractC4075F abstractC4075FM20863o0 = m20863o0(view);
        if (abstractC4075FM20863o0 != null) {
            return abstractC4075FM20863o0.m21031k();
        }
        return -1;
    }

    /* JADX INFO: renamed from: l1 */
    public void m20947l1(AbstractC4091p abstractC4091p) {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            abstractC4092q.mo20805l("Cannot remove item decoration during a scroll  or layout");
        }
        this.f18816D.remove(abstractC4091p);
        if (this.f18816D.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m20896J0();
        requestLayout();
    }

    /* JADX INFO: renamed from: m */
    public void m20948m(InterfaceC4099x interfaceC4099x) {
        AbstractC1770h.m8438b(interfaceC4099x != null, "'listener' arg cannot be null.");
        this.f18814C.add(interfaceC4099x);
    }

    /* JADX INFO: renamed from: m0 */
    public int m20949m0(View view) {
        AbstractC4075F abstractC4075FM20863o0 = m20863o0(view);
        if (abstractC4075FM20863o0 != null) {
            return abstractC4075FM20863o0.m21035o();
        }
        return -1;
    }

    /* JADX INFO: renamed from: m1 */
    public void m20950m1(InterfaceC4095t interfaceC4095t) {
        this.f18818E.remove(interfaceC4095t);
        if (this.f18820F == interfaceC4095t) {
            this.f18820F = null;
        }
    }

    /* JADX INFO: renamed from: n */
    void m20951n(AbstractC4075F abstractC4075F, AbstractC4089n.b bVar, AbstractC4089n.b bVar2) {
        abstractC4075F.m21017I(false);
        if (this.f18855e0.mo21106a(abstractC4075F, bVar, bVar2)) {
            m20928Z0();
        }
    }

    /* JADX INFO: renamed from: n0 */
    public AbstractC4075F m20952n0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m20863o0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* JADX INFO: renamed from: n1 */
    public void m20953n1(AbstractC4096u abstractC4096u) {
        List list = this.f18887y0;
        if (list != null) {
            list.remove(abstractC4096u);
        }
    }

    /* JADX INFO: renamed from: o1 */
    void m20954o1() {
        AbstractC4075F abstractC4075F;
        int iM21447g = this.f18874s.m21447g();
        for (int i8 = 0; i8 < iM21447g; i8++) {
            View viewM21446f = this.f18874s.m21446f(i8);
            AbstractC4075F abstractC4075FM20952n0 = m20952n0(viewM21446f);
            if (abstractC4075FM20952n0 != null && (abstractC4075F = abstractC4075FM20952n0.f18944v) != null) {
                View view = abstractC4075F.f18936n;
                int left = viewM21446f.getLeft();
                int top = viewM21446f.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f18848U = 0;
        this.f18822G = true;
        this.f18828J = this.f18828J && !isLayoutRequested();
        this.f18868p.m21296z();
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            abstractC4092q.m21151F(this);
        }
        this.f18815C0 = false;
        if (f18806Y0) {
            ThreadLocal threadLocal = RunnableC4115h.f19211r;
            RunnableC4115h runnableC4115h = (RunnableC4115h) threadLocal.get();
            this.f18879u0 = runnableC4115h;
            if (runnableC4115h == null) {
                this.f18879u0 = new RunnableC4115h();
                Display displayM9018r = AbstractC1883a0.m9018r(this);
                if (isInEditMode() || displayM9018r == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayM9018r.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                RunnableC4115h runnableC4115h2 = this.f18879u0;
                runnableC4115h2.f19215p = (long) (1.0E9f / refreshRate);
                threadLocal.set(runnableC4115h2);
            }
            this.f18879u0.m21530a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        RunnableC4115h runnableC4115h;
        super.onDetachedFromWindow();
        AbstractC4089n abstractC4089n = this.f18855e0;
        if (abstractC4089n != null) {
            abstractC4089n.mo21115k();
        }
        m20904M1();
        this.f18822G = false;
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            abstractC4092q.m21153G(this, this.f18868p);
        }
        this.f18829J0.clear();
        removeCallbacks(this.f18831K0);
        this.f18876t.m21632j();
        this.f18868p.m21260A();
        AbstractC2503a.m11956b(this);
        if (!f18806Y0 || (runnableC4115h = this.f18879u0) == null) {
            return;
        }
        runnableC4115h.m21533j(this);
        this.f18879u0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f18816D.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((AbstractC4091p) this.f18816D.get(i8)).mo21132g(canvas, this, this.f18883w0);
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i8;
        boolean z8;
        float axisValue;
        RecyclerView recyclerView;
        if (this.f18810A != null && !this.f18834M && motionEvent.getAction() == 8) {
            float f9 = 0.0f;
            if ((motionEvent.getSource() & 2) != 0) {
                float f10 = this.f18810A.mo18225q() ? -motionEvent.getAxisValue(9) : 0.0f;
                z8 = false;
                axisValue = this.f18810A.mo18220p() ? motionEvent.getAxisValue(10) : 0.0f;
                f9 = f10;
                i8 = 0;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                i8 = 26;
                axisValue = motionEvent.getAxisValue(26);
                if (this.f18810A.mo18225q()) {
                    float f11 = -axisValue;
                    axisValue = 0.0f;
                    f9 = f11;
                } else if (!this.f18810A.mo18220p()) {
                    axisValue = 0.0f;
                }
                z8 = this.f18839O0;
            } else {
                i8 = 0;
                z8 = false;
                axisValue = 0.0f;
            }
            int i9 = (int) (f9 * this.f18873r0);
            int i10 = (int) (axisValue * this.f18871q0);
            if (z8) {
                OverScroller overScroller = this.f18877t0.f18924p;
                recyclerView = this;
                recyclerView.m20889E1(i10 + (overScroller.getFinalX() - overScroller.getCurrX()), i9 + (overScroller.getFinalY() - overScroller.getCurrY()), null, Integer.MIN_VALUE, true);
            } else {
                recyclerView = this;
                m20839L0(i10, i9, motionEvent, 1);
            }
            if (i8 != 0 && !z8) {
                recyclerView.f18845R0.m9216g(motionEvent, i8);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        if (this.f18834M) {
            return false;
        }
        this.f18820F = null;
        if (m20843Y(motionEvent)) {
            m20870s();
            return true;
        }
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q == null) {
            return false;
        }
        boolean zMo18220p = abstractC4092q.mo18220p();
        boolean zMo18225q = this.f18810A.mo18225q();
        if (this.f18858h0 == null) {
            this.f18858h0 = VelocityTracker.obtain();
        }
        this.f18858h0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f18836N) {
                this.f18836N = false;
            }
            this.f18857g0 = motionEvent.getPointerId(0);
            int x8 = (int) (motionEvent.getX() + 0.5f);
            this.f18861k0 = x8;
            this.f18859i0 = x8;
            int y8 = (int) (motionEvent.getY() + 0.5f);
            this.f18862l0 = y8;
            this.f18860j0 = y8;
            if (m20838J1(motionEvent) || this.f18856f0 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                m20901L1(1);
            }
            int[] iArr = this.f18825H0;
            iArr[1] = 0;
            iArr[0] = 0;
            m20836I1(0);
        } else if (actionMasked == 1) {
            this.f18858h0.clear();
            m20901L1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f18857g0);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f18857g0 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x9 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y9 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f18856f0 != 1) {
                int i8 = x9 - this.f18859i0;
                int i9 = y9 - this.f18860j0;
                if (!zMo18220p || Math.abs(i8) <= this.f18863m0) {
                    z8 = false;
                } else {
                    this.f18861k0 = x9;
                    z8 = true;
                }
                if (zMo18225q && Math.abs(i9) > this.f18863m0) {
                    this.f18862l0 = y9;
                    z8 = true;
                }
                if (z8) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m20870s();
        } else if (actionMasked == 5) {
            this.f18857g0 = motionEvent.getPointerId(actionIndex);
            int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f18861k0 = x10;
            this.f18859i0 = x10;
            int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f18862l0 = y10;
            this.f18860j0 = y10;
        } else if (actionMasked == 6) {
            m20842W0(motionEvent);
        }
        return this.f18856f0 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        Trace.beginSection("RV OnLayout");
        m20891G();
        Trace.endSection();
        this.f18828J = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q == null) {
            m20881B(i8, i9);
            return;
        }
        boolean z8 = false;
        if (abstractC4092q.mo20812y0()) {
            int mode = View.MeasureSpec.getMode(i8);
            int mode2 = View.MeasureSpec.getMode(i9);
            this.f18810A.mo18197g1(this.f18868p, this.f18883w0, i8, i9);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z8 = true;
            }
            this.f18833L0 = z8;
            if (z8 || this.f18888z == null) {
                return;
            }
            if (this.f18883w0.f18909e == 1) {
                m20833H();
            }
            this.f18810A.m21160I1(i8, i9);
            this.f18883w0.f18914j = true;
            m20835I();
            this.f18810A.m21164L1(i8, i9);
            if (this.f18810A.mo20790O1()) {
                this.f18810A.m21160I1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f18883w0.f18914j = true;
                m20835I();
                this.f18810A.m21164L1(i8, i9);
            }
            this.f18835M0 = getMeasuredWidth();
            this.f18837N0 = getMeasuredHeight();
            return;
        }
        if (this.f18824H) {
            this.f18810A.mo18197g1(this.f18868p, this.f18883w0, i8, i9);
            return;
        }
        if (this.f18840P) {
            m20893G1();
            m20919T0();
            m20849b1();
            m20921U0();
            C4071B c4071b = this.f18883w0;
            if (c4071b.f18916l) {
                c4071b.f18912h = true;
            } else {
                this.f18872r.m21422j();
                this.f18883w0.f18912h = false;
            }
            this.f18840P = false;
            m20899K1(false);
        } else if (this.f18883w0.f18916l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC4083h abstractC4083h = this.f18888z;
        if (abstractC4083h != null) {
            this.f18883w0.f18910f = abstractC4083h.mo5153m();
        } else {
            this.f18883w0.f18910f = 0;
        }
        m20893G1();
        this.f18810A.mo18197g1(this.f18868p, this.f18883w0, i8, i9);
        m20899K1(false);
        this.f18883w0.f18912h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i8, Rect rect) {
        if (m20892G0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i8, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4101z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4101z c4101z = (C4101z) parcelable;
        this.f18870q = c4101z;
        super.onRestoreInstanceState(c4101z.m12162a());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C4101z c4101z = new C4101z(super.onSaveInstanceState());
        C4101z c4101z2 = this.f18870q;
        if (c4101z2 != null) {
            c4101z.m21298c(c4101z2);
            return c4101z;
        }
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            c4101z.f19017p = abstractC4092q.mo18209k1();
            return c4101z;
        }
        c4101z.f19017p = null;
        return c4101z;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        if (i8 == i10 && i9 == i11) {
            return;
        }
        m20883C0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r1
      0x00df: PHI (r1v46 int) = (r1v26 int), (r1v50 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        if (this.f18834M || this.f18836N) {
            return false;
        }
        if (m20841P(motionEvent)) {
            m20870s();
            return true;
        }
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q == null) {
            return false;
        }
        boolean zMo18220p = abstractC4092q.mo18220p();
        boolean zMo18225q = this.f18810A.mo18225q();
        if (this.f18858h0 == null) {
            this.f18858h0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f18825H0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f18825H0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f18858h0.addMovement(motionEventObtain);
                this.f18858h0.computeCurrentVelocity(DateTimeConstants.MILLIS_PER_SECOND, this.f18869p0);
                float f9 = zMo18220p ? -this.f18858h0.getXVelocity(this.f18857g0) : 0.0f;
                float f10 = zMo18225q ? -this.f18858h0.getYVelocity(this.f18857g0) : 0.0f;
                if ((f9 == 0.0f && f10 == 0.0f) || !m20936g0((int) f9, (int) f10)) {
                    setScrollState(0);
                }
                m20869r1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f18857g0);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f18857g0 + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x8 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y8 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f18861k0 - x8;
                int iMax2 = this.f18862l0 - y8;
                if (this.f18856f0 != 1) {
                    if (zMo18220p) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.f18863m0) : Math.min(0, iMax + this.f18863m0);
                        if (iMax != 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                    } else {
                        z8 = false;
                    }
                    if (zMo18225q) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f18863m0) : Math.min(0, iMax2 + this.f18863m0);
                        if (iMax2 != 0) {
                            z8 = true;
                        }
                    }
                    if (z8) {
                        setScrollState(1);
                    }
                }
                if (this.f18856f0 == 1) {
                    int[] iArr3 = this.f18827I0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iM20860h1 = iMax - m20860h1(iMax, motionEvent.getY());
                    int iM20861i1 = iMax2 - m20861i1(iMax2, motionEvent.getX());
                    if (m20897K(zMo18220p ? iM20860h1 : 0, zMo18225q ? iM20861i1 : 0, this.f18827I0, this.f18823G0, 0)) {
                        int[] iArr4 = this.f18827I0;
                        iM20860h1 -= iArr4[0];
                        iM20861i1 -= iArr4[1];
                        int[] iArr5 = this.f18825H0;
                        int i8 = iArr5[0];
                        int[] iArr6 = this.f18823G0;
                        iArr5[0] = i8 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.f18823G0;
                    this.f18861k0 = x8 - iArr7[0];
                    this.f18862l0 = y8 - iArr7[1];
                    if (m20961u1(zMo18220p ? iM20860h1 : 0, zMo18225q ? iM20861i1 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    RunnableC4115h runnableC4115h = this.f18879u0;
                    if (runnableC4115h != null && (iM20860h1 != 0 || iM20861i1 != 0)) {
                        runnableC4115h.m21531f(this, iM20860h1, iM20861i1);
                    }
                }
            } else if (actionMasked == 3) {
                m20870s();
            } else if (actionMasked == 5) {
                this.f18857g0 = motionEvent.getPointerId(actionIndex);
                int x9 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f18861k0 = x9;
                this.f18859i0 = x9;
                int y9 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f18862l0 = y9;
                this.f18860j0 = y9;
            } else if (actionMasked == 6) {
                m20842W0(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f18857g0 = motionEvent.getPointerId(0);
        int x10 = (int) (motionEvent.getX() + 0.5f);
        this.f18861k0 = x10;
        this.f18859i0 = x10;
        int y10 = (int) (motionEvent.getY() + 0.5f);
        this.f18862l0 = y10;
        this.f18860j0 = y10;
        m20836I1(0);
        this.f18858h0.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    void m20955p(AbstractC4075F abstractC4075F, AbstractC4089n.b bVar, AbstractC4089n.b bVar2) {
        m20858h(abstractC4075F);
        abstractC4075F.m21017I(false);
        if (this.f18855e0.mo21108c(abstractC4075F, bVar, bVar2)) {
            m20928Z0();
        }
    }

    /* JADX INFO: renamed from: q */
    void m20956q(String str) {
        if (m20892G0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m20920U());
        }
        if (this.f18849V > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m20920U()));
        }
    }

    /* JADX INFO: renamed from: r */
    boolean m20957r(AbstractC4075F abstractC4075F) {
        AbstractC4089n abstractC4089n = this.f18855e0;
        return abstractC4089n == null || abstractC4089n.mo21111g(abstractC4075F, abstractC4075F.m21037q());
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z8) {
        AbstractC4075F abstractC4075FM20863o0 = m20863o0(view);
        if (abstractC4075FM20863o0 != null) {
            if (abstractC4075FM20863o0.m21046z()) {
                abstractC4075FM20863o0.m21028g();
            } else if (!abstractC4075FM20863o0.m21020L()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + abstractC4075FM20863o0 + m20920U());
            }
        } else if (f18800S0) {
            throw new IllegalArgumentException("No ViewHolder found for child: " + view + m20920U());
        }
        view.clearAnimation();
        m20887E(view);
        super.removeDetachedView(view, z8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f18810A.mo18204i1(this, this.f18883w0, view, view2) && view2 != null) {
            m20865p1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z8) {
        return this.f18810A.mo18248y1(this, view, rect, z8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z8) {
        int size = this.f18818E.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((InterfaceC4095t) this.f18818E.get(i8)).mo21237c(z8);
        }
        super.requestDisallowInterceptTouchEvent(z8);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f18830K != 0 || this.f18834M) {
            this.f18832L = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX INFO: renamed from: s0 */
    Rect m20958s0(View view) {
        C4093r c4093r = (C4093r) view.getLayoutParams();
        if (!c4093r.f18999c) {
            return c4093r.f18998b;
        }
        if (this.f18883w0.m20998h() && (c4093r.m21230c() || c4093r.m21232e())) {
            return c4093r.f18998b;
        }
        Rect rect = c4093r.f18998b;
        rect.set(0, 0, 0, 0);
        int size = this.f18816D.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f18882w.set(0, 0, 0, 0);
            ((AbstractC4091p) this.f18816D.get(i8)).mo20515e(this.f18882w, view, this, this.f18883w0);
            int i9 = rect.left;
            Rect rect2 = this.f18882w;
            rect.left = i9 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c4093r.f18999c = false;
        return rect;
    }

    @Override // android.view.View
    public void scrollBy(int i8, int i9) {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f18834M) {
            return;
        }
        boolean zMo18220p = abstractC4092q.mo18220p();
        boolean zMo18225q = this.f18810A.mo18225q();
        if (zMo18220p || zMo18225q) {
            if (!zMo18220p) {
                i8 = 0;
            }
            if (!zMo18225q) {
                i9 = 0;
            }
            m20961u1(i8, i9, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i8, int i9) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (m20880A1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C4122o c4122o) {
        this.f18817D0 = c4122o;
        AbstractC1883a0.m8991d0(this, c4122o);
    }

    public void setAdapter(AbstractC4083h abstractC4083h) {
        setLayoutFrozen(false);
        m20877x1(abstractC4083h, false, true);
        m20931c1(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC4087l interfaceC4087l) {
        if (interfaceC4087l == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z8) {
        if (z8 != this.f18878u) {
            m20883C0();
        }
        this.f18878u = z8;
        super.setClipToPadding(z8);
        if (this.f18828J) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C4088m c4088m) {
        AbstractC1770h.m8443g(c4088m);
        this.f18850W = c4088m;
        m20883C0();
    }

    public void setHasFixedSize(boolean z8) {
        this.f18824H = z8;
    }

    public void setItemAnimator(AbstractC4089n abstractC4089n) {
        AbstractC4089n abstractC4089n2 = this.f18855e0;
        if (abstractC4089n2 != null) {
            abstractC4089n2.mo21115k();
            this.f18855e0.m21126v(null);
        }
        this.f18855e0 = abstractC4089n;
        if (abstractC4089n != null) {
            abstractC4089n.m21126v(this.f18813B0);
        }
    }

    public void setItemViewCacheSize(int i8) {
        this.f18868p.m21269L(i8);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z8) {
        suppressLayout(z8);
    }

    public void setLayoutManager(AbstractC4092q abstractC4092q) {
        if (abstractC4092q == this.f18810A) {
            return;
        }
        m20904M1();
        if (this.f18810A != null) {
            AbstractC4089n abstractC4089n = this.f18855e0;
            if (abstractC4089n != null) {
                abstractC4089n.mo21115k();
            }
            this.f18810A.mo18229r1(this.f18868p);
            this.f18810A.m21210s1(this.f18868p);
            this.f18868p.m21276c();
            if (this.f18822G) {
                this.f18810A.m21153G(this, this.f18868p);
            }
            this.f18810A.m21166M1(null);
            this.f18810A = null;
        } else {
            this.f18868p.m21276c();
        }
        this.f18874s.m21453o();
        this.f18810A = abstractC4092q;
        if (abstractC4092q != null) {
            if (abstractC4092q.f18974b != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC4092q + " is already attached to a RecyclerView:" + abstractC4092q.f18974b.m20920U());
            }
            abstractC4092q.m21166M1(this);
            if (this.f18822G) {
                this.f18810A.m21151F(this);
            }
        }
        this.f18868p.m21272P();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z8) {
        getScrollingChildHelper().m8875m(z8);
    }

    public void setOnFlingListener(AbstractC4094s abstractC4094s) {
        this.f18865n0 = abstractC4094s;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC4096u abstractC4096u) {
        this.f18885x0 = abstractC4096u;
    }

    public void setPreserveFocusAfterLayout(boolean z8) {
        this.f18875s0 = z8;
    }

    public void setRecycledViewPool(C4097v c4097v) {
        this.f18868p.m21267J(c4097v);
    }

    @Deprecated
    public void setRecyclerListener(InterfaceC4099x interfaceC4099x) {
        this.f18812B = interfaceC4099x;
    }

    void setScrollState(int i8) {
        if (i8 == this.f18856f0) {
            return;
        }
        if (f18801T0) {
            Log.d("RecyclerView", "setting scroll state to " + i8 + " from " + this.f18856f0, new Exception());
        }
        this.f18856f0 = i8;
        if (i8 != 2) {
            m20840N1();
        }
        m20902M(i8);
    }

    public void setScrollingTouchSlop(int i8) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i8 != 0) {
            if (i8 == 1) {
                this.f18863m0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i8 + "; using default value");
        }
        this.f18863m0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC4073D abstractC4073D) {
        this.f18868p.m21268K(abstractC4073D);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i8) {
        return getScrollingChildHelper().m8876o(i8);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().m8878q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z8) {
        if (z8 != this.f18834M) {
            m20956q("Do not suppressLayout in layout or scroll");
            if (z8) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f18834M = true;
                this.f18836N = true;
                m20904M1();
                return;
            }
            this.f18834M = false;
            if (this.f18832L && this.f18810A != null && this.f18888z != null) {
                requestLayout();
            }
            this.f18832L = false;
        }
    }

    /* JADX INFO: renamed from: t1 */
    void m20959t1() {
        int iM21449j = this.f18874s.m21449j();
        for (int i8 = 0; i8 < iM21449j; i8++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21448i(i8));
            if (f18800S0 && abstractC4075FM20863o0.f18938p == -1 && !abstractC4075FM20863o0.m21044x()) {
                throw new IllegalStateException("view holder cannot have position -1 unless it is removed" + m20920U());
            }
            if (!abstractC4075FM20863o0.m21020L()) {
                abstractC4075FM20863o0.m21015G();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    void m20960u() {
        int iM21449j = this.f18874s.m21449j();
        for (int i8 = 0; i8 < iM21449j; i8++) {
            AbstractC4075F abstractC4075FM20863o0 = m20863o0(this.f18874s.m21448i(i8));
            if (!abstractC4075FM20863o0.m21020L()) {
                abstractC4075FM20863o0.m21025d();
            }
        }
        this.f18868p.m21277d();
    }

    /* JADX INFO: renamed from: u1 */
    boolean m20961u1(int i8, int i9, MotionEvent motionEvent, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        m20970z();
        if (this.f18888z != null) {
            int[] iArr = this.f18827I0;
            iArr[0] = 0;
            iArr[1] = 0;
            m20964v1(i8, i9, iArr);
            int[] iArr2 = this.f18827I0;
            int i15 = iArr2[0];
            int i16 = iArr2[1];
            i13 = i8 - i15;
            i14 = i9 - i16;
            i12 = i16;
            i11 = i15;
        } else {
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if (!this.f18816D.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f18827I0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        m20900L(i11, i12, i13, i14, this.f18823G0, i10, iArr3);
        int[] iArr4 = this.f18827I0;
        int i17 = iArr4[0];
        int i18 = i13 - i17;
        int i19 = iArr4[1];
        int i20 = i14 - i19;
        boolean z8 = (i17 == 0 && i19 == 0) ? false : true;
        int i21 = this.f18861k0;
        int[] iArr5 = this.f18823G0;
        int i22 = iArr5[0];
        this.f18861k0 = i21 - i22;
        int i23 = this.f18862l0;
        int i24 = iArr5[1];
        this.f18862l0 = i23 - i24;
        int[] iArr6 = this.f18825H0;
        iArr6[0] = iArr6[0] + i22;
        iArr6[1] = iArr6[1] + i24;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !AbstractC1835C.m8860a(motionEvent, 8194)) {
                m20852d1(motionEvent.getX(), i18, motionEvent.getY(), i20);
                if (Build.VERSION.SDK_INT >= 31 && AbstractC1835C.m8860a(motionEvent, 4194304)) {
                    m20857g1();
                }
            }
            m20962v(i8, i9);
        }
        if (i11 != 0 || i12 != 0) {
            m20905N(i11, i12);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z8 && i11 == 0 && i12 == 0) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    void m20962v(int i8, int i9) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f18851a0;
        if (edgeEffect == null || edgeEffect.isFinished() || i8 <= 0) {
            zIsFinished = false;
        } else {
            this.f18851a0.onRelease();
            zIsFinished = this.f18851a0.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f18853c0;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i8 < 0) {
            this.f18853c0.onRelease();
            zIsFinished |= this.f18853c0.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f18852b0;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i9 > 0) {
            this.f18852b0.onRelease();
            zIsFinished |= this.f18852b0.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f18854d0;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i9 < 0) {
            this.f18854d0.onRelease();
            zIsFinished |= this.f18854d0.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m20963v0() {
        return this.f18824H;
    }

    /* JADX INFO: renamed from: v1 */
    void m20964v1(int i8, int i9, int[] iArr) {
        m20893G1();
        m20919T0();
        Trace.beginSection("RV Scroll");
        m20922V(this.f18883w0);
        int iMo18123D1 = i8 != 0 ? this.f18810A.mo18123D1(i8, this.f18868p, this.f18883w0) : 0;
        int iMo18127F1 = i9 != 0 ? this.f18810A.mo18127F1(i9, this.f18868p, this.f18883w0) : 0;
        Trace.endSection();
        m20954o1();
        m20921U0();
        m20899K1(false);
        if (iArr != null) {
            iArr[0] = iMo18123D1;
            iArr[1] = iMo18127F1;
        }
    }

    /* JADX INFO: renamed from: w */
    int m20965w(int i8) {
        return m20875x(i8, this.f18851a0, this.f18853c0, getWidth());
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m20966w0() {
        return !this.f18828J || this.f18846S || this.f18872r.m21427p();
    }

    /* JADX INFO: renamed from: w1 */
    public void mo18583w1(int i8) {
        if (this.f18834M) {
            return;
        }
        m20904M1();
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC4092q.mo18126E1(i8);
            awakenScrollBars();
        }
    }

    /* JADX INFO: renamed from: y */
    int m20967y(int i8) {
        return m20875x(i8, this.f18852b0, this.f18854d0, getHeight());
    }

    /* JADX INFO: renamed from: y0 */
    void m20968y0() {
        this.f18872r = new C4108a(new C4082g());
    }

    /* JADX INFO: renamed from: y1 */
    boolean m20969y1(AbstractC4075F abstractC4075F, int i8) {
        if (!m20892G0()) {
            abstractC4075F.f18936n.setImportantForAccessibility(i8);
            return true;
        }
        abstractC4075F.f18933D = i8;
        this.f18829J0.add(abstractC4075F);
        return false;
    }

    /* JADX INFO: renamed from: z */
    void m20970z() {
        if (!this.f18828J || this.f18846S) {
            Trace.beginSection("RV FullInvalidate");
            m20891G();
            Trace.endSection();
            return;
        }
        if (this.f18872r.m21427p()) {
            if (!this.f18872r.m21426o(4) || this.f18872r.m21426o(11)) {
                if (this.f18872r.m21427p()) {
                    Trace.beginSection("RV FullInvalidate");
                    m20891G();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            m20893G1();
            m20919T0();
            this.f18872r.m21433w();
            if (!this.f18832L) {
                if (m20876x0()) {
                    m20891G();
                } else {
                    this.f18872r.m21421i();
                }
            }
            m20899K1(true);
            m20921U0();
            Trace.endSection();
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f18866o = new C4100y();
        this.f18868p = new C4098w();
        this.f18876t = new C4127t();
        this.f18880v = new RunnableC4076a();
        this.f18882w = new Rect();
        this.f18884x = new Rect();
        this.f18886y = new RectF();
        this.f18814C = new ArrayList();
        this.f18816D = new ArrayList();
        this.f18818E = new ArrayList();
        this.f18830K = 0;
        this.f18846S = false;
        this.f18847T = false;
        this.f18848U = 0;
        this.f18849V = 0;
        this.f18850W = f18809b1;
        this.f18855e0 = new C4112e();
        this.f18856f0 = 0;
        this.f18857g0 = -1;
        this.f18871q0 = Float.MIN_VALUE;
        this.f18873r0 = Float.MIN_VALUE;
        this.f18875s0 = true;
        this.f18877t0 = new RunnableC4074E();
        this.f18881v0 = f18806Y0 ? new RunnableC4115h.b() : null;
        this.f18883w0 = new C4071B();
        this.f18889z0 = false;
        this.f18811A0 = false;
        this.f18813B0 = new C4090o();
        this.f18815C0 = false;
        this.f18819E0 = new int[2];
        this.f18823G0 = new int[2];
        this.f18825H0 = new int[2];
        this.f18827I0 = new int[2];
        this.f18829J0 = new ArrayList();
        this.f18831K0 = new RunnableC4077b();
        this.f18835M0 = 0;
        this.f18837N0 = 0;
        this.f18841P0 = new C4079d();
        C4080e c4080e = new C4080e();
        this.f18843Q0 = c4080e;
        this.f18845R0 = new C1914o(getContext(), c4080e);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f18863m0 = viewConfiguration.getScaledTouchSlop();
        this.f18871q0 = AbstractC1892d0.m9123f(viewConfiguration, context);
        this.f18873r0 = AbstractC1892d0.m9127j(viewConfiguration, context);
        this.f18867o0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f18869p0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f18864n = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f18855e0.m21126v(this.f18813B0);
        m20968y0();
        m20830A0();
        m20878z0();
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f18842Q = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C4122o(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2106c.f9057a, i8, 0);
        AbstractC1883a0.m8987b0(this, context, AbstractC2106c.f9057a, attributeSet, typedArrayObtainStyledAttributes, i8, 0);
        String string = typedArrayObtainStyledAttributes.getString(AbstractC2106c.f9066j);
        if (typedArrayObtainStyledAttributes.getInt(AbstractC2106c.f9060d, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f18878u = typedArrayObtainStyledAttributes.getBoolean(AbstractC2106c.f9059c, true);
        boolean z8 = typedArrayObtainStyledAttributes.getBoolean(AbstractC2106c.f9061e, false);
        this.f18826I = z8;
        if (z8) {
            m20882B0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(AbstractC2106c.f9064h), typedArrayObtainStyledAttributes.getDrawable(AbstractC2106c.f9065i), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(AbstractC2106c.f9062f), typedArrayObtainStyledAttributes.getDrawable(AbstractC2106c.f9063g));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f18839O0 = context.getPackageManager().hasSystemFeature("android.hardware.rotaryencoder.lowres");
        m20829A(context, string, attributeSet, i8, 0);
        int[] iArr = f18802U0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i8, 0);
        AbstractC1883a0.m8987b0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i8, 0);
        boolean z9 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z9);
        AbstractC2503a.m11958d(this, true);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$z */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4101z extends AbstractC2569a {
        public static final Parcelable.Creator<C4101z> CREATOR = new a();

        /* JADX INFO: renamed from: p */
        Parcelable f19017p;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$z$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4101z createFromParcel(Parcel parcel) {
                return new C4101z(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C4101z createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4101z(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C4101z[] newArray(int i8) {
                return new C4101z[i8];
            }
        }

        C4101z(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f19017p = parcel.readParcelable(classLoader == null ? AbstractC4092q.class.getClassLoader() : classLoader);
        }

        /* JADX INFO: renamed from: c */
        void m21298c(C4101z c4101z) {
            this.f19017p = c4101z.f19017p;
        }

        @Override // p189V.AbstractC2569a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeParcelable(this.f19017p, 0);
        }

        C4101z(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$r */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4093r extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        AbstractC4075F f18997a;

        /* JADX INFO: renamed from: b */
        final Rect f18998b;

        /* JADX INFO: renamed from: c */
        boolean f18999c;

        /* JADX INFO: renamed from: d */
        boolean f19000d;

        public C4093r(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f18998b = new Rect();
            this.f18999c = true;
            this.f19000d = false;
        }

        /* JADX INFO: renamed from: a */
        public int m21228a() {
            return this.f18997a.m21031k();
        }

        /* JADX INFO: renamed from: b */
        public int m21229b() {
            return this.f18997a.m21035o();
        }

        /* JADX INFO: renamed from: c */
        public boolean m21230c() {
            return this.f18997a.m21009A();
        }

        /* JADX INFO: renamed from: d */
        public boolean m21231d() {
            return this.f18997a.m21044x();
        }

        /* JADX INFO: renamed from: e */
        public boolean m21232e() {
            return this.f18997a.m21042v();
        }

        /* JADX INFO: renamed from: f */
        public boolean m21233f() {
            return this.f18997a.m21010B();
        }

        public C4093r(int i8, int i9) {
            super(i8, i9);
            this.f18998b = new Rect();
            this.f18999c = true;
            this.f19000d = false;
        }

        public C4093r(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f18998b = new Rect();
            this.f18999c = true;
            this.f19000d = false;
        }

        public C4093r(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f18998b = new Rect();
            this.f18999c = true;
            this.f19000d = false;
        }

        public C4093r(C4093r c4093r) {
            super((ViewGroup.LayoutParams) c4093r);
            this.f18998b = new Rect();
            this.f18999c = true;
            this.f19000d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC4092q abstractC4092q = this.f18810A;
        if (abstractC4092q != null) {
            return abstractC4092q.mo18135L(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m20920U());
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4083h {

        /* JADX INFO: renamed from: a */
        private final C4084i f18955a = new C4084i();

        /* JADX INFO: renamed from: b */
        private boolean f18956b = false;

        /* JADX INFO: renamed from: c */
        private a f18957c = a.ALLOW;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$h$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        /* JADX INFO: renamed from: A */
        public final void m21071A(int i8) {
            this.f18955a.m21099g(i8, 1);
        }

        /* JADX INFO: renamed from: C */
        public abstract void mo5148C(AbstractC4075F abstractC4075F, int i8);

        /* JADX INFO: renamed from: D */
        public void mo18344D(AbstractC4075F abstractC4075F, int i8, List list) {
            mo5148C(abstractC4075F, i8);
        }

        /* JADX INFO: renamed from: E */
        public abstract AbstractC4075F mo5149E(ViewGroup viewGroup, int i8);

        /* JADX INFO: renamed from: G */
        public boolean mo18345G(AbstractC4075F abstractC4075F) {
            return false;
        }

        /* JADX INFO: renamed from: K */
        public void m21074K(AbstractC4085j abstractC4085j) {
            this.f18955a.registerObserver(abstractC4085j);
        }

        /* JADX INFO: renamed from: L */
        public void m21075L(boolean z8) {
            if (m21081p()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f18956b = z8;
        }

        /* JADX INFO: renamed from: M */
        public void m21076M(AbstractC4085j abstractC4085j) {
            this.f18955a.unregisterObserver(abstractC4085j);
        }

        /* JADX INFO: renamed from: i */
        public final void m21077i(AbstractC4075F abstractC4075F, int i8) {
            boolean z8 = abstractC4075F.f18935F == null;
            if (z8) {
                abstractC4075F.f18938p = i8;
                if (m21082q()) {
                    abstractC4075F.f18940r = mo18362n(i8);
                }
                abstractC4075F.m21016H(1, 519);
                if (AbstractC1512t.m7000c()) {
                    Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(abstractC4075F.f18941s)));
                }
            }
            abstractC4075F.f18935F = this;
            if (RecyclerView.f18800S0) {
                if (abstractC4075F.f18936n.getParent() == null && abstractC4075F.f18936n.isAttachedToWindow() != abstractC4075F.m21046z()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + abstractC4075F.m21046z() + ", attached to window: " + abstractC4075F.f18936n.isAttachedToWindow() + ", holder: " + abstractC4075F);
                }
                if (abstractC4075F.f18936n.getParent() == null && abstractC4075F.f18936n.isAttachedToWindow()) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + abstractC4075F);
                }
            }
            mo18344D(abstractC4075F, i8, abstractC4075F.m21037q());
            if (z8) {
                abstractC4075F.m21026e();
                ViewGroup.LayoutParams layoutParams = abstractC4075F.f18936n.getLayoutParams();
                if (layoutParams instanceof C4093r) {
                    ((C4093r) layoutParams).f18999c = true;
                }
                Trace.endSection();
            }
        }

        /* JADX INFO: renamed from: j */
        boolean m21078j() {
            int iOrdinal = this.f18957c.ordinal();
            if (iOrdinal != 1) {
                return iOrdinal != 2;
            }
            return mo5153m() > 0;
        }

        /* JADX INFO: renamed from: k */
        public final AbstractC4075F m21079k(ViewGroup viewGroup, int i8) {
            try {
                if (AbstractC1512t.m7000c()) {
                    Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(i8)));
                }
                AbstractC4075F abstractC4075FMo5149E = mo5149E(viewGroup, i8);
                if (abstractC4075FMo5149E.f18936n.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                abstractC4075FMo5149E.f18941s = i8;
                Trace.endSection();
                return abstractC4075FMo5149E;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }

        /* JADX INFO: renamed from: l */
        public int m21080l(AbstractC4083h abstractC4083h, AbstractC4075F abstractC4075F, int i8) {
            if (abstractC4083h == this) {
                return i8;
            }
            return -1;
        }

        /* JADX INFO: renamed from: m */
        public abstract int mo5153m();

        /* JADX INFO: renamed from: n */
        public long mo18362n(int i8) {
            return -1L;
        }

        /* JADX INFO: renamed from: o */
        public int mo6825o(int i8) {
            return 0;
        }

        /* JADX INFO: renamed from: p */
        public final boolean m21081p() {
            return this.f18955a.m21093a();
        }

        /* JADX INFO: renamed from: q */
        public final boolean m21082q() {
            return this.f18956b;
        }

        /* JADX INFO: renamed from: r */
        public final void m21083r() {
            this.f18955a.m21094b();
        }

        /* JADX INFO: renamed from: s */
        public final void m21084s(int i8) {
            this.f18955a.m21096d(i8, 1);
        }

        /* JADX INFO: renamed from: t */
        public final void m21085t(int i8, Object obj) {
            this.f18955a.m21097e(i8, 1, obj);
        }

        /* JADX INFO: renamed from: u */
        public final void m21086u(int i8) {
            this.f18955a.m21098f(i8, 1);
        }

        /* JADX INFO: renamed from: v */
        public final void m21087v(int i8, int i9) {
            this.f18955a.m21095c(i8, i9);
        }

        /* JADX INFO: renamed from: w */
        public final void m21088w(int i8, int i9) {
            this.f18955a.m21096d(i8, i9);
        }

        /* JADX INFO: renamed from: x */
        public final void m21089x(int i8, int i9, Object obj) {
            this.f18955a.m21097e(i8, i9, obj);
        }

        /* JADX INFO: renamed from: y */
        public final void m21090y(int i8, int i9) {
            this.f18955a.m21098f(i8, i9);
        }

        /* JADX INFO: renamed from: z */
        public final void m21091z(int i8, int i9) {
            this.f18955a.m21099g(i8, i9);
        }

        /* JADX INFO: renamed from: B */
        public void m21072B(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: F */
        public void m21073F(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: H */
        public void mo6816H(AbstractC4075F abstractC4075F) {
        }

        /* JADX INFO: renamed from: I */
        public void mo18346I(AbstractC4075F abstractC4075F) {
        }

        /* JADX INFO: renamed from: J */
        public void mo6817J(AbstractC4075F abstractC4075F) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4089n {

        /* JADX INFO: renamed from: a */
        private a f18962a = null;

        /* JADX INFO: renamed from: b */
        private ArrayList f18963b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private long f18964c = 120;

        /* JADX INFO: renamed from: d */
        private long f18965d = 120;

        /* JADX INFO: renamed from: e */
        private long f18966e = 250;

        /* JADX INFO: renamed from: f */
        private long f18967f = 250;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        interface a {
            /* JADX INFO: renamed from: a */
            void mo21127a(AbstractC4075F abstractC4075F);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static class b {

            /* JADX INFO: renamed from: a */
            public int f18968a;

            /* JADX INFO: renamed from: b */
            public int f18969b;

            /* JADX INFO: renamed from: c */
            public int f18970c;

            /* JADX INFO: renamed from: d */
            public int f18971d;

            /* JADX INFO: renamed from: a */
            public b m21128a(AbstractC4075F abstractC4075F) {
                return m21129b(abstractC4075F, 0);
            }

            /* JADX INFO: renamed from: b */
            public b m21129b(AbstractC4075F abstractC4075F, int i8) {
                View view = abstractC4075F.f18936n;
                this.f18968a = view.getLeft();
                this.f18969b = view.getTop();
                this.f18970c = view.getRight();
                this.f18971d = view.getBottom();
                return this;
            }
        }

        /* JADX INFO: renamed from: e */
        static int m21105e(AbstractC4075F abstractC4075F) {
            int i8 = abstractC4075F.f18945w;
            int i9 = i8 & 14;
            if (abstractC4075F.m21042v()) {
                return 4;
            }
            if ((i8 & 4) == 0) {
                int iM21036p = abstractC4075F.m21036p();
                int iM21031k = abstractC4075F.m21031k();
                if (iM21036p != -1 && iM21031k != -1 && iM21036p != iM21031k) {
                    return i9 | 2048;
                }
            }
            return i9;
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo21106a(AbstractC4075F abstractC4075F, b bVar, b bVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo21107b(AbstractC4075F abstractC4075F, AbstractC4075F abstractC4075F2, b bVar, b bVar2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo21108c(AbstractC4075F abstractC4075F, b bVar, b bVar2);

        /* JADX INFO: renamed from: d */
        public abstract boolean mo21109d(AbstractC4075F abstractC4075F, b bVar, b bVar2);

        /* JADX INFO: renamed from: f */
        public abstract boolean mo21110f(AbstractC4075F abstractC4075F);

        /* JADX INFO: renamed from: g */
        public boolean mo21111g(AbstractC4075F abstractC4075F, List list) {
            return mo21110f(abstractC4075F);
        }

        /* JADX INFO: renamed from: h */
        public final void m21112h(AbstractC4075F abstractC4075F) {
            m21122r(abstractC4075F);
            a aVar = this.f18962a;
            if (aVar != null) {
                aVar.mo21127a(abstractC4075F);
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m21113i() {
            if (this.f18963b.size() <= 0) {
                this.f18963b.clear();
            } else {
                AbstractC3307b.m14783a(this.f18963b.get(0));
                throw null;
            }
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo21114j(AbstractC4075F abstractC4075F);

        /* JADX INFO: renamed from: k */
        public abstract void mo21115k();

        /* JADX INFO: renamed from: l */
        public long m21116l() {
            return this.f18964c;
        }

        /* JADX INFO: renamed from: m */
        public long m21117m() {
            return this.f18967f;
        }

        /* JADX INFO: renamed from: n */
        public long m21118n() {
            return this.f18966e;
        }

        /* JADX INFO: renamed from: o */
        public long m21119o() {
            return this.f18965d;
        }

        /* JADX INFO: renamed from: p */
        public abstract boolean mo21120p();

        /* JADX INFO: renamed from: q */
        public b m21121q() {
            return new b();
        }

        /* JADX INFO: renamed from: s */
        public b m21123s(C4071B c4071b, AbstractC4075F abstractC4075F) {
            return m21121q().m21128a(abstractC4075F);
        }

        /* JADX INFO: renamed from: t */
        public b m21124t(C4071B c4071b, AbstractC4075F abstractC4075F, int i8, List list) {
            return m21121q().m21128a(abstractC4075F);
        }

        /* JADX INFO: renamed from: u */
        public abstract void mo21125u();

        /* JADX INFO: renamed from: v */
        void m21126v(a aVar) {
            this.f18962a = aVar;
        }

        /* JADX INFO: renamed from: r */
        public void m21122r(AbstractC4075F abstractC4075F) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4092q {

        /* JADX INFO: renamed from: a */
        C4111d f18973a;

        /* JADX INFO: renamed from: b */
        RecyclerView f18974b;

        /* JADX INFO: renamed from: c */
        private final C4126s.b f18975c;

        /* JADX INFO: renamed from: d */
        private final C4126s.b f18976d;

        /* JADX INFO: renamed from: e */
        C4126s f18977e;

        /* JADX INFO: renamed from: f */
        C4126s f18978f;

        /* JADX INFO: renamed from: g */
        AbstractC4070A f18979g;

        /* JADX INFO: renamed from: h */
        boolean f18980h;

        /* JADX INFO: renamed from: i */
        boolean f18981i;

        /* JADX INFO: renamed from: j */
        boolean f18982j;

        /* JADX INFO: renamed from: k */
        private boolean f18983k;

        /* JADX INFO: renamed from: l */
        private boolean f18984l;

        /* JADX INFO: renamed from: m */
        int f18985m;

        /* JADX INFO: renamed from: n */
        boolean f18986n;

        /* JADX INFO: renamed from: o */
        private int f18987o;

        /* JADX INFO: renamed from: p */
        private int f18988p;

        /* JADX INFO: renamed from: q */
        private int f18989q;

        /* JADX INFO: renamed from: r */
        private int f18990r;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements C4126s.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.C4126s.b
            /* JADX INFO: renamed from: a */
            public View mo21222a(int i8) {
                return AbstractC4092q.this.m21170O(i8);
            }

            @Override // androidx.recyclerview.widget.C4126s.b
            /* JADX INFO: renamed from: b */
            public int mo21223b(View view) {
                return AbstractC4092q.this.mo18162W(view) - ((ViewGroup.MarginLayoutParams) ((C4093r) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.C4126s.b
            /* JADX INFO: renamed from: c */
            public int mo21224c() {
                return AbstractC4092q.this.m21195j0();
            }

            @Override // androidx.recyclerview.widget.C4126s.b
            /* JADX INFO: renamed from: d */
            public int mo21225d() {
                return AbstractC4092q.this.m21211t0() - AbstractC4092q.this.m21196k0();
            }

            @Override // androidx.recyclerview.widget.C4126s.b
            /* JADX INFO: renamed from: e */
            public int mo21226e(View view) {
                return AbstractC4092q.this.mo18173Z(view) + ((ViewGroup.MarginLayoutParams) ((C4093r) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b implements C4126s.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.C4126s.b
            /* JADX INFO: renamed from: a */
            public View mo21222a(int i8) {
                return AbstractC4092q.this.m21170O(i8);
            }

            @Override // androidx.recyclerview.widget.C4126s.b
            /* JADX INFO: renamed from: b */
            public int mo21223b(View view) {
                return AbstractC4092q.this.mo18178a0(view) - ((ViewGroup.MarginLayoutParams) ((C4093r) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.C4126s.b
            /* JADX INFO: renamed from: c */
            public int mo21224c() {
                return AbstractC4092q.this.m21197l0();
            }

            @Override // androidx.recyclerview.widget.C4126s.b
            /* JADX INFO: renamed from: d */
            public int mo21225d() {
                return AbstractC4092q.this.m21182c0() - AbstractC4092q.this.m21193i0();
            }

            @Override // androidx.recyclerview.widget.C4126s.b
            /* JADX INFO: renamed from: e */
            public int mo21226e(View view) {
                return AbstractC4092q.this.mo18155U(view) + ((ViewGroup.MarginLayoutParams) ((C4093r) view.getLayoutParams())).bottomMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public interface c {
            /* JADX INFO: renamed from: a */
            void mo21227a(int i8, int i9);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q$d */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static class d {

            /* JADX INFO: renamed from: a */
            public int f18993a;

            /* JADX INFO: renamed from: b */
            public int f18994b;

            /* JADX INFO: renamed from: c */
            public boolean f18995c;

            /* JADX INFO: renamed from: d */
            public boolean f18996d;
        }

        public AbstractC4092q() {
            a aVar = new a();
            this.f18975c = aVar;
            b bVar = new b();
            this.f18976d = bVar;
            this.f18977e = new C4126s(aVar);
            this.f18978f = new C4126s(bVar);
            this.f18980h = false;
            this.f18981i = false;
            this.f18982j = false;
            this.f18983k = true;
            this.f18984l = true;
        }

        /* JADX INFO: renamed from: C1 */
        private void m21134C1(C4098w c4098w, int i8, View view) {
            AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(view);
            if (abstractC4075FM20863o0.m21020L()) {
                if (RecyclerView.f18801T0) {
                    Log.d("RecyclerView", "ignoring view " + abstractC4075FM20863o0);
                    return;
                }
                return;
            }
            if (abstractC4075FM20863o0.m21042v() && !abstractC4075FM20863o0.m21044x() && !this.f18974b.f18888z.m21082q()) {
                m21220x1(i8);
                c4098w.m21265H(abstractC4075FM20863o0);
            } else {
                m21149D(i8);
                c4098w.m21266I(view);
                this.f18974b.f18876t.m21633k(abstractC4075FM20863o0);
            }
        }

        /* JADX INFO: renamed from: D0 */
        private static boolean m21135D0(int i8, int i9, int i10) {
            int mode = View.MeasureSpec.getMode(i9);
            int size = View.MeasureSpec.getSize(i9);
            if (i10 > 0 && i8 != i10) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i8;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i8;
            }
            return true;
        }

        /* JADX INFO: renamed from: E */
        private void m21136E(int i8, View view) {
            this.f18973a.m21444d(i8);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        /* JADX INFO: renamed from: Q */
        public static int m21137Q(int i8, int i9, int i10, int i11, boolean z8) {
            int iMax = Math.max(0, i8 - i10);
            if (z8) {
                if (i11 >= 0) {
                    i9 = 1073741824;
                } else if (i11 != -1 || (i9 != Integer.MIN_VALUE && (i9 == 0 || i9 != 1073741824))) {
                    i9 = 0;
                    i11 = 0;
                } else {
                    i11 = iMax;
                }
            } else if (i11 >= 0) {
                i9 = 1073741824;
            } else if (i11 == -1) {
                i11 = iMax;
            } else if (i11 != -2) {
                i9 = 0;
                i11 = 0;
            } else if (i9 == Integer.MIN_VALUE || i9 == 1073741824) {
                i11 = iMax;
                i9 = Integer.MIN_VALUE;
            } else {
                i11 = iMax;
                i9 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i11, i9);
        }

        /* JADX INFO: renamed from: R */
        private int[] m21138R(View view, Rect rect) {
            int iM21195j0 = m21195j0();
            int iM21197l0 = m21197l0();
            int iM21211t0 = m21211t0() - m21196k0();
            int iM21182c0 = m21182c0() - m21193i0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i8 = left - iM21195j0;
            int iMin = Math.min(0, i8);
            int i9 = top - iM21197l0;
            int iMin2 = Math.min(0, i9);
            int i10 = iWidth - iM21211t0;
            int iMax = Math.max(0, i10);
            int iMax2 = Math.max(0, iHeight - iM21182c0);
            if (m21185e0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i8, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i10);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i9, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        /* JADX INFO: renamed from: k */
        private void m21139k(View view, int i8, boolean z8) {
            AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(view);
            if (z8 || abstractC4075FM20863o0.m21044x()) {
                this.f18974b.f18876t.m21624b(abstractC4075FM20863o0);
            } else {
                this.f18974b.f18876t.m21637p(abstractC4075FM20863o0);
            }
            C4093r c4093r = (C4093r) view.getLayoutParams();
            if (abstractC4075FM20863o0.m21022N() || abstractC4075FM20863o0.m21045y()) {
                if (abstractC4075FM20863o0.m21045y()) {
                    abstractC4075FM20863o0.m21021M();
                } else {
                    abstractC4075FM20863o0.m21027f();
                }
                this.f18973a.m21443c(view, i8, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f18974b) {
                int iM21451m = this.f18973a.m21451m(view);
                if (i8 == -1) {
                    i8 = this.f18973a.m21447g();
                }
                if (iM21451m == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f18974b.indexOfChild(view) + this.f18974b.m20920U());
                }
                if (iM21451m != i8) {
                    this.f18974b.f18810A.m21159I0(iM21451m, i8);
                }
            } else {
                this.f18973a.m21441a(view, i8, false);
                c4093r.f18999c = true;
                AbstractC4070A abstractC4070A = this.f18979g;
                if (abstractC4070A != null && abstractC4070A.m20977h()) {
                    this.f18979g.m20980k(view);
                }
            }
            if (c4093r.f19000d) {
                if (RecyclerView.f18801T0) {
                    Log.d("RecyclerView", "consuming pending invalidate on child " + c4093r.f18997a);
                }
                abstractC4075FM20863o0.f18936n.invalidate();
                c4093r.f19000d = false;
            }
        }

        /* JADX INFO: renamed from: n0 */
        public static d m21140n0(Context context, AttributeSet attributeSet, int i8, int i9) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2106c.f9057a, i8, i9);
            dVar.f18993a = typedArrayObtainStyledAttributes.getInt(AbstractC2106c.f9058b, 1);
            dVar.f18994b = typedArrayObtainStyledAttributes.getInt(AbstractC2106c.f9068l, 1);
            dVar.f18995c = typedArrayObtainStyledAttributes.getBoolean(AbstractC2106c.f9067k, false);
            dVar.f18996d = typedArrayObtainStyledAttributes.getBoolean(AbstractC2106c.f9069m, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        /* JADX INFO: renamed from: s */
        public static int m21141s(int i8, int i9, int i10) {
            int mode = View.MeasureSpec.getMode(i8);
            int size = View.MeasureSpec.getSize(i8);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i9, i10) : size;
            }
            return Math.min(size, Math.max(i9, i10));
        }

        /* JADX INFO: renamed from: z0 */
        private boolean m21142z0(RecyclerView recyclerView, int i8, int i9) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iM21195j0 = m21195j0();
            int iM21197l0 = m21197l0();
            int iM21211t0 = m21211t0() - m21196k0();
            int iM21182c0 = m21182c0() - m21193i0();
            Rect rect = this.f18974b.f18882w;
            mo18159V(focusedChild, rect);
            return rect.left - i8 < iM21211t0 && rect.right - i8 > iM21195j0 && rect.top - i9 < iM21182c0 && rect.bottom - i9 > iM21197l0;
        }

        /* JADX INFO: renamed from: A */
        public int mo20730A(C4071B c4071b) {
            return 0;
        }

        /* JADX INFO: renamed from: A0 */
        public final boolean m21143A0() {
            return this.f18984l;
        }

        /* JADX INFO: renamed from: A1 */
        public void m21144A1() {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* JADX INFO: renamed from: B */
        public void m21145B(C4098w c4098w) {
            for (int iM21172P = m21172P() - 1; iM21172P >= 0; iM21172P--) {
                m21134C1(c4098w, iM21172P, m21170O(iM21172P));
            }
        }

        /* JADX INFO: renamed from: B0 */
        public boolean m21146B0(C4098w c4098w, C4071B c4071b) {
            return false;
        }

        /* JADX INFO: renamed from: B1 */
        public void m21147B1() {
            this.f18980h = true;
        }

        /* JADX INFO: renamed from: C */
        public void m21148C(View view, C4098w c4098w) {
            m21134C1(c4098w, this.f18973a.m21451m(view), view);
        }

        /* JADX INFO: renamed from: C0 */
        public boolean mo20783C0() {
            return false;
        }

        /* JADX INFO: renamed from: D */
        public void m21149D(int i8) {
            m21136E(i8, m21170O(i8));
        }

        /* JADX INFO: renamed from: D1 */
        public abstract int mo18123D1(int i8, C4098w c4098w, C4071B c4071b);

        /* JADX INFO: renamed from: E0 */
        public boolean m21150E0() {
            AbstractC4070A abstractC4070A = this.f18979g;
            return abstractC4070A != null && abstractC4070A.m20977h();
        }

        /* JADX INFO: renamed from: E1 */
        public abstract void mo18126E1(int i8);

        /* JADX INFO: renamed from: F */
        void m21151F(RecyclerView recyclerView) {
            this.f18981i = true;
            mo21168N0(recyclerView);
        }

        /* JADX INFO: renamed from: F0 */
        public boolean m21152F0(View view, boolean z8, boolean z9) {
            boolean z10 = this.f18977e.m21616b(view, 24579) && this.f18978f.m21616b(view, 24579);
            return z8 ? z10 : !z10;
        }

        /* JADX INFO: renamed from: F1 */
        public abstract int mo18127F1(int i8, C4098w c4098w, C4071B c4071b);

        /* JADX INFO: renamed from: G */
        void m21153G(RecyclerView recyclerView, C4098w c4098w) {
            this.f18981i = false;
            mo20791P0(recyclerView, c4098w);
        }

        /* JADX INFO: renamed from: G0 */
        public void m21154G0(View view, int i8, int i9, int i10, int i11) {
            C4093r c4093r = (C4093r) view.getLayoutParams();
            Rect rect = c4093r.f18998b;
            view.layout(i8 + rect.left + ((ViewGroup.MarginLayoutParams) c4093r).leftMargin, i9 + rect.top + ((ViewGroup.MarginLayoutParams) c4093r).topMargin, (i10 - rect.right) - ((ViewGroup.MarginLayoutParams) c4093r).rightMargin, (i11 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c4093r).bottomMargin);
        }

        /* JADX INFO: renamed from: G1 */
        void m21155G1(RecyclerView recyclerView) {
            m21160I1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        /* JADX INFO: renamed from: H */
        public View m21156H(View view) {
            View viewM20924W;
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView == null || (viewM20924W = recyclerView.m20924W(view)) == null || this.f18973a.m21452n(viewM20924W)) {
                return null;
            }
            return viewM20924W;
        }

        /* JADX INFO: renamed from: H0 */
        public void mo21157H0(View view, int i8, int i9) {
            C4093r c4093r = (C4093r) view.getLayoutParams();
            Rect rectM20958s0 = this.f18974b.m20958s0(view);
            int i10 = i8 + rectM20958s0.left + rectM20958s0.right;
            int i11 = i9 + rectM20958s0.top + rectM20958s0.bottom;
            int iM21137Q = m21137Q(m21211t0(), m21213u0(), m21195j0() + m21196k0() + ((ViewGroup.MarginLayoutParams) c4093r).leftMargin + ((ViewGroup.MarginLayoutParams) c4093r).rightMargin + i10, ((ViewGroup.MarginLayoutParams) c4093r).width, mo18220p());
            int iM21137Q2 = m21137Q(m21182c0(), m21183d0(), m21197l0() + m21193i0() + ((ViewGroup.MarginLayoutParams) c4093r).topMargin + ((ViewGroup.MarginLayoutParams) c4093r).bottomMargin + i11, ((ViewGroup.MarginLayoutParams) c4093r).height, mo18225q());
            if (m21169N1(view, iM21137Q, iM21137Q2, c4093r)) {
                view.measure(iM21137Q, iM21137Q2);
            }
        }

        /* JADX INFO: renamed from: H1 */
        public final void m21158H1(boolean z8) {
            if (z8 != this.f18984l) {
                this.f18984l = z8;
                this.f18985m = 0;
                RecyclerView recyclerView = this.f18974b;
                if (recyclerView != null) {
                    recyclerView.f18868p.m21272P();
                }
            }
        }

        /* JADX INFO: renamed from: I */
        public View mo20788I(int i8) {
            int iM21172P = m21172P();
            for (int i9 = 0; i9 < iM21172P; i9++) {
                View viewM21170O = m21170O(i9);
                AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(viewM21170O);
                if (abstractC4075FM20863o0 != null && abstractC4075FM20863o0.m21035o() == i8 && !abstractC4075FM20863o0.m21020L() && (this.f18974b.f18883w0.m20998h() || !abstractC4075FM20863o0.m21044x())) {
                    return viewM21170O;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: I0 */
        public void m21159I0(int i8, int i9) {
            View viewM21170O = m21170O(i8);
            if (viewM21170O != null) {
                m21149D(i8);
                m21199m(viewM21170O, i9);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i8 + this.f18974b.toString());
            }
        }

        /* JADX INFO: renamed from: I1 */
        void m21160I1(int i8, int i9) {
            this.f18989q = View.MeasureSpec.getSize(i8);
            int mode = View.MeasureSpec.getMode(i8);
            this.f18987o = mode;
            if (mode == 0 && !RecyclerView.f18805X0) {
                this.f18989q = 0;
            }
            this.f18990r = View.MeasureSpec.getSize(i9);
            int mode2 = View.MeasureSpec.getMode(i9);
            this.f18988p = mode2;
            if (mode2 != 0 || RecyclerView.f18805X0) {
                return;
            }
            this.f18990r = 0;
        }

        /* JADX INFO: renamed from: J */
        public abstract C4093r mo18132J();

        /* JADX INFO: renamed from: J0 */
        public void mo21161J0(int i8) {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView != null) {
                recyclerView.m20903M0(i8);
            }
        }

        /* JADX INFO: renamed from: J1 */
        public void m21162J1(int i8, int i9) {
            this.f18974b.setMeasuredDimension(i8, i9);
        }

        /* JADX INFO: renamed from: K */
        public C4093r mo18133K(Context context, AttributeSet attributeSet) {
            return new C4093r(context, attributeSet);
        }

        /* JADX INFO: renamed from: K0 */
        public void mo21163K0(int i8) {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView != null) {
                recyclerView.m20906N0(i8);
            }
        }

        /* JADX INFO: renamed from: K1 */
        public void mo20732K1(Rect rect, int i8, int i9) {
            m21162J1(m21141s(i8, rect.width() + m21195j0() + m21196k0(), m21190h0()), m21141s(i9, rect.height() + m21197l0() + m21193i0(), m21188g0()));
        }

        /* JADX INFO: renamed from: L */
        public C4093r mo18135L(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof C4093r) {
                return new C4093r((C4093r) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4093r((ViewGroup.MarginLayoutParams) layoutParams) : new C4093r(layoutParams);
        }

        /* JADX INFO: renamed from: L1 */
        void m21164L1(int i8, int i9) {
            int iM21172P = m21172P();
            if (iM21172P == 0) {
                this.f18974b.m20881B(i8, i9);
                return;
            }
            int i10 = Integer.MIN_VALUE;
            int i11 = Integer.MAX_VALUE;
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            for (int i14 = 0; i14 < iM21172P; i14++) {
                View viewM21170O = m21170O(i14);
                Rect rect = this.f18974b.f18882w;
                mo18159V(viewM21170O, rect);
                int i15 = rect.left;
                if (i15 < i13) {
                    i13 = i15;
                }
                int i16 = rect.right;
                if (i16 > i10) {
                    i10 = i16;
                }
                int i17 = rect.top;
                if (i17 < i11) {
                    i11 = i17;
                }
                int i18 = rect.bottom;
                if (i18 > i12) {
                    i12 = i18;
                }
            }
            this.f18974b.f18882w.set(i13, i11, i10, i12);
            mo20732K1(this.f18974b.f18882w, i8, i9);
        }

        /* JADX INFO: renamed from: M */
        public int m21165M() {
            return -1;
        }

        /* JADX INFO: renamed from: M0 */
        public boolean mo18139M0(RecyclerView recyclerView, ArrayList arrayList, int i8, int i9) {
            return false;
        }

        /* JADX INFO: renamed from: M1 */
        void m21166M1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f18974b = null;
                this.f18973a = null;
                this.f18989q = 0;
                this.f18990r = 0;
            } else {
                this.f18974b = recyclerView;
                this.f18973a = recyclerView.f18874s;
                this.f18989q = recyclerView.getWidth();
                this.f18990r = recyclerView.getHeight();
            }
            this.f18987o = 1073741824;
            this.f18988p = 1073741824;
        }

        /* JADX INFO: renamed from: N */
        public int m21167N(View view) {
            return ((C4093r) view.getLayoutParams()).f18998b.bottom;
        }

        /* JADX INFO: renamed from: N1 */
        boolean m21169N1(View view, int i8, int i9, C4093r c4093r) {
            return (!view.isLayoutRequested() && this.f18983k && m21135D0(view.getWidth(), i8, ((ViewGroup.MarginLayoutParams) c4093r).width) && m21135D0(view.getHeight(), i9, ((ViewGroup.MarginLayoutParams) c4093r).height)) ? false : true;
        }

        /* JADX INFO: renamed from: O */
        public View m21170O(int i8) {
            C4111d c4111d = this.f18973a;
            if (c4111d != null) {
                return c4111d.m21446f(i8);
            }
            return null;
        }

        /* JADX INFO: renamed from: O1 */
        boolean mo20790O1() {
            return false;
        }

        /* JADX INFO: renamed from: P */
        public int m21172P() {
            C4111d c4111d = this.f18973a;
            if (c4111d != null) {
                return c4111d.m21447g();
            }
            return 0;
        }

        /* JADX INFO: renamed from: P0 */
        public void mo20791P0(RecyclerView recyclerView, C4098w c4098w) {
            m21171O0(recyclerView);
        }

        /* JADX INFO: renamed from: P1 */
        boolean m21173P1(View view, int i8, int i9, C4093r c4093r) {
            return (this.f18983k && m21135D0(view.getMeasuredWidth(), i8, ((ViewGroup.MarginLayoutParams) c4093r).width) && m21135D0(view.getMeasuredHeight(), i9, ((ViewGroup.MarginLayoutParams) c4093r).height)) ? false : true;
        }

        /* JADX INFO: renamed from: Q0 */
        public View mo20733Q0(View view, int i8, C4098w c4098w, C4071B c4071b) {
            return null;
        }

        /* JADX INFO: renamed from: Q1 */
        public abstract void mo18146Q1(RecyclerView recyclerView, C4071B c4071b, int i8);

        /* JADX INFO: renamed from: R0 */
        public void mo20792R0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f18974b;
            m21175S0(recyclerView.f18868p, recyclerView.f18883w0, accessibilityEvent);
        }

        /* JADX INFO: renamed from: R1 */
        public void mo18148R1(AbstractC4070A abstractC4070A) {
            AbstractC4070A abstractC4070A2 = this.f18979g;
            if (abstractC4070A2 != null && abstractC4070A != abstractC4070A2 && abstractC4070A2.m20977h()) {
                this.f18979g.m20985r();
            }
            this.f18979g = abstractC4070A;
            abstractC4070A.m20984q(this.f18974b, this);
        }

        /* JADX INFO: renamed from: S */
        public boolean m21174S() {
            RecyclerView recyclerView = this.f18974b;
            return recyclerView != null && recyclerView.f18878u;
        }

        /* JADX INFO: renamed from: S0 */
        public void m21175S0(C4098w c4098w, C4071B c4071b, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z8 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f18974b.canScrollVertically(-1) && !this.f18974b.canScrollHorizontally(-1) && !this.f18974b.canScrollHorizontally(1)) {
                z8 = false;
            }
            accessibilityEvent.setScrollable(z8);
            AbstractC4083h abstractC4083h = this.f18974b.f18888z;
            if (abstractC4083h != null) {
                accessibilityEvent.setItemCount(abstractC4083h.mo5153m());
            }
        }

        /* JADX INFO: renamed from: S1 */
        void m21176S1() {
            AbstractC4070A abstractC4070A = this.f18979g;
            if (abstractC4070A != null) {
                abstractC4070A.m20985r();
            }
        }

        /* JADX INFO: renamed from: T */
        public int mo18151T(C4098w c4098w, C4071B c4071b) {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView == null || recyclerView.f18888z == null || !mo18220p()) {
                return 1;
            }
            return this.f18974b.f18888z.mo5153m();
        }

        /* JADX INFO: renamed from: T0 */
        void m21177T0(C2031y c2031y) {
            RecyclerView recyclerView = this.f18974b;
            mo18156U0(recyclerView.f18868p, recyclerView.f18883w0, c2031y);
        }

        /* JADX INFO: renamed from: T1 */
        public boolean mo18152T1() {
            return false;
        }

        /* JADX INFO: renamed from: U */
        public int mo18155U(View view) {
            return view.getBottom() + m21167N(view);
        }

        /* JADX INFO: renamed from: U0 */
        public void mo18156U0(C4098w c4098w, C4071B c4071b, C2031y c2031y) {
            if (this.f18974b.canScrollVertically(-1) || this.f18974b.canScrollHorizontally(-1)) {
                c2031y.m9553a(8192);
                c2031y.m9531K0(true);
                c2031y.m9591z0(true);
            }
            if (this.f18974b.canScrollVertically(1) || this.f18974b.canScrollHorizontally(1)) {
                c2031y.m9553a(4096);
                c2031y.m9531K0(true);
                c2031y.m9591z0(true);
            }
            c2031y.m9578s0(C2031y.g.m9610a(mo18221p0(c4098w, c4071b), mo18151T(c4098w, c4071b), m21146B0(c4098w, c4071b), m21206q0(c4098w, c4071b)));
        }

        /* JADX INFO: renamed from: V */
        public void mo18159V(View view, Rect rect) {
            RecyclerView.m20864p0(view, rect);
        }

        /* JADX INFO: renamed from: V0 */
        void m21178V0(View view, C2031y c2031y) {
            AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(view);
            if (abstractC4075FM20863o0 == null || abstractC4075FM20863o0.m21044x() || this.f18973a.m21452n(abstractC4075FM20863o0.f18936n)) {
                return;
            }
            RecyclerView recyclerView = this.f18974b;
            mo18163W0(recyclerView.f18868p, recyclerView.f18883w0, view, c2031y);
        }

        /* JADX INFO: renamed from: W */
        public int mo18162W(View view) {
            return view.getLeft() - m21186f0(view);
        }

        /* JADX INFO: renamed from: W0 */
        public void mo18163W0(C4098w c4098w, C4071B c4071b, View view, C2031y c2031y) {
            c2031y.m9580t0(C2031y.h.m9611f(mo18225q() ? m21200m0(view) : 0, 1, mo18220p() ? m21200m0(view) : 0, 1, false, false));
        }

        /* JADX INFO: renamed from: X */
        public int m21179X(View view) {
            Rect rect = ((C4093r) view.getLayoutParams()).f18998b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* JADX INFO: renamed from: X0 */
        public View mo18167X0(View view, int i8) {
            return null;
        }

        /* JADX INFO: renamed from: Y */
        public int m21180Y(View view) {
            Rect rect = ((C4093r) view.getLayoutParams()).f18998b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* JADX INFO: renamed from: Z */
        public int mo18173Z(View view) {
            return view.getRight() + m21204o0(view);
        }

        /* JADX INFO: renamed from: a0 */
        public int mo18178a0(View view) {
            return view.getTop() - m21208r0(view);
        }

        /* JADX INFO: renamed from: b0 */
        public View m21181b0() {
            View focusedChild;
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f18973a.m21452n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* JADX INFO: renamed from: c0 */
        public int m21182c0() {
            return this.f18990r;
        }

        /* JADX INFO: renamed from: d0 */
        public int m21183d0() {
            return this.f18988p;
        }

        /* JADX INFO: renamed from: d1 */
        public void mo20736d1(RecyclerView recyclerView, int i8, int i9, Object obj) {
            mo18186c1(recyclerView, i8, i9);
        }

        /* JADX INFO: renamed from: e */
        public int m21184e() {
            RecyclerView recyclerView = this.f18974b;
            AbstractC4083h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.mo5153m();
            }
            return 0;
        }

        /* JADX INFO: renamed from: e0 */
        public int m21185e0() {
            return this.f18974b.getLayoutDirection();
        }

        /* JADX INFO: renamed from: e1 */
        public abstract void mo18190e1(C4098w c4098w, C4071B c4071b);

        /* JADX INFO: renamed from: f0 */
        public int m21186f0(View view) {
            return ((C4093r) view.getLayoutParams()).f18998b.left;
        }

        /* JADX INFO: renamed from: g */
        public void m21187g(View view) {
            m21189h(view, -1);
        }

        /* JADX INFO: renamed from: g0 */
        public int m21188g0() {
            return AbstractC1883a0.m9028x(this.f18974b);
        }

        /* JADX INFO: renamed from: g1 */
        public void mo18197g1(C4098w c4098w, C4071B c4071b, int i8, int i9) {
            this.f18974b.m20881B(i8, i9);
        }

        /* JADX INFO: renamed from: h */
        public void m21189h(View view, int i8) {
            m21139k(view, i8, true);
        }

        /* JADX INFO: renamed from: h0 */
        public int m21190h0() {
            return AbstractC1883a0.m9029y(this.f18974b);
        }

        /* JADX INFO: renamed from: h1 */
        public boolean m21191h1(RecyclerView recyclerView, View view, View view2) {
            return m21150E0() || recyclerView.m20892G0();
        }

        /* JADX INFO: renamed from: i */
        public void m21192i(View view) {
            m21194j(view, -1);
        }

        /* JADX INFO: renamed from: i0 */
        public int m21193i0() {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        /* JADX INFO: renamed from: i1 */
        public boolean mo18204i1(RecyclerView recyclerView, C4071B c4071b, View view, View view2) {
            return m21191h1(recyclerView, view, view2);
        }

        /* JADX INFO: renamed from: j */
        public void m21194j(View view, int i8) {
            m21139k(view, i8, false);
        }

        /* JADX INFO: renamed from: j0 */
        public int m21195j0() {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        /* JADX INFO: renamed from: k0 */
        public int m21196k0() {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        /* JADX INFO: renamed from: k1 */
        public Parcelable mo18209k1() {
            return null;
        }

        /* JADX INFO: renamed from: l */
        public void mo20805l(String str) {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView != null) {
                recyclerView.m20956q(str);
            }
        }

        /* JADX INFO: renamed from: l0 */
        public int m21197l0() {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* JADX INFO: renamed from: m */
        public void m21199m(View view, int i8) {
            m21202n(view, i8, (C4093r) view.getLayoutParams());
        }

        /* JADX INFO: renamed from: m0 */
        public int m21200m0(View view) {
            return ((C4093r) view.getLayoutParams()).m21229b();
        }

        /* JADX INFO: renamed from: m1 */
        void m21201m1(AbstractC4070A abstractC4070A) {
            if (this.f18979g == abstractC4070A) {
                this.f18979g = null;
            }
        }

        /* JADX INFO: renamed from: n */
        public void m21202n(View view, int i8, C4093r c4093r) {
            AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(view);
            if (abstractC4075FM20863o0.m21044x()) {
                this.f18974b.f18876t.m21624b(abstractC4075FM20863o0);
            } else {
                this.f18974b.f18876t.m21637p(abstractC4075FM20863o0);
            }
            this.f18973a.m21443c(view, i8, c4093r, abstractC4075FM20863o0.m21044x());
        }

        /* JADX INFO: renamed from: n1 */
        boolean mo20738n1(int i8, Bundle bundle) {
            RecyclerView recyclerView = this.f18974b;
            return mo18217o1(recyclerView.f18868p, recyclerView.f18883w0, i8, bundle);
        }

        /* JADX INFO: renamed from: o */
        public void m21203o(View view, Rect rect) {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m20958s0(view));
            }
        }

        /* JADX INFO: renamed from: o0 */
        public int m21204o0(View view) {
            return ((C4093r) view.getLayoutParams()).f18998b.right;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0065 A[PHI: r11
          0x0065: PHI (r11v8 int) = (r11v5 int), (r11v18 int) binds: [B:27:0x0081, B:19:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: o1 */
        public boolean mo18217o1(C4098w c4098w, C4071B c4071b, int i8, Bundle bundle) {
            int iM21197l0;
            int iM21195j0;
            float f9;
            if (this.f18974b == null) {
                return false;
            }
            int iM21182c0 = m21182c0();
            int iM21211t0 = m21211t0();
            Rect rect = new Rect();
            if (this.f18974b.getMatrix().isIdentity() && this.f18974b.getGlobalVisibleRect(rect)) {
                iM21182c0 = rect.height();
                iM21211t0 = rect.width();
            }
            if (i8 == 4096) {
                iM21197l0 = this.f18974b.canScrollVertically(1) ? (iM21182c0 - m21197l0()) - m21193i0() : 0;
                if (this.f18974b.canScrollHorizontally(1)) {
                    iM21195j0 = (iM21211t0 - m21195j0()) - m21196k0();
                } else {
                    iM21195j0 = 0;
                }
            } else if (i8 != 8192) {
                iM21197l0 = 0;
                iM21195j0 = 0;
            } else {
                iM21197l0 = this.f18974b.canScrollVertically(-1) ? -((iM21182c0 - m21197l0()) - m21193i0()) : 0;
                if (this.f18974b.canScrollHorizontally(-1)) {
                    iM21195j0 = -((iM21211t0 - m21195j0()) - m21196k0());
                } else {
                    iM21195j0 = 0;
                }
            }
            if (iM21197l0 == 0 && iM21195j0 == 0) {
                return false;
            }
            if (bundle != null) {
                f9 = bundle.getFloat("androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT", 1.0f);
                if (f9 < 0.0f) {
                    if (!RecyclerView.f18800S0) {
                        return false;
                    }
                    throw new IllegalArgumentException("attempting to use ACTION_ARGUMENT_SCROLL_AMOUNT_FLOAT with a negative value (" + f9 + ")");
                }
            } else {
                f9 = 1.0f;
            }
            if (Float.compare(f9, Float.POSITIVE_INFINITY) != 0) {
                if (Float.compare(1.0f, f9) != 0 && Float.compare(0.0f, f9) != 0) {
                    iM21195j0 = (int) (iM21195j0 * f9);
                    iM21197l0 = (int) (iM21197l0 * f9);
                }
                this.f18974b.m20889E1(iM21195j0, iM21197l0, null, Integer.MIN_VALUE, true);
                return true;
            }
            RecyclerView recyclerView = this.f18974b;
            AbstractC4083h abstractC4083h = recyclerView.f18888z;
            if (abstractC4083h == null) {
                return false;
            }
            if (i8 == 4096) {
                recyclerView.mo18574F1(abstractC4083h.mo5153m() - 1);
            } else if (i8 == 8192) {
                recyclerView.mo18574F1(0);
            }
            return true;
        }

        /* JADX INFO: renamed from: p */
        public abstract boolean mo18220p();

        /* JADX INFO: renamed from: p0 */
        public int mo18221p0(C4098w c4098w, C4071B c4071b) {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView == null || recyclerView.f18888z == null || !mo18225q()) {
                return 1;
            }
            return this.f18974b.f18888z.mo5153m();
        }

        /* JADX INFO: renamed from: p1 */
        boolean m21205p1(View view, int i8, Bundle bundle) {
            RecyclerView recyclerView = this.f18974b;
            return m21207q1(recyclerView.f18868p, recyclerView.f18883w0, view, i8, bundle);
        }

        /* JADX INFO: renamed from: q */
        public abstract boolean mo18225q();

        /* JADX INFO: renamed from: q0 */
        public int m21206q0(C4098w c4098w, C4071B c4071b) {
            return 0;
        }

        /* JADX INFO: renamed from: q1 */
        public boolean m21207q1(C4098w c4098w, C4071B c4071b, View view, int i8, Bundle bundle) {
            return false;
        }

        /* JADX INFO: renamed from: r */
        public boolean mo18228r(C4093r c4093r) {
            return c4093r != null;
        }

        /* JADX INFO: renamed from: r0 */
        public int m21208r0(View view) {
            return ((C4093r) view.getLayoutParams()).f18998b.top;
        }

        /* JADX INFO: renamed from: r1 */
        public void mo18229r1(C4098w c4098w) {
            for (int iM21172P = m21172P() - 1; iM21172P >= 0; iM21172P--) {
                if (!RecyclerView.m20863o0(m21170O(iM21172P)).m21020L()) {
                    m21214u1(iM21172P, c4098w);
                }
            }
        }

        /* JADX INFO: renamed from: s0 */
        public void m21209s0(View view, boolean z8, Rect rect) {
            Matrix matrix;
            if (z8) {
                Rect rect2 = ((C4093r) view.getLayoutParams()).f18998b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f18974b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f18974b.f18886y;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* JADX INFO: renamed from: s1 */
        void m21210s1(C4098w c4098w) {
            int iM21283j = c4098w.m21283j();
            for (int i8 = iM21283j - 1; i8 >= 0; i8--) {
                View viewM21287n = c4098w.m21287n(i8);
                AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(viewM21287n);
                if (!abstractC4075FM20863o0.m21020L()) {
                    abstractC4075FM20863o0.m21017I(false);
                    if (abstractC4075FM20863o0.m21046z()) {
                        this.f18974b.removeDetachedView(viewM21287n, false);
                    }
                    AbstractC4089n abstractC4089n = this.f18974b.f18855e0;
                    if (abstractC4089n != null) {
                        abstractC4089n.mo21114j(abstractC4075FM20863o0);
                    }
                    abstractC4075FM20863o0.m21017I(true);
                    c4098w.m21261D(viewM21287n);
                }
            }
            c4098w.m21278e();
            if (iM21283j > 0) {
                this.f18974b.invalidate();
            }
        }

        /* JADX INFO: renamed from: t0 */
        public int m21211t0() {
            return this.f18989q;
        }

        /* JADX INFO: renamed from: t1 */
        public void m21212t1(View view, C4098w c4098w) {
            m21218w1(view);
            c4098w.m21264G(view);
        }

        /* JADX INFO: renamed from: u0 */
        public int m21213u0() {
            return this.f18987o;
        }

        /* JADX INFO: renamed from: u1 */
        public void m21214u1(int i8, C4098w c4098w) {
            View viewM21170O = m21170O(i8);
            m21220x1(i8);
            c4098w.m21264G(viewM21170O);
        }

        /* JADX INFO: renamed from: v */
        public int mo20809v(C4071B c4071b) {
            return 0;
        }

        /* JADX INFO: renamed from: v0 */
        boolean m21215v0() {
            int iM21172P = m21172P();
            for (int i8 = 0; i8 < iM21172P; i8++) {
                ViewGroup.LayoutParams layoutParams = m21170O(i8).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: v1 */
        public boolean m21216v1(Runnable runnable) {
            RecyclerView recyclerView = this.f18974b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        /* JADX INFO: renamed from: w */
        public int mo20742w(C4071B c4071b) {
            return 0;
        }

        /* JADX INFO: renamed from: w0 */
        public boolean m21217w0() {
            RecyclerView recyclerView = this.f18974b;
            return recyclerView != null && recyclerView.hasFocus();
        }

        /* JADX INFO: renamed from: w1 */
        public void m21218w1(View view) {
            this.f18973a.m21454p(view);
        }

        /* JADX INFO: renamed from: x */
        public int mo20744x(C4071B c4071b) {
            return 0;
        }

        /* JADX INFO: renamed from: x0 */
        public boolean m21219x0() {
            return this.f18981i;
        }

        /* JADX INFO: renamed from: x1 */
        public void m21220x1(int i8) {
            if (m21170O(i8) != null) {
                this.f18973a.m21455q(i8);
            }
        }

        /* JADX INFO: renamed from: y */
        public int mo20811y(C4071B c4071b) {
            return 0;
        }

        /* JADX INFO: renamed from: y0 */
        public boolean mo20812y0() {
            return this.f18982j;
        }

        /* JADX INFO: renamed from: y1 */
        public boolean mo18248y1(RecyclerView recyclerView, View view, Rect rect, boolean z8) {
            return mo21221z1(recyclerView, view, rect, z8, false);
        }

        /* JADX INFO: renamed from: z */
        public int mo20746z(C4071B c4071b) {
            return 0;
        }

        /* JADX INFO: renamed from: z1 */
        public boolean mo21221z1(RecyclerView recyclerView, View view, Rect rect, boolean z8, boolean z9) {
            int[] iArrM21138R = m21138R(view, rect);
            int i8 = iArrM21138R[0];
            int i9 = iArrM21138R[1];
            if ((z9 && !m21142z0(recyclerView, i8, i9)) || (i8 == 0 && i9 == 0)) {
                return false;
            }
            if (z8) {
                recyclerView.scrollBy(i8, i9);
            } else {
                recyclerView.mo18572B1(i8, i9);
            }
            return true;
        }

        /* JADX INFO: renamed from: N0 */
        public void mo21168N0(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: O0 */
        public void m21171O0(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: Z0 */
        public void mo18174Z0(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: f1 */
        public void mo18194f1(C4071B c4071b) {
        }

        /* JADX INFO: renamed from: j1 */
        public void mo18206j1(Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: l1 */
        public void mo21198l1(int i8) {
        }

        /* JADX INFO: renamed from: L0 */
        public void mo18136L0(AbstractC4083h abstractC4083h, AbstractC4083h abstractC4083h2) {
        }

        /* JADX INFO: renamed from: u */
        public void mo18238u(int i8, c cVar) {
        }

        /* JADX INFO: renamed from: Y0 */
        public void mo18170Y0(RecyclerView recyclerView, int i8, int i9) {
        }

        /* JADX INFO: renamed from: b1 */
        public void mo18182b1(RecyclerView recyclerView, int i8, int i9) {
        }

        /* JADX INFO: renamed from: c1 */
        public void mo18186c1(RecyclerView recyclerView, int i8, int i9) {
        }

        /* JADX INFO: renamed from: a1 */
        public void mo18179a1(RecyclerView recyclerView, int i8, int i9, int i10) {
        }

        /* JADX INFO: renamed from: t */
        public void mo18234t(int i8, int i9, C4071B c4071b, c cVar) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$w */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public final class C4098w {

        /* JADX INFO: renamed from: a */
        final ArrayList f19008a;

        /* JADX INFO: renamed from: b */
        ArrayList f19009b;

        /* JADX INFO: renamed from: c */
        final ArrayList f19010c;

        /* JADX INFO: renamed from: d */
        private final List f19011d;

        /* JADX INFO: renamed from: e */
        private int f19012e;

        /* JADX INFO: renamed from: f */
        int f19013f;

        /* JADX INFO: renamed from: g */
        C4097v f19014g;

        public C4098w() {
            ArrayList arrayList = new ArrayList();
            this.f19008a = arrayList;
            this.f19009b = null;
            this.f19010c = new ArrayList();
            this.f19011d = Collections.unmodifiableList(arrayList);
            this.f19012e = 2;
            this.f19013f = 2;
        }

        /* JADX INFO: renamed from: B */
        private void m21253B(AbstractC4083h abstractC4083h) {
            m21254C(abstractC4083h, false);
        }

        /* JADX INFO: renamed from: C */
        private void m21254C(AbstractC4083h abstractC4083h, boolean z8) {
            C4097v c4097v = this.f19014g;
            if (c4097v != null) {
                c4097v.m21243e(abstractC4083h, z8);
            }
        }

        /* JADX INFO: renamed from: M */
        private boolean m21255M(AbstractC4075F abstractC4075F, int i8, int i9, long j8) {
            abstractC4075F.f18935F = null;
            abstractC4075F.f18934E = RecyclerView.this;
            int iM21034n = abstractC4075F.m21034n();
            long nanoTime = RecyclerView.this.getNanoTime();
            boolean z8 = false;
            if (j8 != Long.MAX_VALUE && !this.f19014g.m21251n(iM21034n, nanoTime, j8)) {
                return false;
            }
            if (abstractC4075F.m21046z()) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.attachViewToParent(abstractC4075F.f18936n, recyclerView.getChildCount(), abstractC4075F.f18936n.getLayoutParams());
                z8 = true;
            }
            RecyclerView.this.f18888z.m21077i(abstractC4075F, i8);
            if (z8) {
                RecyclerView.this.detachViewFromParent(abstractC4075F.f18936n);
            }
            this.f19014g.m21244f(abstractC4075F.m21034n(), RecyclerView.this.getNanoTime() - nanoTime);
            m21256b(abstractC4075F);
            if (RecyclerView.this.f18883w0.m20998h()) {
                abstractC4075F.f18942t = i9;
            }
            return true;
        }

        /* JADX INFO: renamed from: b */
        private void m21256b(AbstractC4075F abstractC4075F) {
            if (RecyclerView.this.m20888E0()) {
                View view = abstractC4075F.f18936n;
                if (view.getImportantForAccessibility() == 0) {
                    view.setImportantForAccessibility(1);
                }
                C4122o c4122o = RecyclerView.this.f18817D0;
                if (c4122o == null) {
                    return;
                }
                C1882a c1882aMo7232n = c4122o.mo7232n();
                if (c1882aMo7232n instanceof C4122o.a) {
                    ((C4122o.a) c1882aMo7232n).m21589o(view);
                }
                AbstractC1883a0.m8991d0(view, c1882aMo7232n);
            }
        }

        /* JADX INFO: renamed from: q */
        private void m21257q(ViewGroup viewGroup, boolean z8) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m21257q((ViewGroup) childAt, true);
                }
            }
            if (z8) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* JADX INFO: renamed from: r */
        private void m21258r(AbstractC4075F abstractC4075F) {
            View view = abstractC4075F.f18936n;
            if (view instanceof ViewGroup) {
                m21257q((ViewGroup) view, false);
            }
        }

        /* JADX INFO: renamed from: u */
        private void m21259u() {
            if (this.f19014g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f18888z == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.f19014g.m21240b(RecyclerView.this.f18888z);
            }
        }

        /* JADX INFO: renamed from: A */
        void m21260A() {
            for (int i8 = 0; i8 < this.f19010c.size(); i8++) {
                AbstractC2503a.m11955a(((AbstractC4075F) this.f19010c.get(i8)).f18936n);
            }
            m21253B(RecyclerView.this.f18888z);
        }

        /* JADX INFO: renamed from: D */
        void m21261D(View view) {
            AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(view);
            abstractC4075FM20863o0.f18930A = null;
            abstractC4075FM20863o0.f18931B = false;
            abstractC4075FM20863o0.m21027f();
            m21265H(abstractC4075FM20863o0);
        }

        /* JADX INFO: renamed from: E */
        void m21262E() {
            for (int size = this.f19010c.size() - 1; size >= 0; size--) {
                m21263F(size);
            }
            this.f19010c.clear();
            if (RecyclerView.f18806Y0) {
                RecyclerView.this.f18881v0.m21535b();
            }
        }

        /* JADX INFO: renamed from: F */
        void m21263F(int i8) {
            if (RecyclerView.f18801T0) {
                Log.d("RecyclerView", "Recycling cached view at index " + i8);
            }
            AbstractC4075F abstractC4075F = (AbstractC4075F) this.f19010c.get(i8);
            if (RecyclerView.f18801T0) {
                Log.d("RecyclerView", "CachedViewHolder to be recycled: " + abstractC4075F);
            }
            m21275a(abstractC4075F, true);
            this.f19010c.remove(i8);
        }

        /* JADX INFO: renamed from: G */
        public void m21264G(View view) {
            AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(view);
            if (abstractC4075FM20863o0.m21046z()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (abstractC4075FM20863o0.m21045y()) {
                abstractC4075FM20863o0.m21021M();
            } else if (abstractC4075FM20863o0.m21022N()) {
                abstractC4075FM20863o0.m21027f();
            }
            m21265H(abstractC4075FM20863o0);
            if (RecyclerView.this.f18855e0 == null || abstractC4075FM20863o0.m21043w()) {
                return;
            }
            RecyclerView.this.f18855e0.mo21114j(abstractC4075FM20863o0);
        }

        /* JADX INFO: renamed from: H */
        void m21265H(AbstractC4075F abstractC4075F) {
            boolean z8;
            boolean z9 = false;
            boolean z10 = true;
            if (abstractC4075F.m21045y() || abstractC4075F.f18936n.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(abstractC4075F.m21045y());
                sb.append(" isAttached:");
                sb.append(abstractC4075F.f18936n.getParent() != null);
                sb.append(RecyclerView.this.m20920U());
                throw new IllegalArgumentException(sb.toString());
            }
            if (abstractC4075F.m21046z()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC4075F + RecyclerView.this.m20920U());
            }
            if (abstractC4075F.m21020L()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m20920U());
            }
            boolean zM21029i = abstractC4075F.m21029i();
            AbstractC4083h abstractC4083h = RecyclerView.this.f18888z;
            boolean z11 = abstractC4083h != null && zM21029i && abstractC4083h.mo18345G(abstractC4075F);
            if (RecyclerView.f18800S0 && this.f19010c.contains(abstractC4075F)) {
                throw new IllegalArgumentException("cached view received recycle internal? " + abstractC4075F + RecyclerView.this.m20920U());
            }
            if (z11 || abstractC4075F.m21043w()) {
                if (this.f19013f <= 0 || abstractC4075F.m21038r(526)) {
                    z8 = false;
                } else {
                    int size = this.f19010c.size();
                    if (size >= this.f19013f && size > 0) {
                        m21263F(0);
                        size--;
                    }
                    if (RecyclerView.f18806Y0 && size > 0 && !RecyclerView.this.f18881v0.m21537d(abstractC4075F.f18938p)) {
                        int i8 = size - 1;
                        while (i8 >= 0) {
                            if (!RecyclerView.this.f18881v0.m21537d(((AbstractC4075F) this.f19010c.get(i8)).f18938p)) {
                                break;
                            } else {
                                i8--;
                            }
                        }
                        size = i8 + 1;
                    }
                    this.f19010c.add(size, abstractC4075F);
                    z8 = true;
                }
                if (z8) {
                    z10 = false;
                } else {
                    m21275a(abstractC4075F, true);
                }
                z9 = z8;
            } else {
                if (RecyclerView.f18801T0) {
                    Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + RecyclerView.this.m20920U());
                }
                z10 = false;
            }
            RecyclerView.this.f18876t.m21638q(abstractC4075F);
            if (z9 || z10 || !zM21029i) {
                return;
            }
            AbstractC2503a.m11955a(abstractC4075F.f18936n);
            abstractC4075F.f18935F = null;
            abstractC4075F.f18934E = null;
        }

        /* JADX INFO: renamed from: I */
        void m21266I(View view) {
            AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(view);
            if (!abstractC4075FM20863o0.m21038r(12) && abstractC4075FM20863o0.m21009A() && !RecyclerView.this.m20957r(abstractC4075FM20863o0)) {
                if (this.f19009b == null) {
                    this.f19009b = new ArrayList();
                }
                abstractC4075FM20863o0.m21018J(this, true);
                this.f19009b.add(abstractC4075FM20863o0);
                return;
            }
            if (!abstractC4075FM20863o0.m21042v() || abstractC4075FM20863o0.m21044x() || RecyclerView.this.f18888z.m21082q()) {
                abstractC4075FM20863o0.m21018J(this, false);
                this.f19008a.add(abstractC4075FM20863o0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m20920U());
            }
        }

        /* JADX INFO: renamed from: J */
        void m21267J(C4097v c4097v) {
            m21253B(RecyclerView.this.f18888z);
            C4097v c4097v2 = this.f19014g;
            if (c4097v2 != null) {
                c4097v2.m21242d();
            }
            this.f19014g = c4097v;
            if (c4097v != null && RecyclerView.this.getAdapter() != null) {
                this.f19014g.m21239a();
            }
            m21259u();
        }

        /* JADX INFO: renamed from: L */
        public void m21269L(int i8) {
            this.f19012e = i8;
            m21272P();
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0217  */
        /* JADX WARN: Code duplicated, block: B:103:0x021d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:105:0x0220  */
        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:72:0x0171  */
        /* JADX WARN: Code duplicated, block: B:78:0x019d  */
        /* JADX WARN: Code duplicated, block: B:80:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:88:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:96:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:97:0x0201  */
        /* JADX WARN: Code duplicated, block: B:99:0x0209  */
        /* JADX INFO: renamed from: N */
        AbstractC4075F m21270N(int i8, boolean z8, long j8) {
            AbstractC4075F abstractC4075FM21079k;
            boolean z9;
            AbstractC4075F abstractC4075F;
            boolean z10;
            boolean zM21255M;
            ViewGroup.LayoutParams layoutParams;
            C4093r c4093r;
            int iM21424m;
            RecyclerView recyclerViewM20845a0;
            if (i8 < 0 || i8 >= RecyclerView.this.f18883w0.m20993c()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i8 + "(" + i8 + "). Item count:" + RecyclerView.this.f18883w0.m20993c() + RecyclerView.this.m20920U());
            }
            if (RecyclerView.this.f18883w0.m20998h()) {
                abstractC4075FM21079k = m21281h(i8);
                if (abstractC4075FM21079k != null) {
                    z9 = true;
                }
                if (abstractC4075FM21079k == null && (abstractC4075FM21079k = m21286m(i8, z8)) != null) {
                    if (m21273Q(abstractC4075FM21079k)) {
                        z9 = true;
                    } else {
                        if (!z8) {
                            abstractC4075FM21079k.m21024c(4);
                            if (abstractC4075FM21079k.m21045y()) {
                                RecyclerView.this.removeDetachedView(abstractC4075FM21079k.f18936n, false);
                                abstractC4075FM21079k.m21021M();
                            } else if (abstractC4075FM21079k.m21022N()) {
                                abstractC4075FM21079k.m21027f();
                            }
                            m21265H(abstractC4075FM21079k);
                        }
                        abstractC4075FM21079k = null;
                    }
                }
                if (abstractC4075FM21079k == null) {
                    iM21424m = RecyclerView.this.f18872r.m21424m(i8);
                    if (iM21424m >= 0 || iM21424m >= RecyclerView.this.f18888z.mo5153m()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i8 + "(offset:" + iM21424m + ").state:" + RecyclerView.this.f18883w0.m20993c() + RecyclerView.this.m20920U());
                    }
                    int iMo6825o = RecyclerView.this.f18888z.mo6825o(iM21424m);
                    if (RecyclerView.this.f18888z.m21082q() && (abstractC4075FM21079k = m21285l(RecyclerView.this.f18888z.mo18362n(iM21424m), iMo6825o, z8)) != null) {
                        abstractC4075FM21079k.f18938p = iM21424m;
                        z9 = true;
                    }
                    if (abstractC4075FM21079k == null) {
                        if (RecyclerView.f18801T0) {
                            Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i8 + ") fetching from shared pool");
                        }
                        abstractC4075FM21079k = m21282i().m21246h(iMo6825o);
                        if (abstractC4075FM21079k != null) {
                            abstractC4075FM21079k.m21014F();
                            if (RecyclerView.f18804W0) {
                                m21258r(abstractC4075FM21079k);
                            }
                        }
                    }
                    if (abstractC4075FM21079k == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j8 != Long.MAX_VALUE && !this.f19014g.m21252o(iMo6825o, nanoTime, j8)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        abstractC4075FM21079k = recyclerView.f18888z.m21079k(recyclerView, iMo6825o);
                        if (RecyclerView.f18806Y0 && (recyclerViewM20845a0 = RecyclerView.m20845a0(abstractC4075FM21079k.f18936n)) != null) {
                            abstractC4075FM21079k.f18937o = new WeakReference(recyclerViewM20845a0);
                        }
                        this.f19014g.m21245g(iMo6825o, RecyclerView.this.getNanoTime() - nanoTime);
                        if (RecyclerView.f18801T0) {
                            Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                        }
                    }
                }
                abstractC4075F = abstractC4075FM21079k;
                z10 = z9;
                if (z10 && !RecyclerView.this.f18883w0.m20998h() && abstractC4075F.m21038r(8192)) {
                    abstractC4075F.m21016H(0, 8192);
                    if (RecyclerView.this.f18883w0.f18915k) {
                        int iM21105e = AbstractC4089n.m21105e(abstractC4075F) | 4096;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.m20934e1(abstractC4075F, recyclerView2.f18855e0.m21124t(recyclerView2.f18883w0, abstractC4075F, iM21105e, abstractC4075F.m21037q()));
                    }
                }
                if (RecyclerView.this.f18883w0.m20998h() || !abstractC4075F.m21041u()) {
                    if (abstractC4075F.m21041u() || abstractC4075F.m21010B() || abstractC4075F.m21042v()) {
                        if (!RecyclerView.f18800S0 && abstractC4075F.m21044x()) {
                            throw new IllegalStateException("Removed holder should be bound and it should come here only in pre-layout. Holder: " + abstractC4075F + RecyclerView.this.m20920U());
                        }
                        zM21255M = m21255M(abstractC4075F, RecyclerView.this.f18872r.m21424m(i8), i8, j8);
                    }
                    layoutParams = abstractC4075F.f18936n.getLayoutParams();
                    if (layoutParams == null) {
                        c4093r = (C4093r) RecyclerView.this.generateDefaultLayoutParams();
                        abstractC4075F.f18936n.setLayoutParams(c4093r);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        c4093r = (C4093r) layoutParams;
                    } else {
                        c4093r = (C4093r) RecyclerView.this.generateLayoutParams(layoutParams);
                        abstractC4075F.f18936n.setLayoutParams(c4093r);
                    }
                    c4093r.f18997a = abstractC4075F;
                    c4093r.f19000d = !z10 && zM21255M;
                    return abstractC4075F;
                }
                abstractC4075F.f18942t = i8;
                zM21255M = false;
                layoutParams = abstractC4075F.f18936n.getLayoutParams();
                if (layoutParams == null) {
                    c4093r = (C4093r) RecyclerView.this.generateDefaultLayoutParams();
                    abstractC4075F.f18936n.setLayoutParams(c4093r);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    c4093r = (C4093r) RecyclerView.this.generateLayoutParams(layoutParams);
                    abstractC4075F.f18936n.setLayoutParams(c4093r);
                } else {
                    c4093r = (C4093r) layoutParams;
                }
                c4093r.f18997a = abstractC4075F;
                c4093r.f19000d = !z10 && zM21255M;
                return abstractC4075F;
            }
            abstractC4075FM21079k = null;
            z9 = false;
            if (abstractC4075FM21079k == null) {
                if (m21273Q(abstractC4075FM21079k)) {
                    if (!z8) {
                        abstractC4075FM21079k.m21024c(4);
                        if (abstractC4075FM21079k.m21045y()) {
                            RecyclerView.this.removeDetachedView(abstractC4075FM21079k.f18936n, false);
                            abstractC4075FM21079k.m21021M();
                        } else if (abstractC4075FM21079k.m21022N()) {
                            abstractC4075FM21079k.m21027f();
                        }
                        m21265H(abstractC4075FM21079k);
                    }
                    abstractC4075FM21079k = null;
                } else {
                    z9 = true;
                }
            }
            if (abstractC4075FM21079k == null) {
                iM21424m = RecyclerView.this.f18872r.m21424m(i8);
                if (iM21424m >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i8 + "(offset:" + iM21424m + ").state:" + RecyclerView.this.f18883w0.m20993c() + RecyclerView.this.m20920U());
            }
            abstractC4075F = abstractC4075FM21079k;
            z10 = z9;
            if (z10) {
                abstractC4075F.m21016H(0, 8192);
                if (RecyclerView.this.f18883w0.f18915k) {
                    int iM21105e2 = AbstractC4089n.m21105e(abstractC4075F) | 4096;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.m20934e1(abstractC4075F, recyclerView3.f18855e0.m21124t(recyclerView3.f18883w0, abstractC4075F, iM21105e2, abstractC4075F.m21037q()));
                }
            }
            if (RecyclerView.this.f18883w0.m20998h()) {
                if (abstractC4075F.m21041u()) {
                }
                if (!RecyclerView.f18800S0) {
                }
                zM21255M = m21255M(abstractC4075F, RecyclerView.this.f18872r.m21424m(i8), i8, j8);
            } else {
                if (abstractC4075F.m21041u()) {
                }
                if (!RecyclerView.f18800S0) {
                }
                zM21255M = m21255M(abstractC4075F, RecyclerView.this.f18872r.m21424m(i8), i8, j8);
            }
            layoutParams = abstractC4075F.f18936n.getLayoutParams();
            if (layoutParams == null) {
                c4093r = (C4093r) RecyclerView.this.generateDefaultLayoutParams();
                abstractC4075F.f18936n.setLayoutParams(c4093r);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                c4093r = (C4093r) RecyclerView.this.generateLayoutParams(layoutParams);
                abstractC4075F.f18936n.setLayoutParams(c4093r);
            } else {
                c4093r = (C4093r) layoutParams;
            }
            c4093r.f18997a = abstractC4075F;
            c4093r.f19000d = !z10 && zM21255M;
            return abstractC4075F;
        }

        /* JADX INFO: renamed from: O */
        void m21271O(AbstractC4075F abstractC4075F) {
            if (abstractC4075F.f18931B) {
                this.f19009b.remove(abstractC4075F);
            } else {
                this.f19008a.remove(abstractC4075F);
            }
            abstractC4075F.f18930A = null;
            abstractC4075F.f18931B = false;
            abstractC4075F.m21027f();
        }

        /* JADX INFO: renamed from: P */
        void m21272P() {
            AbstractC4092q abstractC4092q = RecyclerView.this.f18810A;
            this.f19013f = this.f19012e + (abstractC4092q != null ? abstractC4092q.f18985m : 0);
            for (int size = this.f19010c.size() - 1; size >= 0 && this.f19010c.size() > this.f19013f; size--) {
                m21263F(size);
            }
        }

        /* JADX INFO: renamed from: Q */
        boolean m21273Q(AbstractC4075F abstractC4075F) {
            if (abstractC4075F.m21044x()) {
                if (!RecyclerView.f18800S0 || RecyclerView.this.f18883w0.m20998h()) {
                    return RecyclerView.this.f18883w0.m20998h();
                }
                throw new IllegalStateException("should not receive a removed view unless it is pre layout" + RecyclerView.this.m20920U());
            }
            int i8 = abstractC4075F.f18938p;
            if (i8 >= 0 && i8 < RecyclerView.this.f18888z.mo5153m()) {
                if (RecyclerView.this.f18883w0.m20998h() || RecyclerView.this.f18888z.mo6825o(abstractC4075F.f18938p) == abstractC4075F.m21034n()) {
                    return !RecyclerView.this.f18888z.m21082q() || abstractC4075F.m21033m() == RecyclerView.this.f18888z.mo18362n(abstractC4075F.f18938p);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC4075F + RecyclerView.this.m20920U());
        }

        /* JADX INFO: renamed from: R */
        void m21274R(int i8, int i9) {
            int i10;
            int i11 = i9 + i8;
            for (int size = this.f19010c.size() - 1; size >= 0; size--) {
                AbstractC4075F abstractC4075F = (AbstractC4075F) this.f19010c.get(size);
                if (abstractC4075F != null && (i10 = abstractC4075F.f18938p) >= i8 && i10 < i11) {
                    abstractC4075F.m21024c(2);
                    m21263F(size);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        void m21275a(AbstractC4075F abstractC4075F, boolean z8) {
            RecyclerView.m20872t(abstractC4075F);
            View view = abstractC4075F.f18936n;
            C4122o c4122o = RecyclerView.this.f18817D0;
            if (c4122o != null) {
                C1882a c1882aMo7232n = c4122o.mo7232n();
                AbstractC1883a0.m8991d0(view, c1882aMo7232n instanceof C4122o.a ? ((C4122o.a) c1882aMo7232n).m21588n(view) : null);
            }
            if (z8) {
                m21280g(abstractC4075F);
            }
            abstractC4075F.f18935F = null;
            abstractC4075F.f18934E = null;
            m21282i().m21248k(abstractC4075F);
        }

        /* JADX INFO: renamed from: c */
        public void m21276c() {
            this.f19008a.clear();
            m21262E();
        }

        /* JADX INFO: renamed from: d */
        void m21277d() {
            int size = this.f19010c.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((AbstractC4075F) this.f19010c.get(i8)).m21025d();
            }
            int size2 = this.f19008a.size();
            for (int i9 = 0; i9 < size2; i9++) {
                ((AbstractC4075F) this.f19008a.get(i9)).m21025d();
            }
            ArrayList arrayList = this.f19009b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    ((AbstractC4075F) this.f19009b.get(i10)).m21025d();
                }
            }
        }

        /* JADX INFO: renamed from: e */
        void m21278e() {
            this.f19008a.clear();
            ArrayList arrayList = this.f19009b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* JADX INFO: renamed from: f */
        public int m21279f(int i8) {
            if (i8 >= 0 && i8 < RecyclerView.this.f18883w0.m20993c()) {
                return !RecyclerView.this.f18883w0.m20998h() ? i8 : RecyclerView.this.f18872r.m21424m(i8);
            }
            throw new IndexOutOfBoundsException("invalid position " + i8 + ". State item count is " + RecyclerView.this.f18883w0.m20993c() + RecyclerView.this.m20920U());
        }

        /* JADX INFO: renamed from: g */
        void m21280g(AbstractC4075F abstractC4075F) {
            InterfaceC4099x interfaceC4099x = RecyclerView.this.f18812B;
            if (interfaceC4099x != null) {
                interfaceC4099x.mo18584a(abstractC4075F);
            }
            int size = RecyclerView.this.f18814C.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((InterfaceC4099x) RecyclerView.this.f18814C.get(i8)).mo18584a(abstractC4075F);
            }
            AbstractC4083h abstractC4083h = RecyclerView.this.f18888z;
            if (abstractC4083h != null) {
                abstractC4083h.mo6817J(abstractC4075F);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f18883w0 != null) {
                recyclerView.f18876t.m21638q(abstractC4075F);
            }
            if (RecyclerView.f18801T0) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + abstractC4075F);
            }
        }

        /* JADX INFO: renamed from: h */
        AbstractC4075F m21281h(int i8) {
            int size;
            int iM21424m;
            ArrayList arrayList = this.f19009b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i9 = 0; i9 < size; i9++) {
                    AbstractC4075F abstractC4075F = (AbstractC4075F) this.f19009b.get(i9);
                    if (!abstractC4075F.m21022N() && abstractC4075F.m21035o() == i8) {
                        abstractC4075F.m21024c(32);
                        return abstractC4075F;
                    }
                }
                if (RecyclerView.this.f18888z.m21082q() && (iM21424m = RecyclerView.this.f18872r.m21424m(i8)) > 0 && iM21424m < RecyclerView.this.f18888z.mo5153m()) {
                    long jMo18362n = RecyclerView.this.f18888z.mo18362n(iM21424m);
                    for (int i10 = 0; i10 < size; i10++) {
                        AbstractC4075F abstractC4075F2 = (AbstractC4075F) this.f19009b.get(i10);
                        if (!abstractC4075F2.m21022N() && abstractC4075F2.m21033m() == jMo18362n) {
                            abstractC4075F2.m21024c(32);
                            return abstractC4075F2;
                        }
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: i */
        C4097v m21282i() {
            if (this.f19014g == null) {
                this.f19014g = new C4097v();
                m21259u();
            }
            return this.f19014g;
        }

        /* JADX INFO: renamed from: j */
        int m21283j() {
            return this.f19008a.size();
        }

        /* JADX INFO: renamed from: k */
        public List m21284k() {
            return this.f19011d;
        }

        /* JADX INFO: renamed from: l */
        AbstractC4075F m21285l(long j8, int i8, boolean z8) {
            for (int size = this.f19008a.size() - 1; size >= 0; size--) {
                AbstractC4075F abstractC4075F = (AbstractC4075F) this.f19008a.get(size);
                if (abstractC4075F.m21033m() == j8 && !abstractC4075F.m21022N()) {
                    if (i8 == abstractC4075F.m21034n()) {
                        abstractC4075F.m21024c(32);
                        if (abstractC4075F.m21044x() && !RecyclerView.this.f18883w0.m20998h()) {
                            abstractC4075F.m21016H(2, 14);
                        }
                        return abstractC4075F;
                    }
                    if (!z8) {
                        this.f19008a.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC4075F.f18936n, false);
                        m21261D(abstractC4075F.f18936n);
                    }
                }
            }
            int size2 = this.f19010c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC4075F abstractC4075F2 = (AbstractC4075F) this.f19010c.get(size2);
                if (abstractC4075F2.m21033m() == j8 && !abstractC4075F2.m21040t()) {
                    if (i8 == abstractC4075F2.m21034n()) {
                        if (!z8) {
                            this.f19010c.remove(size2);
                        }
                        return abstractC4075F2;
                    }
                    if (!z8) {
                        m21263F(size2);
                        return null;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: m */
        AbstractC4075F m21286m(int i8, boolean z8) {
            View viewM21445e;
            int size = this.f19008a.size();
            for (int i9 = 0; i9 < size; i9++) {
                AbstractC4075F abstractC4075F = (AbstractC4075F) this.f19008a.get(i9);
                if (!abstractC4075F.m21022N() && abstractC4075F.m21035o() == i8 && !abstractC4075F.m21042v() && (RecyclerView.this.f18883w0.f18912h || !abstractC4075F.m21044x())) {
                    abstractC4075F.m21024c(32);
                    return abstractC4075F;
                }
            }
            if (!z8 && (viewM21445e = RecyclerView.this.f18874s.m21445e(i8)) != null) {
                AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(viewM21445e);
                RecyclerView.this.f18874s.m21457s(viewM21445e);
                int iM21451m = RecyclerView.this.f18874s.m21451m(viewM21445e);
                if (iM21451m != -1) {
                    RecyclerView.this.f18874s.m21444d(iM21451m);
                    m21266I(viewM21445e);
                    abstractC4075FM20863o0.m21024c(8224);
                    return abstractC4075FM20863o0;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + abstractC4075FM20863o0 + RecyclerView.this.m20920U());
            }
            int size2 = this.f19010c.size();
            for (int i10 = 0; i10 < size2; i10++) {
                AbstractC4075F abstractC4075F2 = (AbstractC4075F) this.f19010c.get(i10);
                if (!abstractC4075F2.m21042v() && abstractC4075F2.m21035o() == i8 && !abstractC4075F2.m21040t()) {
                    if (!z8) {
                        this.f19010c.remove(i10);
                    }
                    if (RecyclerView.f18801T0) {
                        Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i8 + ") found match in cache: " + abstractC4075F2);
                    }
                    return abstractC4075F2;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: n */
        View m21287n(int i8) {
            return ((AbstractC4075F) this.f19008a.get(i8)).f18936n;
        }

        /* JADX INFO: renamed from: o */
        public View m21288o(int i8) {
            return m21289p(i8, false);
        }

        /* JADX INFO: renamed from: p */
        View m21289p(int i8, boolean z8) {
            return m21270N(i8, z8, Long.MAX_VALUE).f18936n;
        }

        /* JADX INFO: renamed from: s */
        void m21290s() {
            int size = this.f19010c.size();
            for (int i8 = 0; i8 < size; i8++) {
                C4093r c4093r = (C4093r) ((AbstractC4075F) this.f19010c.get(i8)).f18936n.getLayoutParams();
                if (c4093r != null) {
                    c4093r.f18999c = true;
                }
            }
        }

        /* JADX INFO: renamed from: t */
        void m21291t() {
            int size = this.f19010c.size();
            for (int i8 = 0; i8 < size; i8++) {
                AbstractC4075F abstractC4075F = (AbstractC4075F) this.f19010c.get(i8);
                if (abstractC4075F != null) {
                    abstractC4075F.m21024c(6);
                    abstractC4075F.m21023b(null);
                }
            }
            AbstractC4083h abstractC4083h = RecyclerView.this.f18888z;
            if (abstractC4083h == null || !abstractC4083h.m21082q()) {
                m21262E();
            }
        }

        /* JADX INFO: renamed from: v */
        void m21292v(int i8, int i9) {
            int size = this.f19010c.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC4075F abstractC4075F = (AbstractC4075F) this.f19010c.get(i10);
                if (abstractC4075F != null && abstractC4075F.f18938p >= i8) {
                    if (RecyclerView.f18801T0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + i10 + " holder " + abstractC4075F + " now at position " + (abstractC4075F.f18938p + i9));
                    }
                    abstractC4075F.m21011C(i9, false);
                }
            }
        }

        /* JADX INFO: renamed from: w */
        void m21293w(int i8, int i9) {
            int i10;
            int i11;
            int i12;
            int i13;
            if (i8 < i9) {
                i10 = -1;
                i12 = i8;
                i11 = i9;
            } else {
                i10 = 1;
                i11 = i8;
                i12 = i9;
            }
            int size = this.f19010c.size();
            for (int i14 = 0; i14 < size; i14++) {
                AbstractC4075F abstractC4075F = (AbstractC4075F) this.f19010c.get(i14);
                if (abstractC4075F != null && (i13 = abstractC4075F.f18938p) >= i12 && i13 <= i11) {
                    if (i13 == i8) {
                        abstractC4075F.m21011C(i9 - i8, false);
                    } else {
                        abstractC4075F.m21011C(i10, false);
                    }
                    if (RecyclerView.f18801T0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + i14 + " holder " + abstractC4075F);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: x */
        void m21294x(int i8, int i9, boolean z8) {
            int i10 = i8 + i9;
            for (int size = this.f19010c.size() - 1; size >= 0; size--) {
                AbstractC4075F abstractC4075F = (AbstractC4075F) this.f19010c.get(size);
                if (abstractC4075F != null) {
                    int i11 = abstractC4075F.f18938p;
                    if (i11 >= i10) {
                        if (RecyclerView.f18801T0) {
                            Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + abstractC4075F + " now at position " + (abstractC4075F.f18938p - i9));
                        }
                        abstractC4075F.m21011C(-i9, z8);
                    } else if (i11 >= i8) {
                        abstractC4075F.m21024c(8);
                        m21263F(size);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: y */
        void m21295y(AbstractC4083h abstractC4083h, AbstractC4083h abstractC4083h2, boolean z8) {
            m21276c();
            m21254C(abstractC4083h, true);
            m21282i().m21247j(abstractC4083h, abstractC4083h2, z8);
            m21259u();
        }

        /* JADX INFO: renamed from: z */
        void m21296z() {
            m21259u();
        }

        /* JADX INFO: renamed from: K */
        void m21268K(AbstractC4073D abstractC4073D) {
        }
    }

    /* JADX INFO: renamed from: R0 */
    public void m20915R0(View view) {
    }

    /* JADX INFO: renamed from: S0 */
    public void m20917S0(View view) {
    }

    /* JADX INFO: renamed from: X0 */
    public void m20926X0(int i8) {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4085j {
        /* JADX INFO: renamed from: a */
        public abstract void mo17598a();

        /* JADX INFO: renamed from: c */
        public void mo21101c(int i8, int i9, Object obj) {
            m21100b(i8, i9);
        }

        /* JADX INFO: renamed from: d */
        public abstract void mo17599d(int i8, int i9);

        /* JADX INFO: renamed from: b */
        public void m21100b(int i8, int i9) {
        }

        /* JADX INFO: renamed from: f */
        public void mo21103f(int i8, int i9) {
        }

        /* JADX INFO: renamed from: e */
        public void mo21102e(int i8, int i9, int i10) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4091p {
        /* JADX INFO: renamed from: d */
        public void m21130d(Rect rect, int i8, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* JADX INFO: renamed from: e */
        public void mo20515e(Rect rect, View view, RecyclerView recyclerView, C4071B c4071b) {
            m21130d(rect, ((C4093r) view.getLayoutParams()).m21229b(), recyclerView);
        }

        /* JADX INFO: renamed from: g */
        public void mo21132g(Canvas canvas, RecyclerView recyclerView, C4071B c4071b) {
            m21131f(canvas, recyclerView);
        }

        /* JADX INFO: renamed from: i */
        public void mo20516i(Canvas canvas, RecyclerView recyclerView, C4071B c4071b) {
            m21133h(canvas, recyclerView);
        }

        /* JADX INFO: renamed from: f */
        public void m21131f(Canvas canvas, RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: h */
        public void m21133h(Canvas canvas, RecyclerView recyclerView) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$u */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4096u {
        /* JADX INFO: renamed from: a */
        public void mo9353a(RecyclerView recyclerView, int i8) {
        }

        /* JADX INFO: renamed from: b */
        public void mo9354b(RecyclerView recyclerView, int i8, int i9) {
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public void m20927Y0(int i8, int i9) {
    }
}
