package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000A.AbstractC0000a;
import p000A.AbstractC0001b;
import p000A.AbstractC0002c;
import p027D.AbstractC0274b;
import p063H.AbstractC0746a;
import p126O.AbstractC1765c;
import p126O.C1769g;
import p126O.InterfaceC1767e;
import p135P.AbstractC1883a0;
import p135P.AbstractC1928v;
import p135P.C1843G;
import p135P.C1935y0;
import p135P.InterfaceC1839E;
import p135P.InterfaceC1841F;
import p135P.InterfaceC1845H;
import p189V.AbstractC2569a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC1839E, InterfaceC1841F {

    /* JADX INFO: renamed from: H */
    static final String f14949H;

    /* JADX INFO: renamed from: I */
    static final Class[] f14950I;

    /* JADX INFO: renamed from: J */
    static final ThreadLocal f14951J;

    /* JADX INFO: renamed from: K */
    static final Comparator f14952K;

    /* JADX INFO: renamed from: L */
    private static final InterfaceC1767e f14953L;

    /* JADX INFO: renamed from: A */
    private boolean f14954A;

    /* JADX INFO: renamed from: B */
    private C1935y0 f14955B;

    /* JADX INFO: renamed from: C */
    private boolean f14956C;

    /* JADX INFO: renamed from: D */
    private Drawable f14957D;

    /* JADX INFO: renamed from: E */
    ViewGroup.OnHierarchyChangeListener f14958E;

    /* JADX INFO: renamed from: F */
    private InterfaceC1845H f14959F;

    /* JADX INFO: renamed from: G */
    private final C1843G f14960G;

    /* JADX INFO: renamed from: n */
    private final List f14961n;

    /* JADX INFO: renamed from: o */
    private final C3465b f14962o;

    /* JADX INFO: renamed from: p */
    private final List f14963p;

    /* JADX INFO: renamed from: q */
    private final List f14964q;

    /* JADX INFO: renamed from: r */
    private Paint f14965r;

    /* JADX INFO: renamed from: s */
    private final int[] f14966s;

    /* JADX INFO: renamed from: t */
    private final int[] f14967t;

    /* JADX INFO: renamed from: u */
    private boolean f14968u;

    /* JADX INFO: renamed from: v */
    private boolean f14969v;

    /* JADX INFO: renamed from: w */
    private int[] f14970w;

    /* JADX INFO: renamed from: x */
    private View f14971x;

    /* JADX INFO: renamed from: y */
    private View f14972y;

    /* JADX INFO: renamed from: z */
    private ViewTreeObserverOnPreDrawListenerC3461f f14973z;

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3456a implements InterfaceC1845H {
        C3456a() {
        }

        @Override // p135P.InterfaceC1845H
        /* JADX INFO: renamed from: a */
        public C1935y0 mo8894a(View view, C1935y0 c1935y0) {
            return CoordinatorLayout.this.m15744U(c1935y0);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC3457b {
        public AbstractC3457b() {
        }

        /* JADX INFO: renamed from: A */
        public boolean mo15757A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i8, int i9) {
            if (i9 == 0) {
                return m15786z(coordinatorLayout, view, view2, view3, i8);
            }
            return false;
        }

        /* JADX INFO: renamed from: C */
        public void mo15759C(CoordinatorLayout coordinatorLayout, View view, View view2, int i8) {
            if (i8 == 0) {
                m15758B(coordinatorLayout, view, view2);
            }
        }

        /* JADX INFO: renamed from: D */
        public boolean mo15760D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: a */
        public boolean m15761a(CoordinatorLayout coordinatorLayout, View view) {
            return m15764d(coordinatorLayout, view) > 0.0f;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo15762b(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public int m15763c(CoordinatorLayout coordinatorLayout, View view) {
            return -16777216;
        }

        /* JADX INFO: renamed from: d */
        public float m15764d(CoordinatorLayout coordinatorLayout, View view) {
            return 0.0f;
        }

        /* JADX INFO: renamed from: e */
        public boolean mo15765e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* JADX INFO: renamed from: h */
        public boolean mo15768h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* JADX INFO: renamed from: k */
        public boolean mo15771k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: l */
        public boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
            return false;
        }

        /* JADX INFO: renamed from: m */
        public boolean mo15773m(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, int i10, int i11) {
            return false;
        }

        /* JADX INFO: renamed from: n */
        public boolean m15774n(CoordinatorLayout coordinatorLayout, View view, View view2, float f9, float f10, boolean z8) {
            return false;
        }

        /* JADX INFO: renamed from: o */
        public boolean mo15775o(CoordinatorLayout coordinatorLayout, View view, View view2, float f9, float f10) {
            return false;
        }

        /* JADX INFO: renamed from: q */
        public void mo15777q(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int[] iArr, int i10) {
            if (i10 == 0) {
                m15776p(coordinatorLayout, view, view2, i8, i9, iArr);
            }
        }

        /* JADX INFO: renamed from: s */
        public void m15779s(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int i10, int i11, int i12) {
            if (i12 == 0) {
                m15778r(coordinatorLayout, view, view2, i8, i9, i10, i11);
            }
        }

        /* JADX INFO: renamed from: t */
        public void mo15780t(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
            iArr[0] = iArr[0] + i10;
            iArr[1] = iArr[1] + i11;
            m15779s(coordinatorLayout, view, view2, i8, i9, i10, i11, i12);
        }

        /* JADX INFO: renamed from: v */
        public void m15782v(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i8, int i9) {
            if (i9 == 0) {
                m15781u(coordinatorLayout, view, view2, view3, i8);
            }
        }

        /* JADX INFO: renamed from: w */
        public boolean mo15783w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z8) {
            return false;
        }

        /* JADX INFO: renamed from: y */
        public Parcelable mo15785y(CoordinatorLayout coordinatorLayout, View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        /* JADX INFO: renamed from: z */
        public boolean m15786z(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i8) {
            return false;
        }

        public AbstractC3457b(Context context, AttributeSet attributeSet) {
        }

        /* JADX INFO: renamed from: j */
        public void mo15770j() {
        }

        /* JADX INFO: renamed from: g */
        public void mo15767g(C3460e c3460e) {
        }

        /* JADX INFO: renamed from: B */
        public void m15758B(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* JADX INFO: renamed from: f */
        public C1935y0 m15766f(CoordinatorLayout coordinatorLayout, View view, C1935y0 c1935y0) {
            return c1935y0;
        }

        /* JADX INFO: renamed from: i */
        public void mo15769i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* JADX INFO: renamed from: x */
        public void mo15784x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: u */
        public void m15781u(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i8) {
        }

        /* JADX INFO: renamed from: p */
        public void m15776p(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int[] iArr) {
        }

        /* JADX INFO: renamed from: r */
        public void m15778r(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int i10, int i11) {
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface InterfaceC3458c {
        Class value();
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class ViewGroupOnHierarchyChangeListenerC3459d implements ViewGroup.OnHierarchyChangeListener {
        ViewGroupOnHierarchyChangeListenerC3459d() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f14958E;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m15739F(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f14958E;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewTreeObserverOnPreDrawListenerC3461f implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserverOnPreDrawListenerC3461f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m15739F(0);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3463h implements Comparator {
        C3463h() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM8964G = AbstractC1883a0.m8964G(view);
            float fM8964G2 = AbstractC1883a0.m8964G(view2);
            if (fM8964G > fM8964G2) {
                return -1;
            }
            return fM8964G < fM8964G2 ? 1 : 0;
        }
    }

    static {
        Package r8 = CoordinatorLayout.class.getPackage();
        f14949H = r8 != null ? r8.getName() : null;
        f14952K = new C3463h();
        f14950I = new Class[]{Context.class, AttributeSet.class};
        f14951J = new ThreadLocal();
        f14953L = new C1769g(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0000a.f0a);
    }

    /* JADX INFO: renamed from: A */
    private void m15715A(View view, int i8) {
        C3460e c3460e = (C3460e) view.getLayoutParams();
        Rect rectM15730a = m15730a();
        rectM15730a.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3460e).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3460e).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c3460e).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin);
        if (this.f14955B != null && AbstractC1883a0.m9022t(this) && !AbstractC1883a0.m9022t(view)) {
            rectM15730a.left += this.f14955B.m9270k();
            rectM15730a.top += this.f14955B.m9272m();
            rectM15730a.right -= this.f14955B.m9271l();
            rectM15730a.bottom -= this.f14955B.m9269j();
        }
        Rect rectM15730a2 = m15730a();
        AbstractC1928v.m9241a(m15725Q(c3460e.f14978c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectM15730a, rectM15730a2, i8);
        view.layout(rectM15730a2.left, rectM15730a2.top, rectM15730a2.right, rectM15730a2.bottom);
        m15722M(rectM15730a);
        m15722M(rectM15730a2);
    }

    /* JADX INFO: renamed from: B */
    private void m15716B(View view, View view2, int i8) {
        Rect rectM15730a = m15730a();
        Rect rectM15730a2 = m15730a();
        try {
            m15752r(view2, rectM15730a);
            m15753s(view, i8, rectM15730a, rectM15730a2);
            view.layout(rectM15730a2.left, rectM15730a2.top, rectM15730a2.right, rectM15730a2.bottom);
        } finally {
            m15722M(rectM15730a);
            m15722M(rectM15730a2);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m15717C(View view, int i8, int i9) {
        int i10;
        C3460e c3460e = (C3460e) view.getLayoutParams();
        int iM9242b = AbstractC1928v.m9242b(m15726R(c3460e.f14978c), i9);
        int i11 = iM9242b & 7;
        int i12 = iM9242b & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i9 == 1) {
            i8 = width - i8;
        }
        int iM15735u = m15735u(i8) - measuredWidth;
        if (i11 == 1) {
            iM15735u += measuredWidth / 2;
        } else if (i11 == 5) {
            iM15735u += measuredWidth;
        }
        if (i12 != 16) {
            i10 = i12 != 80 ? 0 : measuredHeight;
        } else {
            i10 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3460e).leftMargin, Math.min(iM15735u, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c3460e).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3460e).topMargin, Math.min(i10, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    /* JADX INFO: renamed from: D */
    private void m15718D(View view, Rect rect, int i8) {
        boolean z8;
        boolean z9;
        int width;
        int i9;
        int i10;
        int i11;
        int height;
        int i12;
        int i13;
        int i14;
        if (AbstractC1883a0.m8969L(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C3460e c3460e = (C3460e) view.getLayoutParams();
            AbstractC3457b abstractC3457bM15794e = c3460e.m15794e();
            Rect rectM15730a = m15730a();
            Rect rectM15730a2 = m15730a();
            rectM15730a2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (abstractC3457bM15794e == null || !abstractC3457bM15794e.mo15762b(this, view, rectM15730a)) {
                rectM15730a.set(rectM15730a2);
            } else if (!rectM15730a2.contains(rectM15730a)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectM15730a.toShortString() + " | Bounds:" + rectM15730a2.toShortString());
            }
            m15722M(rectM15730a2);
            if (rectM15730a.isEmpty()) {
                m15722M(rectM15730a);
                return;
            }
            int iM9242b = AbstractC1928v.m9242b(c3460e.f14983h, i8);
            boolean z10 = true;
            if ((iM9242b & 48) != 48 || (i13 = (rectM15730a.top - ((ViewGroup.MarginLayoutParams) c3460e).topMargin) - c3460e.f14985j) >= (i14 = rect.top)) {
                z8 = false;
            } else {
                m15728T(view, i14 - i13);
                z8 = true;
            }
            if ((iM9242b & 80) == 80 && (height = ((getHeight() - rectM15730a.bottom) - ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin) + c3460e.f14985j) < (i12 = rect.bottom)) {
                m15728T(view, height - i12);
                z8 = true;
            }
            if (!z8) {
                m15728T(view, 0);
            }
            if ((iM9242b & 3) != 3 || (i10 = (rectM15730a.left - ((ViewGroup.MarginLayoutParams) c3460e).leftMargin) - c3460e.f14984i) >= (i11 = rect.left)) {
                z9 = false;
            } else {
                m15727S(view, i11 - i10);
                z9 = true;
            }
            if ((iM9242b & 5) != 5 || (width = ((getWidth() - rectM15730a.right) - ((ViewGroup.MarginLayoutParams) c3460e).rightMargin) + c3460e.f14984i) >= (i9 = rect.right)) {
                z10 = z9;
            } else {
                m15727S(view, width - i9);
            }
            if (!z10) {
                m15727S(view, 0);
            }
            m15722M(rectM15730a);
        }
    }

    /* JADX INFO: renamed from: I */
    static AbstractC3457b m15719I(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f14949H;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal threadLocal = f14951J;
            Map map = (Map) threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f14950I);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (AbstractC3457b) constructor.newInstance(context, attributeSet);
        } catch (Exception e9) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e9);
        }
    }

    /* JADX INFO: renamed from: J */
    private boolean m15720J(MotionEvent motionEvent, int i8) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.f14963p;
        m15736x(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zMo15771k = false;
        boolean z8 = false;
        for (int i9 = 0; i9 < size; i9++) {
            View view = (View) list.get(i9);
            C3460e c3460e = (C3460e) view.getLayoutParams();
            AbstractC3457b abstractC3457bM15794e = c3460e.m15794e();
            if (!(zMo15771k || z8) || actionMasked == 0) {
                if (!zMo15771k && abstractC3457bM15794e != null) {
                    if (i8 == 0) {
                        zMo15771k = abstractC3457bM15794e.mo15771k(this, view, motionEvent);
                    } else if (i8 == 1) {
                        zMo15771k = abstractC3457bM15794e.mo15760D(this, view, motionEvent);
                    }
                    if (zMo15771k) {
                        this.f14971x = view;
                    }
                }
                boolean zM15792c = c3460e.m15792c();
                boolean zM15797h = c3460e.m15797h(this, view);
                z8 = zM15797h && !zM15792c;
                if (zM15797h && !z8) {
                    break;
                }
            } else if (abstractC3457bM15794e != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i8 == 0) {
                    abstractC3457bM15794e.mo15771k(this, view, motionEventObtain);
                } else if (i8 == 1) {
                    abstractC3457bM15794e.mo15760D(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zMo15771k;
    }

    /* JADX INFO: renamed from: K */
    private void m15721K() {
        this.f14961n.clear();
        this.f14962o.m15816c();
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            C3460e c3460eM15755w = m15755w(childAt);
            c3460eM15755w.m15793d(this, childAt);
            this.f14962o.m15815b(childAt);
            for (int i9 = 0; i9 < childCount; i9++) {
                if (i9 != i8) {
                    View childAt2 = getChildAt(i9);
                    if (c3460eM15755w.m15791b(this, childAt, childAt2)) {
                        if (!this.f14962o.m15817d(childAt2)) {
                            this.f14962o.m15815b(childAt2);
                        }
                        this.f14962o.m15814a(childAt2, childAt);
                    }
                }
            }
        }
        this.f14961n.addAll(this.f14962o.m15819h());
        Collections.reverse(this.f14961n);
    }

    /* JADX INFO: renamed from: M */
    private static void m15722M(Rect rect) {
        rect.setEmpty();
        f14953L.mo8434a(rect);
    }

    /* JADX INFO: renamed from: O */
    private void m15723O(boolean z8) {
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            AbstractC3457b abstractC3457bM15794e = ((C3460e) childAt.getLayoutParams()).m15794e();
            if (abstractC3457bM15794e != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z8) {
                    abstractC3457bM15794e.mo15771k(this, childAt, motionEventObtain);
                } else {
                    abstractC3457bM15794e.mo15760D(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            ((C3460e) getChildAt(i9).getLayoutParams()).m15801l();
        }
        this.f14971x = null;
        this.f14968u = false;
    }

    /* JADX INFO: renamed from: P */
    private static int m15724P(int i8) {
        if (i8 == 0) {
            return 17;
        }
        return i8;
    }

    /* JADX INFO: renamed from: Q */
    private static int m15725Q(int i8) {
        if ((i8 & 7) == 0) {
            i8 |= 8388611;
        }
        return (i8 & 112) == 0 ? i8 | 48 : i8;
    }

    /* JADX INFO: renamed from: R */
    private static int m15726R(int i8) {
        if (i8 == 0) {
            return 8388661;
        }
        return i8;
    }

    /* JADX INFO: renamed from: S */
    private void m15727S(View view, int i8) {
        C3460e c3460e = (C3460e) view.getLayoutParams();
        int i9 = c3460e.f14984i;
        if (i9 != i8) {
            AbstractC1883a0.m8972O(view, i8 - i9);
            c3460e.f14984i = i8;
        }
    }

    /* JADX INFO: renamed from: T */
    private void m15728T(View view, int i8) {
        C3460e c3460e = (C3460e) view.getLayoutParams();
        int i9 = c3460e.f14985j;
        if (i9 != i8) {
            AbstractC1883a0.m8973P(view, i8 - i9);
            c3460e.f14985j = i8;
        }
    }

    /* JADX INFO: renamed from: V */
    private void m15729V() {
        if (!AbstractC1883a0.m9022t(this)) {
            AbstractC1883a0.m9011n0(this, null);
            return;
        }
        if (this.f14959F == null) {
            this.f14959F = new C3456a();
        }
        AbstractC1883a0.m9011n0(this, this.f14959F);
        setSystemUiVisibility(1280);
    }

    /* JADX INFO: renamed from: a */
    private static Rect m15730a() {
        Rect rect = (Rect) f14953L.mo8435b();
        return rect == null ? new Rect() : rect;
    }

    /* JADX INFO: renamed from: i */
    private static int m15731i(int i8, int i9, int i10) {
        if (i8 < i9) {
            return i9;
        }
        return i8 > i10 ? i10 : i8;
    }

    /* JADX INFO: renamed from: j */
    private void m15732j(C3460e c3460e, Rect rect, int i8, int i9) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c3460e).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i8) - ((ViewGroup.MarginLayoutParams) c3460e).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3460e).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i9) - ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin));
        rect.set(iMax, iMax2, i8 + iMax, i9 + iMax2);
    }

    /* JADX INFO: renamed from: k */
    private C1935y0 m15733k(C1935y0 c1935y0) {
        AbstractC3457b abstractC3457bM15794e;
        if (c1935y0.m9276r()) {
            return c1935y0;
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (AbstractC1883a0.m9022t(childAt) && (abstractC3457bM15794e = ((C3460e) childAt.getLayoutParams()).m15794e()) != null) {
                c1935y0 = abstractC3457bM15794e.m15766f(this, childAt, c1935y0);
                if (c1935y0.m9276r()) {
                    return c1935y0;
                }
            }
        }
        return c1935y0;
    }

    /* JADX INFO: renamed from: t */
    private void m15734t(View view, int i8, Rect rect, Rect rect2, C3460e c3460e, int i9, int i10) {
        int iWidth;
        int iHeight;
        int iM9242b = AbstractC1928v.m9242b(m15724P(c3460e.f14978c), i8);
        int iM9242b2 = AbstractC1928v.m9242b(m15725Q(c3460e.f14979d), i8);
        int i11 = iM9242b & 7;
        int i12 = iM9242b & 112;
        int i13 = iM9242b2 & 7;
        int i14 = iM9242b2 & 112;
        if (i13 != 1) {
            iWidth = i13 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i14 != 16) {
            iHeight = i14 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i11 == 1) {
            iWidth -= i9 / 2;
        } else if (i11 != 5) {
            iWidth -= i9;
        }
        if (i12 == 16) {
            iHeight -= i10 / 2;
        } else if (i12 != 80) {
            iHeight -= i10;
        }
        rect2.set(iWidth, iHeight, i9 + iWidth, i10 + iHeight);
    }

    /* JADX INFO: renamed from: u */
    private int m15735u(int i8) {
        int[] iArr = this.f14970w;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i8);
            return 0;
        }
        if (i8 >= 0 && i8 < iArr.length) {
            return iArr[i8];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i8 + " out of range for " + this);
        return 0;
    }

    /* JADX INFO: renamed from: x */
    private void m15736x(List list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i8) : i8));
        }
        Comparator comparator = f14952K;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* JADX INFO: renamed from: y */
    private boolean m15737y(View view) {
        return this.f14962o.m15820i(view);
    }

    /* JADX INFO: renamed from: E */
    void m15738E(View view, int i8) {
        AbstractC3457b abstractC3457bM15794e;
        C3460e c3460e = (C3460e) view.getLayoutParams();
        if (c3460e.f14986k != null) {
            Rect rectM15730a = m15730a();
            Rect rectM15730a2 = m15730a();
            Rect rectM15730a3 = m15730a();
            m15752r(c3460e.f14986k, rectM15730a);
            m15750p(view, false, rectM15730a2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m15734t(view, i8, rectM15730a, rectM15730a3, c3460e, measuredWidth, measuredHeight);
            boolean z8 = (rectM15730a3.left == rectM15730a2.left && rectM15730a3.top == rectM15730a2.top) ? false : true;
            m15732j(c3460e, rectM15730a3, measuredWidth, measuredHeight);
            int i9 = rectM15730a3.left - rectM15730a2.left;
            int i10 = rectM15730a3.top - rectM15730a2.top;
            if (i9 != 0) {
                AbstractC1883a0.m8972O(view, i9);
            }
            if (i10 != 0) {
                AbstractC1883a0.m8973P(view, i10);
            }
            if (z8 && (abstractC3457bM15794e = c3460e.m15794e()) != null) {
                abstractC3457bM15794e.mo15768h(this, view, c3460e.f14986k);
            }
            m15722M(rectM15730a);
            m15722M(rectM15730a2);
            m15722M(rectM15730a3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX INFO: renamed from: F */
    final void m15739F(int i8) {
        int i9;
        AbstractC3457b abstractC3457bM15794e;
        boolean zMo15768h;
        int iM9027w = AbstractC1883a0.m9027w(this);
        int size = this.f14961n.size();
        Rect rectM15730a = m15730a();
        Rect rectM15730a2 = m15730a();
        Rect rectM15730a3 = m15730a();
        for (int i10 = 0; i10 < size; i10++) {
            View view = (View) this.f14961n.get(i10);
            C3460e c3460e = (C3460e) view.getLayoutParams();
            if (i8 != 0 || view.getVisibility() != 8) {
                for (int i11 = 0; i11 < i10; i11++) {
                    if (c3460e.f14987l == ((View) this.f14961n.get(i11))) {
                        m15738E(view, iM9027w);
                    }
                }
                m15750p(view, true, rectM15730a2);
                if (c3460e.f14982g != 0 && !rectM15730a2.isEmpty()) {
                    int iM9242b = AbstractC1928v.m9242b(c3460e.f14982g, iM9027w);
                    int i12 = iM9242b & 112;
                    if (i12 == 48) {
                        rectM15730a.top = Math.max(rectM15730a.top, rectM15730a2.bottom);
                    } else if (i12 == 80) {
                        rectM15730a.bottom = Math.max(rectM15730a.bottom, getHeight() - rectM15730a2.top);
                    }
                    int i13 = iM9242b & 7;
                    if (i13 == 3) {
                        rectM15730a.left = Math.max(rectM15730a.left, rectM15730a2.right);
                    } else if (i13 == 5) {
                        rectM15730a.right = Math.max(rectM15730a.right, getWidth() - rectM15730a2.left);
                    }
                }
                if (c3460e.f14983h != 0 && view.getVisibility() == 0) {
                    m15718D(view, rectM15730a, iM9027w);
                }
                if (i8 != 2) {
                    m15754v(view, rectM15730a3);
                    if (!rectM15730a3.equals(rectM15730a2)) {
                        m15742L(view, rectM15730a2);
                        for (i9 = i10 + 1; i9 < size; i9++) {
                            View view2 = (View) this.f14961n.get(i9);
                            C3460e c3460e2 = (C3460e) view2.getLayoutParams();
                            abstractC3457bM15794e = c3460e2.m15794e();
                            if (abstractC3457bM15794e == null && abstractC3457bM15794e.mo15765e(this, view2, view)) {
                                if (i8 == 0 && c3460e2.m15795f()) {
                                    c3460e2.m15799j();
                                } else {
                                    if (i8 != 2) {
                                        zMo15768h = abstractC3457bM15794e.mo15768h(this, view2, view);
                                    } else {
                                        abstractC3457bM15794e.mo15769i(this, view2, view);
                                        zMo15768h = true;
                                    }
                                    if (i8 == 1) {
                                        c3460e2.m15803o(zMo15768h);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i9 < size) {
                        View view3 = (View) this.f14961n.get(i9);
                        C3460e c3460e3 = (C3460e) view3.getLayoutParams();
                        abstractC3457bM15794e = c3460e3.m15794e();
                        if (abstractC3457bM15794e == null) {
                        }
                    }
                }
            }
        }
        m15722M(rectM15730a);
        m15722M(rectM15730a2);
        m15722M(rectM15730a3);
    }

    /* JADX INFO: renamed from: G */
    public void m15740G(View view, int i8) {
        C3460e c3460e = (C3460e) view.getLayoutParams();
        if (c3460e.m15790a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = c3460e.f14986k;
        if (view2 != null) {
            m15716B(view, view2, i8);
            return;
        }
        int i9 = c3460e.f14980e;
        if (i9 >= 0) {
            m15717C(view, i9, i8);
        } else {
            m15715A(view, i8);
        }
    }

    /* JADX INFO: renamed from: H */
    public void m15741H(View view, int i8, int i9, int i10, int i11) {
        measureChildWithMargins(view, i8, i9, i10, i11);
    }

    /* JADX INFO: renamed from: L */
    void m15742L(View view, Rect rect) {
        ((C3460e) view.getLayoutParams()).m15804p(rect);
    }

    /* JADX INFO: renamed from: N */
    void m15743N() {
        if (this.f14969v && this.f14973z != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f14973z);
        }
        this.f14954A = false;
    }

    /* JADX INFO: renamed from: U */
    final C1935y0 m15744U(C1935y0 c1935y0) {
        if (AbstractC1765c.m8430a(this.f14955B, c1935y0)) {
            return c1935y0;
        }
        this.f14955B = c1935y0;
        boolean z8 = false;
        boolean z9 = c1935y0 != null && c1935y0.m9272m() > 0;
        this.f14956C = z9;
        if (!z9 && getBackground() == null) {
            z8 = true;
        }
        setWillNotDraw(z8);
        C1935y0 c1935y0M15733k = m15733k(c1935y0);
        requestLayout();
        return c1935y0M15733k;
    }

    @Override // p135P.InterfaceC1841F
    /* JADX INFO: renamed from: b */
    public void mo8887b(View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        AbstractC3457b abstractC3457bM15794e;
        int childCount = getChildCount();
        boolean z8 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C3460e c3460e = (C3460e) childAt.getLayoutParams();
                if (c3460e.m15798i(i12) && (abstractC3457bM15794e = c3460e.m15794e()) != null) {
                    int[] iArr2 = this.f14966s;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC3457bM15794e.mo15780t(this, childAt, view, i8, i9, i10, i11, i12, iArr2);
                    int[] iArr3 = this.f14966s;
                    iMax = i10 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f14966s;
                    iMax2 = i11 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z8 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z8) {
            m15739F(1);
        }
    }

    @Override // p135P.InterfaceC1839E
    /* JADX INFO: renamed from: c */
    public void mo8881c(View view, int i8, int i9, int i10, int i11, int i12) {
        mo8887b(view, i8, i9, i10, i11, 0, this.f14967t);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C3460e) && super.checkLayoutParams(layoutParams);
    }

    @Override // p135P.InterfaceC1839E
    /* JADX INFO: renamed from: d */
    public boolean mo8882d(View view, View view2, int i8, int i9) {
        int childCount = getChildCount();
        boolean z8 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C3460e c3460e = (C3460e) childAt.getLayoutParams();
                AbstractC3457b abstractC3457bM15794e = c3460e.m15794e();
                if (abstractC3457bM15794e != null) {
                    boolean zMo15757A = abstractC3457bM15794e.mo15757A(this, childAt, view, view2, i8, i9);
                    z8 |= zMo15757A;
                    c3460e.m15805q(i9, zMo15757A);
                } else {
                    c3460e.m15805q(i9, false);
                }
            }
        }
        return z8;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j8) {
        C3460e c3460e = (C3460e) view.getLayoutParams();
        AbstractC3457b abstractC3457b = c3460e.f14976a;
        if (abstractC3457b != null) {
            float fM15764d = abstractC3457b.m15764d(this, view);
            if (fM15764d > 0.0f) {
                if (this.f14965r == null) {
                    this.f14965r = new Paint();
                }
                this.f14965r.setColor(c3460e.f14976a.m15763c(this, view));
                this.f14965r.setAlpha(m15731i(Math.round(fM15764d * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f14965r);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j8);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f14957D;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // p135P.InterfaceC1839E
    /* JADX INFO: renamed from: e */
    public void mo8883e(View view, View view2, int i8, int i9) {
        AbstractC3457b abstractC3457bM15794e;
        View view3;
        View view4;
        int i10;
        int i11;
        this.f14960G.m8891c(view, view2, i8, i9);
        this.f14972y = view2;
        int childCount = getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            C3460e c3460e = (C3460e) childAt.getLayoutParams();
            if (c3460e.m15798i(i9) && (abstractC3457bM15794e = c3460e.m15794e()) != null) {
                view3 = view;
                view4 = view2;
                i10 = i8;
                i11 = i9;
                abstractC3457bM15794e.m15782v(this, childAt, view3, view4, i10, i11);
            } else {
                view3 = view;
                view4 = view2;
                i10 = i8;
                i11 = i9;
            }
            i12++;
            view = view3;
            view2 = view4;
            i8 = i10;
            i9 = i11;
        }
    }

    @Override // p135P.InterfaceC1839E
    /* JADX INFO: renamed from: f */
    public void mo8884f(View view, int i8) {
        this.f14960G.m8892d(view, i8);
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            C3460e c3460e = (C3460e) childAt.getLayoutParams();
            if (c3460e.m15798i(i8)) {
                AbstractC3457b abstractC3457bM15794e = c3460e.m15794e();
                if (abstractC3457bM15794e != null) {
                    abstractC3457bM15794e.mo15759C(this, childAt, view, i8);
                }
                c3460e.m15800k(i8);
                c3460e.m15799j();
            }
        }
        this.f14972y = null;
    }

    @Override // p135P.InterfaceC1839E
    /* JADX INFO: renamed from: g */
    public void mo8885g(View view, int i8, int i9, int[] iArr, int i10) {
        AbstractC3457b abstractC3457bM15794e;
        int childCount = getChildCount();
        boolean z8 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                C3460e c3460e = (C3460e) childAt.getLayoutParams();
                if (c3460e.m15798i(i10) && (abstractC3457bM15794e = c3460e.m15794e()) != null) {
                    int[] iArr2 = this.f14966s;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC3457bM15794e.mo15777q(this, childAt, view, i8, i9, iArr2, i10);
                    int[] iArr3 = this.f14966s;
                    iMax = i8 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f14966s;
                    iMax2 = i9 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z8 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z8) {
            m15739F(1);
        }
    }

    final List<View> getDependencySortedChildren() {
        m15721K();
        return Collections.unmodifiableList(this.f14961n);
    }

    public final C1935y0 getLastWindowInsets() {
        return this.f14955B;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f14960G.m8889a();
    }

    public Drawable getStatusBarBackground() {
        return this.f14957D;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    /* JADX INFO: renamed from: h */
    void m15745h() {
        if (this.f14969v) {
            if (this.f14973z == null) {
                this.f14973z = new ViewTreeObserverOnPreDrawListenerC3461f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f14973z);
        }
        this.f14954A = true;
    }

    /* JADX INFO: renamed from: l */
    void m15746l() {
        int childCount = getChildCount();
        boolean z8 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            if (m15737y(getChildAt(i8))) {
                z8 = true;
                break;
            }
        }
        if (z8 != this.f14954A) {
            if (z8) {
                m15745h();
            } else {
                m15743N();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C3460e generateDefaultLayoutParams() {
        return new C3460e(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C3460e generateLayoutParams(AttributeSet attributeSet) {
        return new C3460e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C3460e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C3460e) {
            return new C3460e((C3460e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3460e((ViewGroup.MarginLayoutParams) layoutParams) : new C3460e(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m15723O(false);
        if (this.f14954A) {
            if (this.f14973z == null) {
                this.f14973z = new ViewTreeObserverOnPreDrawListenerC3461f();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f14973z);
        }
        if (this.f14955B == null && AbstractC1883a0.m9022t(this)) {
            AbstractC1883a0.m8985a0(this);
        }
        this.f14969v = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m15723O(false);
        if (this.f14954A && this.f14973z != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f14973z);
        }
        View view = this.f14972y;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f14969v = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f14956C || this.f14957D == null) {
            return;
        }
        C1935y0 c1935y0 = this.f14955B;
        int iM9272m = c1935y0 != null ? c1935y0.m9272m() : 0;
        if (iM9272m > 0) {
            this.f14957D.setBounds(0, 0, getWidth(), iM9272m);
            this.f14957D.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m15723O(true);
        }
        boolean zM15720J = m15720J(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM15720J;
        }
        m15723O(true);
        return zM15720J;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        AbstractC3457b abstractC3457bM15794e;
        int iM9027w = AbstractC1883a0.m9027w(this);
        int size = this.f14961n.size();
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) this.f14961n.get(i12);
            if (view.getVisibility() != 8 && ((abstractC3457bM15794e = ((C3460e) view.getLayoutParams()).m15794e()) == null || !abstractC3457bM15794e.mo15772l(this, view, iM9027w))) {
                m15740G(view, iM9027w);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        AbstractC3457b abstractC3457bM15794e;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        View view;
        int i20;
        int i21;
        boolean zMo15773m;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.m15721K();
        coordinatorLayout.m15746l();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int iM9027w = AbstractC1883a0.m9027w(coordinatorLayout);
        boolean z8 = iM9027w == 1;
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        int mode2 = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i9);
        int i22 = paddingLeft + paddingRight;
        int i23 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z9 = coordinatorLayout.f14955B != null && AbstractC1883a0.m9022t(coordinatorLayout);
        int size3 = coordinatorLayout.f14961n.size();
        int i24 = 0;
        int iCombineMeasuredStates = 0;
        while (i24 < size3) {
            View view2 = (View) coordinatorLayout.f14961n.get(i24);
            int i25 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i15 = size3;
                i11 = i24;
                i16 = paddingLeft;
                i13 = iM9027w;
                suggestedMinimumWidth = i25;
                i20 = paddingRight;
            } else {
                C3460e c3460e = (C3460e) view2.getLayoutParams();
                int i26 = c3460e.f14980e;
                if (i26 < 0 || mode == 0) {
                    i10 = suggestedMinimumHeight;
                } else {
                    int iM15735u = coordinatorLayout.m15735u(i26);
                    int iM9242b = AbstractC1928v.m9242b(m15726R(c3460e.f14978c), iM9027w) & 7;
                    i10 = suggestedMinimumHeight;
                    if ((iM9242b != 3 || z8) && !(iM9242b == 5 && z8)) {
                        if ((iM9242b == 5 && !z8) || (iM9242b == 3 && z8)) {
                            iMax = Math.max(0, iM15735u - paddingLeft);
                        }
                        if (z9 || AbstractC1883a0.m9022t(view2)) {
                            iMakeMeasureSpec = i8;
                            iMakeMeasureSpec2 = i9;
                        } else {
                            int iM9270k = coordinatorLayout.f14955B.m9270k() + coordinatorLayout.f14955B.m9271l();
                            int iM9272m = coordinatorLayout.f14955B.m9272m() + coordinatorLayout.f14955B.m9269j();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iM9270k, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iM9272m, mode2);
                        }
                        abstractC3457bM15794e = c3460e.m15794e();
                        if (abstractC3457bM15794e != null) {
                            i15 = size3;
                            int i27 = iMakeMeasureSpec;
                            view = view2;
                            int i28 = i10;
                            i13 = iM9027w;
                            i14 = i28;
                            i16 = paddingLeft;
                            i17 = i25;
                            i20 = paddingRight;
                            i21 = iCombineMeasuredStates;
                            int i29 = iMakeMeasureSpec2;
                            zMo15773m = abstractC3457bM15794e.mo15773m(this, view, i27, i12, i29, 0);
                            i19 = i27;
                            i18 = i29;
                            if (zMo15773m) {
                                coordinatorLayout = this;
                            }
                            suggestedMinimumWidth = Math.max(i17, i22 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3460e).leftMargin + ((ViewGroup.MarginLayoutParams) c3460e).rightMargin);
                            int iMax2 = Math.max(i14, i23 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3460e).topMargin + ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(i21, view.getMeasuredState());
                            suggestedMinimumHeight = iMax2;
                        } else {
                            int i30 = i10;
                            i13 = iM9027w;
                            i14 = i30;
                            i15 = size3;
                            i16 = paddingLeft;
                            i17 = i25;
                            i18 = iMakeMeasureSpec2;
                            i19 = iMakeMeasureSpec;
                            view = view2;
                            i20 = paddingRight;
                            i21 = iCombineMeasuredStates;
                        }
                        View view3 = view;
                        coordinatorLayout = this;
                        coordinatorLayout.m15741H(view3, i19, i12, i18, 0);
                        view = view3;
                        suggestedMinimumWidth = Math.max(i17, i22 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3460e).leftMargin + ((ViewGroup.MarginLayoutParams) c3460e).rightMargin);
                        int iMax3 = Math.max(i14, i23 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3460e).topMargin + ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i21, view.getMeasuredState());
                        suggestedMinimumHeight = iMax3;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iM15735u);
                    }
                    int i31 = i24;
                    i12 = iMax;
                    i11 = i31;
                    if (z9) {
                        iMakeMeasureSpec = i8;
                        iMakeMeasureSpec2 = i9;
                    } else {
                        iMakeMeasureSpec = i8;
                        iMakeMeasureSpec2 = i9;
                    }
                    abstractC3457bM15794e = c3460e.m15794e();
                    if (abstractC3457bM15794e != null) {
                        i15 = size3;
                        int i210 = iMakeMeasureSpec;
                        view = view2;
                        int i211 = i10;
                        i13 = iM9027w;
                        i14 = i211;
                        i16 = paddingLeft;
                        i17 = i25;
                        i20 = paddingRight;
                        i21 = iCombineMeasuredStates;
                        int i212 = iMakeMeasureSpec2;
                        zMo15773m = abstractC3457bM15794e.mo15773m(this, view, i210, i12, i212, 0);
                        i19 = i210;
                        i18 = i212;
                        if (zMo15773m) {
                            coordinatorLayout = this;
                        }
                        suggestedMinimumWidth = Math.max(i17, i22 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3460e).leftMargin + ((ViewGroup.MarginLayoutParams) c3460e).rightMargin);
                        int iMax4 = Math.max(i14, i23 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3460e).topMargin + ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i21, view.getMeasuredState());
                        suggestedMinimumHeight = iMax4;
                    } else {
                        int i32 = i10;
                        i13 = iM9027w;
                        i14 = i32;
                        i15 = size3;
                        i16 = paddingLeft;
                        i17 = i25;
                        i18 = iMakeMeasureSpec2;
                        i19 = iMakeMeasureSpec;
                        view = view2;
                        i20 = paddingRight;
                        i21 = iCombineMeasuredStates;
                    }
                    View view4 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.m15741H(view4, i19, i12, i18, 0);
                    view = view4;
                    suggestedMinimumWidth = Math.max(i17, i22 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3460e).leftMargin + ((ViewGroup.MarginLayoutParams) c3460e).rightMargin);
                    int iMax5 = Math.max(i14, i23 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3460e).topMargin + ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i21, view.getMeasuredState());
                    suggestedMinimumHeight = iMax5;
                }
                i11 = i24;
                i12 = 0;
                if (z9) {
                    iMakeMeasureSpec = i8;
                    iMakeMeasureSpec2 = i9;
                } else {
                    iMakeMeasureSpec = i8;
                    iMakeMeasureSpec2 = i9;
                }
                abstractC3457bM15794e = c3460e.m15794e();
                if (abstractC3457bM15794e != null) {
                    i15 = size3;
                    int i213 = iMakeMeasureSpec;
                    view = view2;
                    int i214 = i10;
                    i13 = iM9027w;
                    i14 = i214;
                    i16 = paddingLeft;
                    i17 = i25;
                    i20 = paddingRight;
                    i21 = iCombineMeasuredStates;
                    int i215 = iMakeMeasureSpec2;
                    zMo15773m = abstractC3457bM15794e.mo15773m(this, view, i213, i12, i215, 0);
                    i19 = i213;
                    i18 = i215;
                    if (zMo15773m) {
                        coordinatorLayout = this;
                    }
                    suggestedMinimumWidth = Math.max(i17, i22 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3460e).leftMargin + ((ViewGroup.MarginLayoutParams) c3460e).rightMargin);
                    int iMax6 = Math.max(i14, i23 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3460e).topMargin + ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i21, view.getMeasuredState());
                    suggestedMinimumHeight = iMax6;
                } else {
                    int i33 = i10;
                    i13 = iM9027w;
                    i14 = i33;
                    i15 = size3;
                    i16 = paddingLeft;
                    i17 = i25;
                    i18 = iMakeMeasureSpec2;
                    i19 = iMakeMeasureSpec;
                    view = view2;
                    i20 = paddingRight;
                    i21 = iCombineMeasuredStates;
                }
                View view5 = view;
                coordinatorLayout = this;
                coordinatorLayout.m15741H(view5, i19, i12, i18, 0);
                view = view5;
                suggestedMinimumWidth = Math.max(i17, i22 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c3460e).leftMargin + ((ViewGroup.MarginLayoutParams) c3460e).rightMargin);
                int iMax7 = Math.max(i14, i23 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3460e).topMargin + ((ViewGroup.MarginLayoutParams) c3460e).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i21, view.getMeasuredState());
                suggestedMinimumHeight = iMax7;
            }
            i24 = i11 + 1;
            paddingLeft = i16;
            paddingRight = i20;
            iM9027w = i13;
            size3 = i15;
        }
        int i34 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i8, (-16777216) & i34), View.resolveSizeAndState(suggestedMinimumHeight, i9, i34 << 16));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f9, float f10, boolean z8) {
        AbstractC3457b abstractC3457bM15794e;
        View view2;
        float f11;
        float f12;
        boolean z9;
        int childCount = getChildCount();
        int i8 = 0;
        boolean zM15774n = false;
        while (i8 < childCount) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f11 = f9;
                f12 = f10;
                z9 = z8;
            } else {
                C3460e c3460e = (C3460e) childAt.getLayoutParams();
                if (c3460e.m15798i(0) && (abstractC3457bM15794e = c3460e.m15794e()) != null) {
                    view2 = view;
                    f11 = f9;
                    f12 = f10;
                    z9 = z8;
                    zM15774n |= abstractC3457bM15794e.m15774n(this, childAt, view2, f11, f12, z9);
                } else {
                    view2 = view;
                    f11 = f9;
                    f12 = f10;
                    z9 = z8;
                }
            }
            i8++;
            view = view2;
            f9 = f11;
            f10 = f12;
            z8 = z9;
        }
        if (zM15774n) {
            m15739F(1);
        }
        return zM15774n;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f9, float f10) {
        AbstractC3457b abstractC3457bM15794e;
        View view2;
        float f11;
        float f12;
        int childCount = getChildCount();
        int i8 = 0;
        boolean zMo15775o = false;
        while (i8 < childCount) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f11 = f9;
                f12 = f10;
            } else {
                C3460e c3460e = (C3460e) childAt.getLayoutParams();
                if (c3460e.m15798i(0) && (abstractC3457bM15794e = c3460e.m15794e()) != null) {
                    view2 = view;
                    f11 = f9;
                    f12 = f10;
                    zMo15775o |= abstractC3457bM15794e.mo15775o(this, childAt, view2, f11, f12);
                } else {
                    view2 = view;
                    f11 = f9;
                    f12 = f10;
                }
            }
            i8++;
            view = view2;
            f9 = f11;
            f10 = f12;
        }
        return zMo15775o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i8, int i9, int[] iArr) {
        mo8885g(view, i8, i9, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i8, int i9, int i10, int i11) {
        mo8881c(view, i8, i9, i10, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i8) {
        mo8883e(view, view2, i8, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C3462g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3462g c3462g = (C3462g) parcelable;
        super.onRestoreInstanceState(c3462g.m12162a());
        SparseArray sparseArray = c3462g.f14995p;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            int id = childAt.getId();
            AbstractC3457b abstractC3457bM15794e = m15755w(childAt).m15794e();
            if (id != -1 && abstractC3457bM15794e != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                abstractC3457bM15794e.mo15784x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableMo15785y;
        C3462g c3462g = new C3462g(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            int id = childAt.getId();
            AbstractC3457b abstractC3457bM15794e = ((C3460e) childAt.getLayoutParams()).m15794e();
            if (id != -1 && abstractC3457bM15794e != null && (parcelableMo15785y = abstractC3457bM15794e.mo15785y(this, childAt)) != null) {
                sparseArray.append(id, parcelableMo15785y);
            }
        }
        c3462g.f14995p = sparseArray;
        return c3462g;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i8) {
        return mo8882d(view, view2, i8, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo8884f(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
      0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM15720J;
        boolean zMo15760D;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f14971x == null) {
            zM15720J = m15720J(motionEvent, 1);
            if (!zM15720J) {
                zMo15760D = false;
            }
            motionEventObtain = null;
            if (this.f14971x == null) {
                zMo15760D |= super.onTouchEvent(motionEvent);
            } else if (zM15720J) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zMo15760D;
            }
            m15723O(false);
            return zMo15760D;
        }
        zM15720J = false;
        AbstractC3457b abstractC3457bM15794e = ((C3460e) this.f14971x.getLayoutParams()).m15794e();
        if (abstractC3457bM15794e != null) {
            zMo15760D = abstractC3457bM15794e.mo15760D(this, this.f14971x, motionEvent);
        } else {
            zMo15760D = false;
        }
        motionEventObtain = null;
        if (this.f14971x == null) {
            zMo15760D |= super.onTouchEvent(motionEvent);
        } else if (zM15720J) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        m15723O(false);
        return zMo15760D;
    }

    /* JADX INFO: renamed from: p */
    void m15750p(View view, boolean z8, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z8) {
            m15752r(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: q */
    public List m15751q(View view) {
        List listM15818g = this.f14962o.m15818g(view);
        this.f14964q.clear();
        if (listM15818g != null) {
            this.f14964q.addAll(listM15818g);
        }
        return this.f14964q;
    }

    /* JADX INFO: renamed from: r */
    void m15752r(View view, Rect rect) {
        AbstractC3466c.m15821a(this, view, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z8) {
        AbstractC3457b abstractC3457bM15794e = ((C3460e) view.getLayoutParams()).m15794e();
        if (abstractC3457bM15794e == null || !abstractC3457bM15794e.mo15783w(this, view, rect, z8)) {
            return super.requestChildRectangleOnScreen(view, rect, z8);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z8) {
        super.requestDisallowInterceptTouchEvent(z8);
        if (!z8 || this.f14968u) {
            return;
        }
        m15723O(false);
        this.f14968u = true;
    }

    /* JADX INFO: renamed from: s */
    void m15753s(View view, int i8, Rect rect, Rect rect2) {
        C3460e c3460e = (C3460e) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m15734t(view, i8, rect, rect2, c3460e, measuredWidth, measuredHeight);
        m15732j(c3460e, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z8) {
        super.setFitsSystemWindows(z8);
        m15729V();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f14958E = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f14957D;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f14957D = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f14957D.setState(getDrawableState());
                }
                AbstractC0746a.m3521m(this.f14957D, AbstractC1883a0.m9027w(this));
                this.f14957D.setVisible(getVisibility() == 0, false);
                this.f14957D.setCallback(this);
            }
            AbstractC1883a0.m8978U(this);
        }
    }

    public void setStatusBarBackgroundColor(int i8) {
        setStatusBarBackground(new ColorDrawable(i8));
    }

    public void setStatusBarBackgroundResource(int i8) {
        setStatusBarBackground(i8 != 0 ? AbstractC0274b.m1182e(getContext(), i8) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        boolean z8 = i8 == 0;
        Drawable drawable = this.f14957D;
        if (drawable == null || drawable.isVisible() == z8) {
            return;
        }
        this.f14957D.setVisible(z8, false);
    }

    /* JADX INFO: renamed from: v */
    void m15754v(View view, Rect rect) {
        rect.set(((C3460e) view.getLayoutParams()).m15796g());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f14957D;
    }

    /* JADX INFO: renamed from: w */
    C3460e m15755w(View view) {
        C3460e c3460e = (C3460e) view.getLayoutParams();
        if (!c3460e.f14977b) {
            InterfaceC3458c interfaceC3458c = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                interfaceC3458c = (InterfaceC3458c) superclass.getAnnotation(InterfaceC3458c.class);
                if (interfaceC3458c != null) {
                    break;
                }
            }
            if (interfaceC3458c != null) {
                try {
                    c3460e.m15802n((AbstractC3457b) interfaceC3458c.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e9) {
                    Log.e("CoordinatorLayout", "Default behavior class " + interfaceC3458c.value().getName() + " could not be instantiated. Did you forget a default constructor?", e9);
                }
            }
            c3460e.f14977b = true;
        }
        return c3460e;
    }

    /* JADX INFO: renamed from: z */
    public boolean m15756z(View view, int i8, int i9) {
        Rect rectM15730a = m15730a();
        m15752r(view, rectM15730a);
        try {
            return rectM15730a.contains(i8, i9);
        } finally {
            m15722M(rectM15730a);
        }
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i8) {
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i8);
        this.f14961n = new ArrayList();
        this.f14962o = new C3465b();
        this.f14963p = new ArrayList();
        this.f14964q = new ArrayList();
        this.f14966s = new int[2];
        this.f14967t = new int[2];
        this.f14960G = new C1843G(this);
        TypedArray typedArrayObtainStyledAttributes = i8 == 0 ? context.obtainStyledAttributes(attributeSet, AbstractC0002c.f3b, 0, AbstractC0001b.f1a) : context.obtainStyledAttributes(attributeSet, AbstractC0002c.f3b, i8, 0);
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i8 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, AbstractC0002c.f3b, attributeSet, typedArrayObtainStyledAttributes, 0, AbstractC0001b.f1a);
        } else {
            context2 = context;
            coordinatorLayout = this;
            coordinatorLayout.saveAttributeDataForStyleable(context2, AbstractC0002c.f3b, attributeSet, typedArrayObtainStyledAttributes, i8, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC0002c.f4c, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f14970w = resources.getIntArray(resourceId);
            float f9 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f14970w.length;
            for (int i9 = 0; i9 < length; i9++) {
                int[] iArr = coordinatorLayout.f14970w;
                iArr[i9] = (int) (iArr[i9] * f9);
            }
        }
        coordinatorLayout.f14957D = typedArrayObtainStyledAttributes.getDrawable(AbstractC0002c.f5d);
        typedArrayObtainStyledAttributes.recycle();
        m15729V();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC3459d());
        if (AbstractC1883a0.m9024u(this) == 0) {
            AbstractC1883a0.m9005k0(this, 1);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static class C3462g extends AbstractC2569a {
        public static final Parcelable.Creator<C3462g> CREATOR = new a();

        /* JADX INFO: renamed from: p */
        SparseArray f14995p;

        /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3462g createFromParcel(Parcel parcel) {
                return new C3462g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3462g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C3462g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C3462g[] newArray(int i8) {
                return new C3462g[i8];
            }
        }

        public C3462g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i8 = parcel.readInt();
            int[] iArr = new int[i8];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f14995p = new SparseArray(i8);
            for (int i9 = 0; i9 < i8; i9++) {
                this.f14995p.append(iArr[i9], parcelableArray[i9]);
            }
        }

        @Override // p189V.AbstractC2569a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            SparseArray sparseArray = this.f14995p;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i9 = 0; i9 < size; i9++) {
                iArr[i9] = this.f14995p.keyAt(i9);
                parcelableArr[i9] = (Parcelable) this.f14995p.valueAt(i9);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i8);
        }

        public C3462g(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C3460e extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        AbstractC3457b f14976a;

        /* JADX INFO: renamed from: b */
        boolean f14977b;

        /* JADX INFO: renamed from: c */
        public int f14978c;

        /* JADX INFO: renamed from: d */
        public int f14979d;

        /* JADX INFO: renamed from: e */
        public int f14980e;

        /* JADX INFO: renamed from: f */
        int f14981f;

        /* JADX INFO: renamed from: g */
        public int f14982g;

        /* JADX INFO: renamed from: h */
        public int f14983h;

        /* JADX INFO: renamed from: i */
        int f14984i;

        /* JADX INFO: renamed from: j */
        int f14985j;

        /* JADX INFO: renamed from: k */
        View f14986k;

        /* JADX INFO: renamed from: l */
        View f14987l;

        /* JADX INFO: renamed from: m */
        private boolean f14988m;

        /* JADX INFO: renamed from: n */
        private boolean f14989n;

        /* JADX INFO: renamed from: o */
        private boolean f14990o;

        /* JADX INFO: renamed from: p */
        private boolean f14991p;

        /* JADX INFO: renamed from: q */
        final Rect f14992q;

        /* JADX INFO: renamed from: r */
        Object f14993r;

        public C3460e(int i8, int i9) {
            super(i8, i9);
            this.f14977b = false;
            this.f14978c = 0;
            this.f14979d = 0;
            this.f14980e = -1;
            this.f14981f = -1;
            this.f14982g = 0;
            this.f14983h = 0;
            this.f14992q = new Rect();
        }

        /* JADX INFO: renamed from: m */
        private void m15787m(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f14981f);
            this.f14986k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f14987l = null;
                    this.f14986k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f14981f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f14987l = null;
                this.f14986k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f14987l = null;
                    this.f14986k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f14987l = viewFindViewById;
        }

        /* JADX INFO: renamed from: r */
        private boolean m15788r(View view, int i8) {
            int iM9242b = AbstractC1928v.m9242b(((C3460e) view.getLayoutParams()).f14982g, i8);
            return iM9242b != 0 && (AbstractC1928v.m9242b(this.f14983h, i8) & iM9242b) == iM9242b;
        }

        /* JADX INFO: renamed from: s */
        private boolean m15789s(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f14986k.getId() != this.f14981f) {
                return false;
            }
            View view2 = this.f14986k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f14987l = null;
                    this.f14986k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f14987l = view2;
            return true;
        }

        /* JADX INFO: renamed from: a */
        boolean m15790a() {
            return this.f14986k == null && this.f14981f != -1;
        }

        /* JADX INFO: renamed from: b */
        boolean m15791b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f14987l || m15788r(view2, AbstractC1883a0.m9027w(coordinatorLayout))) {
                return true;
            }
            AbstractC3457b abstractC3457b = this.f14976a;
            return abstractC3457b != null && abstractC3457b.mo15765e(coordinatorLayout, view, view2);
        }

        /* JADX INFO: renamed from: c */
        boolean m15792c() {
            if (this.f14976a == null) {
                this.f14988m = false;
            }
            return this.f14988m;
        }

        /* JADX INFO: renamed from: d */
        View m15793d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f14981f == -1) {
                this.f14987l = null;
                this.f14986k = null;
                return null;
            }
            if (this.f14986k == null || !m15789s(view, coordinatorLayout)) {
                m15787m(view, coordinatorLayout);
            }
            return this.f14986k;
        }

        /* JADX INFO: renamed from: e */
        public AbstractC3457b m15794e() {
            return this.f14976a;
        }

        /* JADX INFO: renamed from: f */
        boolean m15795f() {
            return this.f14991p;
        }

        /* JADX INFO: renamed from: g */
        Rect m15796g() {
            return this.f14992q;
        }

        /* JADX INFO: renamed from: h */
        boolean m15797h(CoordinatorLayout coordinatorLayout, View view) {
            boolean z8 = this.f14988m;
            if (z8) {
                return true;
            }
            AbstractC3457b abstractC3457b = this.f14976a;
            boolean zM15761a = (abstractC3457b != null ? abstractC3457b.m15761a(coordinatorLayout, view) : false) | z8;
            this.f14988m = zM15761a;
            return zM15761a;
        }

        /* JADX INFO: renamed from: i */
        boolean m15798i(int i8) {
            if (i8 == 0) {
                return this.f14989n;
            }
            if (i8 != 1) {
                return false;
            }
            return this.f14990o;
        }

        /* JADX INFO: renamed from: j */
        void m15799j() {
            this.f14991p = false;
        }

        /* JADX INFO: renamed from: k */
        void m15800k(int i8) {
            m15805q(i8, false);
        }

        /* JADX INFO: renamed from: l */
        void m15801l() {
            this.f14988m = false;
        }

        /* JADX INFO: renamed from: n */
        public void m15802n(AbstractC3457b abstractC3457b) {
            AbstractC3457b abstractC3457b2 = this.f14976a;
            if (abstractC3457b2 != abstractC3457b) {
                if (abstractC3457b2 != null) {
                    abstractC3457b2.mo15770j();
                }
                this.f14976a = abstractC3457b;
                this.f14993r = null;
                this.f14977b = true;
                if (abstractC3457b != null) {
                    abstractC3457b.mo15767g(this);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        void m15803o(boolean z8) {
            this.f14991p = z8;
        }

        /* JADX INFO: renamed from: p */
        void m15804p(Rect rect) {
            this.f14992q.set(rect);
        }

        /* JADX INFO: renamed from: q */
        void m15805q(int i8, boolean z8) {
            if (i8 == 0) {
                this.f14989n = z8;
            } else {
                if (i8 != 1) {
                    return;
                }
                this.f14990o = z8;
            }
        }

        C3460e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f14977b = false;
            this.f14978c = 0;
            this.f14979d = 0;
            this.f14980e = -1;
            this.f14981f = -1;
            this.f14982g = 0;
            this.f14983h = 0;
            this.f14992q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0002c.f6e);
            this.f14978c = typedArrayObtainStyledAttributes.getInteger(AbstractC0002c.f7f, 0);
            this.f14981f = typedArrayObtainStyledAttributes.getResourceId(AbstractC0002c.f8g, -1);
            this.f14979d = typedArrayObtainStyledAttributes.getInteger(AbstractC0002c.f9h, 0);
            this.f14980e = typedArrayObtainStyledAttributes.getInteger(AbstractC0002c.f13l, -1);
            this.f14982g = typedArrayObtainStyledAttributes.getInt(AbstractC0002c.f12k, 0);
            this.f14983h = typedArrayObtainStyledAttributes.getInt(AbstractC0002c.f11j, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(AbstractC0002c.f10i);
            this.f14977b = zHasValue;
            if (zHasValue) {
                this.f14976a = CoordinatorLayout.m15719I(context, attributeSet, typedArrayObtainStyledAttributes.getString(AbstractC0002c.f10i));
            }
            typedArrayObtainStyledAttributes.recycle();
            AbstractC3457b abstractC3457b = this.f14976a;
            if (abstractC3457b != null) {
                abstractC3457b.mo15767g(this);
            }
        }

        public C3460e(C3460e c3460e) {
            super((ViewGroup.MarginLayoutParams) c3460e);
            this.f14977b = false;
            this.f14978c = 0;
            this.f14979d = 0;
            this.f14980e = -1;
            this.f14981f = -1;
            this.f14982g = 0;
            this.f14983h = 0;
            this.f14992q = new Rect();
        }

        public C3460e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f14977b = false;
            this.f14978c = 0;
            this.f14979d = 0;
            this.f14980e = -1;
            this.f14981f = -1;
            this.f14982g = 0;
            this.f14983h = 0;
            this.f14992q = new Rect();
        }

        public C3460e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f14977b = false;
            this.f14978c = 0;
            this.f14979d = 0;
            this.f14980e = -1;
            this.f14981f = -1;
            this.f14982g = 0;
            this.f14983h = 0;
            this.f14992q = new Rect();
        }
    }
}
