package com.google.android.material.sidesheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p023C4.C0263c;
import p032D4.AbstractC0342c;
import p059G4.C0718h;
import p059G4.C0723m;
import p081J.AbstractC1182a;
import p135P.AbstractC1883a0;
import p144Q.C2031y;
import p144Q.InterfaceC2006B;
import p189V.AbstractC2569a;
import p198W.C2651c;
import p395q4.AbstractC6958h;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC3457b {

    /* JADX INFO: renamed from: a */
    private AbstractC5490c f23769a;

    /* JADX INFO: renamed from: b */
    private float f23770b;

    /* JADX INFO: renamed from: c */
    private C0718h f23771c;

    /* JADX INFO: renamed from: d */
    private ColorStateList f23772d;

    /* JADX INFO: renamed from: e */
    private C0723m f23773e;

    /* JADX INFO: renamed from: f */
    private final C5487c f23774f;

    /* JADX INFO: renamed from: g */
    private float f23775g;

    /* JADX INFO: renamed from: h */
    private boolean f23776h;

    /* JADX INFO: renamed from: i */
    private int f23777i;

    /* JADX INFO: renamed from: j */
    private int f23778j;

    /* JADX INFO: renamed from: k */
    private C2651c f23779k;

    /* JADX INFO: renamed from: l */
    private boolean f23780l;

    /* JADX INFO: renamed from: m */
    private float f23781m;

    /* JADX INFO: renamed from: n */
    private int f23782n;

    /* JADX INFO: renamed from: o */
    private int f23783o;

    /* JADX INFO: renamed from: p */
    private int f23784p;

    /* JADX INFO: renamed from: q */
    private int f23785q;

    /* JADX INFO: renamed from: r */
    private WeakReference f23786r;

    /* JADX INFO: renamed from: s */
    private WeakReference f23787s;

    /* JADX INFO: renamed from: t */
    private int f23788t;

    /* JADX INFO: renamed from: u */
    private VelocityTracker f23789u;

    /* JADX INFO: renamed from: v */
    private C0263c f23790v;

    /* JADX INFO: renamed from: w */
    private int f23791w;

    /* JADX INFO: renamed from: x */
    private final Set f23792x;

    /* JADX INFO: renamed from: y */
    private final C2651c.d f23793y;

    /* JADX INFO: renamed from: z */
    private static final int f23768z = AbstractC6958h.f30226D;

    /* JADX INFO: renamed from: A */
    private static final int f23767A = AbstractC6959i.f30258f;

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5485a extends C2651c.d {
        C5485a() {
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: a */
        public int mo12527a(View view, int i8, int i9) {
            return AbstractC1182a.m5229b(i8, SideSheetBehavior.this.f23769a.mo27319f(), SideSheetBehavior.this.f23769a.mo27318e());
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: b */
        public int mo12528b(View view, int i8, int i9) {
            return view.getTop();
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: d */
        public int mo12530d(View view) {
            return SideSheetBehavior.this.f23782n + SideSheetBehavior.this.m27299d0();
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: j */
        public void mo12536j(int i8) {
            if (i8 == 1 && SideSheetBehavior.this.f23776h) {
                SideSheetBehavior.this.m27308z0(1);
            }
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: k */
        public void mo12537k(View view, int i8, int i9, int i10, int i11) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewM27295Z = SideSheetBehavior.this.m27295Z();
            if (viewM27295Z != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM27295Z.getLayoutParams()) != null) {
                SideSheetBehavior.this.f23769a.mo27327n(marginLayoutParams, view.getLeft(), view.getRight());
                viewM27295Z.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.m27276V(view, i8);
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: l */
        public void mo12538l(View view, float f9, float f10) {
            int iM27272R = SideSheetBehavior.this.m27272R(view, f9, f10);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.m27256E0(view, iM27272R, sideSheetBehavior.m27293D0());
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: m */
        public boolean mo12539m(View view, int i8) {
            return (SideSheetBehavior.this.f23777i == 1 || SideSheetBehavior.this.f23786r == null || SideSheetBehavior.this.f23786r.get() != view) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5487c {

        /* JADX INFO: renamed from: a */
        private int f23796a;

        /* JADX INFO: renamed from: b */
        private boolean f23797b;

        /* JADX INFO: renamed from: c */
        private final Runnable f23798c = new Runnable() { // from class: com.google.android.material.sidesheet.e
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.C5487c.m27312a(this.f23802n);
            }
        };

        C5487c() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m27312a(C5487c c5487c) {
            c5487c.f23797b = false;
            if (SideSheetBehavior.this.f23779k != null && SideSheetBehavior.this.f23779k.m12521l(true)) {
                c5487c.m27313b(c5487c.f23796a);
            } else if (SideSheetBehavior.this.f23777i == 2) {
                SideSheetBehavior.this.m27308z0(c5487c.f23796a);
            }
        }

        /* JADX INFO: renamed from: b */
        void m27313b(int i8) {
            if (SideSheetBehavior.this.f23786r == null || SideSheetBehavior.this.f23786r.get() == null) {
                return;
            }
            this.f23796a = i8;
            if (this.f23797b) {
                return;
            }
            ((View) SideSheetBehavior.this.f23786r.get()).postOnAnimation(this.f23798c);
            this.f23797b = true;
        }
    }

    public SideSheetBehavior() {
        this.f23774f = new C5487c();
        this.f23776h = true;
        this.f23777i = 5;
        this.f23778j = 5;
        this.f23781m = 0.1f;
        this.f23788t = -1;
        this.f23792x = new LinkedHashSet();
        this.f23793y = new C5485a();
    }

    /* JADX INFO: renamed from: A0 */
    private boolean m27253A0() {
        if (this.f23779k != null) {
            return this.f23776h || this.f23777i == 1;
        }
        return false;
    }

    /* JADX INFO: renamed from: C0 */
    private boolean m27254C0(View view) {
        return (view.isShown() || AbstractC1883a0.m9008m(view) != null) && this.f23776h;
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ boolean m27255E(SideSheetBehavior sideSheetBehavior, int i8, View view, InterfaceC2006B.a aVar) {
        sideSheetBehavior.m27307y0(i8);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public void m27256E0(View view, int i8, boolean z8) {
        if (!m27285p0(view, i8, z8)) {
            m27308z0(i8);
        } else {
            m27308z0(2);
            this.f23774f.m27313b(i8);
        }
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m27257F(SideSheetBehavior sideSheetBehavior, int i8) {
        WeakReference weakReference = sideSheetBehavior.f23786r;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            sideSheetBehavior.m27256E0(view, i8, false);
        }
    }

    /* JADX INFO: renamed from: F0 */
    private void m27258F0() {
        View view;
        WeakReference weakReference = this.f23786r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC1883a0.m8981X(view, 262144);
        AbstractC1883a0.m8981X(view, 1048576);
        if (this.f23777i != 5) {
            m27287r0(view, C2031y.a.f8577y, 5);
        }
        if (this.f23777i != 3) {
            m27287r0(view, C2031y.a.f8575w, 3);
        }
    }

    /* JADX INFO: renamed from: G0 */
    private void m27260G0(C0723m c0723m) {
        C0718h c0718h = this.f23771c;
        if (c0718h != null) {
            c0718h.setShapeAppearanceModel(c0723m);
        }
    }

    /* JADX INFO: renamed from: H0 */
    private void m27262H0(View view) {
        int i8 = this.f23777i == 5 ? 4 : 0;
        if (view.getVisibility() != i8) {
            view.setVisibility(i8);
        }
    }

    /* JADX INFO: renamed from: P */
    private int m27270P(int i8, View view) {
        int i9 = this.f23777i;
        if (i9 == 1 || i9 == 2) {
            return i8 - this.f23769a.mo27320g(view);
        }
        if (i9 == 3) {
            return 0;
        }
        if (i9 == 5) {
            return this.f23769a.mo27317d();
        }
        throw new IllegalStateException("Unexpected value: " + this.f23777i);
    }

    /* JADX INFO: renamed from: Q */
    private float m27271Q(float f9, float f10) {
        return Math.abs(f9 - f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public int m27272R(View view, float f9, float f10) {
        if (m27283n0(f9)) {
            return 3;
        }
        if (m27292B0(view, f9)) {
            return (this.f23769a.mo27325l(f9, f10) || this.f23769a.mo27324k(view)) ? 5 : 3;
        }
        if (f9 != 0.0f && AbstractC5491d.m27328a(f9, f10)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - m27296a0()) < Math.abs(left - this.f23769a.mo27317d()) ? 3 : 5;
    }

    /* JADX INFO: renamed from: S */
    private void m27273S() {
        WeakReference weakReference = this.f23787s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f23787s = null;
    }

    /* JADX INFO: renamed from: T */
    private InterfaceC2006B m27274T(final int i8) {
        return new InterfaceC2006B() { // from class: H4.a
            @Override // p144Q.InterfaceC2006B
            /* JADX INFO: renamed from: a */
            public final boolean mo4166a(View view, InterfaceC2006B.a aVar) {
                return SideSheetBehavior.m27255E(this.f3791a, i8, view, aVar);
            }
        };
    }

    /* JADX INFO: renamed from: U */
    private void m27275U(Context context) {
        if (this.f23773e == null) {
            return;
        }
        C0718h c0718h = new C0718h(this.f23773e);
        this.f23771c = c0718h;
        c0718h.m3234R(context);
        ColorStateList colorStateList = this.f23772d;
        if (colorStateList != null) {
            this.f23771c.m3241d0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f23771c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m27276V(View view, int i8) {
        if (this.f23792x.isEmpty()) {
            return;
        }
        this.f23769a.mo27315b(i8);
        Iterator it = this.f23792x.iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: W */
    private void m27277W(View view) {
        if (AbstractC1883a0.m9008m(view) == null) {
            AbstractC1883a0.m8995f0(view, view.getResources().getString(f23768z));
        }
    }

    /* JADX INFO: renamed from: X */
    private int m27278X(int i8, int i9, int i10, int i11) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, i9, i11);
        if (i10 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i10), 1073741824);
        }
        if (size != 0) {
            i10 = Math.min(size, i10);
        }
        return View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: j0 */
    private CoordinatorLayout.C3460e m27279j0() {
        View view;
        WeakReference weakReference = this.f23786r;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.C3460e)) {
            return null;
        }
        return (CoordinatorLayout.C3460e) view.getLayoutParams();
    }

    /* JADX INFO: renamed from: k0 */
    private boolean m27280k0() {
        CoordinatorLayout.C3460e c3460eM27279j0 = m27279j0();
        return c3460eM27279j0 != null && ((ViewGroup.MarginLayoutParams) c3460eM27279j0).leftMargin > 0;
    }

    /* JADX INFO: renamed from: l0 */
    private boolean m27281l0() {
        CoordinatorLayout.C3460e c3460eM27279j0 = m27279j0();
        return c3460eM27279j0 != null && ((ViewGroup.MarginLayoutParams) c3460eM27279j0).rightMargin > 0;
    }

    /* JADX INFO: renamed from: m0 */
    private boolean m27282m0(MotionEvent motionEvent) {
        return m27253A0() && m27271Q((float) this.f23791w, motionEvent.getX()) > ((float) this.f23779k.m12523v());
    }

    /* JADX INFO: renamed from: n0 */
    private boolean m27283n0(float f9) {
        return this.f23769a.mo27323j(f9);
    }

    /* JADX INFO: renamed from: o0 */
    private boolean m27284o0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: p0 */
    private boolean m27285p0(View view, int i8, boolean z8) {
        int iM27300e0 = m27300e0(i8);
        C2651c c2651cM27304i0 = m27304i0();
        if (c2651cM27304i0 == null) {
            return false;
        }
        if (z8) {
            return c2651cM27304i0.m12515H(iM27300e0, view.getTop());
        }
        return c2651cM27304i0.m12517J(view, iM27300e0, view.getTop());
    }

    /* JADX INFO: renamed from: q0 */
    private void m27286q0(CoordinatorLayout coordinatorLayout) {
        int i8;
        View viewFindViewById;
        if (this.f23787s != null || (i8 = this.f23788t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i8)) == null) {
            return;
        }
        this.f23787s = new WeakReference(viewFindViewById);
    }

    /* JADX INFO: renamed from: r0 */
    private void m27287r0(View view, C2031y.a aVar, int i8) {
        AbstractC1883a0.m8983Z(view, aVar, null, m27274T(i8));
    }

    /* JADX INFO: renamed from: s0 */
    private void m27288s0() {
        VelocityTracker velocityTracker = this.f23789u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f23789u = null;
        }
    }

    /* JADX INFO: renamed from: t0 */
    private void m27289t0(View view, Runnable runnable) {
        if (m27284o0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m27290w0(int i8) {
        AbstractC5490c abstractC5490c = this.f23769a;
        if (abstractC5490c == null || abstractC5490c.mo27322i() != i8) {
            if (i8 == 0) {
                this.f23769a = new C5489b(this);
                if (this.f23773e == null || m27281l0()) {
                    return;
                }
                C0723m.b bVarM3293E = this.f23773e.m3293E();
                bVarM3293E.m3324G(0.0f).m3337y(0.0f);
                m27260G0(bVarM3293E.m3326m());
                return;
            }
            if (i8 == 1) {
                this.f23769a = new C5488a(this);
                if (this.f23773e == null || m27280k0()) {
                    return;
                }
                C0723m.b bVarM3293E2 = this.f23773e.m3293E();
                bVarM3293E2.m3320C(0.0f).m3333u(0.0f);
                m27260G0(bVarM3293E2.m3326m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i8 + ". Must be 0 or 1.");
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m27291x0(View view, int i8) {
        m27290w0(Gravity.getAbsoluteGravity(((CoordinatorLayout.C3460e) view.getLayoutParams()).f14978c, i8) == 3 ? 1 : 0);
    }

    /* JADX INFO: renamed from: B0 */
    boolean m27292B0(View view, float f9) {
        return this.f23769a.mo27326m(view, f9);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: D */
    public boolean mo15760D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f23777i == 1 && actionMasked == 0) {
            return true;
        }
        if (m27253A0()) {
            this.f23779k.m12513A(motionEvent);
        }
        if (actionMasked == 0) {
            m27288s0();
        }
        if (this.f23789u == null) {
            this.f23789u = VelocityTracker.obtain();
        }
        this.f23789u.addMovement(motionEvent);
        if (m27253A0() && actionMasked == 2 && !this.f23780l && m27282m0(motionEvent)) {
            this.f23779k.m12520c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f23780l;
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m27293D0() {
        return true;
    }

    /* JADX INFO: renamed from: Y */
    int m27294Y() {
        return this.f23782n;
    }

    /* JADX INFO: renamed from: Z */
    public View m27295Z() {
        WeakReference weakReference = this.f23787s;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public int m27296a0() {
        return this.f23769a.mo27316c();
    }

    /* JADX INFO: renamed from: b0 */
    public float m27297b0() {
        return this.f23781m;
    }

    /* JADX INFO: renamed from: c0 */
    float m27298c0() {
        return 0.5f;
    }

    /* JADX INFO: renamed from: d0 */
    int m27299d0() {
        return this.f23785q;
    }

    /* JADX INFO: renamed from: e0 */
    int m27300e0(int i8) {
        if (i8 == 3) {
            return m27296a0();
        }
        if (i8 == 5) {
            return this.f23769a.mo27317d();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i8);
    }

    /* JADX INFO: renamed from: f0 */
    int m27301f0() {
        return this.f23784p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: g */
    public void mo15767g(CoordinatorLayout.C3460e c3460e) {
        super.mo15767g(c3460e);
        this.f23786r = null;
        this.f23779k = null;
        this.f23790v = null;
    }

    /* JADX INFO: renamed from: g0 */
    int m27302g0() {
        return this.f23783o;
    }

    /* JADX INFO: renamed from: h0 */
    int m27303h0() {
        return 500;
    }

    /* JADX INFO: renamed from: i0 */
    C2651c m27304i0() {
        return this.f23779k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: j */
    public void mo15770j() {
        super.mo15770j();
        this.f23786r = null;
        this.f23779k = null;
        this.f23790v = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: k */
    public boolean mo15771k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C2651c c2651c;
        if (!m27254C0(view)) {
            this.f23780l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m27288s0();
        }
        if (this.f23789u == null) {
            this.f23789u = VelocityTracker.obtain();
        }
        this.f23789u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f23791w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f23780l) {
            this.f23780l = false;
            return false;
        }
        return (this.f23780l || (c2651c = this.f23779k) == null || !c2651c.m12516I(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: l */
    public boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f23786r == null) {
            this.f23786r = new WeakReference(view);
            this.f23790v = new C0263c(view);
            C0718h c0718h = this.f23771c;
            if (c0718h != null) {
                view.setBackground(c0718h);
                C0718h c0718h2 = this.f23771c;
                float elevation = this.f23775g;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                c0718h2.m3240c0(elevation);
            } else {
                ColorStateList colorStateList = this.f23772d;
                if (colorStateList != null) {
                    AbstractC1883a0.m8999h0(view, colorStateList);
                }
            }
            m27262H0(view);
            m27258F0();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            m27277W(view);
        }
        m27291x0(view, i8);
        if (this.f23779k == null) {
            this.f23779k = C2651c.m12505n(coordinatorLayout, this.f23793y);
        }
        int iMo27320g = this.f23769a.mo27320g(view);
        coordinatorLayout.m15740G(view, i8);
        this.f23783o = coordinatorLayout.getWidth();
        this.f23784p = this.f23769a.mo27321h(coordinatorLayout);
        this.f23782n = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f23785q = marginLayoutParams != null ? this.f23769a.mo27314a(marginLayoutParams) : 0;
        AbstractC1883a0.m8972O(view, m27270P(iMo27320g, view));
        m27286q0(coordinatorLayout);
        Iterator it = this.f23792x.iterator();
        while (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: m */
    public boolean mo15773m(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m27278X(i8, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, -1, marginLayoutParams.width), m27278X(i10, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, -1, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: u0 */
    public void m27305u0(int i8) {
        this.f23788t = i8;
        m27273S();
        WeakReference weakReference = this.f23786r;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i8 == -1 || !view.isLaidOut()) {
                return;
            }
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public void m27306v0(boolean z8) {
        this.f23776h = z8;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: x */
    public void mo15784x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        C5486b c5486b = (C5486b) parcelable;
        if (c5486b.m12162a() != null) {
            super.mo15784x(coordinatorLayout, view, c5486b.m12162a());
        }
        int i8 = c5486b.f23795p;
        if (i8 == 1 || i8 == 2) {
            i8 = 5;
        }
        this.f23777i = i8;
        this.f23778j = i8;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: y */
    public Parcelable mo15785y(CoordinatorLayout coordinatorLayout, View view) {
        return new C5486b(super.mo15785y(coordinatorLayout, view), this);
    }

    /* JADX INFO: renamed from: y0 */
    public void m27307y0(final int i8) {
        if (i8 == 1 || i8 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i8 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference weakReference = this.f23786r;
        if (weakReference == null || weakReference.get() == null) {
            m27308z0(i8);
        } else {
            m27289t0((View) this.f23786r.get(), new Runnable() { // from class: H4.b
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.m27257F(this.f3793n, i8);
                }
            });
        }
    }

    /* JADX INFO: renamed from: z0 */
    void m27308z0(int i8) {
        View view;
        if (this.f23777i == i8) {
            return;
        }
        this.f23777i = i8;
        if (i8 == 3 || i8 == 5) {
            this.f23778j = i8;
        }
        WeakReference weakReference = this.f23786r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        m27262H0(view);
        Iterator it = this.f23792x.iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
        m27258F0();
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static class C5486b extends AbstractC2569a {
        public static final Parcelable.Creator<C5486b> CREATOR = new a();

        /* JADX INFO: renamed from: p */
        final int f23795p;

        /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5486b createFromParcel(Parcel parcel) {
                return new C5486b(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C5486b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5486b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C5486b[] newArray(int i8) {
                return new C5486b[i8];
            }
        }

        public C5486b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f23795p = parcel.readInt();
        }

        @Override // p189V.AbstractC2569a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f23795p);
        }

        public C5486b(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f23795p = sideSheetBehavior.f23777i;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23774f = new C5487c();
        this.f23776h = true;
        this.f23777i = 5;
        this.f23778j = 5;
        this.f23781m = 0.1f;
        this.f23788t = -1;
        this.f23792x = new LinkedHashSet();
        this.f23793y = new C5485a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30334J3);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6960j.f30347L3)) {
            this.f23772d = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6960j.f30347L3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6960j.f30365O3)) {
            this.f23773e = C0723m.m3282j(context, attributeSet, 0, f23767A).m3326m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6960j.f30359N3)) {
            m27305u0(typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30359N3, -1));
        }
        m27275U(context);
        this.f23775g = typedArrayObtainStyledAttributes.getDimension(AbstractC6960j.f30341K3, -1.0f);
        m27306v0(typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30353M3, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f23770b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
