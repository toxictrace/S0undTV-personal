package p010B0;

import android.app.ActivityManager;
import android.os.Build;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import p086J4.AbstractC1303c;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;
import p095K4.AbstractC1397C;
import p131O4.AbstractC1793c;
import p131O4.AbstractC1798h;
import p131O4.AbstractC1801k;
import p131O4.AbstractC1802l;

/* JADX INFO: renamed from: B0.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0118I {

    /* JADX INFO: renamed from: d */
    private static final char[] f385d = {'\r', '\n'};

    /* JADX INFO: renamed from: e */
    private static final char[] f386e = {'\n'};

    /* JADX INFO: renamed from: f */
    private static final AbstractC1397C f387f = AbstractC1397C.m6366G(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);

    /* JADX INFO: renamed from: g */
    private static final AtomicReference f388g = new AtomicReference();

    /* JADX INFO: renamed from: a */
    private byte[] f389a;

    /* JADX INFO: renamed from: b */
    private int f390b;

    /* JADX INFO: renamed from: c */
    private int f391c;

    /* JADX INFO: renamed from: B0.I$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        static final boolean f392a = C0118I.m131j();
    }

    public C0118I() {
        this.f389a = AbstractC0144e0.f474f;
    }

    /* JADX INFO: renamed from: d */
    private static int m128d(int i8, int i9, int i10, int i11) {
        byte b9 = (byte) i10;
        return AbstractC1798h.m8566i((byte) 0, AbstractC1801k.m8585a(((i8 & 7) << 2) | ((i9 & 48) >> 4)), AbstractC1801k.m8585a(((((byte) i9) & 15) << 4) | ((b9 & 60) >> 2)), AbstractC1801k.m8585a(((b9 & 3) << 6) | (((byte) i11) & 63)));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3 A[SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    private int m129f(Charset charset) {
        int i8;
        byte[] bArr;
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
            i8 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i8 = 2;
        }
        int i9 = this.f390b;
        while (true) {
            int i10 = this.f391c;
            if (i9 >= i10 - (i8 - 1)) {
                return i10;
            }
            if ((!charset.equals(StandardCharsets.UTF_8) && !charset.equals(StandardCharsets.US_ASCII)) || !AbstractC0144e0.m349O0(this.f389a[i9])) {
                if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                    byte[] bArr2 = this.f389a;
                    if (bArr2[i9] != 0 || !AbstractC0144e0.m349O0(bArr2[i9 + 1])) {
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            bArr = this.f389a;
                            if (bArr[i9 + 1] != 0 || !AbstractC0144e0.m349O0(bArr[i9])) {
                            }
                        }
                        i9 += i8;
                    }
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        bArr = this.f389a;
                        if (bArr[i9 + 1] != 0) {
                            continue;
                        }
                    }
                    i9 += i8;
                }
            }
            return i9;
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m130i(Charset charset) {
        AbstractC1315o.m5657k(f387f.contains(charset), "Unsupported charset: %s", charset);
        return (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static boolean m131j() {
        if (AbstractC1303c.m5591a("robolectric", Build.FINGERPRINT)) {
            return true;
        }
        ClassLoader classLoader = C0118I.class.getClassLoader();
        return !(classLoader == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) || ActivityManager.isRunningInTestHarness();
    }

    /* JADX INFO: renamed from: k */
    private static boolean m132k(byte b9) {
        return (b9 & 192) == 128;
    }

    /* JADX INFO: renamed from: l0 */
    private void m133l0(Charset charset) {
        if (m139y(charset, f385d) == '\r') {
            m139y(charset, f386e);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m134m(int i8) {
        m135n(i8, new InterfaceC1306f() { // from class: B0.H
            @Override // p086J4.InterfaceC1306f
            public final Object apply(Object obj) {
                return new IndexOutOfBoundsException((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    private void m135n(int i8, InterfaceC1306f interfaceC1306f) {
        Boolean bool = (Boolean) f388g.get();
        if (!(bool != null ? bool.booleanValue() : a.f392a) || m167b() >= i8) {
            return;
        }
        throw ((RuntimeException) interfaceC1306f.apply("bytesNeeded= " + i8 + ", bytesLeft=" + m167b()));
    }

    /* JADX INFO: renamed from: p */
    private char m136p(ByteOrder byteOrder, int i8) {
        m134m(2);
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            byte[] bArr = this.f389a;
            int i9 = this.f390b;
            return AbstractC1793c.m8532c(bArr[i9 + i8], bArr[i9 + i8 + 1]);
        }
        byte[] bArr2 = this.f389a;
        int i10 = this.f390b;
        return AbstractC1793c.m8532c(bArr2[i10 + i8 + 1], bArr2[i10 + i8]);
    }

    /* JADX INFO: renamed from: r */
    private int m137r(Charset charset) {
        int codePoint;
        int iM8586b;
        AbstractC1315o.m5657k(f387f.contains(charset), "Unsupported charset: %s", charset);
        if (m167b() < m130i(charset)) {
            throw new IndexOutOfBoundsException("position=" + this.f390b + ", limit=" + this.f391c);
        }
        byte b9 = 1;
        if (charset.equals(StandardCharsets.US_ASCII)) {
            byte b10 = this.f389a[this.f390b];
            if ((b10 & 128) != 0) {
                return 0;
            }
            codePoint = AbstractC1801k.m8586b(b10);
        } else if (charset.equals(StandardCharsets.UTF_8)) {
            byte bM138v = m138v();
            if (bM138v == 1) {
                iM8586b = AbstractC1801k.m8586b(this.f389a[this.f390b]);
            } else if (bM138v == 2) {
                byte[] bArr = this.f389a;
                int i8 = this.f390b;
                iM8586b = m128d(0, 0, bArr[i8], bArr[i8 + 1]);
            } else if (bM138v == 3) {
                byte[] bArr2 = this.f389a;
                int i9 = this.f390b;
                iM8586b = m128d(0, bArr2[i9] & 15, bArr2[i9 + 1], bArr2[i9 + 2]);
            } else {
                if (bM138v != 4) {
                    return 0;
                }
                byte[] bArr3 = this.f389a;
                int i10 = this.f390b;
                iM8586b = m128d(bArr3[i10], bArr3[i10 + 1], bArr3[i10 + 2], bArr3[i10 + 3]);
            }
            b9 = bM138v;
            codePoint = iM8586b;
        } else {
            ByteOrder byteOrder = charset.equals(StandardCharsets.UTF_16LE) ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
            char cM136p = m136p(byteOrder, 0);
            if (!Character.isHighSurrogate(cM136p) || m167b() < 4) {
                codePoint = cM136p;
                b9 = 2;
            } else {
                codePoint = Character.toCodePoint(cM136p, m136p(byteOrder, 2));
                b9 = 4;
            }
        }
        return (codePoint << 8) | b9;
    }

    /* JADX INFO: renamed from: v */
    private byte m138v() {
        byte b9 = this.f389a[this.f390b];
        if ((b9 & 128) == 0) {
            return (byte) 1;
        }
        if ((b9 & 224) == 192 && m167b() >= 2 && m132k(this.f389a[this.f390b + 1])) {
            return (byte) 2;
        }
        if ((this.f389a[this.f390b] & 240) == 224 && m167b() >= 3 && m132k(this.f389a[this.f390b + 1]) && m132k(this.f389a[this.f390b + 2])) {
            return (byte) 3;
        }
        return ((this.f389a[this.f390b] & 248) == 240 && m167b() >= 4 && m132k(this.f389a[this.f390b + 1]) && m132k(this.f389a[this.f390b + 2]) && m132k(this.f389a[this.f390b + 3])) ? (byte) 4 : (byte) 0;
    }

    /* JADX INFO: renamed from: y */
    private char m139y(Charset charset, char[] cArr) {
        int iM137r;
        if (m167b() < m130i(charset) || (iM137r = m137r(charset)) == 0) {
            return (char) 0;
        }
        int iM8587a = AbstractC1802l.m8587a(iM137r >>> 8);
        if (Character.isSupplementaryCodePoint(iM8587a)) {
            return (char) 0;
        }
        char cM8530a = AbstractC1793c.m8530a(iM8587a);
        if (!AbstractC1793c.m8531b(cArr, cM8530a)) {
            return (char) 0;
        }
        this.f390b += AbstractC1798h.m8562e(iM137r & 255);
        return cM8530a;
    }

    /* JADX INFO: renamed from: A */
    public double m140A() {
        return Double.longBitsToDouble(m152M());
    }

    /* JADX INFO: renamed from: B */
    public float m141B() {
        return Float.intBitsToFloat(m142C());
    }

    /* JADX INFO: renamed from: C */
    public int m142C() {
        m134m(4);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        int i10 = (bArr[i8] & 255) << 24;
        int i11 = i8 + 2;
        this.f390b = i11;
        int i12 = ((bArr[i9] & 255) << 16) | i10;
        int i13 = i8 + 3;
        this.f390b = i13;
        int i14 = i12 | ((bArr[i11] & 255) << 8);
        this.f390b = i8 + 4;
        return (bArr[i13] & 255) | i14;
    }

    /* JADX INFO: renamed from: D */
    public int m143D() {
        m134m(3);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        int i10 = ((bArr[i8] & 255) << 24) >> 8;
        int i11 = i8 + 2;
        this.f390b = i11;
        int i12 = ((bArr[i9] & 255) << 8) | i10;
        this.f390b = i8 + 3;
        return (bArr[i11] & 255) | i12;
    }

    /* JADX INFO: renamed from: E */
    public String m144E() {
        return m145F(StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: F */
    public String m145F(Charset charset) {
        AbstractC1315o.m5657k(f387f.contains(charset), "Unsupported charset: %s", charset);
        if (m167b() == 0) {
            return null;
        }
        if (!charset.equals(StandardCharsets.US_ASCII)) {
            m171d0();
        }
        String strM157R = m157R(m129f(charset) - this.f390b, charset);
        if (this.f390b == this.f391c) {
            return strM157R;
        }
        m133l0(charset);
        return strM157R;
    }

    /* JADX INFO: renamed from: G */
    public int m146G() {
        m134m(4);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        int i10 = bArr[i8] & 255;
        int i11 = i8 + 2;
        this.f390b = i11;
        int i12 = ((bArr[i9] & 255) << 8) | i10;
        int i13 = i8 + 3;
        this.f390b = i13;
        int i14 = i12 | ((bArr[i11] & 255) << 16);
        this.f390b = i8 + 4;
        return ((bArr[i13] & 255) << 24) | i14;
    }

    /* JADX INFO: renamed from: H */
    public long m147H() {
        m134m(8);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        long j8 = ((long) bArr[i8]) & 255;
        int i10 = i8 + 2;
        this.f390b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 8);
        int i11 = i8 + 3;
        this.f390b = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 16);
        int i12 = i8 + 4;
        this.f390b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 24);
        int i13 = i8 + 5;
        this.f390b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 32);
        int i14 = i8 + 6;
        this.f390b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 40);
        int i15 = i8 + 7;
        this.f390b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 48);
        this.f390b = i8 + 8;
        return ((((long) bArr[i15]) & 255) << 56) | j14;
    }

    /* JADX INFO: renamed from: I */
    public short m148I() {
        m134m(2);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        int i10 = bArr[i8] & 255;
        this.f390b = i8 + 2;
        return (short) (((bArr[i9] & 255) << 8) | i10);
    }

    /* JADX INFO: renamed from: J */
    public long m149J() {
        m134m(4);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        long j8 = ((long) bArr[i8]) & 255;
        int i10 = i8 + 2;
        this.f390b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 8);
        int i11 = i8 + 3;
        this.f390b = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 16);
        this.f390b = i8 + 4;
        return ((((long) bArr[i11]) & 255) << 24) | j10;
    }

    /* JADX INFO: renamed from: K */
    public int m150K() {
        int iM146G = m146G();
        if (iM146G >= 0) {
            return iM146G;
        }
        throw new IllegalStateException("Top bit not zero: " + iM146G);
    }

    /* JADX INFO: renamed from: L */
    public int m151L() {
        m134m(2);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        int i10 = bArr[i8] & 255;
        this.f390b = i8 + 2;
        return ((bArr[i9] & 255) << 8) | i10;
    }

    /* JADX INFO: renamed from: M */
    public long m152M() {
        m134m(8);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        long j8 = (((long) bArr[i8]) & 255) << 56;
        int i10 = i8 + 2;
        this.f390b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 48);
        int i11 = i8 + 3;
        this.f390b = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 40);
        int i12 = i8 + 4;
        this.f390b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 32);
        int i13 = i8 + 5;
        this.f390b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 24);
        int i14 = i8 + 6;
        this.f390b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 16);
        int i15 = i8 + 7;
        this.f390b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 8);
        this.f390b = i8 + 8;
        return (((long) bArr[i15]) & 255) | j14;
    }

    /* JADX INFO: renamed from: N */
    public String m153N() {
        return m190z((char) 0);
    }

    /* JADX INFO: renamed from: O */
    public String m154O(int i8) {
        m135n(i8, new C0116G());
        if (i8 == 0) {
            return "";
        }
        int i9 = this.f390b;
        int i10 = (i9 + i8) - 1;
        String strM336I = AbstractC0144e0.m336I(this.f389a, i9, (i10 >= this.f391c || this.f389a[i10] != 0) ? i8 : i8 - 1);
        this.f390b += i8;
        return strM336I;
    }

    /* JADX INFO: renamed from: P */
    public short m155P() {
        m134m(2);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        int i10 = (bArr[i8] & 255) << 8;
        this.f390b = i8 + 2;
        return (short) ((bArr[i9] & 255) | i10);
    }

    /* JADX INFO: renamed from: Q */
    public String m156Q(int i8) {
        return m157R(i8, StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: R */
    public String m157R(int i8, Charset charset) {
        m135n(i8, new C0116G());
        String str = new String(this.f389a, this.f390b, i8, charset);
        this.f390b += i8;
        return str;
    }

    /* JADX INFO: renamed from: S */
    public int m158S() {
        return (m159T() << 21) | (m159T() << 14) | (m159T() << 7) | m159T();
    }

    /* JADX INFO: renamed from: T */
    public int m159T() {
        m134m(1);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        this.f390b = i8 + 1;
        return bArr[i8] & 255;
    }

    /* JADX INFO: renamed from: U */
    public int m160U() {
        m134m(4);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        int i10 = (bArr[i8] & 255) << 8;
        this.f390b = i8 + 2;
        int i11 = (bArr[i9] & 255) | i10;
        this.f390b = i8 + 4;
        return i11;
    }

    /* JADX INFO: renamed from: V */
    public long m161V() {
        m134m(4);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        long j8 = (((long) bArr[i8]) & 255) << 24;
        int i10 = i8 + 2;
        this.f390b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 16);
        int i11 = i8 + 3;
        this.f390b = i11;
        long j10 = j9 | ((((long) bArr[i10]) & 255) << 8);
        this.f390b = i8 + 4;
        return (((long) bArr[i11]) & 255) | j10;
    }

    /* JADX INFO: renamed from: W */
    public int m162W() {
        m134m(3);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        int i10 = (bArr[i8] & 255) << 16;
        int i11 = i8 + 2;
        this.f390b = i11;
        int i12 = ((bArr[i9] & 255) << 8) | i10;
        this.f390b = i8 + 3;
        return (bArr[i11] & 255) | i12;
    }

    /* JADX INFO: renamed from: X */
    public int m163X() {
        int iM142C = m142C();
        if (iM142C >= 0) {
            return iM142C;
        }
        throw new IllegalStateException("Top bit not zero: " + iM142C);
    }

    /* JADX INFO: renamed from: Y */
    public int m164Y() {
        return AbstractC1798h.m8562e(m165Z());
    }

    /* JADX INFO: renamed from: Z */
    public long m165Z() {
        long j8 = 0;
        for (int i8 = 0; i8 < 9; i8++) {
            if (this.f390b == this.f391c) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jM159T = m159T();
            j8 |= (127 & jM159T) << (i8 * 7);
            if ((jM159T & 128) == 0) {
                return j8;
            }
        }
        return j8;
    }

    /* JADX INFO: renamed from: a0 */
    public long m166a0() {
        long jM152M = m152M();
        if (jM152M >= 0) {
            return jM152M;
        }
        throw new IllegalStateException("Top bit not zero: " + jM152M);
    }

    /* JADX INFO: renamed from: b */
    public int m167b() {
        return Math.max(this.f391c - this.f390b, 0);
    }

    /* JADX INFO: renamed from: b0 */
    public int m168b0() {
        m134m(2);
        byte[] bArr = this.f389a;
        int i8 = this.f390b;
        int i9 = i8 + 1;
        this.f390b = i9;
        int i10 = (bArr[i8] & 255) << 8;
        this.f390b = i8 + 2;
        return (bArr[i9] & 255) | i10;
    }

    /* JADX INFO: renamed from: c */
    public int m169c() {
        return this.f389a.length;
    }

    /* JADX INFO: renamed from: c0 */
    public long m170c0() {
        int i8;
        m134m(1);
        long j8 = this.f389a[this.f390b];
        int i9 = 7;
        while (true) {
            if (i9 >= 0) {
                int i10 = 1 << i9;
                if ((((long) i10) & j8) == 0) {
                    if (i9 < 6) {
                        j8 &= (long) (i10 - 1);
                        i8 = 7 - i9;
                        break;
                    }
                    if (i9 == 7) {
                        i8 = 1;
                        break;
                    }
                } else {
                    i9--;
                }
            }
            i8 = 0;
            break;
        }
        if (i8 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j8);
        }
        m134m(i8);
        for (int i11 = 1; i11 < i8; i11++) {
            byte b9 = this.f389a[this.f390b + i11];
            if ((b9 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j8);
            }
            j8 = (j8 << 6) | ((long) (b9 & 63));
        }
        this.f390b += i8;
        return j8;
    }

    /* JADX INFO: renamed from: d0 */
    public Charset m171d0() {
        if (m167b() >= 3) {
            byte[] bArr = this.f389a;
            int i8 = this.f390b;
            if (bArr[i8] == -17 && bArr[i8 + 1] == -69 && bArr[i8 + 2] == -65) {
                this.f390b = i8 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (m167b() < 2) {
            return null;
        }
        byte[] bArr2 = this.f389a;
        int i9 = this.f390b;
        byte b9 = bArr2[i9];
        if (b9 == -2 && bArr2[i9 + 1] == -1) {
            this.f390b = i9 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b9 != -1 || bArr2[i9 + 1] != -2) {
            return null;
        }
        this.f390b = i9 + 2;
        return StandardCharsets.UTF_16LE;
    }

    /* JADX INFO: renamed from: e */
    public void m172e(int i8) {
        if (i8 > m169c()) {
            this.f389a = Arrays.copyOf(this.f389a, i8);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m173e0(int i8) {
        m176g0(m169c() < i8 ? new byte[i8] : this.f389a, i8);
    }

    /* JADX INFO: renamed from: f0 */
    public void m174f0(byte[] bArr) {
        m176g0(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public byte[] m175g() {
        return this.f389a;
    }

    /* JADX INFO: renamed from: g0 */
    public void m176g0(byte[] bArr, int i8) {
        this.f389a = bArr;
        this.f391c = i8;
        this.f390b = 0;
    }

    /* JADX INFO: renamed from: h */
    public int m177h() {
        return this.f390b;
    }

    /* JADX INFO: renamed from: h0 */
    public void m178h0(int i8) {
        AbstractC1315o.m5650d(i8 >= 0 && i8 <= this.f389a.length);
        this.f391c = i8;
    }

    /* JADX INFO: renamed from: i0 */
    public void m179i0(int i8) {
        AbstractC1315o.m5650d(i8 >= 0 && i8 <= this.f391c);
        this.f390b = i8;
    }

    /* JADX INFO: renamed from: j0 */
    public void m180j0(int i8) {
        m179i0(this.f390b + i8);
    }

    /* JADX INFO: renamed from: k0 */
    public void m181k0() {
        while ((m159T() & 128) != 0) {
        }
    }

    /* JADX INFO: renamed from: l */
    public int m182l() {
        return this.f391c;
    }

    /* JADX INFO: renamed from: o */
    public char m183o() {
        return m136p(ByteOrder.BIG_ENDIAN, 0);
    }

    /* JADX INFO: renamed from: q */
    public int m184q(Charset charset) {
        int iM137r = m137r(charset);
        if (iM137r != 0) {
            return AbstractC1798h.m8562e(iM137r >>> 8);
        }
        return 1114112;
    }

    /* JADX INFO: renamed from: s */
    public int m185s() {
        if (m167b() >= 4) {
            int iM142C = m142C();
            this.f390b -= 4;
            return iM142C;
        }
        throw new IndexOutOfBoundsException("position=" + this.f390b + ", limit=" + this.f391c);
    }

    /* JADX INFO: renamed from: t */
    public int m186t() {
        m134m(1);
        return this.f389a[this.f390b] & 255;
    }

    /* JADX INFO: renamed from: u */
    public int m187u() {
        if (m167b() >= 3) {
            int iM162W = m162W();
            this.f390b -= 3;
            return iM162W;
        }
        throw new IndexOutOfBoundsException("position=" + this.f390b + ", limit=" + this.f391c);
    }

    /* JADX INFO: renamed from: w */
    public void m188w(C0115F c0115f, int i8) {
        m189x(c0115f.f381a, 0, i8);
        c0115f.m123p(0);
    }

    /* JADX INFO: renamed from: x */
    public void m189x(byte[] bArr, int i8, int i9) {
        m134m(i9);
        System.arraycopy(this.f389a, this.f390b, bArr, i8, i9);
        this.f390b += i9;
    }

    /* JADX INFO: renamed from: z */
    public String m190z(char c9) {
        if (m167b() == 0) {
            return null;
        }
        int i8 = this.f390b;
        while (i8 < this.f391c && this.f389a[i8] != c9) {
            i8++;
        }
        byte[] bArr = this.f389a;
        int i9 = this.f390b;
        String strM336I = AbstractC0144e0.m336I(bArr, i9, i8 - i9);
        this.f390b = i8;
        if (i8 < this.f391c) {
            this.f390b = i8 + 1;
        }
        return strM336I;
    }

    public C0118I(int i8) {
        this.f389a = new byte[i8];
        this.f391c = i8;
    }

    public C0118I(byte[] bArr) {
        this.f389a = bArr;
        this.f391c = bArr.length;
    }

    public C0118I(byte[] bArr, int i8) {
        this.f389a = bArr;
        this.f391c = i8;
    }
}
