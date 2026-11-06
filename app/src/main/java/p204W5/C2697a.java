package p204W5;

import java.util.Arrays;

/* JADX INFO: renamed from: W5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2697a implements Cloneable {

    /* JADX INFO: renamed from: p */
    private static final int[] f11328p = new int[0];

    /* JADX INFO: renamed from: n */
    private int[] f11329n;

    /* JADX INFO: renamed from: o */
    private int f11330o;

    public C2697a() {
        this.f11330o = 0;
        this.f11329n = f11328p;
    }

    /* JADX INFO: renamed from: g */
    private void m12676g(int i8) {
        if (i8 > this.f11329n.length * 32) {
            int[] iArrM12677s = m12677s((int) Math.ceil(i8 / 0.75f));
            int[] iArr = this.f11329n;
            System.arraycopy(iArr, 0, iArrM12677s, 0, iArr.length);
            this.f11329n = iArrM12677s;
        }
    }

    /* JADX INFO: renamed from: s */
    private static int[] m12677s(int i8) {
        return new int[(i8 + 31) / 32];
    }

    /* JADX INFO: renamed from: a */
    public void m12678a(boolean z8) {
        m12676g(this.f11330o + 1);
        if (z8) {
            int[] iArr = this.f11329n;
            int i8 = this.f11330o;
            int i9 = i8 / 32;
            iArr[i9] = (1 << (i8 & 31)) | iArr[i9];
        }
        this.f11330o++;
    }

    /* JADX INFO: renamed from: b */
    public void m12679b(C2697a c2697a) {
        int i8 = c2697a.f11330o;
        m12676g(this.f11330o + i8);
        for (int i9 = 0; i9 < i8; i9++) {
            m12678a(c2697a.m12683h(i9));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m12680c(int i8, int i9) {
        if (i9 < 0 || i9 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i10 = this.f11330o;
        m12676g(i10 + i9);
        for (int i11 = i9 - 1; i11 >= 0; i11--) {
            if (((1 << i11) & i8) != 0) {
                int[] iArr = this.f11329n;
                int i12 = i10 / 32;
                iArr[i12] = iArr[i12] | (1 << (i10 & 31));
            }
            i10++;
        }
        this.f11330o = i10;
    }

    /* JADX INFO: renamed from: d */
    public void m12681d() {
        int length = this.f11329n.length;
        for (int i8 = 0; i8 < length; i8++) {
            this.f11329n[i8] = 0;
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C2697a clone() {
        return new C2697a((int[]) this.f11329n.clone(), this.f11330o);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2697a)) {
            return false;
        }
        C2697a c2697a = (C2697a) obj;
        return this.f11330o == c2697a.f11330o && Arrays.equals(this.f11329n, c2697a.f11329n);
    }

    /* JADX INFO: renamed from: h */
    public boolean m12683h(int i8) {
        return ((1 << (i8 & 31)) & this.f11329n[i8 / 32]) != 0;
    }

    public int hashCode() {
        return (this.f11330o * 31) + Arrays.hashCode(this.f11329n);
    }

    /* JADX INFO: renamed from: i */
    public int[] m12684i() {
        return this.f11329n;
    }

    /* JADX INFO: renamed from: j */
    public int m12685j(int i8) {
        int i9 = this.f11330o;
        if (i8 >= i9) {
            return i9;
        }
        int i10 = i8 / 32;
        int i11 = (-(1 << (i8 & 31))) & this.f11329n[i10];
        while (i11 == 0) {
            i10++;
            int[] iArr = this.f11329n;
            if (i10 == iArr.length) {
                return this.f11330o;
            }
            i11 = iArr[i10];
        }
        return Math.min((i10 * 32) + Integer.numberOfTrailingZeros(i11), this.f11330o);
    }

    /* JADX INFO: renamed from: l */
    public int m12686l(int i8) {
        int i9 = this.f11330o;
        if (i8 >= i9) {
            return i9;
        }
        int i10 = i8 / 32;
        int i11 = (-(1 << (i8 & 31))) & (~this.f11329n[i10]);
        while (i11 == 0) {
            i10++;
            int[] iArr = this.f11329n;
            if (i10 == iArr.length) {
                return this.f11330o;
            }
            i11 = ~iArr[i10];
        }
        return Math.min((i10 * 32) + Integer.numberOfTrailingZeros(i11), this.f11330o);
    }

    /* JADX INFO: renamed from: o */
    public int m12687o() {
        return this.f11330o;
    }

    /* JADX INFO: renamed from: p */
    public int m12688p() {
        return (this.f11330o + 7) / 8;
    }

    /* JADX INFO: renamed from: q */
    public boolean m12689q(int i8, int i9, boolean z8) {
        if (i9 < i8 || i8 < 0 || i9 > this.f11330o) {
            throw new IllegalArgumentException();
        }
        if (i9 == i8) {
            return true;
        }
        int i10 = i9 - 1;
        int i11 = i8 / 32;
        int i12 = i10 / 32;
        int i13 = i11;
        while (i13 <= i12) {
            int i14 = (2 << (i13 >= i12 ? 31 & i10 : 31)) - (1 << (i13 > i11 ? 0 : i8 & 31));
            int i15 = this.f11329n[i13] & i14;
            if (!z8) {
                i14 = 0;
            }
            if (i15 != i14) {
                return false;
            }
            i13++;
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public void m12690t() {
        int[] iArr = new int[this.f11329n.length];
        int i8 = (this.f11330o - 1) / 32;
        int i9 = i8 + 1;
        for (int i10 = 0; i10 < i9; i10++) {
            iArr[i8 - i10] = Integer.reverse(this.f11329n[i10]);
        }
        int i11 = this.f11330o;
        int i12 = i9 * 32;
        if (i11 != i12) {
            int i13 = i12 - i11;
            int i14 = iArr[0] >>> i13;
            for (int i15 = 1; i15 < i9; i15++) {
                int i16 = iArr[i15];
                iArr[i15 - 1] = i14 | (i16 << (32 - i13));
                i14 = i16 >>> i13;
            }
            iArr[i8] = i14;
        }
        this.f11329n = iArr;
    }

    public String toString() {
        int i8 = this.f11330o;
        StringBuilder sb = new StringBuilder(i8 + (i8 / 8) + 1);
        for (int i9 = 0; i9 < this.f11330o; i9++) {
            if ((i9 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(m12683h(i9) ? 'X' : '.');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m12691u(int i8) {
        int[] iArr = this.f11329n;
        int i9 = i8 / 32;
        iArr[i9] = (1 << (i8 & 31)) | iArr[i9];
    }

    /* JADX INFO: renamed from: w */
    public void m12692w(int i8, int i9) {
        this.f11329n[i8 / 32] = i9;
    }

    /* JADX INFO: renamed from: x */
    public void m12693x(int i8, byte[] bArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = 0;
            for (int i13 = 0; i13 < 8; i13++) {
                if (m12683h(i8)) {
                    i12 |= 1 << (7 - i13);
                }
                i8++;
            }
            bArr[i9 + i11] = (byte) i12;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m12694y(C2697a c2697a) {
        if (this.f11330o != c2697a.f11330o) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i8 = 0;
        while (true) {
            int[] iArr = this.f11329n;
            if (i8 >= iArr.length) {
                return;
            }
            iArr[i8] = iArr[i8] ^ c2697a.f11329n[i8];
            i8++;
        }
    }

    public C2697a(int i8) {
        this.f11330o = i8;
        this.f11329n = m12677s(i8);
    }

    C2697a(int[] iArr, int i8) {
        this.f11329n = iArr;
        this.f11330o = i8;
    }
}
