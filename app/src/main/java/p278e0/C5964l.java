package p278e0;

/* JADX INFO: renamed from: e0.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5964l {

    /* JADX INFO: renamed from: a */
    double f26574a;

    /* JADX INFO: renamed from: b */
    double f26575b;

    /* JADX INFO: renamed from: c */
    private boolean f26576c;

    /* JADX INFO: renamed from: d */
    private double f26577d;

    /* JADX INFO: renamed from: e */
    private double f26578e;

    /* JADX INFO: renamed from: f */
    private double f26579f;

    /* JADX INFO: renamed from: g */
    private double f26580g;

    /* JADX INFO: renamed from: h */
    private double f26581h;

    /* JADX INFO: renamed from: i */
    private double f26582i;

    /* JADX INFO: renamed from: j */
    private final AbstractC5960h.o f26583j;

    public C5964l() {
        this.f26574a = Math.sqrt(1500.0d);
        this.f26575b = 0.5d;
        this.f26576c = false;
        this.f26582i = Double.MAX_VALUE;
        this.f26583j = new AbstractC5960h.o();
    }

    /* JADX INFO: renamed from: d */
    private void m29959d() {
        if (this.f26576c) {
            return;
        }
        if (this.f26582i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d9 = this.f26575b;
        if (d9 > 1.0d) {
            double d10 = this.f26574a;
            this.f26579f = ((-d9) * d10) + (d10 * Math.sqrt((d9 * d9) - 1.0d));
            double d11 = this.f26575b;
            double d12 = this.f26574a;
            this.f26580g = ((-d11) * d12) - (d12 * Math.sqrt((d11 * d11) - 1.0d));
        } else if (d9 >= 0.0d && d9 < 1.0d) {
            this.f26581h = this.f26574a * Math.sqrt(1.0d - (d9 * d9));
        }
        this.f26576c = true;
    }

    /* JADX INFO: renamed from: a */
    public float m29960a() {
        return (float) this.f26575b;
    }

    /* JADX INFO: renamed from: b */
    public float m29961b() {
        return (float) this.f26582i;
    }

    /* JADX INFO: renamed from: c */
    public float m29962c() {
        double d9 = this.f26574a;
        return (float) (d9 * d9);
    }

    /* JADX INFO: renamed from: e */
    public boolean m29963e(float f9, float f10) {
        return ((double) Math.abs(f10)) < this.f26578e && ((double) Math.abs(f9 - m29961b())) < this.f26577d;
    }

    /* JADX INFO: renamed from: f */
    public C5964l m29964f(float f9) {
        if (f9 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f26575b = f9;
        this.f26576c = false;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C5964l m29965g(float f9) {
        this.f26582i = f9;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C5964l m29966h(float f9) {
        if (f9 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f26574a = Math.sqrt(f9);
        this.f26576c = false;
        return this;
    }

    /* JADX INFO: renamed from: i */
    void m29967i(double d9) {
        double dAbs = Math.abs(d9);
        this.f26577d = dAbs;
        this.f26578e = dAbs * 62.5d;
    }

    /* JADX INFO: renamed from: j */
    AbstractC5960h.o m29968j(double d9, double d10, long j8) {
        double dPow;
        double dCos;
        m29959d();
        double d11 = j8 / 1000.0d;
        double d12 = d9 - this.f26582i;
        double d13 = this.f26575b;
        if (d13 > 1.0d) {
            double d14 = this.f26580g;
            double d15 = this.f26579f;
            double d16 = d12 - (((d14 * d12) - d10) / (d14 - d15));
            double d17 = ((d12 * d14) - d10) / (d14 - d15);
            dPow = (Math.pow(2.718281828459045d, d14 * d11) * d16) + (Math.pow(2.718281828459045d, this.f26579f * d11) * d17);
            double d18 = this.f26580g;
            double dPow2 = d16 * d18 * Math.pow(2.718281828459045d, d18 * d11);
            double d19 = this.f26579f;
            dCos = dPow2 + (d17 * d19 * Math.pow(2.718281828459045d, d19 * d11));
        } else if (d13 == 1.0d) {
            double d20 = this.f26574a;
            double d21 = d10 + (d20 * d12);
            double d22 = d12 + (d21 * d11);
            dPow = Math.pow(2.718281828459045d, (-d20) * d11) * d22;
            double dPow3 = d22 * Math.pow(2.718281828459045d, (-this.f26574a) * d11);
            double d23 = this.f26574a;
            dCos = (d21 * Math.pow(2.718281828459045d, (-d23) * d11)) + (dPow3 * (-d23));
        } else {
            double d24 = 1.0d / this.f26581h;
            double d25 = this.f26574a;
            double d26 = d24 * ((d13 * d25 * d12) + d10);
            dPow = Math.pow(2.718281828459045d, (-d13) * d25 * d11) * ((Math.cos(this.f26581h * d11) * d12) + (Math.sin(this.f26581h * d11) * d26));
            double d27 = this.f26574a;
            double d28 = this.f26575b;
            double dPow4 = Math.pow(2.718281828459045d, (-d28) * d27 * d11);
            double d29 = this.f26581h;
            double dSin = (-d29) * d12 * Math.sin(d29 * d11);
            double d30 = this.f26581h;
            dCos = ((-d27) * dPow * d28) + (dPow4 * (dSin + (d26 * d30 * Math.cos(d30 * d11))));
        }
        AbstractC5960h.o oVar = this.f26583j;
        oVar.f26568a = (float) (dPow + this.f26582i);
        oVar.f26569b = (float) dCos;
        return oVar;
    }

    public C5964l(float f9) {
        this.f26574a = Math.sqrt(1500.0d);
        this.f26575b = 0.5d;
        this.f26576c = false;
        this.f26582i = Double.MAX_VALUE;
        this.f26583j = new AbstractC5960h.o();
        this.f26582i = f9;
    }
}
