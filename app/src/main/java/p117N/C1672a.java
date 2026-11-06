package p117N;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: renamed from: N.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1672a {

    /* JADX INFO: renamed from: d */
    static final InterfaceC1685n f7355d;

    /* JADX INFO: renamed from: e */
    private static final String f7356e;

    /* JADX INFO: renamed from: f */
    private static final String f7357f;

    /* JADX INFO: renamed from: g */
    static final C1672a f7358g;

    /* JADX INFO: renamed from: h */
    static final C1672a f7359h;

    /* JADX INFO: renamed from: a */
    private final boolean f7360a;

    /* JADX INFO: renamed from: b */
    private final int f7361b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1685n f7362c;

    /* JADX INFO: renamed from: N.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private boolean f7363a;

        /* JADX INFO: renamed from: b */
        private int f7364b;

        /* JADX INFO: renamed from: c */
        private InterfaceC1685n f7365c;

        public a() {
            m7956c(C1672a.m7947e(Locale.getDefault()));
        }

        /* JADX INFO: renamed from: b */
        private static C1672a m7955b(boolean z8) {
            return z8 ? C1672a.f7359h : C1672a.f7358g;
        }

        /* JADX INFO: renamed from: c */
        private void m7956c(boolean z8) {
            this.f7363a = z8;
            this.f7365c = C1672a.f7355d;
            this.f7364b = 2;
        }

        /* JADX INFO: renamed from: a */
        public C1672a m7957a() {
            return (this.f7364b == 2 && this.f7365c == C1672a.f7355d) ? m7955b(this.f7363a) : new C1672a(this.f7363a, this.f7364b, this.f7365c);
        }
    }

    /* JADX INFO: renamed from: N.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {

        /* JADX INFO: renamed from: f */
        private static final byte[] f7366f = new byte[1792];

        /* JADX INFO: renamed from: a */
        private final CharSequence f7367a;

        /* JADX INFO: renamed from: b */
        private final boolean f7368b;

        /* JADX INFO: renamed from: c */
        private final int f7369c;

        /* JADX INFO: renamed from: d */
        private int f7370d;

        /* JADX INFO: renamed from: e */
        private char f7371e;

        static {
            for (int i8 = 0; i8 < 1792; i8++) {
                f7366f[i8] = Character.getDirectionality(i8);
            }
        }

        b(CharSequence charSequence, boolean z8) {
            this.f7367a = charSequence;
            this.f7368b = z8;
            this.f7369c = charSequence.length();
        }

        /* JADX INFO: renamed from: c */
        private static byte m7958c(char c9) {
            return c9 < 1792 ? f7366f[c9] : Character.getDirectionality(c9);
        }

        /* JADX INFO: renamed from: f */
        private byte m7959f() {
            char cCharAt;
            int i8 = this.f7370d;
            do {
                int i9 = this.f7370d;
                if (i9 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f7367a;
                int i10 = i9 - 1;
                this.f7370d = i10;
                cCharAt = charSequence.charAt(i10);
                this.f7371e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f7370d = i8;
            this.f7371e = ';';
            return (byte) 13;
        }

        /* JADX INFO: renamed from: g */
        private byte m7960g() {
            char cCharAt;
            do {
                int i8 = this.f7370d;
                if (i8 >= this.f7369c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f7367a;
                this.f7370d = i8 + 1;
                cCharAt = charSequence.charAt(i8);
                this.f7371e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        /* JADX INFO: renamed from: h */
        private byte m7961h() {
            char cCharAt;
            int i8 = this.f7370d;
            while (true) {
                int i9 = this.f7370d;
                if (i9 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f7367a;
                int i10 = i9 - 1;
                this.f7370d = i10;
                char cCharAt2 = charSequence.charAt(i10);
                this.f7371e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i11 = this.f7370d;
                        if (i11 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f7367a;
                        int i12 = i11 - 1;
                        this.f7370d = i12;
                        cCharAt = charSequence2.charAt(i12);
                        this.f7371e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f7370d = i8;
            this.f7371e = '>';
            return (byte) 13;
        }

        /* JADX INFO: renamed from: i */
        private byte m7962i() {
            char cCharAt;
            int i8 = this.f7370d;
            while (true) {
                int i9 = this.f7370d;
                if (i9 >= this.f7369c) {
                    this.f7370d = i8;
                    this.f7371e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f7367a;
                this.f7370d = i9 + 1;
                char cCharAt2 = charSequence.charAt(i9);
                this.f7371e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i10 = this.f7370d;
                        if (i10 >= this.f7369c) {
                            break;
                        }
                        CharSequence charSequence2 = this.f7367a;
                        this.f7370d = i10 + 1;
                        cCharAt = charSequence2.charAt(i10);
                        this.f7371e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        byte m7963a() {
            char cCharAt = this.f7367a.charAt(this.f7370d - 1);
            this.f7371e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f7367a, this.f7370d);
                this.f7370d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f7370d--;
            byte bM7958c = m7958c(this.f7371e);
            if (!this.f7368b) {
                return bM7958c;
            }
            char c9 = this.f7371e;
            if (c9 == '>') {
                return m7961h();
            }
            return c9 == ';' ? m7959f() : bM7958c;
        }

        /* JADX INFO: renamed from: b */
        byte m7964b() {
            char cCharAt = this.f7367a.charAt(this.f7370d);
            this.f7371e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f7367a, this.f7370d);
                this.f7370d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f7370d++;
            byte bM7958c = m7958c(this.f7371e);
            if (!this.f7368b) {
                return bM7958c;
            }
            char c9 = this.f7371e;
            if (c9 == '<') {
                return m7962i();
            }
            return c9 == '&' ? m7960g() : bM7958c;
        }

        /* JADX INFO: renamed from: d */
        int m7965d() {
            this.f7370d = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (this.f7370d < this.f7369c && i8 == 0) {
                byte bM7964b = m7964b();
                if (bM7964b != 0) {
                    if (bM7964b == 1 || bM7964b == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                    } else if (bM7964b != 9) {
                        switch (bM7964b) {
                            case 14:
                            case 15:
                                i10++;
                                i9 = -1;
                                continue;
                            case 16:
                            case 17:
                                i10++;
                                i9 = 1;
                                continue;
                            case 18:
                                i10--;
                                i9 = 0;
                                continue;
                        }
                    }
                } else if (i10 == 0) {
                    return -1;
                }
                i8 = i10;
            }
            if (i8 == 0) {
                return 0;
            }
            if (i9 != 0) {
                return i9;
            }
            while (this.f7370d > 0) {
                switch (m7963a()) {
                    case 14:
                    case 15:
                        if (i8 == i10) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i8 == i10) {
                            return 1;
                        }
                        break;
                    case 18:
                        i10++;
                        continue;
                    default:
                        continue;
                }
                i10--;
            }
            return 0;
        }

        /* JADX INFO: renamed from: e */
        int m7966e() {
            this.f7370d = this.f7369c;
            int i8 = 0;
            while (true) {
                int i9 = i8;
                while (this.f7370d > 0) {
                    byte bM7963a = m7963a();
                    if (bM7963a == 0) {
                        if (i8 == 0) {
                            return -1;
                        }
                        if (i9 == 0) {
                        }
                    } else if (bM7963a == 1 || bM7963a == 2) {
                        if (i8 == 0) {
                            return 1;
                        }
                        if (i9 == 0) {
                        }
                    } else if (bM7963a != 9) {
                        switch (bM7963a) {
                            case 14:
                            case 15:
                                if (i9 == i8) {
                                    return -1;
                                }
                                i8--;
                                break;
                            case 16:
                            case 17:
                                if (i9 == i8) {
                                    return 1;
                                }
                                i8--;
                                break;
                            case 18:
                                i8++;
                                break;
                            default:
                                if (i9 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        InterfaceC1685n interfaceC1685n = AbstractC1686o.f7383c;
        f7355d = interfaceC1685n;
        f7356e = Character.toString((char) 8206);
        f7357f = Character.toString((char) 8207);
        f7358g = new C1672a(false, 2, interfaceC1685n);
        f7359h = new C1672a(true, 2, interfaceC1685n);
    }

    C1672a(boolean z8, int i8, InterfaceC1685n interfaceC1685n) {
        this.f7360a = z8;
        this.f7361b = i8;
        this.f7362c = interfaceC1685n;
    }

    /* JADX INFO: renamed from: a */
    private static int m7944a(CharSequence charSequence) {
        return new b(charSequence, false).m7965d();
    }

    /* JADX INFO: renamed from: b */
    private static int m7945b(CharSequence charSequence) {
        return new b(charSequence, false).m7966e();
    }

    /* JADX INFO: renamed from: c */
    public static C1672a m7946c() {
        return new a().m7957a();
    }

    /* JADX INFO: renamed from: e */
    static boolean m7947e(Locale locale) {
        return AbstractC1687p.m7992a(locale) == 1;
    }

    /* JADX INFO: renamed from: f */
    private String m7948f(CharSequence charSequence, InterfaceC1685n interfaceC1685n) {
        boolean zIsRtl = interfaceC1685n.isRtl(charSequence, 0, charSequence.length());
        if (!this.f7360a && (zIsRtl || m7945b(charSequence) == 1)) {
            return f7356e;
        }
        if (this.f7360a) {
            return (!zIsRtl || m7945b(charSequence) == -1) ? f7357f : "";
        }
        return "";
    }

    /* JADX INFO: renamed from: g */
    private String m7949g(CharSequence charSequence, InterfaceC1685n interfaceC1685n) {
        boolean zIsRtl = interfaceC1685n.isRtl(charSequence, 0, charSequence.length());
        if (!this.f7360a && (zIsRtl || m7944a(charSequence) == 1)) {
            return f7356e;
        }
        if (this.f7360a) {
            return (!zIsRtl || m7944a(charSequence) == -1) ? f7357f : "";
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    public boolean m7950d() {
        return (this.f7361b & 2) != 0;
    }

    /* JADX INFO: renamed from: h */
    public CharSequence m7951h(CharSequence charSequence) {
        return m7952i(charSequence, this.f7362c, true);
    }

    /* JADX INFO: renamed from: i */
    public CharSequence m7952i(CharSequence charSequence, InterfaceC1685n interfaceC1685n, boolean z8) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = interfaceC1685n.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m7950d() && z8) {
            spannableStringBuilder.append((CharSequence) m7949g(charSequence, zIsRtl ? AbstractC1686o.f7382b : AbstractC1686o.f7381a));
        }
        if (zIsRtl != this.f7360a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z8) {
            spannableStringBuilder.append((CharSequence) m7948f(charSequence, zIsRtl ? AbstractC1686o.f7382b : AbstractC1686o.f7381a));
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: j */
    public String m7953j(String str) {
        return m7954k(str, this.f7362c, true);
    }

    /* JADX INFO: renamed from: k */
    public String m7954k(String str, InterfaceC1685n interfaceC1685n, boolean z8) {
        if (str == null) {
            return null;
        }
        return m7952i(str, interfaceC1685n, z8).toString();
    }
}
