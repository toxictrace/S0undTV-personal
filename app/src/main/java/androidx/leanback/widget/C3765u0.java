package androidx.leanback.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import p354m0.AbstractC6593d;
import p354m0.AbstractC6596g;

/* JADX INFO: renamed from: androidx.leanback.widget.u0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3765u0 {

    /* JADX INFO: renamed from: a */
    int f17104a = 1;

    /* JADX INFO: renamed from: b */
    boolean f17105b;

    /* JADX INFO: renamed from: c */
    boolean f17106c;

    /* JADX INFO: renamed from: d */
    boolean f17107d;

    /* JADX INFO: renamed from: e */
    boolean f17108e;

    /* JADX INFO: renamed from: f */
    int f17109f;

    /* JADX INFO: renamed from: g */
    float f17110g;

    /* JADX INFO: renamed from: h */
    float f17111h;

    /* JADX INFO: renamed from: androidx.leanback.widget.u0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f17112a;

        /* JADX INFO: renamed from: b */
        private boolean f17113b;

        /* JADX INFO: renamed from: c */
        private boolean f17114c;

        /* JADX INFO: renamed from: e */
        private boolean f17116e;

        /* JADX INFO: renamed from: d */
        private boolean f17115d = true;

        /* JADX INFO: renamed from: f */
        private b f17117f = b.f17118d;

        /* JADX INFO: renamed from: a */
        public C3765u0 m18776a(Context context) {
            C3765u0 c3765u0 = new C3765u0();
            c3765u0.f17105b = this.f17112a;
            boolean z8 = false;
            c3765u0.f17106c = this.f17113b && C3765u0.m18765p();
            c3765u0.f17107d = this.f17114c && C3765u0.m18766q();
            if (c3765u0.f17106c) {
                c3765u0.m18775m(this.f17117f, context);
            }
            if (!c3765u0.f17107d) {
                c3765u0.f17104a = 1;
                if ((!C3765u0.m18764o() || this.f17116e) && c3765u0.f17105b) {
                    z8 = true;
                }
                c3765u0.f17108e = z8;
                return c3765u0;
            }
            if (!this.f17115d || !C3765u0.m18763n()) {
                c3765u0.f17104a = 2;
                c3765u0.f17108e = true;
                return c3765u0;
            }
            c3765u0.f17104a = 3;
            c3765u0.m18774l(this.f17117f, context);
            if ((!C3765u0.m18764o() || this.f17116e) && c3765u0.f17105b) {
                z8 = true;
            }
            c3765u0.f17108e = z8;
            return c3765u0;
        }

        /* JADX INFO: renamed from: b */
        public a m18777b(boolean z8) {
            this.f17116e = z8;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m18778c(boolean z8) {
            this.f17112a = z8;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m18779d(boolean z8) {
            this.f17113b = z8;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m18780e(boolean z8) {
            this.f17114c = z8;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m18781f(b bVar) {
            this.f17117f = bVar;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m18782g(boolean z8) {
            this.f17115d = z8;
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.u0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: d */
        public static final b f17118d = new b();

        /* JADX INFO: renamed from: a */
        private int f17119a = 0;

        /* JADX INFO: renamed from: b */
        private float f17120b = -1.0f;

        /* JADX INFO: renamed from: c */
        private float f17121c = -1.0f;

        /* JADX INFO: renamed from: a */
        public final float m18783a() {
            return this.f17121c;
        }

        /* JADX INFO: renamed from: b */
        public final float m18784b() {
            return this.f17120b;
        }

        /* JADX INFO: renamed from: c */
        public final int m18785c() {
            return this.f17119a;
        }
    }

    C3765u0() {
    }

    /* JADX INFO: renamed from: b */
    static Object m18759b(View view) {
        return view.getTag(AbstractC6596g.f29126k0);
    }

    /* JADX INFO: renamed from: h */
    public static void m18760h(View view, int i8) {
        Drawable drawableM18731a = AbstractC3762t.m18731a(view);
        if (drawableM18731a instanceof ColorDrawable) {
            ((ColorDrawable) drawableM18731a).setColor(i8);
        } else {
            AbstractC3762t.m18732b(view, new ColorDrawable(i8));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m18761i(View view, float f9) {
        m18762k(m18759b(view), 3, f9);
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0007 A[PHI: r0
      0x0007: PHI (r0v4 float) = (r0v0 float), (r0v1 float) binds: [B:4:0x0005, B:7:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: k */
    static void m18762k(Object obj, int i8, float f9) {
        if (obj != null) {
            float f10 = 0.0f;
            if (f9 < 0.0f) {
                f9 = f10;
            } else {
                f10 = 1.0f;
                if (f9 > 1.0f) {
                    f9 = f10;
                }
            }
            if (i8 == 2) {
                AbstractC3654A0.m17952c(obj, f9);
            } else {
                if (i8 != 3) {
                    return;
                }
                AbstractC3759r0.m18715b(obj, f9);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static boolean m18763n() {
        return AbstractC3759r0.m18716c();
    }

    /* JADX INFO: renamed from: o */
    public static boolean m18764o() {
        return AbstractC3762t.m18733c();
    }

    /* JADX INFO: renamed from: p */
    public static boolean m18765p() {
        return AbstractC3737i0.m18607c();
    }

    /* JADX INFO: renamed from: q */
    public static boolean m18766q() {
        return AbstractC3654A0.m17953d();
    }

    /* JADX INFO: renamed from: a */
    public C3763t0 m18767a(Context context) {
        if (m18770e()) {
            return new C3763t0(context, this.f17104a, this.f17105b, this.f17110g, this.f17111h, this.f17109f);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: c */
    public int m18768c() {
        return this.f17104a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m18769d() {
        return this.f17105b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m18770e() {
        return this.f17108e;
    }

    /* JADX INFO: renamed from: f */
    public void m18771f(View view) {
        if (m18770e()) {
            return;
        }
        if (!this.f17107d) {
            if (this.f17106c) {
                AbstractC3737i0.m18606b(view, true, this.f17109f);
            }
        } else if (this.f17104a == 3) {
            view.setTag(AbstractC6596g.f29126k0, AbstractC3759r0.m18714a(view, this.f17110g, this.f17111h, this.f17109f));
        } else if (this.f17106c) {
            AbstractC3737i0.m18606b(view, true, this.f17109f);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m18772g(ViewGroup viewGroup) {
        if (this.f17104a == 2) {
            AbstractC3654A0.m17951b(viewGroup);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m18773j(View view, int i8) {
        if (m18770e()) {
            ((C3763t0) view).setOverlayColor(i8);
        } else {
            m18760h(view, i8);
        }
    }

    /* JADX INFO: renamed from: l */
    void m18774l(b bVar, Context context) {
        if (bVar.m18784b() >= 0.0f) {
            this.f17111h = bVar.m18783a();
            this.f17110g = bVar.m18784b();
        } else {
            Resources resources = context.getResources();
            this.f17111h = resources.getDimension(AbstractC6593d.f29053y);
            this.f17110g = resources.getDimension(AbstractC6593d.f29054z);
        }
    }

    /* JADX INFO: renamed from: m */
    void m18775m(b bVar, Context context) {
        if (bVar.m18785c() == 0) {
            this.f17109f = context.getResources().getDimensionPixelSize(AbstractC6593d.f29023S);
        } else {
            this.f17109f = bVar.m18785c();
        }
    }
}
