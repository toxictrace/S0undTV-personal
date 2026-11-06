package p066H2;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p039E2.C0378d;
import p075I2.AbstractC1111c;
import p084J2.AbstractC1266e;
import p084J2.AbstractC1273l;

/* JADX INFO: renamed from: H2.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0916o implements InterfaceC0901N {

    /* JADX INFO: renamed from: a */
    private int f3576a;

    public C0916o(int i8) {
        this.f3576a = i8;
    }

    /* JADX INFO: renamed from: b */
    private C0378d m4012b(C0378d c0378d, List list) {
        int i8 = this.f3576a * 4;
        if (list.size() <= i8) {
            return c0378d;
        }
        float[] fArrM1680e = c0378d.m1680e();
        int[] iArrM1679d = c0378d.m1679d();
        int size = (list.size() - i8) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i9 = 0;
        while (i8 < list.size()) {
            if (i8 % 2 == 0) {
                fArr[i9] = ((Float) list.get(i8)).floatValue();
            } else {
                fArr2[i9] = ((Float) list.get(i8)).floatValue();
                i9++;
            }
            i8++;
        }
        float[] fArrM4014e = m4014e(c0378d.m1680e(), fArr);
        int length = fArrM4014e.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            float f9 = fArrM4014e[i10];
            int iBinarySearch = Arrays.binarySearch(fArrM1680e, f9);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f9);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i10] = m4015c(f9, fArr2[iBinarySearch2], fArrM1680e, iArrM1679d);
            } else {
                iArr[i10] = m4013d(f9, iArrM1679d[iBinarySearch], fArr, fArr2);
            }
        }
        return new C0378d(fArrM4014e, iArr);
    }

    /* JADX INFO: renamed from: d */
    private int m4013d(float f9, int i8, float[] fArr, float[] fArr2) {
        float fM5499i;
        if (fArr2.length < 2 || f9 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i8), Color.green(i8), Color.blue(i8));
        }
        for (int i9 = 1; i9 < fArr.length; i9++) {
            float f10 = fArr[i9];
            if (f10 >= f9 || i9 == fArr.length - 1) {
                if (f10 <= f9) {
                    fM5499i = fArr2[i9];
                } else {
                    int i10 = i9 - 1;
                    float f11 = fArr[i10];
                    fM5499i = AbstractC1273l.m5499i(fArr2[i10], fArr2[i9], (f9 - f11) / (f10 - f11));
                }
                return Color.argb((int) (fM5499i * 255.0f), Color.red(i8), Color.green(i8), Color.blue(i8));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX INFO: renamed from: e */
    protected static float[] m4014e(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            float f9 = i9 < fArr.length ? fArr[i9] : Float.NaN;
            float f10 = i10 < fArr2.length ? fArr2[i10] : Float.NaN;
            if (Float.isNaN(f10) || f9 < f10) {
                fArr3[i11] = f9;
                i9++;
            } else if (Float.isNaN(f9) || f10 < f9) {
                fArr3[i11] = f10;
                i10++;
            } else {
                fArr3[i11] = f9;
                i9++;
                i10++;
                i8++;
            }
        }
        return i8 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i8);
    }

    /* JADX INFO: renamed from: c */
    int m4015c(float f9, float f10, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f9 == fArr[0]) {
            return iArr[0];
        }
        for (int i8 = 1; i8 < fArr.length; i8++) {
            float f11 = fArr[i8];
            if (f11 >= f9 || i8 == fArr.length - 1) {
                if (i8 == fArr.length - 1 && f9 >= f11) {
                    return Color.argb((int) (f10 * 255.0f), Color.red(iArr[i8]), Color.green(iArr[i8]), Color.blue(iArr[i8]));
                }
                int i9 = i8 - 1;
                float f12 = fArr[i9];
                int iM5453c = AbstractC1266e.m5453c((f9 - f12) / (f11 - f12), iArr[i9], iArr[i8]);
                return Color.argb((int) (f10 * 255.0f), Color.red(iM5453c), Color.green(iM5453c), Color.blue(iM5453c));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    @Override // p066H2.InterfaceC0901N
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0378d mo3958a(AbstractC1111c abstractC1111c, float f9) {
        ArrayList arrayList = new ArrayList();
        boolean z8 = abstractC1111c.mo4960Y() == AbstractC1111c.b.BEGIN_ARRAY;
        if (z8) {
            abstractC1111c.mo4962b();
        }
        while (abstractC1111c.mo4970n()) {
            arrayList.add(Float.valueOf((float) abstractC1111c.mo4972v()));
        }
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f3576a = 2;
        }
        if (z8) {
            abstractC1111c.mo4967k();
        }
        if (this.f3576a == -1) {
            this.f3576a = arrayList.size() / 4;
        }
        int i8 = this.f3576a;
        float[] fArr = new float[i8];
        int[] iArr = new int[i8];
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < this.f3576a * 4; i11++) {
            int i12 = i11 / 4;
            double dFloatValue = ((Float) arrayList.get(i11)).floatValue();
            int i13 = i11 % 4;
            if (i13 != 0) {
                if (i13 == 1) {
                    i9 = (int) (dFloatValue * 255.0d);
                } else if (i13 == 2) {
                    i10 = (int) (dFloatValue * 255.0d);
                } else if (i13 == 3) {
                    iArr[i12] = Color.argb(255, i9, i10, (int) (dFloatValue * 255.0d));
                }
            } else if (i12 > 0) {
                float f10 = (float) dFloatValue;
                if (fArr[i12 - 1] >= f10) {
                    fArr[i12] = f10 + 0.01f;
                } else {
                    fArr[i12] = (float) dFloatValue;
                }
            } else {
                fArr[i12] = (float) dFloatValue;
            }
        }
        return m4012b(new C0378d(fArr, iArr), arrayList);
    }
}
