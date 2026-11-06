package p010B0;

import java.nio.charset.Charset;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: B0.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0115F {

    /* JADX INFO: renamed from: a */
    public byte[] f381a;

    /* JADX INFO: renamed from: b */
    private int f382b;

    /* JADX INFO: renamed from: c */
    private int f383c;

    /* JADX INFO: renamed from: d */
    private int f384d;

    public C0115F() {
        this.f381a = AbstractC0144e0.f474f;
    }

    /* JADX INFO: renamed from: a */
    private void m108a() {
        int i8;
        int i9 = this.f382b;
        AbstractC1315o.m5667u(i9 >= 0 && (i9 < (i8 = this.f384d) || (i9 == i8 && this.f383c == 0)));
    }

    /* JADX INFO: renamed from: b */
    public int m109b() {
        return ((this.f384d - this.f382b) * 8) - this.f383c;
    }

    /* JADX INFO: renamed from: c */
    public void m110c() {
        if (this.f383c == 0) {
            return;
        }
        this.f383c = 0;
        this.f382b++;
        m108a();
    }

    /* JADX INFO: renamed from: d */
    public int m111d() {
        AbstractC1315o.m5667u(this.f383c == 0);
        return this.f382b;
    }

    /* JADX INFO: renamed from: e */
    public int m112e() {
        return (this.f382b * 8) + this.f383c;
    }

    /* JADX INFO: renamed from: f */
    public void m113f(int i8, int i9) {
        if (i9 < 32) {
            i8 &= (1 << i9) - 1;
        }
        int iMin = Math.min(8 - this.f383c, i9);
        int i10 = this.f383c;
        int i11 = (8 - i10) - iMin;
        byte[] bArr = this.f381a;
        int i12 = this.f382b;
        byte b9 = (byte) (((65280 >> i10) | ((1 << i11) - 1)) & bArr[i12]);
        bArr[i12] = b9;
        int i13 = i9 - iMin;
        bArr[i12] = (byte) (b9 | ((i8 >>> i13) << i11));
        int i14 = i12 + 1;
        while (i13 > 8) {
            this.f381a[i14] = (byte) (i8 >>> (i13 - 8));
            i13 -= 8;
            i14++;
        }
        int i15 = 8 - i13;
        byte[] bArr2 = this.f381a;
        byte b10 = (byte) (bArr2[i14] & ((1 << i15) - 1));
        bArr2[i14] = b10;
        bArr2[i14] = (byte) (((i8 & ((1 << i13) - 1)) << i15) | b10);
        m125r(i9);
        m108a();
    }

    /* JADX INFO: renamed from: g */
    public boolean m114g() {
        boolean z8 = (this.f381a[this.f382b] & (128 >> this.f383c)) != 0;
        m124q();
        return z8;
    }

    /* JADX INFO: renamed from: h */
    public int m115h(int i8) {
        int i9;
        if (i8 == 0) {
            return 0;
        }
        this.f383c += i8;
        int i10 = 0;
        while (true) {
            i9 = this.f383c;
            if (i9 <= 8) {
                break;
            }
            int i11 = i9 - 8;
            this.f383c = i11;
            byte[] bArr = this.f381a;
            int i12 = this.f382b;
            this.f382b = i12 + 1;
            i10 |= (bArr[i12] & 255) << i11;
        }
        byte[] bArr2 = this.f381a;
        int i13 = this.f382b;
        int i14 = ((-1) >>> (32 - i8)) & (i10 | ((bArr2[i13] & 255) >> (8 - i9)));
        if (i9 == 8) {
            this.f383c = 0;
            this.f382b = i13 + 1;
        }
        m108a();
        return i14;
    }

    /* JADX INFO: renamed from: i */
    public void m116i(byte[] bArr, int i8, int i9) {
        int i10 = (i9 >> 3) + i8;
        while (i8 < i10) {
            byte[] bArr2 = this.f381a;
            int i11 = this.f382b;
            int i12 = i11 + 1;
            this.f382b = i12;
            byte b9 = bArr2[i11];
            int i13 = this.f383c;
            byte b10 = (byte) (b9 << i13);
            bArr[i8] = b10;
            bArr[i8] = (byte) (((255 & bArr2[i12]) >> (8 - i13)) | b10);
            i8++;
        }
        int i14 = i9 & 7;
        if (i14 == 0) {
            return;
        }
        byte b11 = (byte) (bArr[i10] & (255 >> i14));
        bArr[i10] = b11;
        int i15 = this.f383c;
        if (i15 + i14 > 8) {
            byte[] bArr3 = this.f381a;
            int i16 = this.f382b;
            this.f382b = i16 + 1;
            bArr[i10] = (byte) (b11 | ((bArr3[i16] & 255) << i15));
            this.f383c = i15 - 8;
        }
        int i17 = this.f383c + i14;
        this.f383c = i17;
        byte[] bArr4 = this.f381a;
        int i18 = this.f382b;
        bArr[i10] = (byte) (((byte) (((255 & bArr4[i18]) >> (8 - i17)) << (8 - i14))) | bArr[i10]);
        if (i17 == 8) {
            this.f383c = 0;
            this.f382b = i18 + 1;
        }
        m108a();
    }

    /* JADX INFO: renamed from: j */
    public long m117j(int i8) {
        return i8 <= 32 ? AbstractC0144e0.m320A1(m115h(i8)) : AbstractC0144e0.m449z1(m115h(i8 - 32), m115h(32));
    }

    /* JADX INFO: renamed from: k */
    public void m118k(byte[] bArr, int i8, int i9) {
        AbstractC1315o.m5667u(this.f383c == 0);
        System.arraycopy(this.f381a, this.f382b, bArr, i8, i9);
        this.f382b += i9;
        m108a();
    }

    /* JADX INFO: renamed from: l */
    public String m119l(int i8, Charset charset) {
        byte[] bArr = new byte[i8];
        m118k(bArr, 0, i8);
        return new String(bArr, charset);
    }

    /* JADX INFO: renamed from: m */
    public void m120m(C0118I c0118i) {
        m122o(c0118i.m175g(), c0118i.m182l());
        m123p(c0118i.m177h() * 8);
    }

    /* JADX INFO: renamed from: n */
    public void m121n(byte[] bArr) {
        m122o(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: o */
    public void m122o(byte[] bArr, int i8) {
        this.f381a = bArr;
        this.f382b = 0;
        this.f383c = 0;
        this.f384d = i8;
    }

    /* JADX INFO: renamed from: p */
    public void m123p(int i8) {
        int i9 = i8 / 8;
        this.f382b = i9;
        this.f383c = i8 - (i9 * 8);
        m108a();
    }

    /* JADX INFO: renamed from: q */
    public void m124q() {
        int i8 = this.f383c + 1;
        this.f383c = i8;
        if (i8 == 8) {
            this.f383c = 0;
            this.f382b++;
        }
        m108a();
    }

    /* JADX INFO: renamed from: r */
    public void m125r(int i8) {
        int i9 = i8 / 8;
        int i10 = this.f382b + i9;
        this.f382b = i10;
        int i11 = this.f383c + (i8 - (i9 * 8));
        this.f383c = i11;
        if (i11 > 7) {
            this.f382b = i10 + 1;
            this.f383c = i11 - 8;
        }
        m108a();
    }

    /* JADX INFO: renamed from: s */
    public void m126s(int i8) {
        AbstractC1315o.m5667u(this.f383c == 0);
        this.f382b += i8;
        m108a();
    }

    public C0115F(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C0115F(byte[] bArr, int i8) {
        this.f381a = bArr;
        this.f384d = i8;
    }
}
