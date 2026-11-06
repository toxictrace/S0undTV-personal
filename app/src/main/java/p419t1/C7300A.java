package p419t1;

import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: t1.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7300A {

    /* JADX INFO: renamed from: a */
    public final C7325x f31531a;

    /* JADX INFO: renamed from: b */
    public final int f31532b;

    /* JADX INFO: renamed from: c */
    public final long[] f31533c;

    /* JADX INFO: renamed from: d */
    public final int[] f31534d;

    /* JADX INFO: renamed from: e */
    public final int f31535e;

    /* JADX INFO: renamed from: f */
    public final long[] f31536f;

    /* JADX INFO: renamed from: g */
    public final int[] f31537g;

    /* JADX INFO: renamed from: h */
    public final int[] f31538h;

    /* JADX INFO: renamed from: i */
    public final long f31539i;

    /* JADX INFO: renamed from: j */
    public final boolean f31540j;

    public C7300A(C7325x c7325x, long[] jArr, int[] iArr, int i8, long[] jArr2, int[] iArr2, int[] iArr3, boolean z8, long j8, int i9) {
        AbstractC1315o.m5650d(iArr.length == jArr2.length);
        AbstractC1315o.m5650d(jArr.length == jArr2.length);
        AbstractC1315o.m5650d(iArr2.length == jArr2.length);
        this.f31531a = c7325x;
        this.f31533c = jArr;
        this.f31534d = iArr;
        this.f31535e = i8;
        this.f31536f = jArr2;
        this.f31537g = iArr2;
        this.f31538h = iArr3;
        this.f31540j = z8;
        this.f31539i = j8;
        this.f31532b = i9;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m34314a(long j8) {
        if (!m34316c()) {
            return -1;
        }
        int i8 = 0;
        if (this.f31540j) {
            return AbstractC0144e0.m393h(this.f31536f, j8, true, false);
        }
        int length = this.f31538h.length - 1;
        int i9 = -1;
        while (i8 <= length) {
            int i10 = ((length - i8) / 2) + i8;
            if (this.f31536f[this.f31538h[i10]] <= j8) {
                i8 = i10 + 1;
                i9 = i10;
            } else {
                length = i10 - 1;
            }
        }
        if (i9 == -1) {
            return -1;
        }
        long j9 = this.f31536f[this.f31538h[i9]];
        if (j9 == j8) {
            while (i9 > 0 && this.f31536f[this.f31538h[i9 - 1]] == j9) {
                i9--;
            }
        }
        return this.f31538h[i9];
    }

    /* JADX INFO: renamed from: b */
    public int m34315b(long j8) {
        if (!m34316c()) {
            return -1;
        }
        int i8 = 0;
        if (this.f31540j) {
            return AbstractC0144e0.m381d(this.f31536f, j8, true, false);
        }
        int length = this.f31538h.length - 1;
        int i9 = -1;
        while (i8 <= length) {
            int i10 = ((length - i8) / 2) + i8;
            if (this.f31536f[this.f31538h[i10]] >= j8) {
                length = i10 - 1;
                i9 = i10;
            } else {
                i8 = i10 + 1;
            }
        }
        if (i9 == -1) {
            return -1;
        }
        long j9 = this.f31536f[this.f31538h[i9]];
        if (j9 == j8) {
            while (true) {
                int[] iArr = this.f31538h;
                if (i9 >= iArr.length - 1) {
                    break;
                }
                int i11 = i9 + 1;
                if (this.f31536f[iArr[i11]] != j9) {
                    break;
                }
                i9 = i11;
            }
        }
        return this.f31538h[i9];
    }

    /* JADX INFO: renamed from: c */
    public boolean m34316c() {
        return this.f31536f.length > 0;
    }
}
