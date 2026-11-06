package p204W5;

import p141P5.C1986m;

/* JADX INFO: renamed from: W5.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2708l {

    /* JADX INFO: renamed from: a */
    private static AbstractC2708l f11392a = new C2702f();

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:55:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x007e A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    protected static void m12764a(C2698b c2698b, float[] fArr) {
        int iM12706p = c2698b.m12706p();
        int iM12703j = c2698b.m12703j();
        int length = fArr.length - 1;
        boolean z8 = true;
        for (int i8 = 0; i8 < length && z8; i8 += 2) {
            int i9 = (int) fArr[i8];
            int i10 = i8 + 1;
            int i11 = (int) fArr[i10];
            if (i9 < -1 || i9 > iM12706p || i11 < -1 || i11 > iM12703j) {
                throw C1986m.m9436a();
            }
            if (i9 == -1) {
                fArr[i8] = 0.0f;
            } else {
                if (i9 == iM12706p) {
                    fArr[i8] = iM12706p - 1;
                } else {
                    z8 = false;
                }
                if (i11 == -1) {
                    fArr[i10] = 0.0f;
                } else {
                    if (i11 == iM12703j) {
                        fArr[i10] = iM12703j - 1;
                    }
                }
                z8 = true;
            }
            z8 = true;
            if (i11 == -1) {
                fArr[i10] = 0.0f;
            } else {
                if (i11 == iM12703j) {
                    fArr[i10] = iM12703j - 1;
                }
            }
            z8 = true;
        }
        boolean z9 = true;
        for (int length2 = fArr.length - 2; length2 >= 0 && z9; length2 -= 2) {
            int i12 = (int) fArr[length2];
            int i13 = length2 + 1;
            int i14 = (int) fArr[i13];
            if (i12 < -1 || i12 > iM12706p || i14 < -1 || i14 > iM12703j) {
                throw C1986m.m9436a();
            }
            if (i12 == -1) {
                fArr[length2] = 0.0f;
            } else {
                if (i12 == iM12706p) {
                    fArr[length2] = iM12706p - 1;
                } else {
                    z9 = false;
                }
                if (i14 == -1) {
                    fArr[i13] = 0.0f;
                } else {
                    if (i14 == iM12703j) {
                        fArr[i13] = iM12703j - 1;
                    }
                }
                z9 = true;
            }
            z9 = true;
            if (i14 == -1) {
                fArr[i13] = 0.0f;
            } else {
                if (i14 == iM12703j) {
                    fArr[i13] = iM12703j - 1;
                }
            }
            z9 = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC2708l m12765b() {
        return f11392a;
    }

    /* JADX INFO: renamed from: c */
    public abstract C2698b mo12740c(C2698b c2698b, int i8, int i9, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24);

    /* JADX INFO: renamed from: d */
    public abstract C2698b mo12741d(C2698b c2698b, int i8, int i9, C2711o c2711o);
}
