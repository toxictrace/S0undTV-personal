package p084J2;

import android.view.Choreographer;
import p447w2.AbstractC7694e;
import p447w2.C7698i;

/* JADX INFO: renamed from: J2.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ChoreographerFrameCallbackC1271j extends AbstractC1264c implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: y */
    private C7698i f5077y;

    /* JADX INFO: renamed from: q */
    private float f5069q = 1.0f;

    /* JADX INFO: renamed from: r */
    private boolean f5070r = false;

    /* JADX INFO: renamed from: s */
    private long f5071s = 0;

    /* JADX INFO: renamed from: t */
    private float f5072t = 0.0f;

    /* JADX INFO: renamed from: u */
    private float f5073u = 0.0f;

    /* JADX INFO: renamed from: v */
    private int f5074v = 0;

    /* JADX INFO: renamed from: w */
    private float f5075w = -2.1474836E9f;

    /* JADX INFO: renamed from: x */
    private float f5076x = 2.1474836E9f;

    /* JADX INFO: renamed from: z */
    protected boolean f5078z = false;

    /* JADX INFO: renamed from: A */
    private boolean f5068A = false;

    /* JADX INFO: renamed from: L */
    private void m5465L() {
        if (this.f5077y == null) {
            return;
        }
        float f9 = this.f5073u;
        if (f9 < this.f5075w || f9 > this.f5076x) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f5075w), Float.valueOf(this.f5076x), Float.valueOf(this.f5073u)));
        }
    }

    /* JADX INFO: renamed from: i */
    private void m5466i(float f9) {
        if (this.f5068A && this.f5072t == f9) {
            return;
        }
        m5439h();
    }

    /* JADX INFO: renamed from: q */
    private float m5467q() {
        C7698i c7698i = this.f5077y;
        if (c7698i == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c7698i.m35388i()) / Math.abs(this.f5069q);
    }

    /* JADX INFO: renamed from: w */
    private boolean m5468w() {
        return m5486u() < 0.0f;
    }

    /* JADX INFO: renamed from: A */
    protected void m5469A() {
        m5470B(true);
    }

    /* JADX INFO: renamed from: B */
    protected void m5470B(boolean z8) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z8) {
            this.f5078z = false;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m5471C() {
        this.f5078z = true;
        m5489z();
        this.f5071s = 0L;
        if (m5468w() && m5483p() == m5485t()) {
            m5474F(m5484s());
        } else if (!m5468w() && m5483p() == m5484s()) {
            m5474F(m5485t());
        }
        m5437e();
    }

    /* JADX INFO: renamed from: D */
    public void m5472D() {
        m5478J(-m5486u());
    }

    /* JADX INFO: renamed from: E */
    public void m5473E(C7698i c7698i) {
        boolean z8 = this.f5077y == null;
        this.f5077y = c7698i;
        if (z8) {
            m5476H(Math.max(this.f5075w, c7698i.m35395p()), Math.min(this.f5076x, c7698i.m35385f()));
        } else {
            m5476H((int) c7698i.m35395p(), (int) c7698i.m35385f());
        }
        float f9 = this.f5073u;
        this.f5073u = 0.0f;
        this.f5072t = 0.0f;
        m5474F((int) f9);
        m5439h();
    }

    /* JADX INFO: renamed from: F */
    public void m5474F(float f9) {
        if (this.f5072t == f9) {
            return;
        }
        float fM5492b = AbstractC1273l.m5492b(f9, m5485t(), m5484s());
        this.f5072t = fM5492b;
        if (this.f5068A) {
            fM5492b = (float) Math.floor(fM5492b);
        }
        this.f5073u = fM5492b;
        this.f5071s = 0L;
        m5439h();
    }

    /* JADX INFO: renamed from: G */
    public void m5475G(float f9) {
        m5476H(this.f5075w, f9);
    }

    /* JADX INFO: renamed from: H */
    public void m5476H(float f9, float f10) {
        if (f9 > f10) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f9), Float.valueOf(f10)));
        }
        C7698i c7698i = this.f5077y;
        float fM35395p = c7698i == null ? -3.4028235E38f : c7698i.m35395p();
        C7698i c7698i2 = this.f5077y;
        float fM35385f = c7698i2 == null ? Float.MAX_VALUE : c7698i2.m35385f();
        float fM5492b = AbstractC1273l.m5492b(f9, fM35395p, fM35385f);
        float fM5492b2 = AbstractC1273l.m5492b(f10, fM35395p, fM35385f);
        if (fM5492b == this.f5075w && fM5492b2 == this.f5076x) {
            return;
        }
        this.f5075w = fM5492b;
        this.f5076x = fM5492b2;
        m5474F((int) AbstractC1273l.m5492b(this.f5073u, fM5492b, fM5492b2));
    }

    /* JADX INFO: renamed from: I */
    public void m5477I(int i8) {
        m5476H(i8, (int) this.f5076x);
    }

    /* JADX INFO: renamed from: J */
    public void m5478J(float f9) {
        this.f5069q = f9;
    }

    /* JADX INFO: renamed from: K */
    public void m5479K(boolean z8) {
        this.f5068A = z8;
    }

    @Override // p084J2.AbstractC1264c
    /* JADX INFO: renamed from: a */
    void mo5433a() {
        super.mo5433a();
        m5434b(m5468w());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        mo5433a();
        m5469A();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j8) {
        m5489z();
        if (this.f5077y == null || !isRunning()) {
            return;
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("LottieValueAnimator#doFrame");
        }
        long j9 = this.f5071s;
        float fM5467q = (j9 != 0 ? j8 - j9 : 0L) / m5467q();
        float f9 = this.f5072t;
        if (m5468w()) {
            fM5467q = -fM5467q;
        }
        float f10 = f9 + fM5467q;
        boolean zM5494d = AbstractC1273l.m5494d(f10, m5485t(), m5484s());
        float f11 = this.f5072t;
        float fM5492b = AbstractC1273l.m5492b(f10, m5485t(), m5484s());
        this.f5072t = fM5492b;
        if (this.f5068A) {
            fM5492b = (float) Math.floor(fM5492b);
        }
        this.f5073u = fM5492b;
        this.f5071s = j8;
        if (zM5494d) {
            m5466i(f11);
        } else if (getRepeatCount() == -1 || this.f5074v < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f5070r = !this.f5070r;
                m5472D();
            } else {
                float fM5484s = m5468w() ? m5484s() : m5485t();
                this.f5072t = fM5484s;
                this.f5073u = fM5484s;
            }
            this.f5071s = j8;
            m5466i(f11);
            m5436d();
            this.f5074v++;
        } else {
            float fM5485t = this.f5069q < 0.0f ? m5485t() : m5484s();
            this.f5072t = fM5485t;
            this.f5073u = fM5485t;
            m5469A();
            m5466i(f11);
            m5434b(m5468w());
        }
        m5465L();
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fM5485t;
        float fM5484s;
        float fM5485t2;
        if (this.f5077y == null) {
            return 0.0f;
        }
        if (m5468w()) {
            fM5485t = m5484s() - this.f5073u;
            fM5484s = m5484s();
            fM5485t2 = m5485t();
        } else {
            fM5485t = this.f5073u - m5485t();
            fM5484s = m5484s();
            fM5485t2 = m5485t();
        }
        return fM5485t / (fM5484s - fM5485t2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m5482o());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C7698i c7698i = this.f5077y;
        if (c7698i == null) {
            return 0L;
        }
        return (long) c7698i.m35383d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f5078z;
    }

    /* JADX INFO: renamed from: j */
    public void m5480j() {
        this.f5077y = null;
        this.f5075w = -2.1474836E9f;
        this.f5076x = 2.1474836E9f;
    }

    /* JADX INFO: renamed from: l */
    public void m5481l() {
        m5469A();
        m5434b(m5468w());
    }

    /* JADX INFO: renamed from: o */
    public float m5482o() {
        C7698i c7698i = this.f5077y;
        if (c7698i == null) {
            return 0.0f;
        }
        return (this.f5073u - c7698i.m35395p()) / (this.f5077y.m35385f() - this.f5077y.m35395p());
    }

    /* JADX INFO: renamed from: p */
    public float m5483p() {
        return this.f5073u;
    }

    /* JADX INFO: renamed from: s */
    public float m5484s() {
        C7698i c7698i = this.f5077y;
        if (c7698i == null) {
            return 0.0f;
        }
        float f9 = this.f5076x;
        return f9 == 2.1474836E9f ? c7698i.m35385f() : f9;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i8) {
        super.setRepeatMode(i8);
        if (i8 == 2 || !this.f5070r) {
            return;
        }
        this.f5070r = false;
        m5472D();
    }

    /* JADX INFO: renamed from: t */
    public float m5485t() {
        C7698i c7698i = this.f5077y;
        if (c7698i == null) {
            return 0.0f;
        }
        float f9 = this.f5075w;
        return f9 == -2.1474836E9f ? c7698i.m35395p() : f9;
    }

    /* JADX INFO: renamed from: u */
    public float m5486u() {
        return this.f5069q;
    }

    /* JADX INFO: renamed from: x */
    public void m5487x() {
        m5469A();
        m5435c();
    }

    /* JADX INFO: renamed from: y */
    public void m5488y() {
        this.f5078z = true;
        m5438g(m5468w());
        m5474F((int) (m5468w() ? m5484s() : m5485t()));
        this.f5071s = 0L;
        this.f5074v = 0;
        m5489z();
    }

    /* JADX INFO: renamed from: z */
    protected void m5489z() {
        if (isRunning()) {
            m5470B(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
