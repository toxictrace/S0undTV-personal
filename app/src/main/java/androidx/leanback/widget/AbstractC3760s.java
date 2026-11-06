package androidx.leanback.widget;

import android.animation.TimeAnimator;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import p354m0.AbstractC6593d;
import p354m0.AbstractC6595f;
import p354m0.AbstractC6596g;
import p372o0.C6759b;

/* JADX INFO: renamed from: androidx.leanback.widget.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3760s {

    /* JADX INFO: renamed from: androidx.leanback.widget.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements InterfaceC3758r {

        /* JADX INFO: renamed from: a */
        private int f17036a;

        /* JADX INFO: renamed from: b */
        private final boolean f17037b;

        a(int i8, boolean z8) {
            if (!AbstractC3760s.m18718b(i8)) {
                throw new IllegalArgumentException("Unhandled zoom index");
            }
            this.f17036a = i8;
            this.f17037b = z8;
        }

        /* JADX INFO: renamed from: c */
        private b m18722c(View view) {
            b bVar = (b) view.getTag(AbstractC6596g.f29104Z);
            if (bVar != null) {
                return bVar;
            }
            b bVar2 = new b(view, m18723d(view.getResources()), this.f17037b, 150);
            view.setTag(AbstractC6596g.f29104Z, bVar2);
            return bVar2;
        }

        /* JADX INFO: renamed from: d */
        private float m18723d(Resources resources) {
            int i8 = this.f17036a;
            if (i8 == 0) {
                return 1.0f;
            }
            return resources.getFraction(AbstractC3760s.m18717a(i8), 1, 1);
        }

        @Override // androidx.leanback.widget.InterfaceC3758r
        /* JADX INFO: renamed from: a */
        public void mo18712a(View view, boolean z8) {
            view.setSelected(z8);
            m18722c(view).m18724a(z8, false);
        }

        @Override // androidx.leanback.widget.InterfaceC3758r
        /* JADX INFO: renamed from: b */
        public void mo18713b(View view) {
            m18722c(view).m18724a(false, true);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements TimeAnimator.TimeListener {

        /* JADX INFO: renamed from: a */
        private final View f17038a;

        /* JADX INFO: renamed from: b */
        private final int f17039b;

        /* JADX INFO: renamed from: c */
        private final C3763t0 f17040c;

        /* JADX INFO: renamed from: d */
        private final float f17041d;

        /* JADX INFO: renamed from: e */
        private float f17042e = 0.0f;

        /* JADX INFO: renamed from: f */
        private float f17043f;

        /* JADX INFO: renamed from: g */
        private float f17044g;

        /* JADX INFO: renamed from: h */
        private final TimeAnimator f17045h;

        /* JADX INFO: renamed from: i */
        private final Interpolator f17046i;

        /* JADX INFO: renamed from: j */
        private final C6759b f17047j;

        b(View view, float f9, boolean z8, int i8) {
            TimeAnimator timeAnimator = new TimeAnimator();
            this.f17045h = timeAnimator;
            this.f17046i = new AccelerateDecelerateInterpolator();
            this.f17038a = view;
            this.f17039b = i8;
            this.f17041d = f9 - 1.0f;
            if (view instanceof C3763t0) {
                this.f17040c = (C3763t0) view;
            } else {
                this.f17040c = null;
            }
            timeAnimator.setTimeListener(this);
            if (z8) {
                this.f17047j = C6759b.m32408a(view.getContext());
            } else {
                this.f17047j = null;
            }
        }

        /* JADX INFO: renamed from: a */
        void m18724a(boolean z8, boolean z9) {
            m18725b();
            float f9 = z8 ? 1.0f : 0.0f;
            if (z9) {
                mo18726c(f9);
                return;
            }
            float f10 = this.f17042e;
            if (f10 != f9) {
                this.f17043f = f10;
                this.f17044g = f9 - f10;
                this.f17045h.start();
            }
        }

        /* JADX INFO: renamed from: b */
        void m18725b() {
            this.f17045h.end();
        }

        /* JADX INFO: renamed from: c */
        void mo18726c(float f9) {
            this.f17042e = f9;
            float f10 = (this.f17041d * f9) + 1.0f;
            this.f17038a.setScaleX(f10);
            this.f17038a.setScaleY(f10);
            C3763t0 c3763t0 = this.f17040c;
            if (c3763t0 != null) {
                c3763t0.setShadowFocusLevel(f9);
            } else {
                C3765u0.m18761i(this.f17038a, f9);
            }
            C6759b c6759b = this.f17047j;
            if (c6759b != null) {
                c6759b.m32410c(f9);
                int color = this.f17047j.m32409b().getColor();
                C3763t0 c3763t1 = this.f17040c;
                if (c3763t1 != null) {
                    c3763t1.setOverlayColor(color);
                } else {
                    C3765u0.m18760h(this.f17038a, color);
                }
            }
        }

        @Override // android.animation.TimeAnimator.TimeListener
        public void onTimeUpdate(TimeAnimator timeAnimator, long j8, long j9) {
            float interpolation;
            int i8 = this.f17039b;
            if (j8 >= i8) {
                this.f17045h.end();
                interpolation = 1.0f;
            } else {
                interpolation = (float) (j8 / ((double) i8));
            }
            Interpolator interpolator = this.f17046i;
            if (interpolator != null) {
                interpolation = interpolator.getInterpolation(interpolation);
            }
            mo18726c(this.f17043f + (interpolation * this.f17044g));
        }
    }

    /* JADX INFO: renamed from: a */
    static int m18717a(int i8) {
        if (i8 == 1) {
            return AbstractC6595f.f29066e;
        }
        if (i8 == 2) {
            return AbstractC6595f.f29065d;
        }
        if (i8 == 3) {
            return AbstractC6595f.f29064c;
        }
        if (i8 != 4) {
            return 0;
        }
        return AbstractC6595f.f29067f;
    }

    /* JADX INFO: renamed from: b */
    static boolean m18718b(int i8) {
        return i8 == 0 || m18717a(i8) > 0;
    }

    /* JADX INFO: renamed from: c */
    public static void m18719c(C3685M c3685m, int i8, boolean z8) {
        if (i8 != 0 || z8) {
            c3685m.m18357X(new a(i8, z8));
        } else {
            c3685m.m18357X(null);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m18720d(C3685M c3685m) {
        m18721e(c3685m, true);
    }

    /* JADX INFO: renamed from: e */
    public static void m18721e(C3685M c3685m, boolean z8) {
        c3685m.m18357X(z8 ? new c() : null);
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.s$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c implements InterfaceC3758r {

        /* JADX INFO: renamed from: a */
        private boolean f17048a;

        /* JADX INFO: renamed from: b */
        private float f17049b;

        /* JADX INFO: renamed from: c */
        private int f17050c;

        /* JADX INFO: renamed from: androidx.leanback.widget.s$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a extends b {

            /* JADX INFO: renamed from: k */
            C3685M.d f17051k;

            a(View view, float f9, int i8) {
                super(view, f9, false, i8);
                ViewParent parent = view.getParent();
                while (parent != null && !(parent instanceof RecyclerView)) {
                    parent = parent.getParent();
                }
                if (parent != null) {
                    this.f17051k = (C3685M.d) ((RecyclerView) parent).m20952n0(view);
                }
            }

            @Override // androidx.leanback.widget.AbstractC3760s.b
            /* JADX INFO: renamed from: c */
            void mo18726c(float f9) {
                AbstractC3727d0 abstractC3727d0M18369Q = this.f17051k.m18369Q();
                if (abstractC3727d0M18369Q instanceof C3745m0) {
                    ((C3745m0) abstractC3727d0M18369Q).m18643o((C3745m0.a) this.f17051k.m18370R(), f9);
                }
                super.mo18726c(f9);
            }
        }

        c() {
        }

        /* JADX INFO: renamed from: d */
        private void m18727d(View view, boolean z8) {
            m18728c(view);
            view.setSelected(z8);
            b aVar = (b) view.getTag(AbstractC6596g.f29104Z);
            if (aVar == null) {
                aVar = new a(view, this.f17049b, this.f17050c);
                view.setTag(AbstractC6596g.f29104Z, aVar);
            }
            aVar.m18724a(z8, false);
        }

        @Override // androidx.leanback.widget.InterfaceC3758r
        /* JADX INFO: renamed from: a */
        public void mo18712a(View view, boolean z8) {
            m18727d(view, z8);
        }

        /* JADX INFO: renamed from: c */
        void m18728c(View view) {
            if (this.f17048a) {
                return;
            }
            Resources resources = view.getResources();
            TypedValue typedValue = new TypedValue();
            resources.getValue(AbstractC6593d.f29035g, typedValue, true);
            this.f17049b = typedValue.getFloat();
            resources.getValue(AbstractC6593d.f29034f, typedValue, true);
            this.f17050c = typedValue.data;
            this.f17048a = true;
        }

        @Override // androidx.leanback.widget.InterfaceC3758r
        /* JADX INFO: renamed from: b */
        public void mo18713b(View view) {
        }
    }
}
