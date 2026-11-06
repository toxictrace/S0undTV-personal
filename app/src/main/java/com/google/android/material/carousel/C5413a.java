package com.google.android.material.carousel;

import p081J.AbstractC1182a;

/* JADX INFO: renamed from: com.google.android.material.carousel.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5413a {

    /* JADX INFO: renamed from: a */
    final int f23276a;

    /* JADX INFO: renamed from: b */
    float f23277b;

    /* JADX INFO: renamed from: c */
    int f23278c;

    /* JADX INFO: renamed from: d */
    int f23279d;

    /* JADX INFO: renamed from: e */
    float f23280e;

    /* JADX INFO: renamed from: f */
    float f23281f;

    /* JADX INFO: renamed from: g */
    final int f23282g;

    /* JADX INFO: renamed from: h */
    final float f23283h;

    public C5413a(int i8, float f9, float f10, float f11, int i9, float f12, int i10, float f13, int i11, float f14) {
        this.f23276a = i8;
        this.f23277b = AbstractC1182a.m5228a(f9, f10, f11);
        this.f23278c = i9;
        this.f23280e = f12;
        this.f23279d = i10;
        this.f23281f = f13;
        this.f23282g = i11;
        m26570d(f14, f10, f11, f13);
        this.f23283h = m26568b(f13);
    }

    /* JADX INFO: renamed from: a */
    private float m26567a(float f9, int i8, float f10, int i9, int i10) {
        if (i8 <= 0) {
            f10 = 0.0f;
        }
        float f11 = i9 / 2.0f;
        return (f9 - ((i8 + f11) * f10)) / (i10 + f11);
    }

    /* JADX INFO: renamed from: b */
    private float m26568b(float f9) {
        if (m26572g()) {
            return Math.abs(f9 - this.f23281f) * this.f23276a;
        }
        return Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: c */
    public static C5413a m26569c(float f9, float f10, float f11, float f12, int[] iArr, float f13, int[] iArr2, float f14, int[] iArr3) {
        C5413a c5413a = null;
        int i8 = 1;
        for (int i9 : iArr3) {
            int length = iArr2.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = iArr2[i10];
                int length2 = iArr.length;
                int i12 = 0;
                while (i12 < length2) {
                    int i13 = length;
                    int i14 = i10;
                    int i15 = i8;
                    int i16 = length2;
                    int i17 = i12;
                    C5413a c5413a2 = new C5413a(i15, f10, f11, f12, iArr[i12], f13, i11, f14, i9, f9);
                    if (c5413a == null || c5413a2.f23283h < c5413a.f23283h) {
                        if (c5413a2.f23283h == 0.0f) {
                            return c5413a2;
                        }
                        c5413a = c5413a2;
                    }
                    int i18 = i15 + 1;
                    i12 = i17 + 1;
                    i10 = i14;
                    i8 = i18;
                    length = i13;
                    length2 = i16;
                }
                i10++;
                i8 = i8;
                length = length;
            }
        }
        return c5413a;
    }

    /* JADX INFO: renamed from: d */
    private void m26570d(float f9, float f10, float f11, float f12) {
        float fM26571f = f9 - m26571f();
        int i8 = this.f23278c;
        if (i8 > 0 && fM26571f > 0.0f) {
            float f13 = this.f23277b;
            this.f23277b = f13 + Math.min(fM26571f / i8, f11 - f13);
        } else if (i8 > 0 && fM26571f < 0.0f) {
            float f14 = this.f23277b;
            this.f23277b = f14 + Math.max(fM26571f / i8, f10 - f14);
        }
        int i9 = this.f23278c;
        float f15 = i9 > 0 ? this.f23277b : 0.0f;
        this.f23277b = f15;
        float fM26567a = m26567a(f9, i9, f15, this.f23279d, this.f23282g);
        this.f23281f = fM26567a;
        float f16 = (this.f23277b + fM26567a) / 2.0f;
        this.f23280e = f16;
        int i10 = this.f23279d;
        if (i10 <= 0 || fM26567a == f12) {
            return;
        }
        float f17 = (f12 - fM26567a) * this.f23282g;
        float fMin = Math.min(Math.abs(f17), f16 * 0.1f * i10);
        if (f17 > 0.0f) {
            this.f23280e -= fMin / this.f23279d;
            this.f23281f += fMin / this.f23282g;
        } else {
            this.f23280e += fMin / this.f23279d;
            this.f23281f -= fMin / this.f23282g;
        }
    }

    /* JADX INFO: renamed from: f */
    private float m26571f() {
        return (this.f23281f * this.f23282g) + (this.f23280e * this.f23279d) + (this.f23277b * this.f23278c);
    }

    /* JADX INFO: renamed from: g */
    private boolean m26572g() {
        int i8 = this.f23282g;
        if (i8 <= 0 || this.f23278c <= 0 || this.f23279d <= 0) {
            return i8 <= 0 || this.f23278c <= 0 || this.f23281f > this.f23277b;
        }
        float f9 = this.f23281f;
        float f10 = this.f23280e;
        return f9 > f10 && f10 > this.f23277b;
    }

    /* JADX INFO: renamed from: e */
    int m26573e() {
        return this.f23278c + this.f23279d + this.f23282g;
    }

    public String toString() {
        return "Arrangement [priority=" + this.f23276a + ", smallCount=" + this.f23278c + ", smallSize=" + this.f23277b + ", mediumCount=" + this.f23279d + ", mediumSize=" + this.f23280e + ", largeCount=" + this.f23282g + ", largeSize=" + this.f23281f + ", cost=" + this.f23283h + "]";
    }
}
