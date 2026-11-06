package p204W5;

/* JADX INFO: renamed from: W5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2699c {

    /* JADX INFO: renamed from: a */
    private final byte[] f11335a;

    /* JADX INFO: renamed from: b */
    private int f11336b;

    /* JADX INFO: renamed from: c */
    private int f11337c;

    public C2699c(byte[] bArr) {
        this.f11335a = bArr;
    }

    /* JADX INFO: renamed from: a */
    public int m12714a() {
        return ((this.f11335a.length - this.f11336b) * 8) - this.f11337c;
    }

    /* JADX INFO: renamed from: b */
    public int m12715b() {
        return this.f11337c;
    }

    /* JADX INFO: renamed from: c */
    public int m12716c() {
        return this.f11336b;
    }

    /* JADX INFO: renamed from: d */
    public int m12717d(int i8) {
        if (i8 < 1 || i8 > 32 || i8 > m12714a()) {
            throw new IllegalArgumentException(String.valueOf(i8));
        }
        int i9 = this.f11337c;
        int i10 = 0;
        if (i9 > 0) {
            int i11 = 8 - i9;
            int iMin = Math.min(i8, i11);
            int i12 = i11 - iMin;
            byte[] bArr = this.f11335a;
            int i13 = this.f11336b;
            int i14 = (((255 >> (8 - iMin)) << i12) & bArr[i13]) >> i12;
            i8 -= iMin;
            int i15 = this.f11337c + iMin;
            this.f11337c = i15;
            if (i15 == 8) {
                this.f11337c = 0;
                this.f11336b = i13 + 1;
            }
            i10 = i14;
        }
        if (i8 > 0) {
            while (i8 >= 8) {
                int i16 = i10 << 8;
                byte[] bArr2 = this.f11335a;
                int i17 = this.f11336b;
                i10 = (bArr2[i17] & 255) | i16;
                this.f11336b = i17 + 1;
                i8 -= 8;
            }
            if (i8 > 0) {
                int i18 = 8 - i8;
                int i19 = ((((255 >> i18) << i18) & this.f11335a[this.f11336b]) >> i18) | (i10 << i8);
                this.f11337c += i8;
                return i19;
            }
        }
        return i10;
    }
}
