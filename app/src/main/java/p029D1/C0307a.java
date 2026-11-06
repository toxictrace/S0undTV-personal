package p029D1;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import p001A0.C0003a;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p446w1.AbstractC7678s;
import p446w1.C7664e;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: D1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0307a implements InterfaceC7679t {

    /* JADX INFO: renamed from: a */
    private final C0118I f1177a = new C0118I();

    /* JADX INFO: renamed from: b */
    private final boolean f1178b;

    /* JADX INFO: renamed from: c */
    private final int f1179c;

    /* JADX INFO: renamed from: d */
    private final int f1180d;

    /* JADX INFO: renamed from: e */
    private final String f1181e;

    /* JADX INFO: renamed from: f */
    private final float f1182f;

    /* JADX INFO: renamed from: g */
    private final int f1183g;

    public C0307a(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f1179c = 0;
            this.f1180d = -1;
            this.f1181e = "sans-serif";
            this.f1178b = false;
            this.f1182f = 0.85f;
            this.f1183g = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f1179c = bArr[24];
        this.f1180d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f1181e = "Serif".equals(AbstractC0144e0.m336I(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i8 = bArr[25] * 20;
        this.f1183g = i8;
        boolean z8 = (bArr[0] & 32) != 0;
        this.f1178b = z8;
        if (z8) {
            this.f1182f = AbstractC0144e0.m414o(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i8, 0.0f, 0.95f);
        } else {
            this.f1182f = 0.85f;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m1292d(C0118I c0118i, SpannableStringBuilder spannableStringBuilder) {
        AbstractC1315o.m5650d(c0118i.m167b() >= 12);
        int iM168b0 = c0118i.m168b0();
        int iM168b1 = c0118i.m168b0();
        c0118i.m180j0(2);
        int iM159T = c0118i.m159T();
        c0118i.m180j0(1);
        int iM142C = c0118i.m142C();
        if (iM168b1 > spannableStringBuilder.length()) {
            AbstractC0172u.m613h("Tx3gParser", "Truncating styl end (" + iM168b1 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iM168b1 = spannableStringBuilder.length();
        }
        int i8 = iM168b1;
        if (iM168b0 < i8) {
            m1294f(spannableStringBuilder, iM159T, this.f1179c, iM168b0, i8, 0);
            m1293e(spannableStringBuilder, iM142C, this.f1180d, iM168b0, i8, 0);
            return;
        }
        AbstractC0172u.m613h("Tx3gParser", "Ignoring styl with start (" + iM168b0 + ") >= end (" + i8 + ").");
    }

    /* JADX INFO: renamed from: e */
    private static void m1293e(SpannableStringBuilder spannableStringBuilder, int i8, int i9, int i10, int i11, int i12) {
        if (i8 != i9) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i8 >>> 8) | ((i8 & 255) << 24)), i10, i11, i12 | 33);
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m1294f(SpannableStringBuilder spannableStringBuilder, int i8, int i9, int i10, int i11, int i12) {
        if (i8 != i9) {
            int i13 = i12 | 33;
            boolean z8 = (i8 & 1) != 0;
            boolean z9 = (i8 & 2) != 0;
            if (z8) {
                if (z9) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i10, i11, i13);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i10, i11, i13);
                }
            } else if (z9) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, i13);
            }
            boolean z10 = (i8 & 4) != 0;
            if (z10) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, i13);
            }
            if (z10 || z8 || z9) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i10, i11, i13);
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m1295g(SpannableStringBuilder spannableStringBuilder, String str, int i8, int i9) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i8, i9, 16711713);
        }
    }

    /* JADX INFO: renamed from: h */
    private static String m1296h(C0118I c0118i) {
        AbstractC1315o.m5650d(c0118i.m167b() >= 2);
        int iM168b0 = c0118i.m168b0();
        if (iM168b0 == 0) {
            return "";
        }
        int iM177h = c0118i.m177h();
        Charset charsetM171d0 = c0118i.m171d0();
        int iM177h2 = iM168b0 - (c0118i.m177h() - iM177h);
        if (charsetM171d0 == null) {
            charsetM171d0 = StandardCharsets.UTF_8;
        }
        return c0118i.m157R(iM177h2, charsetM171d0);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC7670k mo51a(byte[] bArr, int i8, int i9) {
        return AbstractC7678s.m35355a(this, bArr, i8, i9);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: b */
    public void mo52b(byte[] bArr, int i8, int i9, InterfaceC7679t.b bVar, InterfaceC0157l interfaceC0157l) {
        this.f1177a.m176g0(bArr, i9 + i8);
        this.f1177a.m179i0(i8);
        String strM1296h = m1296h(this.f1177a);
        if (strM1296h.isEmpty()) {
            interfaceC0157l.accept(new C7664e(AbstractC1451w.m6715B(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM1296h);
        m1294f(spannableStringBuilder, this.f1179c, 0, 0, spannableStringBuilder.length(), 16711680);
        m1293e(spannableStringBuilder, this.f1180d, -1, 0, spannableStringBuilder.length(), 16711680);
        m1295g(spannableStringBuilder, this.f1181e, 0, spannableStringBuilder.length());
        float fM414o = this.f1182f;
        while (this.f1177a.m167b() >= 8) {
            int iM177h = this.f1177a.m177h();
            int iM142C = this.f1177a.m142C();
            int iM142C2 = this.f1177a.m142C();
            if (iM142C2 == 1937013100) {
                AbstractC1315o.m5650d(this.f1177a.m167b() >= 2);
                int iM168b0 = this.f1177a.m168b0();
                for (int i10 = 0; i10 < iM168b0; i10++) {
                    m1292d(this.f1177a, spannableStringBuilder);
                }
            } else if (iM142C2 == 1952608120 && this.f1178b) {
                AbstractC1315o.m5650d(this.f1177a.m167b() >= 2);
                fM414o = AbstractC0144e0.m414o(this.f1177a.m168b0() / this.f1183g, 0.0f, 0.95f);
            }
            this.f1177a.m179i0(iM177h + iM142C);
        }
        interfaceC0157l.accept(new C7664e(AbstractC1451w.m6716C(new C0003a.b().m18o(spannableStringBuilder).m11h(fM414o, 0).m12i(0).m4a()), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: c */
    public int mo53c() {
        return 2;
    }

    @Override // p446w1.InterfaceC7679t
    public /* synthetic */ void reset() {
        AbstractC7678s.m35356b(this);
    }
}
