package p039E2;

import java.util.Arrays;
import p084J2.AbstractC1266e;
import p084J2.AbstractC1273l;

/* JADX INFO: renamed from: E2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0378d {

    /* JADX INFO: renamed from: a */
    private final float[] f1477a;

    /* JADX INFO: renamed from: b */
    private final int[] f1478b;

    public C0378d(float[] fArr, int[] iArr) {
        this.f1477a = fArr;
        this.f1478b = iArr;
    }

    /* JADX INFO: renamed from: a */
    private void m1676a(C0378d c0378d) {
        int i8 = 0;
        while (true) {
            int[] iArr = c0378d.f1478b;
            if (i8 >= iArr.length) {
                return;
            }
            this.f1477a[i8] = c0378d.f1477a[i8];
            this.f1478b[i8] = iArr[i8];
            i8++;
        }
    }

    /* JADX INFO: renamed from: c */
    private int m1677c(float f9) {
        int iBinarySearch = Arrays.binarySearch(this.f1477a, f9);
        if (iBinarySearch >= 0) {
            return this.f1478b[iBinarySearch];
        }
        int i8 = -(iBinarySearch + 1);
        if (i8 == 0) {
            return this.f1478b[0];
        }
        int[] iArr = this.f1478b;
        if (i8 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f1477a;
        int i9 = i8 - 1;
        float f10 = fArr[i9];
        return AbstractC1266e.m5453c((f9 - f10) / (fArr[i8] - f10), iArr[i9], iArr[i8]);
    }

    /* JADX INFO: renamed from: b */
    public C0378d m1678b(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i8 = 0; i8 < fArr.length; i8++) {
            iArr[i8] = m1677c(fArr[i8]);
        }
        return new C0378d(fArr, iArr);
    }

    /* JADX INFO: renamed from: d */
    public int[] m1679d() {
        return this.f1478b;
    }

    /* JADX INFO: renamed from: e */
    public float[] m1680e() {
        return this.f1477a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C0378d c0378d = (C0378d) obj;
            if (Arrays.equals(this.f1477a, c0378d.f1477a) && Arrays.equals(this.f1478b, c0378d.f1478b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m1681f() {
        return this.f1478b.length;
    }

    /* JADX INFO: renamed from: g */
    public void m1682g(C0378d c0378d, C0378d c0378d2, float f9) {
        int[] iArr;
        if (c0378d.equals(c0378d2)) {
            m1676a(c0378d);
            return;
        }
        if (f9 <= 0.0f) {
            m1676a(c0378d);
            return;
        }
        if (f9 >= 1.0f) {
            m1676a(c0378d2);
            return;
        }
        if (c0378d.f1478b.length != c0378d2.f1478b.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + c0378d.f1478b.length + " vs " + c0378d2.f1478b.length + ")");
        }
        int i8 = 0;
        while (true) {
            iArr = c0378d.f1478b;
            if (i8 >= iArr.length) {
                break;
            }
            this.f1477a[i8] = AbstractC1273l.m5499i(c0378d.f1477a[i8], c0378d2.f1477a[i8], f9);
            this.f1478b[i8] = AbstractC1266e.m5453c(f9, c0378d.f1478b[i8], c0378d2.f1478b[i8]);
            i8++;
        }
        int length = iArr.length;
        while (true) {
            float[] fArr = this.f1477a;
            if (length >= fArr.length) {
                return;
            }
            int[] iArr2 = c0378d.f1478b;
            fArr[length] = fArr[iArr2.length - 1];
            int[] iArr3 = this.f1478b;
            iArr3[length] = iArr3[iArr2.length - 1];
            length++;
        }
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f1477a) * 31) + Arrays.hashCode(this.f1478b);
    }
}
