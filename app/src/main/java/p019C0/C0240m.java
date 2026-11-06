package p019C0;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: C0.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0240m {

    /* JADX INFO: renamed from: a */
    private final byte[] f881a;

    /* JADX INFO: renamed from: b */
    private final int f882b;

    /* JADX INFO: renamed from: c */
    private int f883c;

    /* JADX INFO: renamed from: d */
    private int f884d;

    public C0240m(byte[] bArr) {
        this.f881a = bArr;
        this.f882b = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    private void m957a() {
        int i8;
        int i9 = this.f883c;
        AbstractC1315o.m5667u(i9 >= 0 && (i9 < (i8 = this.f882b) || (i9 == i8 && this.f884d == 0)));
    }

    /* JADX INFO: renamed from: b */
    public int m958b() {
        return (this.f883c * 8) + this.f884d;
    }

    /* JADX INFO: renamed from: c */
    public boolean m959c() {
        boolean z8 = (((this.f881a[this.f883c] & 255) >> this.f884d) & 1) == 1;
        m961e(1);
        return z8;
    }

    /* JADX INFO: renamed from: d */
    public int m960d(int i8) {
        int i9 = this.f883c;
        int iMin = Math.min(i8, 8 - this.f884d);
        int i10 = i9 + 1;
        int i11 = ((this.f881a[i9] & 255) >> this.f884d) & (255 >> (8 - iMin));
        while (iMin < i8) {
            i11 |= (this.f881a[i10] & 255) << iMin;
            iMin += 8;
            i10++;
        }
        int i12 = i11 & ((-1) >>> (32 - i8));
        m961e(i8);
        return i12;
    }

    /* JADX INFO: renamed from: e */
    public void m961e(int i8) {
        int i9 = i8 / 8;
        int i10 = this.f883c + i9;
        this.f883c = i10;
        int i11 = this.f884d + (i8 - (i9 * 8));
        this.f884d = i11;
        if (i11 > 7) {
            this.f883c = i10 + 1;
            this.f884d = i11 - 8;
        }
        m957a();
    }
}
