package p132O5;

import com.google.gson.C5652d;
import com.google.gson.EnumC5682q;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: O5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1805c implements Closeable, Flushable {

    /* JADX INFO: renamed from: A */
    private static final String[] f7956A;

    /* JADX INFO: renamed from: y */
    private static final Pattern f7957y = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: z */
    private static final String[] f7958z = new String[128];

    /* JADX INFO: renamed from: n */
    private final Writer f7959n;

    /* JADX INFO: renamed from: o */
    private int[] f7960o = new int[32];

    /* JADX INFO: renamed from: p */
    private int f7961p = 0;

    /* JADX INFO: renamed from: q */
    private C5652d f7962q;

    /* JADX INFO: renamed from: r */
    private String f7963r;

    /* JADX INFO: renamed from: s */
    private String f7964s;

    /* JADX INFO: renamed from: t */
    private boolean f7965t;

    /* JADX INFO: renamed from: u */
    private EnumC5682q f7966u;

    /* JADX INFO: renamed from: v */
    private boolean f7967v;

    /* JADX INFO: renamed from: w */
    private String f7968w;

    /* JADX INFO: renamed from: x */
    private boolean f7969x;

    static {
        for (int i8 = 0; i8 <= 31; i8++) {
            f7958z[i8] = String.format("\\u%04x", Integer.valueOf(i8));
        }
        String[] strArr = f7958z;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f7956A = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C1805c(Writer writer) {
        m8636d0(6);
        this.f7966u = EnumC5682q.LEGACY_STRICT;
        this.f7969x = true;
        Objects.requireNonNull(writer, "out == null");
        this.f7959n = writer;
        m8651n0(C5652d.f24513d);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX INFO: renamed from: A0 */
    private void m8628A0(String str) throws IOException {
        String str2;
        String[] strArr = this.f7967v ? f7956A : f7958z;
        this.f7959n.write(34);
        int length = str.length();
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i8 < i9) {
                        this.f7959n.write(str, i8, i9 - i8);
                    }
                    this.f7959n.write(str2);
                    i8 = i9 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i8 < i9) {
                    this.f7959n.write(str, i8, i9 - i8);
                }
                this.f7959n.write(str2);
                i8 = i9 + 1;
            }
        }
        if (i8 < length) {
            this.f7959n.write(str, i8, length - i8);
        }
        this.f7959n.write(34);
    }

    /* JADX INFO: renamed from: O */
    private static boolean m8629O(Class cls) {
        return cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class;
    }

    /* JADX INFO: renamed from: S0 */
    private void m8630S0() throws IOException {
        if (this.f7968w != null) {
            m8633a();
            m8628A0(this.f7968w);
            this.f7968w = null;
        }
    }

    /* JADX INFO: renamed from: X */
    private void m8631X() throws IOException {
        if (this.f7965t) {
            return;
        }
        this.f7959n.write(this.f7962q.m28140b());
        int i8 = this.f7961p;
        for (int i9 = 1; i9 < i8; i9++) {
            this.f7959n.write(this.f7962q.m28139a());
        }
    }

    /* JADX INFO: renamed from: Z */
    private C1805c m8632Z(int i8, char c9) throws IOException {
        m8634b();
        m8636d0(i8);
        this.f7959n.write(c9);
        return this;
    }

    /* JADX INFO: renamed from: a */
    private void m8633a() throws IOException {
        int iM8635c0 = m8635c0();
        if (iM8635c0 == 5) {
            this.f7959n.write(this.f7964s);
        } else if (iM8635c0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m8631X();
        m8637k0(4);
    }

    /* JADX INFO: renamed from: b */
    private void m8634b() throws IOException {
        int iM8635c0 = m8635c0();
        if (iM8635c0 == 1) {
            m8637k0(2);
            m8631X();
            return;
        }
        if (iM8635c0 == 2) {
            this.f7959n.append((CharSequence) this.f7964s);
            m8631X();
        } else {
            if (iM8635c0 == 4) {
                this.f7959n.append((CharSequence) this.f7963r);
                m8637k0(5);
                return;
            }
            if (iM8635c0 != 6) {
                if (iM8635c0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.f7966u != EnumC5682q.LENIENT) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m8637k0(7);
        }
    }

    /* JADX INFO: renamed from: c0 */
    private int m8635c0() {
        int i8 = this.f7961p;
        if (i8 != 0) {
            return this.f7960o[i8 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: d0 */
    private void m8636d0(int i8) {
        int i9 = this.f7961p;
        int[] iArr = this.f7960o;
        if (i9 == iArr.length) {
            this.f7960o = Arrays.copyOf(iArr, i9 * 2);
        }
        int[] iArr2 = this.f7960o;
        int i10 = this.f7961p;
        this.f7961p = i10 + 1;
        iArr2[i10] = i8;
    }

    /* JADX INFO: renamed from: k0 */
    private void m8637k0(int i8) {
        this.f7960o[this.f7961p - 1] = i8;
    }

    /* JADX INFO: renamed from: m */
    private C1805c m8638m(int i8, int i9, char c9) throws IOException {
        int iM8635c0 = m8635c0();
        if (iM8635c0 != i9 && iM8635c0 != i8) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f7968w != null) {
            throw new IllegalStateException("Dangling name: " + this.f7968w);
        }
        this.f7961p--;
        if (iM8635c0 == i9) {
            m8631X();
        }
        this.f7959n.write(c9);
        return this;
    }

    /* JADX INFO: renamed from: D0 */
    public C1805c mo8639D0(double d9) throws IOException {
        m8630S0();
        if (this.f7966u == EnumC5682q.LENIENT || !(Double.isNaN(d9) || Double.isInfinite(d9))) {
            m8634b();
            this.f7959n.append((CharSequence) Double.toString(d9));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d9);
    }

    /* JADX INFO: renamed from: F0 */
    public C1805c mo8640F0(long j8) throws IOException {
        m8630S0();
        m8634b();
        this.f7959n.write(Long.toString(j8));
        return this;
    }

    /* JADX INFO: renamed from: H0 */
    public C1805c mo8641H0(Boolean bool) throws IOException {
        if (bool == null) {
            return mo8647Y();
        }
        m8630S0();
        m8634b();
        this.f7959n.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: J */
    public boolean m8642J() {
        return this.f7966u == EnumC5682q.LENIENT;
    }

    /* JADX INFO: renamed from: L0 */
    public C1805c mo8643L0(Number number) throws IOException {
        if (number == null) {
            return mo8647Y();
        }
        m8630S0();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!m8629O(cls) && !f7957y.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (this.f7966u != EnumC5682q.LENIENT) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + string);
        }
        m8634b();
        this.f7959n.append((CharSequence) string);
        return this;
    }

    /* JADX INFO: renamed from: M0 */
    public C1805c mo8644M0(String str) throws IOException {
        if (str == null) {
            return mo8647Y();
        }
        m8630S0();
        m8634b();
        m8628A0(str);
        return this;
    }

    /* JADX INFO: renamed from: P0 */
    public C1805c mo8645P0(boolean z8) throws IOException {
        m8630S0();
        m8634b();
        this.f7959n.write(z8 ? "true" : "false");
        return this;
    }

    /* JADX INFO: renamed from: V */
    public C1805c mo8646V(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f7968w != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iM8635c0 = m8635c0();
        if (iM8635c0 != 3 && iM8635c0 != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f7968w = str;
        return this;
    }

    /* JADX INFO: renamed from: Y */
    public C1805c mo8647Y() throws IOException {
        if (this.f7968w != null) {
            if (!this.f7969x) {
                this.f7968w = null;
                return this;
            }
            m8630S0();
        }
        m8634b();
        this.f7959n.write("null");
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C1805c mo8648c() throws IOException {
        m8630S0();
        return m8632Z(1, '[');
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f7959n.close();
        int i8 = this.f7961p;
        if (i8 > 1 || (i8 == 1 && this.f7960o[i8 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f7961p = 0;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f7961p == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f7959n.flush();
    }

    /* JADX INFO: renamed from: k */
    public C1805c mo8649k() throws IOException {
        m8630S0();
        return m8632Z(3, '{');
    }

    /* JADX INFO: renamed from: n */
    public C1805c mo8650n() {
        return m8638m(1, 2, ']');
    }

    /* JADX INFO: renamed from: n0 */
    public final void m8651n0(C5652d c5652d) {
        Objects.requireNonNull(c5652d);
        this.f7962q = c5652d;
        this.f7964s = ",";
        if (c5652d.m28141c()) {
            this.f7963r = ": ";
            if (this.f7962q.m28140b().isEmpty()) {
                this.f7964s = ", ";
            }
        } else {
            this.f7963r = ":";
        }
        this.f7965t = this.f7962q.m28140b().isEmpty() && this.f7962q.m28139a().isEmpty();
    }

    /* JADX INFO: renamed from: r */
    public C1805c mo8652r() {
        return m8638m(3, 5, '}');
    }

    /* JADX INFO: renamed from: v */
    public final boolean m8653v() {
        return this.f7969x;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m8654y0(EnumC5682q enumC5682q) {
        Objects.requireNonNull(enumC5682q);
        this.f7966u = enumC5682q;
    }
}
