package p360m6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p141P5.C1976c;
import p141P5.C1992s;
import p204W5.C2698b;

/* JADX INFO: renamed from: m6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6674a {

    /* JADX INFO: renamed from: a */
    private static final int[] f29351a = {0, 4, 1, 5};

    /* JADX INFO: renamed from: b */
    private static final int[] f29352b = {6, 2, 7, 3};

    /* JADX INFO: renamed from: c */
    private static final int[] f29353c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* JADX INFO: renamed from: d */
    private static final int[] f29354d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* JADX INFO: renamed from: e */
    private static final int[] f29355e = {0, 180, 270, 90};

    /* JADX INFO: renamed from: a */
    private static C2698b m32178a(C2698b c2698b, int i8) {
        if (i8 % 360 == 0) {
            return c2698b;
        }
        C2698b c2698bClone = c2698b.clone();
        c2698bClone.m12707q(i8);
        return c2698bClone;
    }

    /* JADX INFO: renamed from: b */
    private static void m32179b(C1992s[] c1992sArr, C1992s[] c1992sArr2, int[] iArr) {
        for (int i8 = 0; i8 < iArr.length; i8++) {
            c1992sArr[iArr[i8]] = c1992sArr2[i8];
        }
    }

    /* JADX INFO: renamed from: c */
    private static List m32180c(boolean z8, C2698b c2698b) {
        int iM9450c;
        float fM9451d;
        ArrayList arrayList = new ArrayList();
        int iMax = 0;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8;
            while (iMax < c2698b.m12703j()) {
                C1992s[] c1992sArrM32184g = m32184g(c2698b, iMax, i8);
                if (c1992sArrM32184g[0] != null || c1992sArrM32184g[3] != null) {
                    arrayList.add(c1992sArrM32184g);
                    if (!z8) {
                        break loop0;
                    }
                    C1992s c1992s = c1992sArrM32184g[2];
                    if (c1992s != null) {
                        iM9450c = (int) c1992s.m9450c();
                        fM9451d = c1992sArrM32184g[2].m9451d();
                    } else {
                        iM9450c = (int) c1992sArrM32184g[4].m9450c();
                        fM9451d = c1992sArrM32184g[4].m9451d();
                    }
                    iMax = (int) fM9451d;
                    i8 = iM9450c;
                    i9 = 1;
                } else {
                    if (i9 == 0) {
                        break;
                    }
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        C1992s[] c1992sArr = (C1992s[]) obj;
                        C1992s c1992s2 = c1992sArr[1];
                        if (c1992s2 != null) {
                            iMax = (int) Math.max(iMax, c1992s2.m9451d());
                        }
                        C1992s c1992s3 = c1992sArr[3];
                        if (c1992s3 != null) {
                            iMax = Math.max(iMax, (int) c1992s3.m9451d());
                        }
                    }
                    iMax += 5;
                    i8 = 0;
                }
            }
            break loop0;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static C6675b m32181d(C1976c c1976c, Map map, boolean z8) {
        C2698b c2698bM9411a = c1976c.m9411a();
        for (int i8 : f29355e) {
            C2698b c2698bM32178a = m32178a(c2698bM9411a, i8);
            List listM32180c = m32180c(z8, c2698bM32178a);
            if (!listM32180c.isEmpty()) {
                return new C6675b(c2698bM32178a, listM32180c, i8);
            }
        }
        return new C6675b(c2698bM9411a, new ArrayList(), 0);
    }

    /* JADX INFO: renamed from: e */
    private static int[] m32182e(C2698b c2698b, int i8, int i9, int i10, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i11 = 0;
        while (c2698b.m12700g(i8, i9) && i8 > 0) {
            int i12 = i11 + 1;
            if (i11 >= 3) {
                break;
            }
            i8--;
            i11 = i12;
        }
        int length = iArr.length;
        int i13 = i8;
        int i14 = 0;
        boolean z8 = false;
        while (i8 < i10) {
            if (c2698b.m12700g(i8, i9) != z8) {
                iArr2[i14] = iArr2[i14] + 1;
            } else {
                if (i14 != length - 1) {
                    i14++;
                } else {
                    if (m32185h(iArr2, iArr) < 0.42f) {
                        return new int[]{i13, i8};
                    }
                    i13 += iArr2[0] + iArr2[1];
                    int i15 = i14 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i15);
                    iArr2[i15] = 0;
                    iArr2[i14] = 0;
                    i14--;
                }
                iArr2[i14] = 1;
                z8 = !z8;
            }
            i8++;
        }
        if (i14 != length - 1 || m32185h(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i13, i8 - 1};
    }

    /* JADX INFO: renamed from: f */
    private static C1992s[] m32183f(C2698b c2698b, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        int i13;
        boolean z8;
        int[] iArrM32182e;
        C1992s[] c1992sArr = new C1992s[4];
        int[] iArr2 = iArr;
        int[] iArr3 = new int[iArr2.length];
        int i14 = i10;
        while (true) {
            if (i14 >= i8) {
                i13 = i14;
                z8 = false;
                break;
            }
            int[] iArrM32182e2 = m32182e(c2698b, i11, i14, i9, iArr2, iArr3);
            if (iArrM32182e2 != null) {
                int[] iArr4 = iArrM32182e2;
                while (true) {
                    i13 = i14;
                    if (i13 <= 0 || (iArrM32182e = m32182e(c2698b, i11, (i14 = i13 - 1), i9, iArr, iArr3)) == null) {
                        break;
                    }
                    iArr4 = iArrM32182e;
                }
                float f9 = i13;
                c1992sArr[0] = new C1992s(iArr4[0], f9);
                c1992sArr[1] = new C1992s(iArr4[1], f9);
                z8 = true;
                break;
            }
            i14 += 5;
            iArr2 = iArr;
        }
        int i15 = i13 + 1;
        if (z8) {
            int[] iArr5 = {(int) c1992sArr[0].m9450c(), (int) c1992sArr[1].m9450c()};
            int i16 = i15;
            int i17 = 0;
            while (i16 < i8) {
                int[] iArrM32182e3 = m32182e(c2698b, iArr5[0], i16, i9, iArr, iArr3);
                if (iArrM32182e3 != null && Math.abs(iArr5[0] - iArrM32182e3[0]) < 5 && Math.abs(iArr5[1] - iArrM32182e3[1]) < 5) {
                    iArr5 = iArrM32182e3;
                    i17 = 0;
                } else {
                    if (i17 > 25) {
                        break;
                    }
                    i17++;
                }
                i16++;
            }
            i15 = i16 - (i17 + 1);
            float f10 = i15;
            c1992sArr[2] = new C1992s(iArr5[0], f10);
            c1992sArr[3] = new C1992s(iArr5[1], f10);
        }
        if (i15 - i13 < i12) {
            Arrays.fill(c1992sArr, (Object) null);
        }
        return c1992sArr;
    }

    /* JADX INFO: renamed from: g */
    private static C1992s[] m32184g(C2698b c2698b, int i8, int i9) {
        int iM12703j = c2698b.m12703j();
        int iM12706p = c2698b.m12706p();
        C1992s[] c1992sArr = new C1992s[8];
        int iMax = 10;
        int i10 = i8;
        int i11 = i9;
        m32179b(c1992sArr, m32183f(c2698b, iM12703j, iM12706p, i10, i11, 10, f29353c), f29351a);
        C1992s c1992s = c1992sArr[4];
        if (c1992s != null) {
            int iM9450c = (int) c1992s.m9450c();
            int iM9451d = (int) c1992sArr[4].m9451d();
            C1992s c1992s2 = c1992sArr[5];
            iMax = c1992s2 != null ? (int) Math.max((((int) c1992s2.m9451d()) - iM9451d) * 0.5f, 10.0f) : 10;
            i10 = iM9451d;
            i11 = iM9450c;
        }
        m32179b(c1992sArr, m32183f(c2698b, iM12703j, iM12706p, i10, i11, iMax, f29354d), f29352b);
        return c1992sArr;
    }

    /* JADX INFO: renamed from: h */
    private static float m32185h(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            i8 += iArr[i10];
            i9 += iArr2[i10];
        }
        if (i8 < i9) {
            return Float.POSITIVE_INFINITY;
        }
        float f9 = i8;
        float f10 = f9 / i9;
        float f11 = 0.8f * f10;
        float f12 = 0.0f;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            float f13 = iArr2[i11] * f10;
            float f14 = i12;
            float f15 = f14 > f13 ? f14 - f13 : f13 - f14;
            if (f15 > f11) {
                return Float.POSITIVE_INFINITY;
            }
            f12 += f15;
        }
        return f12 / f9;
    }
}
