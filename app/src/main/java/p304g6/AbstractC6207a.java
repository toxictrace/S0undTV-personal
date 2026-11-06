package p304g6;

import p141P5.C1986m;
import p294f6.AbstractC6103r;

/* JADX INFO: renamed from: g6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6207a extends AbstractC6103r {

    /* JADX INFO: renamed from: b */
    private final int[] f27827b;

    /* JADX INFO: renamed from: e */
    private final int[] f27830e;

    /* JADX INFO: renamed from: f */
    private final int[] f27831f;

    /* JADX INFO: renamed from: a */
    private final int[] f27826a = new int[4];

    /* JADX INFO: renamed from: c */
    private final float[] f27828c = new float[4];

    /* JADX INFO: renamed from: d */
    private final float[] f27829d = new float[4];

    protected AbstractC6207a() {
        int[] iArr = new int[8];
        this.f27827b = iArr;
        this.f27830e = new int[iArr.length / 2];
        this.f27831f = new int[iArr.length / 2];
    }

    /* JADX INFO: renamed from: h */
    protected static void m30924h(int[] iArr, float[] fArr) {
        int i8 = 0;
        float f9 = fArr[0];
        for (int i9 = 1; i9 < iArr.length; i9++) {
            float f10 = fArr[i9];
            if (f10 < f9) {
                i8 = i9;
                f9 = f10;
            }
        }
        iArr[i8] = iArr[i8] - 1;
    }

    /* JADX INFO: renamed from: o */
    protected static void m30925o(int[] iArr, float[] fArr) {
        int i8 = 0;
        float f9 = fArr[0];
        for (int i9 = 1; i9 < iArr.length; i9++) {
            float f10 = fArr[i9];
            if (f10 > f9) {
                i8 = i9;
                f9 = f10;
            }
        }
        iArr[i8] = iArr[i8] + 1;
    }

    /* JADX INFO: renamed from: p */
    protected static boolean m30926p(int[] iArr) {
        int i8 = iArr[0] + iArr[1];
        float f9 = i8 / ((iArr[2] + i8) + iArr[3]);
        if (f9 >= 0.7916667f && f9 <= 0.89285713f) {
            int i9 = Integer.MAX_VALUE;
            int i10 = Integer.MIN_VALUE;
            for (int i11 : iArr) {
                if (i11 > i10) {
                    i10 = i11;
                }
                if (i11 < i9) {
                    i9 = i11;
                }
            }
            if (i10 < i9 * 10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    protected static int m30927q(int[] iArr, int[][] iArr2) throws C1986m {
        for (int i8 = 0; i8 < iArr2.length; i8++) {
            if (AbstractC6103r.m30689e(iArr, iArr2[i8], 0.45f) < 0.2f) {
                return i8;
            }
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: i */
    protected final int[] m30928i() {
        return this.f27827b;
    }

    /* JADX INFO: renamed from: j */
    protected final int[] m30929j() {
        return this.f27826a;
    }

    /* JADX INFO: renamed from: k */
    protected final int[] m30930k() {
        return this.f27831f;
    }

    /* JADX INFO: renamed from: l */
    protected final float[] m30931l() {
        return this.f27829d;
    }

    /* JADX INFO: renamed from: m */
    protected final int[] m30932m() {
        return this.f27830e;
    }

    /* JADX INFO: renamed from: n */
    protected final float[] m30933n() {
        return this.f27828c;
    }
}
