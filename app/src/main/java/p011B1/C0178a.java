package p011B1;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p001A0.C0003a;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p446w1.AbstractC7678s;
import p446w1.C7664e;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: B1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0178a implements InterfaceC7679t {

    /* JADX INFO: renamed from: d */
    private static final Pattern f614d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: e */
    private static final Pattern f615e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a */
    private final StringBuilder f616a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    private final ArrayList f617b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final C0118I f618c = new C0118I();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b6  */
    /* JADX INFO: renamed from: d */
    private C0003a m653d(Spanned spanned, String str) {
        C0003a.b bVarM18o = new C0003a.b().m18o(spanned);
        if (str == null) {
            return bVarM18o.m4a();
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    bVarM18o.m15l(1);
                } else {
                    bVarM18o.m15l(0);
                }
                break;
            case -685620679:
                str.equals("{\\an2}");
                bVarM18o.m15l(1);
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    bVarM18o.m15l(1);
                } else {
                    bVarM18o.m15l(2);
                }
                break;
            case -685620617:
                if (!str.equals("{\\an4}")) {
                    bVarM18o.m15l(1);
                } else {
                    bVarM18o.m15l(0);
                }
                break;
            case -685620586:
                str.equals("{\\an5}");
                bVarM18o.m15l(1);
                break;
            case -685620555:
                if (!str.equals("{\\an6}")) {
                    bVarM18o.m15l(1);
                } else {
                    bVarM18o.m15l(2);
                }
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    bVarM18o.m15l(1);
                } else {
                    bVarM18o.m15l(0);
                }
                break;
            case -685620493:
                str.equals("{\\an8}");
                bVarM18o.m15l(1);
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    bVarM18o.m15l(1);
                } else {
                    bVarM18o.m15l(2);
                }
                break;
            default:
                bVarM18o.m15l(1);
                break;
        }
        switch (str.hashCode()) {
            case -685620710:
                if (!str.equals("{\\an1}")) {
                    bVarM18o.m12i(1);
                } else {
                    bVarM18o.m12i(2);
                }
                break;
            case -685620679:
                if (!str.equals("{\\an2}")) {
                    bVarM18o.m12i(1);
                } else {
                    bVarM18o.m12i(2);
                }
                break;
            case -685620648:
                if (!str.equals("{\\an3}")) {
                    bVarM18o.m12i(1);
                } else {
                    bVarM18o.m12i(2);
                }
                break;
            case -685620617:
                str.equals("{\\an4}");
                bVarM18o.m12i(1);
                break;
            case -685620586:
                str.equals("{\\an5}");
                bVarM18o.m12i(1);
                break;
            case -685620555:
                str.equals("{\\an6}");
                bVarM18o.m12i(1);
                break;
            case -685620524:
                if (!str.equals("{\\an7}")) {
                    bVarM18o.m12i(1);
                } else {
                    bVarM18o.m12i(0);
                }
                break;
            case -685620493:
                if (!str.equals("{\\an8}")) {
                    bVarM18o.m12i(1);
                } else {
                    bVarM18o.m12i(0);
                }
                break;
            case -685620462:
                if (!str.equals("{\\an9}")) {
                    bVarM18o.m12i(1);
                } else {
                    bVarM18o.m12i(0);
                }
                break;
            default:
                bVarM18o.m12i(1);
                break;
        }
        return bVarM18o.m14k(m655f(bVarM18o.m7d())).m11h(m655f(bVarM18o.m6c()), 0).m4a();
    }

    /* JADX INFO: renamed from: e */
    private Charset m654e(C0118I c0118i) {
        Charset charsetM171d0 = c0118i.m171d0();
        return charsetM171d0 != null ? charsetM171d0 : StandardCharsets.UTF_8;
    }

    /* JADX INFO: renamed from: f */
    public static float m655f(int i8) {
        if (i8 == 0) {
            return 0.08f;
        }
        if (i8 == 1) {
            return 0.5f;
        }
        if (i8 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: g */
    private static long m656g(Matcher matcher, int i8) {
        String strGroup = matcher.group(i8 + 1);
        long j8 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) AbstractC1315o.m5662p(matcher.group(i8 + 2))) * 60000) + (Long.parseLong((String) AbstractC1315o.m5662p(matcher.group(i8 + 3))) * 1000);
        String strGroup2 = matcher.group(i8 + 4);
        if (strGroup2 != null) {
            j8 += Long.parseLong(strGroup2);
        }
        return j8 * 1000;
    }

    /* JADX INFO: renamed from: h */
    private String m657h(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = f615e.matcher(strTrim);
        int i8 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i8;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i8 += length;
        }
        return sb.toString();
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC7670k mo51a(byte[] bArr, int i8, int i9) {
        return AbstractC7678s.m35355a(this, bArr, i8, i9);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: b */
    public void mo52b(byte[] bArr, int i8, int i9, InterfaceC7679t.b bVar, InterfaceC0157l interfaceC0157l) {
        int i10;
        long j8;
        String str;
        this.f618c.m176g0(bArr, i8 + i9);
        this.f618c.m179i0(i8);
        Charset charsetM654e = m654e(this.f618c);
        long j9 = -9223372036854775807L;
        ArrayList arrayList = (bVar.f32966a == -9223372036854775807L || !bVar.f32967b) ? null : new ArrayList();
        while (true) {
            String strM145F = this.f618c.m145F(charsetM654e);
            i10 = 0;
            if (strM145F == null) {
                break;
            }
            if (!strM145F.isEmpty()) {
                try {
                    Integer.parseInt(strM145F);
                    String strM145F2 = this.f618c.m145F(charsetM654e);
                    if (strM145F2 == null) {
                        AbstractC0172u.m613h("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f614d.matcher(strM145F2);
                    if (matcher.matches()) {
                        long jM656g = m656g(matcher, 1);
                        long jM656g2 = m656g(matcher, 6);
                        this.f616a.setLength(0);
                        this.f617b.clear();
                        String strM145F3 = this.f618c.m145F(charsetM654e);
                        while (!TextUtils.isEmpty(strM145F3)) {
                            if (this.f616a.length() > 0) {
                                this.f616a.append("<br>");
                            }
                            this.f616a.append(m657h(strM145F3, this.f617b));
                            strM145F3 = this.f618c.m145F(charsetM654e);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f616a.toString());
                        while (true) {
                            if (i10 >= this.f617b.size()) {
                                str = null;
                                break;
                            }
                            str = (String) this.f617b.get(i10);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                        j8 = j9;
                        long j10 = bVar.f32966a;
                        if (j10 == j8 || jM656g2 >= j10) {
                            interfaceC0157l.accept(new C7664e(AbstractC1451w.m6716C(m653d(spannedFromHtml, str)), jM656g, jM656g2 - jM656g));
                        } else if (arrayList != null) {
                            arrayList.add(new C7664e(AbstractC1451w.m6716C(m653d(spannedFromHtml, str)), jM656g, jM656g2 - jM656g));
                        }
                    } else {
                        j8 = j9;
                        AbstractC0172u.m613h("SubripParser", "Skipping invalid timing: " + strM145F2);
                    }
                    j9 = j8;
                } catch (NumberFormatException unused) {
                    j8 = j9;
                    AbstractC0172u.m613h("SubripParser", "Skipping invalid index: " + strM145F);
                }
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                interfaceC0157l.accept((C7664e) obj);
            }
        }
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: c */
    public int mo53c() {
        return 1;
    }

    @Override // p446w1.InterfaceC7679t
    public /* synthetic */ void reset() {
        AbstractC7678s.m35356b(this);
    }
}
