package p045F;

import p054G.AbstractC0577c;

/* JADX INFO: renamed from: F.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0436a {

    /* JADX INFO: renamed from: a */
    private final float f1773a;

    /* JADX INFO: renamed from: b */
    private final float f1774b;

    /* JADX INFO: renamed from: c */
    private final float f1775c;

    /* JADX INFO: renamed from: d */
    private final float f1776d;

    /* JADX INFO: renamed from: e */
    private final float f1777e;

    /* JADX INFO: renamed from: f */
    private final float f1778f;

    /* JADX INFO: renamed from: g */
    private final float f1779g;

    /* JADX INFO: renamed from: h */
    private final float f1780h;

    /* JADX INFO: renamed from: i */
    private final float f1781i;

    C0436a(float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.f1773a = f9;
        this.f1774b = f10;
        this.f1775c = f11;
        this.f1776d = f12;
        this.f1777e = f13;
        this.f1778f = f14;
        this.f1779g = f15;
        this.f1780h = f16;
        this.f1781i = f17;
    }

    /* JADX INFO: renamed from: b */
    private static C0436a m1987b(float f9, float f10, float f11) {
        float f12 = 100.0f;
        float f13 = 1000.0f;
        float f14 = 0.0f;
        C0436a c0436a = null;
        float f15 = 1000.0f;
        while (Math.abs(f14 - f12) > 0.01f) {
            float f16 = ((f12 - f14) / 2.0f) + f14;
            int iM2002p = m1990e(f16, f10, f9).m2002p();
            float fM2004b = AbstractC0437b.m2004b(iM2002p);
            float fAbs = Math.abs(f11 - fM2004b);
            if (fAbs < 0.2f) {
                C0436a c0436aM1988c = m1988c(iM2002p);
                float fM1994a = c0436aM1988c.m1994a(m1990e(c0436aM1988c.m1999k(), c0436aM1988c.m1997i(), f9));
                if (fM1994a <= 1.0f) {
                    c0436a = c0436aM1988c;
                    f13 = fAbs;
                    f15 = fM1994a;
                }
            }
            if (f13 == 0.0f && f15 == 0.0f) {
                return c0436a;
            }
            if (fM2004b < f11) {
                f14 = f16;
            } else {
                f12 = f16;
            }
        }
        return c0436a;
    }

    /* JADX INFO: renamed from: c */
    static C0436a m1988c(int i8) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        m1989d(i8, C0450o.f1815k, fArr, fArr2);
        return new C0436a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    /* JADX INFO: renamed from: d */
    static void m1989d(int i8, C0450o c0450o, float[] fArr, float[] fArr2) {
        AbstractC0437b.m2008f(i8, fArr2);
        float[][] fArr3 = AbstractC0437b.f1782a;
        float f9 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f10 = fArr4[0] * f9;
        float f11 = fArr2[1];
        float f12 = f10 + (fArr4[1] * f11);
        float f13 = fArr2[2];
        float f14 = f12 + (fArr4[2] * f13);
        float[] fArr5 = fArr3[1];
        float f15 = (fArr5[0] * f9) + (fArr5[1] * f11) + (fArr5[2] * f13);
        float[] fArr6 = fArr3[2];
        float f16 = (f9 * fArr6[0]) + (f11 * fArr6[1]) + (f13 * fArr6[2]);
        float f17 = c0450o.m2108i()[0] * f14;
        float f18 = c0450o.m2108i()[1] * f15;
        float f19 = c0450o.m2108i()[2] * f16;
        float fPow = (float) Math.pow(((double) (c0450o.m2102c() * Math.abs(f17))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (c0450o.m2102c() * Math.abs(f18))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (c0450o.m2102c() * Math.abs(f19))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f17) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f18) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f19) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d9 = fSignum3;
        float f20 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d9)) / 11.0f;
        float f21 = ((float) (((double) (fSignum + fSignum2)) - (d9 * 2.0d))) / 9.0f;
        float f22 = fSignum2 * 20.0f;
        float f23 = (((fSignum * 20.0f) + f22) + (21.0f * fSignum3)) / 20.0f;
        float f24 = (((fSignum * 40.0f) + f22) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f21, f20)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f25 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f24 * c0450o.m2105f()) / c0450o.m2100a(), c0450o.m2101b() * c0450o.m2109j())) * 100.0f;
        float fM2101b = (4.0f / c0450o.m2101b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (c0450o.m2100a() + 4.0f) * c0450o.m2103d();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, c0450o.m2104e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c0450o.m2106g()) * c0450o.m2107h()) * ((float) Math.sqrt((f20 * f20) + (f21 * f21)))) / (f23 + 0.305f), 0.9d));
        float fSqrt = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float fM2103d = c0450o.m2103d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((fPow5 * c0450o.m2101b()) / (c0450o.m2100a() + 4.0f))) * 50.0f;
        float f26 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fM2103d) + 1.0f)) * 43.85965f;
        double d10 = f25;
        float fCos = ((float) Math.cos(d10)) * fLog;
        float fSin = fLog * ((float) Math.sin(d10));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fM2101b;
            fArr[2] = fM2103d;
            fArr[3] = fSqrt2;
            fArr[4] = f26;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    /* JADX INFO: renamed from: e */
    private static C0436a m1990e(float f9, float f10, float f11) {
        return m1991f(f9, f10, f11, C0450o.f1815k);
    }

    /* JADX INFO: renamed from: f */
    private static C0436a m1991f(float f9, float f10, float f11, C0450o c0450o) {
        double d9 = ((double) f9) / 100.0d;
        float fM2101b = (4.0f / c0450o.m2101b()) * ((float) Math.sqrt(d9)) * (c0450o.m2100a() + 4.0f) * c0450o.m2103d();
        float fM2103d = c0450o.m2103d() * f10;
        float fSqrt = ((float) Math.sqrt(((f10 / ((float) Math.sqrt(d9))) * c0450o.m2101b()) / (c0450o.m2100a() + 4.0f))) * 50.0f;
        float f12 = (1.7f * f9) / ((0.007f * f9) + 1.0f);
        float fLog = ((float) Math.log((((double) fM2103d) * 0.0228d) + 1.0d)) * 43.85965f;
        double d10 = (3.1415927f * f11) / 180.0f;
        return new C0436a(f11, f10, f9, fM2101b, fM2103d, fSqrt, f12, ((float) Math.cos(d10)) * fLog, fLog * ((float) Math.sin(d10)));
    }

    /* JADX INFO: renamed from: m */
    public static int m1992m(float f9, float f10, float f11) {
        return m1993n(f9, f10, f11, C0450o.f1815k);
    }

    /* JADX INFO: renamed from: n */
    static int m1993n(float f9, float f10, float f11, C0450o c0450o) {
        if (f10 < 1.0d || Math.round(f11) <= 0.0d || Math.round(f11) >= 100.0d) {
            return AbstractC0437b.m2003a(f11);
        }
        float fMin = f9 < 0.0f ? 0.0f : Math.min(360.0f, f9);
        C0436a c0436a = null;
        boolean z8 = true;
        float f12 = 0.0f;
        float f13 = f10;
        while (Math.abs(f12 - f10) >= 0.4f) {
            C0436a c0436aM1987b = m1987b(fMin, f13, f11);
            if (!z8) {
                if (c0436aM1987b == null) {
                    f10 = f13;
                } else {
                    f12 = f13;
                    c0436a = c0436aM1987b;
                }
                f13 = ((f10 - f12) / 2.0f) + f12;
            } else {
                if (c0436aM1987b != null) {
                    return c0436aM1987b.m2001o(c0450o);
                }
                f13 = ((f10 - f12) / 2.0f) + f12;
                z8 = false;
            }
        }
        return c0436a == null ? AbstractC0437b.m2003a(f11) : c0436a.m2001o(c0450o);
    }

    /* JADX INFO: renamed from: a */
    float m1994a(C0436a c0436a) {
        float fM2000l = m2000l() - c0436a.m2000l();
        float fM1995g = m1995g() - c0436a.m1995g();
        float fM1996h = m1996h() - c0436a.m1996h();
        return (float) (Math.pow(Math.sqrt((fM2000l * fM2000l) + (fM1995g * fM1995g) + (fM1996h * fM1996h)), 0.63d) * 1.41d);
    }

    /* JADX INFO: renamed from: g */
    float m1995g() {
        return this.f1780h;
    }

    /* JADX INFO: renamed from: h */
    float m1996h() {
        return this.f1781i;
    }

    /* JADX INFO: renamed from: i */
    float m1997i() {
        return this.f1774b;
    }

    /* JADX INFO: renamed from: j */
    float m1998j() {
        return this.f1773a;
    }

    /* JADX INFO: renamed from: k */
    float m1999k() {
        return this.f1775c;
    }

    /* JADX INFO: renamed from: l */
    float m2000l() {
        return this.f1779g;
    }

    /* JADX INFO: renamed from: o */
    int m2001o(C0450o c0450o) {
        float fPow = (float) Math.pow(((double) ((((double) m1997i()) == 0.0d || ((double) m1999k()) == 0.0d) ? 0.0f : m1997i() / ((float) Math.sqrt(((double) m1999k()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, c0450o.m2104e()), 0.73d), 1.1111111111111112d);
        double dM1998j = (m1998j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dM1998j) + 3.8d)) * 0.25f;
        float fM2100a = c0450o.m2100a() * ((float) Math.pow(((double) m1999k()) / 100.0d, (1.0d / ((double) c0450o.m2101b())) / ((double) c0450o.m2109j())));
        float fM2106g = fCos * 3846.1538f * c0450o.m2106g() * c0450o.m2107h();
        float fM2105f = fM2100a / c0450o.m2105f();
        float fSin = (float) Math.sin(dM1998j);
        float fCos2 = (float) Math.cos(dM1998j);
        float f9 = (((0.305f + fM2105f) * 23.0f) * fPow) / (((fM2106g * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f10 = fCos2 * f9;
        float f11 = f9 * fSin;
        float f12 = fM2105f * 460.0f;
        float f13 = (((451.0f * f10) + f12) + (288.0f * f11)) / 1403.0f;
        float f14 = ((f12 - (891.0f * f10)) - (261.0f * f11)) / 1403.0f;
        float f15 = ((f12 - (f10 * 220.0f)) - (f11 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f13) * (100.0f / c0450o.m2102c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f13)) * 27.13d) / (400.0d - ((double) Math.abs(f13)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f14) * (100.0f / c0450o.m2102c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f14)) * 27.13d) / (400.0d - ((double) Math.abs(f14)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f15) * (100.0f / c0450o.m2102c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f15)) * 27.13d) / (400.0d - ((double) Math.abs(f15)))), 2.380952380952381d));
        float f16 = fSignum / c0450o.m2108i()[0];
        float f17 = fSignum2 / c0450o.m2108i()[1];
        float f18 = fSignum3 / c0450o.m2108i()[2];
        float[][] fArr = AbstractC0437b.f1783b;
        float[] fArr2 = fArr[0];
        float f19 = (fArr2[0] * f16) + (fArr2[1] * f17) + (fArr2[2] * f18);
        float[] fArr3 = fArr[1];
        float f20 = (fArr3[0] * f16) + (fArr3[1] * f17) + (fArr3[2] * f18);
        float[] fArr4 = fArr[2];
        return AbstractC0577c.m2704c(f19, f20, (f16 * fArr4[0]) + (f17 * fArr4[1]) + (f18 * fArr4[2]));
    }

    /* JADX INFO: renamed from: p */
    int m2002p() {
        return m2001o(C0450o.f1815k);
    }
}
