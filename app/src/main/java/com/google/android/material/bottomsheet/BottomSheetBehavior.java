package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.internal.AbstractC5483n;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import p023C4.C0262b;
import p032D4.AbstractC0342c;
import p054G.C0578d;
import p059G4.C0718h;
import p059G4.C0723m;
import p081J.AbstractC1182a;
import p135P.AbstractC1883a0;
import p135P.C1935y0;
import p144Q.C2031y;
import p144Q.InterfaceC2006B;
import p189V.AbstractC2569a;
import p198W.C2651c;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6958h;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC3457b {

    /* JADX INFO: renamed from: r0 */
    private static final int f23044r0 = AbstractC6959i.f30254b;

    /* JADX INFO: renamed from: A */
    private C0723m f23045A;

    /* JADX INFO: renamed from: B */
    private boolean f23046B;

    /* JADX INFO: renamed from: C */
    private final C5390g f23047C;

    /* JADX INFO: renamed from: D */
    private ValueAnimator f23048D;

    /* JADX INFO: renamed from: E */
    int f23049E;

    /* JADX INFO: renamed from: F */
    int f23050F;

    /* JADX INFO: renamed from: G */
    int f23051G;

    /* JADX INFO: renamed from: H */
    float f23052H;

    /* JADX INFO: renamed from: I */
    int f23053I;

    /* JADX INFO: renamed from: J */
    float f23054J;

    /* JADX INFO: renamed from: K */
    boolean f23055K;

    /* JADX INFO: renamed from: L */
    private boolean f23056L;

    /* JADX INFO: renamed from: M */
    private boolean f23057M;

    /* JADX INFO: renamed from: N */
    private boolean f23058N;

    /* JADX INFO: renamed from: O */
    private boolean f23059O;

    /* JADX INFO: renamed from: P */
    private boolean f23060P;

    /* JADX INFO: renamed from: Q */
    int f23061Q;

    /* JADX INFO: renamed from: R */
    int f23062R;

    /* JADX INFO: renamed from: S */
    C2651c f23063S;

    /* JADX INFO: renamed from: T */
    private boolean f23064T;

    /* JADX INFO: renamed from: U */
    private int f23065U;

    /* JADX INFO: renamed from: V */
    private boolean f23066V;

    /* JADX INFO: renamed from: W */
    private float f23067W;

    /* JADX INFO: renamed from: X */
    private int f23068X;

    /* JADX INFO: renamed from: Y */
    int f23069Y;

    /* JADX INFO: renamed from: Z */
    int f23070Z;

    /* JADX INFO: renamed from: a */
    private int f23071a;

    /* JADX INFO: renamed from: a0 */
    WeakReference f23072a0;

    /* JADX INFO: renamed from: b */
    private boolean f23073b;

    /* JADX INFO: renamed from: b0 */
    WeakReference f23074b0;

    /* JADX INFO: renamed from: c */
    private boolean f23075c;

    /* JADX INFO: renamed from: c0 */
    WeakReference f23076c0;

    /* JADX INFO: renamed from: d */
    private float f23077d;

    /* JADX INFO: renamed from: d0 */
    final List f23078d0;

    /* JADX INFO: renamed from: e */
    private int f23079e;

    /* JADX INFO: renamed from: e0 */
    private final ArrayList f23080e0;

    /* JADX INFO: renamed from: f */
    private boolean f23081f;

    /* JADX INFO: renamed from: f0 */
    private VelocityTracker f23082f0;

    /* JADX INFO: renamed from: g */
    private int f23083g;

    /* JADX INFO: renamed from: g0 */
    C0262b f23084g0;

    /* JADX INFO: renamed from: h */
    private boolean f23085h;

    /* JADX INFO: renamed from: h0 */
    int f23086h0;

    /* JADX INFO: renamed from: i */
    private int f23087i;

    /* JADX INFO: renamed from: i0 */
    private int f23088i0;

    /* JADX INFO: renamed from: j */
    private int f23089j;

    /* JADX INFO: renamed from: j0 */
    private WeakReference f23090j0;

    /* JADX INFO: renamed from: k */
    private C0718h f23091k;

    /* JADX INFO: renamed from: k0 */
    boolean f23092k0;

    /* JADX INFO: renamed from: l */
    private ColorStateList f23093l;

    /* JADX INFO: renamed from: l0 */
    private Map f23094l0;

    /* JADX INFO: renamed from: m */
    private int f23095m;

    /* JADX INFO: renamed from: m0 */
    final SparseIntArray f23096m0;

    /* JADX INFO: renamed from: n */
    private int f23097n;

    /* JADX INFO: renamed from: n0 */
    final SparseIntArray f23098n0;

    /* JADX INFO: renamed from: o */
    private int f23099o;

    /* JADX INFO: renamed from: o0 */
    final SparseIntArray f23100o0;

    /* JADX INFO: renamed from: p */
    private boolean f23101p;

    /* JADX INFO: renamed from: p0 */
    private final Rect f23102p0;

    /* JADX INFO: renamed from: q */
    private boolean f23103q;

    /* JADX INFO: renamed from: q0 */
    private final C2651c.d f23104q0;

    /* JADX INFO: renamed from: r */
    private boolean f23105r;

    /* JADX INFO: renamed from: s */
    private boolean f23106s;

    /* JADX INFO: renamed from: t */
    private boolean f23107t;

    /* JADX INFO: renamed from: u */
    private boolean f23108u;

    /* JADX INFO: renamed from: v */
    private boolean f23109v;

    /* JADX INFO: renamed from: w */
    private boolean f23110w;

    /* JADX INFO: renamed from: x */
    private int f23111x;

    /* JADX INFO: renamed from: y */
    private int f23112y;

    /* JADX INFO: renamed from: z */
    private boolean f23113z;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC5384a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ View f23114n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ int f23115o;

        RunnableC5384a(View view, int i8) {
            this.f23114n = view;
            this.f23115o = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m26314h1(this.f23114n, this.f23115o, false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5385b implements ValueAnimator.AnimatorUpdateListener {
        C5385b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f23091k != null) {
                BottomSheetBehavior.this.f23091k.m3242e0(fFloatValue);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5386c implements AbstractC5483n.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f23118a;

        C5386c(boolean z8) {
            this.f23118a = z8;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.AbstractC5483n.c
        /* JADX INFO: renamed from: a */
        public C1935y0 mo26361a(View view, C1935y0 c1935y0, AbstractC5483n.d dVar) {
            boolean z8;
            C0578d c0578dM9266g = c1935y0.m9266g(C1935y0.s.m9340e());
            C0578d c0578dM9266g2 = c1935y0.m9266g(C1935y0.s.m9338c());
            BottomSheetBehavior.this.f23112y = c0578dM9266g.f2447b;
            boolean zM27247g = AbstractC5483n.m27247g(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f23103q) {
                BottomSheetBehavior.this.f23111x = c1935y0.m9269j();
                paddingBottom = dVar.f23765d + BottomSheetBehavior.this.f23111x;
            }
            if (BottomSheetBehavior.this.f23105r) {
                paddingLeft = (zM27247g ? dVar.f23764c : dVar.f23762a) + c0578dM9266g.f2446a;
            }
            if (BottomSheetBehavior.this.f23106s) {
                paddingRight = (zM27247g ? dVar.f23762a : dVar.f23764c) + c0578dM9266g.f2448c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z9 = true;
            if (BottomSheetBehavior.this.f23108u) {
                int i8 = marginLayoutParams.leftMargin;
                int i9 = c0578dM9266g.f2446a;
                if (i8 != i9) {
                    marginLayoutParams.leftMargin = i9;
                    z8 = true;
                } else {
                    z8 = false;
                }
            } else {
                z8 = false;
            }
            if (BottomSheetBehavior.this.f23109v) {
                int i10 = marginLayoutParams.rightMargin;
                int i11 = c0578dM9266g.f2448c;
                if (i10 != i11) {
                    marginLayoutParams.rightMargin = i11;
                    z8 = true;
                }
            }
            if (BottomSheetBehavior.this.f23110w) {
                int i12 = marginLayoutParams.topMargin;
                int i13 = c0578dM9266g.f2447b;
                if (i12 != i13) {
                    marginLayoutParams.topMargin = i13;
                } else {
                    z9 = z8;
                }
            } else {
                z9 = z8;
            }
            if (z9) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f23118a) {
                BottomSheetBehavior.this.f23099o = c0578dM9266g2.f2449d;
            }
            if (!BottomSheetBehavior.this.f23103q && !this.f23118a) {
                return c1935y0;
            }
            BottomSheetBehavior.this.m26323m1(false);
            return c1935y0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5387d extends C2651c.d {

        /* JADX INFO: renamed from: a */
        private long f23120a;

        C5387d() {
        }

        /* JADX INFO: renamed from: n */
        private boolean m26362n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f23070Z + bottomSheetBehavior.m26358r0()) / 2;
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: a */
        public int mo12527a(View view, int i8, int i9) {
            return view.getLeft();
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: b */
        public int mo12528b(View view, int i8, int i9) {
            return AbstractC1182a.m5229b(i8, BottomSheetBehavior.this.m26358r0(), mo12531e(view));
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: e */
        public int mo12531e(View view) {
            return BottomSheetBehavior.this.m26313h0() ? BottomSheetBehavior.this.f23070Z : BottomSheetBehavior.this.f23053I;
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: j */
        public void mo12536j(int i8) {
            if (i8 == 1 && BottomSheetBehavior.this.f23057M) {
                BottomSheetBehavior.this.m26350a1(1);
            }
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: k */
        public void mo12537k(View view, int i8, int i9, int i10, int i11) {
            BottomSheetBehavior.this.m26356n0(i9);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: l */
        public void mo12538l(View view, float f9, float f10) {
            int i8 = 6;
            if (f10 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f23055K && bottomSheetBehavior.m26352e1(view, f10)) {
                    if ((Math.abs(f9) < Math.abs(f10) && f10 > BottomSheetBehavior.this.f23079e) || m26362n(view)) {
                        i8 = 5;
                    } else if (BottomSheetBehavior.this.f23073b || Math.abs(view.getTop() - BottomSheetBehavior.this.m26358r0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f23051G)) {
                        i8 = 3;
                    }
                } else if (f10 == 0.0f || Math.abs(f9) > Math.abs(f10)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f23073b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i9 = bottomSheetBehavior2.f23051G;
                        if (top < i9) {
                            if (top < Math.abs(top - bottomSheetBehavior2.f23053I)) {
                                i8 = 3;
                            } else if (BottomSheetBehavior.this.m26353f1()) {
                                i8 = 4;
                            }
                        } else if (Math.abs(top - i9) >= Math.abs(top - BottomSheetBehavior.this.f23053I) || BottomSheetBehavior.this.m26353f1()) {
                            i8 = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.f23050F) < Math.abs(top - BottomSheetBehavior.this.f23053I)) {
                        i8 = 3;
                    } else {
                        i8 = 4;
                    }
                } else if (BottomSheetBehavior.this.f23073b) {
                    i8 = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.f23051G) >= Math.abs(top2 - BottomSheetBehavior.this.f23053I) || BottomSheetBehavior.this.m26353f1()) {
                        i8 = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.f23073b) {
                i8 = 3;
            } else {
                int top3 = view.getTop();
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f23120a;
                if (BottomSheetBehavior.this.m26353f1()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.m26351c1(jUptimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f23070Z)) {
                        i8 = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.f23051G) {
                }
                i8 = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.m26314h1(view, i8, bottomSheetBehavior4.m26354g1());
        }

        @Override // p198W.C2651c.d
        /* JADX INFO: renamed from: m */
        public boolean mo12539m(View view, int i8) {
            View viewM26326s0;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i9 = bottomSheetBehavior.f23061Q;
            if (i9 == 1 || bottomSheetBehavior.f23092k0) {
                return false;
            }
            if (i9 == 3 && bottomSheetBehavior.f23086h0 == i8) {
                if (bottomSheetBehavior.f23081f) {
                    viewM26326s0 = BottomSheetBehavior.this.f23090j0 != null ? (View) BottomSheetBehavior.this.f23090j0.get() : null;
                } else {
                    viewM26326s0 = BottomSheetBehavior.this.m26326s0();
                }
                if (viewM26326s0 != null && viewM26326s0.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f23120a = SystemClock.uptimeMillis();
            WeakReference weakReference = BottomSheetBehavior.this.f23072a0;
            return weakReference != null && weakReference.get() == view;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5388e implements InterfaceC2006B {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f23122a;

        C5388e(int i8) {
            this.f23122a = i8;
        }

        @Override // p144Q.InterfaceC2006B
        /* JADX INFO: renamed from: a */
        public boolean mo4166a(View view, InterfaceC2006B.a aVar) {
            BottomSheetBehavior.this.m26349Z0(this.f23122a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f23071a = 0;
        this.f23073b = true;
        this.f23075c = false;
        this.f23095m = -1;
        this.f23097n = -1;
        this.f23047C = new C5390g(this, null);
        this.f23052H = 0.5f;
        this.f23054J = -1.0f;
        this.f23057M = true;
        this.f23058N = true;
        this.f23060P = true;
        this.f23061Q = 4;
        this.f23062R = 4;
        this.f23067W = 0.1f;
        this.f23078d0 = new ArrayList();
        this.f23080e0 = new ArrayList();
        this.f23088i0 = -1;
        this.f23096m0 = new SparseIntArray();
        this.f23098n0 = new SparseIntArray();
        this.f23100o0 = new SparseIntArray();
        this.f23102p0 = new Rect();
        this.f23104q0 = new C5387d();
    }

    /* JADX INFO: renamed from: B0 */
    private boolean m26274B0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: D0 */
    private boolean m26275D0(CoordinatorLayout coordinatorLayout, int i8, int i9) {
        WeakReference weakReference = this.f23076c0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        return view != null && coordinatorLayout.m15756z(view, i8, i9);
    }

    /* JADX INFO: renamed from: E0 */
    private boolean m26277E0(CoordinatorLayout coordinatorLayout, MotionEvent motionEvent) {
        if (this.f23081f) {
            WeakReference weakReference = this.f23090j0;
            return (weakReference == null || weakReference.get() == null) ? false : true;
        }
        View viewM26326s0 = m26326s0();
        return viewM26326s0 != null && coordinatorLayout.m15756z(viewM26326s0, (int) motionEvent.getX(), (int) motionEvent.getY());
    }

    /* JADX INFO: renamed from: F0 */
    private boolean m26279F0(View view) {
        Iterator it = this.f23078d0.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: H0 */
    private void m26282H0(View view, C2031y.a aVar, int i8) {
        AbstractC1883a0.m8983Z(view, aVar, null, m26318k0(i8));
    }

    /* JADX INFO: renamed from: I0 */
    private void m26284I0() {
        this.f23086h0 = -1;
        this.f23088i0 = -1;
        this.f23090j0 = null;
        VelocityTracker velocityTracker = this.f23082f0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f23082f0 = null;
        }
    }

    /* JADX INFO: renamed from: J0 */
    private void m26286J0(C5389f c5389f) {
        int i8 = this.f23071a;
        if (i8 == 0) {
            return;
        }
        if (i8 == -1 || (i8 & 1) == 1) {
            this.f23083g = c5389f.f23125q;
        }
        if (i8 == -1 || (i8 & 2) == 2) {
            this.f23073b = c5389f.f23126r;
        }
        if (i8 == -1 || (i8 & 4) == 4) {
            this.f23055K = c5389f.f23127s;
        }
        if (i8 == -1 || (i8 & 8) == 8) {
            this.f23056L = c5389f.f23128t;
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m26288K0(View view, Runnable runnable) {
        if (m26274B0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: a0 */
    private int m26304a0(View view, int i8, int i9) {
        return AbstractC1883a0.m8988c(view, view.getResources().getString(i8), m26318k0(i9));
    }

    /* JADX INFO: renamed from: b0 */
    private void m26305b0() {
        int iM26311f0 = m26311f0();
        if (this.f23073b) {
            this.f23053I = Math.max(this.f23070Z - iM26311f0, this.f23050F);
        } else {
            this.f23053I = this.f23070Z - iM26311f0;
        }
    }

    /* JADX INFO: renamed from: b1 */
    private void m26306b1(View view) {
        boolean z8 = (Build.VERSION.SDK_INT < 29 || m26359y0() || this.f23085h) ? false : true;
        if (this.f23103q || this.f23105r || this.f23106s || this.f23108u || this.f23109v || this.f23110w || z8) {
            AbstractC5483n.m27242b(view, new C5386c(z8));
        }
    }

    /* JADX INFO: renamed from: c0 */
    private float m26307c0(float f9, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f9 > 0.0f) {
                return radius / f9;
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d0 */
    private void m26308d0() {
        this.f23051G = (int) (this.f23070Z * (1.0f - this.f23052H));
    }

    /* JADX INFO: renamed from: d1 */
    private boolean m26309d1() {
        if (this.f23063S != null) {
            return this.f23057M || this.f23061Q == 1;
        }
        return false;
    }

    /* JADX INFO: renamed from: e0 */
    private float m26310e0() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        if (this.f23091k == null || (weakReference = this.f23072a0) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        View view = (View) this.f23072a0.get();
        if (!m26330w0() || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(m26307c0(this.f23091k.m3230K(), rootWindowInsets.getRoundedCorner(0)), m26307c0(this.f23091k.m3231L(), rootWindowInsets.getRoundedCorner(1)));
    }

    /* JADX INFO: renamed from: f0 */
    private int m26311f0() {
        int i8;
        if (this.f23085h) {
            return Math.min(Math.max(this.f23087i, this.f23070Z - ((this.f23069Y * 9) / 16)), this.f23068X) + this.f23111x;
        }
        return (this.f23101p || this.f23103q || (i8 = this.f23099o) <= 0) ? this.f23083g + this.f23111x : Math.max(this.f23083g, i8 + this.f23089j);
    }

    /* JADX INFO: renamed from: g0 */
    private float m26312g0(int i8) {
        float f9;
        float fM26358r0;
        int i9 = this.f23053I;
        if (i8 > i9 || i9 == m26358r0()) {
            int i10 = this.f23053I;
            f9 = i10 - i8;
            fM26358r0 = this.f23070Z - i10;
        } else {
            int i11 = this.f23053I;
            f9 = i11 - i8;
            fM26358r0 = i11 - m26358r0();
        }
        return f9 / fM26358r0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public boolean m26313h0() {
        return m26360z0() && m26332A0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public void m26314h1(View view, int i8, boolean z8) {
        int iM26327t0 = m26327t0(i8);
        C2651c c2651c = this.f23063S;
        if (c2651c == null || (!z8 ? c2651c.m12517J(view, view.getLeft(), iM26327t0) : c2651c.m12515H(view.getLeft(), iM26327t0))) {
            m26350a1(i8);
            return;
        }
        m26350a1(2);
        m26319k1(i8, true);
        this.f23047C.m26368c(i8);
    }

    /* JADX INFO: renamed from: i1 */
    private void m26315i1() {
        WeakReference weakReference = this.f23072a0;
        if (weakReference != null) {
            m26317j1((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.f23074b0;
        if (weakReference2 != null) {
            m26317j1((View) weakReference2.get(), 1);
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m26316j0(View view, int i8) {
        if (view == null) {
            return;
        }
        AbstractC1883a0.m8981X(view, 1048576);
        AbstractC1883a0.m8981X(view, 524288);
        AbstractC1883a0.m8981X(view, 262144);
        int i9 = this.f23098n0.get(i8, -1);
        if (i9 != -1) {
            AbstractC1883a0.m8981X(view, i9);
            this.f23098n0.delete(i8);
        }
        int i10 = this.f23096m0.get(i8, -1);
        if (i10 != -1) {
            AbstractC1883a0.m8981X(view, i10);
            this.f23096m0.delete(i8);
        }
        int i11 = this.f23100o0.get(i8, -1);
        if (i11 != -1) {
            AbstractC1883a0.m8981X(view, i11);
            this.f23100o0.delete(i8);
        }
    }

    /* JADX INFO: renamed from: j1 */
    private void m26317j1(View view, int i8) {
        if (view == null) {
            return;
        }
        m26316j0(view, i8);
        if (!this.f23073b && this.f23061Q != 6) {
            this.f23096m0.put(i8, m26304a0(view, AbstractC6958h.f30229c, 6));
        }
        if (this.f23055K && m26332A0() && this.f23061Q != 5) {
            m26282H0(view, C2031y.a.f8577y, 5);
        }
        int i9 = this.f23061Q;
        if (i9 == 3) {
            if (m26355i0()) {
                this.f23100o0.put(i8, m26304a0(view, AbstractC6958h.f30227a, 4));
            }
        } else if (i9 == 4) {
            this.f23098n0.put(i8, m26304a0(view, AbstractC6958h.f30228b, 3));
        } else {
            if (i9 != 6) {
                return;
            }
            if (m26355i0()) {
                this.f23100o0.put(i8, m26304a0(view, AbstractC6958h.f30227a, 4));
            }
            this.f23098n0.put(i8, m26304a0(view, AbstractC6958h.f30228b, 3));
        }
    }

    /* JADX INFO: renamed from: k0 */
    private InterfaceC2006B m26318k0(int i8) {
        return new C5388e(i8);
    }

    /* JADX INFO: renamed from: k1 */
    private void m26319k1(int i8, boolean z8) {
        boolean zM26331x0;
        ValueAnimator valueAnimator;
        if (i8 == 2 || this.f23046B == (zM26331x0 = m26331x0()) || this.f23091k == null) {
            return;
        }
        this.f23046B = zM26331x0;
        if (!z8 || (valueAnimator = this.f23048D) == null) {
            ValueAnimator valueAnimator2 = this.f23048D;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f23048D.cancel();
            }
            this.f23091k.m3242e0(this.f23046B ? m26310e0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f23048D.reverse();
        } else {
            this.f23048D.setFloatValues(this.f23091k.m3224D(), zM26331x0 ? m26310e0() : 1.0f);
            this.f23048D.start();
        }
    }

    /* JADX INFO: renamed from: l0 */
    private void m26320l0(Context context) {
        if (this.f23045A == null) {
            return;
        }
        C0718h c0718h = new C0718h(this.f23045A);
        this.f23091k = c0718h;
        c0718h.m3234R(context);
        ColorStateList colorStateList = this.f23093l;
        if (colorStateList != null) {
            this.f23091k.m3241d0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f23091k.setTint(typedValue.data);
    }

    /* JADX INFO: renamed from: l1 */
    private void m26321l1(boolean z8) {
        Map map;
        WeakReference weakReference = this.f23072a0;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z8) {
                if (this.f23094l0 != null) {
                    return;
                } else {
                    this.f23094l0 = new HashMap(childCount);
                }
            }
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = coordinatorLayout.getChildAt(i8);
                if (childAt != this.f23072a0.get()) {
                    if (z8) {
                        this.f23094l0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f23075c) {
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.f23075c && (map = this.f23094l0) != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(((Integer) this.f23094l0.get(childAt)).intValue());
                    }
                }
            }
            if (!z8) {
                this.f23094l0 = null;
            } else if (this.f23075c) {
                ((View) this.f23072a0.get()).sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    private void m26322m0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m26310e0(), 1.0f);
        this.f23048D = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f23048D.addUpdateListener(new C5385b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public void m26323m1(boolean z8) {
        View view;
        if (this.f23072a0 != null) {
            m26305b0();
            if (this.f23061Q != 4 || (view = (View) this.f23072a0.get()) == null) {
                return;
            }
            if (z8) {
                m26349Z0(4);
            } else {
                view.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    private View m26324p0(CoordinatorLayout coordinatorLayout, int i8, int i9) {
        if (this.f23078d0.isEmpty()) {
            return null;
        }
        Iterator it = this.f23078d0.iterator();
        while (it.hasNext()) {
            View view = (View) ((WeakReference) it.next()).get();
            if (view != null && coordinatorLayout.m15756z(view, i8, i9)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    private int m26325q0(int i8, int i9, int i10, int i11) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public View m26326s0() {
        if (this.f23078d0.isEmpty()) {
            return null;
        }
        return (View) ((WeakReference) this.f23078d0.get(0)).get();
    }

    /* JADX INFO: renamed from: t0 */
    private int m26327t0(int i8) {
        if (i8 == 3) {
            return m26358r0();
        }
        if (i8 == 4) {
            return this.f23053I;
        }
        if (i8 == 5) {
            return this.f23070Z;
        }
        if (i8 == 6) {
            return this.f23051G;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i8);
    }

    /* JADX INFO: renamed from: u0 */
    private float m26328u0() {
        VelocityTracker velocityTracker = this.f23082f0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(DateTimeConstants.MILLIS_PER_SECOND, this.f23077d);
        return this.f23082f0.getYVelocity(this.f23086h0);
    }

    /* JADX INFO: renamed from: v0 */
    private boolean m26329v0() {
        Iterator it = this.f23078d0.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w0 */
    private boolean m26330w0() {
        WeakReference weakReference = this.f23072a0;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f23072a0.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x0 */
    private boolean m26331x0() {
        if (this.f23061Q == 3) {
            return this.f23113z || m26330w0();
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: A */
    public boolean mo15757A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i8, int i9) {
        this.f23065U = 0;
        this.f23066V = false;
        return (i8 & 2) != 0;
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m26332A0() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: C */
    public void mo15759C(CoordinatorLayout coordinatorLayout, View view, View view2, int i8) {
        int i9 = 3;
        if (view.getTop() == m26358r0()) {
            m26350a1(3);
            return;
        }
        if (!m26333C0() || (m26279F0(view2) && this.f23066V)) {
            if (this.f23065U > 0) {
                if (!this.f23073b && view.getTop() > this.f23051G) {
                    i9 = 6;
                }
            } else if (this.f23055K && m26352e1(view, m26328u0())) {
                i9 = 5;
            } else if (this.f23065U == 0) {
                int top = view.getTop();
                if (!this.f23073b) {
                    int i10 = this.f23051G;
                    if (top < i10) {
                        if (top >= Math.abs(top - this.f23053I)) {
                            if (m26353f1()) {
                                i9 = 4;
                            } else {
                                i9 = 6;
                            }
                        }
                    } else if (Math.abs(top - i10) < Math.abs(top - this.f23053I)) {
                        i9 = 6;
                    } else {
                        i9 = 4;
                    }
                } else if (Math.abs(top - this.f23050F) >= Math.abs(top - this.f23053I)) {
                    i9 = 4;
                }
            } else {
                if (!this.f23073b) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - this.f23051G) < Math.abs(top2 - this.f23053I)) {
                        i9 = 6;
                    }
                }
                i9 = 4;
            }
            m26314h1(view, i9, false);
            this.f23066V = false;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public boolean m26333C0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: D */
    public boolean mo15760D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f23061Q == 1 && actionMasked == 0) {
            return true;
        }
        if (m26309d1()) {
            this.f23063S.m12513A(motionEvent);
        }
        if (actionMasked == 0) {
            m26284I0();
        }
        if (this.f23082f0 == null) {
            this.f23082f0 = VelocityTracker.obtain();
        }
        this.f23082f0.addMovement(motionEvent);
        if (m26309d1() && actionMasked == 2 && !this.f23064T && Math.abs(this.f23088i0 - motionEvent.getY()) > this.f23063S.m12523v()) {
            this.f23063S.m12520c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f23064T;
    }

    /* JADX INFO: renamed from: G0 */
    void m26334G0(View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view.isNestedScrollingEnabled()) {
            this.f23078d0.add(new WeakReference(view));
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                m26334G0(viewGroup.getChildAt(i8));
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    public void m26335L0(boolean z8) {
        this.f23057M = z8;
    }

    /* JADX INFO: renamed from: M0 */
    public void m26336M0(boolean z8) {
        this.f23058N = z8;
    }

    /* JADX INFO: renamed from: N0 */
    public void m26337N0(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f23049E = i8;
        m26319k1(this.f23061Q, true);
    }

    /* JADX INFO: renamed from: O0 */
    public void m26338O0(boolean z8) {
        if (this.f23073b == z8) {
            return;
        }
        this.f23073b = z8;
        if (this.f23072a0 != null) {
            m26305b0();
        }
        m26350a1((this.f23073b && this.f23061Q == 6) ? 3 : this.f23061Q);
        m26319k1(this.f23061Q, true);
        m26315i1();
    }

    /* JADX INFO: renamed from: P0 */
    public void m26339P0(boolean z8) {
        this.f23101p = z8;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m26340Q0(float f9) {
        if (f9 <= 0.0f || f9 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f23052H = f9;
        if (this.f23072a0 != null) {
            m26308d0();
        }
    }

    /* JADX INFO: renamed from: R0 */
    public void m26341R0(boolean z8) {
        if (this.f23055K != z8) {
            this.f23055K = z8;
            if (!z8 && this.f23061Q == 5) {
                m26349Z0(4);
            }
            m26315i1();
        }
    }

    /* JADX INFO: renamed from: S0 */
    public void m26342S0(int i8) {
        this.f23097n = i8;
    }

    /* JADX INFO: renamed from: T0 */
    public void m26343T0(int i8) {
        this.f23095m = i8;
    }

    /* JADX INFO: renamed from: U0 */
    public void m26344U0(int i8) {
        m26345V0(i8, false);
    }

    /* JADX INFO: renamed from: V0 */
    public final void m26345V0(int i8, boolean z8) {
        if (i8 == -1) {
            if (this.f23085h) {
                return;
            } else {
                this.f23085h = true;
            }
        } else {
            if (!this.f23085h && this.f23083g == i8) {
                return;
            }
            this.f23085h = false;
            this.f23083g = Math.max(0, i8);
        }
        m26323m1(z8);
    }

    /* JADX INFO: renamed from: W0 */
    public void m26346W0(int i8) {
        this.f23071a = i8;
    }

    /* JADX INFO: renamed from: X0 */
    public void m26347X0(int i8) {
        this.f23079e = i8;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m26348Y0(boolean z8) {
        this.f23056L = z8;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m26349Z0(int i8) {
        if (i8 == 1 || i8 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i8 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.f23055K && i8 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i8);
            return;
        }
        int i9 = (i8 == 6 && this.f23073b && m26327t0(i8) <= this.f23050F) ? 3 : i8;
        WeakReference weakReference = this.f23072a0;
        if (weakReference == null || weakReference.get() == null) {
            m26350a1(i8);
        } else {
            View view = (View) this.f23072a0.get();
            m26288K0(view, new RunnableC5384a(view, i9));
        }
    }

    /* JADX INFO: renamed from: a1 */
    void m26350a1(int i8) {
        if (this.f23061Q == i8) {
            return;
        }
        this.f23061Q = i8;
        if (i8 == 4 || i8 == 3 || i8 == 6 || (this.f23055K && i8 == 5)) {
            this.f23062R = i8;
        }
        WeakReference weakReference = this.f23072a0;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i8 == 3) {
            m26321l1(true);
        } else if (i8 == 6 || i8 == 5 || i8 == 4) {
            m26321l1(false);
        }
        m26319k1(i8, true);
        if (this.f23080e0.size() <= 0) {
            m26315i1();
        } else {
            AbstractC3307b.m14783a(this.f23080e0.get(0));
            throw null;
        }
    }

    /* JADX INFO: renamed from: c1 */
    public boolean m26351c1(long j8, float f9) {
        return false;
    }

    /* JADX INFO: renamed from: e1 */
    boolean m26352e1(View view, float f9) {
        if (this.f23056L) {
            return true;
        }
        if (m26332A0() && view.getTop() >= this.f23053I) {
            return Math.abs((((float) view.getTop()) + (f9 * this.f23067W)) - ((float) this.f23053I)) / ((float) m26311f0()) > 0.5f;
        }
        return false;
    }

    /* JADX INFO: renamed from: f1 */
    public boolean m26353f1() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: g */
    public void mo15767g(CoordinatorLayout.C3460e c3460e) {
        super.mo15767g(c3460e);
        this.f23072a0 = null;
        this.f23063S = null;
        this.f23084g0 = null;
    }

    /* JADX INFO: renamed from: g1 */
    public boolean m26354g1() {
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    boolean m26355i0() {
        return (this.f23056L && this.f23055K) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: j */
    public void mo15770j() {
        super.mo15770j();
        this.f23072a0 = null;
        this.f23063S = null;
        this.f23084g0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: k */
    public boolean mo15771k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i8;
        C2651c c2651c;
        if (!view.isShown() || !this.f23057M) {
            this.f23064T = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m26284I0();
        }
        if (this.f23082f0 == null) {
            this.f23082f0 = VelocityTracker.obtain();
        }
        this.f23082f0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x8 = (int) motionEvent.getX();
            this.f23088i0 = (int) motionEvent.getY();
            WeakReference weakReference = new WeakReference(m26324p0(coordinatorLayout, (int) motionEvent.getX(), (int) motionEvent.getY()));
            this.f23090j0 = weakReference;
            if (this.f23061Q != 2 && weakReference.get() != null) {
                this.f23086h0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                if (!m26275D0(coordinatorLayout, x8, this.f23088i0)) {
                    this.f23092k0 = true;
                }
            }
            this.f23064T = this.f23086h0 == -1 && !coordinatorLayout.m15756z(view, x8, this.f23088i0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f23092k0 = false;
            this.f23090j0 = null;
            this.f23086h0 = -1;
            if (this.f23064T) {
                this.f23064T = false;
                return false;
            }
        }
        if (this.f23064T || (c2651c = this.f23063S) == null || !c2651c.m12516I(motionEvent)) {
            return (actionMasked != 2 || !m26329v0() || this.f23064T || this.f23061Q == 1 || m26277E0(coordinatorLayout, motionEvent) || this.f23063S == null || (i8 = this.f23088i0) == -1 || Math.abs(((float) i8) - motionEvent.getY()) <= ((float) this.f23063S.m12523v())) ? false : true;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: l */
    public boolean mo15772l(CoordinatorLayout coordinatorLayout, View view, int i8) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f23072a0 == null) {
            this.f23087i = coordinatorLayout.getResources().getDimensionPixelSize(AbstractC6953c.f30128a);
            m26306b1(view);
            AbstractC1883a0.m9019r0(view, new C5391a(view));
            this.f23072a0 = new WeakReference(view);
            this.f23084g0 = new C0262b(view);
            C0718h c0718h = this.f23091k;
            if (c0718h != null) {
                view.setBackground(c0718h);
                C0718h c0718h2 = this.f23091k;
                float elevation = this.f23054J;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                c0718h2.m3240c0(elevation);
            } else {
                ColorStateList colorStateList = this.f23093l;
                if (colorStateList != null) {
                    AbstractC1883a0.m8999h0(view, colorStateList);
                }
            }
            m26315i1();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f23063S == null) {
            this.f23063S = C2651c.m12505n(coordinatorLayout, this.f23104q0);
        }
        int top = view.getTop();
        coordinatorLayout.m15740G(view, i8);
        this.f23069Y = coordinatorLayout.getWidth();
        this.f23070Z = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f23068X = height;
        int iMin = this.f23070Z;
        int i9 = iMin - height;
        int i10 = this.f23112y;
        if (i9 < i10) {
            if (this.f23107t) {
                int i11 = this.f23097n;
                if (i11 != -1) {
                    iMin = Math.min(iMin, i11);
                }
                this.f23068X = iMin;
            } else {
                int iMin2 = iMin - i10;
                int i12 = this.f23097n;
                if (i12 != -1) {
                    iMin2 = Math.min(iMin2, i12);
                }
                this.f23068X = iMin2;
            }
        }
        this.f23050F = Math.max(0, this.f23070Z - this.f23068X);
        m26308d0();
        m26305b0();
        int i13 = this.f23061Q;
        if (i13 == 3) {
            AbstractC1883a0.m8973P(view, m26358r0());
        } else if (i13 == 6) {
            AbstractC1883a0.m8973P(view, this.f23051G);
        } else if (this.f23055K && i13 == 5) {
            AbstractC1883a0.m8973P(view, this.f23070Z);
        } else if (i13 == 4) {
            AbstractC1883a0.m8973P(view, this.f23053I);
        } else if (i13 == 1 || i13 == 2) {
            AbstractC1883a0.m8973P(view, top - view.getTop());
        }
        m26319k1(this.f23061Q, false);
        this.f23078d0.clear();
        if (this.f23081f) {
            m26334G0(view);
        } else {
            this.f23078d0.add(new WeakReference(m26357o0(view)));
        }
        if (this.f23080e0.size() <= 0) {
            return true;
        }
        AbstractC3307b.m14783a(this.f23080e0.get(0));
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: m */
    public boolean mo15773m(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m26325q0(i8, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, this.f23095m, marginLayoutParams.width), m26325q0(i10, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, this.f23097n, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: n0 */
    void m26356n0(int i8) {
        if (((View) this.f23072a0.get()) == null || this.f23080e0.isEmpty()) {
            return;
        }
        m26312g0(i8);
        if (this.f23080e0.size() <= 0) {
            return;
        }
        AbstractC3307b.m14783a(this.f23080e0.get(0));
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: o */
    public boolean mo15775o(CoordinatorLayout coordinatorLayout, View view, View view2, float f9, float f10) {
        return m26333C0() && m26329v0() && m26279F0(view2) && (!(this.f23061Q == 3 || this.f23059O) || super.mo15775o(coordinatorLayout, view, view2, f9, f10));
    }

    /* JADX INFO: renamed from: o0 */
    View m26357o0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View viewM26357o0 = m26357o0(viewGroup.getChildAt(i8));
                if (viewM26357o0 != null) {
                    return viewM26357o0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: q */
    public void mo15777q(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int[] iArr, int i10) {
        if (i10 == 1) {
            return;
        }
        boolean zM26279F0 = m26279F0(view2);
        if (!m26333C0() || zM26279F0) {
            int top = view.getTop();
            int i11 = top - i9;
            if (i9 > 0) {
                if (!this.f23066V && !this.f23058N && zM26279F0 && view2.canScrollVertically(1)) {
                    this.f23059O = true;
                    return;
                }
                if (i11 < m26358r0()) {
                    int iM26358r0 = top - m26358r0();
                    iArr[1] = iM26358r0;
                    AbstractC1883a0.m8973P(view, -iM26358r0);
                    m26350a1(3);
                } else {
                    if (!this.f23057M) {
                        return;
                    }
                    iArr[1] = i9;
                    AbstractC1883a0.m8973P(view, -i9);
                    m26350a1(1);
                }
            } else if (i9 < 0) {
                boolean zCanScrollVertically = view2.canScrollVertically(-1);
                if (!this.f23066V && !this.f23058N && zM26279F0 && zCanScrollVertically) {
                    this.f23059O = true;
                    return;
                }
                if (!zCanScrollVertically) {
                    if (i11 > this.f23053I && !m26313h0()) {
                        int i12 = top - this.f23053I;
                        iArr[1] = i12;
                        AbstractC1883a0.m8973P(view, -i12);
                        m26350a1(4);
                    } else {
                        if (!this.f23057M) {
                            return;
                        }
                        iArr[1] = i9;
                        AbstractC1883a0.m8973P(view, -i9);
                        m26350a1(1);
                    }
                }
            }
            m26356n0(view.getTop());
            this.f23065U = i9;
            this.f23066V = true;
            this.f23059O = false;
        }
    }

    /* JADX INFO: renamed from: r0 */
    public int m26358r0() {
        if (this.f23073b) {
            return this.f23050F;
        }
        return Math.max(this.f23049E, this.f23107t ? 0 : this.f23112y);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: w */
    public boolean mo15783w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z8) {
        if (!this.f23060P || view.isInTouchMode()) {
            return false;
        }
        int i8 = this.f23061Q;
        if (i8 != 4 && i8 != 6) {
            return false;
        }
        if (view.getLocalVisibleRect(this.f23102p0)) {
            C1935y0 c1935y0M8958A = AbstractC1883a0.m8958A(view);
            if (c1935y0M8958A != null) {
                this.f23102p0.bottom -= c1935y0M8958A.m9266g(C1935y0.s.m9340e()).f2449d;
            }
            int i9 = rect.top;
            Rect rect2 = this.f23102p0;
            if (i9 >= rect2.top && rect.bottom <= rect2.bottom) {
                return false;
            }
        }
        m26349Z0(3);
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: x */
    public void mo15784x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        C5389f c5389f = (C5389f) parcelable;
        super.mo15784x(coordinatorLayout, view, c5389f.m12162a());
        m26286J0(c5389f);
        int i8 = c5389f.f23124p;
        if (i8 == 1 || i8 == 2) {
            this.f23061Q = 4;
            this.f23062R = 4;
        } else {
            this.f23061Q = i8;
            this.f23062R = i8;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: y */
    public Parcelable mo15785y(CoordinatorLayout coordinatorLayout, View view) {
        return new C5389f(super.mo15785y(coordinatorLayout, view), this);
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m26359y0() {
        return this.f23101p;
    }

    /* JADX INFO: renamed from: z0 */
    public boolean m26360z0() {
        return this.f23055K;
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C5390g {

        /* JADX INFO: renamed from: a */
        private int f23129a;

        /* JADX INFO: renamed from: b */
        private boolean f23130b;

        /* JADX INFO: renamed from: c */
        private final Runnable f23131c;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5390g.this.f23130b = false;
                C2651c c2651c = BottomSheetBehavior.this.f23063S;
                if (c2651c != null && c2651c.m12521l(true)) {
                    C5390g c5390g = C5390g.this;
                    c5390g.m26368c(c5390g.f23129a);
                    return;
                }
                C5390g c5390g2 = C5390g.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f23061Q == 2) {
                    bottomSheetBehavior.m26350a1(c5390g2.f23129a);
                }
            }
        }

        private C5390g() {
            this.f23131c = new a();
        }

        /* JADX INFO: renamed from: c */
        void m26368c(int i8) {
            WeakReference weakReference = BottomSheetBehavior.this.f23072a0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f23129a = i8;
            if (this.f23130b) {
                return;
            }
            ((View) BottomSheetBehavior.this.f23072a0.get()).postOnAnimation(this.f23131c);
            this.f23130b = true;
        }

        /* synthetic */ C5390g(BottomSheetBehavior bottomSheetBehavior, RunnableC5384a runnableC5384a) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static class C5389f extends AbstractC2569a {
        public static final Parcelable.Creator<C5389f> CREATOR = new a();

        /* JADX INFO: renamed from: p */
        final int f23124p;

        /* JADX INFO: renamed from: q */
        int f23125q;

        /* JADX INFO: renamed from: r */
        boolean f23126r;

        /* JADX INFO: renamed from: s */
        boolean f23127s;

        /* JADX INFO: renamed from: t */
        boolean f23128t;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5389f createFromParcel(Parcel parcel) {
                return new C5389f(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C5389f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5389f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C5389f[] newArray(int i8) {
                return new C5389f[i8];
            }
        }

        public C5389f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f23124p = parcel.readInt();
            this.f23125q = parcel.readInt();
            this.f23126r = parcel.readInt() == 1;
            this.f23127s = parcel.readInt() == 1;
            this.f23128t = parcel.readInt() == 1;
        }

        @Override // p189V.AbstractC2569a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f23124p);
            parcel.writeInt(this.f23125q);
            parcel.writeInt(this.f23126r ? 1 : 0);
            parcel.writeInt(this.f23127s ? 1 : 0);
            parcel.writeInt(this.f23128t ? 1 : 0);
        }

        public C5389f(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f23124p = bottomSheetBehavior.f23061Q;
            this.f23125q = bottomSheetBehavior.f23083g;
            this.f23126r = bottomSheetBehavior.f23073b;
            this.f23127s = bottomSheetBehavior.f23055K;
            this.f23128t = bottomSheetBehavior.f23056L;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i8;
        super(context, attributeSet);
        this.f23071a = 0;
        this.f23073b = true;
        this.f23075c = false;
        this.f23095m = -1;
        this.f23097n = -1;
        this.f23047C = new C5390g(this, null);
        this.f23052H = 0.5f;
        this.f23054J = -1.0f;
        this.f23057M = true;
        this.f23058N = true;
        this.f23060P = true;
        this.f23061Q = 4;
        this.f23062R = 4;
        this.f23067W = 0.1f;
        this.f23078d0 = new ArrayList();
        this.f23080e0 = new ArrayList();
        this.f23088i0 = -1;
        this.f23096m0 = new SparseIntArray();
        this.f23098n0 = new SparseIntArray();
        this.f23100o0 = new SparseIntArray();
        this.f23102p0 = new Rect();
        this.f23104q0 = new C5387d();
        this.f23089j = context.getResources().getDimensionPixelSize(AbstractC6953c.f30125X);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30482h);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6960j.f30510l)) {
            this.f23093l = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6960j.f30510l);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6960j.f30309G)) {
            this.f23045A = C0723m.m3282j(context, attributeSet, AbstractC6951a.f30070a, f23044r0).m3326m();
        }
        m26320l0(context);
        m26322m0();
        this.f23054J = typedArrayObtainStyledAttributes.getDimension(AbstractC6960j.f30503k, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6960j.f30489i)) {
            m26343T0(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30489i, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6960j.f30496j)) {
            m26342S0(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30496j, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(AbstractC6960j.f30573u);
        if (typedValuePeekValue != null && (i8 = typedValuePeekValue.data) == -1) {
            m26344U0(i8);
        } else {
            m26344U0(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30573u, -1));
        }
        m26341R0(typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30559s, false));
        m26339P0(typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30601y, false));
        m26338O0(typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30545q, true));
        m26348Y0(typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30594x, false));
        m26335L0(typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30524n, true));
        m26336M0(typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30531o, true));
        m26346W0(typedArrayObtainStyledAttributes.getInt(AbstractC6960j.f30580v, 0));
        m26340Q0(typedArrayObtainStyledAttributes.getFloat(AbstractC6960j.f30552r, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(AbstractC6960j.f30538p);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            m26337N0(typedValuePeekValue2.data);
        } else {
            m26337N0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6960j.f30538p, 0));
        }
        m26347X0(typedArrayObtainStyledAttributes.getInt(AbstractC6960j.f30587w, 500));
        this.f23081f = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30566t, false);
        this.f23060P = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30517m, true);
        this.f23103q = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30281C, false);
        this.f23105r = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30288D, false);
        this.f23106s = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30295E, false);
        this.f23107t = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30302F, true);
        this.f23108u = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30608z, false);
        this.f23109v = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30267A, false);
        this.f23110w = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30274B, false);
        this.f23113z = typedArrayObtainStyledAttributes.getBoolean(AbstractC6960j.f30316H, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f23077d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3457b
    /* JADX INFO: renamed from: t */
    public void mo15780t(CoordinatorLayout coordinatorLayout, View view, View view2, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
    }
}
