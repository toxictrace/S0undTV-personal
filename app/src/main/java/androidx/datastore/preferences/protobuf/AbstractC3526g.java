package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3526g {

    /* JADX INFO: renamed from: f */
    private static volatile int f15211f = 100;

    /* JADX INFO: renamed from: a */
    int f15212a;

    /* JADX INFO: renamed from: b */
    int f15213b;

    /* JADX INFO: renamed from: c */
    int f15214c;

    /* JADX INFO: renamed from: d */
    C3528h f15215d;

    /* JADX INFO: renamed from: e */
    private boolean f15216e;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends AbstractC3526g {

        /* JADX INFO: renamed from: g */
        private final byte[] f15217g;

        /* JADX INFO: renamed from: h */
        private final boolean f15218h;

        /* JADX INFO: renamed from: i */
        private int f15219i;

        /* JADX INFO: renamed from: j */
        private int f15220j;

        /* JADX INFO: renamed from: k */
        private int f15221k;

        /* JADX INFO: renamed from: l */
        private int f15222l;

        /* JADX INFO: renamed from: m */
        private int f15223m;

        /* JADX INFO: renamed from: n */
        private boolean f15224n;

        /* JADX INFO: renamed from: o */
        private int f15225o;

        /* JADX INFO: renamed from: O */
        private void m16371O() {
            int i8 = this.f15219i + this.f15220j;
            this.f15219i = i8;
            int i9 = i8 - this.f15222l;
            int i10 = this.f15225o;
            if (i9 <= i10) {
                this.f15220j = 0;
                return;
            }
            int i11 = i9 - i10;
            this.f15220j = i11;
            this.f15219i = i8 - i11;
        }

        /* JADX INFO: renamed from: Q */
        private void m16372Q() throws C3547v {
            if (this.f15219i - this.f15221k >= 10) {
                m16373R();
            } else {
                m16374S();
            }
        }

        /* JADX INFO: renamed from: R */
        private void m16373R() throws C3547v {
            for (int i8 = 0; i8 < 10; i8++) {
                byte[] bArr = this.f15217g;
                int i9 = this.f15221k;
                this.f15221k = i9 + 1;
                if (bArr[i9] >= 0) {
                    return;
                }
            }
            throw C3547v.m16806f();
        }

        /* JADX INFO: renamed from: S */
        private void m16374S() throws C3547v {
            for (int i8 = 0; i8 < 10; i8++) {
                if (m16375H() >= 0) {
                    return;
                }
            }
            throw C3547v.m16806f();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: A */
        public String mo16345A() throws C3547v {
            int iM16379L = m16379L();
            if (iM16379L > 0) {
                int i8 = this.f15219i;
                int i9 = this.f15221k;
                if (iM16379L <= i8 - i9) {
                    String str = new String(this.f15217g, i9, iM16379L, AbstractC3546u.f15414b);
                    this.f15221k += iM16379L;
                    return str;
                }
            }
            if (iM16379L == 0) {
                return "";
            }
            if (iM16379L < 0) {
                throw C3547v.m16807g();
            }
            throw C3547v.m16811m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: B */
        public String mo16346B() throws C3547v {
            int iM16379L = m16379L();
            if (iM16379L > 0) {
                int i8 = this.f15219i;
                int i9 = this.f15221k;
                if (iM16379L <= i8 - i9) {
                    String strM16679a = AbstractC3533j0.m16679a(this.f15217g, i9, iM16379L);
                    this.f15221k += iM16379L;
                    return strM16679a;
                }
            }
            if (iM16379L == 0) {
                return "";
            }
            if (iM16379L <= 0) {
                throw C3547v.m16807g();
            }
            throw C3547v.m16811m();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: C */
        public int mo16347C() throws C3547v {
            if (mo16355f()) {
                this.f15223m = 0;
                return 0;
            }
            int iM16379L = m16379L();
            this.f15223m = iM16379L;
            if (AbstractC3535k0.m16704a(iM16379L) != 0) {
                return this.f15223m;
            }
            throw C3547v.m16803c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: D */
        public int mo16348D() {
            return m16379L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: E */
        public long mo16349E() {
            return m16380M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: F */
        public boolean mo16350F(int i8) throws C3547v {
            int iM16705b = AbstractC3535k0.m16705b(i8);
            if (iM16705b == 0) {
                m16372Q();
                return true;
            }
            if (iM16705b == 1) {
                m16382P(8);
                return true;
            }
            if (iM16705b == 2) {
                m16382P(m16379L());
                return true;
            }
            if (iM16705b == 3) {
                m16351G();
                mo16352a(AbstractC3535k0.m16706c(AbstractC3535k0.m16704a(i8), 4));
                return true;
            }
            if (iM16705b == 4) {
                return false;
            }
            if (iM16705b != 5) {
                throw C3547v.m16805e();
            }
            m16382P(4);
            return true;
        }

        /* JADX INFO: renamed from: H */
        public byte m16375H() throws C3547v {
            int i8 = this.f15221k;
            if (i8 == this.f15219i) {
                throw C3547v.m16811m();
            }
            byte[] bArr = this.f15217g;
            this.f15221k = i8 + 1;
            return bArr[i8];
        }

        /* JADX INFO: renamed from: I */
        public byte[] m16376I(int i8) throws C3547v {
            if (i8 > 0) {
                int i9 = this.f15219i;
                int i10 = this.f15221k;
                if (i8 <= i9 - i10) {
                    int i11 = i8 + i10;
                    this.f15221k = i11;
                    return Arrays.copyOfRange(this.f15217g, i10, i11);
                }
            }
            if (i8 > 0) {
                throw C3547v.m16811m();
            }
            if (i8 == 0) {
                return AbstractC3546u.f15416d;
            }
            throw C3547v.m16807g();
        }

        /* JADX INFO: renamed from: J */
        public int m16377J() throws C3547v {
            int i8 = this.f15221k;
            if (this.f15219i - i8 < 4) {
                throw C3547v.m16811m();
            }
            byte[] bArr = this.f15217g;
            this.f15221k = i8 + 4;
            return ((bArr[i8 + 3] & 255) << 24) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: K */
        public long m16378K() throws C3547v {
            int i8 = this.f15221k;
            if (this.f15219i - i8 < 8) {
                throw C3547v.m16811m();
            }
            byte[] bArr = this.f15217g;
            this.f15221k = i8 + 8;
            return ((((long) bArr[i8 + 7]) & 255) << 56) | (((long) bArr[i8]) & 255) | ((((long) bArr[i8 + 1]) & 255) << 8) | ((((long) bArr[i8 + 2]) & 255) << 16) | ((((long) bArr[i8 + 3]) & 255) << 24) | ((((long) bArr[i8 + 4]) & 255) << 32) | ((((long) bArr[i8 + 5]) & 255) << 40) | ((((long) bArr[i8 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: L */
        public int m16379L() {
            int i8;
            int i9 = this.f15221k;
            int i10 = this.f15219i;
            if (i10 != i9) {
                byte[] bArr = this.f15217g;
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    this.f15221k = i11;
                    return b9;
                }
                if (i10 - i11 >= 9) {
                    int i12 = i9 + 2;
                    int i13 = (bArr[i11] << 7) ^ b9;
                    if (i13 < 0) {
                        i8 = i13 ^ (-128);
                    } else {
                        int i14 = i9 + 3;
                        int i15 = (bArr[i12] << 14) ^ i13;
                        if (i15 >= 0) {
                            i8 = i15 ^ 16256;
                        } else {
                            int i16 = i9 + 4;
                            int i17 = i15 ^ (bArr[i14] << 21);
                            if (i17 < 0) {
                                i8 = (-2080896) ^ i17;
                            } else {
                                i14 = i9 + 5;
                                byte b10 = bArr[i16];
                                int i18 = (i17 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i16 = i9 + 6;
                                    if (bArr[i14] < 0) {
                                        i14 = i9 + 7;
                                        if (bArr[i16] < 0) {
                                            i16 = i9 + 8;
                                            if (bArr[i14] < 0) {
                                                i14 = i9 + 9;
                                                if (bArr[i16] < 0) {
                                                    int i19 = i9 + 10;
                                                    if (bArr[i14] >= 0) {
                                                        i12 = i19;
                                                        i8 = i18;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i8 = i18;
                                }
                                i8 = i18;
                            }
                            i12 = i16;
                        }
                        i12 = i14;
                    }
                    this.f15221k = i12;
                    return i8;
                }
            }
            return (int) m16381N();
        }

        /* JADX INFO: renamed from: M */
        public long m16380M() {
            long j8;
            long j9;
            long j10;
            long j11;
            int i8 = this.f15221k;
            int i9 = this.f15219i;
            if (i9 != i8) {
                byte[] bArr = this.f15217g;
                int i10 = i8 + 1;
                byte b9 = bArr[i8];
                if (b9 >= 0) {
                    this.f15221k = i10;
                    return b9;
                }
                if (i9 - i10 >= 9) {
                    int i11 = i8 + 2;
                    int i12 = (bArr[i10] << 7) ^ b9;
                    if (i12 < 0) {
                        j8 = i12 ^ (-128);
                    } else {
                        int i13 = i8 + 3;
                        int i14 = (bArr[i11] << 14) ^ i12;
                        if (i14 >= 0) {
                            j8 = i14 ^ 16256;
                            i11 = i13;
                        } else {
                            int i15 = i8 + 4;
                            int i16 = i14 ^ (bArr[i13] << 21);
                            if (i16 < 0) {
                                j11 = (-2080896) ^ i16;
                            } else {
                                long j12 = i16;
                                i11 = i8 + 5;
                                long j13 = j12 ^ (((long) bArr[i15]) << 28);
                                if (j13 >= 0) {
                                    j10 = 266354560;
                                } else {
                                    i15 = i8 + 6;
                                    long j14 = j13 ^ (((long) bArr[i11]) << 35);
                                    if (j14 < 0) {
                                        j9 = -34093383808L;
                                    } else {
                                        i11 = i8 + 7;
                                        j13 = j14 ^ (((long) bArr[i15]) << 42);
                                        if (j13 >= 0) {
                                            j10 = 4363953127296L;
                                        } else {
                                            i15 = i8 + 8;
                                            j14 = j13 ^ (((long) bArr[i11]) << 49);
                                            if (j14 < 0) {
                                                j9 = -558586000294016L;
                                            } else {
                                                i11 = i8 + 9;
                                                long j15 = (j14 ^ (((long) bArr[i15]) << 56)) ^ 71499008037633920L;
                                                if (j15 < 0) {
                                                    int i17 = i8 + 10;
                                                    if (bArr[i11] >= 0) {
                                                        i11 = i17;
                                                    }
                                                }
                                                j8 = j15;
                                            }
                                        }
                                    }
                                    j11 = j9 ^ j14;
                                }
                                j8 = j10 ^ j13;
                            }
                            i11 = i15;
                            j8 = j11;
                        }
                    }
                    this.f15221k = i11;
                    return j8;
                }
            }
            return m16381N();
        }

        /* JADX INFO: renamed from: N */
        long m16381N() throws C3547v {
            long j8 = 0;
            for (int i8 = 0; i8 < 64; i8 += 7) {
                byte bM16375H = m16375H();
                j8 |= ((long) (bM16375H & 127)) << i8;
                if ((bM16375H & 128) == 0) {
                    return j8;
                }
            }
            throw C3547v.m16806f();
        }

        /* JADX INFO: renamed from: P */
        public void m16382P(int i8) throws C3547v {
            if (i8 >= 0) {
                int i9 = this.f15219i;
                int i10 = this.f15221k;
                if (i8 <= i9 - i10) {
                    this.f15221k = i10 + i8;
                    return;
                }
            }
            if (i8 >= 0) {
                throw C3547v.m16811m();
            }
            throw C3547v.m16807g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: a */
        public void mo16352a(int i8) throws C3547v {
            if (this.f15223m != i8) {
                throw C3547v.m16802b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: e */
        public int mo16354e() {
            return this.f15221k - this.f15222l;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: f */
        public boolean mo16355f() {
            return this.f15221k == this.f15219i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: l */
        public void mo16356l(int i8) {
            this.f15225o = i8;
            m16371O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: m */
        public int mo16357m(int i8) throws C3547v {
            if (i8 < 0) {
                throw C3547v.m16807g();
            }
            int iMo16354e = i8 + mo16354e();
            if (iMo16354e < 0) {
                throw C3547v.m16808h();
            }
            int i9 = this.f15225o;
            if (iMo16354e > i9) {
                throw C3547v.m16811m();
            }
            this.f15225o = iMo16354e;
            m16371O();
            return i9;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: n */
        public boolean mo16358n() {
            return m16380M() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: o */
        public AbstractC3524f mo16359o() {
            int iM16379L = m16379L();
            if (iM16379L > 0) {
                int i8 = this.f15219i;
                int i9 = this.f15221k;
                if (iM16379L <= i8 - i9) {
                    AbstractC3524f abstractC3524fM16295C = (this.f15218h && this.f15224n) ? AbstractC3524f.m16295C(this.f15217g, i9, iM16379L) : AbstractC3524f.m16300m(this.f15217g, i9, iM16379L);
                    this.f15221k += iM16379L;
                    return abstractC3524fM16295C;
                }
            }
            return iM16379L == 0 ? AbstractC3524f.f15200o : AbstractC3524f.m16294B(m16376I(iM16379L));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: p */
        public double mo16360p() {
            return Double.longBitsToDouble(m16378K());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: q */
        public int mo16361q() {
            return m16379L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: r */
        public int mo16362r() {
            return m16377J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: s */
        public long mo16363s() {
            return m16378K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: t */
        public float mo16364t() {
            return Float.intBitsToFloat(m16377J());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: u */
        public int mo16365u() {
            return m16379L();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: v */
        public long mo16366v() {
            return m16380M();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: w */
        public int mo16367w() {
            return m16377J();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: x */
        public long mo16368x() {
            return m16378K();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: y */
        public int mo16369y() {
            return AbstractC3526g.m16338c(m16379L());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: z */
        public long mo16370z() {
            return AbstractC3526g.m16339d(m16380M());
        }

        private b(byte[] bArr, int i8, int i9, boolean z8) {
            super();
            this.f15225o = Integer.MAX_VALUE;
            this.f15217g = bArr;
            this.f15219i = i9 + i8;
            this.f15221k = i8;
            this.f15222l = i8;
            this.f15218h = z8;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c extends AbstractC3526g {

        /* JADX INFO: renamed from: g */
        private final InputStream f15226g;

        /* JADX INFO: renamed from: h */
        private final byte[] f15227h;

        /* JADX INFO: renamed from: i */
        private int f15228i;

        /* JADX INFO: renamed from: j */
        private int f15229j;

        /* JADX INFO: renamed from: k */
        private int f15230k;

        /* JADX INFO: renamed from: l */
        private int f15231l;

        /* JADX INFO: renamed from: m */
        private int f15232m;

        /* JADX INFO: renamed from: n */
        private int f15233n;

        /* JADX INFO: renamed from: H */
        private static int m16383H(InputStream inputStream) throws C3547v {
            try {
                return inputStream.available();
            } catch (C3547v e9) {
                e9.m16813j();
                throw e9;
            }
        }

        /* JADX INFO: renamed from: I */
        private static int m16384I(InputStream inputStream, byte[] bArr, int i8, int i9) throws C3547v {
            try {
                return inputStream.read(bArr, i8, i9);
            } catch (C3547v e9) {
                e9.m16813j();
                throw e9;
            }
        }

        /* JADX INFO: renamed from: J */
        private AbstractC3524f m16385J(int i8) throws IOException {
            byte[] bArrM16387M = m16387M(i8);
            if (bArrM16387M != null) {
                return AbstractC3524f.m16299l(bArrM16387M);
            }
            int i9 = this.f15230k;
            int i10 = this.f15228i;
            int length = i10 - i9;
            this.f15232m += i10;
            this.f15230k = 0;
            this.f15228i = 0;
            List<byte[]> listM16388N = m16388N(i8 - length);
            byte[] bArr = new byte[i8];
            System.arraycopy(this.f15227h, i9, bArr, 0, length);
            for (byte[] bArr2 : listM16388N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return AbstractC3524f.m16294B(bArr);
        }

        /* JADX INFO: renamed from: L */
        private byte[] m16386L(int i8, boolean z8) throws IOException {
            byte[] bArrM16387M = m16387M(i8);
            if (bArrM16387M != null) {
                return z8 ? (byte[]) bArrM16387M.clone() : bArrM16387M;
            }
            int i9 = this.f15230k;
            int i10 = this.f15228i;
            int length = i10 - i9;
            this.f15232m += i10;
            this.f15230k = 0;
            this.f15228i = 0;
            List<byte[]> listM16388N = m16388N(i8 - length);
            byte[] bArr = new byte[i8];
            System.arraycopy(this.f15227h, i9, bArr, 0, length);
            for (byte[] bArr2 : listM16388N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: M */
        private byte[] m16387M(int i8) throws C3547v {
            if (i8 == 0) {
                return AbstractC3546u.f15416d;
            }
            if (i8 < 0) {
                throw C3547v.m16807g();
            }
            int i9 = this.f15232m;
            int i10 = this.f15230k;
            int i11 = i9 + i10 + i8;
            if (i11 - this.f15214c > 0) {
                throw C3547v.m16810l();
            }
            int i12 = this.f15233n;
            if (i11 > i12) {
                m16403W((i12 - i9) - i10);
                throw C3547v.m16811m();
            }
            int i13 = this.f15228i - i10;
            int i14 = i8 - i13;
            if (i14 >= 4096 && i14 > m16383H(this.f15226g)) {
                return null;
            }
            byte[] bArr = new byte[i8];
            System.arraycopy(this.f15227h, this.f15230k, bArr, 0, i13);
            this.f15232m += this.f15228i;
            this.f15230k = 0;
            this.f15228i = 0;
            while (i13 < i8) {
                int iM16384I = m16384I(this.f15226g, bArr, i13, i8 - i13);
                if (iM16384I == -1) {
                    throw C3547v.m16811m();
                }
                this.f15232m += iM16384I;
                i13 += iM16384I;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: N */
        private List m16388N(int i8) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i8 > 0) {
                int iMin = Math.min(i8, 4096);
                byte[] bArr = new byte[iMin];
                int i9 = 0;
                while (i9 < iMin) {
                    int i10 = this.f15226g.read(bArr, i9, iMin - i9);
                    if (i10 == -1) {
                        throw C3547v.m16811m();
                    }
                    this.f15232m += i10;
                    i9 += i10;
                }
                i8 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: T */
        private void m16389T() {
            int i8 = this.f15228i + this.f15229j;
            this.f15228i = i8;
            int i9 = this.f15232m + i8;
            int i10 = this.f15233n;
            if (i9 <= i10) {
                this.f15229j = 0;
                return;
            }
            int i11 = i9 - i10;
            this.f15229j = i11;
            this.f15228i = i8 - i11;
        }

        /* JADX INFO: renamed from: U */
        private void m16390U(int i8) throws C3547v {
            if (m16396b0(i8)) {
                return;
            }
            if (i8 <= (this.f15214c - this.f15232m) - this.f15230k) {
                throw C3547v.m16811m();
            }
            throw C3547v.m16810l();
        }

        /* JADX INFO: renamed from: V */
        private static long m16391V(InputStream inputStream, long j8) throws C3547v {
            try {
                return inputStream.skip(j8);
            } catch (C3547v e9) {
                e9.m16813j();
                throw e9;
            }
        }

        /* JADX INFO: renamed from: X */
        private void m16392X(int i8) throws C3547v {
            if (i8 < 0) {
                throw C3547v.m16807g();
            }
            int i9 = this.f15232m;
            int i10 = this.f15230k;
            int i11 = i9 + i10 + i8;
            int i12 = this.f15233n;
            if (i11 > i12) {
                m16403W((i12 - i9) - i10);
                throw C3547v.m16811m();
            }
            this.f15232m = i9 + i10;
            int i13 = this.f15228i - i10;
            this.f15228i = 0;
            this.f15230k = 0;
            while (i13 < i8) {
                try {
                    long j8 = i8 - i13;
                    long jM16391V = m16391V(this.f15226g, j8);
                    if (jM16391V < 0 || jM16391V > j8) {
                        throw new IllegalStateException(this.f15226g.getClass() + "#skip returned invalid result: " + jM16391V + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM16391V == 0) {
                        break;
                    } else {
                        i13 += (int) jM16391V;
                    }
                } catch (Throwable th) {
                    this.f15232m += i13;
                    m16389T();
                    throw th;
                }
            }
            this.f15232m += i13;
            m16389T();
            if (i13 >= i8) {
                return;
            }
            int i14 = this.f15228i;
            int i15 = i14 - this.f15230k;
            this.f15230k = i14;
            m16390U(1);
            while (true) {
                int i16 = i8 - i15;
                int i17 = this.f15228i;
                if (i16 <= i17) {
                    this.f15230k = i16;
                    return;
                } else {
                    i15 += i17;
                    this.f15230k = i17;
                    m16390U(1);
                }
            }
        }

        /* JADX INFO: renamed from: Y */
        private void m16393Y() throws C3547v {
            if (this.f15228i - this.f15230k >= 10) {
                m16394Z();
            } else {
                m16395a0();
            }
        }

        /* JADX INFO: renamed from: Z */
        private void m16394Z() throws C3547v {
            for (int i8 = 0; i8 < 10; i8++) {
                byte[] bArr = this.f15227h;
                int i9 = this.f15230k;
                this.f15230k = i9 + 1;
                if (bArr[i9] >= 0) {
                    return;
                }
            }
            throw C3547v.m16806f();
        }

        /* JADX INFO: renamed from: a0 */
        private void m16395a0() throws C3547v {
            for (int i8 = 0; i8 < 10; i8++) {
                if (m16397K() >= 0) {
                    return;
                }
            }
            throw C3547v.m16806f();
        }

        /* JADX INFO: renamed from: b0 */
        private boolean m16396b0(int i8) throws C3547v {
            int i9 = this.f15230k;
            int i10 = i9 + i8;
            int i11 = this.f15228i;
            if (i10 <= i11) {
                throw new IllegalStateException("refillBuffer() called when " + i8 + " bytes were already available in buffer");
            }
            int i12 = this.f15214c;
            int i13 = this.f15232m;
            if (i8 > (i12 - i13) - i9 || i13 + i9 + i8 > this.f15233n) {
                return false;
            }
            if (i9 > 0) {
                if (i11 > i9) {
                    byte[] bArr = this.f15227h;
                    System.arraycopy(bArr, i9, bArr, 0, i11 - i9);
                }
                this.f15232m += i9;
                this.f15228i -= i9;
                this.f15230k = 0;
            }
            InputStream inputStream = this.f15226g;
            byte[] bArr2 = this.f15227h;
            int i14 = this.f15228i;
            int iM16384I = m16384I(inputStream, bArr2, i14, Math.min(bArr2.length - i14, (this.f15214c - this.f15232m) - i14));
            if (iM16384I == 0 || iM16384I < -1 || iM16384I > this.f15227h.length) {
                throw new IllegalStateException(this.f15226g.getClass() + "#read(byte[]) returned invalid result: " + iM16384I + "\nThe InputStream implementation is buggy.");
            }
            if (iM16384I <= 0) {
                return false;
            }
            this.f15228i += iM16384I;
            m16389T();
            if (this.f15228i >= i8) {
                return true;
            }
            return m16396b0(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: A */
        public String mo16345A() throws C3547v {
            int iM16400Q = m16400Q();
            if (iM16400Q > 0) {
                int i8 = this.f15228i;
                int i9 = this.f15230k;
                if (iM16400Q <= i8 - i9) {
                    String str = new String(this.f15227h, i9, iM16400Q, AbstractC3546u.f15414b);
                    this.f15230k += iM16400Q;
                    return str;
                }
            }
            if (iM16400Q == 0) {
                return "";
            }
            if (iM16400Q < 0) {
                throw C3547v.m16807g();
            }
            if (iM16400Q > this.f15228i) {
                return new String(m16386L(iM16400Q, false), AbstractC3546u.f15414b);
            }
            m16390U(iM16400Q);
            String str2 = new String(this.f15227h, this.f15230k, iM16400Q, AbstractC3546u.f15414b);
            this.f15230k += iM16400Q;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: B */
        public String mo16346B() throws IOException {
            byte[] bArrM16386L;
            int iM16400Q = m16400Q();
            int i8 = this.f15230k;
            int i9 = this.f15228i;
            if (iM16400Q <= i9 - i8 && iM16400Q > 0) {
                bArrM16386L = this.f15227h;
                this.f15230k = i8 + iM16400Q;
            } else {
                if (iM16400Q == 0) {
                    return "";
                }
                if (iM16400Q < 0) {
                    throw C3547v.m16807g();
                }
                i8 = 0;
                if (iM16400Q <= i9) {
                    m16390U(iM16400Q);
                    bArrM16386L = this.f15227h;
                    this.f15230k = iM16400Q;
                } else {
                    bArrM16386L = m16386L(iM16400Q, false);
                }
            }
            return AbstractC3533j0.m16679a(bArrM16386L, i8, iM16400Q);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: C */
        public int mo16347C() throws C3547v {
            if (mo16355f()) {
                this.f15231l = 0;
                return 0;
            }
            int iM16400Q = m16400Q();
            this.f15231l = iM16400Q;
            if (AbstractC3535k0.m16704a(iM16400Q) != 0) {
                return this.f15231l;
            }
            throw C3547v.m16803c();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: D */
        public int mo16348D() {
            return m16400Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: E */
        public long mo16349E() {
            return m16401R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: F */
        public boolean mo16350F(int i8) throws C3547v {
            int iM16705b = AbstractC3535k0.m16705b(i8);
            if (iM16705b == 0) {
                m16393Y();
                return true;
            }
            if (iM16705b == 1) {
                m16403W(8);
                return true;
            }
            if (iM16705b == 2) {
                m16403W(m16400Q());
                return true;
            }
            if (iM16705b == 3) {
                m16351G();
                mo16352a(AbstractC3535k0.m16706c(AbstractC3535k0.m16704a(i8), 4));
                return true;
            }
            if (iM16705b == 4) {
                return false;
            }
            if (iM16705b != 5) {
                throw C3547v.m16805e();
            }
            m16403W(4);
            return true;
        }

        /* JADX INFO: renamed from: K */
        public byte m16397K() throws C3547v {
            if (this.f15230k == this.f15228i) {
                m16390U(1);
            }
            byte[] bArr = this.f15227h;
            int i8 = this.f15230k;
            this.f15230k = i8 + 1;
            return bArr[i8];
        }

        /* JADX INFO: renamed from: O */
        public int m16398O() throws C3547v {
            int i8 = this.f15230k;
            if (this.f15228i - i8 < 4) {
                m16390U(4);
                i8 = this.f15230k;
            }
            byte[] bArr = this.f15227h;
            this.f15230k = i8 + 4;
            return ((bArr[i8 + 3] & 255) << 24) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: P */
        public long m16399P() throws C3547v {
            int i8 = this.f15230k;
            if (this.f15228i - i8 < 8) {
                m16390U(8);
                i8 = this.f15230k;
            }
            byte[] bArr = this.f15227h;
            this.f15230k = i8 + 8;
            return ((((long) bArr[i8 + 7]) & 255) << 56) | (((long) bArr[i8]) & 255) | ((((long) bArr[i8 + 1]) & 255) << 8) | ((((long) bArr[i8 + 2]) & 255) << 16) | ((((long) bArr[i8 + 3]) & 255) << 24) | ((((long) bArr[i8 + 4]) & 255) << 32) | ((((long) bArr[i8 + 5]) & 255) << 40) | ((((long) bArr[i8 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: Q */
        public int m16400Q() {
            int i8;
            int i9 = this.f15230k;
            int i10 = this.f15228i;
            if (i10 != i9) {
                byte[] bArr = this.f15227h;
                int i11 = i9 + 1;
                byte b9 = bArr[i9];
                if (b9 >= 0) {
                    this.f15230k = i11;
                    return b9;
                }
                if (i10 - i11 >= 9) {
                    int i12 = i9 + 2;
                    int i13 = (bArr[i11] << 7) ^ b9;
                    if (i13 < 0) {
                        i8 = i13 ^ (-128);
                    } else {
                        int i14 = i9 + 3;
                        int i15 = (bArr[i12] << 14) ^ i13;
                        if (i15 >= 0) {
                            i8 = i15 ^ 16256;
                        } else {
                            int i16 = i9 + 4;
                            int i17 = i15 ^ (bArr[i14] << 21);
                            if (i17 < 0) {
                                i8 = (-2080896) ^ i17;
                            } else {
                                i14 = i9 + 5;
                                byte b10 = bArr[i16];
                                int i18 = (i17 ^ (b10 << 28)) ^ 266354560;
                                if (b10 < 0) {
                                    i16 = i9 + 6;
                                    if (bArr[i14] < 0) {
                                        i14 = i9 + 7;
                                        if (bArr[i16] < 0) {
                                            i16 = i9 + 8;
                                            if (bArr[i14] < 0) {
                                                i14 = i9 + 9;
                                                if (bArr[i16] < 0) {
                                                    int i19 = i9 + 10;
                                                    if (bArr[i14] >= 0) {
                                                        i12 = i19;
                                                        i8 = i18;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i8 = i18;
                                }
                                i8 = i18;
                            }
                            i12 = i16;
                        }
                        i12 = i14;
                    }
                    this.f15230k = i12;
                    return i8;
                }
            }
            return (int) m16402S();
        }

        /* JADX INFO: renamed from: R */
        public long m16401R() {
            long j8;
            long j9;
            long j10;
            long j11;
            int i8 = this.f15230k;
            int i9 = this.f15228i;
            if (i9 != i8) {
                byte[] bArr = this.f15227h;
                int i10 = i8 + 1;
                byte b9 = bArr[i8];
                if (b9 >= 0) {
                    this.f15230k = i10;
                    return b9;
                }
                if (i9 - i10 >= 9) {
                    int i11 = i8 + 2;
                    int i12 = (bArr[i10] << 7) ^ b9;
                    if (i12 < 0) {
                        j8 = i12 ^ (-128);
                    } else {
                        int i13 = i8 + 3;
                        int i14 = (bArr[i11] << 14) ^ i12;
                        if (i14 >= 0) {
                            j8 = i14 ^ 16256;
                            i11 = i13;
                        } else {
                            int i15 = i8 + 4;
                            int i16 = i14 ^ (bArr[i13] << 21);
                            if (i16 < 0) {
                                j11 = (-2080896) ^ i16;
                            } else {
                                long j12 = i16;
                                i11 = i8 + 5;
                                long j13 = j12 ^ (((long) bArr[i15]) << 28);
                                if (j13 >= 0) {
                                    j10 = 266354560;
                                } else {
                                    i15 = i8 + 6;
                                    long j14 = j13 ^ (((long) bArr[i11]) << 35);
                                    if (j14 < 0) {
                                        j9 = -34093383808L;
                                    } else {
                                        i11 = i8 + 7;
                                        j13 = j14 ^ (((long) bArr[i15]) << 42);
                                        if (j13 >= 0) {
                                            j10 = 4363953127296L;
                                        } else {
                                            i15 = i8 + 8;
                                            j14 = j13 ^ (((long) bArr[i11]) << 49);
                                            if (j14 < 0) {
                                                j9 = -558586000294016L;
                                            } else {
                                                i11 = i8 + 9;
                                                long j15 = (j14 ^ (((long) bArr[i15]) << 56)) ^ 71499008037633920L;
                                                if (j15 < 0) {
                                                    int i17 = i8 + 10;
                                                    if (bArr[i11] >= 0) {
                                                        i11 = i17;
                                                    }
                                                }
                                                j8 = j15;
                                            }
                                        }
                                    }
                                    j11 = j9 ^ j14;
                                }
                                j8 = j10 ^ j13;
                            }
                            i11 = i15;
                            j8 = j11;
                        }
                    }
                    this.f15230k = i11;
                    return j8;
                }
            }
            return m16402S();
        }

        /* JADX INFO: renamed from: S */
        long m16402S() throws C3547v {
            long j8 = 0;
            for (int i8 = 0; i8 < 64; i8 += 7) {
                byte bM16397K = m16397K();
                j8 |= ((long) (bM16397K & 127)) << i8;
                if ((bM16397K & 128) == 0) {
                    return j8;
                }
            }
            throw C3547v.m16806f();
        }

        /* JADX INFO: renamed from: W */
        public void m16403W(int i8) throws C3547v {
            int i9 = this.f15228i;
            int i10 = this.f15230k;
            if (i8 > i9 - i10 || i8 < 0) {
                m16392X(i8);
            } else {
                this.f15230k = i10 + i8;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: a */
        public void mo16352a(int i8) throws C3547v {
            if (this.f15231l != i8) {
                throw C3547v.m16802b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: e */
        public int mo16354e() {
            return this.f15232m + this.f15230k;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: f */
        public boolean mo16355f() {
            return this.f15230k == this.f15228i && !m16396b0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: l */
        public void mo16356l(int i8) {
            this.f15233n = i8;
            m16389T();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: m */
        public int mo16357m(int i8) throws C3547v {
            if (i8 < 0) {
                throw C3547v.m16807g();
            }
            int i9 = i8 + this.f15232m + this.f15230k;
            if (i9 < 0) {
                throw C3547v.m16808h();
            }
            int i10 = this.f15233n;
            if (i9 > i10) {
                throw C3547v.m16811m();
            }
            this.f15233n = i9;
            m16389T();
            return i10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: n */
        public boolean mo16358n() {
            return m16401R() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: o */
        public AbstractC3524f mo16359o() throws C3547v {
            int iM16400Q = m16400Q();
            int i8 = this.f15228i;
            int i9 = this.f15230k;
            if (iM16400Q <= i8 - i9 && iM16400Q > 0) {
                AbstractC3524f abstractC3524fM16300m = AbstractC3524f.m16300m(this.f15227h, i9, iM16400Q);
                this.f15230k += iM16400Q;
                return abstractC3524fM16300m;
            }
            if (iM16400Q == 0) {
                return AbstractC3524f.f15200o;
            }
            if (iM16400Q >= 0) {
                return m16385J(iM16400Q);
            }
            throw C3547v.m16807g();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: p */
        public double mo16360p() {
            return Double.longBitsToDouble(m16399P());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: q */
        public int mo16361q() {
            return m16400Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: r */
        public int mo16362r() {
            return m16398O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: s */
        public long mo16363s() {
            return m16399P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: t */
        public float mo16364t() {
            return Float.intBitsToFloat(m16398O());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: u */
        public int mo16365u() {
            return m16400Q();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: v */
        public long mo16366v() {
            return m16401R();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: w */
        public int mo16367w() {
            return m16398O();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: x */
        public long mo16368x() {
            return m16399P();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: y */
        public int mo16369y() {
            return AbstractC3526g.m16338c(m16400Q());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3526g
        /* JADX INFO: renamed from: z */
        public long mo16370z() {
            return AbstractC3526g.m16339d(m16401R());
        }

        private c(InputStream inputStream, int i8) {
            super();
            this.f15233n = Integer.MAX_VALUE;
            AbstractC3546u.m16795b(inputStream, "input");
            this.f15226g = inputStream;
            this.f15227h = new byte[i8];
            this.f15228i = 0;
            this.f15230k = 0;
            this.f15232m = 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m16338c(int i8) {
        return (-(i8 & 1)) ^ (i8 >>> 1);
    }

    /* JADX INFO: renamed from: d */
    public static long m16339d(long j8) {
        return (-(j8 & 1)) ^ (j8 >>> 1);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC3526g m16340g(InputStream inputStream) {
        return m16341h(inputStream, 4096);
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC3526g m16341h(InputStream inputStream, int i8) {
        if (i8 > 0) {
            return inputStream == null ? m16342i(AbstractC3546u.f15416d) : new c(inputStream, i8);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC3526g m16342i(byte[] bArr) {
        return m16343j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC3526g m16343j(byte[] bArr, int i8, int i9) {
        return m16344k(bArr, i8, i9, false);
    }

    /* JADX INFO: renamed from: k */
    static AbstractC3526g m16344k(byte[] bArr, int i8, int i9, boolean z8) {
        b bVar = new b(bArr, i8, i9, z8);
        try {
            bVar.mo16357m(i9);
            return bVar;
        } catch (C3547v e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo16345A();

    /* JADX INFO: renamed from: B */
    public abstract String mo16346B();

    /* JADX INFO: renamed from: C */
    public abstract int mo16347C();

    /* JADX INFO: renamed from: D */
    public abstract int mo16348D();

    /* JADX INFO: renamed from: E */
    public abstract long mo16349E();

    /* JADX INFO: renamed from: F */
    public abstract boolean mo16350F(int i8);

    /* JADX INFO: renamed from: G */
    public void m16351G() throws C3547v {
        boolean zMo16350F;
        do {
            int iMo16347C = mo16347C();
            if (iMo16347C == 0) {
                return;
            }
            m16353b();
            this.f15212a++;
            zMo16350F = mo16350F(iMo16347C);
            this.f15212a--;
        } while (zMo16350F);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo16352a(int i8);

    /* JADX INFO: renamed from: b */
    public void m16353b() throws C3547v {
        if (this.f15212a >= this.f15213b) {
            throw C3547v.m16809i();
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo16354e();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo16355f();

    /* JADX INFO: renamed from: l */
    public abstract void mo16356l(int i8);

    /* JADX INFO: renamed from: m */
    public abstract int mo16357m(int i8);

    /* JADX INFO: renamed from: n */
    public abstract boolean mo16358n();

    /* JADX INFO: renamed from: o */
    public abstract AbstractC3524f mo16359o();

    /* JADX INFO: renamed from: p */
    public abstract double mo16360p();

    /* JADX INFO: renamed from: q */
    public abstract int mo16361q();

    /* JADX INFO: renamed from: r */
    public abstract int mo16362r();

    /* JADX INFO: renamed from: s */
    public abstract long mo16363s();

    /* JADX INFO: renamed from: t */
    public abstract float mo16364t();

    /* JADX INFO: renamed from: u */
    public abstract int mo16365u();

    /* JADX INFO: renamed from: v */
    public abstract long mo16366v();

    /* JADX INFO: renamed from: w */
    public abstract int mo16367w();

    /* JADX INFO: renamed from: x */
    public abstract long mo16368x();

    /* JADX INFO: renamed from: y */
    public abstract int mo16369y();

    /* JADX INFO: renamed from: z */
    public abstract long mo16370z();

    private AbstractC3526g() {
        this.f15213b = f15211f;
        this.f15214c = Integer.MAX_VALUE;
        this.f15216e = false;
    }
}
