package p415s6;

import android.graphics.Rect;

/* JADX INFO: renamed from: s6.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7263n {

    /* JADX INFO: renamed from: a */
    private byte[] f31431a;

    /* JADX INFO: renamed from: b */
    private int f31432b;

    /* JADX INFO: renamed from: c */
    private int f31433c;

    public C7263n(byte[] bArr, int i8, int i9) {
        this.f31431a = bArr;
        this.f31432b = i8;
        this.f31433c = i9;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m34066e(byte[] bArr, int i8, int i9) {
        int i10 = i8 * i9;
        byte[] bArr2 = new byte[i10];
        int i11 = i10 - 1;
        for (int i12 = 0; i12 < i10; i12++) {
            bArr2[i11] = bArr[i12];
            i11--;
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m34067f(byte[] bArr, int i8, int i9) {
        int i10 = i8 * i9;
        byte[] bArr2 = new byte[i10];
        int i11 = i10 - 1;
        for (int i12 = 0; i12 < i8; i12++) {
            for (int i13 = i9 - 1; i13 >= 0; i13--) {
                bArr2[i11] = bArr[(i13 * i8) + i12];
                i11--;
            }
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m34068g(byte[] bArr, int i8, int i9) {
        byte[] bArr2 = new byte[i8 * i9];
        int i10 = 0;
        for (int i11 = 0; i11 < i8; i11++) {
            for (int i12 = i9 - 1; i12 >= 0; i12--) {
                bArr2[i10] = bArr[(i12 * i8) + i11];
                i10++;
            }
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public C7263n m34069a(Rect rect, int i8) {
        int iWidth = rect.width() / i8;
        int iHeight = rect.height() / i8;
        int i9 = rect.top;
        byte[] bArr = new byte[iWidth * iHeight];
        if (i8 == 1) {
            int i10 = (i9 * this.f31432b) + rect.left;
            for (int i11 = 0; i11 < iHeight; i11++) {
                System.arraycopy(this.f31431a, i10, bArr, i11 * iWidth, iWidth);
                i10 += this.f31432b;
            }
        } else {
            int i12 = (i9 * this.f31432b) + rect.left;
            for (int i13 = 0; i13 < iHeight; i13++) {
                int i14 = i13 * iWidth;
                int i15 = i12;
                for (int i16 = 0; i16 < iWidth; i16++) {
                    bArr[i14] = this.f31431a[i15];
                    i15 += i8;
                    i14++;
                }
                i12 += this.f31432b * i8;
            }
        }
        return new C7263n(bArr, iWidth, iHeight);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m34070b() {
        return this.f31431a;
    }

    /* JADX INFO: renamed from: c */
    public int m34071c() {
        return this.f31433c;
    }

    /* JADX INFO: renamed from: d */
    public int m34072d() {
        return this.f31432b;
    }

    /* JADX INFO: renamed from: h */
    public C7263n m34073h(int i8) {
        if (i8 == 90) {
            return new C7263n(m34068g(this.f31431a, this.f31432b, this.f31433c), this.f31433c, this.f31432b);
        }
        if (i8 != 180) {
            return i8 != 270 ? this : new C7263n(m34067f(this.f31431a, this.f31432b, this.f31433c), this.f31433c, this.f31432b);
        }
        return new C7263n(m34066e(this.f31431a, this.f31432b, this.f31433c), this.f31432b, this.f31433c);
    }
}
