package p276d8;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import p169S6.AbstractC2364j;
import p286e8.AbstractC6026b;
import p286e8.AbstractC6027c;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: d8.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C5926h implements Serializable, Comparable {

    /* JADX INFO: renamed from: q */
    public static final a f26436q = new a(null);

    /* JADX INFO: renamed from: r */
    public static final C5926h f26437r = new C5926h(new byte[0]);

    /* JADX INFO: renamed from: n */
    private final byte[] f26438n;

    /* JADX INFO: renamed from: o */
    private transient int f26439o;

    /* JADX INFO: renamed from: p */
    private transient String f26440p;

    /* JADX INFO: renamed from: d8.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ C5926h m29794g(a aVar, byte[] bArr, int i8, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                i8 = 0;
            }
            if ((i10 & 2) != 0) {
                i9 = bArr.length;
            }
            return aVar.m29800f(bArr, i8, i9);
        }

        /* JADX INFO: renamed from: a */
        public final C5926h m29795a(String str) {
            AbstractC6232n.m31003e(str, "<this>");
            byte[] bArrM29664a = AbstractC5912a.m29664a(str);
            if (bArrM29664a != null) {
                return new C5926h(bArrM29664a);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final C5926h m29796b(String str) {
            AbstractC6232n.m31003e(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i8 = 0; i8 < length; i8++) {
                int i9 = i8 * 2;
                bArr[i8] = (byte) ((AbstractC6027c.m30427b(str.charAt(i9)) << 4) + AbstractC6027c.m30427b(str.charAt(i9 + 1)));
            }
            return new C5926h(bArr);
        }

        /* JADX INFO: renamed from: c */
        public final C5926h m29797c(String str, Charset charset) {
            AbstractC6232n.m31003e(str, "<this>");
            AbstractC6232n.m31003e(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            AbstractC6232n.m31002d(bytes, "getBytes(...)");
            return new C5926h(bytes);
        }

        /* JADX INFO: renamed from: d */
        public final C5926h m29798d(String str) {
            AbstractC6232n.m31003e(str, "<this>");
            C5926h c5926h = new C5926h(AbstractC5929i0.m29812a(str));
            c5926h.m29781F(str);
            return c5926h;
        }

        /* JADX INFO: renamed from: e */
        public final C5926h m29799e(byte... bArr) {
            AbstractC6232n.m31003e(bArr, "data");
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            AbstractC6232n.m31002d(bArrCopyOf, "copyOf(...)");
            return new C5926h(bArrCopyOf);
        }

        /* JADX INFO: renamed from: f */
        public final C5926h m29800f(byte[] bArr, int i8, int i9) {
            AbstractC6232n.m31003e(bArr, "<this>");
            AbstractC5914b.m29671b(bArr.length, i8, i9);
            return new C5926h(AbstractC2364j.m10990m(bArr, i8, i9 + i8));
        }

        private a() {
        }
    }

    public C5926h(byte[] bArr) {
        AbstractC6232n.m31003e(bArr, "data");
        this.f26438n = bArr;
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ int m29774A(C5926h c5926h, C5926h c5926h2, int i8, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i9 & 2) != 0) {
            i8 = c5926h.size();
        }
        return c5926h.m29793y(c5926h2, i8);
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ C5926h m29775L(C5926h c5926h, int i8, int i9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = c5926h.size();
        }
        return c5926h.mo29681K(i8, i9);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ String m29776f(C5926h c5926h, boolean z8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: base64");
        }
        if ((i8 & 1) != 0) {
            z8 = true;
        }
        return c5926h.mo29687b(z8);
    }

    /* JADX INFO: renamed from: k */
    public static final C5926h m29777k(String str) {
        return f26436q.m29798d(str);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ int m29778v(C5926h c5926h, C5926h c5926h2, int i8, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i9 & 2) != 0) {
            i8 = 0;
        }
        return c5926h.m29792t(c5926h2, i8);
    }

    /* JADX INFO: renamed from: B */
    public final C5926h m29779B() {
        return mo29688j("MD5");
    }

    /* JADX INFO: renamed from: C */
    public boolean mo29678C(int i8, C5926h c5926h, int i9, int i10) {
        AbstractC6232n.m31003e(c5926h, "other");
        return c5926h.mo29679D(i9, m29789o(), i8, i10);
    }

    /* JADX INFO: renamed from: D */
    public boolean mo29679D(int i8, byte[] bArr, int i9, int i10) {
        AbstractC6232n.m31003e(bArr, "other");
        return i8 >= 0 && i8 <= m29789o().length - i10 && i9 >= 0 && i9 <= bArr.length - i10 && AbstractC5914b.m29670a(m29789o(), i8, bArr, i9, i10);
    }

    /* JADX INFO: renamed from: E */
    public final void m29780E(int i8) {
        this.f26439o = i8;
    }

    /* JADX INFO: renamed from: F */
    public final void m29781F(String str) {
        this.f26440p = str;
    }

    /* JADX INFO: renamed from: G */
    public final C5926h m29782G() {
        return mo29688j("SHA-1");
    }

    /* JADX INFO: renamed from: H */
    public final C5926h m29783H() {
        return mo29688j("SHA-256");
    }

    /* JADX INFO: renamed from: I */
    public final boolean m29784I(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "prefix");
        return mo29678C(0, c5926h, 0, c5926h.size());
    }

    /* JADX INFO: renamed from: J */
    public String mo29680J(Charset charset) {
        AbstractC6232n.m31003e(charset, "charset");
        return new String(this.f26438n, charset);
    }

    /* JADX INFO: renamed from: K */
    public C5926h mo29681K(int i8, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (i9 <= m29789o().length) {
            if (i9 - i8 >= 0) {
                return (i8 == 0 && i9 == m29789o().length) ? this : new C5926h(AbstractC2364j.m10990m(m29789o(), i8, i9));
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException(("endIndex > length(" + m29789o().length + ')').toString());
    }

    /* JADX INFO: renamed from: M */
    public C5926h mo29682M() {
        for (int i8 = 0; i8 < m29789o().length; i8++) {
            byte b9 = m29789o()[i8];
            if (b9 >= 65 && b9 <= 90) {
                byte[] bArrM29789o = m29789o();
                byte[] bArrCopyOf = Arrays.copyOf(bArrM29789o, bArrM29789o.length);
                AbstractC6232n.m31002d(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i8] = (byte) (b9 + 32);
                for (int i9 = i8 + 1; i9 < bArrCopyOf.length; i9++) {
                    byte b10 = bArrCopyOf[i9];
                    if (b10 >= 65 && b10 <= 90) {
                        bArrCopyOf[i9] = (byte) (b10 + 32);
                    }
                }
                return new C5926h(bArrCopyOf);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: N */
    public byte[] mo29683N() {
        byte[] bArrM29789o = m29789o();
        byte[] bArrCopyOf = Arrays.copyOf(bArrM29789o, bArrM29789o.length);
        AbstractC6232n.m31002d(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: O */
    public String m29785O() {
        String strM29791r = m29791r();
        if (strM29791r != null) {
            return strM29791r;
        }
        String strM29814c = AbstractC5929i0.m29814c(mo29692w());
        m29781F(strM29814c);
        return strM29814c;
    }

    /* JADX INFO: renamed from: P */
    public void mo29684P(C5920e c5920e, int i8, int i9) {
        AbstractC6232n.m31003e(c5920e, "buffer");
        AbstractC6026b.m30424c(this, c5920e, i8, i9);
    }

    /* JADX INFO: renamed from: b */
    public String mo29687b(boolean z8) {
        return AbstractC5912a.m29666c(m29789o(), z8, null, 2, null);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5926h) {
            C5926h c5926h = (C5926h) obj;
            if (c5926h.size() == m29789o().length && c5926h.mo29679D(0, m29789o(), 0, m29789o().length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iM29790p = m29790p();
        if (iM29790p != 0) {
            return iM29790p;
        }
        int iHashCode = Arrays.hashCode(m29789o());
        m29780E(iHashCode);
        return iHashCode;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "other");
        int size = size();
        int size2 = c5926h.size();
        int iMin = Math.min(size, size2);
        for (int i8 = 0; i8 < iMin; i8++) {
            int iM29788n = m29788n(i8) & 255;
            int iM29788n2 = c5926h.m29788n(i8) & 255;
            if (iM29788n != iM29788n2) {
                return iM29788n < iM29788n2 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    /* JADX INFO: renamed from: j */
    public C5926h mo29688j(String str) throws NoSuchAlgorithmException {
        AbstractC6232n.m31003e(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f26438n, 0, size());
        byte[] bArrDigest = messageDigest.digest();
        AbstractC6232n.m31000b(bArrDigest);
        return new C5926h(bArrDigest);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m29787m(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "suffix");
        return mo29678C(size() - c5926h.size(), c5926h, 0, c5926h.size());
    }

    /* JADX INFO: renamed from: n */
    public final byte m29788n(int i8) {
        return mo29693x(i8);
    }

    /* JADX INFO: renamed from: o */
    public final byte[] m29789o() {
        return this.f26438n;
    }

    /* JADX INFO: renamed from: p */
    public final int m29790p() {
        return this.f26439o;
    }

    /* JADX INFO: renamed from: q */
    public int mo29689q() {
        return m29789o().length;
    }

    /* JADX INFO: renamed from: r */
    public final String m29791r() {
        return this.f26440p;
    }

    /* JADX INFO: renamed from: s */
    public String mo29690s() {
        char[] cArr = new char[m29789o().length * 2];
        int i8 = 0;
        for (byte b9 : m29789o()) {
            int i9 = i8 + 1;
            cArr[i8] = AbstractC6026b.m30425d()[(b9 >> 4) & 15];
            i8 += 2;
            cArr[i9] = AbstractC6026b.m30425d()[b9 & 15];
        }
        return AbstractC6817n.m32634w(cArr);
    }

    public final int size() {
        return mo29689q();
    }

    /* JADX INFO: renamed from: t */
    public final int m29792t(C5926h c5926h, int i8) {
        AbstractC6232n.m31003e(c5926h, "other");
        return mo29691u(c5926h.mo29692w(), i8);
    }

    public String toString() {
        if (m29789o().length == 0) {
            return "[size=0]";
        }
        int iM30423b = AbstractC6026b.m30423b(m29789o(), 64);
        if (iM30423b != -1) {
            String strM29785O = m29785O();
            String strSubstring = strM29785O.substring(0, iM30423b);
            AbstractC6232n.m31002d(strSubstring, "substring(...)");
            String strJ = AbstractC6817n.m32629J(AbstractC6817n.m32629J(AbstractC6817n.m32629J(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iM30423b >= strM29785O.length()) {
                return "[text=" + strJ + ']';
            }
            return "[size=" + m29789o().length + " text=" + strJ + "…]";
        }
        if (m29789o().length <= 64) {
            return "[hex=" + mo29690s() + ']';
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[size=");
        sb.append(m29789o().length);
        sb.append(" hex=");
        if (64 <= m29789o().length) {
            sb.append((64 == m29789o().length ? this : new C5926h(AbstractC2364j.m10990m(m29789o(), 0, 64))).mo29690s());
            sb.append("…]");
            return sb.toString();
        }
        throw new IllegalArgumentException(("endIndex > length(" + m29789o().length + ')').toString());
    }

    /* JADX INFO: renamed from: u */
    public int mo29691u(byte[] bArr, int i8) {
        AbstractC6232n.m31003e(bArr, "other");
        int length = m29789o().length - bArr.length;
        int iMax = Math.max(i8, 0);
        if (iMax > length) {
            return -1;
        }
        while (!AbstractC5914b.m29670a(m29789o(), iMax, bArr, 0, bArr.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: w */
    public byte[] mo29692w() {
        return m29789o();
    }

    /* JADX INFO: renamed from: x */
    public byte mo29693x(int i8) {
        return m29789o()[i8];
    }

    /* JADX INFO: renamed from: y */
    public final int m29793y(C5926h c5926h, int i8) {
        AbstractC6232n.m31003e(c5926h, "other");
        return mo29694z(c5926h.mo29692w(), i8);
    }

    /* JADX INFO: renamed from: z */
    public int mo29694z(byte[] bArr, int i8) {
        AbstractC6232n.m31003e(bArr, "other");
        for (int iMin = Math.min(i8, m29789o().length - bArr.length); -1 < iMin; iMin--) {
            if (AbstractC5914b.m29670a(m29789o(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }
}
