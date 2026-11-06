package p276d8;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p169S6.AbstractC2364j;
import p286e8.AbstractC6031g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5915b0 extends C5926h {

    /* JADX INFO: renamed from: s */
    private final transient byte[][] f26408s;

    /* JADX INFO: renamed from: t */
    private final transient int[] f26409t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5915b0(byte[][] bArr, int[] iArr) {
        super(C5926h.f26437r.m29789o());
        AbstractC6232n.m31003e(bArr, "segments");
        AbstractC6232n.m31003e(iArr, "directory");
        this.f26408s = bArr;
        this.f26409t = iArr;
    }

    /* JADX INFO: renamed from: S */
    private final C5926h m29677S() {
        return new C5926h(mo29683N());
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: C */
    public boolean mo29678C(int i8, C5926h c5926h, int i9, int i10) {
        AbstractC6232n.m31003e(c5926h, "other");
        if (i8 < 0 || i8 > size() - i10) {
            return false;
        }
        int i11 = i10 + i8;
        int iM30454b = AbstractC6031g.m30454b(this, i8);
        while (i8 < i11) {
            int i12 = iM30454b == 0 ? 0 : m29685Q()[iM30454b - 1];
            int i13 = m29685Q()[iM30454b] - i12;
            int i14 = m29685Q()[m29686R().length + iM30454b];
            int iMin = Math.min(i11, i13 + i12) - i8;
            if (!c5926h.mo29679D(i9, m29686R()[iM30454b], i14 + (i8 - i12), iMin)) {
                return false;
            }
            i9 += iMin;
            i8 += iMin;
            iM30454b++;
        }
        return true;
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: D */
    public boolean mo29679D(int i8, byte[] bArr, int i9, int i10) {
        AbstractC6232n.m31003e(bArr, "other");
        if (i8 < 0 || i8 > size() - i10 || i9 < 0 || i9 > bArr.length - i10) {
            return false;
        }
        int i11 = i10 + i8;
        int iM30454b = AbstractC6031g.m30454b(this, i8);
        while (i8 < i11) {
            int i12 = iM30454b == 0 ? 0 : m29685Q()[iM30454b - 1];
            int i13 = m29685Q()[iM30454b] - i12;
            int i14 = m29685Q()[m29686R().length + iM30454b];
            int iMin = Math.min(i11, i13 + i12) - i8;
            if (!AbstractC5914b.m29670a(m29686R()[iM30454b], i14 + (i8 - i12), bArr, i9, iMin)) {
                return false;
            }
            i9 += iMin;
            i8 += iMin;
            iM30454b++;
        }
        return true;
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: J */
    public String mo29680J(Charset charset) {
        AbstractC6232n.m31003e(charset, "charset");
        return m29677S().mo29680J(charset);
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: K */
    public C5926h mo29681K(int i8, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i8 + " < 0").toString());
        }
        if (i9 > size()) {
            throw new IllegalArgumentException(("endIndex=" + i9 + " > length(" + size() + ')').toString());
        }
        int i10 = i9 - i8;
        if (i10 < 0) {
            throw new IllegalArgumentException(("endIndex=" + i9 + " < beginIndex=" + i8).toString());
        }
        if (i8 == 0 && i9 == size()) {
            return this;
        }
        if (i8 == i9) {
            return C5926h.f26437r;
        }
        int iM30454b = AbstractC6031g.m30454b(this, i8);
        int iM30454b2 = AbstractC6031g.m30454b(this, i9 - 1);
        byte[][] bArr = (byte[][]) AbstractC2364j.m10991n(m29686R(), iM30454b, iM30454b2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iM30454b <= iM30454b2) {
            int i11 = iM30454b;
            int i12 = 0;
            while (true) {
                iArr[i12] = Math.min(m29685Q()[i11] - i8, i10);
                int i13 = i12 + 1;
                iArr[i12 + bArr.length] = m29685Q()[m29686R().length + i11];
                if (i11 == iM30454b2) {
                    break;
                }
                i11++;
                i12 = i13;
            }
        }
        int i14 = iM30454b != 0 ? m29685Q()[iM30454b - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i8 - i14);
        return new C5915b0(bArr, iArr);
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: M */
    public C5926h mo29682M() {
        return m29677S().mo29682M();
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: N */
    public byte[] mo29683N() {
        byte[] bArr = new byte[size()];
        int length = m29686R().length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < length) {
            int i11 = m29685Q()[length + i8];
            int i12 = m29685Q()[i8];
            int i13 = i12 - i9;
            AbstractC2364j.m10983f(m29686R()[i8], bArr, i10, i11, i11 + i13);
            i10 += i13;
            i8++;
            i9 = i12;
        }
        return bArr;
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: P */
    public void mo29684P(C5920e c5920e, int i8, int i9) {
        AbstractC6232n.m31003e(c5920e, "buffer");
        int i10 = i8 + i9;
        int iM30454b = AbstractC6031g.m30454b(this, i8);
        while (i8 < i10) {
            int i11 = iM30454b == 0 ? 0 : m29685Q()[iM30454b - 1];
            int i12 = m29685Q()[iM30454b] - i11;
            int i13 = m29685Q()[m29686R().length + iM30454b];
            int iMin = Math.min(i10, i12 + i11) - i8;
            int i14 = i13 + (i8 - i11);
            C5911Z c5911z = new C5911Z(m29686R()[iM30454b], i14, i14 + iMin, true, false);
            C5911Z c5911z2 = c5920e.f26420n;
            if (c5911z2 == null) {
                c5911z.f26400g = c5911z;
                c5911z.f26399f = c5911z;
                c5920e.f26420n = c5911z;
            } else {
                AbstractC6232n.m31000b(c5911z2);
                C5911Z c5911z3 = c5911z2.f26400g;
                AbstractC6232n.m31000b(c5911z3);
                c5911z3.m29659c(c5911z);
            }
            i8 += iMin;
            iM30454b++;
        }
        c5920e.m29729S0(c5920e.size() + ((long) i9));
    }

    /* JADX INFO: renamed from: Q */
    public final int[] m29685Q() {
        return this.f26409t;
    }

    /* JADX INFO: renamed from: R */
    public final byte[][] m29686R() {
        return this.f26408s;
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: b */
    public String mo29687b(boolean z8) {
        return m29677S().mo29687b(z8);
    }

    @Override // p276d8.C5926h
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5926h) {
            C5926h c5926h = (C5926h) obj;
            if (c5926h.size() == size() && mo29678C(0, c5926h, 0, size())) {
                return true;
            }
        }
        return false;
    }

    @Override // p276d8.C5926h
    public int hashCode() {
        int iM29790p = m29790p();
        if (iM29790p != 0) {
            return iM29790p;
        }
        int length = m29686R().length;
        int i8 = 0;
        int i9 = 1;
        int i10 = 0;
        while (i8 < length) {
            int i11 = m29685Q()[length + i8];
            int i12 = m29685Q()[i8];
            byte[] bArr = m29686R()[i8];
            int i13 = (i12 - i10) + i11;
            while (i11 < i13) {
                i9 = (i9 * 31) + bArr[i11];
                i11++;
            }
            i8++;
            i10 = i12;
        }
        m29780E(i9);
        return i9;
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: j */
    public C5926h mo29688j(String str) throws NoSuchAlgorithmException {
        AbstractC6232n.m31003e(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = m29686R().length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            int i10 = m29685Q()[length + i8];
            int i11 = m29685Q()[i8];
            messageDigest.update(m29686R()[i8], i10, i11 - i9);
            i8++;
            i9 = i11;
        }
        byte[] bArrDigest = messageDigest.digest();
        AbstractC6232n.m31000b(bArrDigest);
        return new C5926h(bArrDigest);
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: q */
    public int mo29689q() {
        return m29685Q()[m29686R().length - 1];
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: s */
    public String mo29690s() {
        return m29677S().mo29690s();
    }

    @Override // p276d8.C5926h
    public String toString() {
        return m29677S().toString();
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: u */
    public int mo29691u(byte[] bArr, int i8) {
        AbstractC6232n.m31003e(bArr, "other");
        return m29677S().mo29691u(bArr, i8);
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: w */
    public byte[] mo29692w() {
        return mo29683N();
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: x */
    public byte mo29693x(int i8) {
        AbstractC5914b.m29671b(m29685Q()[m29686R().length - 1], i8, 1L);
        int iM30454b = AbstractC6031g.m30454b(this, i8);
        return m29686R()[iM30454b][(i8 - (iM30454b == 0 ? 0 : m29685Q()[iM30454b - 1])) + m29685Q()[m29686R().length + iM30454b]];
    }

    @Override // p276d8.C5926h
    /* JADX INFO: renamed from: z */
    public int mo29694z(byte[] bArr, int i8) {
        AbstractC6232n.m31003e(bArr, "other");
        return m29677S().mo29694z(bArr, i8);
    }
}
