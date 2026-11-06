package p455x1;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p001A0.C0003a;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p446w1.AbstractC7676q;
import p446w1.C7675p;
import p446w1.InterfaceC7670k;

/* JADX INFO: renamed from: x1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7758a extends AbstractC7762e {

    /* JADX INFO: renamed from: i */
    private final int f33569i;

    /* JADX INFO: renamed from: j */
    private final int f33570j;

    /* JADX INFO: renamed from: k */
    private final int f33571k;

    /* JADX INFO: renamed from: l */
    private final long f33572l;

    /* JADX INFO: renamed from: o */
    private List f33575o;

    /* JADX INFO: renamed from: p */
    private List f33576p;

    /* JADX INFO: renamed from: q */
    private int f33577q;

    /* JADX INFO: renamed from: r */
    private int f33578r;

    /* JADX INFO: renamed from: s */
    private boolean f33579s;

    /* JADX INFO: renamed from: t */
    private boolean f33580t;

    /* JADX INFO: renamed from: u */
    private byte f33581u;

    /* JADX INFO: renamed from: v */
    private byte f33582v;

    /* JADX INFO: renamed from: x */
    private boolean f33584x;

    /* JADX INFO: renamed from: y */
    private long f33585y;

    /* JADX INFO: renamed from: z */
    private static final int[] f33567z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A */
    private static final int[] f33560A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B */
    private static final int[] f33561B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C */
    private static final int[] f33562C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* JADX INFO: renamed from: D */
    private static final int[] f33563D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: E */
    private static final int[] f33564E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* JADX INFO: renamed from: F */
    private static final int[] f33565F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G */
    private static final boolean[] f33566G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h */
    private final C0118I f33568h = new C0118I();

    /* JADX INFO: renamed from: m */
    private final ArrayList f33573m = new ArrayList();

    /* JADX INFO: renamed from: n */
    private a f33574n = new a(0, 4);

    /* JADX INFO: renamed from: w */
    private int f33583w = 0;

    /* JADX INFO: renamed from: x1.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final List f33586a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final List f33587b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private final StringBuilder f33588c = new StringBuilder();

        /* JADX INFO: renamed from: d */
        private int f33589d;

        /* JADX INFO: renamed from: e */
        private int f33590e;

        /* JADX INFO: renamed from: f */
        private int f33591f;

        /* JADX INFO: renamed from: g */
        private int f33592g;

        /* JADX INFO: renamed from: h */
        private int f33593h;

        /* JADX INFO: renamed from: x1.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static class C8177a {

            /* JADX INFO: renamed from: a */
            public final int f33594a;

            /* JADX INFO: renamed from: b */
            public final boolean f33595b;

            /* JADX INFO: renamed from: c */
            public int f33596c;

            public C8177a(int i8, boolean z8, int i9) {
                this.f33594a = i8;
                this.f33595b = z8;
                this.f33596c = i9;
            }
        }

        public a(int i8, int i9) {
            m35982j(i8);
            this.f33593h = i9;
        }

        /* JADX INFO: renamed from: h */
        private SpannableString m35974h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f33588c);
            int length = spannableStringBuilder.length();
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = 0;
            int i13 = 0;
            boolean z8 = false;
            while (i12 < this.f33586a.size()) {
                C8177a c8177a = (C8177a) this.f33586a.get(i12);
                boolean z9 = c8177a.f33595b;
                int i14 = c8177a.f33594a;
                if (i14 != 8) {
                    boolean z10 = i14 == 7;
                    if (i14 != 7) {
                        i11 = C7758a.f33561B[i14];
                    }
                    z8 = z10;
                }
                int i15 = c8177a.f33596c;
                i12++;
                if (i15 != (i12 < this.f33586a.size() ? ((C8177a) this.f33586a.get(i12)).f33596c : length)) {
                    if (i8 != -1 && !z9) {
                        m35977q(spannableStringBuilder, i8, i15);
                        i8 = -1;
                    } else if (i8 == -1 && z9) {
                        i8 = i15;
                    }
                    if (i9 != -1 && !z8) {
                        m35976o(spannableStringBuilder, i9, i15);
                        i9 = -1;
                    } else if (i9 == -1 && z8) {
                        i9 = i15;
                    }
                    if (i11 != i10) {
                        m35975n(spannableStringBuilder, i13, i15, i10);
                        i10 = i11;
                        i13 = i15;
                    }
                }
            }
            if (i8 != -1 && i8 != length) {
                m35977q(spannableStringBuilder, i8, length);
            }
            if (i9 != -1 && i9 != length) {
                m35976o(spannableStringBuilder, i9, length);
            }
            if (i13 != length) {
                m35975n(spannableStringBuilder, i13, length, i10);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: n */
        private static void m35975n(SpannableStringBuilder spannableStringBuilder, int i8, int i9, int i10) {
            if (i10 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i10), i8, i9, 33);
        }

        /* JADX INFO: renamed from: o */
        private static void m35976o(SpannableStringBuilder spannableStringBuilder, int i8, int i9) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i8, i9, 33);
        }

        /* JADX INFO: renamed from: q */
        private static void m35977q(SpannableStringBuilder spannableStringBuilder, int i8, int i9) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i8, i9, 33);
        }

        /* JADX INFO: renamed from: e */
        public void m35978e(char c9) {
            if (this.f33588c.length() < 32) {
                this.f33588c.append(c9);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m35979f() {
            int length = this.f33588c.length();
            if (length > 0) {
                this.f33588c.delete(length - 1, length);
                for (int size = this.f33586a.size() - 1; size >= 0; size--) {
                    C8177a c8177a = (C8177a) this.f33586a.get(size);
                    int i8 = c8177a.f33596c;
                    if (i8 != length) {
                        return;
                    }
                    c8177a.f33596c = i8 - 1;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public C0003a m35980g(int i8) {
            float f9;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i9 = 0; i9 < this.f33587b.size(); i9++) {
                spannableStringBuilder.append((CharSequence) this.f33587b.get(i9));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m35974h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i10 = this.f33590e + this.f33591f;
            int length = (32 - i10) - spannableStringBuilder.length();
            int i11 = i10 - length;
            if (i8 == Integer.MIN_VALUE) {
                i8 = (this.f33592g != 2 || (Math.abs(i11) >= 3 && length >= 0)) ? (this.f33592g != 2 || i11 <= 0) ? 0 : 2 : 1;
            }
            if (i8 != 1) {
                if (i8 == 2) {
                    i10 = 32 - length;
                }
                f9 = ((i10 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f9 = 0.5f;
            }
            int i12 = this.f33589d;
            if (i12 > 7) {
                i12 -= 17;
            } else if (this.f33592g == 1) {
                i12 -= this.f33593h - 1;
            }
            return new C0003a.b().m18o(spannableStringBuilder).m19p(Layout.Alignment.ALIGN_NORMAL).m11h(i12, 1).m14k(f9).m15l(i8).m4a();
        }

        /* JADX INFO: renamed from: i */
        public boolean m35981i() {
            return this.f33586a.isEmpty() && this.f33587b.isEmpty() && this.f33588c.length() == 0;
        }

        /* JADX INFO: renamed from: j */
        public void m35982j(int i8) {
            this.f33592g = i8;
            this.f33586a.clear();
            this.f33587b.clear();
            this.f33588c.setLength(0);
            this.f33589d = 15;
            this.f33590e = 0;
            this.f33591f = 0;
        }

        /* JADX INFO: renamed from: k */
        public void m35983k() {
            this.f33587b.add(m35974h());
            this.f33588c.setLength(0);
            this.f33586a.clear();
            int iMin = Math.min(this.f33593h, this.f33589d);
            while (this.f33587b.size() >= iMin) {
                this.f33587b.remove(0);
            }
        }

        /* JADX INFO: renamed from: l */
        public void m35984l(int i8) {
            this.f33592g = i8;
        }

        /* JADX INFO: renamed from: m */
        public void m35985m(int i8) {
            this.f33593h = i8;
        }

        /* JADX INFO: renamed from: p */
        public void m35986p(int i8, boolean z8) {
            this.f33586a.add(new C8177a(i8, z8, this.f33588c.length()));
        }
    }

    public C7758a(String str, int i8, long j8) {
        if (j8 != -9223372036854775807L) {
            AbstractC1315o.m5650d(j8 >= 16000);
            this.f33572l = j8 * 1000;
        } else {
            this.f33572l = -9223372036854775807L;
        }
        this.f33569i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i8 == 1) {
            this.f33571k = 0;
            this.f33570j = 0;
        } else if (i8 == 2) {
            this.f33571k = 1;
            this.f33570j = 0;
        } else if (i8 == 3) {
            this.f33571k = 0;
            this.f33570j = 1;
        } else if (i8 != 4) {
            AbstractC0172u.m613h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f33571k = 0;
            this.f33570j = 0;
        } else {
            this.f33571k = 1;
            this.f33570j = 1;
        }
        m35951P(0);
        m35950O();
        this.f33584x = true;
        this.f33585y = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: A */
    private void m35936A(byte b9) {
        if (b9 == 32) {
            m35951P(2);
            return;
        }
        if (b9 == 41) {
            m35951P(3);
            return;
        }
        switch (b9) {
            case 37:
                m35951P(1);
                m35952Q(2);
                break;
            case 38:
                m35951P(1);
                m35952Q(3);
                break;
            case 39:
                m35951P(1);
                m35952Q(4);
                break;
            default:
                int i8 = this.f33577q;
                if (i8 != 0) {
                    if (b9 != 33) {
                        switch (b9) {
                            case 44:
                                this.f33575o = Collections.EMPTY_LIST;
                                if (i8 == 1 || i8 == 3) {
                                    m35950O();
                                }
                                break;
                            case 45:
                                if (i8 == 1 && !this.f33574n.m35981i()) {
                                    this.f33574n.m35983k();
                                    break;
                                }
                                break;
                            case 46:
                                m35950O();
                                break;
                            case 47:
                                this.f33575o = m35958u();
                                m35950O();
                                break;
                        }
                    } else {
                        this.f33574n.m35979f();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m35937B(byte b9, byte b10) {
        int i8 = f33567z[b9 & 7];
        if ((b10 & 32) != 0) {
            i8++;
        }
        if (i8 != this.f33574n.f33589d) {
            if (this.f33577q != 1 && !this.f33574n.m35981i()) {
                a aVar = new a(this.f33577q, this.f33578r);
                this.f33574n = aVar;
                this.f33573m.add(aVar);
            }
            this.f33574n.f33589d = i8;
        }
        boolean z8 = (b10 & 16) == 16;
        boolean z9 = (b10 & 1) == 1;
        int i9 = (b10 >> 1) & 7;
        this.f33574n.m35986p(z8 ? 8 : i9, z9);
        if (z8) {
            this.f33574n.f33590e = f33560A[i9];
        }
    }

    /* JADX INFO: renamed from: C */
    private static boolean m35938C(byte b9) {
        return (b9 & 224) == 0;
    }

    /* JADX INFO: renamed from: D */
    private static boolean m35939D(byte b9, byte b10) {
        return (b9 & 246) == 18 && (b10 & 224) == 32;
    }

    /* JADX INFO: renamed from: E */
    private static boolean m35940E(byte b9, byte b10) {
        return (b9 & 247) == 17 && (b10 & 240) == 32;
    }

    /* JADX INFO: renamed from: F */
    private static boolean m35941F(byte b9, byte b10) {
        return (b9 & 246) == 20 && (b10 & 240) == 32;
    }

    /* JADX INFO: renamed from: G */
    private static boolean m35942G(byte b9, byte b10) {
        return (b9 & 240) == 16 && (b10 & 192) == 64;
    }

    /* JADX INFO: renamed from: H */
    private static boolean m35943H(byte b9) {
        return (b9 & 240) == 16;
    }

    /* JADX INFO: renamed from: I */
    private boolean m35944I(boolean z8, byte b9, byte b10) {
        if (!z8 || !m35943H(b9)) {
            this.f33580t = false;
        } else {
            if (this.f33580t && this.f33581u == b9 && this.f33582v == b10) {
                this.f33580t = false;
                return true;
            }
            this.f33580t = true;
            this.f33581u = b9;
            this.f33582v = b10;
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    private static boolean m35945J(byte b9) {
        return (b9 & 246) == 20;
    }

    /* JADX INFO: renamed from: K */
    private static boolean m35946K(byte b9, byte b10) {
        return (b9 & 247) == 17 && (b10 & 240) == 48;
    }

    /* JADX INFO: renamed from: L */
    private static boolean m35947L(byte b9, byte b10) {
        return (b9 & 247) == 23 && b10 >= 33 && b10 <= 35;
    }

    /* JADX INFO: renamed from: M */
    private static boolean m35948M(byte b9) {
        return 1 <= b9 && b9 <= 15;
    }

    /* JADX INFO: renamed from: N */
    private void m35949N(byte b9, byte b10) {
        if (m35948M(b9)) {
            this.f33584x = false;
            return;
        }
        if (m35945J(b9)) {
            if (b10 != 32 && b10 != 47) {
                switch (b10) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b10) {
                            case 42:
                            case 43:
                                this.f33584x = false;
                                break;
                        }
                        return;
                }
            }
            this.f33584x = true;
        }
    }

    /* JADX INFO: renamed from: O */
    private void m35950O() {
        this.f33574n.m35982j(this.f33577q);
        this.f33573m.clear();
        this.f33573m.add(this.f33574n);
    }

    /* JADX INFO: renamed from: P */
    private void m35951P(int i8) {
        int i9 = this.f33577q;
        if (i9 == i8) {
            return;
        }
        this.f33577q = i8;
        if (i8 == 3) {
            for (int i10 = 0; i10 < this.f33573m.size(); i10++) {
                ((a) this.f33573m.get(i10)).m35984l(i8);
            }
            return;
        }
        m35950O();
        if (i9 == 3 || i8 == 1 || i8 == 0) {
            this.f33575o = Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m35952Q(int i8) {
        this.f33578r = i8;
        this.f33574n.m35985m(i8);
    }

    /* JADX INFO: renamed from: R */
    private boolean m35953R() {
        return (this.f33572l == -9223372036854775807L || this.f33585y == -9223372036854775807L || m36025m() - this.f33585y < this.f33572l) ? false : true;
    }

    /* JADX INFO: renamed from: S */
    private boolean m35954S(byte b9) {
        if (m35938C(b9)) {
            this.f33583w = m35957t(b9);
        }
        return this.f33583w == this.f33571k;
    }

    /* JADX INFO: renamed from: s */
    private static char m35956s(byte b9) {
        return (char) f33562C[(b9 & 127) - 32];
    }

    /* JADX INFO: renamed from: t */
    private static int m35957t(byte b9) {
        return (b9 >> 3) & 1;
    }

    /* JADX INFO: renamed from: u */
    private List m35958u() {
        int size = this.f33573m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i8 = 0; i8 < size; i8++) {
            C0003a c0003aM35980g = ((a) this.f33573m.get(i8)).m35980g(Integer.MIN_VALUE);
            arrayList.add(c0003aM35980g);
            if (c0003aM35980g != null) {
                iMin = Math.min(iMin, c0003aM35980g.f47i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i9 = 0; i9 < size; i9++) {
            C0003a c0003a = (C0003a) arrayList.get(i9);
            if (c0003a != null) {
                if (c0003a.f47i != iMin) {
                    c0003a = (C0003a) AbstractC1315o.m5662p(((a) this.f33573m.get(i9)).m35980g(iMin));
                }
                arrayList2.add(c0003a);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: v */
    private static char m35959v(byte b9) {
        return (char) f33564E[b9 & 31];
    }

    /* JADX INFO: renamed from: w */
    private static char m35960w(byte b9) {
        return (char) f33565F[b9 & 31];
    }

    /* JADX INFO: renamed from: x */
    private static char m35961x(byte b9, byte b10) {
        return (b9 & 1) == 0 ? m35959v(b10) : m35960w(b10);
    }

    /* JADX INFO: renamed from: y */
    private static char m35962y(byte b9) {
        return (char) f33563D[b9 & 15];
    }

    /* JADX INFO: renamed from: z */
    private void m35963z(byte b9) {
        this.f33574n.m35978e(' ');
        this.f33574n.m35986p((b9 >> 1) & 7, (b9 & 1) == 1);
    }

    @Override // p455x1.AbstractC7762e, p446w1.InterfaceC7671l
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo35343a(long j8) {
        super.mo35343a(j8);
    }

    @Override // p455x1.AbstractC7762e, p046F0.InterfaceC0457g
    public void flush() {
        super.flush();
        this.f33575o = null;
        this.f33576p = null;
        m35951P(0);
        m35952Q(4);
        m35950O();
        this.f33579s = false;
        this.f33580t = false;
        this.f33581u = (byte) 0;
        this.f33582v = (byte) 0;
        this.f33583w = 0;
        this.f33584x = true;
        this.f33585y = -9223372036854775807L;
    }

    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: h */
    protected InterfaceC7670k mo35964h() {
        List list = this.f33575o;
        this.f33576p = list;
        return new C7763f((List) AbstractC1315o.m5662p(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: i */
    protected void mo35965i(C7675p c7675p) {
        boolean z8;
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC1315o.m5662p(c7675p.f1841q);
        this.f33568h.m176g0(byteBuffer.array(), byteBuffer.limit());
        boolean z9 = false;
        while (true) {
            int iM167b = this.f33568h.m167b();
            int i8 = this.f33569i;
            if (iM167b < i8) {
                break;
            }
            int iM159T = i8 == 2 ? -4 : this.f33568h.m159T();
            int iM159T2 = this.f33568h.m159T();
            int iM159T3 = this.f33568h.m159T();
            if ((iM159T & 2) == 0 && (iM159T & 1) == this.f33570j) {
                byte b9 = (byte) (iM159T2 & 127);
                byte b10 = (byte) (iM159T3 & 127);
                if (b9 != 0 || b10 != 0) {
                    boolean z10 = this.f33579s;
                    if ((iM159T & 4) == 4) {
                        boolean[] zArr = f33566G;
                        if (zArr[iM159T2] && zArr[iM159T3]) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                    } else {
                        z8 = false;
                    }
                    this.f33579s = z8;
                    if (!m35944I(z8, b9, b10)) {
                        if (this.f33579s) {
                            m35949N(b9, b10);
                            if (this.f33584x && m35954S(b9)) {
                                if (!m35938C(b9)) {
                                    this.f33574n.m35978e(m35956s(b9));
                                    if ((b10 & 224) != 0) {
                                        this.f33574n.m35978e(m35956s(b10));
                                    }
                                } else if (m35946K(b9, b10)) {
                                    this.f33574n.m35978e(m35962y(b10));
                                } else if (m35939D(b9, b10)) {
                                    this.f33574n.m35979f();
                                    this.f33574n.m35978e(m35961x(b9, b10));
                                } else if (m35940E(b9, b10)) {
                                    m35963z(b10);
                                } else if (m35942G(b9, b10)) {
                                    m35937B(b9, b10);
                                } else if (m35947L(b9, b10)) {
                                    this.f33574n.f33591f = b10 - 32;
                                } else if (m35941F(b9, b10)) {
                                    m35936A(b10);
                                }
                                z9 = true;
                            }
                        } else if (z10) {
                            m35950O();
                            z9 = true;
                        }
                    }
                }
            }
        }
        if (z9) {
            int i9 = this.f33577q;
            if (i9 == 1 || i9 == 3) {
                this.f33575o = m35958u();
                this.f33585y = m36025m();
            }
        }
    }

    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ C7675p mo2131f() {
        return super.mo2131f();
    }

    @Override // p455x1.AbstractC7762e, p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: k */
    public AbstractC7676q mo2129c() {
        AbstractC7676q abstractC7676qM36024l;
        AbstractC7676q abstractC7676qMo2129c = super.mo2129c();
        if (abstractC7676qMo2129c != null) {
            return abstractC7676qMo2129c;
        }
        if (!m35953R() || (abstractC7676qM36024l = m36024l()) == null) {
            return null;
        }
        this.f33575o = Collections.EMPTY_LIST;
        this.f33585y = -9223372036854775807L;
        abstractC7676qM36024l.m35354w(m36025m(), mo35964h(), Long.MAX_VALUE);
        return abstractC7676qM36024l;
    }

    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: n */
    protected boolean mo35968n() {
        return this.f33575o != this.f33576p;
    }

    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ void mo2132g(C7675p c7675p) {
        super.mo2132g(c7675p);
    }

    @Override // p455x1.AbstractC7762e, p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: b */
    public void mo2128b() {
    }
}
