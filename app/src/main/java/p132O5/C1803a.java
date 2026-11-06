package p132O5;

import com.google.gson.EnumC5682q;
import com.google.gson.internal.bind.C5662e;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import org.joda.time.DateTimeConstants;
import p105L5.AbstractC1555f;
import p105L5.AbstractC1564o;

/* JADX INFO: renamed from: O5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1803a implements Closeable {

    /* JADX INFO: renamed from: A */
    private String[] f7930A;

    /* JADX INFO: renamed from: B */
    private int[] f7931B;

    /* JADX INFO: renamed from: n */
    private final Reader f7932n;

    /* JADX INFO: renamed from: v */
    private long f7940v;

    /* JADX INFO: renamed from: w */
    private int f7941w;

    /* JADX INFO: renamed from: x */
    private String f7942x;

    /* JADX INFO: renamed from: y */
    private int[] f7943y;

    /* JADX INFO: renamed from: o */
    private EnumC5682q f7933o = EnumC5682q.LEGACY_STRICT;

    /* JADX INFO: renamed from: p */
    private final char[] f7934p = new char[1024];

    /* JADX INFO: renamed from: q */
    private int f7935q = 0;

    /* JADX INFO: renamed from: r */
    private int f7936r = 0;

    /* JADX INFO: renamed from: s */
    private int f7937s = 0;

    /* JADX INFO: renamed from: t */
    private int f7938t = 0;

    /* JADX INFO: renamed from: u */
    int f7939u = 0;

    /* JADX INFO: renamed from: z */
    private int f7944z = 1;

    /* JADX INFO: renamed from: O5.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC1555f {
        a() {
        }

        @Override // p105L5.AbstractC1555f
        /* JADX INFO: renamed from: a */
        public void mo7341a(C1803a c1803a) throws IOException {
            if (c1803a instanceof C5662e) {
                ((C5662e) c1803a).m28208t1();
                return;
            }
            int iM8623n = c1803a.f7939u;
            if (iM8623n == 0) {
                iM8623n = c1803a.m8623n();
            }
            if (iM8623n == 13) {
                c1803a.f7939u = 9;
            } else if (iM8623n == 12) {
                c1803a.f7939u = 8;
            } else {
                if (iM8623n != 14) {
                    throw c1803a.m8606n1("a name");
                }
                c1803a.f7939u = 10;
            }
        }
    }

    static {
        AbstractC1555f.f6748a = new a();
    }

    public C1803a(Reader reader) {
        int[] iArr = new int[32];
        this.f7943y = iArr;
        iArr[0] = 6;
        this.f7930A = new String[32];
        this.f7931B = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f7932n = reader;
    }

    /* JADX INFO: renamed from: F0 */
    private int m8588F0(boolean z8) throws IOException {
        char[] cArr = this.f7934p;
        int i8 = this.f7935q;
        int i9 = this.f7936r;
        while (true) {
            if (i8 == i9) {
                this.f7935q = i8;
                if (!m8589J(1)) {
                    if (!z8) {
                        return -1;
                    }
                    throw new EOFException("End of input" + m8618d0());
                }
                i8 = this.f7935q;
                i9 = this.f7936r;
            }
            int i10 = i8 + 1;
            char c9 = cArr[i8];
            if (c9 == '\n') {
                this.f7937s++;
                this.f7938t = i10;
            } else if (c9 != ' ' && c9 != '\r' && c9 != '\t') {
                if (c9 == '/') {
                    this.f7935q = i10;
                    if (i10 == i9) {
                        this.f7935q = i8;
                        boolean zM8589J = m8589J(2);
                        this.f7935q++;
                        if (!zM8589J) {
                        }
                        return c9;
                    }
                    m8602k();
                    int i11 = this.f7935q;
                    char c10 = cArr[i11];
                    if (c10 == '*') {
                        this.f7935q = i11 + 1;
                        if (!m8600i1("*/")) {
                            throw m8605m1("Unterminated comment");
                        }
                        i8 = this.f7935q + 2;
                        i9 = this.f7936r;
                    } else {
                        if (c10 != '/') {
                            return c9;
                        }
                        this.f7935q = i11 + 1;
                        m8601j1();
                        i8 = this.f7935q;
                        i9 = this.f7936r;
                    }
                } else {
                    if (c9 != '#') {
                        this.f7935q = i10;
                        return c9;
                    }
                    this.f7935q = i10;
                    m8602k();
                    m8601j1();
                    i8 = this.f7935q;
                    i9 = this.f7936r;
                }
            }
            i8 = i10;
        }
    }

    /* JADX INFO: renamed from: J */
    private boolean m8589J(int i8) throws IOException {
        int i9;
        int i10;
        char[] cArr = this.f7934p;
        int i11 = this.f7938t;
        int i12 = this.f7935q;
        this.f7938t = i11 - i12;
        int i13 = this.f7936r;
        if (i13 != i12) {
            int i14 = i13 - i12;
            this.f7936r = i14;
            System.arraycopy(cArr, i12, cArr, 0, i14);
        } else {
            this.f7936r = 0;
        }
        this.f7935q = 0;
        do {
            Reader reader = this.f7932n;
            int i15 = this.f7936r;
            int i16 = reader.read(cArr, i15, cArr.length - i15);
            if (i16 == -1) {
                return false;
            }
            i9 = this.f7936r + i16;
            this.f7936r = i9;
            if (this.f7937s == 0 && (i10 = this.f7938t) == 0 && i9 > 0 && cArr[0] == 65279) {
                this.f7935q++;
                this.f7938t = i10 + 1;
                i8++;
            }
        } while (i9 < i8);
        return true;
    }

    /* JADX INFO: renamed from: L0 */
    private String m8590L0(char c9) throws C1806d {
        int i8;
        char[] cArr = this.f7934p;
        StringBuilder sb = null;
        do {
            int i9 = this.f7935q;
            int i10 = this.f7936r;
            while (true) {
                int i11 = i10;
                i8 = i9;
                while (true) {
                    if (i9 < i11) {
                        int i12 = i9 + 1;
                        char c10 = cArr[i9];
                        if (this.f7933o == EnumC5682q.STRICT && c10 < ' ') {
                            throw m8605m1("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                        }
                        if (c10 == c9) {
                            this.f7935q = i12;
                            int i13 = (i12 - i8) - 1;
                            if (sb == null) {
                                return new String(cArr, i8, i13);
                            }
                            sb.append(cArr, i8, i13);
                            return sb.toString();
                        }
                        if (c10 == '\\') {
                            this.f7935q = i12;
                            int i14 = i12 - i8;
                            int i15 = i14 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i14 * 2, 16));
                            }
                            sb.append(cArr, i8, i15);
                            sb.append(m8598f1());
                            i9 = this.f7935q;
                            i10 = this.f7936r;
                        } else {
                            if (c10 == '\n') {
                                this.f7937s++;
                                this.f7938t = i12;
                            }
                            i9 = i12;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i9 - i8) * 2, 16));
            }
            sb.append(cArr, i8, i9 - i8);
            this.f7935q = i9;
        } while (m8589J(1));
        throw m8605m1("Unterminated string");
    }

    /* JADX INFO: renamed from: O */
    private String m8591O(boolean z8) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i8 = 0;
        while (true) {
            int i9 = this.f7944z;
            if (i8 >= i9) {
                return sb.toString();
            }
            int i10 = this.f7943y[i8];
            switch (i10) {
                case 1:
                case 2:
                    int i11 = this.f7931B[i8];
                    if (z8 && i11 > 0 && i8 == i9 - 1) {
                        i11--;
                    }
                    sb.append('[');
                    sb.append(i11);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.f7930A[i8];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError("Unknown scope value: " + i10);
            }
            i8++;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: P0 */
    private String m8592P0() throws C1806d {
        String string;
        StringBuilder sb = null;
        int i8 = 0;
        while (true) {
            int i9 = 0;
            while (true) {
                int i10 = this.f7935q;
                if (i10 + i9 < this.f7936r) {
                    char c9 = this.f7934p[i10 + i9];
                    if (c9 != '\t' && c9 != '\n' && c9 != '\f' && c9 != '\r' && c9 != ' ') {
                        if (c9 != '#') {
                            if (c9 != ',') {
                                if (c9 != '/' && c9 != '=') {
                                    if (c9 != '{' && c9 != '}' && c9 != ':') {
                                        if (c9 != ';') {
                                            switch (c9) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i9++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m8602k();
                    }
                    i8 = i9;
                } else if (i9 >= this.f7934p.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i9, 16));
                    }
                    sb.append(this.f7934p, this.f7935q, i9);
                    this.f7935q += i9;
                    if (!m8589J(1)) {
                    }
                } else if (!m8589J(i9 + 1)) {
                    i8 = i9;
                }
                if (sb == null) {
                    string = new String(this.f7934p, this.f7935q, i8);
                } else {
                    sb.append(this.f7934p, this.f7935q, i8);
                    string = sb.toString();
                }
                this.f7935q += i8;
                return string;
            }
        }
    }

    /* JADX INFO: renamed from: W0 */
    private int m8593W0() {
        String str;
        String str2;
        int i8;
        char c9 = this.f7934p[this.f7935q];
        if (c9 == 't' || c9 == 'T') {
            str = "true";
            str2 = "TRUE";
            i8 = 5;
        } else if (c9 == 'f' || c9 == 'F') {
            str = "false";
            str2 = "FALSE";
            i8 = 6;
        } else {
            if (c9 != 'n' && c9 != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i8 = 7;
        }
        boolean z8 = this.f7933o != EnumC5682q.STRICT;
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            if (this.f7935q + i9 >= this.f7936r && !m8589J(i9 + 1)) {
                return 0;
            }
            char c10 = this.f7934p[this.f7935q + i9];
            if (c10 != str.charAt(i9) && (!z8 || c10 != str2.charAt(i9))) {
                return 0;
            }
        }
        if ((this.f7935q + length < this.f7936r || m8589J(length + 1)) && m8595c0(this.f7934p[this.f7935q + length])) {
            return 0;
        }
        this.f7935q += length;
        this.f7939u = i8;
        return i8;
    }

    /* JADX INFO: renamed from: c0 */
    private boolean m8595c0(char c9) throws C1806d {
        if (c9 == '\t' || c9 == '\n' || c9 == '\f' || c9 == '\r' || c9 == ' ') {
            return false;
        }
        if (c9 != '#') {
            if (c9 == ',') {
                return false;
            }
            if (c9 != '/' && c9 != '=') {
                if (c9 == '{' || c9 == '}' || c9 == ':') {
                    return false;
                }
                if (c9 != ';') {
                    switch (c9) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m8602k();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:85:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00da  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e1  */
    /* JADX INFO: renamed from: d1 */
    private int m8596d1() {
        char c9;
        int i8;
        char[] cArr = this.f7934p;
        int i9 = this.f7935q;
        int i10 = this.f7936r;
        int i11 = 0;
        int i12 = 0;
        char c10 = 0;
        boolean z8 = false;
        int i13 = 1;
        long j8 = 0;
        while (true) {
            char c11 = 2;
            if (i9 + i12 != i10) {
                c9 = cArr[i9 + i12];
                i8 = i11;
                if (c9 != '+') {
                    if (c9 != 'E' || c9 == 'e') {
                        if (c10 == 2 && c10 != 4) {
                            return i8;
                        }
                        c10 = 5;
                    } else if (c9 == '-') {
                        c11 = 6;
                        if (c10 == 0) {
                            c10 = 1;
                            z8 = true;
                        } else if (c10 != 5) {
                            return i8;
                        }
                    } else if (c9 != '.') {
                        if (c9 < '0' || c9 > '9') {
                            if (!m8595c0(c9)) {
                                break;
                            }
                            return i8;
                        }
                        if (c10 == 1 || c10 == 0) {
                            j8 = -(c9 - '0');
                        } else if (c10 == 2) {
                            if (j8 == 0) {
                                return i8;
                            }
                            long j9 = (10 * j8) - ((long) (c9 - '0'));
                            i13 &= (j8 > -922337203685477580L || (j8 == -922337203685477580L && j9 < j8)) ? 1 : i8;
                            j8 = j9;
                        } else if (c10 == 3) {
                            c10 = 4;
                        } else if (c10 == 5 || c10 == 6) {
                            c10 = 7;
                        }
                    } else {
                        if (c10 != 2) {
                            return i8;
                        }
                        c10 = 3;
                    }
                    i12++;
                    i11 = i8;
                } else {
                    c11 = 6;
                    if (c10 != 5) {
                        return i8;
                    }
                }
                c10 = c11;
                i12++;
                i11 = i8;
            } else {
                if (i12 == cArr.length) {
                    return i11;
                }
                if (!m8589J(i12 + 1)) {
                    i8 = i11;
                    break;
                }
                i9 = this.f7935q;
                i10 = this.f7936r;
                c9 = cArr[i9 + i12];
                i8 = i11;
                if (c9 != '+') {
                    if (c9 != 'E') {
                        if (c10 == 2) {
                        }
                        c10 = 5;
                    } else {
                        if (c10 == 2) {
                        }
                        c10 = 5;
                    }
                    i12++;
                    i11 = i8;
                } else {
                    c11 = 6;
                    if (c10 != 5) {
                        return i8;
                    }
                }
                c10 = c11;
                i12++;
                i11 = i8;
            }
        }
        if (c10 == 2 && i13 != 0 && ((j8 != Long.MIN_VALUE || z8) && (j8 != 0 || !z8))) {
            if (!z8) {
                j8 = -j8;
            }
            this.f7940v = j8;
            this.f7935q += i12;
            this.f7939u = 15;
            return 15;
        }
        if (c10 != 2 && c10 != 4 && c10 != 7) {
            return i8;
        }
        this.f7941w = i12;
        this.f7939u = 16;
        return 16;
    }

    /* JADX INFO: renamed from: e1 */
    private void m8597e1(int i8) {
        int i9 = this.f7944z;
        int[] iArr = this.f7943y;
        if (i9 == iArr.length) {
            int i10 = i9 * 2;
            this.f7943y = Arrays.copyOf(iArr, i10);
            this.f7931B = Arrays.copyOf(this.f7931B, i10);
            this.f7930A = (String[]) Arrays.copyOf(this.f7930A, i10);
        }
        int[] iArr2 = this.f7943y;
        int i11 = this.f7944z;
        this.f7944z = i11 + 1;
        iArr2[i11] = i8;
    }

    /* JADX INFO: renamed from: f1 */
    private char m8598f1() throws C1806d {
        int i8;
        if (this.f7935q == this.f7936r && !m8589J(1)) {
            throw m8605m1("Unterminated escape sequence");
        }
        char[] cArr = this.f7934p;
        int i9 = this.f7935q;
        int i10 = i9 + 1;
        this.f7935q = i10;
        char c9 = cArr[i9];
        if (c9 != '\n') {
            if (c9 != '\"') {
                if (c9 != '\'') {
                    if (c9 != '/' && c9 != '\\') {
                        if (c9 == 'b') {
                            return '\b';
                        }
                        if (c9 == 'f') {
                            return '\f';
                        }
                        if (c9 == 'n') {
                            return '\n';
                        }
                        if (c9 == 'r') {
                            return '\r';
                        }
                        if (c9 == 't') {
                            return '\t';
                        }
                        if (c9 != 'u') {
                            throw m8605m1("Invalid escape sequence");
                        }
                        if (i9 + 5 > this.f7936r && !m8589J(4)) {
                            throw m8605m1("Unterminated escape sequence");
                        }
                        int i11 = this.f7935q;
                        int i12 = i11 + 4;
                        int i13 = 0;
                        while (i11 < i12) {
                            char c10 = this.f7934p[i11];
                            int i14 = i13 << 4;
                            if (c10 >= '0' && c10 <= '9') {
                                i8 = c10 - '0';
                            } else if (c10 >= 'a' && c10 <= 'f') {
                                i8 = c10 - 'W';
                            } else {
                                if (c10 < 'A' || c10 > 'F') {
                                    throw m8605m1("Malformed Unicode escape \\u" + new String(this.f7934p, this.f7935q, 4));
                                }
                                i8 = c10 - '7';
                            }
                            i13 = i14 + i8;
                            i11++;
                        }
                        this.f7935q += 4;
                        return (char) i13;
                    }
                }
            }
            return c9;
        }
        if (this.f7933o == EnumC5682q.STRICT) {
            throw m8605m1("Cannot escape a newline character in strict mode");
        }
        this.f7937s++;
        this.f7938t = i10;
        if (this.f7933o == EnumC5682q.STRICT) {
            throw m8605m1("Invalid escaped character \"'\" in strict mode");
        }
        return c9;
    }

    /* JADX INFO: renamed from: h1 */
    private void m8599h1(char c9) throws C1806d {
        char[] cArr = this.f7934p;
        do {
            int i8 = this.f7935q;
            int i9 = this.f7936r;
            while (i8 < i9) {
                int i10 = i8 + 1;
                char c10 = cArr[i8];
                if (c10 == c9) {
                    this.f7935q = i10;
                    return;
                }
                if (c10 == '\\') {
                    this.f7935q = i10;
                    m8598f1();
                    i8 = this.f7935q;
                    i9 = this.f7936r;
                } else {
                    if (c10 == '\n') {
                        this.f7937s++;
                        this.f7938t = i10;
                    }
                    i8 = i10;
                }
            }
            this.f7935q = i8;
        } while (m8589J(1));
        throw m8605m1("Unterminated string");
    }

    /* JADX INFO: renamed from: i1 */
    private boolean m8600i1(String str) {
        int length = str.length();
        while (true) {
            if (this.f7935q + length > this.f7936r && !m8589J(length)) {
                return false;
            }
            char[] cArr = this.f7934p;
            int i8 = this.f7935q;
            if (cArr[i8] != '\n') {
                for (int i9 = 0; i9 < length; i9++) {
                    if (this.f7934p[this.f7935q + i9] == str.charAt(i9)) {
                    }
                }
                return true;
            }
            this.f7937s++;
            this.f7938t = i8 + 1;
            this.f7935q++;
        }
    }

    /* JADX INFO: renamed from: j1 */
    private void m8601j1() {
        char c9;
        do {
            if (this.f7935q >= this.f7936r && !m8589J(1)) {
                return;
            }
            char[] cArr = this.f7934p;
            int i8 = this.f7935q;
            int i9 = i8 + 1;
            this.f7935q = i9;
            c9 = cArr[i8];
            if (c9 == '\n') {
                this.f7937s++;
                this.f7938t = i9;
                return;
            }
        } while (c9 != '\r');
    }

    /* JADX INFO: renamed from: k */
    private void m8602k() throws C1806d {
        if (this.f7933o != EnumC5682q.LENIENT) {
            throw m8605m1("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: k1 */
    private void m8603k1() throws C1806d {
        do {
            int i8 = 0;
            while (true) {
                int i9 = this.f7935q;
                if (i9 + i8 < this.f7936r) {
                    char c9 = this.f7934p[i9 + i8];
                    if (c9 != '\t' && c9 != '\n' && c9 != '\f' && c9 != '\r' && c9 != ' ') {
                        if (c9 != '#') {
                            if (c9 != ',') {
                                if (c9 != '/' && c9 != '=') {
                                    if (c9 != '{' && c9 != '}' && c9 != ':') {
                                        if (c9 != ';') {
                                            switch (c9) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i8++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        m8602k();
                    }
                    this.f7935q += i8;
                    return;
                }
                this.f7935q = i9 + i8;
            }
        } while (m8589J(1));
    }

    /* JADX INFO: renamed from: m */
    private void m8604m() throws IOException {
        m8588F0(true);
        int i8 = this.f7935q;
        this.f7935q = i8 - 1;
        if (i8 + 4 <= this.f7936r || m8589J(5)) {
            int i9 = this.f7935q;
            char[] cArr = this.f7934p;
            if (cArr[i9] == ')' && cArr[i9 + 1] == ']' && cArr[i9 + 2] == '}' && cArr[i9 + 3] == '\'' && cArr[i9 + 4] == '\n') {
                this.f7935q = i9 + 5;
            }
        }
    }

    /* JADX INFO: renamed from: m1 */
    private C1806d m8605m1(String str) throws C1806d {
        throw new C1806d(str + m8618d0() + "\nSee " + AbstractC1564o.m7371a("malformed-json"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n1 */
    public IllegalStateException m8606n1(String str) {
        return new IllegalStateException("Expected " + str + " but was " + mo8611S0() + m8618d0() + "\nSee " + AbstractC1564o.m7371a(mo8611S0() == EnumC1804b.NULL ? "adapter-not-null-safe" : "unexpected-json-structure"));
    }

    /* JADX INFO: renamed from: A0 */
    public long mo8607A0() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n == 15) {
            this.f7939u = 0;
            int[] iArr = this.f7931B;
            int i8 = this.f7944z - 1;
            iArr[i8] = iArr[i8] + 1;
            return this.f7940v;
        }
        if (iM8623n == 16) {
            this.f7942x = new String(this.f7934p, this.f7935q, this.f7941w);
            this.f7935q += this.f7941w;
        } else {
            if (iM8623n != 8 && iM8623n != 9 && iM8623n != 10) {
                throw m8606n1("a long");
            }
            if (iM8623n == 10) {
                this.f7942x = m8592P0();
            } else {
                this.f7942x = m8590L0(iM8623n == 8 ? '\'' : '\"');
            }
            try {
                long j8 = Long.parseLong(this.f7942x);
                this.f7939u = 0;
                int[] iArr2 = this.f7931B;
                int i9 = this.f7944z - 1;
                iArr2[i9] = iArr2[i9] + 1;
                return j8;
            } catch (NumberFormatException unused) {
            }
        }
        this.f7939u = 11;
        double d9 = Double.parseDouble(this.f7942x);
        long j9 = (long) d9;
        if (j9 != d9) {
            throw new NumberFormatException("Expected a long but was " + this.f7942x + m8618d0());
        }
        this.f7942x = null;
        this.f7939u = 0;
        int[] iArr3 = this.f7931B;
        int i10 = this.f7944z - 1;
        iArr3[i10] = iArr3[i10] + 1;
        return j9;
    }

    /* JADX INFO: renamed from: D0 */
    public String mo8608D0() throws IOException {
        String strM8590L0;
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n == 14) {
            strM8590L0 = m8592P0();
        } else if (iM8623n == 12) {
            strM8590L0 = m8590L0('\'');
        } else {
            if (iM8623n != 13) {
                throw m8606n1("a name");
            }
            strM8590L0 = m8590L0('\"');
        }
        this.f7939u = 0;
        this.f7930A[this.f7944z - 1] = strM8590L0;
        return strM8590L0;
    }

    /* JADX INFO: renamed from: H0 */
    public void mo8609H0() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n != 7) {
            throw m8606n1("null");
        }
        this.f7939u = 0;
        int[] iArr = this.f7931B;
        int i8 = this.f7944z - 1;
        iArr[i8] = iArr[i8] + 1;
    }

    /* JADX INFO: renamed from: M0 */
    public String mo8610M0() throws IOException {
        String str;
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n == 10) {
            str = m8592P0();
        } else if (iM8623n == 8) {
            str = m8590L0('\'');
        } else if (iM8623n == 9) {
            str = m8590L0('\"');
        } else if (iM8623n == 11) {
            str = this.f7942x;
            this.f7942x = null;
        } else if (iM8623n == 15) {
            str = Long.toString(this.f7940v);
        } else {
            if (iM8623n != 16) {
                throw m8606n1("a string");
            }
            str = new String(this.f7934p, this.f7935q, this.f7941w);
            this.f7935q += this.f7941w;
        }
        this.f7939u = 0;
        int[] iArr = this.f7931B;
        int i8 = this.f7944z - 1;
        iArr[i8] = iArr[i8] + 1;
        return str;
    }

    /* JADX INFO: renamed from: S0 */
    public EnumC1804b mo8611S0() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        switch (iM8623n) {
            case 1:
                return EnumC1804b.BEGIN_OBJECT;
            case 2:
                return EnumC1804b.END_OBJECT;
            case 3:
                return EnumC1804b.BEGIN_ARRAY;
            case 4:
                return EnumC1804b.END_ARRAY;
            case 5:
            case 6:
                return EnumC1804b.BOOLEAN;
            case 7:
                return EnumC1804b.NULL;
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
            case DateTimeConstants.OCTOBER /* 10 */:
            case DateTimeConstants.NOVEMBER /* 11 */:
                return EnumC1804b.STRING;
            case DateTimeConstants.DECEMBER /* 12 */:
            case 13:
            case 14:
                return EnumC1804b.NAME;
            case 15:
            case 16:
                return EnumC1804b.NUMBER;
            case 17:
                return EnumC1804b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: V */
    public String mo8612V() {
        return m8591O(true);
    }

    /* JADX INFO: renamed from: X */
    public final EnumC5682q m8613X() {
        return this.f7933o;
    }

    /* JADX INFO: renamed from: Y */
    public boolean mo8614Y() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        return (iM8623n == 2 || iM8623n == 4 || iM8623n == 17) ? false : true;
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m8615Z() {
        return this.f7933o == EnumC5682q.LENIENT;
    }

    /* JADX INFO: renamed from: b */
    public void mo8616b() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n != 3) {
            throw m8606n1("BEGIN_ARRAY");
        }
        m8597e1(1);
        this.f7931B[this.f7944z - 1] = 0;
        this.f7939u = 0;
    }

    /* JADX INFO: renamed from: c */
    public void mo8617c() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n != 1) {
            throw m8606n1("BEGIN_OBJECT");
        }
        m8597e1(3);
        this.f7939u = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f7939u = 0;
        this.f7943y[0] = 8;
        this.f7944z = 1;
        this.f7932n.close();
    }

    /* JADX INFO: renamed from: d0 */
    String m8618d0() {
        return " at line " + (this.f7937s + 1) + " column " + ((this.f7935q - this.f7938t) + 1) + " path " + mo8620i();
    }

    /* JADX INFO: renamed from: g1 */
    public final void m8619g1(EnumC5682q enumC5682q) {
        Objects.requireNonNull(enumC5682q);
        this.f7933o = enumC5682q;
    }

    /* JADX INFO: renamed from: i */
    public String mo8620i() {
        return m8591O(false);
    }

    /* JADX INFO: renamed from: k0 */
    public boolean mo8621k0() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n == 5) {
            this.f7939u = 0;
            int[] iArr = this.f7931B;
            int i8 = this.f7944z - 1;
            iArr[i8] = iArr[i8] + 1;
            return true;
        }
        if (iM8623n != 6) {
            throw m8606n1("a boolean");
        }
        this.f7939u = 0;
        int[] iArr2 = this.f7931B;
        int i9 = this.f7944z - 1;
        iArr2[i9] = iArr2[i9] + 1;
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: l1 */
    public void mo8622l1() throws IOException {
        int i8 = 0;
        do {
            int iM8623n = this.f7939u;
            if (iM8623n == 0) {
                iM8623n = m8623n();
            }
            switch (iM8623n) {
                case 1:
                    m8597e1(3);
                    i8++;
                    this.f7939u = 0;
                    break;
                case 2:
                    if (i8 == 0) {
                        this.f7930A[this.f7944z - 1] = null;
                    }
                    this.f7944z--;
                    i8--;
                    this.f7939u = 0;
                    break;
                case 3:
                    m8597e1(1);
                    i8++;
                    this.f7939u = 0;
                    break;
                case 4:
                    this.f7944z--;
                    i8--;
                    this.f7939u = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case DateTimeConstants.NOVEMBER /* 11 */:
                case 15:
                default:
                    this.f7939u = 0;
                    break;
                case 8:
                    m8599h1('\'');
                    this.f7939u = 0;
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    m8599h1('\"');
                    this.f7939u = 0;
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    m8603k1();
                    this.f7939u = 0;
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    m8599h1('\'');
                    if (i8 == 0) {
                        this.f7930A[this.f7944z - 1] = "<skipped>";
                    }
                    this.f7939u = 0;
                    break;
                case 13:
                    m8599h1('\"');
                    if (i8 == 0) {
                        this.f7930A[this.f7944z - 1] = "<skipped>";
                    }
                    this.f7939u = 0;
                    break;
                case 14:
                    m8603k1();
                    if (i8 == 0) {
                        this.f7930A[this.f7944z - 1] = "<skipped>";
                    }
                    this.f7939u = 0;
                    break;
                case 16:
                    this.f7935q += this.f7941w;
                    this.f7939u = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i8 > 0);
        int[] iArr = this.f7931B;
        int i9 = this.f7944z - 1;
        iArr[i9] = iArr[i9] + 1;
    }

    /* JADX INFO: renamed from: n */
    int m8623n() throws IOException {
        int iM8588F0;
        int[] iArr = this.f7943y;
        int i8 = this.f7944z;
        int i9 = iArr[i8 - 1];
        if (i9 == 1) {
            iArr[i8 - 1] = 2;
        } else if (i9 == 2) {
            int iM8588F1 = m8588F0(true);
            if (iM8588F1 != 44) {
                if (iM8588F1 != 59) {
                    if (iM8588F1 != 93) {
                        throw m8605m1("Unterminated array");
                    }
                    this.f7939u = 4;
                    return 4;
                }
                m8602k();
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8 - 1] = 4;
                if (i9 == 5 && (iM8588F0 = m8588F0(true)) != 44) {
                    if (iM8588F0 != 59) {
                        if (iM8588F0 != 125) {
                            throw m8605m1("Unterminated object");
                        }
                        this.f7939u = 2;
                        return 2;
                    }
                    m8602k();
                }
                int iM8588F2 = m8588F0(true);
                if (iM8588F2 == 34) {
                    this.f7939u = 13;
                    return 13;
                }
                if (iM8588F2 == 39) {
                    m8602k();
                    this.f7939u = 12;
                    return 12;
                }
                if (iM8588F2 == 125) {
                    if (i9 == 5) {
                        throw m8605m1("Expected name");
                    }
                    this.f7939u = 2;
                    return 2;
                }
                m8602k();
                this.f7935q--;
                if (!m8595c0((char) iM8588F2)) {
                    throw m8605m1("Expected name");
                }
                this.f7939u = 14;
                return 14;
            }
            if (i9 == 4) {
                iArr[i8 - 1] = 5;
                int iM8588F3 = m8588F0(true);
                if (iM8588F3 != 58) {
                    if (iM8588F3 != 61) {
                        throw m8605m1("Expected ':'");
                    }
                    m8602k();
                    if (this.f7935q < this.f7936r || m8589J(1)) {
                        char[] cArr = this.f7934p;
                        int i10 = this.f7935q;
                        if (cArr[i10] == '>') {
                            this.f7935q = i10 + 1;
                        }
                    }
                }
            } else if (i9 == 6) {
                if (this.f7933o == EnumC5682q.LENIENT) {
                    m8604m();
                }
                this.f7943y[this.f7944z - 1] = 7;
            } else if (i9 == 7) {
                if (m8588F0(false) == -1) {
                    this.f7939u = 17;
                    return 17;
                }
                m8602k();
                this.f7935q--;
            } else if (i9 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM8588F4 = m8588F0(true);
        if (iM8588F4 == 34) {
            this.f7939u = 9;
            return 9;
        }
        if (iM8588F4 == 39) {
            m8602k();
            this.f7939u = 8;
            return 8;
        }
        if (iM8588F4 != 44 && iM8588F4 != 59) {
            if (iM8588F4 == 91) {
                this.f7939u = 3;
                return 3;
            }
            if (iM8588F4 != 93) {
                if (iM8588F4 == 123) {
                    this.f7939u = 1;
                    return 1;
                }
                this.f7935q--;
                int iM8593W0 = m8593W0();
                if (iM8593W0 != 0) {
                    return iM8593W0;
                }
                int iM8596d1 = m8596d1();
                if (iM8596d1 != 0) {
                    return iM8596d1;
                }
                if (!m8595c0(this.f7934p[this.f7935q])) {
                    throw m8605m1("Expected value");
                }
                m8602k();
                this.f7939u = 10;
                return 10;
            }
            if (i9 == 1) {
                this.f7939u = 4;
                return 4;
            }
        }
        if (i9 != 1 && i9 != 2) {
            throw m8605m1("Unexpected value");
        }
        m8602k();
        this.f7935q--;
        this.f7939u = 7;
        return 7;
    }

    /* JADX INFO: renamed from: n0 */
    public double mo8624n0() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n == 15) {
            this.f7939u = 0;
            int[] iArr = this.f7931B;
            int i8 = this.f7944z - 1;
            iArr[i8] = iArr[i8] + 1;
            return this.f7940v;
        }
        if (iM8623n == 16) {
            this.f7942x = new String(this.f7934p, this.f7935q, this.f7941w);
            this.f7935q += this.f7941w;
        } else if (iM8623n == 8 || iM8623n == 9) {
            this.f7942x = m8590L0(iM8623n == 8 ? '\'' : '\"');
        } else if (iM8623n == 10) {
            this.f7942x = m8592P0();
        } else if (iM8623n != 11) {
            throw m8606n1("a double");
        }
        this.f7939u = 11;
        double d9 = Double.parseDouble(this.f7942x);
        if (this.f7933o != EnumC5682q.LENIENT && (Double.isNaN(d9) || Double.isInfinite(d9))) {
            throw m8605m1("JSON forbids NaN and infinities: " + d9);
        }
        this.f7942x = null;
        this.f7939u = 0;
        int[] iArr2 = this.f7931B;
        int i9 = this.f7944z - 1;
        iArr2[i9] = iArr2[i9] + 1;
        return d9;
    }

    /* JADX INFO: renamed from: r */
    public void mo8625r() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n != 4) {
            throw m8606n1("END_ARRAY");
        }
        int i8 = this.f7944z;
        this.f7944z = i8 - 1;
        int[] iArr = this.f7931B;
        int i9 = i8 - 2;
        iArr[i9] = iArr[i9] + 1;
        this.f7939u = 0;
    }

    public String toString() {
        return getClass().getSimpleName() + m8618d0();
    }

    /* JADX INFO: renamed from: v */
    public void mo8626v() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n != 2) {
            throw m8606n1("END_OBJECT");
        }
        int i8 = this.f7944z;
        int i9 = i8 - 1;
        this.f7944z = i9;
        this.f7930A[i9] = null;
        int[] iArr = this.f7931B;
        int i10 = i8 - 2;
        iArr[i10] = iArr[i10] + 1;
        this.f7939u = 0;
    }

    /* JADX INFO: renamed from: y0 */
    public int mo8627y0() throws IOException {
        int iM8623n = this.f7939u;
        if (iM8623n == 0) {
            iM8623n = m8623n();
        }
        if (iM8623n == 15) {
            long j8 = this.f7940v;
            int i8 = (int) j8;
            if (j8 == i8) {
                this.f7939u = 0;
                int[] iArr = this.f7931B;
                int i9 = this.f7944z - 1;
                iArr[i9] = iArr[i9] + 1;
                return i8;
            }
            throw new NumberFormatException("Expected an int but was " + this.f7940v + m8618d0());
        }
        if (iM8623n == 16) {
            this.f7942x = new String(this.f7934p, this.f7935q, this.f7941w);
            this.f7935q += this.f7941w;
        } else {
            if (iM8623n != 8 && iM8623n != 9 && iM8623n != 10) {
                throw m8606n1("an int");
            }
            if (iM8623n == 10) {
                this.f7942x = m8592P0();
            } else {
                this.f7942x = m8590L0(iM8623n == 8 ? '\'' : '\"');
            }
            try {
                int i10 = Integer.parseInt(this.f7942x);
                this.f7939u = 0;
                int[] iArr2 = this.f7931B;
                int i11 = this.f7944z - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return i10;
            } catch (NumberFormatException unused) {
            }
        }
        this.f7939u = 11;
        double d9 = Double.parseDouble(this.f7942x);
        int i12 = (int) d9;
        if (i12 != d9) {
            throw new NumberFormatException("Expected an int but was " + this.f7942x + m8618d0());
        }
        this.f7942x = null;
        this.f7939u = 0;
        int[] iArr3 = this.f7931B;
        int i13 = this.f7944z - 1;
        iArr3[i13] = iArr3[i13] + 1;
        return i12;
    }
}
