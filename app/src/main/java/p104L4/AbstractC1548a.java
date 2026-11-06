package p104L4;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import p086J4.AbstractC1303c;
import p086J4.AbstractC1315o;
import p113M4.AbstractC1607c;

/* JADX INFO: renamed from: L4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1548a {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1548a f6692a = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');

    /* JADX INFO: renamed from: b */
    private static final AbstractC1548a f6693b = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');

    /* JADX INFO: renamed from: c */
    private static final AbstractC1548a f6694c = new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');

    /* JADX INFO: renamed from: d */
    private static final AbstractC1548a f6695d = new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');

    /* JADX INFO: renamed from: e */
    private static final AbstractC1548a f6696e = new b("base16()", "0123456789ABCDEF");

    /* JADX INFO: renamed from: L4.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final String f6697a;

        /* JADX INFO: renamed from: b */
        private final char[] f6698b;

        /* JADX INFO: renamed from: c */
        final int f6699c;

        /* JADX INFO: renamed from: d */
        final int f6700d;

        /* JADX INFO: renamed from: e */
        final int f6701e;

        /* JADX INFO: renamed from: f */
        final int f6702f;

        /* JADX INFO: renamed from: g */
        private final byte[] f6703g;

        /* JADX INFO: renamed from: h */
        private final boolean[] f6704h;

        /* JADX INFO: renamed from: i */
        private final boolean f6705i;

        a(String str, char[] cArr) {
            this(str, cArr, m7283b(cArr), false);
        }

        /* JADX INFO: renamed from: b */
        private static byte[] m7283b(char[] cArr) {
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i8 = 0; i8 < cArr.length; i8++) {
                char c9 = cArr[i8];
                boolean z8 = true;
                AbstractC1315o.m5652f(c9 < 128, "Non-ASCII character: %s", c9);
                if (bArr[c9] != -1) {
                    z8 = false;
                }
                AbstractC1315o.m5652f(z8, "Duplicate character: %s", c9);
                bArr[c9] = (byte) i8;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: d */
        private boolean m7284d() {
            for (char c9 : this.f6698b) {
                if (AbstractC1303c.m5593c(c9)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        private boolean m7285e() {
            for (char c9 : this.f6698b) {
                if (AbstractC1303c.m5594d(c9)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: c */
        char m7286c(int i8) {
            return this.f6698b[i8];
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f6705i == aVar.f6705i && Arrays.equals(this.f6698b, aVar.f6698b)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        a m7287f() {
            if (this.f6705i) {
                return this;
            }
            byte[] bArr = this.f6703g;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            int i8 = 65;
            while (true) {
                if (i8 > 90) {
                    return new a(this.f6697a + ".ignoreCase()", this.f6698b, bArrCopyOf, true);
                }
                int i9 = i8 | 32;
                byte[] bArr2 = this.f6703g;
                byte b9 = bArr2[i8];
                byte b10 = bArr2[i9];
                if (b9 == -1) {
                    bArrCopyOf[i8] = b10;
                } else {
                    AbstractC1315o.m5669w(b10 == -1, "Can't ignoreCase() since '%s' and '%s' encode different values", (char) i8, (char) i9);
                    bArrCopyOf[i9] = b9;
                }
                i8++;
            }
        }

        /* JADX INFO: renamed from: g */
        a m7288g() {
            if (!m7285e()) {
                return this;
            }
            AbstractC1315o.m5668v(!m7284d(), "Cannot call lowerCase() on a mixed-case alphabet");
            char[] cArr = new char[this.f6698b.length];
            int i8 = 0;
            while (true) {
                char[] cArr2 = this.f6698b;
                if (i8 >= cArr2.length) {
                    break;
                }
                cArr[i8] = AbstractC1303c.m5595e(cArr2[i8]);
                i8++;
            }
            a aVar = new a(this.f6697a + ".lowerCase()", cArr);
            return this.f6705i ? aVar.m7287f() : aVar;
        }

        /* JADX INFO: renamed from: h */
        public boolean m7289h(char c9) {
            byte[] bArr = this.f6703g;
            return c9 < bArr.length && bArr[c9] != -1;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f6698b) + (this.f6705i ? 1231 : 1237);
        }

        public String toString() {
            return this.f6697a;
        }

        private a(String str, char[] cArr, byte[] bArr, boolean z8) {
            this.f6697a = (String) AbstractC1315o.m5662p(str);
            this.f6698b = (char[]) AbstractC1315o.m5662p(cArr);
            try {
                int iM7534e = AbstractC1607c.m7534e(cArr.length, RoundingMode.UNNECESSARY);
                this.f6700d = iM7534e;
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iM7534e);
                int i8 = 1 << (3 - iNumberOfTrailingZeros);
                this.f6701e = i8;
                this.f6702f = iM7534e >> iNumberOfTrailingZeros;
                this.f6699c = cArr.length - 1;
                this.f6703g = bArr;
                boolean[] zArr = new boolean[i8];
                for (int i9 = 0; i9 < this.f6702f; i9++) {
                    zArr[AbstractC1607c.m7531b(i9 * 8, this.f6700d, RoundingMode.CEILING)] = true;
                }
                this.f6704h = zArr;
                this.f6705i = z8;
            } catch (ArithmeticException e9) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e9);
            }
        }
    }

    /* JADX INFO: renamed from: L4.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends d {

        /* JADX INFO: renamed from: i */
        final char[] f6706i;

        b(String str, String str2) {
            this(new a(str, str2.toCharArray()));
        }

        @Override // p104L4.AbstractC1548a.d, p104L4.AbstractC1548a
        /* JADX INFO: renamed from: c */
        void mo7279c(Appendable appendable, byte[] bArr, int i8, int i9) throws IOException {
            AbstractC1315o.m5662p(appendable);
            AbstractC1315o.m5666t(i8, i8 + i9, bArr.length);
            for (int i10 = 0; i10 < i9; i10++) {
                int i11 = bArr[i8 + i10] & 255;
                appendable.append(this.f6706i[i11]);
                appendable.append(this.f6706i[i11 | 256]);
            }
        }

        @Override // p104L4.AbstractC1548a.d
        /* JADX INFO: renamed from: g */
        AbstractC1548a mo7290g(a aVar, Character ch) {
            return new b(aVar);
        }

        private b(a aVar) {
            super(aVar, null);
            this.f6706i = new char[512];
            AbstractC1315o.m5650d(aVar.f6698b.length == 16);
            for (int i8 = 0; i8 < 256; i8++) {
                this.f6706i[i8] = aVar.m7286c(i8 >>> 4);
                this.f6706i[i8 | 256] = aVar.m7286c(i8 & 15);
            }
        }
    }

    /* JADX INFO: renamed from: L4.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c extends d {
        c(String str, String str2, Character ch) {
            this(new a(str, str2.toCharArray()), ch);
        }

        @Override // p104L4.AbstractC1548a.d, p104L4.AbstractC1548a
        /* JADX INFO: renamed from: c */
        void mo7279c(Appendable appendable, byte[] bArr, int i8, int i9) throws IOException {
            AbstractC1315o.m5662p(appendable);
            int i10 = i8 + i9;
            AbstractC1315o.m5666t(i8, i10, bArr.length);
            while (i9 >= 3) {
                int i11 = i8 + 2;
                int i12 = ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8] & 255) << 16);
                i8 += 3;
                int i13 = i12 | (bArr[i11] & 255);
                appendable.append(this.f6707f.m7286c(i13 >>> 18));
                appendable.append(this.f6707f.m7286c((i13 >>> 12) & 63));
                appendable.append(this.f6707f.m7286c((i13 >>> 6) & 63));
                appendable.append(this.f6707f.m7286c(i13 & 63));
                i9 -= 3;
            }
            if (i8 < i10) {
                m7291f(appendable, bArr, i8, i10 - i8);
            }
        }

        @Override // p104L4.AbstractC1548a.d
        /* JADX INFO: renamed from: g */
        AbstractC1548a mo7290g(a aVar, Character ch) {
            return new c(aVar, ch);
        }

        private c(a aVar, Character ch) {
            super(aVar, ch);
            AbstractC1315o.m5650d(aVar.f6698b.length == 64);
        }
    }

    /* JADX INFO: renamed from: L4.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends AbstractC1548a {

        /* JADX INFO: renamed from: f */
        final a f6707f;

        /* JADX INFO: renamed from: g */
        final Character f6708g;

        /* JADX INFO: renamed from: h */
        private volatile AbstractC1548a f6709h;

        d(String str, String str2, Character ch) {
            this(new a(str, str2.toCharArray()), ch);
        }

        @Override // p104L4.AbstractC1548a
        /* JADX INFO: renamed from: c */
        void mo7279c(Appendable appendable, byte[] bArr, int i8, int i9) throws IOException {
            AbstractC1315o.m5662p(appendable);
            AbstractC1315o.m5666t(i8, i8 + i9, bArr.length);
            int i10 = 0;
            while (i10 < i9) {
                m7291f(appendable, bArr, i8 + i10, Math.min(this.f6707f.f6702f, i9 - i10));
                i10 += this.f6707f.f6702f;
            }
        }

        @Override // p104L4.AbstractC1548a
        /* JADX INFO: renamed from: d */
        public AbstractC1548a mo7280d() {
            AbstractC1548a abstractC1548aMo7290g = this.f6709h;
            if (abstractC1548aMo7290g == null) {
                a aVarM7288g = this.f6707f.m7288g();
                abstractC1548aMo7290g = aVarM7288g == this.f6707f ? this : mo7290g(aVarM7288g, this.f6708g);
                this.f6709h = abstractC1548aMo7290g;
            }
            return abstractC1548aMo7290g;
        }

        @Override // p104L4.AbstractC1548a
        /* JADX INFO: renamed from: e */
        int mo7281e(int i8) {
            a aVar = this.f6707f;
            return aVar.f6701e * AbstractC1607c.m7531b(i8, aVar.f6702f, RoundingMode.CEILING);
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f6707f.equals(dVar.f6707f) && Objects.equals(this.f6708g, dVar.f6708g)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        void m7291f(Appendable appendable, byte[] bArr, int i8, int i9) throws IOException {
            AbstractC1315o.m5662p(appendable);
            AbstractC1315o.m5666t(i8, i8 + i9, bArr.length);
            int i10 = 0;
            AbstractC1315o.m5650d(i9 <= this.f6707f.f6702f);
            long j8 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                j8 = (j8 | ((long) (bArr[i8 + i11] & 255))) << 8;
            }
            int i12 = ((i9 + 1) * 8) - this.f6707f.f6700d;
            while (i10 < i9 * 8) {
                a aVar = this.f6707f;
                appendable.append(aVar.m7286c(((int) (j8 >>> (i12 - i10))) & aVar.f6699c));
                i10 += this.f6707f.f6700d;
            }
            if (this.f6708g != null) {
                while (i10 < this.f6707f.f6702f * 8) {
                    appendable.append(this.f6708g.charValue());
                    i10 += this.f6707f.f6700d;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        AbstractC1548a mo7290g(a aVar, Character ch) {
            return new d(aVar, ch);
        }

        public int hashCode() {
            return this.f6707f.hashCode() ^ Objects.hashCode(this.f6708g);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BaseEncoding.");
            sb.append(this.f6707f);
            if (8 % this.f6707f.f6700d != 0) {
                if (this.f6708g == null) {
                    sb.append(".omitPadding()");
                } else {
                    sb.append(".withPadChar('");
                    sb.append(this.f6708g);
                    sb.append("')");
                }
            }
            return sb.toString();
        }

        d(a aVar, Character ch) {
            this.f6707f = (a) AbstractC1315o.m5662p(aVar);
            AbstractC1315o.m5657k(ch == null || !aVar.m7289h(ch.charValue()), "Padding character %s was already in alphabet", ch);
            this.f6708g = ch;
        }
    }

    AbstractC1548a() {
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC1548a m7277a() {
        return f6696e;
    }

    /* JADX INFO: renamed from: b */
    public final String m7278b(byte[] bArr, int i8, int i9) {
        AbstractC1315o.m5666t(i8, i8 + i9, bArr.length);
        StringBuilder sb = new StringBuilder(mo7281e(i9));
        try {
            mo7279c(sb, bArr, i8, i9);
            return sb.toString();
        } catch (IOException e9) {
            throw new AssertionError(e9);
        }
    }

    /* JADX INFO: renamed from: c */
    abstract void mo7279c(Appendable appendable, byte[] bArr, int i8, int i9);

    /* JADX INFO: renamed from: d */
    public abstract AbstractC1548a mo7280d();

    /* JADX INFO: renamed from: e */
    abstract int mo7281e(int i8);
}
