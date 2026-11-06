package p135P;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p009B.AbstractC0108b;
import p054G.C0578d;
import p345l0.C6564a;

/* JADX INFO: renamed from: P.k0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1907k0 {

    /* JADX INFO: renamed from: a */
    private e f8216a;

    /* JADX INFO: renamed from: P.k0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        C1935y0 f8219a;

        /* JADX INFO: renamed from: b */
        private final int f8220b;

        public b(int i8) {
            this.f8220b = i8;
        }

        /* JADX INFO: renamed from: a */
        public final int m9177a() {
            return this.f8220b;
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo9178b(C1907k0 c1907k0);

        /* JADX INFO: renamed from: c */
        public abstract void mo9179c(C1907k0 c1907k0);

        /* JADX INFO: renamed from: d */
        public abstract C1935y0 mo9180d(C1935y0 c1935y0, List list);

        /* JADX INFO: renamed from: e */
        public abstract a mo9181e(C1907k0 c1907k0, a aVar);
    }

    /* JADX INFO: renamed from: P.k0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends e {

        /* JADX INFO: renamed from: f */
        private static final Interpolator f8221f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g */
        private static final Interpolator f8222g = new C6564a();

        /* JADX INFO: renamed from: h */
        private static final Interpolator f8223h = new DecelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: i */
        private static final Interpolator f8224i = new AccelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: P.k0$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a */
            final b f8225a;

            /* JADX INFO: renamed from: b */
            private C1935y0 f8226b;

            /* JADX INFO: renamed from: P.k0$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            class C8047a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ C1907k0 f8227a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ C1935y0 f8228b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ C1935y0 f8229c;

                /* JADX INFO: renamed from: d */
                final /* synthetic */ int f8230d;

                /* JADX INFO: renamed from: e */
                final /* synthetic */ View f8231e;

                C8047a(C1907k0 c1907k0, C1935y0 c1935y0, C1935y0 c1935y1, int i8, View view) {
                    this.f8227a = c1907k0;
                    this.f8228b = c1935y0;
                    this.f8229c = c1935y1;
                    this.f8230d = i8;
                    this.f8231e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f8227a.m9172f(valueAnimator.getAnimatedFraction());
                    c.m9188l(this.f8231e, c.m9192p(this.f8228b, this.f8229c, this.f8227a.m9170c(), this.f8230d), Collections.singletonList(this.f8227a));
                }
            }

            /* JADX INFO: renamed from: P.k0$c$a$b */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ C1907k0 f8233a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ View f8234b;

                b(C1907k0 c1907k0, View view) {
                    this.f8233a = c1907k0;
                    this.f8234b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f8233a.m9172f(1.0f);
                    c.m9186j(this.f8234b, this.f8233a);
                }
            }

            /* JADX INFO: renamed from: P.k0$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            class RunnableC8048c implements Runnable {

                /* JADX INFO: renamed from: n */
                final /* synthetic */ View f8236n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ C1907k0 f8237o;

                /* JADX INFO: renamed from: p */
                final /* synthetic */ a f8238p;

                /* JADX INFO: renamed from: q */
                final /* synthetic */ ValueAnimator f8239q;

                RunnableC8048c(View view, C1907k0 c1907k0, a aVar, ValueAnimator valueAnimator) {
                    this.f8236n = view;
                    this.f8237o = c1907k0;
                    this.f8238p = aVar;
                    this.f8239q = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m9189m(this.f8236n, this.f8237o, this.f8238p);
                    this.f8239q.start();
                }
            }

            a(View view, b bVar) {
                this.f8225a = bVar;
                C1935y0 c1935y0M8958A = AbstractC1883a0.m8958A(view);
                this.f8226b = c1935y0M8958A != null ? new C1935y0.a(c1935y0M8958A).m9285a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f8226b = C1935y0.m9256D(windowInsets, view);
                    return c.m9190n(view, windowInsets);
                }
                C1935y0 c1935y0M9256D = C1935y0.m9256D(windowInsets, view);
                if (this.f8226b == null) {
                    this.f8226b = AbstractC1883a0.m8958A(view);
                }
                if (this.f8226b == null) {
                    this.f8226b = c1935y0M9256D;
                    return c.m9190n(view, windowInsets);
                }
                b bVarM9191o = c.m9191o(view);
                if (bVarM9191o != null && Objects.equals(bVarM9191o.f8219a, c1935y0M9256D)) {
                    return c.m9190n(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.m9182f(c1935y0M9256D, this.f8226b, iArr, iArr2);
                int i8 = iArr[0];
                int i9 = iArr2[0];
                int i10 = i8 | i9;
                if (i10 == 0) {
                    this.f8226b = c1935y0M9256D;
                    return c.m9190n(view, windowInsets);
                }
                C1935y0 c1935y0 = this.f8226b;
                C1907k0 c1907k0 = new C1907k0(i10, c.m9184h(i8, i9), (C1935y0.s.m9336a() & i10) != 0 ? 160L : 250L);
                c1907k0.m9172f(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c1907k0.m9169b());
                a aVarM9183g = c.m9183g(c1935y0M9256D, c1935y0, i10);
                c.m9187k(view, c1907k0, c1935y0M9256D, false);
                duration.addUpdateListener(new C8047a(c1907k0, c1935y0M9256D, c1935y0, i10, view));
                duration.addListener(new b(c1907k0, view));
                ViewTreeObserverOnPreDrawListenerC1851K.m8900a(view, new RunnableC8048c(view, c1907k0, aVarM9183g, duration));
                this.f8226b = c1935y0M9256D;
                return c.m9190n(view, windowInsets);
            }
        }

        c(int i8, Interpolator interpolator, long j8) {
            super(i8, interpolator, j8);
        }

        /* JADX INFO: renamed from: f */
        static void m9182f(C1935y0 c1935y0, C1935y0 c1935y1, int[] iArr, int[] iArr2) {
            for (int i8 = 1; i8 <= 512; i8 <<= 1) {
                C0578d c0578dM9266g = c1935y0.m9266g(i8);
                C0578d c0578dM9266g2 = c1935y1.m9266g(i8);
                int i9 = c0578dM9266g.f2446a;
                int i10 = c0578dM9266g2.f2446a;
                boolean z8 = i9 > i10 || c0578dM9266g.f2447b > c0578dM9266g2.f2447b || c0578dM9266g.f2448c > c0578dM9266g2.f2448c || c0578dM9266g.f2449d > c0578dM9266g2.f2449d;
                if (z8 != (i9 < i10 || c0578dM9266g.f2447b < c0578dM9266g2.f2447b || c0578dM9266g.f2448c < c0578dM9266g2.f2448c || c0578dM9266g.f2449d < c0578dM9266g2.f2449d)) {
                    if (z8) {
                        iArr[0] = iArr[0] | i8;
                    } else {
                        iArr2[0] = iArr2[0] | i8;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: g */
        static a m9183g(C1935y0 c1935y0, C1935y0 c1935y1, int i8) {
            C0578d c0578dM9266g = c1935y0.m9266g(i8);
            C0578d c0578dM9266g2 = c1935y1.m9266g(i8);
            return new a(C0578d.m2720c(Math.min(c0578dM9266g.f2446a, c0578dM9266g2.f2446a), Math.min(c0578dM9266g.f2447b, c0578dM9266g2.f2447b), Math.min(c0578dM9266g.f2448c, c0578dM9266g2.f2448c), Math.min(c0578dM9266g.f2449d, c0578dM9266g2.f2449d)), C0578d.m2720c(Math.max(c0578dM9266g.f2446a, c0578dM9266g2.f2446a), Math.max(c0578dM9266g.f2447b, c0578dM9266g2.f2447b), Math.max(c0578dM9266g.f2448c, c0578dM9266g2.f2448c), Math.max(c0578dM9266g.f2449d, c0578dM9266g2.f2449d)));
        }

        /* JADX INFO: renamed from: h */
        static Interpolator m9184h(int i8, int i9) {
            if ((C1935y0.s.m9336a() & i8) != 0) {
                return f8221f;
            }
            if ((C1935y0.s.m9336a() & i9) != 0) {
                return f8222g;
            }
            if ((i8 & C1935y0.s.m9340e()) != 0) {
                return f8223h;
            }
            if ((C1935y0.s.m9340e() & i9) != 0) {
                return f8224i;
            }
            return null;
        }

        /* JADX INFO: renamed from: i */
        private static View.OnApplyWindowInsetsListener m9185i(View view, b bVar) {
            return new a(view, bVar);
        }

        /* JADX INFO: renamed from: j */
        static void m9186j(View view, C1907k0 c1907k0) {
            b bVarM9191o = m9191o(view);
            if (bVarM9191o != null) {
                bVarM9191o.mo9178b(c1907k0);
                if (bVarM9191o.m9177a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                    m9186j(viewGroup.getChildAt(i8), c1907k0);
                }
            }
        }

        /* JADX INFO: renamed from: k */
        static void m9187k(View view, C1907k0 c1907k0, C1935y0 c1935y0, boolean z8) {
            b bVarM9191o = m9191o(view);
            if (bVarM9191o != null) {
                bVarM9191o.f8219a = c1935y0;
                if (!z8) {
                    bVarM9191o.mo9179c(c1907k0);
                    z8 = bVarM9191o.m9177a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                    m9187k(viewGroup.getChildAt(i8), c1907k0, c1935y0, z8);
                }
            }
        }

        /* JADX INFO: renamed from: l */
        static void m9188l(View view, C1935y0 c1935y0, List list) {
            b bVarM9191o = m9191o(view);
            if (bVarM9191o != null) {
                c1935y0 = bVarM9191o.mo9180d(c1935y0, list);
                if (bVarM9191o.m9177a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                    m9188l(viewGroup.getChildAt(i8), c1935y0, list);
                }
            }
        }

        /* JADX INFO: renamed from: m */
        static void m9189m(View view, C1907k0 c1907k0, a aVar) {
            b bVarM9191o = m9191o(view);
            if (bVarM9191o != null) {
                bVarM9191o.mo9181e(c1907k0, aVar);
                if (bVarM9191o.m9177a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i8 = 0; i8 < viewGroup.getChildCount(); i8++) {
                    m9189m(viewGroup.getChildAt(i8), c1907k0, aVar);
                }
            }
        }

        /* JADX INFO: renamed from: n */
        static WindowInsets m9190n(View view, WindowInsets windowInsets) {
            return view.getTag(AbstractC0108b.f296M) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: o */
        static b m9191o(View view) {
            Object tag = view.getTag(AbstractC0108b.f304U);
            if (tag instanceof a) {
                return ((a) tag).f8225a;
            }
            return null;
        }

        /* JADX INFO: renamed from: p */
        static C1935y0 m9192p(C1935y0 c1935y0, C1935y0 c1935y1, float f9, int i8) {
            C1935y0.a aVar = new C1935y0.a(c1935y0);
            for (int i9 = 1; i9 <= 512; i9 <<= 1) {
                if ((i8 & i9) == 0) {
                    aVar.m9286b(i9, c1935y0.m9266g(i9));
                } else {
                    C0578d c0578dM9266g = c1935y0.m9266g(i9);
                    C0578d c0578dM9266g2 = c1935y1.m9266g(i9);
                    float f10 = 1.0f - f9;
                    aVar.m9286b(i9, C1935y0.m9257q(c0578dM9266g, (int) (((double) ((c0578dM9266g.f2446a - c0578dM9266g2.f2446a) * f10)) + 0.5d), (int) (((double) ((c0578dM9266g.f2447b - c0578dM9266g2.f2447b) * f10)) + 0.5d), (int) (((double) ((c0578dM9266g.f2448c - c0578dM9266g2.f2448c) * f10)) + 0.5d), (int) (((double) ((c0578dM9266g.f2449d - c0578dM9266g2.f2449d) * f10)) + 0.5d)));
                }
            }
            return aVar.m9285a();
        }

        /* JADX INFO: renamed from: q */
        static void m9193q(View view, b bVar) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerM9185i = bVar != null ? m9185i(view, bVar) : null;
            view.setTag(AbstractC0108b.f304U, onApplyWindowInsetsListenerM9185i);
            if (view.getTag(AbstractC0108b.f295L) == null && view.getTag(AbstractC0108b.f296M) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerM9185i);
            }
        }
    }

    /* JADX INFO: renamed from: P.k0$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class e {

        /* JADX INFO: renamed from: a */
        private final int f8246a;

        /* JADX INFO: renamed from: b */
        private float f8247b;

        /* JADX INFO: renamed from: c */
        private final Interpolator f8248c;

        /* JADX INFO: renamed from: d */
        private final long f8249d;

        /* JADX INFO: renamed from: e */
        private float f8250e = 1.0f;

        e(int i8, Interpolator interpolator, long j8) {
            this.f8246a = i8;
            this.f8248c = interpolator;
            this.f8249d = j8;
        }

        /* JADX INFO: renamed from: a */
        public float mo9198a() {
            return this.f8250e;
        }

        /* JADX INFO: renamed from: b */
        public long mo9199b() {
            return this.f8249d;
        }

        /* JADX INFO: renamed from: c */
        public float mo9200c() {
            Interpolator interpolator = this.f8248c;
            return interpolator != null ? interpolator.getInterpolation(this.f8247b) : this.f8247b;
        }

        /* JADX INFO: renamed from: d */
        public int mo9201d() {
            return this.f8246a;
        }

        /* JADX INFO: renamed from: e */
        public void mo9202e(float f9) {
            this.f8247b = f9;
        }
    }

    public C1907k0(int i8, Interpolator interpolator, long j8) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f8216a = new d(i8, interpolator, j8);
        } else {
            this.f8216a = new c(i8, interpolator, j8);
        }
    }

    /* JADX INFO: renamed from: e */
    static void m9166e(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.m9197i(view, bVar);
        } else {
            c.m9193q(view, bVar);
        }
    }

    /* JADX INFO: renamed from: g */
    static C1907k0 m9167g(WindowInsetsAnimation windowInsetsAnimation) {
        return new C1907k0(windowInsetsAnimation);
    }

    /* JADX INFO: renamed from: a */
    public float m9168a() {
        return this.f8216a.mo9198a();
    }

    /* JADX INFO: renamed from: b */
    public long m9169b() {
        return this.f8216a.mo9199b();
    }

    /* JADX INFO: renamed from: c */
    public float m9170c() {
        return this.f8216a.mo9200c();
    }

    /* JADX INFO: renamed from: d */
    public int m9171d() {
        return this.f8216a.mo9201d();
    }

    /* JADX INFO: renamed from: f */
    public void m9172f(float f9) {
        this.f8216a.mo9202e(f9);
    }

    /* JADX INFO: renamed from: P.k0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends e {

        /* JADX INFO: renamed from: f */
        private final WindowInsetsAnimation f8241f;

        /* JADX INFO: renamed from: P.k0$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a */
            private final b f8242a;

            /* JADX INFO: renamed from: b */
            private List f8243b;

            /* JADX INFO: renamed from: c */
            private ArrayList f8244c;

            /* JADX INFO: renamed from: d */
            private final HashMap f8245d;

            a(b bVar) {
                super(bVar.m9177a());
                this.f8245d = new HashMap();
                this.f8242a = bVar;
            }

            /* JADX INFO: renamed from: a */
            private C1907k0 m9203a(WindowInsetsAnimation windowInsetsAnimation) {
                C1907k0 c1907k0 = (C1907k0) this.f8245d.get(windowInsetsAnimation);
                if (c1907k0 != null) {
                    return c1907k0;
                }
                C1907k0 c1907k0M9167g = C1907k0.m9167g(windowInsetsAnimation);
                this.f8245d.put(windowInsetsAnimation, c1907k0M9167g);
                return c1907k0M9167g;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f8242a.mo9178b(m9203a(windowInsetsAnimation));
                this.f8245d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f8242a.mo9179c(m9203a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.f8244c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f8244c = arrayList2;
                    this.f8243b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationM9250a = AbstractC1931w0.m9250a(list.get(size));
                    C1907k0 c1907k0M9203a = m9203a(windowInsetsAnimationM9250a);
                    c1907k0M9203a.m9172f(windowInsetsAnimationM9250a.getFraction());
                    this.f8244c.add(c1907k0M9203a);
                }
                return this.f8242a.mo9180d(C1935y0.m9255C(windowInsets), this.f8243b).m9259B();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f8242a.mo9181e(m9203a(windowInsetsAnimation), a.m9173d(bounds)).m9176c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f8241f = windowInsetsAnimation;
        }

        /* JADX INFO: renamed from: f */
        public static WindowInsetsAnimation.Bounds m9194f(a aVar) {
            AbstractC1925t0.m9237a();
            return AbstractC1923s0.m9227a(aVar.m9174a().m2723f(), aVar.m9175b().m2723f());
        }

        /* JADX INFO: renamed from: g */
        public static C0578d m9195g(WindowInsetsAnimation.Bounds bounds) {
            return C0578d.m2722e(bounds.getUpperBound());
        }

        /* JADX INFO: renamed from: h */
        public static C0578d m9196h(WindowInsetsAnimation.Bounds bounds) {
            return C0578d.m2722e(bounds.getLowerBound());
        }

        /* JADX INFO: renamed from: i */
        public static void m9197i(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // p135P.C1907k0.e
        /* JADX INFO: renamed from: a */
        public float mo9198a() {
            return this.f8241f.getAlpha();
        }

        @Override // p135P.C1907k0.e
        /* JADX INFO: renamed from: b */
        public long mo9199b() {
            return this.f8241f.getDurationMillis();
        }

        @Override // p135P.C1907k0.e
        /* JADX INFO: renamed from: c */
        public float mo9200c() {
            return this.f8241f.getInterpolatedFraction();
        }

        @Override // p135P.C1907k0.e
        /* JADX INFO: renamed from: d */
        public int mo9201d() {
            return this.f8241f.getTypeMask();
        }

        @Override // p135P.C1907k0.e
        /* JADX INFO: renamed from: e */
        public void mo9202e(float f9) {
            this.f8241f.setFraction(f9);
        }

        d(int i8, Interpolator interpolator, long j8) {
            this(AbstractC1921r0.m9225a(i8, interpolator, j8));
        }
    }

    /* JADX INFO: renamed from: P.k0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final C0578d f8217a;

        /* JADX INFO: renamed from: b */
        private final C0578d f8218b;

        public a(C0578d c0578d, C0578d c0578d2) {
            this.f8217a = c0578d;
            this.f8218b = c0578d2;
        }

        /* JADX INFO: renamed from: d */
        public static a m9173d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        /* JADX INFO: renamed from: a */
        public C0578d m9174a() {
            return this.f8217a;
        }

        /* JADX INFO: renamed from: b */
        public C0578d m9175b() {
            return this.f8218b;
        }

        /* JADX INFO: renamed from: c */
        public WindowInsetsAnimation.Bounds m9176c() {
            return d.m9194f(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f8217a + " upper=" + this.f8218b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f8217a = d.m9196h(bounds);
            this.f8218b = d.m9195g(bounds);
        }
    }

    private C1907k0(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        this.f8216a = new d(windowInsetsAnimation);
    }
}
