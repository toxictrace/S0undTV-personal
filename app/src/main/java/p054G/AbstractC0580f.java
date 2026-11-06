package p054G;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: renamed from: G.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0580f {

    /* JADX INFO: renamed from: G.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        int f2450a;

        /* JADX INFO: renamed from: b */
        boolean f2451b;

        a() {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m2728a(ArrayList arrayList, char c9, float[] fArr) {
        arrayList.add(new b(c9, fArr));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2729b(b[] bVarArr, b[] bVarArr2) {
        if (bVarArr == null || bVarArr2 == null || bVarArr.length != bVarArr2.length) {
            return false;
        }
        for (int i8 = 0; i8 < bVarArr.length; i8++) {
            if (bVarArr[i8].f2452a != bVarArr2[i8].f2452a || bVarArr[i8].f2453b.length != bVarArr2[i8].f2453b.length) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    static float[] m2730c(float[] fArr, int i8, int i9) {
        if (i8 > i9) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i8 < 0 || i8 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i10 = i9 - i8;
        int iMin = Math.min(i10, length - i8);
        float[] fArr2 = new float[i10];
        System.arraycopy(fArr, i8, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX INFO: renamed from: d */
    public static b[] m2731d(String str) {
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        int i9 = 1;
        while (i9 < str.length()) {
            int iM2736i = m2736i(str, i9);
            String strTrim = str.substring(i8, iM2736i).trim();
            if (!strTrim.isEmpty()) {
                m2728a(arrayList, strTrim.charAt(0), m2735h(strTrim));
            }
            i8 = iM2736i;
            i9 = iM2736i + 1;
        }
        if (i9 - i8 == 1 && i8 < str.length()) {
            m2728a(arrayList, str.charAt(i8), new float[0]);
        }
        return (b[]) arrayList.toArray(new b[0]);
    }

    /* JADX INFO: renamed from: e */
    public static Path m2732e(String str) {
        Path path = new Path();
        try {
            b.m2746i(m2731d(str), path);
            return path;
        } catch (RuntimeException e9) {
            throw new RuntimeException("Error in parsing " + str, e9);
        }
    }

    /* JADX INFO: renamed from: f */
    public static b[] m2733f(b[] bVarArr) {
        b[] bVarArr2 = new b[bVarArr.length];
        for (int i8 = 0; i8 < bVarArr.length; i8++) {
            bVarArr2[i8] = new b(bVarArr[i8]);
        }
        return bVarArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX INFO: renamed from: g */
    private static void m2734g(String str, int i8, a aVar) {
        aVar.f2451b = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        for (int i9 = i8; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt == ' ') {
                z8 = false;
                z10 = true;
            } else if (cCharAt != 'E' && cCharAt != 'e') {
                switch (cCharAt) {
                    case ',':
                        z8 = false;
                        z10 = true;
                        break;
                    case '-':
                        if (i9 == i8 || z8) {
                            z8 = false;
                        } else {
                            aVar.f2451b = true;
                            z8 = false;
                            z10 = true;
                        }
                        break;
                    case '.':
                        if (z9) {
                            aVar.f2451b = true;
                            z8 = false;
                            z10 = true;
                        } else {
                            z8 = false;
                            z9 = true;
                        }
                        break;
                    default:
                        z8 = false;
                        break;
                }
            } else {
                z8 = true;
            }
            if (z10) {
                aVar.f2450a = i9;
            }
        }
        aVar.f2450a = i9;
    }

    /* JADX INFO: renamed from: h */
    private static float[] m2735h(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            a aVar = new a();
            int length = str.length();
            int i8 = 1;
            int i9 = 0;
            while (i8 < length) {
                m2734g(str, i8, aVar);
                int i10 = aVar.f2450a;
                if (i8 < i10) {
                    fArr[i9] = Float.parseFloat(str.substring(i8, i10));
                    i9++;
                }
                i8 = aVar.f2451b ? i10 : i10 + 1;
            }
            return m2730c(fArr, 0, i9);
        } catch (NumberFormatException e9) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e9);
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m2736i(String str, int i8) {
        while (i8 < str.length()) {
            char cCharAt = str.charAt(i8);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                break;
            }
            i8++;
        }
        return i8;
    }

    /* JADX INFO: renamed from: j */
    public static void m2737j(b[] bVarArr, Path path) {
        float[] fArr = new float[6];
        char c9 = 'm';
        for (b bVar : bVarArr) {
            b.m2743e(path, fArr, c9, bVar.f2452a, bVar.f2453b);
            c9 = bVar.f2452a;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m2738k(b[] bVarArr, b[] bVarArr2) {
        for (int i8 = 0; i8 < bVarArr2.length; i8++) {
            bVarArr[i8].f2452a = bVarArr2[i8].f2452a;
            for (int i9 = 0; i9 < bVarArr2[i8].f2453b.length; i9++) {
                bVarArr[i8].f2453b[i9] = bVarArr2[i8].f2453b[i9];
            }
        }
    }

    /* JADX INFO: renamed from: G.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private char f2452a;

        /* JADX INFO: renamed from: b */
        private final float[] f2453b;

        b(char c9, float[] fArr) {
            this.f2452a = c9;
            this.f2453b = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX INFO: renamed from: e */
        public static void m2743e(Path path, float[] fArr, char c9, char c10, float[] fArr2) {
            int i8;
            int i9;
            boolean z8;
            boolean z9;
            char c11;
            char c12;
            int i10;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f20;
            float f21;
            Path path2 = path;
            boolean z10 = false;
            float f22 = fArr[0];
            boolean z11 = true;
            float f23 = fArr[1];
            char c13 = 2;
            float f24 = fArr[2];
            char c14 = 3;
            float f25 = fArr[3];
            float f26 = fArr[4];
            float f27 = fArr[5];
            switch (c10) {
                case 'A':
                case 'a':
                    i8 = 7;
                    i9 = i8;
                    break;
                case 'C':
                case 'c':
                    i8 = 6;
                    i9 = i8;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i9 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i9 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i9 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f26, f27);
                    f22 = f26;
                    f24 = f22;
                    f23 = f27;
                    f25 = f23;
                    i9 = 2;
                    break;
            }
            float f28 = f22;
            float f29 = f23;
            float f30 = f26;
            float f31 = f27;
            int i11 = 0;
            char c15 = c9;
            while (i11 < fArr2.length) {
                if (c10 == 'A') {
                    z8 = z10;
                    z9 = z11;
                    c11 = c13;
                    c12 = c14;
                    i10 = i11;
                    int i12 = i10 + 5;
                    int i13 = i10 + 6;
                    m2745g(path, f28, f29, fArr2[i12], fArr2[i13], fArr2[i10], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i10 + 3] != 0.0f ? z9 : z8, fArr2[i10 + 4] != 0 ? z9 : z8);
                    f24 = fArr2[i12];
                    f28 = f24;
                    f25 = fArr2[i13];
                    f29 = f25;
                } else if (c10 == 'C') {
                    z8 = z10;
                    z9 = z11;
                    c11 = c13;
                    c12 = c14;
                    i10 = i11;
                    int i14 = i10 + 2;
                    int i15 = i10 + 3;
                    int i16 = i10 + 4;
                    int i17 = i10 + 5;
                    path2.cubicTo(fArr2[i10], fArr2[i10 + 1], fArr2[i14], fArr2[i15], fArr2[i16], fArr2[i17]);
                    float f32 = fArr2[i16];
                    float f33 = fArr2[i17];
                    float f34 = fArr2[i14];
                    float f35 = fArr2[i15];
                    f28 = f32;
                    f29 = f33;
                    f25 = f35;
                    f24 = f34;
                } else if (c10 != 'H') {
                    if (c10 != 'Q') {
                        z8 = z10;
                        if (c10 == 'V') {
                            z9 = z11;
                            c11 = c13;
                            c12 = c14;
                            i10 = i11;
                            path2.lineTo(f28, fArr2[i10]);
                            f11 = fArr2[i10];
                        } else if (c10 != 'a') {
                            if (c10 != 'c') {
                                z9 = z11;
                                if (c10 != 'h') {
                                    if (c10 != 'q') {
                                        c11 = c13;
                                        if (c10 != 'v') {
                                            if (c10 != 'L') {
                                                if (c10 != 'M') {
                                                    c12 = c14;
                                                    if (c10 == 'S') {
                                                        if (c15 == 'c' || c15 == 's' || c15 == 'C' || c15 == 'S') {
                                                            f28 = (f28 * 2.0f) - f24;
                                                            f29 = (f29 * 2.0f) - f25;
                                                        }
                                                        float f36 = f28;
                                                        float f37 = f29;
                                                        int i18 = i11 + 1;
                                                        int i19 = i11 + 2;
                                                        int i20 = i11 + 3;
                                                        path2.cubicTo(f36, f37, fArr2[i11], fArr2[i18], fArr2[i19], fArr2[i20]);
                                                        f9 = fArr2[i11];
                                                        f10 = fArr2[i18];
                                                        f28 = fArr2[i19];
                                                        f29 = fArr2[i20];
                                                        i10 = i11;
                                                    } else if (c10 == 'T') {
                                                        if (c15 == 'q' || c15 == 't' || c15 == 'Q' || c15 == 'T') {
                                                            f28 = (f28 * 2.0f) - f24;
                                                            f29 = (f29 * 2.0f) - f25;
                                                        }
                                                        int i21 = i11 + 1;
                                                        path2.quadTo(f28, f29, fArr2[i11], fArr2[i21]);
                                                        float f38 = fArr2[i11];
                                                        f11 = fArr2[i21];
                                                        f24 = f28;
                                                        f25 = f29;
                                                        i10 = i11;
                                                        f28 = f38;
                                                    } else if (c10 == 'l') {
                                                        int i22 = i11 + 1;
                                                        path2.rLineTo(fArr2[i11], fArr2[i22]);
                                                        f28 += fArr2[i11];
                                                        f15 = fArr2[i22];
                                                    } else if (c10 == 'm') {
                                                        float f39 = fArr2[i11];
                                                        f28 += f39;
                                                        float f40 = fArr2[i11 + 1];
                                                        f29 += f40;
                                                        if (i11 > 0) {
                                                            path2.rLineTo(f39, f40);
                                                        } else {
                                                            path2.rMoveTo(f39, f40);
                                                            f30 = f28;
                                                        }
                                                    } else if (c10 == 's') {
                                                        if (c15 == 'c' || c15 == 's' || c15 == 'C' || c15 == 'S') {
                                                            f18 = f29 - f25;
                                                            f19 = f28 - f24;
                                                        } else {
                                                            f19 = 0.0f;
                                                            f18 = 0.0f;
                                                        }
                                                        int i23 = i11 + 1;
                                                        int i24 = i11 + 2;
                                                        int i25 = i11 + 3;
                                                        path2.rCubicTo(f19, f18, fArr2[i11], fArr2[i23], fArr2[i24], fArr2[i25]);
                                                        f12 = fArr2[i11] + f28;
                                                        f13 = fArr2[i23] + f29;
                                                        f28 += fArr2[i24];
                                                        f14 = fArr2[i25];
                                                    } else if (c10 == 't') {
                                                        if (c15 == 'q' || c15 == 't' || c15 == 'Q' || c15 == 'T') {
                                                            f20 = f28 - f24;
                                                            f21 = f29 - f25;
                                                        } else {
                                                            f21 = 0.0f;
                                                            f20 = 0.0f;
                                                        }
                                                        int i26 = i11 + 1;
                                                        path2.rQuadTo(f20, f21, fArr2[i11], fArr2[i26]);
                                                        float f41 = f20 + f28;
                                                        float f42 = f21 + f29;
                                                        f28 += fArr2[i11];
                                                        f29 += fArr2[i26];
                                                        f25 = f42;
                                                        f24 = f41;
                                                    }
                                                } else {
                                                    c12 = c14;
                                                    f16 = fArr2[i11];
                                                    f17 = fArr2[i11 + 1];
                                                    if (i11 > 0) {
                                                        path2.lineTo(f16, f17);
                                                    } else {
                                                        path2.moveTo(f16, f17);
                                                        f28 = f16;
                                                        f30 = f28;
                                                        f29 = f17;
                                                    }
                                                }
                                                f31 = f29;
                                            } else {
                                                c12 = c14;
                                                int i27 = i11 + 1;
                                                path2.lineTo(fArr2[i11], fArr2[i27]);
                                                f16 = fArr2[i11];
                                                f17 = fArr2[i27];
                                            }
                                            f28 = f16;
                                            f29 = f17;
                                        } else {
                                            c12 = c14;
                                            path2.rLineTo(0.0f, fArr2[i11]);
                                            f15 = fArr2[i11];
                                        }
                                        f29 += f15;
                                    } else {
                                        c11 = c13;
                                        c12 = c14;
                                        int i28 = i11 + 1;
                                        int i29 = i11 + 2;
                                        int i30 = i11 + 3;
                                        path2.rQuadTo(fArr2[i11], fArr2[i28], fArr2[i29], fArr2[i30]);
                                        f12 = fArr2[i11] + f28;
                                        f13 = fArr2[i28] + f29;
                                        f28 += fArr2[i29];
                                        f14 = fArr2[i30];
                                    }
                                    f29 += f14;
                                    f24 = f12;
                                    f25 = f13;
                                } else {
                                    c11 = c13;
                                    c12 = c14;
                                    path2.rLineTo(fArr2[i11], 0.0f);
                                    f28 += fArr2[i11];
                                }
                            } else {
                                z9 = z11;
                                c11 = c13;
                                c12 = c14;
                                int i31 = i11 + 2;
                                int i32 = i11 + 3;
                                int i33 = i11 + 4;
                                int i34 = i11 + 5;
                                path2.rCubicTo(fArr2[i11], fArr2[i11 + 1], fArr2[i31], fArr2[i32], fArr2[i33], fArr2[i34]);
                                float f43 = fArr2[i31] + f28;
                                float f44 = fArr2[i32] + f29;
                                f28 += fArr2[i33];
                                f29 += fArr2[i34];
                                f24 = f43;
                                f25 = f44;
                            }
                            i10 = i11;
                        } else {
                            z9 = z11;
                            c11 = c13;
                            c12 = c14;
                            int i35 = i11 + 5;
                            int i36 = i11 + 6;
                            i10 = i11;
                            float f45 = f28;
                            m2745g(path, f45, f29, fArr2[i35] + f28, fArr2[i36] + f29, fArr2[i11], fArr2[i11 + 1], fArr2[i11 + 2], fArr2[i11 + 3] != 0.0f ? z9 : z8, fArr2[i11 + 4] != 0 ? z9 : z8);
                            f28 = f45 + fArr2[i35];
                            f29 += fArr2[i36];
                            f24 = f28;
                            f25 = f29;
                        }
                        f29 = f11;
                    } else {
                        z8 = z10;
                        z9 = z11;
                        c11 = c13;
                        c12 = c14;
                        i10 = i11;
                        int i37 = i10 + 1;
                        int i38 = i10 + 2;
                        int i39 = i10 + 3;
                        path2.quadTo(fArr2[i10], fArr2[i37], fArr2[i38], fArr2[i39]);
                        f9 = fArr2[i10];
                        f10 = fArr2[i37];
                        f28 = fArr2[i38];
                        f29 = fArr2[i39];
                    }
                    f24 = f9;
                    f25 = f10;
                } else {
                    z8 = z10;
                    z9 = z11;
                    c11 = c13;
                    c12 = c14;
                    i10 = i11;
                    path2.lineTo(fArr2[i10], f29);
                    f28 = fArr2[i10];
                }
                i11 = i10 + i9;
                path2 = path;
                c15 = c10;
                z10 = z8;
                z11 = z9;
                c13 = c11;
                c14 = c12;
            }
            fArr[z10 ? 1 : 0] = f28;
            fArr[z11 ? 1 : 0] = f29;
            fArr[c13] = f24;
            fArr[c14] = f25;
            fArr[4] = f30;
            fArr[5] = f31;
        }

        /* JADX INFO: renamed from: f */
        private static void m2744f(Path path, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
            double d18 = d11;
            int iCeil = (int) Math.ceil(Math.abs((d17 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d15);
            double dSin = Math.sin(d15);
            double dCos2 = Math.cos(d16);
            double dSin2 = Math.sin(d16);
            double d19 = -d18;
            double d20 = d19 * dCos;
            double d21 = d12 * dSin;
            double d22 = (d20 * dSin2) - (d21 * dCos2);
            double d23 = d19 * dSin;
            double d24 = d12 * dCos;
            double d25 = (dSin2 * d23) + (dCos2 * d24);
            double d26 = d17 / ((double) iCeil);
            double d27 = d25;
            double d28 = d22;
            int i8 = 0;
            double d29 = d13;
            double d30 = d14;
            double d31 = d16;
            while (i8 < iCeil) {
                double d32 = d31 + d26;
                double dSin3 = Math.sin(d32);
                double dCos3 = Math.cos(d32);
                double d33 = (d9 + ((d18 * dCos) * dCos3)) - (d21 * dSin3);
                int i9 = i8;
                double d34 = d10 + (d11 * dSin * dCos3) + (d24 * dSin3);
                double d35 = (d20 * dSin3) - (d21 * dCos3);
                double d36 = (dSin3 * d23) + (dCos3 * d24);
                double d37 = d32 - d31;
                double dTan = Math.tan(d37 / 2.0d);
                double dSin4 = (Math.sin(d37) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d38 = d29 + (d28 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d38, (float) (d30 + (d27 * dSin4)), (float) (d33 - (dSin4 * d35)), (float) (d34 - (dSin4 * d36)), (float) d33, (float) d34);
                dSin = dSin;
                d26 = d26;
                d29 = d33;
                d23 = d23;
                d31 = d32;
                d27 = d36;
                dCos = dCos;
                d18 = d11;
                d30 = d34;
                i8 = i9 + 1;
                iCeil = iCeil;
                d28 = d35;
            }
        }

        /* JADX INFO: renamed from: g */
        private static void m2745g(Path path, float f9, float f10, float f11, float f12, float f13, float f14, float f15, boolean z8, boolean z9) {
            double d9;
            double d10;
            double radians = Math.toRadians(f15);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d11 = f9;
            double d12 = f10;
            double d13 = f13;
            double d14 = ((d11 * dCos) + (d12 * dSin)) / d13;
            double d15 = f14;
            double d16 = ((((double) (-f9)) * dSin) + (d12 * dCos)) / d15;
            double d17 = f12;
            double d18 = ((((double) f11) * dCos) + (d17 * dSin)) / d13;
            double d19 = ((((double) (-f11)) * dSin) + (d17 * dCos)) / d15;
            double d20 = d14 - d18;
            double d21 = d16 - d19;
            double d22 = (d14 + d18) / 2.0d;
            double d23 = (d16 + d19) / 2.0d;
            double d24 = (d20 * d20) + (d21 * d21);
            if (d24 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d25 = (1.0d / d24) - 0.25d;
            if (d25 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d24);
                float fSqrt = (float) (Math.sqrt(d24) / 1.99999d);
                m2745g(path, f9, f10, f11, f12, f13 * fSqrt, fSqrt * f14, f15, z8, z9);
                return;
            }
            double dSqrt = Math.sqrt(d25);
            double d26 = d20 * dSqrt;
            double d27 = dSqrt * d21;
            if (z8 == z9) {
                d9 = d22 - d27;
                d10 = d23 + d26;
            } else {
                d9 = d22 + d27;
                d10 = d23 - d26;
            }
            double dAtan2 = Math.atan2(d16 - d10, d14 - d9);
            double dAtan3 = Math.atan2(d19 - d10, d18 - d9) - dAtan2;
            if (z9 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d28 = d9 * d13;
            double d29 = d10 * d15;
            m2744f(path, (d28 * dCos) - (d29 * dSin), (d28 * dSin) + (d29 * dCos), d13, d15, d11, d12, radians, dAtan2, dAtan3);
        }

        /* JADX INFO: renamed from: i */
        public static void m2746i(b[] bVarArr, Path path) {
            AbstractC0580f.m2737j(bVarArr, path);
        }

        /* JADX INFO: renamed from: h */
        public void m2747h(b bVar, b bVar2, float f9) {
            this.f2452a = bVar.f2452a;
            int i8 = 0;
            while (true) {
                float[] fArr = bVar.f2453b;
                if (i8 >= fArr.length) {
                    return;
                }
                this.f2453b[i8] = (fArr[i8] * (1.0f - f9)) + (bVar2.f2453b[i8] * f9);
                i8++;
            }
        }

        b(b bVar) {
            this.f2452a = bVar.f2452a;
            float[] fArr = bVar.f2453b;
            this.f2453b = AbstractC0580f.m2730c(fArr, 0, fArr.length);
        }
    }
}
