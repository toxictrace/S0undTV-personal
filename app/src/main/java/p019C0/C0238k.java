package p019C0;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: C0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0238k {

    /* JADX INFO: renamed from: a */
    private byte[] f868a;

    /* JADX INFO: renamed from: b */
    private int f869b;

    /* JADX INFO: renamed from: c */
    private int f870c;

    /* JADX INFO: renamed from: d */
    private int f871d;

    /* JADX INFO: renamed from: e */
    private int f872e;

    public C0238k(byte[] bArr, int i8, int i9) {
        m944j(bArr, i8, i9);
    }

    /* JADX INFO: renamed from: a */
    private void m934a() {
        int i8;
        int i9 = this.f871d;
        AbstractC1315o.m5667u(i9 >= 0 && (i9 < (i8 = this.f869b) || (i9 == i8 && this.f872e == 0)));
    }

    /* JADX INFO: renamed from: g */
    private int m935g() {
        int i8 = 0;
        while (!m940e()) {
            i8++;
        }
        return ((1 << i8) - 1) + (i8 > 0 ? m941f(i8) : 0);
    }

    /* JADX INFO: renamed from: k */
    private boolean m936k(int i8) {
        int i9 = i8 - 2;
        if (this.f870c > i9 || i8 >= this.f869b) {
            return false;
        }
        byte[] bArr = this.f868a;
        return bArr[i8] == 3 && bArr[i9] == 0 && bArr[i8 - 1] == 0;
    }

    /* JADX INFO: renamed from: b */
    public void m937b() {
        int i8 = this.f872e;
        if (i8 > 0) {
            m946m(8 - i8);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m938c(int i8) {
        int i9 = this.f871d;
        int i10 = i8 / 8;
        int i11 = i9 + i10;
        int i12 = (this.f872e + i8) - (i10 * 8);
        if (i12 > 7) {
            i11++;
            i12 -= 8;
        }
        while (true) {
            i9++;
            if (i9 > i11 || i11 > this.f869b) {
                break;
            }
            if (m936k(i9)) {
                i11++;
                i9 += 2;
            }
        }
        int i13 = this.f869b;
        if (i11 >= i13) {
            return i11 == i13 && i12 == 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m939d() {
        int i8 = this.f871d;
        int i9 = this.f872e;
        int i10 = 0;
        while (this.f871d < this.f869b && !m940e()) {
            i10++;
        }
        boolean z8 = this.f871d == this.f869b;
        this.f871d = i8;
        this.f872e = i9;
        return !z8 && m938c((i10 * 2) + 1);
    }

    /* JADX INFO: renamed from: e */
    public boolean m940e() {
        boolean z8 = (this.f868a[this.f871d] & (128 >> this.f872e)) != 0;
        m945l();
        return z8;
    }

    /* JADX INFO: renamed from: f */
    public int m941f(int i8) {
        int i9;
        this.f872e += i8;
        int i10 = 0;
        while (true) {
            i9 = this.f872e;
            int i11 = 2;
            if (i9 <= 8) {
                break;
            }
            int i12 = i9 - 8;
            this.f872e = i12;
            byte[] bArr = this.f868a;
            int i13 = this.f871d;
            i10 |= (bArr[i13] & 255) << i12;
            if (!m936k(i13 + 1)) {
                i11 = 1;
            }
            this.f871d = i13 + i11;
        }
        byte[] bArr2 = this.f868a;
        int i14 = this.f871d;
        int i15 = ((-1) >>> (32 - i8)) & (i10 | ((bArr2[i14] & 255) >> (8 - i9)));
        if (i9 == 8) {
            this.f872e = 0;
            this.f871d = i14 + (m936k(i14 + 1) ? 2 : 1);
        }
        m934a();
        return i15;
    }

    /* JADX INFO: renamed from: h */
    public int m942h() {
        int iM935g = m935g();
        return (iM935g % 2 == 0 ? -1 : 1) * ((iM935g + 1) / 2);
    }

    /* JADX INFO: renamed from: i */
    public int m943i() {
        return m935g();
    }

    /* JADX INFO: renamed from: j */
    public void m944j(byte[] bArr, int i8, int i9) {
        this.f868a = bArr;
        this.f870c = i8;
        this.f871d = i8;
        this.f869b = i9;
        this.f872e = 0;
        m934a();
    }

    /* JADX INFO: renamed from: l */
    public void m945l() {
        int i8 = this.f872e + 1;
        this.f872e = i8;
        if (i8 == 8) {
            this.f872e = 0;
            int i9 = this.f871d;
            this.f871d = i9 + (m936k(i9 + 1) ? 2 : 1);
        }
        m934a();
    }

    /* JADX INFO: renamed from: m */
    public void m946m(int i8) {
        int i9 = this.f871d;
        int i10 = i8 / 8;
        int i11 = i9 + i10;
        this.f871d = i11;
        int i12 = this.f872e + (i8 - (i10 * 8));
        this.f872e = i12;
        if (i12 > 7) {
            this.f871d = i11 + 1;
            this.f872e = i12 - 8;
        }
        while (true) {
            i9++;
            if (i9 > this.f871d) {
                m934a();
                return;
            } else if (m936k(i9)) {
                this.f871d++;
                i9 += 2;
            }
        }
    }
}
