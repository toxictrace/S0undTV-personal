package p455x1;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.joda.time.DateTimeConstants;
import p001A0.C0003a;
import p010B0.AbstractC0151i;
import p010B0.AbstractC0172u;
import p010B0.C0115F;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p446w1.AbstractC7676q;
import p446w1.C7675p;
import p446w1.InterfaceC7670k;

/* JADX INFO: renamed from: x1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7760c extends AbstractC7762e {

    /* JADX INFO: renamed from: h */
    private final C0118I f33597h = new C0118I();

    /* JADX INFO: renamed from: i */
    private final C0115F f33598i = new C0115F();

    /* JADX INFO: renamed from: j */
    private int f33599j = -1;

    /* JADX INFO: renamed from: k */
    private final boolean f33600k;

    /* JADX INFO: renamed from: l */
    private final int f33601l;

    /* JADX INFO: renamed from: m */
    private final b[] f33602m;

    /* JADX INFO: renamed from: n */
    private b f33603n;

    /* JADX INFO: renamed from: o */
    private List f33604o;

    /* JADX INFO: renamed from: p */
    private List f33605p;

    /* JADX INFO: renamed from: q */
    private c f33606q;

    /* JADX INFO: renamed from: r */
    private int f33607r;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x1.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: c */
        private static final Comparator f33608c = new Comparator() { // from class: x1.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((C7760c.a) obj2).f33610b, ((C7760c.a) obj).f33610b);
            }
        };

        /* JADX INFO: renamed from: a */
        public final C0003a f33609a;

        /* JADX INFO: renamed from: b */
        public final int f33610b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f9, int i8, int i9, float f10, int i10, float f11, boolean z8, int i11, int i12) {
            C0003a.b bVarM17n = new C0003a.b().m18o(charSequence).m19p(alignment).m11h(f9, i8).m12i(i9).m14k(f10).m15l(i10).m17n(f11);
            if (z8) {
                bVarM17n.m22s(i11);
            }
            this.f33609a = bVarM17n.m4a();
            this.f33610b = i12;
        }
    }

    /* JADX INFO: renamed from: x1.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: A */
        private static final int[] f33611A;

        /* JADX INFO: renamed from: B */
        private static final boolean[] f33612B;

        /* JADX INFO: renamed from: C */
        private static final int[] f33613C;

        /* JADX INFO: renamed from: D */
        private static final int[] f33614D;

        /* JADX INFO: renamed from: E */
        private static final int[] f33615E;

        /* JADX INFO: renamed from: F */
        private static final int[] f33616F;

        /* JADX INFO: renamed from: v */
        public static final int f33617v = m36007h(2, 2, 2, 0);

        /* JADX INFO: renamed from: w */
        public static final int f33618w;

        /* JADX INFO: renamed from: x */
        public static final int f33619x;

        /* JADX INFO: renamed from: y */
        private static final int[] f33620y;

        /* JADX INFO: renamed from: z */
        private static final int[] f33621z;

        /* JADX INFO: renamed from: a */
        private final List f33622a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final SpannableStringBuilder f33623b = new SpannableStringBuilder();

        /* JADX INFO: renamed from: c */
        private boolean f33624c;

        /* JADX INFO: renamed from: d */
        private boolean f33625d;

        /* JADX INFO: renamed from: e */
        private int f33626e;

        /* JADX INFO: renamed from: f */
        private boolean f33627f;

        /* JADX INFO: renamed from: g */
        private int f33628g;

        /* JADX INFO: renamed from: h */
        private int f33629h;

        /* JADX INFO: renamed from: i */
        private int f33630i;

        /* JADX INFO: renamed from: j */
        private int f33631j;

        /* JADX INFO: renamed from: k */
        private int f33632k;

        /* JADX INFO: renamed from: l */
        private int f33633l;

        /* JADX INFO: renamed from: m */
        private int f33634m;

        /* JADX INFO: renamed from: n */
        private int f33635n;

        /* JADX INFO: renamed from: o */
        private int f33636o;

        /* JADX INFO: renamed from: p */
        private int f33637p;

        /* JADX INFO: renamed from: q */
        private int f33638q;

        /* JADX INFO: renamed from: r */
        private int f33639r;

        /* JADX INFO: renamed from: s */
        private int f33640s;

        /* JADX INFO: renamed from: t */
        private int f33641t;

        /* JADX INFO: renamed from: u */
        private int f33642u;

        static {
            int iM36007h = m36007h(0, 0, 0, 0);
            f33618w = iM36007h;
            int iM36007h2 = m36007h(0, 0, 0, 3);
            f33619x = iM36007h2;
            f33620y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f33621z = new int[]{0, 0, 0, 0, 0, 0, 2};
            f33611A = new int[]{3, 3, 3, 3, 3, 3, 1};
            f33612B = new boolean[]{false, false, false, true, true, true, false};
            f33613C = new int[]{iM36007h, iM36007h2, iM36007h, iM36007h, iM36007h2, iM36007h, iM36007h};
            f33614D = new int[]{0, 1, 2, 3, 4, 3, 4};
            f33615E = new int[]{0, 0, 0, 0, 0, 3, 3};
            f33616F = new int[]{iM36007h, iM36007h, iM36007h, iM36007h, iM36007h, iM36007h2, iM36007h2};
        }

        public b() {
            m36017l();
        }

        /* JADX INFO: renamed from: g */
        public static int m36006g(int i8, int i9, int i10) {
            return m36007h(i8, i9, i10, 0);
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        /* JADX INFO: renamed from: h */
        public static int m36007h(int i8, int i9, int i10, int i11) {
            int i12;
            AbstractC1315o.m5660n(i8, 4);
            AbstractC1315o.m5660n(i9, 4);
            AbstractC1315o.m5660n(i10, 4);
            AbstractC1315o.m5660n(i11, 4);
            if (i11 == 0 || i11 == 1) {
                i12 = 255;
            } else if (i11 == 2) {
                i12 = 127;
            } else if (i11 != 3) {
                i12 = 255;
            } else {
                i12 = 0;
            }
            return Color.argb(i12, i8 > 1 ? 255 : 0, i9 > 1 ? 255 : 0, i10 > 1 ? 255 : 0);
        }

        /* JADX INFO: renamed from: a */
        public void m36008a(char c9) {
            if (c9 != '\n') {
                this.f33623b.append(c9);
                return;
            }
            this.f33622a.add(m36011d());
            this.f33623b.clear();
            if (this.f33636o != -1) {
                this.f33636o = 0;
            }
            if (this.f33637p != -1) {
                this.f33637p = 0;
            }
            if (this.f33638q != -1) {
                this.f33638q = 0;
            }
            if (this.f33640s != -1) {
                this.f33640s = 0;
            }
            while (true) {
                if (this.f33622a.size() < this.f33631j && this.f33622a.size() < 15) {
                    this.f33642u = this.f33622a.size();
                    return;
                }
                this.f33622a.remove(0);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m36009b() {
            int length = this.f33623b.length();
            if (length > 0) {
                this.f33623b.delete(length - 1, length);
            }
        }

        /* JADX INFO: renamed from: c */
        public a m36010c() {
            Layout.Alignment alignment;
            float f9;
            float f10;
            if (m36015j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i8 = 0; i8 < this.f33622a.size(); i8++) {
                spannableStringBuilder.append((CharSequence) this.f33622a.get(i8));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m36011d());
            int i9 = this.f33632k;
            int i10 = 2;
            if (i9 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i9 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i9 != 2) {
                if (i9 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f33632k);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            if (this.f33627f) {
                f9 = this.f33629h / 99.0f;
                f10 = this.f33628g / 99.0f;
            } else {
                f9 = this.f33629h / 209.0f;
                f10 = this.f33628g / 74.0f;
            }
            float f11 = (f9 * 0.9f) + 0.05f;
            float f12 = (f10 * 0.9f) + 0.05f;
            int i11 = this.f33630i;
            int i12 = i11 / 3 == 0 ? 0 : i11 / 3 == 1 ? 1 : 2;
            if (i11 % 3 == 0) {
                i10 = 0;
            } else if (i11 % 3 == 1) {
                i10 = 1;
            }
            return new a(spannableStringBuilder, alignment, f12, 0, i12, f11, i10, -3.4028235E38f, this.f33635n != f33618w, this.f33635n, this.f33626e);
        }

        /* JADX INFO: renamed from: d */
        public SpannableString m36011d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f33623b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f33636o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f33636o, length, 33);
                }
                if (this.f33637p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f33637p, length, 33);
                }
                if (this.f33638q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f33639r), this.f33638q, length, 33);
                }
                if (this.f33640s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f33641t), this.f33640s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: e */
        public void m36012e() {
            this.f33622a.clear();
            this.f33623b.clear();
            this.f33636o = -1;
            this.f33637p = -1;
            this.f33638q = -1;
            this.f33640s = -1;
            this.f33642u = 0;
        }

        /* JADX INFO: renamed from: f */
        public void m36013f(boolean z8, int i8, boolean z9, int i9, int i10, int i11, int i12, int i13, int i14) {
            this.f33624c = true;
            this.f33625d = z8;
            this.f33626e = i8;
            this.f33627f = z9;
            this.f33628g = i9;
            this.f33629h = i10;
            this.f33630i = i12;
            int i15 = i11 + 1;
            if (this.f33631j != i15) {
                this.f33631j = i15;
                while (true) {
                    if (this.f33622a.size() < this.f33631j && this.f33622a.size() < 15) {
                        break;
                    } else {
                        this.f33622a.remove(0);
                    }
                }
            }
            if (i13 != 0 && this.f33633l != i13) {
                this.f33633l = i13;
                int i16 = i13 - 1;
                m36022q(f33613C[i16], f33619x, f33612B[i16], 0, f33621z[i16], f33611A[i16], f33620y[i16]);
            }
            if (i14 == 0 || this.f33634m == i14) {
                return;
            }
            this.f33634m = i14;
            int i17 = i14 - 1;
            m36018m(0, 1, 1, false, false, f33615E[i17], f33614D[i17]);
            m36019n(f33617v, f33616F[i17], f33618w);
        }

        /* JADX INFO: renamed from: i */
        public boolean m36014i() {
            return this.f33624c;
        }

        /* JADX INFO: renamed from: j */
        public boolean m36015j() {
            if (m36014i()) {
                return this.f33622a.isEmpty() && this.f33623b.length() == 0;
            }
            return true;
        }

        /* JADX INFO: renamed from: k */
        public boolean m36016k() {
            return this.f33625d;
        }

        /* JADX INFO: renamed from: l */
        public void m36017l() {
            m36012e();
            this.f33624c = false;
            this.f33625d = false;
            this.f33626e = 4;
            this.f33627f = false;
            this.f33628g = 0;
            this.f33629h = 0;
            this.f33630i = 0;
            this.f33631j = 15;
            this.f33632k = 0;
            this.f33633l = 0;
            this.f33634m = 0;
            int i8 = f33618w;
            this.f33635n = i8;
            this.f33639r = f33617v;
            this.f33641t = i8;
        }

        /* JADX INFO: renamed from: m */
        public void m36018m(int i8, int i9, int i10, boolean z8, boolean z9, int i11, int i12) {
            if (this.f33636o != -1) {
                if (!z8) {
                    this.f33623b.setSpan(new StyleSpan(2), this.f33636o, this.f33623b.length(), 33);
                    this.f33636o = -1;
                }
            } else if (z8) {
                this.f33636o = this.f33623b.length();
            }
            if (this.f33637p == -1) {
                if (z9) {
                    this.f33637p = this.f33623b.length();
                }
            } else {
                if (z9) {
                    return;
                }
                this.f33623b.setSpan(new UnderlineSpan(), this.f33637p, this.f33623b.length(), 33);
                this.f33637p = -1;
            }
        }

        /* JADX INFO: renamed from: n */
        public void m36019n(int i8, int i9, int i10) {
            if (this.f33638q != -1 && this.f33639r != i8) {
                this.f33623b.setSpan(new ForegroundColorSpan(this.f33639r), this.f33638q, this.f33623b.length(), 33);
            }
            if (i8 != f33617v) {
                this.f33638q = this.f33623b.length();
                this.f33639r = i8;
            }
            if (this.f33640s != -1 && this.f33641t != i9) {
                this.f33623b.setSpan(new BackgroundColorSpan(this.f33641t), this.f33640s, this.f33623b.length(), 33);
            }
            if (i9 != f33618w) {
                this.f33640s = this.f33623b.length();
                this.f33641t = i9;
            }
        }

        /* JADX INFO: renamed from: o */
        public void m36020o(int i8, int i9) {
            if (this.f33642u != i8) {
                m36008a('\n');
            }
            this.f33642u = i8;
        }

        /* JADX INFO: renamed from: p */
        public void m36021p(boolean z8) {
            this.f33625d = z8;
        }

        /* JADX INFO: renamed from: q */
        public void m36022q(int i8, int i9, boolean z8, int i10, int i11, int i12, int i13) {
            this.f33635n = i8;
            this.f33632k = i13;
        }
    }

    /* JADX INFO: renamed from: x1.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public final int f33643a;

        /* JADX INFO: renamed from: b */
        public final int f33644b;

        /* JADX INFO: renamed from: c */
        public final byte[] f33645c;

        /* JADX INFO: renamed from: d */
        int f33646d = 0;

        public c(int i8, int i9) {
            this.f33643a = i8;
            this.f33644b = i9;
            this.f33645c = new byte[(i9 * 2) - 1];
        }
    }

    public C7760c(int i8, List list) {
        this.f33601l = i8 == -1 ? 1 : i8;
        this.f33600k = list != null && AbstractC0151i.m469M(list);
        this.f33602m = new b[8];
        for (int i9 = 0; i9 < 8; i9++) {
            this.f33602m[i9] = new b();
        }
        this.f33603n = this.f33602m[0];
    }

    /* JADX INFO: renamed from: A */
    private void m35987A(int i8) {
        if (i8 == 32) {
            this.f33603n.m36008a(' ');
            return;
        }
        if (i8 == 33) {
            this.f33603n.m36008a((char) 160);
            return;
        }
        if (i8 == 37) {
            this.f33603n.m36008a((char) 8230);
            return;
        }
        if (i8 == 42) {
            this.f33603n.m36008a((char) 352);
            return;
        }
        if (i8 == 44) {
            this.f33603n.m36008a((char) 338);
            return;
        }
        if (i8 == 63) {
            this.f33603n.m36008a((char) 376);
            return;
        }
        if (i8 == 57) {
            this.f33603n.m36008a((char) 8482);
            return;
        }
        if (i8 == 58) {
            this.f33603n.m36008a((char) 353);
            return;
        }
        if (i8 == 60) {
            this.f33603n.m36008a((char) 339);
            return;
        }
        if (i8 == 61) {
            this.f33603n.m36008a((char) 8480);
            return;
        }
        switch (i8) {
            case 48:
                this.f33603n.m36008a((char) 9608);
                break;
            case 49:
                this.f33603n.m36008a((char) 8216);
                break;
            case 50:
                this.f33603n.m36008a((char) 8217);
                break;
            case 51:
                this.f33603n.m36008a((char) 8220);
                break;
            case 52:
                this.f33603n.m36008a((char) 8221);
                break;
            case 53:
                this.f33603n.m36008a((char) 8226);
                break;
            default:
                switch (i8) {
                    case 118:
                        this.f33603n.m36008a((char) 8539);
                        break;
                    case 119:
                        this.f33603n.m36008a((char) 8540);
                        break;
                    case 120:
                        this.f33603n.m36008a((char) 8541);
                        break;
                    case 121:
                        this.f33603n.m36008a((char) 8542);
                        break;
                    case 122:
                        this.f33603n.m36008a((char) 9474);
                        break;
                    case 123:
                        this.f33603n.m36008a((char) 9488);
                        break;
                    case 124:
                        this.f33603n.m36008a((char) 9492);
                        break;
                    case 125:
                        this.f33603n.m36008a((char) 9472);
                        break;
                    case 126:
                        this.f33603n.m36008a((char) 9496);
                        break;
                    case 127:
                        this.f33603n.m36008a((char) 9484);
                        break;
                    default:
                        AbstractC0172u.m613h("Cea708Decoder", "Invalid G2 character: " + i8);
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m35988B(int i8) {
        if (i8 == 160) {
            this.f33603n.m36008a((char) 13252);
            return;
        }
        AbstractC0172u.m613h("Cea708Decoder", "Invalid G3 character: " + i8);
        this.f33603n.m36008a('_');
    }

    /* JADX INFO: renamed from: C */
    private void m35989C() {
        this.f33603n.m36018m(this.f33598i.m115h(4), this.f33598i.m115h(2), this.f33598i.m115h(2), this.f33598i.m114g(), this.f33598i.m114g(), this.f33598i.m115h(3), this.f33598i.m115h(3));
    }

    /* JADX INFO: renamed from: D */
    private void m35990D() {
        int iM36007h = b.m36007h(this.f33598i.m115h(2), this.f33598i.m115h(2), this.f33598i.m115h(2), this.f33598i.m115h(2));
        int iM36007h2 = b.m36007h(this.f33598i.m115h(2), this.f33598i.m115h(2), this.f33598i.m115h(2), this.f33598i.m115h(2));
        this.f33598i.m125r(2);
        this.f33603n.m36019n(iM36007h, iM36007h2, b.m36006g(this.f33598i.m115h(2), this.f33598i.m115h(2), this.f33598i.m115h(2)));
    }

    /* JADX INFO: renamed from: E */
    private void m35991E() {
        this.f33598i.m125r(4);
        int iM115h = this.f33598i.m115h(4);
        this.f33598i.m125r(2);
        this.f33603n.m36020o(iM115h, this.f33598i.m115h(6));
    }

    /* JADX INFO: renamed from: F */
    private void m35992F() {
        int iM36007h = b.m36007h(this.f33598i.m115h(2), this.f33598i.m115h(2), this.f33598i.m115h(2), this.f33598i.m115h(2));
        int iM115h = this.f33598i.m115h(2);
        int iM36006g = b.m36006g(this.f33598i.m115h(2), this.f33598i.m115h(2), this.f33598i.m115h(2));
        if (this.f33598i.m114g()) {
            iM115h |= 4;
        }
        boolean zM114g = this.f33598i.m114g();
        int iM115h2 = this.f33598i.m115h(2);
        int iM115h3 = this.f33598i.m115h(2);
        int iM115h4 = this.f33598i.m115h(2);
        this.f33598i.m125r(8);
        this.f33603n.m36022q(iM36007h, iM36006g, zM114g, iM115h, iM115h2, iM115h3, iM115h4);
    }

    /* JADX INFO: renamed from: G */
    private void m35993G() {
        c cVar = this.f33606q;
        if (cVar.f33646d != (cVar.f33644b * 2) - 1) {
            AbstractC0172u.m607b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f33606q.f33644b * 2) - 1) + ", but current index is " + this.f33606q.f33646d + " (sequence number " + this.f33606q.f33643a + ");");
        }
        C0115F c0115f = this.f33598i;
        c cVar2 = this.f33606q;
        c0115f.m122o(cVar2.f33645c, cVar2.f33646d);
        boolean z8 = false;
        while (this.f33598i.m109b() > 0) {
            int iM115h = this.f33598i.m115h(3);
            int iM115h2 = this.f33598i.m115h(5);
            if (iM115h == 7) {
                this.f33598i.m125r(2);
                iM115h = this.f33598i.m115h(6);
                if (iM115h < 7) {
                    AbstractC0172u.m613h("Cea708Decoder", "Invalid extended service number: " + iM115h);
                }
            }
            if (iM115h2 == 0) {
                if (iM115h == 0) {
                    break;
                }
                AbstractC0172u.m613h("Cea708Decoder", "serviceNumber is non-zero (" + iM115h + ") when blockSize is 0");
                break;
            }
            if (iM115h != this.f33601l) {
                this.f33598i.m126s(iM115h2);
            } else {
                int iM112e = this.f33598i.m112e() + (iM115h2 * 8);
                while (this.f33598i.m112e() < iM112e) {
                    int iM115h3 = this.f33598i.m115h(8);
                    if (iM115h3 == 16) {
                        int iM115h4 = this.f33598i.m115h(8);
                        if (iM115h4 <= 31) {
                            m35999v(iM115h4);
                        } else {
                            if (iM115h4 <= 127) {
                                m35987A(iM115h4);
                            } else if (iM115h4 <= 159) {
                                m36000w(iM115h4);
                            } else if (iM115h4 <= 255) {
                                m35988B(iM115h4);
                            } else {
                                AbstractC0172u.m613h("Cea708Decoder", "Invalid extended command: " + iM115h4);
                            }
                            z8 = true;
                        }
                    } else if (iM115h3 <= 31) {
                        m35997t(iM115h3);
                    } else {
                        if (iM115h3 <= 127) {
                            m36002y(iM115h3);
                        } else if (iM115h3 <= 159) {
                            m35998u(iM115h3);
                        } else if (iM115h3 <= 255) {
                            m36003z(iM115h3);
                        } else {
                            AbstractC0172u.m613h("Cea708Decoder", "Invalid base command: " + iM115h3);
                        }
                        z8 = true;
                    }
                }
            }
        }
        if (z8) {
            this.f33604o = m35996s();
        }
    }

    /* JADX INFO: renamed from: H */
    private void m35994H() {
        for (int i8 = 0; i8 < 8; i8++) {
            this.f33602m[i8].m36017l();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m35995r() {
        if (this.f33606q == null) {
            return;
        }
        m35993G();
        this.f33606q = null;
    }

    /* JADX INFO: renamed from: s */
    private List m35996s() {
        a aVarM36010c;
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < 8; i8++) {
            if (!this.f33602m[i8].m36015j() && this.f33602m[i8].m36016k() && (aVarM36010c = this.f33602m[i8].m36010c()) != null) {
                arrayList.add(aVarM36010c);
            }
        }
        Collections.sort(arrayList, a.f33608c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            arrayList2.add(((a) arrayList.get(i9)).f33609a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* JADX INFO: renamed from: t */
    private void m35997t(int i8) {
        if (i8 != 0) {
            if (i8 == 3) {
                this.f33604o = m35996s();
                return;
            }
            if (i8 == 8) {
                this.f33603n.m36009b();
                return;
            }
            switch (i8) {
                case DateTimeConstants.DECEMBER /* 12 */:
                    m35994H();
                    break;
                case 13:
                    this.f33603n.m36008a('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i8 >= 17 && i8 <= 23) {
                        AbstractC0172u.m613h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i8);
                        this.f33598i.m125r(8);
                    } else if (i8 >= 24 && i8 <= 31) {
                        AbstractC0172u.m613h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i8);
                        this.f33598i.m125r(16);
                    } else {
                        AbstractC0172u.m613h("Cea708Decoder", "Invalid C0 command: " + i8);
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: u */
    private void m35998u(int i8) {
        int i9 = 1;
        switch (i8) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i10 = i8 - 128;
                if (this.f33607r != i10) {
                    this.f33607r = i10;
                    this.f33603n = this.f33602m[i10];
                }
                break;
            case 136:
                while (i9 <= 8) {
                    if (this.f33598i.m114g()) {
                        this.f33602m[8 - i9].m36012e();
                    }
                    i9++;
                }
                break;
            case 137:
                for (int i11 = 1; i11 <= 8; i11++) {
                    if (this.f33598i.m114g()) {
                        this.f33602m[8 - i11].m36021p(true);
                    }
                }
                break;
            case 138:
                while (i9 <= 8) {
                    if (this.f33598i.m114g()) {
                        this.f33602m[8 - i9].m36021p(false);
                    }
                    i9++;
                }
                break;
            case 139:
                for (int i12 = 1; i12 <= 8; i12++) {
                    if (this.f33598i.m114g()) {
                        b bVar = this.f33602m[8 - i12];
                        bVar.m36021p(!bVar.m36016k());
                    }
                }
                break;
            case 140:
                while (i9 <= 8) {
                    if (this.f33598i.m114g()) {
                        this.f33602m[8 - i9].m36017l();
                    }
                    i9++;
                }
                break;
            case 141:
                this.f33598i.m125r(8);
                break;
            case 142:
                break;
            case 143:
                m35994H();
                break;
            case 144:
                if (this.f33603n.m36014i()) {
                    m35989C();
                } else {
                    this.f33598i.m125r(16);
                }
                break;
            case 145:
                if (this.f33603n.m36014i()) {
                    m35990D();
                } else {
                    this.f33598i.m125r(24);
                }
                break;
            case 146:
                if (this.f33603n.m36014i()) {
                    m35991E();
                } else {
                    this.f33598i.m125r(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                AbstractC0172u.m613h("Cea708Decoder", "Invalid C1 command: " + i8);
                break;
            case 151:
                if (this.f33603n.m36014i()) {
                    m35992F();
                } else {
                    this.f33598i.m125r(32);
                }
                break;
            case 152:
            case 153:
            case 154:
            case ModuleDescriptor.MODULE_VERSION /* 155 */:
            case 156:
            case 157:
            case 158:
            case 159:
                int i13 = i8 - 152;
                m36001x(i13);
                if (this.f33607r != i13) {
                    this.f33607r = i13;
                    this.f33603n = this.f33602m[i13];
                }
                break;
        }
    }

    /* JADX INFO: renamed from: v */
    private void m35999v(int i8) {
        if (i8 <= 7) {
            return;
        }
        if (i8 <= 15) {
            this.f33598i.m125r(8);
        } else if (i8 <= 23) {
            this.f33598i.m125r(16);
        } else if (i8 <= 31) {
            this.f33598i.m125r(24);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m36000w(int i8) {
        if (i8 <= 135) {
            this.f33598i.m125r(32);
            return;
        }
        if (i8 <= 143) {
            this.f33598i.m125r(40);
        } else if (i8 <= 159) {
            this.f33598i.m125r(2);
            this.f33598i.m125r(this.f33598i.m115h(6) * 8);
        }
    }

    /* JADX INFO: renamed from: x */
    private void m36001x(int i8) {
        b bVar = this.f33602m[i8];
        this.f33598i.m125r(2);
        boolean zM114g = this.f33598i.m114g();
        this.f33598i.m125r(2);
        int iM115h = this.f33598i.m115h(3);
        boolean zM114g2 = this.f33598i.m114g();
        int iM115h2 = this.f33598i.m115h(7);
        int iM115h3 = this.f33598i.m115h(8);
        int iM115h4 = this.f33598i.m115h(4);
        int iM115h5 = this.f33598i.m115h(4);
        this.f33598i.m125r(2);
        this.f33598i.m125r(6);
        this.f33598i.m125r(2);
        bVar.m36013f(zM114g, iM115h, zM114g2, iM115h2, iM115h3, iM115h5, iM115h4, this.f33598i.m115h(3), this.f33598i.m115h(3));
    }

    /* JADX INFO: renamed from: y */
    private void m36002y(int i8) {
        if (i8 == 127) {
            this.f33603n.m36008a((char) 9835);
        } else {
            this.f33603n.m36008a((char) (i8 & 255));
        }
    }

    /* JADX INFO: renamed from: z */
    private void m36003z(int i8) {
        this.f33603n.m36008a((char) (i8 & 255));
    }

    @Override // p455x1.AbstractC7762e, p446w1.InterfaceC7671l
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo35343a(long j8) {
        super.mo35343a(j8);
    }

    @Override // p455x1.AbstractC7762e, p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo2128b() {
        super.mo2128b();
    }

    @Override // p455x1.AbstractC7762e, p046F0.InterfaceC0457g
    public void flush() {
        super.flush();
        this.f33604o = null;
        this.f33605p = null;
        this.f33607r = 0;
        this.f33603n = this.f33602m[0];
        m35994H();
        this.f33606q = null;
    }

    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: h */
    protected InterfaceC7670k mo35964h() {
        List list = this.f33604o;
        this.f33605p = list;
        return new C7763f((List) AbstractC1315o.m5662p(list));
    }

    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: i */
    protected void mo35965i(C7675p c7675p) {
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC1315o.m5662p(c7675p.f1841q);
        this.f33597h.m176g0(byteBuffer.array(), byteBuffer.limit());
        while (this.f33597h.m167b() >= 3) {
            int iM159T = this.f33597h.m159T();
            int i8 = iM159T & 3;
            boolean z8 = (iM159T & 4) == 4;
            byte bM159T = (byte) this.f33597h.m159T();
            byte bM159T2 = (byte) this.f33597h.m159T();
            if (i8 == 2 || i8 == 3) {
                if (z8) {
                    if (i8 == 3) {
                        m35995r();
                        int i9 = (bM159T & 192) >> 6;
                        int i10 = this.f33599j;
                        if (i10 != -1 && i9 != (i10 + 1) % 4) {
                            m35994H();
                            AbstractC0172u.m613h("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f33599j + " current=" + i9);
                        }
                        this.f33599j = i9;
                        int i11 = bM159T & 63;
                        if (i11 == 0) {
                            i11 = 64;
                        }
                        c cVar = new c(i9, i11);
                        this.f33606q = cVar;
                        byte[] bArr = cVar.f33645c;
                        int i12 = cVar.f33646d;
                        cVar.f33646d = i12 + 1;
                        bArr[i12] = bM159T2;
                    } else {
                        AbstractC1315o.m5650d(i8 == 2);
                        c cVar2 = this.f33606q;
                        if (cVar2 == null) {
                            AbstractC0172u.m608c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = cVar2.f33645c;
                            int i13 = cVar2.f33646d;
                            int i14 = i13 + 1;
                            cVar2.f33646d = i14;
                            bArr2[i13] = bM159T;
                            cVar2.f33646d = i13 + 2;
                            bArr2[i14] = bM159T2;
                        }
                    }
                    c cVar3 = this.f33606q;
                    if (cVar3.f33646d == (cVar3.f33644b * 2) - 1) {
                        m35995r();
                    }
                }
            }
        }
    }

    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ C7675p mo2131f() {
        return super.mo2131f();
    }

    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ AbstractC7676q mo2129c() {
        return super.mo2129c();
    }

    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: n */
    protected boolean mo35968n() {
        return this.f33604o != this.f33605p;
    }

    @Override // p455x1.AbstractC7762e
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ void mo2132g(C7675p c7675p) {
        super.mo2132g(c7675p);
    }
}
