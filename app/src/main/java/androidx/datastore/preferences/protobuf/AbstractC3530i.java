package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3530i extends AbstractC3522e {

    /* JADX INFO: renamed from: c */
    private static final Logger f15245c = Logger.getLogger(AbstractC3530i.class.getName());

    /* JADX INFO: renamed from: d */
    private static final boolean f15246d = AbstractC3531i0.m16557B();

    /* JADX INFO: renamed from: a */
    C3532j f15247a;

    /* JADX INFO: renamed from: b */
    private boolean f15248b;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class b extends AbstractC3530i {

        /* JADX INFO: renamed from: e */
        final byte[] f15249e;

        /* JADX INFO: renamed from: f */
        final int f15250f;

        /* JADX INFO: renamed from: g */
        int f15251g;

        /* JADX INFO: renamed from: h */
        int f15252h;

        b(int i8) {
            super();
            if (i8 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i8, 20)];
            this.f15249e = bArr;
            this.f15250f = bArr.length;
        }

        /* JADX INFO: renamed from: R0 */
        final void m16544R0(byte b9) {
            byte[] bArr = this.f15249e;
            int i8 = this.f15251g;
            this.f15251g = i8 + 1;
            bArr[i8] = b9;
            this.f15252h++;
        }

        /* JADX INFO: renamed from: S0 */
        final void m16545S0(int i8) {
            byte[] bArr = this.f15249e;
            int i9 = this.f15251g;
            int i10 = i9 + 1;
            this.f15251g = i10;
            bArr[i9] = (byte) (i8 & 255);
            int i11 = i9 + 2;
            this.f15251g = i11;
            bArr[i10] = (byte) ((i8 >> 8) & 255);
            int i12 = i9 + 3;
            this.f15251g = i12;
            bArr[i11] = (byte) ((i8 >> 16) & 255);
            this.f15251g = i9 + 4;
            bArr[i12] = (byte) ((i8 >> 24) & 255);
            this.f15252h += 4;
        }

        /* JADX INFO: renamed from: T0 */
        final void m16546T0(long j8) {
            byte[] bArr = this.f15249e;
            int i8 = this.f15251g;
            int i9 = i8 + 1;
            this.f15251g = i9;
            bArr[i8] = (byte) (j8 & 255);
            int i10 = i8 + 2;
            this.f15251g = i10;
            bArr[i9] = (byte) ((j8 >> 8) & 255);
            int i11 = i8 + 3;
            this.f15251g = i11;
            bArr[i10] = (byte) ((j8 >> 16) & 255);
            int i12 = i8 + 4;
            this.f15251g = i12;
            bArr[i11] = (byte) (255 & (j8 >> 24));
            int i13 = i8 + 5;
            this.f15251g = i13;
            bArr[i12] = (byte) (((int) (j8 >> 32)) & 255);
            int i14 = i8 + 6;
            this.f15251g = i14;
            bArr[i13] = (byte) (((int) (j8 >> 40)) & 255);
            int i15 = i8 + 7;
            this.f15251g = i15;
            bArr[i14] = (byte) (((int) (j8 >> 48)) & 255);
            this.f15251g = i8 + 8;
            bArr[i15] = (byte) (((int) (j8 >> 56)) & 255);
            this.f15252h += 8;
        }

        /* JADX INFO: renamed from: U0 */
        final void m16547U0(int i8) {
            if (i8 >= 0) {
                m16549W0(i8);
            } else {
                m16550X0(i8);
            }
        }

        /* JADX INFO: renamed from: V0 */
        final void m16548V0(int i8, int i9) {
            m16549W0(AbstractC3535k0.m16706c(i8, i9));
        }

        /* JADX INFO: renamed from: W0 */
        final void m16549W0(int i8) {
            if (!AbstractC3530i.f15246d) {
                while ((i8 & (-128)) != 0) {
                    byte[] bArr = this.f15249e;
                    int i9 = this.f15251g;
                    this.f15251g = i9 + 1;
                    bArr[i9] = (byte) ((i8 | 128) & 255);
                    this.f15252h++;
                    i8 >>>= 7;
                }
                byte[] bArr2 = this.f15249e;
                int i10 = this.f15251g;
                this.f15251g = i10 + 1;
                bArr2[i10] = (byte) i8;
                this.f15252h++;
                return;
            }
            long j8 = this.f15251g;
            while ((i8 & (-128)) != 0) {
                byte[] bArr3 = this.f15249e;
                int i11 = this.f15251g;
                this.f15251g = i11 + 1;
                AbstractC3531i0.m16563H(bArr3, i11, (byte) ((i8 | 128) & 255));
                i8 >>>= 7;
            }
            byte[] bArr4 = this.f15249e;
            int i12 = this.f15251g;
            this.f15251g = i12 + 1;
            AbstractC3531i0.m16563H(bArr4, i12, (byte) i8);
            this.f15252h += (int) (((long) this.f15251g) - j8);
        }

        /* JADX INFO: renamed from: X0 */
        final void m16550X0(long j8) {
            if (!AbstractC3530i.f15246d) {
                while ((j8 & (-128)) != 0) {
                    byte[] bArr = this.f15249e;
                    int i8 = this.f15251g;
                    this.f15251g = i8 + 1;
                    bArr[i8] = (byte) ((((int) j8) | 128) & 255);
                    this.f15252h++;
                    j8 >>>= 7;
                }
                byte[] bArr2 = this.f15249e;
                int i9 = this.f15251g;
                this.f15251g = i9 + 1;
                bArr2[i9] = (byte) j8;
                this.f15252h++;
                return;
            }
            long j9 = this.f15251g;
            while ((j8 & (-128)) != 0) {
                byte[] bArr3 = this.f15249e;
                int i10 = this.f15251g;
                this.f15251g = i10 + 1;
                AbstractC3531i0.m16563H(bArr3, i10, (byte) ((((int) j8) | 128) & 255));
                j8 >>>= 7;
            }
            byte[] bArr4 = this.f15249e;
            int i11 = this.f15251g;
            this.f15251g = i11 + 1;
            AbstractC3531i0.m16563H(bArr4, i11, (byte) j8);
            this.f15252h += (int) (((long) this.f15251g) - j9);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c extends IOException {
        c(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d extends b {

        /* JADX INFO: renamed from: i */
        private final OutputStream f15253i;

        d(OutputStream outputStream, int i8) {
            super(i8);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f15253i = outputStream;
        }

        /* JADX INFO: renamed from: Y0 */
        private void m16551Y0() throws IOException {
            this.f15253i.write(this.f15249e, 0, this.f15251g);
            this.f15251g = 0;
        }

        /* JADX INFO: renamed from: Z0 */
        private void m16552Z0(int i8) throws IOException {
            if (this.f15250f - this.f15251g < i8) {
                m16551Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: A0 */
        public void mo16497A0(int i8, InterfaceC3498J interfaceC3498J) throws IOException {
            mo16509M0(1, 3);
            mo16510N0(2, i8);
            m16554b1(3, interfaceC3498J);
            mo16509M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: B0 */
        public void mo16498B0(int i8, AbstractC3524f abstractC3524f) throws IOException {
            mo16509M0(1, 3);
            mo16510N0(2, i8);
            mo16522e0(3, abstractC3524f);
            mo16509M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: K0 */
        public void mo16507K0(int i8, String str) throws IOException {
            mo16509M0(i8, 2);
            mo16508L0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: L0 */
        public void mo16508L0(String str) throws IOException {
            int iM16681c;
            try {
                int length = str.length() * 3;
                int iM16466Q = AbstractC3530i.m16466Q(length);
                int i8 = iM16466Q + length;
                int i9 = this.f15250f;
                if (i8 > i9) {
                    byte[] bArr = new byte[length];
                    int iM16680b = AbstractC3533j0.m16680b(str, bArr, 0, length);
                    mo16511O0(iM16680b);
                    mo16291a(bArr, 0, iM16680b);
                    return;
                }
                if (i8 > i9 - this.f15251g) {
                    m16551Y0();
                }
                int iM16466Q2 = AbstractC3530i.m16466Q(str.length());
                int i10 = this.f15251g;
                try {
                    if (iM16466Q2 == iM16466Q) {
                        int i11 = i10 + iM16466Q2;
                        this.f15251g = i11;
                        int iM16680b2 = AbstractC3533j0.m16680b(str, this.f15249e, i11, this.f15250f - i11);
                        this.f15251g = i10;
                        iM16681c = (iM16680b2 - i10) - iM16466Q2;
                        m16549W0(iM16681c);
                        this.f15251g = iM16680b2;
                    } else {
                        iM16681c = AbstractC3533j0.m16681c(str);
                        m16549W0(iM16681c);
                        this.f15251g = AbstractC3533j0.m16680b(str, this.f15249e, this.f15251g, iM16681c);
                    }
                    this.f15252h += iM16681c;
                } catch (AbstractC3533j0.d e9) {
                    this.f15252h -= this.f15251g - i10;
                    this.f15251g = i10;
                    throw e9;
                } catch (ArrayIndexOutOfBoundsException e10) {
                    throw new c(e10);
                }
            } catch (AbstractC3533j0.d e11) {
                m16515W(str, e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: M0 */
        public void mo16509M0(int i8, int i9) throws IOException {
            mo16511O0(AbstractC3535k0.m16706c(i8, i9));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: N0 */
        public void mo16510N0(int i8, int i9) throws IOException {
            m16552Z0(20);
            m16548V0(i8, 0);
            m16549W0(i9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: O0 */
        public void mo16511O0(int i8) throws IOException {
            m16552Z0(5);
            m16549W0(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: P0 */
        public void mo16512P0(int i8, long j8) throws IOException {
            m16552Z0(20);
            m16548V0(i8, 0);
            m16550X0(j8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: Q0 */
        public void mo16513Q0(long j8) throws IOException {
            m16552Z0(10);
            m16550X0(j8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: V */
        public void mo16514V() throws IOException {
            if (this.f15251g > 0) {
                m16551Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: Z */
        public void mo16517Z(byte b9) throws IOException {
            if (this.f15251g == this.f15250f) {
                m16551Y0();
            }
            m16544R0(b9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i, androidx.datastore.preferences.protobuf.AbstractC3522e
        /* JADX INFO: renamed from: a */
        public void mo16291a(byte[] bArr, int i8, int i9) throws IOException {
            m16553a1(bArr, i8, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: a0 */
        public void mo16518a0(int i8, boolean z8) throws IOException {
            m16552Z0(11);
            m16548V0(i8, 0);
            m16544R0(z8 ? (byte) 1 : (byte) 0);
        }

        /* JADX INFO: renamed from: a1 */
        public void m16553a1(byte[] bArr, int i8, int i9) throws IOException {
            int i10 = this.f15250f;
            int i11 = this.f15251g;
            if (i10 - i11 >= i9) {
                System.arraycopy(bArr, i8, this.f15249e, i11, i9);
                this.f15251g += i9;
                this.f15252h += i9;
                return;
            }
            int i12 = i10 - i11;
            System.arraycopy(bArr, i8, this.f15249e, i11, i12);
            int i13 = i8 + i12;
            int i14 = i9 - i12;
            this.f15251g = this.f15250f;
            this.f15252h += i12;
            m16551Y0();
            if (i14 <= this.f15250f) {
                System.arraycopy(bArr, i13, this.f15249e, 0, i14);
                this.f15251g = i14;
            } else {
                this.f15253i.write(bArr, i13, i14);
            }
            this.f15252h += i14;
        }

        /* JADX INFO: renamed from: b1 */
        public void m16554b1(int i8, InterfaceC3498J interfaceC3498J) throws IOException {
            mo16509M0(i8, 2);
            mo16543z0(interfaceC3498J);
        }

        /* JADX INFO: renamed from: c1 */
        void m16555c1(InterfaceC3498J interfaceC3498J, InterfaceC3512Y interfaceC3512Y) throws IOException {
            mo16511O0(((AbstractC3514a) interfaceC3498J).mo16193f(interfaceC3512Y));
            interfaceC3512Y.mo16126e(interfaceC3498J, this.f15247a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: d0 */
        public void mo16521d0(byte[] bArr, int i8, int i9) throws IOException {
            mo16511O0(i9);
            m16553a1(bArr, i8, i9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: e0 */
        public void mo16522e0(int i8, AbstractC3524f abstractC3524f) throws IOException {
            mo16509M0(i8, 2);
            mo16523f0(abstractC3524f);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: f0 */
        public void mo16523f0(AbstractC3524f abstractC3524f) throws IOException {
            mo16511O0(abstractC3524f.size());
            abstractC3524f.mo16303D(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: k0 */
        public void mo16528k0(int i8, int i9) throws IOException {
            m16552Z0(14);
            m16548V0(i8, 5);
            m16545S0(i9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: l0 */
        public void mo16529l0(int i8) throws IOException {
            m16552Z0(4);
            m16545S0(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: m0 */
        public void mo16530m0(int i8, long j8) throws IOException {
            m16552Z0(18);
            m16548V0(i8, 1);
            m16546T0(j8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: n0 */
        public void mo16531n0(long j8) throws IOException {
            m16552Z0(8);
            m16546T0(j8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: u0 */
        public void mo16538u0(int i8, int i9) throws IOException {
            m16552Z0(20);
            m16548V0(i8, 0);
            m16547U0(i9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: v0 */
        public void mo16539v0(int i8) throws IOException {
            if (i8 >= 0) {
                mo16511O0(i8);
            } else {
                mo16513Q0(i8);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: y0 */
        void mo16542y0(int i8, InterfaceC3498J interfaceC3498J, InterfaceC3512Y interfaceC3512Y) throws IOException {
            mo16509M0(i8, 2);
            m16555c1(interfaceC3498J, interfaceC3512Y);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3530i
        /* JADX INFO: renamed from: z0 */
        public void mo16543z0(InterfaceC3498J interfaceC3498J) throws IOException {
            mo16511O0(interfaceC3498J.mo16052b());
            interfaceC3498J.mo16053c(this);
        }
    }

    /* JADX INFO: renamed from: A */
    public static int m16450A(InterfaceC3498J interfaceC3498J) {
        return m16495y(interfaceC3498J.mo16052b());
    }

    /* JADX INFO: renamed from: B */
    static int m16451B(InterfaceC3498J interfaceC3498J, InterfaceC3512Y interfaceC3512Y) {
        return m16495y(((AbstractC3514a) interfaceC3498J).mo16193f(interfaceC3512Y));
    }

    /* JADX INFO: renamed from: C */
    static int m16452C(int i8) {
        if (i8 > 4096) {
            return 4096;
        }
        return i8;
    }

    /* JADX INFO: renamed from: D */
    public static int m16453D(int i8, AbstractC3524f abstractC3524f) {
        return (m16464O(1) * 2) + m16465P(2, i8) + m16476f(3, abstractC3524f);
    }

    /* JADX INFO: renamed from: E */
    public static int m16454E(int i8, int i9) {
        return m16464O(i8) + m16455F(i9);
    }

    /* JADX INFO: renamed from: F */
    public static int m16455F(int i8) {
        return 4;
    }

    /* JADX INFO: renamed from: G */
    public static int m16456G(int i8, long j8) {
        return m16464O(i8) + m16457H(j8);
    }

    /* JADX INFO: renamed from: H */
    public static int m16457H(long j8) {
        return 8;
    }

    /* JADX INFO: renamed from: I */
    public static int m16458I(int i8, int i9) {
        return m16464O(i8) + m16459J(i9);
    }

    /* JADX INFO: renamed from: J */
    public static int m16459J(int i8) {
        return m16466Q(m16469T(i8));
    }

    /* JADX INFO: renamed from: K */
    public static int m16460K(int i8, long j8) {
        return m16464O(i8) + m16461L(j8);
    }

    /* JADX INFO: renamed from: L */
    public static int m16461L(long j8) {
        return m16468S(m16470U(j8));
    }

    /* JADX INFO: renamed from: M */
    public static int m16462M(int i8, String str) {
        return m16464O(i8) + m16463N(str);
    }

    /* JADX INFO: renamed from: N */
    public static int m16463N(String str) {
        int length;
        try {
            length = AbstractC3533j0.m16681c(str);
        } catch (AbstractC3533j0.d unused) {
            length = str.getBytes(AbstractC3546u.f15414b).length;
        }
        return m16495y(length);
    }

    /* JADX INFO: renamed from: O */
    public static int m16464O(int i8) {
        return m16466Q(AbstractC3535k0.m16706c(i8, 0));
    }

    /* JADX INFO: renamed from: P */
    public static int m16465P(int i8, int i9) {
        return m16464O(i8) + m16466Q(i9);
    }

    /* JADX INFO: renamed from: Q */
    public static int m16466Q(int i8) {
        return (352 - (Integer.numberOfLeadingZeros(i8) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: R */
    public static int m16467R(int i8, long j8) {
        return m16464O(i8) + m16468S(j8);
    }

    /* JADX INFO: renamed from: S */
    public static int m16468S(long j8) {
        return (640 - (Long.numberOfLeadingZeros(j8) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: T */
    public static int m16469T(int i8) {
        return (i8 >> 31) ^ (i8 << 1);
    }

    /* JADX INFO: renamed from: U */
    public static long m16470U(long j8) {
        return (j8 >> 63) ^ (j8 << 1);
    }

    /* JADX INFO: renamed from: Y */
    public static AbstractC3530i m16471Y(OutputStream outputStream, int i8) {
        return new d(outputStream, i8);
    }

    /* JADX INFO: renamed from: c */
    public static int m16473c(int i8, boolean z8) {
        return m16464O(i8) + m16474d(z8);
    }

    /* JADX INFO: renamed from: d */
    public static int m16474d(boolean z8) {
        return 1;
    }

    /* JADX INFO: renamed from: e */
    public static int m16475e(byte[] bArr) {
        return m16495y(bArr.length);
    }

    /* JADX INFO: renamed from: f */
    public static int m16476f(int i8, AbstractC3524f abstractC3524f) {
        return m16464O(i8) + m16477g(abstractC3524f);
    }

    /* JADX INFO: renamed from: g */
    public static int m16477g(AbstractC3524f abstractC3524f) {
        return m16495y(abstractC3524f.size());
    }

    /* JADX INFO: renamed from: h */
    public static int m16478h(int i8, double d9) {
        return m16464O(i8) + m16479i(d9);
    }

    /* JADX INFO: renamed from: i */
    public static int m16479i(double d9) {
        return 8;
    }

    /* JADX INFO: renamed from: j */
    public static int m16480j(int i8, int i9) {
        return m16464O(i8) + m16481k(i9);
    }

    /* JADX INFO: renamed from: k */
    public static int m16481k(int i8) {
        return m16492v(i8);
    }

    /* JADX INFO: renamed from: l */
    public static int m16482l(int i8, int i9) {
        return m16464O(i8) + m16483m(i9);
    }

    /* JADX INFO: renamed from: m */
    public static int m16483m(int i8) {
        return 4;
    }

    /* JADX INFO: renamed from: n */
    public static int m16484n(int i8, long j8) {
        return m16464O(i8) + m16485o(j8);
    }

    /* JADX INFO: renamed from: o */
    public static int m16485o(long j8) {
        return 8;
    }

    /* JADX INFO: renamed from: p */
    public static int m16486p(int i8, float f9) {
        return m16464O(i8) + m16487q(f9);
    }

    /* JADX INFO: renamed from: q */
    public static int m16487q(float f9) {
        return 4;
    }

    /* JADX INFO: renamed from: r */
    static int m16488r(int i8, InterfaceC3498J interfaceC3498J, InterfaceC3512Y interfaceC3512Y) {
        return (m16464O(i8) * 2) + m16490t(interfaceC3498J, interfaceC3512Y);
    }

    /* JADX INFO: renamed from: s */
    public static int m16489s(InterfaceC3498J interfaceC3498J) {
        return interfaceC3498J.mo16052b();
    }

    /* JADX INFO: renamed from: t */
    static int m16490t(InterfaceC3498J interfaceC3498J, InterfaceC3512Y interfaceC3512Y) {
        return ((AbstractC3514a) interfaceC3498J).mo16193f(interfaceC3512Y);
    }

    /* JADX INFO: renamed from: u */
    public static int m16491u(int i8, int i9) {
        return m16464O(i8) + m16492v(i9);
    }

    /* JADX INFO: renamed from: v */
    public static int m16492v(int i8) {
        return m16468S(i8);
    }

    /* JADX INFO: renamed from: w */
    public static int m16493w(int i8, long j8) {
        return m16464O(i8) + m16494x(j8);
    }

    /* JADX INFO: renamed from: x */
    public static int m16494x(long j8) {
        return m16468S(j8);
    }

    /* JADX INFO: renamed from: y */
    static int m16495y(int i8) {
        return m16466Q(i8) + i8;
    }

    /* JADX INFO: renamed from: z */
    static int m16496z(int i8, InterfaceC3498J interfaceC3498J, InterfaceC3512Y interfaceC3512Y) {
        return m16464O(i8) + m16451B(interfaceC3498J, interfaceC3512Y);
    }

    /* JADX INFO: renamed from: A0 */
    public abstract void mo16497A0(int i8, InterfaceC3498J interfaceC3498J);

    /* JADX INFO: renamed from: B0 */
    public abstract void mo16498B0(int i8, AbstractC3524f abstractC3524f);

    /* JADX INFO: renamed from: C0 */
    public final void m16499C0(int i8, int i9) {
        mo16528k0(i8, i9);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m16500D0(int i8) {
        mo16529l0(i8);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m16501E0(int i8, long j8) {
        mo16530m0(i8, j8);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m16502F0(long j8) {
        mo16531n0(j8);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m16503G0(int i8, int i9) {
        mo16510N0(i8, m16469T(i9));
    }

    /* JADX INFO: renamed from: H0 */
    public final void m16504H0(int i8) {
        mo16511O0(m16469T(i8));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m16505I0(int i8, long j8) {
        mo16512P0(i8, m16470U(j8));
    }

    /* JADX INFO: renamed from: J0 */
    public final void m16506J0(long j8) {
        mo16513Q0(m16470U(j8));
    }

    /* JADX INFO: renamed from: K0 */
    public abstract void mo16507K0(int i8, String str);

    /* JADX INFO: renamed from: L0 */
    public abstract void mo16508L0(String str);

    /* JADX INFO: renamed from: M0 */
    public abstract void mo16509M0(int i8, int i9);

    /* JADX INFO: renamed from: N0 */
    public abstract void mo16510N0(int i8, int i9);

    /* JADX INFO: renamed from: O0 */
    public abstract void mo16511O0(int i8);

    /* JADX INFO: renamed from: P0 */
    public abstract void mo16512P0(int i8, long j8);

    /* JADX INFO: renamed from: Q0 */
    public abstract void mo16513Q0(long j8);

    /* JADX INFO: renamed from: V */
    public abstract void mo16514V();

    /* JADX INFO: renamed from: W */
    final void m16515W(String str, AbstractC3533j0.d dVar) throws c {
        f15245c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(AbstractC3546u.f15414b);
        try {
            mo16511O0(bytes.length);
            mo16291a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e9) {
            throw new c(e9);
        }
    }

    /* JADX INFO: renamed from: X */
    boolean m16516X() {
        return this.f15248b;
    }

    /* JADX INFO: renamed from: Z */
    public abstract void mo16517Z(byte b9);

    @Override // androidx.datastore.preferences.protobuf.AbstractC3522e
    /* JADX INFO: renamed from: a */
    public abstract void mo16291a(byte[] bArr, int i8, int i9);

    /* JADX INFO: renamed from: a0 */
    public abstract void mo16518a0(int i8, boolean z8);

    /* JADX INFO: renamed from: b0 */
    public final void m16519b0(boolean z8) {
        mo16517Z(z8 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m16520c0(byte[] bArr) {
        mo16521d0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d0 */
    abstract void mo16521d0(byte[] bArr, int i8, int i9);

    /* JADX INFO: renamed from: e0 */
    public abstract void mo16522e0(int i8, AbstractC3524f abstractC3524f);

    /* JADX INFO: renamed from: f0 */
    public abstract void mo16523f0(AbstractC3524f abstractC3524f);

    /* JADX INFO: renamed from: g0 */
    public final void m16524g0(int i8, double d9) {
        mo16530m0(i8, Double.doubleToRawLongBits(d9));
    }

    /* JADX INFO: renamed from: h0 */
    public final void m16525h0(double d9) {
        mo16531n0(Double.doubleToRawLongBits(d9));
    }

    /* JADX INFO: renamed from: i0 */
    public final void m16526i0(int i8, int i9) {
        mo16538u0(i8, i9);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m16527j0(int i8) {
        mo16539v0(i8);
    }

    /* JADX INFO: renamed from: k0 */
    public abstract void mo16528k0(int i8, int i9);

    /* JADX INFO: renamed from: l0 */
    public abstract void mo16529l0(int i8);

    /* JADX INFO: renamed from: m0 */
    public abstract void mo16530m0(int i8, long j8);

    /* JADX INFO: renamed from: n0 */
    public abstract void mo16531n0(long j8);

    /* JADX INFO: renamed from: o0 */
    public final void m16532o0(int i8, float f9) {
        mo16528k0(i8, Float.floatToRawIntBits(f9));
    }

    /* JADX INFO: renamed from: p0 */
    public final void m16533p0(float f9) {
        mo16529l0(Float.floatToRawIntBits(f9));
    }

    /* JADX INFO: renamed from: q0 */
    public final void m16534q0(int i8, InterfaceC3498J interfaceC3498J) {
        mo16509M0(i8, 3);
        m16536s0(interfaceC3498J);
        mo16509M0(i8, 4);
    }

    /* JADX INFO: renamed from: r0 */
    final void m16535r0(int i8, InterfaceC3498J interfaceC3498J, InterfaceC3512Y interfaceC3512Y) {
        mo16509M0(i8, 3);
        m16537t0(interfaceC3498J, interfaceC3512Y);
        mo16509M0(i8, 4);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m16536s0(InterfaceC3498J interfaceC3498J) {
        interfaceC3498J.mo16053c(this);
    }

    /* JADX INFO: renamed from: t0 */
    final void m16537t0(InterfaceC3498J interfaceC3498J, InterfaceC3512Y interfaceC3512Y) {
        interfaceC3512Y.mo16126e(interfaceC3498J, this.f15247a);
    }

    /* JADX INFO: renamed from: u0 */
    public abstract void mo16538u0(int i8, int i9);

    /* JADX INFO: renamed from: v0 */
    public abstract void mo16539v0(int i8);

    /* JADX INFO: renamed from: w0 */
    public final void m16540w0(int i8, long j8) {
        mo16512P0(i8, j8);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m16541x0(long j8) {
        mo16513Q0(j8);
    }

    /* JADX INFO: renamed from: y0 */
    abstract void mo16542y0(int i8, InterfaceC3498J interfaceC3498J, InterfaceC3512Y interfaceC3512Y);

    /* JADX INFO: renamed from: z0 */
    public abstract void mo16543z0(InterfaceC3498J interfaceC3498J);

    private AbstractC3530i() {
    }
}
