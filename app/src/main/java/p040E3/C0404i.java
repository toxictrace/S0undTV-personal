package p040E3;

import java.util.Arrays;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: E3.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0404i {

    /* JADX INFO: renamed from: d */
    public static final a f1679d = new a(null);

    /* JADX INFO: renamed from: a */
    private int[] f1680a = new int[0];

    /* JADX INFO: renamed from: b */
    private int[] f1681b = new int[0];

    /* JADX INFO: renamed from: c */
    private int f1682c;

    /* JADX INFO: renamed from: E3.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m1853a(int i8, int i9) {
        int i10 = this.f1682c;
        if (i10 <= 0 || this.f1680a[i10 - 1] < i8) {
            m1857e(i10 + 1);
            int[] iArr = this.f1681b;
            int i11 = this.f1682c;
            iArr[i11] = i9;
            int[] iArr2 = this.f1680a;
            this.f1682c = i11 + 1;
            iArr2[i11] = i8;
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m1854b(int i8, int i9, int i10, int i11) {
        if (i8 <= i9) {
            i9 = i8;
            i8 = i9;
        }
        if (i8 <= i10) {
            i10 = i8;
            i8 = i10;
        }
        if (i9 > i10) {
            int i12 = i10;
            i10 = i9;
            i9 = i12;
        }
        if (i9 >= 0) {
            m1853a(i9, i11);
        }
        if (i10 >= 0) {
            m1853a(i10, i11);
        }
        if (i8 >= 0) {
            m1853a(i8, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m1855c(InterfaceC0398c interfaceC0398c, int i8, int i9, int i10, int i11, int i12, boolean z8) {
        int i13 = (i9 - i8) + 1;
        if (i8 > i9) {
            return;
        }
        int i14 = i8;
        while (true) {
            if ((z8 && (i14 == i8 || i14 == i9)) || i14 == i10 || i14 == i11 || i14 == i12 || !m1858h(interfaceC0398c, i14)) {
                m1853a(i14, i13);
            }
            if (i14 == i9) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final int m1856d(InterfaceC0398c interfaceC0398c, int i8, float f9, float f10) {
        return (int) Math.floor((interfaceC0398c.mo1807a(i8) - f9) / f10);
    }

    /* JADX INFO: renamed from: e */
    private final void m1857e(int i8) {
        int[] iArr = this.f1680a;
        if (iArr.length >= i8) {
            return;
        }
        int iMax = Math.max(i8, iArr.length * 2);
        int[] iArrCopyOf = Arrays.copyOf(this.f1680a, iMax);
        AbstractC6232n.m31002d(iArrCopyOf, "copyOf(...)");
        this.f1680a = iArrCopyOf;
        int[] iArrCopyOf2 = Arrays.copyOf(this.f1681b, iMax);
        AbstractC6232n.m31002d(iArrCopyOf2, "copyOf(...)");
        this.f1681b = iArrCopyOf2;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m1858h(InterfaceC0398c interfaceC0398c, int i8) {
        float fMo1808b = interfaceC0398c.mo1808b(i8);
        if (Float.isInfinite(fMo1808b) || Float.isNaN(fMo1808b)) {
            return false;
        }
        float fMo1810d = interfaceC0398c.mo1810d(i8);
        return (Float.isInfinite(fMo1810d) || Float.isNaN(fMo1810d)) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public final int m1859f() {
        return this.f1682c;
    }

    /* JADX INFO: renamed from: g */
    public final int[] m1860g() {
        return this.f1680a;
    }

    /* JADX INFO: renamed from: i */
    public final void m1861i(InterfaceC0398c interfaceC0398c, int i8, int i9, float f9, float f10, float f11) {
        int i10;
        InterfaceC0398c interfaceC0398c2 = interfaceC0398c;
        int i11 = i8;
        AbstractC6232n.m31003e(interfaceC0398c2, "values");
        boolean z8 = false;
        this.f1682c = 0;
        if (i9 < i11) {
            return;
        }
        int i12 = (i9 - i11) + 1;
        float fMax = i12 / Math.max(f11, 1.0f);
        if (fMax > 1.0f && f10 > 0.0f) {
            boolean z9 = fMax <= 8.0f;
            boolean zMo1811e = interfaceC0398c2.mo1811e();
            int iM1856d = m1856d(interfaceC0398c2, i11, f9, f10);
            while (i11 <= i9) {
                int i13 = i11;
                int i14 = -1;
                int i15 = -1;
                int i16 = -1;
                boolean z10 = z8;
                float f12 = 0.0f;
                float f13 = 0.0f;
                float f14 = 0.0f;
                int iM1856d2 = iM1856d;
                while (i13 <= i9 && iM1856d2 == iM1856d) {
                    float fMo1808b = interfaceC0398c2.mo1808b(i13);
                    float fMo1810d = interfaceC0398c2.mo1810d(i13);
                    if (Float.isInfinite(fMo1808b) || Float.isNaN(fMo1808b) || Float.isInfinite(fMo1810d) || Float.isNaN(fMo1810d)) {
                        z10 = true;
                    } else {
                        if (i16 < 0 || fMo1808b < f12) {
                            i16 = i13;
                            f12 = fMo1808b;
                        }
                        if (i14 < 0 || fMo1810d > f13) {
                            i14 = i13;
                            f13 = fMo1810d;
                        }
                        if (zMo1811e) {
                            float fMo1809c = interfaceC0398c2.mo1809c(i13);
                            if (fMo1809c > f14) {
                                i15 = i13;
                                f14 = fMo1809c;
                            }
                        }
                    }
                    i13++;
                    if (i13 <= i9) {
                        iM1856d2 = m1856d(interfaceC0398c2, i13, f9, f10);
                    }
                }
                int i17 = i13 - 1;
                int i18 = (i17 - i11) + 1;
                if (z10) {
                    int i19 = i16;
                    i10 = iM1856d2;
                    m1855c(interfaceC0398c2, i11, i17, i19, i14, i15, z9);
                } else {
                    int i20 = i16;
                    i10 = iM1856d2;
                    if (z9) {
                        m1853a(i11, i18);
                    }
                    m1854b(i20, i14, i15, i18);
                    if (z9) {
                        m1853a(i17, i18);
                    }
                }
                interfaceC0398c2 = interfaceC0398c;
                i11 = i13;
                iM1856d = i10;
                z8 = false;
            }
            return;
        }
        m1857e(i12);
        if (i11 > i9) {
            return;
        }
        while (true) {
            int[] iArr = this.f1681b;
            int i21 = this.f1682c;
            iArr[i21] = 1;
            int[] iArr2 = this.f1680a;
            this.f1682c = i21 + 1;
            iArr2[i21] = i11;
            if (i11 == i9) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m1862j(int i8, int i9) {
        this.f1682c = 0;
        if (i9 < i8) {
            return;
        }
        m1857e((i9 - i8) + 1);
        if (i8 > i9) {
            return;
        }
        while (true) {
            int[] iArr = this.f1681b;
            int i10 = this.f1682c;
            iArr[i10] = 1;
            int[] iArr2 = this.f1680a;
            this.f1682c = i10 + 1;
            iArr2[i10] = i8;
            if (i8 == i9) {
                return;
            } else {
                i8++;
            }
        }
    }
}
