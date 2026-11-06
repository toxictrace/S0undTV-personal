package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.joda.time.DateTimeConstants;
import p009B.AbstractC0107a;
import p135P.AbstractC1835C;
import p135P.AbstractC1883a0;
import p135P.C1837D;
import p135P.C1843G;
import p135P.C1861P;
import p135P.C1882a;
import p135P.C1914o;
import p135P.InterfaceC1841F;
import p135P.InterfaceC1916p;
import p144Q.AbstractC2005A;
import p144Q.C2031y;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC1841F {

    /* JADX INFO: renamed from: R */
    private static final float f15042R = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: S */
    private static final C3475a f15043S = new C3475a();

    /* JADX INFO: renamed from: T */
    private static final int[] f15044T = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A */
    private boolean f15045A;

    /* JADX INFO: renamed from: B */
    private boolean f15046B;

    /* JADX INFO: renamed from: C */
    private int f15047C;

    /* JADX INFO: renamed from: D */
    private int f15048D;

    /* JADX INFO: renamed from: E */
    private int f15049E;

    /* JADX INFO: renamed from: F */
    private int f15050F;

    /* JADX INFO: renamed from: G */
    private final int[] f15051G;

    /* JADX INFO: renamed from: H */
    private final int[] f15052H;

    /* JADX INFO: renamed from: I */
    private int f15053I;

    /* JADX INFO: renamed from: J */
    private int f15054J;

    /* JADX INFO: renamed from: K */
    private C3479e f15055K;

    /* JADX INFO: renamed from: L */
    private final C1843G f15056L;

    /* JADX INFO: renamed from: M */
    private final C1837D f15057M;

    /* JADX INFO: renamed from: N */
    private float f15058N;

    /* JADX INFO: renamed from: O */
    private InterfaceC3478d f15059O;

    /* JADX INFO: renamed from: P */
    final C3477c f15060P;

    /* JADX INFO: renamed from: Q */
    C1914o f15061Q;

    /* JADX INFO: renamed from: n */
    private final float f15062n;

    /* JADX INFO: renamed from: o */
    private long f15063o;

    /* JADX INFO: renamed from: p */
    private final Rect f15064p;

    /* JADX INFO: renamed from: q */
    private OverScroller f15065q;

    /* JADX INFO: renamed from: r */
    public EdgeEffect f15066r;

    /* JADX INFO: renamed from: s */
    public EdgeEffect f15067s;

    /* JADX INFO: renamed from: t */
    C1861P f15068t;

    /* JADX INFO: renamed from: u */
    private int f15069u;

    /* JADX INFO: renamed from: v */
    private boolean f15070v;

    /* JADX INFO: renamed from: w */
    private boolean f15071w;

    /* JADX INFO: renamed from: x */
    private View f15072x;

    /* JADX INFO: renamed from: y */
    private boolean f15073y;

    /* JADX INFO: renamed from: z */
    private VelocityTracker f15074z;

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3475a extends C1882a {
        C3475a() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: f */
        public void mo8953f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo8953f(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            AbstractC2005A.m9468a(accessibilityEvent, nestedScrollView.getScrollX());
            AbstractC2005A.m9469b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            int scrollRange;
            super.mo7233g(view, c2031y);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            c2031y.m9575q0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            c2031y.m9531K0(true);
            if (nestedScrollView.getScrollY() > 0) {
                c2031y.m9555b(C2031y.a.f8570r);
                c2031y.m9555b(C2031y.a.f8536C);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                c2031y.m9555b(C2031y.a.f8569q);
                c2031y.m9555b(C2031y.a.f8538E);
            }
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: j */
        public boolean mo7234j(View view, int i8, Bundle bundle) {
            if (super.mo7234j(view, i8, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i8 != 4096) {
                if (i8 == 8192 || i8 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.m15911X(0, iMax, true);
                    return true;
                }
                if (i8 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.m15911X(0, iMin, true);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class C3476b {
        /* JADX INFO: renamed from: a */
        public static void m15923a(View view, float f9) {
            try {
                view.setFrameContentVelocity(f9);
            } catch (LinkageError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3477c implements InterfaceC1916p {
        C3477c() {
        }

        @Override // p135P.InterfaceC1916p
        /* JADX INFO: renamed from: a */
        public boolean mo9218a(float f9) {
            if (f9 == 0.0f) {
                return false;
            }
            mo9220c();
            NestedScrollView.this.m15920v((int) f9);
            return true;
        }

        @Override // p135P.InterfaceC1916p
        /* JADX INFO: renamed from: b */
        public float mo9219b() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }

        @Override // p135P.InterfaceC1916p
        /* JADX INFO: renamed from: c */
        public void mo9220c() {
            NestedScrollView.this.f15065q.abortAnimation();
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3478d {
        /* JADX INFO: renamed from: a */
        void mo15924a(NestedScrollView nestedScrollView, int i8, int i9, int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3479e extends View.BaseSavedState {
        public static final Parcelable.Creator<C3479e> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        public int f15076n;

        /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$e$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3479e createFromParcel(Parcel parcel) {
                return new C3479e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3479e[] newArray(int i8) {
                return new C3479e[i8];
            }
        }

        C3479e(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f15076n + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f15076n);
        }

        C3479e(Parcel parcel) {
            super(parcel);
            this.f15076n = parcel.readInt();
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0107a.f283c);
    }

    /* JADX INFO: renamed from: A */
    private void m15876A() {
        VelocityTracker velocityTracker = this.f15074z;
        if (velocityTracker == null) {
            this.f15074z = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* JADX INFO: renamed from: B */
    private void m15877B() {
        this.f15065q = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f15047C = viewConfiguration.getScaledTouchSlop();
        this.f15048D = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f15049E = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: C */
    private void m15878C() {
        if (this.f15074z == null) {
            this.f15074z = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: D */
    private void m15879D(int i8, int i9) {
        this.f15069u = i8;
        this.f15050F = i9;
        m15912Y(2, 0);
    }

    /* JADX INFO: renamed from: E */
    private boolean m15880E(View view) {
        return !m15882G(view, 0, getHeight());
    }

    /* JADX INFO: renamed from: F */
    private static boolean m15881F(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m15881F((View) parent, view2);
    }

    /* JADX INFO: renamed from: G */
    private boolean m15882G(View view, int i8, int i9) {
        view.getDrawingRect(this.f15064p);
        offsetDescendantRectToMyCoords(view, this.f15064p);
        return this.f15064p.bottom + i8 >= getScrollY() && this.f15064p.top - i8 <= getScrollY() + i9;
    }

    /* JADX INFO: renamed from: H */
    private void m15883H(int i8, int i9, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i8);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f15057M.m8870e(0, scrollY2, 0, i8 - scrollY2, null, i9, iArr);
    }

    /* JADX INFO: renamed from: I */
    private void m15884I(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f15050F) {
            int i8 = actionIndex == 0 ? 1 : 0;
            this.f15069u = (int) motionEvent.getY(i8);
            this.f15050F = motionEvent.getPointerId(i8);
            VelocityTracker velocityTracker = this.f15074z;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private void m15885L() {
        VelocityTracker velocityTracker = this.f15074z;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f15074z = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX INFO: renamed from: M */
    private int m15886M(int i8, float f9) {
        float fM15968d;
        int iRound;
        float width = f9 / getWidth();
        float height = i8 / getHeight();
        float f10 = 0.0f;
        if (AbstractC3482c.m15966b(this.f15066r) == 0.0f) {
            if (AbstractC3482c.m15966b(this.f15067s) != 0.0f) {
                fM15968d = AbstractC3482c.m15968d(this.f15067s, height, 1.0f - width);
                if (AbstractC3482c.m15966b(this.f15067s) == 0.0f) {
                    this.f15067s.onRelease();
                }
            }
            iRound = Math.round(f10 * getHeight());
            if (iRound != 0) {
                invalidate();
            }
            return iRound;
        }
        fM15968d = -AbstractC3482c.m15968d(this.f15066r, -height, width);
        if (AbstractC3482c.m15966b(this.f15066r) == 0.0f) {
            this.f15066r.onRelease();
        }
        f10 = fM15968d;
        iRound = Math.round(f10 * getHeight());
        if (iRound != 0) {
            invalidate();
        }
        return iRound;
    }

    /* JADX INFO: renamed from: N */
    private void m15887N(boolean z8) {
        if (z8) {
            m15912Y(2, 1);
        } else {
            m15913a0(1);
        }
        this.f15054J = getScrollY();
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: O */
    private boolean m15888O(int i8, int i9, int i10) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i11 = height + scrollY;
        boolean z8 = false;
        boolean z9 = i8 == 33;
        View viewM15903u = m15903u(z9, i9, i10);
        if (viewM15903u == null) {
            viewM15903u = this;
        }
        if (i9 < scrollY || i10 > i11) {
            m15889P(z9 ? i9 - scrollY : i10 - i11, 0, 1, true);
            z8 = true;
        }
        if (viewM15903u != findFocus()) {
            viewM15903u.requestFocus(i8);
        }
        return z8;
    }

    /* JADX INFO: renamed from: P */
    private int m15889P(int i8, int i9, int i10, boolean z8) {
        return m15908Q(i8, -1, null, i9, i10, z8);
    }

    /* JADX INFO: renamed from: R */
    private void m15890R(View view) {
        view.getDrawingRect(this.f15064p);
        offsetDescendantRectToMyCoords(view, this.f15064p);
        int iM15915m = m15915m(this.f15064p);
        if (iM15915m != 0) {
            scrollBy(0, iM15915m);
        }
    }

    /* JADX INFO: renamed from: S */
    private boolean m15891S(Rect rect, boolean z8) {
        int iM15915m = m15915m(rect);
        boolean z9 = iM15915m != 0;
        if (z9) {
            if (z8) {
                scrollBy(0, iM15915m);
                return z9;
            }
            m15909U(0, iM15915m);
        }
        return z9;
    }

    /* JADX INFO: renamed from: T */
    private boolean m15892T(EdgeEffect edgeEffect, int i8) {
        if (i8 > 0) {
            return true;
        }
        return m15904x(-i8) < AbstractC3482c.m15966b(edgeEffect) * ((float) getHeight());
    }

    /* JADX INFO: renamed from: V */
    private void m15893V(int i8, int i9, int i10, boolean z8) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f15063o > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f15065q.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i9 + scrollY, Math.max(0, height - height2))) - scrollY, i10);
            m15887N(z8);
        } else {
            if (!this.f15065q.isFinished()) {
                m15895a();
            }
            scrollBy(i8, i9);
        }
        this.f15063o = AnimationUtils.currentAnimationTimeMillis();
    }

    /* JADX INFO: renamed from: Z */
    private boolean m15894Z(MotionEvent motionEvent) {
        boolean z8;
        if (AbstractC3482c.m15966b(this.f15066r) != 0.0f) {
            AbstractC3482c.m15968d(this.f15066r, 0.0f, motionEvent.getX() / getWidth());
            z8 = true;
        } else {
            z8 = false;
        }
        if (AbstractC3482c.m15966b(this.f15067s) == 0.0f) {
            return z8;
        }
        AbstractC3482c.m15968d(this.f15067s, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m15895a() {
        this.f15065q.abortAnimation();
        m15913a0(1);
    }

    private C1861P getScrollFeedbackProvider() {
        if (this.f15068t == null) {
            this.f15068t = C1861P.m8914a(this);
        }
        return this.f15068t;
    }

    /* JADX INFO: renamed from: j */
    private boolean m15897j() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0);
    }

    /* JADX INFO: renamed from: k */
    private boolean m15898k() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    private static int m15899l(int i8, int i9, int i10) {
        if (i9 >= i10 || i8 < 0) {
            return 0;
        }
        return i9 + i8 > i10 ? i10 - i9 : i8;
    }

    /* JADX INFO: renamed from: q */
    private void m15900q(int i8) {
        if (i8 != 0) {
            if (this.f15046B) {
                m15909U(0, i8);
            } else {
                scrollBy(0, i8);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private boolean m15901r(int i8) {
        if (AbstractC3482c.m15966b(this.f15066r) != 0.0f) {
            if (m15892T(this.f15066r, i8)) {
                this.f15066r.onAbsorb(i8);
                return true;
            }
            m15920v(-i8);
            return true;
        }
        if (AbstractC3482c.m15966b(this.f15067s) == 0.0f) {
            return false;
        }
        int i9 = -i8;
        if (m15892T(this.f15067s, i9)) {
            this.f15067s.onAbsorb(i9);
            return true;
        }
        m15920v(i9);
        return true;
    }

    /* JADX INFO: renamed from: s */
    private void m15902s() {
        this.f15050F = -1;
        this.f15073y = false;
        m15885L();
        m15913a0(0);
        this.f15066r.onRelease();
        this.f15067s.onRelease();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX INFO: renamed from: u */
    private View m15903u(boolean z8, int i8, int i9) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z9 = false;
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = focusables.get(i10);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i8 < bottom && top < i9) {
                boolean z10 = i8 < top && bottom < i9;
                if (view == null) {
                    view = view2;
                    z9 = z10;
                } else {
                    boolean z11 = (z8 && top < view.getTop()) || (!z8 && bottom > view.getBottom());
                    if (z9) {
                        if (z10 && z11) {
                            view = view2;
                        }
                    } else if (z10) {
                        view = view2;
                        z9 = true;
                    } else if (z11) {
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: x */
    private float m15904x(int i8) {
        double dLog = Math.log((Math.abs(i8) * 0.35f) / (this.f15062n * 0.015f));
        float f9 = f15042R;
        return (float) (((double) (this.f15062n * 0.015f)) * Math.exp((((double) f9) / (((double) f9) - 1.0d)) * dLog));
    }

    /* JADX INFO: renamed from: z */
    private boolean m15905z(int i8, int i9) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i9 >= childAt.getTop() - scrollY && i9 < childAt.getBottom() - scrollY && i8 >= childAt.getLeft() && i8 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    boolean m15906J(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, boolean z8) {
        boolean z9;
        boolean z10;
        int i16;
        int overScrollMode = getOverScrollMode();
        boolean z11 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z12 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z13 = overScrollMode == 0 || (overScrollMode == 1 && z11);
        boolean z14 = overScrollMode == 0 || (overScrollMode == 1 && z12);
        int i17 = i10 + i8;
        int i18 = !z13 ? 0 : i14;
        int i19 = i11 + i9;
        int i20 = !z14 ? 0 : i15;
        int i21 = -i18;
        int i22 = i18 + i12;
        int i23 = -i20;
        int i24 = i20 + i13;
        if (i17 > i22) {
            i17 = i22;
            z9 = true;
        } else if (i17 < i21) {
            z9 = true;
            i17 = i21;
        } else {
            z9 = false;
        }
        if (i19 > i24) {
            i19 = i24;
            z10 = true;
        } else if (i19 < i23) {
            z10 = true;
            i19 = i23;
        } else {
            z10 = false;
        }
        if (!z10 || m15922y(1)) {
            i16 = i17;
        } else {
            int i25 = i17;
            this.f15065q.springBack(i25, i19, 0, 0, 0, getScrollRange());
            i16 = i25;
        }
        onOverScrolled(i16, i19, z9, z10);
        return z9 || z10;
    }

    /* JADX INFO: renamed from: K */
    public boolean m15907K(int i8) {
        boolean z8 = i8 == 130;
        int height = getHeight();
        if (z8) {
            this.f15064p.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f15064p;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f15064p.top = getScrollY() - height;
            Rect rect2 = this.f15064p;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f15064p;
        int i9 = rect3.top;
        int i10 = height + i9;
        rect3.bottom = i10;
        return m15888O(i8, i9, i10);
    }

    /* JADX INFO: renamed from: Q */
    int m15908Q(int i8, int i9, MotionEvent motionEvent, int i10, int i11, boolean z8) {
        int i12;
        int i13;
        VelocityTracker velocityTracker;
        if (i11 == 1) {
            m15912Y(2, i11);
        }
        boolean z9 = false;
        if (m15917o(0, i8, this.f15052H, this.f15051G, i11)) {
            int i14 = i8 - this.f15052H[1];
            i13 = this.f15051G[1];
            i12 = i14;
        } else {
            i12 = i8;
            i13 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z10 = m15897j() && !z8;
        int i15 = i12;
        boolean z11 = m15906J(0, i12, 0, scrollY, 0, scrollRange, 0, 0, true) && !m15922y(i11);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().m8916c(motionEvent.getDeviceId(), motionEvent.getSource(), i9, scrollY2);
        }
        int[] iArr = this.f15052H;
        iArr[1] = 0;
        m15918p(0, scrollY2, 0, i15 - scrollY2, this.f15051G, i11, iArr);
        int i16 = i13 + this.f15051G[1];
        int i17 = i15 - this.f15052H[1];
        int i18 = scrollY + i17;
        if (i18 < 0) {
            if (z10) {
                AbstractC3482c.m15968d(this.f15066r, (-i17) / getHeight(), i10 / getWidth());
                if (motionEvent != null) {
                    getScrollFeedbackProvider().m8915b(motionEvent.getDeviceId(), motionEvent.getSource(), i9, true);
                }
                if (!this.f15067s.isFinished()) {
                    this.f15067s.onRelease();
                }
            }
        } else if (i18 > scrollRange && z10) {
            AbstractC3482c.m15968d(this.f15067s, i17 / getHeight(), 1.0f - (i10 / getWidth()));
            if (motionEvent != null) {
                getScrollFeedbackProvider().m8915b(motionEvent.getDeviceId(), motionEvent.getSource(), i9, false);
            }
            if (!this.f15066r.isFinished()) {
                this.f15066r.onRelease();
            }
        }
        if (this.f15066r.isFinished() && this.f15067s.isFinished()) {
            z9 = z11;
        } else {
            postInvalidateOnAnimation();
        }
        if (z9 && i11 == 0 && (velocityTracker = this.f15074z) != null) {
            velocityTracker.clear();
        }
        if (i11 == 1) {
            m15913a0(i11);
            this.f15066r.onRelease();
            this.f15067s.onRelease();
        }
        return i16;
    }

    /* JADX INFO: renamed from: U */
    public final void m15909U(int i8, int i9) {
        m15893V(i8, i9, 250, false);
    }

    /* JADX INFO: renamed from: W */
    void m15910W(int i8, int i9, int i10, boolean z8) {
        m15893V(i8 - getScrollX(), i9 - getScrollY(), i10, z8);
    }

    /* JADX INFO: renamed from: X */
    void m15911X(int i8, int i9, boolean z8) {
        m15910W(i8, i9, 250, z8);
    }

    /* JADX INFO: renamed from: Y */
    public boolean m15912Y(int i8, int i9) {
        return this.f15057M.m8877p(i8, i9);
    }

    /* JADX INFO: renamed from: a0 */
    public void m15913a0(int i8) {
        this.f15057M.m8879r(i8);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // p135P.InterfaceC1841F
    /* JADX INFO: renamed from: b */
    public void mo8887b(View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        m15883H(i11, i12, iArr);
    }

    @Override // p135P.InterfaceC1839E
    /* JADX INFO: renamed from: c */
    public void mo8881c(View view, int i8, int i9, int i10, int i11, int i12) {
        m15883H(i11, i12, null);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f15065q.isFinished()) {
            return;
        }
        this.f15065q.computeScrollOffset();
        int currY = this.f15065q.getCurrY();
        int iM15916n = m15916n(currY - this.f15054J);
        this.f15054J = currY;
        int[] iArr = this.f15052H;
        iArr[1] = 0;
        m15917o(0, iM15916n, iArr, null, 1);
        int i8 = iM15916n - this.f15052H[1];
        int scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            C3476b.m15923a(this, Math.abs(this.f15065q.getCurrVelocity()));
        }
        if (i8 != 0) {
            int scrollY = getScrollY();
            m15906J(0, i8, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i9 = i8 - scrollY2;
            int[] iArr2 = this.f15052H;
            iArr2[1] = 0;
            m15918p(0, scrollY2, 0, i9, this.f15051G, 1, iArr2);
            i8 = i9 - this.f15052H[1];
        }
        if (i8 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i8 < 0) {
                    if (this.f15066r.isFinished()) {
                        this.f15066r.onAbsorb((int) this.f15065q.getCurrVelocity());
                    }
                } else if (this.f15067s.isFinished()) {
                    this.f15067s.onAbsorb((int) this.f15065q.getCurrVelocity());
                }
            }
            m15895a();
        }
        if (this.f15065q.isFinished()) {
            m15913a0(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // p135P.InterfaceC1839E
    /* JADX INFO: renamed from: d */
    public boolean mo8882d(View view, View view2, int i8, int i9) {
        return (i8 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m15919t(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f9, float f10, boolean z8) {
        return this.f15057M.m8866a(f9, f10, z8);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f9, float f10) {
        return this.f15057M.m8867b(f9, f10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i8, int i9, int[] iArr, int[] iArr2) {
        return m15917o(i8, i9, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i8, int i9, int i10, int i11, int[] iArr) {
        return this.f15057M.m8871f(i8, i9, i10, i11, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.f15066r.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            } else {
                paddingLeft = 0;
            }
            canvas.translate(paddingLeft, iMin);
            this.f15066r.setSize(width, height);
            if (this.f15066r.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.f15067s.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f15067s.setSize(width2, height2);
        if (this.f15067s.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // p135P.InterfaceC1839E
    /* JADX INFO: renamed from: e */
    public void mo8883e(View view, View view2, int i8, int i9) {
        this.f15056L.m8891c(view, view2, i8, i9);
        m15912Y(2, i9);
    }

    @Override // p135P.InterfaceC1839E
    /* JADX INFO: renamed from: f */
    public void mo8884f(View view, int i8) {
        this.f15056L.m8892d(view, i8);
        m15913a0(i8);
    }

    @Override // p135P.InterfaceC1839E
    /* JADX INFO: renamed from: g */
    public void mo8885g(View view, int i8, int i9, int[] iArr, int i10) {
        m15917o(i8, i9, iArr, null, i10);
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f15056L.m8889a();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    float getVerticalScrollFactorCompat() {
        if (this.f15058N == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f15058N = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f15058N;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return m15922y(0);
    }

    /* JADX INFO: renamed from: i */
    public boolean m15914i(int i8) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i8);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m15882G(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i8 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i8 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i8 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m15889P(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.f15064p);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f15064p);
            m15889P(m15915m(this.f15064p), 0, 1, true);
            viewFindNextFocus.requestFocus(i8);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && m15880E(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f15057M.m8874l();
    }

    /* JADX INFO: renamed from: m */
    protected int m15915m(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i8 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i9 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i8 - verticalFadingEdgeLength : i8;
        int i10 = rect.bottom;
        if (i10 > i9 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i9, (childAt.getBottom() + layoutParams.bottomMargin) - i8);
        }
        if (rect.top >= scrollY || i10 >= i9) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i9 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i8, int i9) {
        view.measure(ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i8, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* JADX INFO: renamed from: n */
    int m15916n(int i8) {
        int height = getHeight();
        if (i8 > 0 && AbstractC3482c.m15966b(this.f15066r) != 0.0f) {
            int iRound = Math.round(((-height) / 4.0f) * AbstractC3482c.m15968d(this.f15066r, ((-i8) * 4.0f) / height, 0.5f));
            if (iRound != i8) {
                this.f15066r.finish();
            }
            return i8 - iRound;
        }
        if (i8 >= 0 || AbstractC3482c.m15966b(this.f15067s) == 0.0f) {
            return i8;
        }
        float f9 = height;
        int iRound2 = Math.round((f9 / 4.0f) * AbstractC3482c.m15968d(this.f15067s, (i8 * 4.0f) / f9, 0.5f));
        if (iRound2 != i8) {
            this.f15067s.finish();
        }
        return i8 - iRound2;
    }

    /* JADX INFO: renamed from: o */
    public boolean m15917o(int i8, int i9, int[] iArr, int[] iArr2, int i10) {
        return this.f15057M.m8869d(i8, i9, iArr, iArr2, i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15071w = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i8;
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f15073y) {
            if (AbstractC1835C.m8860a(motionEvent, 2)) {
                axisValue = motionEvent.getAxisValue(9);
                i8 = 9;
                width = (int) motionEvent.getX();
            } else if (AbstractC1835C.m8860a(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i8 = 26;
                axisValue = axisValue2;
            } else {
                i8 = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                m15908Q(-((int) (axisValue * getVerticalScrollFactorCompat())), i8, motionEvent, width, 1, AbstractC1835C.m8860a(motionEvent, 8194));
                if (i8 == 0) {
                    return true;
                }
                this.f15061Q.m9216g(motionEvent, i8);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z8 = true;
        if (action == 2 && this.f15073y) {
            return true;
        }
        int i8 = action & 255;
        if (i8 == 0) {
            int y8 = (int) motionEvent.getY();
            if (m15905z((int) motionEvent.getX(), y8)) {
                this.f15069u = y8;
                this.f15050F = motionEvent.getPointerId(0);
                m15876A();
                this.f15074z.addMovement(motionEvent);
                this.f15065q.computeScrollOffset();
                if (!m15894Z(motionEvent) && this.f15065q.isFinished()) {
                    z8 = false;
                }
                this.f15073y = z8;
                m15912Y(2, 0);
            } else {
                if (!m15894Z(motionEvent) && this.f15065q.isFinished()) {
                    z8 = false;
                }
                this.f15073y = z8;
                m15885L();
            }
        } else if (i8 == 1) {
            this.f15073y = false;
            this.f15050F = -1;
            m15885L();
            if (this.f15065q.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m15913a0(0);
        } else if (i8 == 2) {
            int i9 = this.f15050F;
            if (i9 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i9);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i9 + " in onInterceptTouchEvent");
                } else {
                    int y9 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y9 - this.f15069u) > this.f15047C && (2 & getNestedScrollAxes()) == 0) {
                        this.f15073y = true;
                        this.f15069u = y9;
                        m15878C();
                        this.f15074z.addMovement(motionEvent);
                        this.f15053I = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i8 == 3) {
            this.f15073y = false;
            this.f15050F = -1;
            m15885L();
            if (this.f15065q.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m15913a0(0);
        } else if (i8 == 6) {
            m15884I(motionEvent);
        }
        return this.f15073y;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        int measuredHeight = 0;
        this.f15070v = false;
        View view = this.f15072x;
        if (view != null && m15881F(view, this)) {
            m15890R(this.f15072x);
        }
        this.f15072x = null;
        if (!this.f15071w) {
            if (this.f15055K != null) {
                scrollTo(getScrollX(), this.f15055K.f15076n);
                this.f15055K = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i11 - i9) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iM15899l = m15899l(scrollY, paddingTop, measuredHeight);
            if (iM15899l != scrollY) {
                scrollTo(getScrollX(), iM15899l);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f15071w = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (this.f15045A && View.MeasureSpec.getMode(i9) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f9, float f10, boolean z8) {
        if (z8) {
            return false;
        }
        dispatchNestedFling(0.0f, f10, true);
        m15920v((int) f10);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f9, float f10) {
        return dispatchNestedPreFling(f9, f10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i8, int i9, int[] iArr) {
        mo8885g(view, i8, i9, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i8, int i9, int i10, int i11) {
        m15883H(i11, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i8) {
        mo8883e(view, view2, i8, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i8, int i9, boolean z8, boolean z9) {
        super.scrollTo(i8, i9);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i8, Rect rect) {
        if (i8 == 2) {
            i8 = 130;
        } else if (i8 == 1) {
            i8 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i8) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i8);
        if (viewFindNextFocus == null || m15880E(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i8, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C3479e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3479e c3479e = (C3479e) parcelable;
        super.onRestoreInstanceState(c3479e.getSuperState());
        this.f15055K = c3479e;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C3479e c3479e = new C3479e(super.onSaveInstanceState());
        c3479e.f15076n = getScrollY();
        return c3479e;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i8, int i9, int i10, int i11) {
        super.onScrollChanged(i8, i9, i10, i11);
        InterfaceC3478d interfaceC3478d = this.f15059O;
        if (interfaceC3478d != null) {
            interfaceC3478d.mo15924a(this, i8, i9, i10, i11);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m15882G(viewFindFocus, 0, i11)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f15064p);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f15064p);
        m15900q(m15915m(this.f15064p));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i8) {
        return mo8882d(view, view2, i8, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo8884f(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        NestedScrollView nestedScrollView;
        ViewParent parent;
        m15878C();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f15053I = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f15053I);
        if (actionMasked == 0) {
            nestedScrollView = this;
            if (getChildCount() == 0) {
                return false;
            }
            if (nestedScrollView.f15073y && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!nestedScrollView.f15065q.isFinished()) {
                m15895a();
            }
            m15879D((int) motionEvent.getY(), motionEvent.getPointerId(0));
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f15050F);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f15050F + " in onTouchEvent");
                } else {
                    int y8 = (int) motionEvent.getY(iFindPointerIndex);
                    int i8 = this.f15069u - y8;
                    int iM15886M = i8 - m15886M(i8, motionEvent.getX(iFindPointerIndex));
                    if (!this.f15073y && Math.abs(iM15886M) > this.f15047C) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f15073y = true;
                        iM15886M = iM15886M > 0 ? iM15886M - this.f15047C : iM15886M + this.f15047C;
                    }
                    int i9 = iM15886M;
                    if (this.f15073y) {
                        nestedScrollView = this;
                        int iM15908Q = nestedScrollView.m15908Q(i9, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        nestedScrollView.f15069u = y8 - iM15908Q;
                        nestedScrollView.f15053I += iM15908Q;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f15073y && getChildCount() > 0 && this.f15065q.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                m15902s();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f15069u = (int) motionEvent.getY(actionIndex);
                this.f15050F = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m15884I(motionEvent);
                this.f15069u = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f15050F));
            }
            nestedScrollView = this;
        } else {
            nestedScrollView = this;
            VelocityTracker velocityTracker = nestedScrollView.f15074z;
            velocityTracker.computeCurrentVelocity(DateTimeConstants.MILLIS_PER_SECOND, nestedScrollView.f15049E);
            int yVelocity = (int) velocityTracker.getYVelocity(nestedScrollView.f15050F);
            if (Math.abs(yVelocity) >= nestedScrollView.f15048D) {
                if (!m15901r(yVelocity)) {
                    int i10 = -yVelocity;
                    float f9 = i10;
                    if (!dispatchNestedPreFling(0.0f, f9)) {
                        dispatchNestedFling(0.0f, f9, true);
                        m15920v(i10);
                    }
                }
            } else if (nestedScrollView.f15065q.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m15902s();
        }
        VelocityTracker velocityTracker2 = nestedScrollView.f15074z;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m15918p(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        this.f15057M.m8870e(i8, i9, i10, i11, iArr, i12, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f15070v) {
            this.f15072x = view2;
        } else {
            m15890R(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z8) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m15891S(rect, z8);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z8) {
        if (z8) {
            m15885L();
        }
        super.requestDisallowInterceptTouchEvent(z8);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f15070v = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i8, int i9) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iM15899l = m15899l(i8, width, width2);
            int iM15899l2 = m15899l(i9, height, height2);
            if (iM15899l == getScrollX() && iM15899l2 == getScrollY()) {
                return;
            }
            super.scrollTo(iM15899l, iM15899l2);
        }
    }

    public void setFillViewport(boolean z8) {
        if (z8 != this.f15045A) {
            this.f15045A = z8;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z8) {
        this.f15057M.m8875m(z8);
    }

    public void setOnScrollChangeListener(InterfaceC3478d interfaceC3478d) {
        this.f15059O = interfaceC3478d;
    }

    public void setSmoothScrollingEnabled(boolean z8) {
        this.f15046B = z8;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i8) {
        return m15912Y(i8, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        m15913a0(0);
    }

    /* JADX INFO: renamed from: t */
    public boolean m15919t(KeyEvent keyEvent) {
        this.f15064p.setEmpty();
        if (!m15898k()) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? m15921w(33) : m15914i(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? m15921w(130) : m15914i(130);
            }
            if (keyCode == 62) {
                m15907K(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
            if (keyCode == 92) {
                return m15921w(33);
            }
            if (keyCode == 93) {
                return m15921w(130);
            }
            if (keyCode == 122) {
                m15907K(33);
                return false;
            }
            if (keyCode == 123) {
                m15907K(130);
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public void m15920v(int i8) {
        if (getChildCount() > 0) {
            this.f15065q.fling(getScrollX(), getScrollY(), 0, i8, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m15887N(true);
            if (Build.VERSION.SDK_INT >= 35) {
                C3476b.m15923a(this, Math.abs(this.f15065q.getCurrVelocity()));
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m15921w(int i8) {
        int childCount;
        boolean z8 = i8 == 130;
        int height = getHeight();
        Rect rect = this.f15064p;
        rect.top = 0;
        rect.bottom = height;
        if (z8 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f15064p.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f15064p;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f15064p;
        return m15888O(i8, rect3.top, rect3.bottom);
    }

    /* JADX INFO: renamed from: y */
    public boolean m15922y(int i8) {
        return this.f15057M.m8873k(i8);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f15064p = new Rect();
        this.f15070v = true;
        this.f15071w = false;
        this.f15072x = null;
        this.f15073y = false;
        this.f15046B = true;
        this.f15050F = -1;
        this.f15051G = new int[2];
        this.f15052H = new int[2];
        C3477c c3477c = new C3477c();
        this.f15060P = c3477c;
        this.f15061Q = new C1914o(getContext(), c3477c);
        this.f15066r = AbstractC3482c.m15965a(context, attributeSet);
        this.f15067s = AbstractC3482c.m15965a(context, attributeSet);
        this.f15062n = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        m15877B();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f15044T, i8, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f15056L = new C1843G(this);
        this.f15057M = new C1837D(this);
        setNestedScrollingEnabled(true);
        AbstractC1883a0.m8991d0(this, f15043S);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8) {
        if (getChildCount() <= 0) {
            super.addView(view, i8);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i8, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
