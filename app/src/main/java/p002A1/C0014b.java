package p002A1;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.s0und.s0undtv.model.AppRelease;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joda.time.DateTimeConstants;
import p001A0.C0003a;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p086J4.AbstractC1303c;
import p086J4.AbstractC1315o;
import p446w1.AbstractC7678s;
import p446w1.C7664e;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: A1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0014b implements InterfaceC7679t {

    /* JADX INFO: renamed from: g */
    private static final Pattern f104g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a */
    private final boolean f105a;

    /* JADX INFO: renamed from: b */
    private final C0013a f106b;

    /* JADX INFO: renamed from: d */
    private Map f108d;

    /* JADX INFO: renamed from: e */
    private float f109e = -3.4028235E38f;

    /* JADX INFO: renamed from: f */
    private float f110f = -3.4028235E38f;

    /* JADX INFO: renamed from: c */
    private final C0118I f107c = new C0118I();

    public C0014b(List list) {
        if (list == null || list.isEmpty()) {
            this.f105a = false;
            this.f106b = null;
            return;
        }
        this.f105a = true;
        String strM334H = AbstractC0144e0.m334H((byte[]) list.get(0));
        AbstractC1315o.m5650d(strM334H.startsWith("Format:"));
        this.f106b = (C0013a) AbstractC1315o.m5662p(C0013a.m37a(strM334H));
        m44j(new C0118I((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: d */
    private static int m38d(long j8, List list, List list2) {
        int i8;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i8 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j8) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j8) {
                i8 = size + 1;
                break;
            }
            size--;
        }
        list.add(i8, Long.valueOf(j8));
        list2.add(i8, i8 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i8 - 1)));
        return i8;
    }

    /* JADX INFO: renamed from: e */
    private static float m39e(int i8) {
        if (i8 == 0) {
            return 0.05f;
        }
        if (i8 != 1) {
            return i8 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX INFO: renamed from: f */
    private static C0003a m40f(String str, int i8, C0015c c0015c, C0015c.b bVar, float f9, float f10) {
        SpannableString spannableString = new SpannableString(str);
        C0003a.b bVarM23t = new C0003a.b().m18o(spannableString).m23t(i8);
        if (c0015c != null) {
            if (c0015c.f113c != null) {
                spannableString.setSpan(new ForegroundColorSpan(c0015c.f113c.intValue()), 0, spannableString.length(), 33);
            }
            if (c0015c.f120j == 3 && c0015c.f114d != null) {
                spannableString.setSpan(new BackgroundColorSpan(c0015c.f114d.intValue()), 0, spannableString.length(), 33);
            }
            float f11 = c0015c.f115e;
            if (f11 != -3.4028235E38f && f10 != -3.4028235E38f) {
                bVarM23t.m20q(f11 / f10, 1);
            }
            boolean z8 = c0015c.f116f;
            if (z8 && c0015c.f117g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z8) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (c0015c.f117g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (c0015c.f118h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (c0015c.f119i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i9 = bVar.f136a;
        if (i9 == -1) {
            i9 = c0015c != null ? c0015c.f112b : -1;
        }
        bVarM23t.m19p(m50p(i9)).m15l(m49o(i9)).m12i(m48n(i9));
        PointF pointF = bVar.f137b;
        if (pointF == null || f10 == -3.4028235E38f || f9 == -3.4028235E38f) {
            bVarM23t.m14k(m39e(bVarM23t.m7d()));
            bVarM23t.m11h(m39e(bVarM23t.m6c()), 0);
        } else {
            bVarM23t.m14k(pointF.x / f9);
            bVarM23t.m11h(bVar.f137b.y / f10, 0);
        }
        return bVarM23t.m4a();
    }

    /* JADX INFO: renamed from: g */
    private Charset m41g(C0118I c0118i) {
        Charset charsetM171d0 = c0118i.m171d0();
        return charsetM171d0 != null ? charsetM171d0 : StandardCharsets.UTF_8;
    }

    /* JADX INFO: renamed from: h */
    private void m42h(String str, C0013a c0013a, List list, List list2) {
        int i8;
        int i9;
        AbstractC1315o.m5650d(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", c0013a.f103f);
        if (strArrSplit.length != c0013a.f103f) {
            AbstractC0172u.m613h("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        int i10 = c0013a.f98a;
        if (i10 != -1) {
            try {
                i8 = Integer.parseInt(strArrSplit[i10].trim());
            } catch (RuntimeException unused) {
                AbstractC0172u.m613h("SsaParser", "Fail to parse layer: " + strArrSplit[c0013a.f98a]);
                i8 = 0;
            }
        } else {
            i8 = 0;
        }
        int i11 = i8;
        long jM47m = m47m(strArrSplit[c0013a.f99b]);
        if (jM47m == -9223372036854775807L) {
            AbstractC0172u.m613h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long jM47m2 = m47m(strArrSplit[c0013a.f100c]);
        if (jM47m2 == -9223372036854775807L || jM47m2 <= jM47m) {
            AbstractC0172u.m613h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.f108d;
        C0015c c0015c = (map == null || (i9 = c0013a.f101d) == -1) ? null : (C0015c) map.get(strArrSplit[i9].trim());
        String str2 = strArrSplit[c0013a.f102e];
        C0003a c0003aM40f = m40f(C0015c.b.m67d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), i11, c0015c, C0015c.b.m65b(str2), this.f109e, this.f110f);
        int iM38d = m38d(jM47m2, list2, list);
        for (int iM38d2 = m38d(jM47m, list2, list); iM38d2 < iM38d; iM38d2++) {
            ((List) list.get(iM38d2)).add(c0003aM40f);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m43i(C0118I c0118i, List list, List list2, Charset charset) {
        C0013a c0013aM37a = this.f105a ? this.f106b : null;
        while (true) {
            String strM145F = c0118i.m145F(charset);
            if (strM145F == null) {
                return;
            }
            if (strM145F.startsWith("Format:")) {
                c0013aM37a = C0013a.m37a(strM145F);
            } else if (strM145F.startsWith("Dialogue:")) {
                if (c0013aM37a == null) {
                    AbstractC0172u.m613h("SsaParser", "Skipping dialogue line before complete format: " + strM145F);
                } else {
                    m42h(strM145F, c0013aM37a, list, list2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m44j(C0118I c0118i, Charset charset) {
        while (true) {
            String strM145F = c0118i.m145F(charset);
            if (strM145F == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM145F)) {
                m45k(c0118i, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM145F)) {
                this.f108d = m46l(c0118i, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strM145F)) {
                AbstractC0172u.m611f("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM145F)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m45k(C0118I c0118i, Charset charset) {
        while (true) {
            String strM145F = c0118i.m145F(charset);
            if (strM145F == null) {
                return;
            }
            if (c0118i.m167b() != 0 && c0118i.m184q(charset) == 91) {
                return;
            }
            String[] strArrSplit = strM145F.split(":");
            if (strArrSplit.length == 2) {
                String strM5596f = AbstractC1303c.m5596f(strArrSplit[0].trim());
                strM5596f.getClass();
                if (strM5596f.equals("playresx")) {
                    this.f109e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strM5596f.equals("playresy")) {
                    try {
                        this.f110f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private static Map m46l(C0118I c0118i, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0015c.a aVarM63a = null;
        while (true) {
            String strM145F = c0118i.m145F(charset);
            if (strM145F == null || (c0118i.m167b() != 0 && c0118i.m184q(charset) == 91)) {
                break;
            }
            if (strM145F.startsWith("Format:")) {
                aVarM63a = C0015c.a.m63a(strM145F);
            } else if (strM145F.startsWith("Style:")) {
                if (aVarM63a == null) {
                    AbstractC0172u.m613h("SsaParser", "Skipping 'Style:' line before 'Format:' line: " + strM145F);
                } else {
                    C0015c c0015cM55b = C0015c.m55b(strM145F, aVarM63a);
                    if (c0015cM55b != null) {
                        linkedHashMap.put(c0015cM55b.f111a, c0015cM55b);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: m */
    private static long m47m(String str) {
        Matcher matcher = f104g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) AbstractC0144e0.m396i(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) AbstractC0144e0.m396i(matcher.group(2))) * 60000000) + (Long.parseLong((String) AbstractC0144e0.m396i(matcher.group(3))) * 1000000) + (Long.parseLong((String) AbstractC0144e0.m396i(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: n */
    private static int m48n(int i8) {
        switch (i8) {
            case AppRelease.NO_UPDATE /* -1 */:
                return Integer.MIN_VALUE;
            case 0:
            default:
                AbstractC0172u.m613h("SsaParser", "Unknown alignment: " + i8);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return 0;
        }
    }

    /* JADX INFO: renamed from: o */
    private static int m49o(int i8) {
        switch (i8) {
            case AppRelease.NO_UPDATE /* -1 */:
                return Integer.MIN_VALUE;
            case 0:
            default:
                AbstractC0172u.m613h("SsaParser", "Unknown alignment: " + i8);
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return 2;
        }
    }

    /* JADX INFO: renamed from: p */
    private static Layout.Alignment m50p(int i8) {
        switch (i8) {
            case AppRelease.NO_UPDATE /* -1 */:
                return null;
            case 0:
            default:
                AbstractC0172u.m613h("SsaParser", "Unknown alignment: " + i8);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC7670k mo51a(byte[] bArr, int i8, int i9) {
        return AbstractC7678s.m35355a(this, bArr, i8, i9);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: b */
    public void mo52b(byte[] bArr, int i8, int i9, InterfaceC7679t.b bVar, InterfaceC0157l interfaceC0157l) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f107c.m176g0(bArr, i8 + i9);
        this.f107c.m179i0(i8);
        Charset charsetM41g = m41g(this.f107c);
        if (!this.f105a) {
            m44j(this.f107c, charsetM41g);
        }
        m43i(this.f107c, arrayList, arrayList2, charsetM41g);
        ArrayList arrayList3 = (bVar.f32966a == -9223372036854775807L || !bVar.f32967b) ? null : new ArrayList();
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            List list = (List) arrayList.get(i11);
            if (!list.isEmpty() || i11 == 0) {
                if (i11 == arrayList.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = ((Long) arrayList2.get(i11)).longValue();
                long jLongValue2 = ((Long) arrayList2.get(i11 + 1)).longValue();
                C7664e c7664e = new C7664e(list, jLongValue, jLongValue2 - jLongValue);
                long j8 = bVar.f32966a;
                if (j8 == -9223372036854775807L || jLongValue2 >= j8) {
                    interfaceC0157l.accept(c7664e);
                } else if (arrayList3 != null) {
                    arrayList3.add(c7664e);
                }
            }
        }
        if (arrayList3 != null) {
            int size = arrayList3.size();
            while (i10 < size) {
                Object obj = arrayList3.get(i10);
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
