package p122N4;

import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Map;
import p086J4.AbstractC1303c;
import p086J4.AbstractC1304d;
import p086J4.AbstractC1311k;
import p086J4.AbstractC1312l;
import p086J4.C1308h;
import p086J4.InterfaceC1306f;
import p095K4.AbstractC1395A;
import p095K4.AbstractC1403I;
import p095K4.AbstractC1407M;
import p095K4.C1452x;

/* JADX INFO: renamed from: N4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1753c {

    /* JADX INFO: renamed from: a */
    private final String f7756a;

    /* JADX INFO: renamed from: b */
    private final String f7757b;

    /* JADX INFO: renamed from: c */
    private final C1452x f7758c;

    /* JADX INFO: renamed from: d */
    private String f7759d;

    /* JADX INFO: renamed from: e */
    private int f7760e;

    /* JADX INFO: renamed from: f */
    private AbstractC1312l f7761f;

    /* JADX INFO: renamed from: g */
    private static final C1452x f7698g = C1452x.m6743x("charset", AbstractC1303c.m5596f(StandardCharsets.UTF_8.name()));

    /* JADX INFO: renamed from: h */
    private static final AbstractC1304d f7701h = AbstractC1304d.m5601f().mo5609b(AbstractC1304d.m5605l().mo5616p()).mo5609b(AbstractC1304d.m5604k(' ')).mo5609b(AbstractC1304d.m5607r("()<>@,;:\\\"/[]?="));

    /* JADX INFO: renamed from: i */
    private static final AbstractC1304d f7704i = AbstractC1304d.m5601f().mo5609b(AbstractC1304d.m5607r("\"\\\r"));

    /* JADX INFO: renamed from: j */
    private static final AbstractC1304d f7707j = AbstractC1304d.m5600d(" \t\r\n");

    /* JADX INFO: renamed from: k */
    private static final Map f7710k = AbstractC1403I.m6435j();

    /* JADX INFO: renamed from: l */
    public static final C1753c f7713l = m8357d("*", "*");

    /* JADX INFO: renamed from: m */
    public static final C1753c f7716m = m8357d("text", "*");

    /* JADX INFO: renamed from: n */
    public static final C1753c f7719n = m8357d("image", "*");

    /* JADX INFO: renamed from: o */
    public static final C1753c f7722o = m8357d("audio", "*");

    /* JADX INFO: renamed from: p */
    public static final C1753c f7725p = m8357d("video", "*");

    /* JADX INFO: renamed from: q */
    public static final C1753c f7728q = m8357d("application", "*");

    /* JADX INFO: renamed from: r */
    public static final C1753c f7731r = m8357d("font", "*");

    /* JADX INFO: renamed from: s */
    public static final C1753c f7734s = m8358e("text", "cache-manifest");

    /* JADX INFO: renamed from: t */
    public static final C1753c f7737t = m8358e("text", "css");

    /* JADX INFO: renamed from: u */
    public static final C1753c f7740u = m8358e("text", "csv");

    /* JADX INFO: renamed from: v */
    public static final C1753c f7743v = m8358e("text", "html");

    /* JADX INFO: renamed from: w */
    public static final C1753c f7746w = m8358e("text", "calendar");

    /* JADX INFO: renamed from: x */
    public static final C1753c f7749x = m8358e("text", "markdown");

    /* JADX INFO: renamed from: y */
    public static final C1753c f7752y = m8358e("text", "plain");

    /* JADX INFO: renamed from: z */
    public static final C1753c f7754z = m8358e("text", "javascript");

    /* JADX INFO: renamed from: A */
    public static final C1753c f7634A = m8358e("text", "tab-separated-values");

    /* JADX INFO: renamed from: B */
    public static final C1753c f7636B = m8358e("text", "vcard");

    /* JADX INFO: renamed from: C */
    public static final C1753c f7638C = m8358e("text", "vnd.wap.wml");

    /* JADX INFO: renamed from: D */
    public static final C1753c f7640D = m8358e("text", "xml");

    /* JADX INFO: renamed from: E */
    public static final C1753c f7642E = m8358e("text", "vtt");

    /* JADX INFO: renamed from: F */
    public static final C1753c f7644F = m8357d("image", "bmp");

    /* JADX INFO: renamed from: G */
    public static final C1753c f7646G = m8357d("image", "x-canon-crw");

    /* JADX INFO: renamed from: H */
    public static final C1753c f7648H = m8357d("image", "gif");

    /* JADX INFO: renamed from: I */
    public static final C1753c f7650I = m8357d("image", "vnd.microsoft.icon");

    /* JADX INFO: renamed from: J */
    public static final C1753c f7652J = m8357d("image", "jpeg");

    /* JADX INFO: renamed from: K */
    public static final C1753c f7654K = m8357d("image", "png");

    /* JADX INFO: renamed from: L */
    public static final C1753c f7656L = m8357d("image", "vnd.adobe.photoshop");

    /* JADX INFO: renamed from: M */
    public static final C1753c f7658M = m8358e("image", "svg+xml");

    /* JADX INFO: renamed from: N */
    public static final C1753c f7660N = m8357d("image", "tiff");

    /* JADX INFO: renamed from: O */
    public static final C1753c f7662O = m8357d("image", "webp");

    /* JADX INFO: renamed from: P */
    public static final C1753c f7664P = m8357d("image", "heif");

    /* JADX INFO: renamed from: Q */
    public static final C1753c f7666Q = m8357d("image", "jp2");

    /* JADX INFO: renamed from: R */
    public static final C1753c f7668R = m8357d("audio", "mp4");

    /* JADX INFO: renamed from: S */
    public static final C1753c f7670S = m8357d("audio", "mpeg");

    /* JADX INFO: renamed from: T */
    public static final C1753c f7672T = m8357d("audio", "ogg");

    /* JADX INFO: renamed from: U */
    public static final C1753c f7674U = m8357d("audio", "webm");

    /* JADX INFO: renamed from: V */
    public static final C1753c f7676V = m8357d("audio", "l16");

    /* JADX INFO: renamed from: W */
    public static final C1753c f7678W = m8357d("audio", "l24");

    /* JADX INFO: renamed from: X */
    public static final C1753c f7680X = m8357d("audio", "basic");

    /* JADX INFO: renamed from: Y */
    public static final C1753c f7682Y = m8357d("audio", "aac");

    /* JADX INFO: renamed from: Z */
    public static final C1753c f7684Z = m8357d("audio", "vorbis");

    /* JADX INFO: renamed from: a0 */
    public static final C1753c f7686a0 = m8357d("audio", "x-ms-wma");

    /* JADX INFO: renamed from: b0 */
    public static final C1753c f7688b0 = m8357d("audio", "x-ms-wax");

    /* JADX INFO: renamed from: c0 */
    public static final C1753c f7690c0 = m8357d("audio", "vnd.rn-realaudio");

    /* JADX INFO: renamed from: d0 */
    public static final C1753c f7692d0 = m8357d("audio", "vnd.wave");

    /* JADX INFO: renamed from: e0 */
    public static final C1753c f7694e0 = m8357d("video", "mp4");

    /* JADX INFO: renamed from: f0 */
    public static final C1753c f7696f0 = m8357d("video", "mpeg");

    /* JADX INFO: renamed from: g0 */
    public static final C1753c f7699g0 = m8357d("video", "ogg");

    /* JADX INFO: renamed from: h0 */
    public static final C1753c f7702h0 = m8357d("video", "quicktime");

    /* JADX INFO: renamed from: i0 */
    public static final C1753c f7705i0 = m8357d("video", "webm");

    /* JADX INFO: renamed from: j0 */
    public static final C1753c f7708j0 = m8357d("video", "x-ms-wmv");

    /* JADX INFO: renamed from: k0 */
    public static final C1753c f7711k0 = m8357d("video", "x-flv");

    /* JADX INFO: renamed from: l0 */
    public static final C1753c f7714l0 = m8357d("video", "3gpp");

    /* JADX INFO: renamed from: m0 */
    public static final C1753c f7717m0 = m8357d("video", "3gpp2");

    /* JADX INFO: renamed from: n0 */
    public static final C1753c f7720n0 = m8358e("application", "xml");

    /* JADX INFO: renamed from: o0 */
    public static final C1753c f7723o0 = m8358e("application", "atom+xml");

    /* JADX INFO: renamed from: p0 */
    public static final C1753c f7726p0 = m8357d("application", "x-bzip2");

    /* JADX INFO: renamed from: q0 */
    public static final C1753c f7729q0 = m8358e("application", "dart");

    /* JADX INFO: renamed from: r0 */
    public static final C1753c f7732r0 = m8357d("application", "vnd.apple.pkpass");

    /* JADX INFO: renamed from: s0 */
    public static final C1753c f7735s0 = m8357d("application", "vnd.ms-fontobject");

    /* JADX INFO: renamed from: t0 */
    public static final C1753c f7738t0 = m8357d("application", "epub+zip");

    /* JADX INFO: renamed from: u0 */
    public static final C1753c f7741u0 = m8357d("application", "x-www-form-urlencoded");

    /* JADX INFO: renamed from: v0 */
    public static final C1753c f7744v0 = m8357d("application", "pkcs12");

    /* JADX INFO: renamed from: w0 */
    public static final C1753c f7747w0 = m8357d("application", "binary");

    /* JADX INFO: renamed from: x0 */
    public static final C1753c f7750x0 = m8357d("application", "geo+json");

    /* JADX INFO: renamed from: y0 */
    public static final C1753c f7753y0 = m8357d("application", "x-gzip");

    /* JADX INFO: renamed from: z0 */
    public static final C1753c f7755z0 = m8357d("application", "hal+json");

    /* JADX INFO: renamed from: A0 */
    public static final C1753c f7635A0 = m8358e("application", "javascript");

    /* JADX INFO: renamed from: B0 */
    public static final C1753c f7637B0 = m8357d("application", "jose");

    /* JADX INFO: renamed from: C0 */
    public static final C1753c f7639C0 = m8357d("application", "jose+json");

    /* JADX INFO: renamed from: D0 */
    public static final C1753c f7641D0 = m8358e("application", "json");

    /* JADX INFO: renamed from: E0 */
    public static final C1753c f7643E0 = m8357d("application", "jwt");

    /* JADX INFO: renamed from: F0 */
    public static final C1753c f7645F0 = m8358e("application", "manifest+json");

    /* JADX INFO: renamed from: G0 */
    public static final C1753c f7647G0 = m8357d("application", "vnd.google-earth.kml+xml");

    /* JADX INFO: renamed from: H0 */
    public static final C1753c f7649H0 = m8357d("application", "vnd.google-earth.kmz");

    /* JADX INFO: renamed from: I0 */
    public static final C1753c f7651I0 = m8357d("application", "mbox");

    /* JADX INFO: renamed from: J0 */
    public static final C1753c f7653J0 = m8357d("application", "x-apple-aspen-config");

    /* JADX INFO: renamed from: K0 */
    public static final C1753c f7655K0 = m8357d("application", "vnd.ms-excel");

    /* JADX INFO: renamed from: L0 */
    public static final C1753c f7657L0 = m8357d("application", "vnd.ms-outlook");

    /* JADX INFO: renamed from: M0 */
    public static final C1753c f7659M0 = m8357d("application", "vnd.ms-powerpoint");

    /* JADX INFO: renamed from: N0 */
    public static final C1753c f7661N0 = m8357d("application", "msword");

    /* JADX INFO: renamed from: O0 */
    public static final C1753c f7663O0 = m8357d("application", "dash+xml");

    /* JADX INFO: renamed from: P0 */
    public static final C1753c f7665P0 = m8357d("application", "wasm");

    /* JADX INFO: renamed from: Q0 */
    public static final C1753c f7667Q0 = m8357d("application", "x-nacl");

    /* JADX INFO: renamed from: R0 */
    public static final C1753c f7669R0 = m8357d("application", "x-pnacl");

    /* JADX INFO: renamed from: S0 */
    public static final C1753c f7671S0 = m8357d("application", "octet-stream");

    /* JADX INFO: renamed from: T0 */
    public static final C1753c f7673T0 = m8357d("application", "ogg");

    /* JADX INFO: renamed from: U0 */
    public static final C1753c f7675U0 = m8357d("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");

    /* JADX INFO: renamed from: V0 */
    public static final C1753c f7677V0 = m8357d("application", "vnd.openxmlformats-officedocument.presentationml.presentation");

    /* JADX INFO: renamed from: W0 */
    public static final C1753c f7679W0 = m8357d("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");

    /* JADX INFO: renamed from: X0 */
    public static final C1753c f7681X0 = m8357d("application", "vnd.oasis.opendocument.graphics");

    /* JADX INFO: renamed from: Y0 */
    public static final C1753c f7683Y0 = m8357d("application", "vnd.oasis.opendocument.presentation");

    /* JADX INFO: renamed from: Z0 */
    public static final C1753c f7685Z0 = m8357d("application", "vnd.oasis.opendocument.spreadsheet");

    /* JADX INFO: renamed from: a1 */
    public static final C1753c f7687a1 = m8357d("application", "vnd.oasis.opendocument.text");

    /* JADX INFO: renamed from: b1 */
    public static final C1753c f7689b1 = m8358e("application", "opensearchdescription+xml");

    /* JADX INFO: renamed from: c1 */
    public static final C1753c f7691c1 = m8357d("application", "pdf");

    /* JADX INFO: renamed from: d1 */
    public static final C1753c f7693d1 = m8357d("application", "postscript");

    /* JADX INFO: renamed from: e1 */
    public static final C1753c f7695e1 = m8357d("application", "protobuf");

    /* JADX INFO: renamed from: f1 */
    public static final C1753c f7697f1 = m8358e("application", "rdf+xml");

    /* JADX INFO: renamed from: g1 */
    public static final C1753c f7700g1 = m8358e("application", "rtf");

    /* JADX INFO: renamed from: h1 */
    public static final C1753c f7703h1 = m8357d("application", "font-sfnt");

    /* JADX INFO: renamed from: i1 */
    public static final C1753c f7706i1 = m8357d("application", "x-shockwave-flash");

    /* JADX INFO: renamed from: j1 */
    public static final C1753c f7709j1 = m8357d("application", "vnd.sketchup.skp");

    /* JADX INFO: renamed from: k1 */
    public static final C1753c f7712k1 = m8358e("application", "soap+xml");

    /* JADX INFO: renamed from: l1 */
    public static final C1753c f7715l1 = m8357d("application", "x-tar");

    /* JADX INFO: renamed from: m1 */
    public static final C1753c f7718m1 = m8357d("application", "font-woff");

    /* JADX INFO: renamed from: n1 */
    public static final C1753c f7721n1 = m8357d("application", "font-woff2");

    /* JADX INFO: renamed from: o1 */
    public static final C1753c f7724o1 = m8358e("application", "xhtml+xml");

    /* JADX INFO: renamed from: p1 */
    public static final C1753c f7727p1 = m8358e("application", "xrd+xml");

    /* JADX INFO: renamed from: q1 */
    public static final C1753c f7730q1 = m8357d("application", "zip");

    /* JADX INFO: renamed from: r1 */
    public static final C1753c f7733r1 = m8357d("font", "collection");

    /* JADX INFO: renamed from: s1 */
    public static final C1753c f7736s1 = m8357d("font", "otf");

    /* JADX INFO: renamed from: t1 */
    public static final C1753c f7739t1 = m8357d("font", "sfnt");

    /* JADX INFO: renamed from: u1 */
    public static final C1753c f7742u1 = m8357d("font", "ttf");

    /* JADX INFO: renamed from: v1 */
    public static final C1753c f7745v1 = m8357d("font", "woff");

    /* JADX INFO: renamed from: w1 */
    public static final C1753c f7748w1 = m8357d("font", "woff2");

    /* JADX INFO: renamed from: x1 */
    private static final C1308h.a f7751x1 = C1308h.m5619h("; ").m5626j("=");

    private C1753c(String str, String str2, C1452x c1452x) {
        this.f7756a = str;
        this.f7757b = str2;
        this.f7758c = c1452x;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m8354a(String str) {
        return (!f7701h.mo5614n(str) || str.isEmpty()) ? m8359f(str) : str;
    }

    /* JADX INFO: renamed from: b */
    private static C1753c m8355b(C1753c c1753c) {
        f7710k.put(c1753c, c1753c);
        return c1753c;
    }

    /* JADX INFO: renamed from: c */
    private String m8356c() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7756a);
        sb.append('/');
        sb.append(this.f7757b);
        if (!this.f7758c.mo6614j()) {
            sb.append("; ");
            f7751x1.m5628b(sb, AbstractC1407M.m6474d(this.f7758c, new InterfaceC1306f() { // from class: N4.a
                @Override // p086J4.InterfaceC1306f
                public final Object apply(Object obj) {
                    return C1753c.m8354a((String) obj);
                }
            }).mo6459a());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    private static C1753c m8357d(String str, String str2) {
        C1753c c1753cM8355b = m8355b(new C1753c(str, str2, C1452x.m6742w()));
        c1753cM8355b.f7761f = AbstractC1312l.m5639a();
        return c1753cM8355b;
    }

    /* JADX INFO: renamed from: e */
    private static C1753c m8358e(String str, String str2) {
        C1753c c1753cM8355b = m8355b(new C1753c(str, str2, f7698g));
        c1753cM8355b.f7761f = AbstractC1312l.m5640d(StandardCharsets.UTF_8);
        return c1753cM8355b;
    }

    /* JADX INFO: renamed from: f */
    private static String m8359f(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        sb.append('\"');
        for (int i8 = 0; i8 < str.length(); i8++) {
            char cCharAt = str.charAt(i8);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        sb.append('\"');
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    private Map m8360g() {
        return AbstractC1403I.m6443r(this.f7758c.mo6460b(), new InterfaceC1306f() { // from class: N4.b
            @Override // p086J4.InterfaceC1306f
            public final Object apply(Object obj) {
                return AbstractC1395A.m6344o((Collection) obj);
            }
        });
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1753c) {
            C1753c c1753c = (C1753c) obj;
            if (this.f7756a.equals(c1753c.f7756a) && this.f7757b.equals(c1753c.f7757b) && m8360g().equals(c1753c.m8360g())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i8 = this.f7760e;
        if (i8 != 0) {
            return i8;
        }
        int iM5638b = AbstractC1311k.m5638b(this.f7756a, this.f7757b, m8360g());
        this.f7760e = iM5638b;
        return iM5638b;
    }

    public String toString() {
        String str = this.f7759d;
        if (str != null) {
            return str;
        }
        String strM8356c = m8356c();
        this.f7759d = strM8356c;
        return strM8356c;
    }
}
