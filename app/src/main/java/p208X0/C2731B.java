package p208X0;

import android.util.Range;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: X0.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2731B {

    /* JADX INFO: renamed from: a */
    private long f11440a;

    /* JADX INFO: renamed from: b */
    private long f11441b;

    /* JADX INFO: renamed from: c */
    private double f11442c;

    /* JADX INFO: renamed from: d */
    private Range f11443d;

    public C2731B(float f9) {
        AbstractC1315o.m5650d(f9 > 0.0f);
        Range range = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f9)));
        this.f11443d = range;
        this.f11442c = ((Double) range.getUpper()).doubleValue();
        this.f11440a = -9223372036854775807L;
        this.f11441b = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: a */
    private double m12845a(long j8, long j9) {
        long j10 = this.f11440a;
        if (j10 != -9223372036854775807L) {
            long j11 = this.f11441b;
            if (j11 != -9223372036854775807L && j8 != j10) {
                return (j9 - j11) / (j8 - j10);
            }
        }
        return ((Double) this.f11443d.getUpper()).doubleValue();
    }

    /* JADX INFO: renamed from: f */
    private void m12846f(double d9) {
        this.f11442c = (this.f11442c * 0.800000011920929d) + (d9 * 0.20000000298023224d);
    }

    /* JADX INFO: renamed from: b */
    public void m12847b(long j8, long j9) {
        AbstractC1315o.m5650d(j8 != -9223372036854775807L);
        AbstractC1315o.m5650d(j9 != -9223372036854775807L);
        m12846f(((Double) this.f11443d.clamp(Double.valueOf(m12845a(j8, j9)))).doubleValue());
        this.f11440a = j8;
        this.f11441b = j9;
    }

    /* JADX INFO: renamed from: c */
    public long m12848c(long j8) {
        long j9 = this.f11440a;
        if (j9 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (long) (this.f11441b + ((j8 - j9) * this.f11442c));
    }

    /* JADX INFO: renamed from: d */
    public void m12849d() {
        this.f11442c = ((Double) this.f11443d.getUpper()).doubleValue();
        this.f11440a = -9223372036854775807L;
        this.f11441b = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: e */
    public void m12850e(float f9) {
        AbstractC1315o.m5650d(f9 > 0.0f);
        this.f11443d = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f9)));
        m12849d();
    }
}
