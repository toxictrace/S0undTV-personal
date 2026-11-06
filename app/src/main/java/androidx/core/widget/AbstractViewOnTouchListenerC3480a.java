package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import p135P.AbstractC1883a0;

/* JADX INFO: renamed from: androidx.core.widget.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC3480a implements View.OnTouchListener {

    /* JADX INFO: renamed from: E */
    private static final int f15077E = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: A */
    boolean f15078A;

    /* JADX INFO: renamed from: B */
    boolean f15079B;

    /* JADX INFO: renamed from: C */
    private boolean f15080C;

    /* JADX INFO: renamed from: D */
    private boolean f15081D;

    /* JADX INFO: renamed from: p */
    final View f15084p;

    /* JADX INFO: renamed from: q */
    private Runnable f15085q;

    /* JADX INFO: renamed from: t */
    private int f15088t;

    /* JADX INFO: renamed from: u */
    private int f15089u;

    /* JADX INFO: renamed from: y */
    private boolean f15093y;

    /* JADX INFO: renamed from: z */
    boolean f15094z;

    /* JADX INFO: renamed from: n */
    final a f15082n = new a();

    /* JADX INFO: renamed from: o */
    private final Interpolator f15083o = new AccelerateInterpolator();

    /* JADX INFO: renamed from: r */
    private float[] f15086r = {0.0f, 0.0f};

    /* JADX INFO: renamed from: s */
    private float[] f15087s = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: v */
    private float[] f15090v = {0.0f, 0.0f};

    /* JADX INFO: renamed from: w */
    private float[] f15091w = {0.0f, 0.0f};

    /* JADX INFO: renamed from: x */
    private float[] f15092x = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        private int f15095a;

        /* JADX INFO: renamed from: b */
        private int f15096b;

        /* JADX INFO: renamed from: c */
        private float f15097c;

        /* JADX INFO: renamed from: d */
        private float f15098d;

        /* JADX INFO: renamed from: j */
        private float f15104j;

        /* JADX INFO: renamed from: k */
        private int f15105k;

        /* JADX INFO: renamed from: e */
        private long f15099e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i */
        private long f15103i = -1;

        /* JADX INFO: renamed from: f */
        private long f15100f = 0;

        /* JADX INFO: renamed from: g */
        private int f15101g = 0;

        /* JADX INFO: renamed from: h */
        private int f15102h = 0;

        a() {
        }

        /* JADX INFO: renamed from: e */
        private float m15949e(long j8) {
            long j9 = this.f15099e;
            if (j8 < j9) {
                return 0.0f;
            }
            long j10 = this.f15103i;
            if (j10 < 0 || j8 < j10) {
                return AbstractViewOnTouchListenerC3480a.m15928e((j8 - j9) / this.f15095a, 0.0f, 1.0f) * 0.5f;
            }
            float f9 = this.f15104j;
            return (1.0f - f9) + (f9 * AbstractViewOnTouchListenerC3480a.m15928e((j8 - j10) / this.f15105k, 0.0f, 1.0f));
        }

        /* JADX INFO: renamed from: g */
        private float m15950g(float f9) {
            return ((-4.0f) * f9 * f9) + (f9 * 4.0f);
        }

        /* JADX INFO: renamed from: a */
        public void m15951a() {
            if (this.f15100f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fM15950g = m15950g(m15949e(jCurrentAnimationTimeMillis));
            long j8 = jCurrentAnimationTimeMillis - this.f15100f;
            this.f15100f = jCurrentAnimationTimeMillis;
            float f9 = j8 * fM15950g;
            this.f15101g = (int) (this.f15097c * f9);
            this.f15102h = (int) (f9 * this.f15098d);
        }

        /* JADX INFO: renamed from: b */
        public int m15952b() {
            return this.f15101g;
        }

        /* JADX INFO: renamed from: c */
        public int m15953c() {
            return this.f15102h;
        }

        /* JADX INFO: renamed from: d */
        public int m15954d() {
            float f9 = this.f15097c;
            return (int) (f9 / Math.abs(f9));
        }

        /* JADX INFO: renamed from: f */
        public int m15955f() {
            float f9 = this.f15098d;
            return (int) (f9 / Math.abs(f9));
        }

        /* JADX INFO: renamed from: h */
        public boolean m15956h() {
            return this.f15103i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f15103i + ((long) this.f15105k);
        }

        /* JADX INFO: renamed from: i */
        public void m15957i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f15105k = AbstractViewOnTouchListenerC3480a.m15929f((int) (jCurrentAnimationTimeMillis - this.f15099e), 0, this.f15096b);
            this.f15104j = m15949e(jCurrentAnimationTimeMillis);
            this.f15103i = jCurrentAnimationTimeMillis;
        }

        /* JADX INFO: renamed from: j */
        public void m15958j(int i8) {
            this.f15096b = i8;
        }

        /* JADX INFO: renamed from: k */
        public void m15959k(int i8) {
            this.f15095a = i8;
        }

        /* JADX INFO: renamed from: l */
        public void m15960l(float f9, float f10) {
            this.f15097c = f9;
            this.f15098d = f10;
        }

        /* JADX INFO: renamed from: m */
        public void m15961m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f15099e = jCurrentAnimationTimeMillis;
            this.f15103i = -1L;
            this.f15100f = jCurrentAnimationTimeMillis;
            this.f15104j = 0.5f;
            this.f15101g = 0;
            this.f15102h = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC3480a abstractViewOnTouchListenerC3480a = AbstractViewOnTouchListenerC3480a.this;
            if (abstractViewOnTouchListenerC3480a.f15079B) {
                if (abstractViewOnTouchListenerC3480a.f15094z) {
                    abstractViewOnTouchListenerC3480a.f15094z = false;
                    abstractViewOnTouchListenerC3480a.f15082n.m15961m();
                }
                a aVar = AbstractViewOnTouchListenerC3480a.this.f15082n;
                if (aVar.m15956h() || !AbstractViewOnTouchListenerC3480a.this.m15948u()) {
                    AbstractViewOnTouchListenerC3480a.this.f15079B = false;
                    return;
                }
                AbstractViewOnTouchListenerC3480a abstractViewOnTouchListenerC3480a2 = AbstractViewOnTouchListenerC3480a.this;
                if (abstractViewOnTouchListenerC3480a2.f15078A) {
                    abstractViewOnTouchListenerC3480a2.f15078A = false;
                    abstractViewOnTouchListenerC3480a2.m15936c();
                }
                aVar.m15951a();
                AbstractViewOnTouchListenerC3480a.this.mo15937j(aVar.m15952b(), aVar.m15953c());
                AbstractC1883a0.m8979V(AbstractViewOnTouchListenerC3480a.this.f15084p, this);
            }
        }
    }

    public AbstractViewOnTouchListenerC3480a(View view) {
        this.f15084p = view;
        float f9 = Resources.getSystem().getDisplayMetrics().density;
        float f10 = (int) ((1575.0f * f9) + 0.5f);
        m15942o(f10, f10);
        float f11 = (int) ((f9 * 315.0f) + 0.5f);
        m15943p(f11, f11);
        m15939l(1);
        m15941n(Float.MAX_VALUE, Float.MAX_VALUE);
        m15946s(0.2f, 0.2f);
        m15947t(1.0f, 1.0f);
        m15938k(f15077E);
        m15945r(500);
        m15944q(500);
    }

    /* JADX INFO: renamed from: d */
    private float m15927d(int i8, float f9, float f10, float f11) {
        float fM15931h = m15931h(this.f15086r[i8], f10, this.f15087s[i8], f9);
        if (fM15931h == 0.0f) {
            return 0.0f;
        }
        float f12 = this.f15090v[i8];
        float f13 = this.f15091w[i8];
        float f14 = this.f15092x[i8];
        float f15 = f12 * f11;
        return fM15931h > 0.0f ? m15928e(fM15931h * f15, f13, f14) : -m15928e((-fM15931h) * f15, f13, f14);
    }

    /* JADX INFO: renamed from: e */
    static float m15928e(float f9, float f10, float f11) {
        if (f9 > f11) {
            return f11;
        }
        return f9 < f10 ? f10 : f9;
    }

    /* JADX INFO: renamed from: f */
    static int m15929f(int i8, int i9, int i10) {
        if (i8 > i10) {
            return i10;
        }
        return i8 < i9 ? i9 : i8;
    }

    /* JADX INFO: renamed from: g */
    private float m15930g(float f9, float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        int i8 = this.f15088t;
        if (i8 == 0 || i8 == 1) {
            if (f9 < f10) {
                if (f9 >= 0.0f) {
                    return 1.0f - (f9 / f10);
                }
                if (this.f15079B && i8 == 1) {
                    return 1.0f;
                }
            }
        } else if (i8 == 2 && f9 < 0.0f) {
            return f9 / (-f10);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: h */
    private float m15931h(float f9, float f10, float f11, float f12) {
        float interpolation;
        float fM15928e = m15928e(f9 * f10, 0.0f, f11);
        float fM15930g = m15930g(f10 - f12, fM15928e) - m15930g(f12, fM15928e);
        if (fM15930g < 0.0f) {
            interpolation = -this.f15083o.getInterpolation(-fM15930g);
        } else {
            if (fM15930g <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f15083o.getInterpolation(fM15930g);
        }
        return m15928e(interpolation, -1.0f, 1.0f);
    }

    /* JADX INFO: renamed from: i */
    private void m15932i() {
        if (this.f15094z) {
            this.f15079B = false;
        } else {
            this.f15082n.m15957i();
        }
    }

    /* JADX INFO: renamed from: v */
    private void m15933v() {
        int i8;
        if (this.f15085q == null) {
            this.f15085q = new b();
        }
        this.f15079B = true;
        this.f15094z = true;
        if (this.f15093y || (i8 = this.f15089u) <= 0) {
            this.f15085q.run();
        } else {
            AbstractC1883a0.m8980W(this.f15084p, this.f15085q, i8);
        }
        this.f15093y = true;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo15934a(int i8);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo15935b(int i8);

    /* JADX INFO: renamed from: c */
    void m15936c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f15084p.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo15937j(int i8, int i9);

    /* JADX INFO: renamed from: k */
    public AbstractViewOnTouchListenerC3480a m15938k(int i8) {
        this.f15089u = i8;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public AbstractViewOnTouchListenerC3480a m15939l(int i8) {
        this.f15088t = i8;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public AbstractViewOnTouchListenerC3480a m15940m(boolean z8) {
        if (this.f15080C && !z8) {
            m15932i();
        }
        this.f15080C = z8;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public AbstractViewOnTouchListenerC3480a m15941n(float f9, float f10) {
        float[] fArr = this.f15087s;
        fArr[0] = f9;
        fArr[1] = f10;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public AbstractViewOnTouchListenerC3480a m15942o(float f9, float f10) {
        float[] fArr = this.f15092x;
        fArr[0] = f9 / 1000.0f;
        fArr[1] = f10 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f15080C) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m15932i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m15932i();
                }
            }
            return !this.f15081D && this.f15079B;
        }
        this.f15078A = true;
        this.f15093y = false;
        this.f15082n.m15960l(m15927d(0, motionEvent.getX(), view.getWidth(), this.f15084p.getWidth()), m15927d(1, motionEvent.getY(), view.getHeight(), this.f15084p.getHeight()));
        if (!this.f15079B && m15948u()) {
            m15933v();
        }
        if (this.f15081D) {
        }
    }

    /* JADX INFO: renamed from: p */
    public AbstractViewOnTouchListenerC3480a m15943p(float f9, float f10) {
        float[] fArr = this.f15091w;
        fArr[0] = f9 / 1000.0f;
        fArr[1] = f10 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public AbstractViewOnTouchListenerC3480a m15944q(int i8) {
        this.f15082n.m15958j(i8);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public AbstractViewOnTouchListenerC3480a m15945r(int i8) {
        this.f15082n.m15959k(i8);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public AbstractViewOnTouchListenerC3480a m15946s(float f9, float f10) {
        float[] fArr = this.f15086r;
        fArr[0] = f9;
        fArr[1] = f10;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC3480a m15947t(float f9, float f10) {
        float[] fArr = this.f15090v;
        fArr[0] = f9 / 1000.0f;
        fArr[1] = f10 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: u */
    boolean m15948u() {
        a aVar = this.f15082n;
        int iM15955f = aVar.m15955f();
        int iM15954d = aVar.m15954d();
        if (iM15955f == 0 || !mo15935b(iM15955f)) {
            return iM15954d != 0 && mo15934a(iM15954d);
        }
        return true;
    }
}
