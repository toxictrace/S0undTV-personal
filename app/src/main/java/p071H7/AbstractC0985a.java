package p071H7;

import java.util.ArrayList;
import p160R6.C2272d;
import p160R6.C2280l;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: H7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0985a {

    /* JADX INFO: renamed from: a */
    public int f3916a;

    /* JADX INFO: renamed from: c */
    private String f3918c;

    /* JADX INFO: renamed from: b */
    public final C1004t f3917b = new C1004t();

    /* JADX INFO: renamed from: d */
    private StringBuilder f3919d = new StringBuilder();

    /* JADX INFO: renamed from: I */
    private final String m4271I() {
        String str = this.f3918c;
        AbstractC6232n.m31000b(str);
        this.f3918c = null;
        return str;
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ boolean m4272L(AbstractC0985a abstractC0985a, boolean z8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if ((i8 & 1) != 0) {
            z8 = true;
        }
        return abstractC0985a.m4291K(z8);
    }

    /* JADX INFO: renamed from: N */
    private final boolean m4273N() {
        return mo4284A().charAt(this.f3916a - 1) != '\"';
    }

    /* JADX INFO: renamed from: a */
    private final int m4274a(int i8) {
        int iMo4287E = mo4287E(i8);
        if (iMo4287E == -1) {
            m4281v(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new C2272d();
        }
        int i9 = iMo4287E + 1;
        char cCharAt = mo4284A().charAt(iMo4287E);
        if (cCharAt == 'u') {
            return m4276c(mo4284A(), i9);
        }
        char cM4307b = AbstractC0986b.m4307b(cCharAt);
        if (cM4307b != 0) {
            this.f3919d.append(cM4307b);
            return i9;
        }
        m4281v(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new C2272d();
    }

    /* JADX INFO: renamed from: b */
    private final int m4275b(int i8, int i9) {
        m4293d(i8, i9);
        return m4274a(i9 + 1);
    }

    /* JADX INFO: renamed from: c */
    private final int m4276c(CharSequence charSequence, int i8) {
        int i9 = i8 + 4;
        if (i9 < charSequence.length()) {
            this.f3919d.append((char) ((m4283z(charSequence, i8) << 12) + (m4283z(charSequence, i8 + 1) << 8) + (m4283z(charSequence, i8 + 2) << 4) + m4283z(charSequence, i8 + 3)));
            return i9;
        }
        this.f3916a = i8;
        m4301s();
        if (this.f3916a + 4 < charSequence.length()) {
            return m4276c(charSequence, this.f3916a);
        }
        m4281v(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new C2272d();
    }

    /* JADX INFO: renamed from: f */
    private final boolean m4277f(int i8) {
        int iMo4287E = mo4287E(i8);
        if (iMo4287E >= mo4284A().length() || iMo4287E == -1) {
            m4281v(this, "EOF", 0, null, 6, null);
            throw new C2272d();
        }
        int i9 = iMo4287E + 1;
        int iCharAt = mo4284A().charAt(iMo4287E) | ' ';
        if (iCharAt == 102) {
            m4278h("alse", i9);
            return false;
        }
        if (iCharAt == 116) {
            m4278h("rue", i9);
            return true;
        }
        m4281v(this, "Expected valid boolean literal prefix, but had '" + m4299p() + '\'', 0, null, 6, null);
        throw new C2272d();
    }

    /* JADX INFO: renamed from: h */
    private final void m4278h(String str, int i8) {
        if (mo4284A().length() - i8 < str.length()) {
            m4281v(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new C2272d();
        }
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            if (str.charAt(i9) != (mo4284A().charAt(i8 + i9) | ' ')) {
                m4281v(this, "Expected valid boolean literal prefix, but had '" + m4299p() + '\'', 0, null, 6, null);
                throw new C2272d();
            }
        }
        this.f3916a = i8 + str.length();
    }

    /* JADX INFO: renamed from: m */
    private static final double m4279m(long j8, boolean z8) {
        if (!z8) {
            return Math.pow(10.0d, -j8);
        }
        if (z8) {
            return Math.pow(10.0d, j8);
        }
        throw new C2280l();
    }

    /* JADX INFO: renamed from: r */
    private final String m4280r(int i8, int i9) {
        m4293d(i8, i9);
        String string = this.f3919d.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        this.f3919d.setLength(0);
        return string;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ Void m4281v(AbstractC0985a abstractC0985a, String str, int i8, String str2, int i9, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i9 & 2) != 0) {
            i8 = abstractC0985a.f3916a;
        }
        if ((i9 & 4) != 0) {
            str2 = "";
        }
        return abstractC0985a.m4303u(str, i8, str2);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ Void m4282x(AbstractC0985a abstractC0985a, byte b9, boolean z8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i8 & 2) != 0) {
            z8 = true;
        }
        return abstractC0985a.m4304w(b9, z8);
    }

    /* JADX INFO: renamed from: z */
    private final int m4283z(CharSequence charSequence, int i8) {
        char cCharAt = charSequence.charAt(i8);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m4281v(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        throw new C2272d();
    }

    /* JADX INFO: renamed from: A */
    protected abstract CharSequence mo4284A();

    /* JADX INFO: renamed from: B */
    protected final boolean m4285B(char c9) {
        return (c9 == ',' || c9 == ':' || c9 == ']' || c9 == '}') ? false : true;
    }

    /* JADX INFO: renamed from: C */
    public byte mo4259C() {
        CharSequence charSequenceMo4284A = mo4284A();
        int i8 = this.f3916a;
        while (true) {
            int iMo4287E = mo4287E(i8);
            if (iMo4287E == -1) {
                this.f3916a = iMo4287E;
                return (byte) 10;
            }
            char cCharAt = charSequenceMo4284A.charAt(iMo4287E);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f3916a = iMo4287E;
                return AbstractC0986b.m4306a(cCharAt);
            }
            i8 = iMo4287E + 1;
        }
    }

    /* JADX INFO: renamed from: D */
    public final String m4286D(boolean z8) {
        String strM4297n;
        byte bMo4259C = mo4259C();
        if (z8) {
            if (bMo4259C != 1 && bMo4259C != 0) {
                return null;
            }
            strM4297n = m4299p();
        } else {
            if (bMo4259C != 1) {
                return null;
            }
            strM4297n = m4297n();
        }
        this.f3918c = strM4297n;
        return strM4297n;
    }

    /* JADX INFO: renamed from: E */
    public abstract int mo4287E(int i8);

    /* JADX INFO: renamed from: F */
    public final void m4288F(boolean z8) {
        ArrayList arrayList = new ArrayList();
        byte bMo4259C = mo4259C();
        if (bMo4259C != 8 && bMo4259C != 6) {
            m4299p();
            return;
        }
        while (true) {
            byte bMo4259C2 = mo4259C();
            if (bMo4259C2 != 1) {
                if (bMo4259C2 == 8 || bMo4259C2 == 6) {
                    arrayList.add(Byte.valueOf(bMo4259C2));
                } else if (bMo4259C2 == 9) {
                    if (((Number) AbstractC2370p.m11075W(arrayList)).byteValue() != 8) {
                        throw AbstractC1001q.m4351d(this.f3916a, "found ] instead of } at path: " + this.f3917b, mo4284A());
                    }
                    AbstractC2370p.m11053C(arrayList);
                } else if (bMo4259C2 == 7) {
                    if (((Number) AbstractC2370p.m11075W(arrayList)).byteValue() != 6) {
                        throw AbstractC1001q.m4351d(this.f3916a, "found } instead of ] at path: " + this.f3917b, mo4284A());
                    }
                    AbstractC2370p.m11053C(arrayList);
                } else if (bMo4259C2 == 10) {
                    m4281v(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new C2272d();
                }
                mo4262j();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z8) {
                m4299p();
            } else {
                mo4295i();
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public abstract int mo4260G();

    /* JADX INFO: renamed from: H */
    public String m4289H(int i8, int i9) {
        return mo4284A().subSequence(i8, i9).toString();
    }

    /* JADX INFO: renamed from: J */
    public final boolean m4290J() {
        int iMo4260G = mo4260G();
        CharSequence charSequenceMo4284A = mo4284A();
        if (iMo4260G >= charSequenceMo4284A.length() || iMo4260G == -1 || charSequenceMo4284A.charAt(iMo4260G) != ',') {
            return false;
        }
        this.f3916a++;
        return true;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m4291K(boolean z8) {
        int iMo4287E = mo4287E(mo4260G());
        int length = mo4284A().length() - iMo4287E;
        if (length < 4 || iMo4287E == -1) {
            return false;
        }
        for (int i8 = 0; i8 < 4; i8++) {
            if ("null".charAt(i8) != mo4284A().charAt(iMo4287E + i8)) {
                return false;
            }
        }
        if (length > 4 && AbstractC0986b.m4306a(mo4284A().charAt(iMo4287E + 4)) == 0) {
            return false;
        }
        if (!z8) {
            return true;
        }
        this.f3916a = iMo4287E + 4;
        return true;
    }

    /* JADX INFO: renamed from: M */
    protected final void m4292M(char c9) {
        int i8 = this.f3916a;
        if (i8 > 0 && c9 == '\"') {
            try {
                this.f3916a = i8 - 1;
                String strM4299p = m4299p();
                this.f3916a = i8;
                if (AbstractC6232n.m30999a(strM4299p, "null")) {
                    m4303u("Expected string literal but 'null' literal was found", this.f3916a - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new C2272d();
                }
            } catch (Throwable th) {
                this.f3916a = i8;
                throw th;
            }
        }
        m4282x(this, AbstractC0986b.m4306a(c9), false, 2, null);
        throw new C2272d();
    }

    /* JADX INFO: renamed from: d */
    protected void m4293d(int i8, int i9) {
        this.f3919d.append(mo4284A(), i8, i9);
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo4261e();

    /* JADX INFO: renamed from: g */
    public final boolean m4294g() {
        boolean z8;
        int iMo4260G = mo4260G();
        if (iMo4260G == mo4284A().length()) {
            m4281v(this, "EOF", 0, null, 6, null);
            throw new C2272d();
        }
        if (mo4284A().charAt(iMo4260G) == '\"') {
            iMo4260G++;
            z8 = true;
        } else {
            z8 = false;
        }
        boolean zM4277f = m4277f(iMo4260G);
        if (!z8) {
            return zM4277f;
        }
        if (this.f3916a == mo4284A().length()) {
            m4281v(this, "EOF", 0, null, 6, null);
            throw new C2272d();
        }
        if (mo4284A().charAt(this.f3916a) == '\"') {
            this.f3916a++;
            return zM4277f;
        }
        m4281v(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new C2272d();
    }

    /* JADX INFO: renamed from: i */
    public abstract String mo4295i();

    /* JADX INFO: renamed from: j */
    public abstract byte mo4262j();

    /* JADX INFO: renamed from: k */
    public abstract void mo4263k(char c9);

    /* JADX INFO: renamed from: l */
    public final long m4296l() {
        boolean z8;
        boolean z9;
        int iMo4287E = mo4287E(mo4260G());
        if (iMo4287E >= mo4284A().length() || iMo4287E == -1) {
            m4281v(this, "EOF", 0, null, 6, null);
            throw new C2272d();
        }
        if (mo4284A().charAt(iMo4287E) == '\"') {
            iMo4287E++;
            if (iMo4287E == mo4284A().length()) {
                m4281v(this, "EOF", 0, null, 6, null);
                throw new C2272d();
            }
            z8 = true;
        } else {
            z8 = false;
        }
        int i8 = iMo4287E;
        boolean z10 = false;
        boolean z11 = false;
        long j8 = 0;
        long j9 = 0;
        loop0: while (true) {
            z9 = false;
            while (true) {
                if (i8 == mo4284A().length()) {
                    break loop0;
                }
                char cCharAt = mo4284A().charAt(i8);
                if ((cCharAt == 'e' || cCharAt == 'E') && !z10) {
                    if (i8 == iMo4287E) {
                        m4281v(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, null, 6, null);
                        throw new C2272d();
                    }
                    i8++;
                    z10 = true;
                } else if (cCharAt != '-' || !z10) {
                    if (cCharAt != '+' || !z10) {
                        if (cCharAt != '-') {
                            if (AbstractC0986b.m4306a(cCharAt) != 0) {
                                break loop0;
                            }
                            i8++;
                            int i9 = cCharAt - '0';
                            if (i9 < 0 || i9 >= 10) {
                                m4281v(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6, null);
                                throw new C2272d();
                            }
                            if (z10) {
                                j9 = (j9 * ((long) 10)) + ((long) i9);
                            } else {
                                j8 = (j8 * ((long) 10)) - ((long) i9);
                                if (j8 > 0) {
                                    m4281v(this, "Numeric value overflow", 0, null, 6, null);
                                    throw new C2272d();
                                }
                            }
                        } else {
                            if (i8 != iMo4287E) {
                                m4281v(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                                throw new C2272d();
                            }
                            i8++;
                            z11 = true;
                        }
                    } else {
                        if (i8 == iMo4287E) {
                            m4281v(this, "Unexpected symbol '+' in numeric literal", 0, null, 6, null);
                            throw new C2272d();
                        }
                        i8++;
                    }
                }
                z9 = true;
            }
            if (i8 == iMo4287E) {
                m4281v(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                throw new C2272d();
            }
            i8++;
        }
        boolean z12 = i8 != iMo4287E;
        if (iMo4287E == i8 || (z11 && iMo4287E == i8 - 1)) {
            m4281v(this, "Expected numeric literal", 0, null, 6, null);
            throw new C2272d();
        }
        if (z8) {
            if (!z12) {
                m4281v(this, "EOF", 0, null, 6, null);
                throw new C2272d();
            }
            if (mo4284A().charAt(i8) != '\"') {
                m4281v(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new C2272d();
            }
            i8++;
        }
        this.f3916a = i8;
        if (z10) {
            double dM4279m = j8 * m4279m(j9, z9);
            if (dM4279m > 9.223372036854776E18d || dM4279m < -9.223372036854776E18d) {
                m4281v(this, "Numeric value overflow", 0, null, 6, null);
                throw new C2272d();
            }
            if (Math.floor(dM4279m) != dM4279m) {
                m4281v(this, "Can't convert " + dM4279m + " to Long", 0, null, 6, null);
                throw new C2272d();
            }
            j8 = (long) dM4279m;
        }
        if (z11) {
            return j8;
        }
        if (j8 != Long.MIN_VALUE) {
            return -j8;
        }
        m4281v(this, "Numeric value overflow", 0, null, 6, null);
        throw new C2272d();
    }

    /* JADX INFO: renamed from: n */
    public final String m4297n() {
        return this.f3918c != null ? m4271I() : mo4295i();
    }

    /* JADX INFO: renamed from: o */
    protected final String m4298o(CharSequence charSequence, int i8, int i9) {
        AbstractC6232n.m31003e(charSequence, "source");
        char cCharAt = charSequence.charAt(i9);
        boolean z8 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                int iMo4287E = mo4287E(m4275b(i8, i9));
                if (iMo4287E == -1) {
                    m4281v(this, "Unexpected EOF", iMo4287E, null, 4, null);
                    throw new C2272d();
                }
                z8 = true;
                i8 = iMo4287E;
                i9 = i8;
            } else {
                i9++;
                if (i9 >= charSequence.length()) {
                    m4293d(i8, i9);
                    int iMo4287E2 = mo4287E(i9);
                    if (iMo4287E2 == -1) {
                        m4281v(this, "Unexpected EOF", iMo4287E2, null, 4, null);
                        throw new C2272d();
                    }
                    i8 = iMo4287E2;
                    i9 = i8;
                    z8 = true;
                } else {
                    continue;
                }
            }
            cCharAt = charSequence.charAt(i9);
        }
        String strM4289H = !z8 ? m4289H(i8, i9) : m4280r(i8, i9);
        this.f3916a = i9 + 1;
        return strM4289H;
    }

    /* JADX INFO: renamed from: p */
    public final String m4299p() {
        if (this.f3918c != null) {
            return m4271I();
        }
        int iMo4260G = mo4260G();
        if (iMo4260G >= mo4284A().length() || iMo4260G == -1) {
            m4281v(this, "EOF", iMo4260G, null, 4, null);
            throw new C2272d();
        }
        byte bM4306a = AbstractC0986b.m4306a(mo4284A().charAt(iMo4260G));
        if (bM4306a == 1) {
            return m4297n();
        }
        if (bM4306a != 0) {
            m4281v(this, "Expected beginning of the string, but got " + mo4284A().charAt(iMo4260G), 0, null, 6, null);
            throw new C2272d();
        }
        boolean z8 = false;
        while (AbstractC0986b.m4306a(mo4284A().charAt(iMo4260G)) == 0) {
            iMo4260G++;
            if (iMo4260G >= mo4284A().length()) {
                m4293d(this.f3916a, iMo4260G);
                int iMo4287E = mo4287E(iMo4260G);
                if (iMo4287E == -1) {
                    this.f3916a = iMo4260G;
                    return m4280r(0, 0);
                }
                iMo4260G = iMo4287E;
                z8 = true;
            }
        }
        String strM4289H = !z8 ? m4289H(this.f3916a, iMo4260G) : m4280r(this.f3916a, iMo4260G);
        this.f3916a = iMo4260G;
        return strM4289H;
    }

    /* JADX INFO: renamed from: q */
    public final String m4300q() {
        String strM4299p = m4299p();
        if (!AbstractC6232n.m30999a(strM4299p, "null") || !m4273N()) {
            return strM4299p;
        }
        m4281v(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new C2272d();
    }

    /* JADX INFO: renamed from: t */
    public final void m4302t() {
        if (mo4262j() == 10) {
            return;
        }
        m4281v(this, "Expected EOF after parsing, but had " + mo4284A().charAt(this.f3916a - 1) + " instead", 0, null, 6, null);
        throw new C2272d();
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) mo4284A()) + "', currentPosition=" + this.f3916a + ')';
    }

    /* JADX INFO: renamed from: u */
    public final Void m4303u(String str, int i8, String str2) {
        String str3;
        AbstractC6232n.m31003e(str, "message");
        AbstractC6232n.m31003e(str2, "hint");
        if (str2.length() == 0) {
            str3 = "";
        } else {
            str3 = '\n' + str2;
        }
        throw AbstractC1001q.m4351d(i8, str + " at path: " + this.f3917b.m4368a() + str3, mo4284A());
    }

    /* JADX INFO: renamed from: w */
    public final Void m4304w(byte b9, boolean z8) {
        String strM4308c = AbstractC0986b.m4308c(b9);
        int i8 = z8 ? this.f3916a - 1 : this.f3916a;
        m4281v(this, "Expected " + strM4308c + ", but had '" + ((this.f3916a == mo4284A().length() || i8 < 0) ? "EOF" : String.valueOf(mo4284A().charAt(i8))) + "' instead", i8, null, 4, null);
        throw new C2272d();
    }

    /* JADX INFO: renamed from: y */
    public final void m4305y(String str) {
        AbstractC6232n.m31003e(str, "key");
        m4303u("Encountered an unknown key '" + str + '\'', AbstractC6817n.m32546l0(m4289H(0, this.f3916a), str, 0, false, 6, null), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new C2272d();
    }

    /* JADX INFO: renamed from: s */
    public void m4301s() {
    }
}
