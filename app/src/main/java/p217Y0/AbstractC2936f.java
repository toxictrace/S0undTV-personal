package p217Y0;

import java.util.ArrayList;
import java.util.zip.Inflater;
import p010B0.AbstractC0144e0;
import p010B0.C0115F;
import p010B0.C0118I;

/* JADX INFO: renamed from: Y0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC2936f {

    /* JADX INFO: renamed from: a */
    private static final double f12306a = Math.log(2.0d);

    /* JADX INFO: renamed from: a */
    public static C2935e m13640a(byte[] bArr, int i8) {
        ArrayList arrayListM13645f;
        C0118I c0118i = new C0118I(bArr);
        try {
            arrayListM13645f = m13642c(c0118i) ? m13645f(c0118i) : m13644e(c0118i);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListM13645f = null;
        }
        if (arrayListM13645f == null) {
            return null;
        }
        int size = arrayListM13645f.size();
        if (size == 1) {
            return new C2935e((C2935e.a) arrayListM13645f.get(0), i8);
        }
        if (size != 2) {
            return null;
        }
        return new C2935e((C2935e.a) arrayListM13645f.get(0), (C2935e.a) arrayListM13645f.get(1), i8);
    }

    /* JADX INFO: renamed from: b */
    private static int m13641b(int i8) {
        return (-(i8 & 1)) ^ (i8 >> 1);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m13642c(C0118I c0118i) {
        c0118i.m180j0(4);
        int iM142C = c0118i.m142C();
        c0118i.m179i0(0);
        return iM142C == 1886547818;
    }

    /* JADX INFO: renamed from: d */
    private static C2935e.a m13643d(C0118I c0118i) {
        int iM142C = c0118i.m142C();
        if (iM142C <= 0 || iM142C > 10000) {
            return null;
        }
        float[] fArr = new float[iM142C];
        for (int i8 = 0; i8 < iM142C; i8++) {
            fArr[i8] = c0118i.m141B();
        }
        int iM142C2 = c0118i.m142C();
        if (iM142C2 <= 0 || iM142C2 > 32000) {
            return null;
        }
        double d9 = 2.0d;
        int iCeil = (int) Math.ceil(Math.log(((double) iM142C) * 2.0d) / f12306a);
        C0115F c0115f = new C0115F(c0118i.m175g());
        c0115f.m123p(c0118i.m177h() * 8);
        float[] fArr2 = new float[iM142C2 * 5];
        int[] iArr = new int[5];
        int i9 = 0;
        for (int i10 = 0; i10 < iM142C2; i10++) {
            int i11 = 0;
            while (i11 < 5) {
                int iM13641b = iArr[i11] + m13641b(c0115f.m115h(iCeil));
                if (iM13641b >= iM142C || iM13641b < 0) {
                    return null;
                }
                fArr2[i9] = fArr[iM13641b];
                iArr[i11] = iM13641b;
                i11++;
                i9++;
            }
        }
        c0115f.m123p((c0115f.m112e() + 7) & (-8));
        int i12 = 32;
        int iM115h = c0115f.m115h(32);
        if (iM115h <= 0) {
            return null;
        }
        C2935e.b[] bVarArr = new C2935e.b[iM115h];
        int i13 = 0;
        while (i13 < iM115h) {
            int iM115h2 = c0115f.m115h(8);
            int iM115h3 = c0115f.m115h(8);
            int iM115h4 = c0115f.m115h(i12);
            if (iM115h4 <= 0 || iM115h4 > 128000) {
                return null;
            }
            int iCeil2 = (int) Math.ceil(Math.log(((double) iM142C2) * d9) / f12306a);
            float[] fArr3 = new float[iM115h4 * 3];
            float[] fArr4 = new float[iM115h4 * 2];
            int i14 = 0;
            int i15 = 0;
            while (i14 < iM115h4) {
                int iM13641b2 = i15 + m13641b(c0115f.m115h(iCeil2));
                if (iM13641b2 < 0 || iM13641b2 >= iM142C2) {
                    return null;
                }
                int i16 = i14 * 3;
                int i17 = iM13641b2 * 5;
                fArr3[i16] = fArr2[i17];
                fArr3[i16 + 1] = fArr2[i17 + 1];
                fArr3[i16 + 2] = fArr2[i17 + 2];
                int i18 = i14 * 2;
                fArr4[i18] = fArr2[i17 + 3];
                fArr4[i18 + 1] = fArr2[i17 + 4];
                i14++;
                i15 = iM13641b2;
            }
            bVarArr[i13] = new C2935e.b(iM115h2, fArr3, fArr4, iM115h3);
            i13++;
            i12 = 32;
            d9 = 2.0d;
        }
        return new C2935e.a(bVarArr);
    }

    /* JADX INFO: renamed from: e */
    private static ArrayList m13644e(C0118I c0118i) {
        if (c0118i.m159T() != 0) {
            return null;
        }
        c0118i.m180j0(7);
        int iM142C = c0118i.m142C();
        if (iM142C == 1684433976) {
            C0118I c0118i2 = new C0118I();
            Inflater inflater = new Inflater(true);
            try {
                if (!AbstractC0144e0.m335H0(c0118i, c0118i2, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                c0118i = c0118i2;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iM142C != 1918990112) {
            return null;
        }
        return m13646g(c0118i);
    }

    /* JADX INFO: renamed from: f */
    private static ArrayList m13645f(C0118I c0118i) {
        int iM142C;
        c0118i.m180j0(8);
        int iM177h = c0118i.m177h();
        int iM182l = c0118i.m182l();
        while (iM177h < iM182l && (iM142C = c0118i.m142C() + iM177h) > iM177h && iM142C <= iM182l) {
            int iM142C2 = c0118i.m142C();
            if (iM142C2 == 2037673328 || iM142C2 == 1836279920) {
                c0118i.m178h0(iM142C);
                return m13644e(c0118i);
            }
            c0118i.m179i0(iM142C);
            iM177h = iM142C;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private static ArrayList m13646g(C0118I c0118i) {
        ArrayList arrayList = new ArrayList();
        int iM177h = c0118i.m177h();
        int iM182l = c0118i.m182l();
        while (iM177h < iM182l) {
            int iM142C = c0118i.m142C() + iM177h;
            if (iM142C <= iM177h || iM142C > iM182l) {
                return null;
            }
            if (c0118i.m142C() == 1835365224) {
                C2935e.a aVarM13643d = m13643d(c0118i);
                if (aVarM13643d == null) {
                    return null;
                }
                arrayList.add(aVarM13643d);
            }
            c0118i.m179i0(iM142C);
            iM177h = iM142C;
        }
        return arrayList;
    }
}
