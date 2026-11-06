package p204W5;

import java.util.Arrays;

/* JADX INFO: renamed from: W5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2698b implements Cloneable {

    /* JADX INFO: renamed from: n */
    private int f11331n;

    /* JADX INFO: renamed from: o */
    private int f11332o;

    /* JADX INFO: renamed from: p */
    private int f11333p;

    /* JADX INFO: renamed from: q */
    private int[] f11334q;

    public C2698b(int i8) {
        this(i8, i8);
    }

    /* JADX INFO: renamed from: a */
    private String m12695a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f11332o * (this.f11331n + 1));
        for (int i8 = 0; i8 < this.f11332o; i8++) {
            for (int i9 = 0; i9 < this.f11331n; i9++) {
                sb.append(m12700g(i9, i8) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public void m12696b() {
        int length = this.f11334q.length;
        for (int i8 = 0; i8 < length; i8++) {
            this.f11334q[i8] = 0;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2698b clone() {
        return new C2698b(this.f11331n, this.f11332o, this.f11333p, (int[]) this.f11334q.clone());
    }

    /* JADX INFO: renamed from: d */
    public void m12698d() {
        int length = this.f11334q.length;
        for (int i8 = 0; i8 < length; i8++) {
            int[] iArr = this.f11334q;
            iArr[i8] = ~iArr[i8];
        }
    }

    /* JADX INFO: renamed from: e */
    public void m12699e(int i8, int i9) {
        int i10 = (i9 * this.f11333p) + (i8 / 32);
        int[] iArr = this.f11334q;
        iArr[i10] = (1 << (i8 & 31)) ^ iArr[i10];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2698b)) {
            return false;
        }
        C2698b c2698b = (C2698b) obj;
        return this.f11331n == c2698b.f11331n && this.f11332o == c2698b.f11332o && this.f11333p == c2698b.f11333p && Arrays.equals(this.f11334q, c2698b.f11334q);
    }

    /* JADX INFO: renamed from: g */
    public boolean m12700g(int i8, int i9) {
        return ((this.f11334q[(i9 * this.f11333p) + (i8 / 32)] >>> (i8 & 31)) & 1) != 0;
    }

    /* JADX INFO: renamed from: h */
    public int[] m12701h() {
        int length = this.f11334q.length - 1;
        while (length >= 0 && this.f11334q[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i8 = this.f11333p;
        int i9 = length / i8;
        int i10 = (length % i8) * 32;
        int i11 = 31;
        while ((this.f11334q[length] >>> i11) == 0) {
            i11--;
        }
        return new int[]{i10 + i11, i9};
    }

    public int hashCode() {
        int i8 = this.f11331n;
        return (((((((i8 * 31) + i8) * 31) + this.f11332o) * 31) + this.f11333p) * 31) + Arrays.hashCode(this.f11334q);
    }

    /* JADX INFO: renamed from: i */
    public int[] m12702i() {
        int i8 = this.f11331n;
        int i9 = this.f11332o;
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < this.f11332o; i12++) {
            int i13 = 0;
            while (true) {
                int i14 = this.f11333p;
                if (i13 < i14) {
                    int i15 = this.f11334q[(i14 * i12) + i13];
                    if (i15 != 0) {
                        if (i12 < i9) {
                            i9 = i12;
                        }
                        if (i12 > i11) {
                            i11 = i12;
                        }
                        int i16 = i13 * 32;
                        if (i16 < i8) {
                            int i17 = 0;
                            while ((i15 << (31 - i17)) == 0) {
                                i17++;
                            }
                            int i18 = i17 + i16;
                            if (i18 < i8) {
                                i8 = i18;
                            }
                        }
                        if (i16 + 31 > i10) {
                            int i19 = 31;
                            while ((i15 >>> i19) == 0) {
                                i19--;
                            }
                            int i20 = i16 + i19;
                            if (i20 > i10) {
                                i10 = i20;
                            }
                        }
                    }
                    i13++;
                }
            }
        }
        if (i10 < i8 || i11 < i9) {
            return null;
        }
        return new int[]{i8, i9, (i10 - i8) + 1, (i11 - i9) + 1};
    }

    /* JADX INFO: renamed from: j */
    public int m12703j() {
        return this.f11332o;
    }

    /* JADX INFO: renamed from: l */
    public C2697a m12704l(int i8, C2697a c2697a) {
        if (c2697a == null || c2697a.m12687o() < this.f11331n) {
            c2697a = new C2697a(this.f11331n);
        } else {
            c2697a.m12681d();
        }
        int i9 = i8 * this.f11333p;
        for (int i10 = 0; i10 < this.f11333p; i10++) {
            c2697a.m12692w(i10 * 32, this.f11334q[i9 + i10]);
        }
        return c2697a;
    }

    /* JADX INFO: renamed from: o */
    public int[] m12705o() {
        int[] iArr;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            iArr = this.f11334q;
            if (i9 >= iArr.length || iArr[i9] != 0) {
                break;
            }
            i9++;
        }
        if (i9 == iArr.length) {
            return null;
        }
        int i10 = this.f11333p;
        int i11 = i9 / i10;
        int i12 = (i9 % i10) * 32;
        while ((iArr[i9] << (31 - i8)) == 0) {
            i8++;
        }
        return new int[]{i12 + i8, i11};
    }

    /* JADX INFO: renamed from: p */
    public int m12706p() {
        return this.f11331n;
    }

    /* JADX INFO: renamed from: q */
    public void m12707q(int i8) {
        int i9 = i8 % 360;
        if (i9 != 0) {
            if (i9 == 90) {
                m12709t();
                return;
            }
            if (i9 == 180) {
                m12708s();
            } else {
                if (i9 != 270) {
                    throw new IllegalArgumentException("degrees must be a multiple of 0, 90, 180, or 270");
                }
                m12709t();
                m12708s();
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m12708s() {
        C2697a c2697a = new C2697a(this.f11331n);
        C2697a c2697a2 = new C2697a(this.f11331n);
        int i8 = (this.f11332o + 1) / 2;
        for (int i9 = 0; i9 < i8; i9++) {
            c2697a = m12704l(i9, c2697a);
            int i10 = (this.f11332o - 1) - i9;
            c2697a2 = m12704l(i10, c2697a2);
            c2697a.m12690t();
            c2697a2.m12690t();
            m12712x(i9, c2697a2);
            m12712x(i10, c2697a);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m12709t() {
        int i8 = this.f11332o;
        int i9 = this.f11331n;
        int i10 = (i8 + 31) / 32;
        int[] iArr = new int[i10 * i9];
        for (int i11 = 0; i11 < this.f11332o; i11++) {
            for (int i12 = 0; i12 < this.f11331n; i12++) {
                if (((this.f11334q[(this.f11333p * i11) + (i12 / 32)] >>> (i12 & 31)) & 1) != 0) {
                    int i13 = (((i9 - 1) - i12) * i10) + (i11 / 32);
                    iArr[i13] = (1 << (i11 & 31)) | iArr[i13];
                }
            }
        }
        this.f11331n = i8;
        this.f11332o = i9;
        this.f11333p = i10;
        this.f11334q = iArr;
    }

    public String toString() {
        return m12713y("X ", "  ");
    }

    /* JADX INFO: renamed from: u */
    public void m12710u(int i8, int i9) {
        int i10 = (i9 * this.f11333p) + (i8 / 32);
        int[] iArr = this.f11334q;
        iArr[i10] = (1 << (i8 & 31)) | iArr[i10];
    }

    /* JADX INFO: renamed from: w */
    public void m12711w(int i8, int i9, int i10, int i11) {
        if (i9 < 0 || i8 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i11 < 1 || i10 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i12 = i10 + i8;
        int i13 = i11 + i9;
        if (i13 > this.f11332o || i12 > this.f11331n) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i9 < i13) {
            int i14 = this.f11333p * i9;
            for (int i15 = i8; i15 < i12; i15++) {
                int[] iArr = this.f11334q;
                int i16 = (i15 / 32) + i14;
                iArr[i16] = iArr[i16] | (1 << (i15 & 31));
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: x */
    public void m12712x(int i8, C2697a c2697a) {
        int[] iArrM12684i = c2697a.m12684i();
        int[] iArr = this.f11334q;
        int i9 = this.f11333p;
        System.arraycopy(iArrM12684i, 0, iArr, i8 * i9, i9);
    }

    /* JADX INFO: renamed from: y */
    public String m12713y(String str, String str2) {
        return m12695a(str, str2, "\n");
    }

    public C2698b(int i8, int i9) {
        if (i8 < 1 || i9 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f11331n = i8;
        this.f11332o = i9;
        int i10 = (i8 + 31) / 32;
        this.f11333p = i10;
        this.f11334q = new int[i10 * i9];
    }

    private C2698b(int i8, int i9, int i10, int[] iArr) {
        this.f11331n = i8;
        this.f11332o = i9;
        this.f11333p = i10;
        this.f11334q = iArr;
    }
}
