package p040E3;

import android.graphics.Paint;
import p049F3.C0483b;
import p049F3.C0486e;
import p049F3.C0487f;
import p049F3.C0488g;
import p305g7.AbstractC6232n;
import p448w3.AbstractC7716a;

/* JADX INFO: renamed from: E3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0396a extends AbstractC0405j {

    /* JADX INFO: renamed from: b */
    private final C0486e f1618b;

    /* JADX INFO: renamed from: c */
    private final AbstractC7716a f1619c;

    /* JADX INFO: renamed from: d */
    private final Paint f1620d;

    /* JADX INFO: renamed from: e */
    private final Paint f1621e;

    /* JADX INFO: renamed from: f */
    private final Paint f1622f;

    /* JADX INFO: renamed from: g */
    private final Paint f1623g;

    /* JADX INFO: renamed from: h */
    private final C0483b f1624h;

    /* JADX INFO: renamed from: i */
    private final C0483b f1625i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0396a(C0488g c0488g, C0486e c0486e, AbstractC7716a abstractC7716a) {
        super(c0488g);
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
        AbstractC6232n.m31003e(abstractC7716a, "axis");
        this.f1618b = c0486e;
        this.f1619c = abstractC7716a;
        this.f1620d = new Paint(1);
        Paint paint = new Paint();
        paint.setColor(-7829368);
        paint.setStrokeWidth(1.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setAlpha(90);
        this.f1621e = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-16777216);
        paint2.setStrokeWidth(1.0f);
        paint2.setStyle(style);
        this.f1622f = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        this.f1623g = paint3;
        this.f1624h = new C0483b(0.0d, 0.0d);
        this.f1625i = new C0483b(0.0d, 0.0d);
    }

    /* JADX INFO: renamed from: b */
    public void mo1782b(float f9, float f10, boolean z8) {
        C0486e c0486e = this.f1618b;
        if (c0486e != null && m1863a().m2431o() > 10.0f && !m1863a().m2401G()) {
            C0483b c0483b = this.f1624h;
            C0483b c0483b2 = this.f1625i;
            c0486e.m2365c(m1863a().m2427k(), m1863a().m2430n(), c0483b);
            c0486e.m2365c(m1863a().m2427k(), m1863a().m2424h(), c0483b2);
            if (z8) {
                f9 = (float) c0483b.f2071q;
                f10 = (float) c0483b2.f2071q;
            } else {
                float f11 = (float) c0483b2.f2071q;
                f10 = (float) c0483b.f2071q;
                f9 = f11;
            }
        }
        mo1783c(f9, f10);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0144  */
    /* JADX WARN: Code duplicated, block: B:67:0x014e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0152  */
    /* JADX WARN: Code duplicated, block: B:92:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r3v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9, types: [int] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v8, types: [int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: c */
    protected void mo1783c(float f9, float f10) {
        int i8;
        int i9;
        int i10;
        float f11 = f9;
        int iM35451D = this.f1619c.m35451D();
        double dAbs = Math.abs(f10 - f11);
        if (iM35451D == 0 || dAbs <= 0.0d || Double.isInfinite(dAbs)) {
            this.f1619c.m35472Y(new float[0]);
            this.f1619c.m35467T(new float[0]);
            this.f1619c.m35473Z(0);
            return;
        }
        C0487f c0487f = C0487f.f2093a;
        double dM2393v = c0487f.m2393v(dAbs / ((double) iM35451D));
        if (this.f1619c.m35464Q() && dM2393v < this.f1619c.m35491z()) {
            dM2393v = this.f1619c.m35491z();
        }
        double dMo1791k = mo1791k(dAbs);
        ?? r17 = 1;
        if (dM2393v < dMo1791k) {
            double dM2393v2 = c0487f.m2393v(Math.pow(10.0d, (int) Math.log10(dMo1791k)));
            double dM2393v3 = c0487f.m2393v(dMo1791k);
            if (dM2393v3 < dMo1791k) {
                dM2393v3 = ((double) (((int) (dMo1791k / dM2393v2)) + 1)) * dM2393v2;
            }
            dM2393v = dM2393v3;
        }
        double dM2393v4 = c0487f.m2393v(Math.pow(10.0d, (int) Math.log10(dM2393v)));
        if (((int) (dM2393v / dM2393v4)) > 5) {
            double d9 = dM2393v4 * 10.0d;
            if (Math.floor(d9) != 0.0d) {
                dM2393v = Math.floor(d9);
            }
        }
        boolean zM35457J = this.f1619c.m35457J();
        if (this.f1619c.m35463P()) {
            double d10 = ((float) dAbs) / (iM35451D - 1);
            if (!this.f1619c.m35464Q() || d10 >= this.f1619c.m35491z()) {
                dM2393v = d10;
                i10 = iM35451D;
            } else {
                double dM35491z = this.f1619c.m35491z();
                dM2393v = dM35491z;
                i10 = ((int) (dAbs / dM35491z)) + 1;
            }
            this.f1619c.m35473Z(i10);
            if (this.f1619c.m35488w().length < i10) {
                this.f1619c.m35472Y(new float[i10]);
            }
            for (int i11 = 0; i11 < i10; i11++) {
                this.f1619c.m35488w()[i11] = f11;
                f11 += (float) dM2393v;
            }
        } else {
            double dCeil = dM2393v == 0.0d ? 0.0d : Math.ceil(((double) f11) / dM2393v) * dM2393v;
            if (this.f1619c.m35457J()) {
                dCeil -= dM2393v;
            }
            double dM2391t = dM2393v == 0.0d ? 0.0d : c0487f.m2391t(Math.floor(((double) f10) / dM2393v) * dM2393v);
            if (dM2393v == 0.0d || dM2391t == dCeil) {
                i8 = zM35457J;
                i8 = zM35457J;
                if (dM2391t == dCeil && !zM35457J) {
                }
                this.f1619c.m35473Z(i8);
                if (this.f1619c.m35488w().length < i8) {
                    this.f1619c.m35472Y(new float[i8]);
                }
                for (i9 = 0; i9 < i8; i9++) {
                    if (dCeil == 0.0d) {
                        dCeil = 0.0d;
                    }
                    this.f1619c.m35488w()[i9] = (float) dCeil;
                    dCeil += dM2393v;
                }
                i10 = i8;
            } else {
                r17 = zM35457J;
                double d11 = dCeil;
                while (d11 <= dM2391t) {
                    d11 += dM2393v;
                    r17 = (r17 == true ? 1 : 0) + 1;
                }
            }
            i8 = r17;
            this.f1619c.m35473Z(i8);
            if (this.f1619c.m35488w().length < i8) {
                this.f1619c.m35472Y(new float[i8]);
            }
            while (i9 < i8) {
                if (dCeil == 0.0d) {
                    dCeil = 0.0d;
                }
                this.f1619c.m35488w()[i9] = (float) dCeil;
                dCeil += dM2393v;
            }
            i10 = i8;
        }
        this.f1619c.m35468U(dM2393v < 1.0d ? (int) Math.ceil(-Math.log10(dM2393v)) : 0);
        if (this.f1619c.m35457J()) {
            if (this.f1619c.m35487v().length < i10) {
                this.f1619c.m35467T(new float[i10]);
            }
            float f12 = ((float) dM2393v) / 2.0f;
            for (int i12 = 0; i12 < i10; i12++) {
                this.f1619c.m35487v()[i12] = this.f1619c.m35488w()[i12] + f12;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected final AbstractC7716a m1784d() {
        return this.f1619c;
    }

    /* JADX INFO: renamed from: e */
    protected final C0483b m1785e() {
        return this.f1624h;
    }

    /* JADX INFO: renamed from: f */
    protected final C0483b m1786f() {
        return this.f1625i;
    }

    /* JADX INFO: renamed from: g */
    public final Paint m1787g() {
        return this.f1620d;
    }

    /* JADX INFO: renamed from: h */
    public final Paint m1788h() {
        return this.f1622f;
    }

    /* JADX INFO: renamed from: i */
    public final Paint m1789i() {
        return this.f1621e;
    }

    /* JADX INFO: renamed from: j */
    public final C0486e m1790j() {
        return this.f1618b;
    }

    /* JADX INFO: renamed from: k */
    protected double mo1791k(double d9) {
        return 0.0d;
    }
}
