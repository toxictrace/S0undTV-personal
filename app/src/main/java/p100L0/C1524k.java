package p100L0;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p010B0.AbstractC0130V;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;
import p091K0.C1380k;
import p181U0.C2522q;
import p419t1.AbstractC7321t;
import p463y0.AbstractC7848F;
import p463y0.AbstractC7878m;
import p463y0.C7847E;
import p463y0.C7849G;
import p463y0.C7879n;
import p463y0.C7884s;
import p463y0.C7889x;

/* JADX INFO: renamed from: L0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1524k implements C2522q.c {

    /* JADX INFO: renamed from: a */
    private final C1522i f6424a;

    /* JADX INFO: renamed from: b */
    private final C1519f f6425b;

    /* JADX INFO: renamed from: c */
    private static final Pattern f6376c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: d */
    private static final Pattern f6378d = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: e */
    private static final Pattern f6380e = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: f */
    private static final Pattern f6382f = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: g */
    private static final Pattern f6384g = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: h */
    private static final Pattern f6386h = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* JADX INFO: renamed from: i */
    private static final Pattern f6388i = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: j */
    private static final Pattern f6390j = Pattern.compile("SAMPLE-RATE=(\\d+)\\b");

    /* JADX INFO: renamed from: k */
    private static final Pattern f6392k = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");

    /* JADX INFO: renamed from: l */
    private static final Pattern f6394l = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: m */
    private static final Pattern f6396m = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: n */
    private static final Pattern f6398n = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* JADX INFO: renamed from: o */
    private static final Pattern f6400o = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: p */
    private static final Pattern f6402p = Pattern.compile("SCORE=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: q */
    private static final Pattern f6404q = Pattern.compile("SERVER-URI=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: r */
    private static final Pattern f6406r = Pattern.compile("PATHWAY-ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: s */
    private static final Pattern f6408s = Pattern.compile("STABLE-VARIANT-ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: t */
    private static final Pattern f6410t = Pattern.compile("STABLE-RENDITION-ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: u */
    private static final Pattern f6412u = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* JADX INFO: renamed from: v */
    private static final Pattern f6414v = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: w */
    private static final Pattern f6416w = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: x */
    private static final Pattern f6418x = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: y */
    private static final Pattern f6420y = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* JADX INFO: renamed from: z */
    private static final Pattern f6422z = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* JADX INFO: renamed from: A */
    private static final Pattern f6342A = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: B */
    private static final Pattern f6344B = m7174c("CAN-SKIP-DATERANGES");

    /* JADX INFO: renamed from: C */
    private static final Pattern f6346C = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* JADX INFO: renamed from: D */
    private static final Pattern f6348D = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: E */
    private static final Pattern f6350E = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: F */
    private static final Pattern f6352F = m7174c("CAN-BLOCK-RELOAD");

    /* JADX INFO: renamed from: G */
    private static final Pattern f6354G = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* JADX INFO: renamed from: H */
    private static final Pattern f6355H = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: I */
    private static final Pattern f6356I = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* JADX INFO: renamed from: J */
    private static final Pattern f6357J = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* JADX INFO: renamed from: K */
    private static final Pattern f6358K = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* JADX INFO: renamed from: L */
    private static final Pattern f6359L = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: M */
    private static final Pattern f6360M = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* JADX INFO: renamed from: N */
    private static final Pattern f6361N = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* JADX INFO: renamed from: O */
    private static final Pattern f6362O = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* JADX INFO: renamed from: P */
    private static final Pattern f6363P = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* JADX INFO: renamed from: Q */
    private static final Pattern f6364Q = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* JADX INFO: renamed from: R */
    private static final Pattern f6365R = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: S */
    private static final Pattern f6366S = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: T */
    private static final Pattern f6367T = Pattern.compile("URI=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: U */
    private static final Pattern f6368U = Pattern.compile("IV=([^,.*]+)");

    /* JADX INFO: renamed from: V */
    private static final Pattern f6369V = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* JADX INFO: renamed from: W */
    private static final Pattern f6370W = Pattern.compile("TYPE=(PART|MAP)");

    /* JADX INFO: renamed from: X */
    private static final Pattern f6371X = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: Y */
    private static final Pattern f6372Y = Pattern.compile("NAME=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: Z */
    private static final Pattern f6373Z = Pattern.compile("QUERYPARAM=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: a0 */
    private static final Pattern f6374a0 = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: b0 */
    private static final Pattern f6375b0 = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: c0 */
    private static final Pattern f6377c0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* JADX INFO: renamed from: d0 */
    private static final Pattern f6379d0 = m7174c("AUTOSELECT");

    /* JADX INFO: renamed from: e0 */
    private static final Pattern f6381e0 = m7174c("DEFAULT");

    /* JADX INFO: renamed from: f0 */
    private static final Pattern f6383f0 = m7174c("FORCED");

    /* JADX INFO: renamed from: g0 */
    private static final Pattern f6385g0 = m7174c("INDEPENDENT");

    /* JADX INFO: renamed from: h0 */
    private static final Pattern f6387h0 = m7174c("GAP");

    /* JADX INFO: renamed from: i0 */
    private static final Pattern f6389i0 = m7174c("PRECISE");

    /* JADX INFO: renamed from: j0 */
    private static final Pattern f6391j0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: k0 */
    private static final Pattern f6393k0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: l0 */
    private static final Pattern f6395l0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: m0 */
    private static final Pattern f6397m0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: n0 */
    private static final Pattern f6399n0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: o0 */
    private static final Pattern f6401o0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: p0 */
    private static final Pattern f6403p0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: q0 */
    private static final Pattern f6405q0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: r0 */
    private static final Pattern f6407r0 = m7174c("END-ON-NEXT");

    /* JADX INFO: renamed from: s0 */
    private static final Pattern f6409s0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: t0 */
    private static final Pattern f6411t0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: u0 */
    private static final Pattern f6413u0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");

    /* JADX INFO: renamed from: v0 */
    private static final Pattern f6415v0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: w0 */
    private static final Pattern f6417w0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: x0 */
    private static final Pattern f6419x0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: y0 */
    private static final Pattern f6421y0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: z0 */
    private static final Pattern f6423z0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: A0 */
    private static final Pattern f6343A0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: B0 */
    private static final Pattern f6345B0 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: C0 */
    private static final Pattern f6347C0 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");

    /* JADX INFO: renamed from: D0 */
    private static final Pattern f6349D0 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"((?:.|\f)+?)\"");

    /* JADX INFO: renamed from: E0 */
    private static final Pattern f6351E0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* JADX INFO: renamed from: F0 */
    private static final Pattern f6353F0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    /* JADX INFO: renamed from: L0.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends IOException {
    }

    /* JADX INFO: renamed from: L0.k$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {

        /* JADX INFO: renamed from: a */
        private final BufferedReader f6426a;

        /* JADX INFO: renamed from: b */
        private final Queue f6427b;

        /* JADX INFO: renamed from: c */
        private String f6428c;

        public c(Queue queue, BufferedReader bufferedReader) {
            this.f6427b = queue;
            this.f6426a = bufferedReader;
        }

        /* JADX INFO: renamed from: a */
        public boolean m7199a() throws IOException {
            String strTrim;
            if (this.f6428c != null) {
                return true;
            }
            if (!this.f6427b.isEmpty()) {
                this.f6428c = (String) AbstractC1315o.m5662p((String) this.f6427b.poll());
                return true;
            }
            do {
                String line = this.f6426a.readLine();
                this.f6428c = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.f6428c = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }

        /* JADX INFO: renamed from: b */
        public String m7200b() {
            if (!m7199a()) {
                throw new NoSuchElementException();
            }
            String str = this.f6428c;
            this.f6428c = null;
            return str;
        }
    }

    /* JADX INFO: renamed from: L0.k$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d extends LinkedHashMap {
        /* JADX INFO: renamed from: a */
        static /* synthetic */ Matcher m7201a(d dVar, Pattern pattern, CharSequence charSequence) {
            return dVar.m7202b(pattern, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public Matcher m7202b(Pattern pattern, CharSequence charSequence) {
            Matcher matcher = (Matcher) get(pattern);
            if (matcher != null) {
                matcher.reset(charSequence);
                return matcher;
            }
            Matcher matcher2 = pattern.matcher(charSequence);
            put(pattern, matcher2);
            return matcher2;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry entry) {
            return size() > 32;
        }

        private d() {
            super(16, 0.75f, true);
        }
    }

    public C1524k() {
        this(C1522i.f6312o, null);
    }

    /* JADX INFO: renamed from: A */
    private static C1519f.h m7167A(String str, d dVar) {
        double d9;
        long j8;
        double dM7190t = m7190t(str, f6342A, -9.223372036854776E18d, dVar);
        long j9 = dM7190t == -9.223372036854776E18d ? -9223372036854775807L : (long) (dM7190t * 1000000.0d);
        boolean zM7189s = m7189s(str, f6344B, false, dVar);
        double dM7190t2 = m7190t(str, f6348D, -9.223372036854776E18d, dVar);
        if (dM7190t2 == -9.223372036854776E18d) {
            d9 = 1000000.0d;
            j8 = -9223372036854775807L;
        } else {
            d9 = 1000000.0d;
            j8 = (long) (dM7190t2 * 1000000.0d);
        }
        double dM7190t3 = m7190t(str, f6350E, -9.223372036854776E18d, dVar);
        return new C1519f.h(j9, zM7189s, j8, dM7190t3 != -9.223372036854776E18d ? (long) (dM7190t3 * d9) : -9223372036854775807L, m7189s(str, f6352F, false, dVar));
    }

    /* JADX INFO: renamed from: B */
    private static String m7168B(String str, Pattern pattern, Map map, d dVar) throws C7849G {
        String strM7194x = m7194x(str, pattern, map, dVar);
        if (strM7194x != null) {
            return strM7194x;
        }
        throw C7849G.m36772c("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    /* JADX INFO: renamed from: C */
    private static long m7169C(String str, Pattern pattern, d dVar) {
        return new BigDecimal(m7168B(str, pattern, Collections.EMPTY_MAP, dVar)).multiply(new BigDecimal(1000000L)).longValue();
    }

    /* JADX INFO: renamed from: D */
    private static String m7170D(String str, Map map, d dVar) {
        Matcher matcherM7202b = dVar.m7202b(f6351E0, str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcherM7202b.find()) {
            String strGroup = matcherM7202b.group(1);
            if (map.containsKey(strGroup)) {
                matcherM7202b.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcherM7202b.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: E */
    private static int m7171E(BufferedReader bufferedReader, boolean z8, int i8) throws IOException {
        while (i8 != -1 && Character.isWhitespace(i8) && (z8 || !AbstractC0144e0.m349O0(i8))) {
            i8 = bufferedReader.read();
        }
        return i8;
    }

    /* JADX INFO: renamed from: F */
    private static void m7172F(String str, Map map) throws C7849G {
        if (map.containsKey(str)) {
            throw C7849G.m36772c("duplicate variable name \"" + str + "\"", null);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m7173b(BufferedReader bufferedReader) throws IOException {
        int i8 = bufferedReader.read();
        if (i8 == 239) {
            if (bufferedReader.read() != 187 || bufferedReader.read() != 191) {
                return false;
            }
            i8 = bufferedReader.read();
        }
        int iM7171E = m7171E(bufferedReader, true, i8);
        for (int i9 = 0; i9 < 7; i9++) {
            if (iM7171E != "#EXTM3U".charAt(i9)) {
                return false;
            }
            iM7171E = bufferedReader.read();
        }
        return AbstractC0144e0.m349O0(m7171E(bufferedReader, false, iM7171E));
    }

    /* JADX INFO: renamed from: c */
    private static Pattern m7174c(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    /* JADX INFO: renamed from: d */
    private static C7884s m7175d(String str, C7884s.b[] bVarArr) {
        C7884s.b[] bVarArr2 = new C7884s.b[bVarArr.length];
        for (int i8 = 0; i8 < bVarArr.length; i8++) {
            bVarArr2[i8] = bVarArr[i8].m37017a(null);
        }
        return new C7884s(str, bVarArr2);
    }

    /* JADX INFO: renamed from: e */
    private static String m7176e(long j8, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j8);
    }

    /* JADX INFO: renamed from: f */
    private static C1522i.c m7177f(ArrayList arrayList, String str) {
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            C1522i.c cVar = (C1522i.c) arrayList.get(i8);
            if (str.equals(cVar.f6334d)) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private static C1522i.c m7178g(ArrayList arrayList, String str) {
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            C1522i.c cVar = (C1522i.c) arrayList.get(i8);
            if (str.equals(cVar.f6335e)) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private static C1522i.c m7179h(ArrayList arrayList, String str) {
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            C1522i.c cVar = (C1522i.c) arrayList.get(i8);
            if (str.equals(cVar.f6333c)) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m7180i(String str, String str2, String str3, String str4) {
        if (!AbstractC7848F.m36764p(str2, str3)) {
            return false;
        }
        if (str3 == null) {
            return true;
        }
        if (str == null || str4 == null) {
            return false;
        }
        return (!str.equals("PQ") || str4.equals("db1p")) && (!str.equals("SDR") || str4.equals("db2g")) && (!str.equals("HLG") || str4.startsWith("db4"));
    }

    /* JADX INFO: renamed from: k */
    private static C1519f.b m7181k(String str, String str2, Map map, d dVar) {
        String str3 = str2 + "=";
        int iIndexOf = str.indexOf(str3) + str3.length();
        String strSubstring = str.substring(iIndexOf, (str.length() == iIndexOf + 1 ? 1 : 2) + iIndexOf);
        if (strSubstring.startsWith("\"")) {
            return new C1519f.b(str2, m7168B(str, Pattern.compile(str2 + "=\"((?:.|\f)+?)\""), map, dVar), 0);
        }
        if (strSubstring.equals("0x") || strSubstring.equals("0X")) {
            return new C1519f.b(str2, m7168B(str, Pattern.compile(str2 + "=(0[xX][A-F0-9]+)"), map, dVar), 1);
        }
        return new C1519f.b(str2, m7182l(str, Pattern.compile(str2 + "=([\\d\\.]+)\\b"), dVar));
    }

    /* JADX INFO: renamed from: l */
    private static double m7182l(String str, Pattern pattern, d dVar) {
        return Double.parseDouble(m7168B(str, pattern, Collections.EMPTY_MAP, dVar));
    }

    /* JADX INFO: renamed from: m */
    private static C7884s.b m7183m(String str, String str2, Map map, d dVar) throws C7849G {
        String strM7193w = m7193w(str, f6366S, "1", map, dVar);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strM7168B = m7168B(str, f6367T, map, dVar);
            return new C7884s.b(AbstractC7878m.f34763e, "video/mp4", Base64.decode(strM7168B.substring(strM7168B.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new C7884s.b(AbstractC7878m.f34763e, "hls", AbstractC0144e0.m319A0(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strM7193w)) {
            return null;
        }
        String strM7168B2 = m7168B(str, f6367T, map, dVar);
        byte[] bArrDecode = Base64.decode(strM7168B2.substring(strM7168B2.indexOf(44)), 0);
        UUID uuid = AbstractC7878m.f34764f;
        return new C7884s.b(uuid, "video/mp4", AbstractC7321t.m34500a(uuid, bArrDecode));
    }

    /* JADX INFO: renamed from: n */
    private static String m7184n(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? "cenc" : "cbcs";
    }

    /* JADX INFO: renamed from: o */
    private static int m7185o(String str, Pattern pattern, d dVar) {
        return Integer.parseInt(m7168B(str, pattern, Collections.EMPTY_MAP, dVar));
    }

    /* JADX INFO: renamed from: p */
    private static long m7186p(String str, Pattern pattern, d dVar) {
        return Long.parseLong(m7168B(str, pattern, Collections.EMPTY_MAP, dVar));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 32221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: q */
    private static p100L0.C1519f m7187q(p100L0.C1522i r101, p100L0.C1519f r102, p100L0.C1524k.c r103, android.net.Uri r104, p100L0.C1524k.d r105) {
        /*
            Method dump skipped, instruction units count: 3222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p100L0.C1524k.m7187q(L0.i, L0.f, L0.k$c, android.net.Uri, L0.k$d):L0.f");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:113:0x0415  */
    /* JADX WARN: Code duplicated, block: B:188:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01df  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x0216  */
    /* JADX WARN: Code duplicated, block: B:73:0x0222  */
    /* JADX WARN: Code duplicated, block: B:74:0x0227  */
    /* JADX WARN: Code duplicated, block: B:77:0x0230  */
    /* JADX WARN: Code duplicated, block: B:80:0x025a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0267  */
    /* JADX WARN: Code duplicated, block: B:84:0x026d  */
    /* JADX WARN: Code duplicated, block: B:87:0x02cd  */
    /* JADX WARN: Failed to find 'out' block for switch in B:130:0x0443. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x01df, please report this as an issue */
    /* JADX INFO: renamed from: r */
    private static C1522i m7188r(c cVar, Uri uri, d dVar) throws C7849G {
        ArrayList arrayList;
        String strM36755g;
        int i8;
        String str;
        C7889x c7889xM37104U;
        String strM36755g2;
        int i9;
        String str2;
        String str3;
        String strM358T;
        C7879n c7879nM362V;
        String strM7194x;
        int i10;
        int i11;
        String strM7194x2;
        float f9;
        Uri uriM300e;
        Uri uri2;
        ArrayList arrayList2;
        String strM360U;
        String string = uri.toString();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        boolean z8 = false;
        boolean z9 = false;
        C1522i.a aVar = null;
        while (true) {
            ArrayList arrayList11 = arrayList7;
            if (!cVar.m7199a()) {
                ArrayList arrayList12 = arrayList8;
                ArrayList arrayList13 = arrayList10;
                ArrayList arrayList14 = arrayList4;
                ArrayList arrayList15 = arrayList5;
                ArrayList arrayList16 = arrayList6;
                boolean z10 = z8;
                boolean z11 = z9;
                ArrayList arrayList17 = arrayList9;
                ArrayList arrayList18 = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                    C1522i.c cVar2 = (C1522i.c) arrayList3.get(i12);
                    if (hashSet.add(cVar2.f6331a)) {
                        AbstractC1315o.m5667u(cVar2.f6332b.f34889m == null);
                        arrayList18.add(cVar2.m7166a(cVar2.f6332b.m37038b().m37133x0(new C7847E(new C1380k(null, null, (List) AbstractC1315o.m5662p((ArrayList) map.get(cVar2.f6331a))))).m37104U()));
                    }
                }
                C7889x c7889x = null;
                List arrayList19 = null;
                int i13 = 0;
                while (i13 < arrayList12.size()) {
                    ArrayList arrayList20 = arrayList12;
                    String str4 = (String) arrayList20.get(i13);
                    String strM7168B = m7168B(str4, f6374a0, map2, dVar);
                    String strM7168B2 = m7168B(str4, f6372Y, map2, dVar);
                    String strM7194x3 = m7194x(str4, f6410t, map2, dVar);
                    C7889x.b bVar = new C7889x.b();
                    StringBuilder sb = new StringBuilder();
                    sb.append(strM7168B);
                    C7889x c7889x2 = c7889x;
                    sb.append(":");
                    sb.append(strM7168B2);
                    C7889x.b bVarM37129t0 = bVar.m37125p0(sb.toString()).m37127r0(strM7168B2).m37112c0("application/x-mpegURL").m37097I0(m7196z(str4, dVar)).m37093E0(m7195y(str4, map2, dVar)).m37129t0(m7194x(str4, f6371X, map2, dVar));
                    String strM7194x4 = m7194x(str4, f6367T, map2, dVar);
                    Uri uriM300e2 = strM7194x4 == null ? null : AbstractC0130V.m300e(string, strM7194x4);
                    String str5 = string;
                    ArrayList arrayList21 = arrayList18;
                    C7847E c7847e = new C7847E(new C1380k(strM7168B, strM7168B2, Collections.EMPTY_LIST));
                    String strM7168B3 = m7168B(str4, f6369V, map2, dVar);
                    strM7168B3.getClass();
                    switch (strM7168B3) {
                        case "SUBTITLES":
                            arrayList = arrayList15;
                            C1522i.c cVarM7178g = m7178g(arrayList3, strM7168B);
                            if (cVarM7178g != null) {
                                String strM358T2 = AbstractC0144e0.m358T(cVarM7178g.f6332b.f34888l, 3);
                                bVarM37129t0.m37110a0(strM358T2);
                                strM36755g = AbstractC7848F.m36755g(strM358T2);
                            } else {
                                strM36755g = null;
                            }
                            if (strM36755g == null) {
                                strM36755g = "text/vtt";
                            }
                            bVarM37129t0.m37095G0(strM36755g).m37133x0(c7847e);
                            if (uriM300e2 != null) {
                                C1522i.b bVar2 = new C1522i.b(uriM300e2, bVarM37129t0.m37104U(), strM7168B, strM7168B2, strM7194x3);
                                arrayList16 = arrayList16;
                                arrayList16.add(bVar2);
                            } else {
                                arrayList16 = arrayList16;
                                AbstractC0172u.m613h("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            c7889xM37104U = c7889x2;
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList = arrayList15;
                            String strM7168B4 = m7168B(str4, f6377c0, map2, dVar);
                            if (strM7168B4.startsWith("CC")) {
                                i8 = Integer.parseInt(strM7168B4.substring(2));
                                str = "application/cea-608";
                            } else {
                                i8 = Integer.parseInt(strM7168B4.substring(7));
                                str = "application/cea-708";
                            }
                            if (arrayList19 == null) {
                                arrayList19 = new ArrayList();
                            }
                            bVarM37129t0.m37095G0(str).m37105V(i8);
                            arrayList19.add(bVarM37129t0.m37104U());
                            c7889xM37104U = c7889x2;
                            break;
                        case "AUDIO":
                            ArrayList arrayList22 = arrayList14;
                            C1522i.c cVarM7177f = m7177f(arrayList3, strM7168B);
                            if (cVarM7177f != null) {
                                String strM358T3 = AbstractC0144e0.m358T(cVarM7177f.f6332b.f34888l, 1);
                                bVarM37129t0.m37110a0(strM358T3);
                                strM36755g2 = AbstractC7848F.m36755g(strM358T3);
                            } else {
                                strM36755g2 = null;
                            }
                            String strM7194x5 = m7194x(str4, f6388i, map2, dVar);
                            if (strM7194x5 != null) {
                                arrayList14 = arrayList22;
                                bVarM37129t0.m37108Y(Integer.parseInt(AbstractC0144e0.m431t1(strM7194x5, "/")[0]));
                                if ("audio/eac3".equals(strM36755g2) && strM7194x5.endsWith("/JOC")) {
                                    bVarM37129t0.m37110a0("ec+3");
                                    strM36755g2 = "audio/eac3-joc";
                                }
                            } else {
                                arrayList14 = arrayList22;
                            }
                            int iM7191u = m7191u(str4, f6390j, -1, dVar);
                            if (iM7191u != -1) {
                                bVarM37129t0.m37096H0(iM7191u);
                            }
                            bVarM37129t0.m37095G0(strM36755g2);
                            if (uriM300e2 == null) {
                                arrayList = arrayList15;
                                if (cVarM7177f != null) {
                                    c7889xM37104U = bVarM37129t0.m37104U();
                                }
                                break;
                            } else {
                                bVarM37129t0.m37133x0(c7847e);
                                arrayList = arrayList15;
                                arrayList.add(new C1522i.b(uriM300e2, bVarM37129t0.m37104U(), strM7168B, strM7168B2, strM7194x3));
                            }
                            arrayList16 = arrayList16;
                            c7889xM37104U = c7889x2;
                            break;
                        case "VIDEO":
                            C1522i.c cVarM7179h = m7179h(arrayList3, strM7168B);
                            if (cVarM7179h != null) {
                                C7889x c7889x3 = cVarM7179h.f6332b;
                                String strM358T4 = AbstractC0144e0.m358T(c7889x3.f34888l, 2);
                                bVarM37129t0.m37110a0(strM358T4).m37095G0(AbstractC7848F.m36755g(strM358T4)).m37103O0(c7889x3.f34900x).m37123n0(c7889x3.f34901y).m37121l0(c7889x3.f34857C);
                            }
                            if (uriM300e2 != null) {
                                bVarM37129t0.m37133x0(c7847e);
                                arrayList14.add(new C1522i.b(uriM300e2, bVarM37129t0.m37104U(), strM7168B, strM7168B2, strM7194x3));
                                break;
                            }
                        default:
                            arrayList16 = arrayList16;
                            arrayList = arrayList15;
                            c7889xM37104U = c7889x2;
                            break;
                    }
                    i13++;
                    arrayList15 = arrayList;
                    arrayList16 = arrayList16;
                    c7889x = c7889xM37104U;
                    arrayList12 = arrayList20;
                    string = str5;
                    arrayList18 = arrayList21;
                }
                C7889x c7889x4 = c7889x;
                ArrayList arrayList23 = arrayList18;
                ArrayList arrayList24 = arrayList16;
                ArrayList arrayList25 = arrayList15;
                if (z10) {
                    arrayList19 = Collections.EMPTY_LIST;
                }
                return new C1522i(uri.toString(), arrayList13, arrayList23, arrayList14, arrayList25, arrayList24, arrayList11, c7889x4, arrayList19, z11, map2, arrayList17, aVar);
            }
            String strM7200b = cVar.m7200b();
            boolean z12 = z8;
            if (strM7200b.startsWith("#EXT")) {
                arrayList10.add(strM7200b);
            }
            boolean zStartsWith = strM7200b.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList26 = arrayList10;
            if (strM7200b.startsWith("#EXT-X-DEFINE")) {
                String strM7194x6 = m7194x(strM7200b, f6372Y, map2, dVar);
                if (strM7194x6 != null) {
                    m7172F(strM7194x6, map2);
                    map2.put(strM7194x6, m7168B(strM7200b, f6391j0, map2, dVar));
                } else {
                    String strM7168B5 = m7168B(strM7200b, f6373Z, map2, dVar);
                    m7172F(strM7168B5, map2);
                    String queryParameter = uri.getQueryParameter(strM7168B5);
                    if (queryParameter == null) {
                        throw C7849G.m36772c("QUERYPARAM \"" + strM7168B5 + "\" not found in playlist URI", null);
                    }
                    map2.put(strM7168B5, queryParameter);
                }
            } else {
                if (strM7200b.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList8 = arrayList8;
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    arrayList6 = arrayList6;
                    z8 = z12;
                    z9 = true;
                } else if (strM7200b.startsWith("#EXT-X-MEDIA")) {
                    arrayList8.add(strM7200b);
                } else if (strM7200b.startsWith("#EXT-X-SESSION-KEY")) {
                    C7884s.b bVarM7183m = m7183m(strM7200b, m7193w(strM7200b, f6365R, "identity", map2, dVar), map2, dVar);
                    if (bVarM7183m != null) {
                        arrayList9.add(new C7884s(m7184n(m7168B(strM7200b, f6364Q, map2, dVar)), bVarM7183m));
                    }
                } else if (strM7200b.startsWith("#EXT-X-CONTENT-STEERING")) {
                    if (aVar != null) {
                        throw C7849G.m36772c("The #EXT-X-CONTENT-STEERING tag must not appear more than once in a multivariant playlist", null);
                    }
                    aVar = new C1522i.a(AbstractC0130V.m300e(string, m7168B(strM7200b, f6404q, map2, dVar)), m7194x(strM7200b, f6406r, map2, dVar));
                    z8 = z12;
                } else if (strM7200b.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    boolean zContains = z12 | strM7200b.contains("CLOSED-CAPTIONS=NONE");
                    int i14 = zStartsWith ? 16384 : 0;
                    int iM7185o = m7185o(strM7200b, f6386h, dVar);
                    boolean z13 = z9;
                    int iM7191u2 = m7191u(strM7200b, f6376c, -1, dVar);
                    String strM7194x7 = m7194x(strM7200b, f6392k, map2, dVar);
                    arrayList6 = arrayList6;
                    String strM7194x8 = m7194x(strM7200b, f6394l, map2, dVar);
                    arrayList5 = arrayList5;
                    String strM7194x9 = m7194x(strM7200b, f6396m, map2, dVar);
                    arrayList4 = arrayList4;
                    if (strM7194x9 != null) {
                        String[] strArrM428s1 = AbstractC0144e0.m428s1(AbstractC0144e0.m431t1(strM7194x9, ",")[0], "/");
                        String str6 = strArrM428s1[0];
                        if (strArrM428s1.length > 1) {
                            str3 = strArrM428s1[1];
                            map = map;
                            arrayList8 = arrayList8;
                            str2 = str6;
                            i9 = 2;
                        } else {
                            str2 = str6;
                            i9 = 2;
                        }
                        strM358T = AbstractC0144e0.m358T(strM7194x8, i9);
                        if (m7180i(strM7194x7, strM358T, str2, str3)) {
                            c7879nM362V = AbstractC0144e0.m362V(strM7194x8, str2, str3);
                            if (str2 == null) {
                                str2 = strM358T;
                            }
                            strM360U = AbstractC0144e0.m360U(strM7194x8, i9);
                            if (strM360U != null) {
                                strM7194x8 = str2 + "," + strM360U;
                            } else {
                                strM7194x8 = str2;
                            }
                        } else {
                            c7879nM362V = null;
                        }
                        strM7194x = m7194x(strM7200b, f6398n, map2, dVar);
                        if (strM7194x != null) {
                            String[] strArrM428s2 = AbstractC0144e0.m428s1(strM7194x, "x");
                            i11 = Integer.parseInt(strArrM428s2[0]);
                            i10 = Integer.parseInt(strArrM428s2[1]);
                            if (i11 > 0 || i10 <= 0) {
                                i10 = -1;
                                i11 = -1;
                            }
                        } else {
                            i10 = -1;
                            i11 = -1;
                        }
                        strM7194x2 = m7194x(strM7200b, f6400o, map2, dVar);
                        if (strM7194x2 != null) {
                            f9 = Float.parseFloat(strM7194x2);
                        } else {
                            f9 = -1.0f;
                        }
                        String strM7194x10 = m7194x(strM7200b, f6402p, map2, dVar);
                        float f10 = strM7194x10 != null ? Float.parseFloat(strM7194x10) : -1.0f;
                        String strM7194x11 = m7194x(strM7200b, f6406r, map2, dVar);
                        String strM7194x12 = m7194x(strM7200b, f6378d, map2, dVar);
                        String strM7194x13 = m7194x(strM7200b, f6380e, map2, dVar);
                        String strM7194x14 = m7194x(strM7200b, f6382f, map2, dVar);
                        String strM7194x15 = m7194x(strM7200b, f6384g, map2, dVar);
                        String strM7194x16 = m7194x(strM7200b, f6408s, map2, dVar);
                        if (zStartsWith) {
                            uriM300e = AbstractC0130V.m300e(string, m7168B(strM7200b, f6367T, map2, dVar));
                        } else {
                            if (cVar.m7199a()) {
                                throw C7849G.m36772c("#EXT-X-STREAM-INF must be followed by another line", null);
                            }
                            uriM300e = AbstractC0130V.m300e(string, m7170D(cVar.m7200b(), map2, dVar));
                        }
                        uri2 = uriM300e;
                        arrayList3.add(new C1522i.c(uri2, new C7889x.b().m37124o0(arrayList3.size()).m37112c0("application/x-mpegURL").m37110a0(strM7194x8).m37107X(iM7191u2).m37089A0(iM7185o).m37103O0(i11).m37123n0(i10).m37121l0(f9).m37098J0(f10).m37093E0(i14).m37111b0(c7879nM362V).m37104U(), strM7194x12, strM7194x13, strM7194x14, strM7194x15, strM7194x11, strM7194x16));
                        map = map;
                        arrayList2 = (ArrayList) map.get(uri2);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            map.put(uri2, arrayList2);
                        }
                        arrayList2.add(new C1380k.a(iM7191u2, iM7185o, strM7194x12, strM7194x13, strM7194x14, strM7194x15));
                        z8 = zContains;
                        z9 = z13;
                    } else {
                        i9 = 2;
                        str2 = null;
                    }
                    str3 = null;
                    strM358T = AbstractC0144e0.m358T(strM7194x8, i9);
                    if (m7180i(strM7194x7, strM358T, str2, str3)) {
                        c7879nM362V = AbstractC0144e0.m362V(strM7194x8, str2, str3);
                        if (str2 == null) {
                            str2 = strM358T;
                        }
                        strM360U = AbstractC0144e0.m360U(strM7194x8, i9);
                        if (strM360U != null) {
                            strM7194x8 = str2 + "," + strM360U;
                        } else {
                            strM7194x8 = str2;
                        }
                    } else {
                        c7879nM362V = null;
                    }
                    strM7194x = m7194x(strM7200b, f6398n, map2, dVar);
                    if (strM7194x != null) {
                        String[] strArrM428s3 = AbstractC0144e0.m428s1(strM7194x, "x");
                        i11 = Integer.parseInt(strArrM428s3[0]);
                        i10 = Integer.parseInt(strArrM428s3[1]);
                        if (i11 > 0) {
                            i10 = -1;
                            i11 = -1;
                        } else {
                            i10 = -1;
                            i11 = -1;
                        }
                    } else {
                        i10 = -1;
                        i11 = -1;
                    }
                    strM7194x2 = m7194x(strM7200b, f6400o, map2, dVar);
                    if (strM7194x2 != null) {
                        f9 = Float.parseFloat(strM7194x2);
                    } else {
                        f9 = -1.0f;
                    }
                    String strM7194x17 = m7194x(strM7200b, f6402p, map2, dVar);
                    if (strM7194x17 != null) {
                    }
                    String strM7194x18 = m7194x(strM7200b, f6406r, map2, dVar);
                    String strM7194x19 = m7194x(strM7200b, f6378d, map2, dVar);
                    String strM7194x110 = m7194x(strM7200b, f6380e, map2, dVar);
                    String strM7194x111 = m7194x(strM7200b, f6382f, map2, dVar);
                    String strM7194x112 = m7194x(strM7200b, f6384g, map2, dVar);
                    String strM7194x113 = m7194x(strM7200b, f6408s, map2, dVar);
                    if (zStartsWith) {
                        uriM300e = AbstractC0130V.m300e(string, m7168B(strM7200b, f6367T, map2, dVar));
                    } else {
                        if (cVar.m7199a()) {
                            throw C7849G.m36772c("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        uriM300e = AbstractC0130V.m300e(string, m7170D(cVar.m7200b(), map2, dVar));
                    }
                    uri2 = uriM300e;
                    arrayList3.add(new C1522i.c(uri2, new C7889x.b().m37124o0(arrayList3.size()).m37112c0("application/x-mpegURL").m37110a0(strM7194x8).m37107X(iM7191u2).m37089A0(iM7185o).m37103O0(i11).m37123n0(i10).m37121l0(f9).m37098J0(f10).m37093E0(i14).m37111b0(c7879nM362V).m37104U(), strM7194x19, strM7194x110, strM7194x111, strM7194x112, strM7194x18, strM7194x113));
                    map = map;
                    arrayList2 = (ArrayList) map.get(uri2);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        map.put(uri2, arrayList2);
                    }
                    arrayList2.add(new C1380k.a(iM7191u2, iM7185o, strM7194x19, strM7194x110, strM7194x111, strM7194x112));
                    z8 = zContains;
                    z9 = z13;
                }
                arrayList7 = arrayList11;
                arrayList10 = arrayList26;
                arrayList9 = arrayList9;
                arrayList6 = arrayList6;
                arrayList5 = arrayList5;
                arrayList4 = arrayList4;
                arrayList8 = arrayList8;
            }
            z8 = z12;
            arrayList7 = arrayList11;
            arrayList10 = arrayList26;
            arrayList9 = arrayList9;
            arrayList6 = arrayList6;
            arrayList5 = arrayList5;
            arrayList4 = arrayList4;
            arrayList8 = arrayList8;
        }
    }

    /* JADX INFO: renamed from: s */
    private static boolean m7189s(String str, Pattern pattern, boolean z8, d dVar) {
        Matcher matcherM7202b = dVar.m7202b(pattern, str);
        return matcherM7202b.find() ? "YES".equals(matcherM7202b.group(1)) : z8;
    }

    /* JADX INFO: renamed from: t */
    private static double m7190t(String str, Pattern pattern, double d9, d dVar) {
        Matcher matcherM7202b = dVar.m7202b(pattern, str);
        return matcherM7202b.find() ? Double.parseDouble((String) AbstractC1315o.m5662p(matcherM7202b.group(1))) : d9;
    }

    /* JADX INFO: renamed from: u */
    private static int m7191u(String str, Pattern pattern, int i8, d dVar) {
        Matcher matcherM7202b = dVar.m7202b(pattern, str);
        return matcherM7202b.find() ? Integer.parseInt((String) AbstractC1315o.m5662p(matcherM7202b.group(1))) : i8;
    }

    /* JADX INFO: renamed from: v */
    private static long m7192v(String str, Pattern pattern, long j8, d dVar) {
        Matcher matcherM7202b = dVar.m7202b(pattern, str);
        return matcherM7202b.find() ? Long.parseLong((String) AbstractC1315o.m5662p(matcherM7202b.group(1))) : j8;
    }

    /* JADX INFO: renamed from: w */
    private static String m7193w(String str, Pattern pattern, String str2, Map map, d dVar) {
        Matcher matcherM7202b = dVar.m7202b(pattern, str);
        if (matcherM7202b.find()) {
            str2 = (String) AbstractC1315o.m5662p(matcherM7202b.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : m7170D(str2, map, dVar);
    }

    /* JADX INFO: renamed from: x */
    private static String m7194x(String str, Pattern pattern, Map map, d dVar) {
        return m7193w(str, pattern, null, map, dVar);
    }

    /* JADX INFO: renamed from: y */
    private static int m7195y(String str, Map map, d dVar) {
        String strM7194x = m7194x(str, f6375b0, map, dVar);
        if (TextUtils.isEmpty(strM7194x)) {
            return 0;
        }
        String[] strArrM428s1 = AbstractC0144e0.m428s1(strM7194x, ",");
        int i8 = AbstractC0144e0.m426s(strArrM428s1, "public.accessibility.describes-video") ? 512 : 0;
        if (AbstractC0144e0.m426s(strArrM428s1, "public.accessibility.transcribes-spoken-dialog")) {
            i8 |= 4096;
        }
        if (AbstractC0144e0.m426s(strArrM428s1, "public.accessibility.describes-music-and-sound")) {
            i8 |= 1024;
        }
        return AbstractC0144e0.m426s(strArrM428s1, "public.easy-to-read") ? i8 | 8192 : i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: z */
    private static int m7196z(String str, d dVar) {
        boolean zM7189s = m7189s(str, f6381e0, false, dVar);
        int r8 = zM7189s ? 1 : 0;
        if (m7189s(str, f6383f0, false, dVar)) {
            r8 = (zM7189s ? 1 : 0) | 2;
        }
        return m7189s(str, f6379d0, false, dVar) ? r8 | 4 : r8;
    }

    @Override // p181U0.C2522q.c
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public AbstractC1523j mo7197a(Uri uri, InputStream inputStream) throws C7849G {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        ArrayDeque arrayDeque = new ArrayDeque();
        d dVar = new d();
        try {
            if (!m7173b(bufferedReader)) {
                throw C7849G.m36772c("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    AbstractC0144e0.m408m(bufferedReader);
                    throw C7849G.m36772c("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        C1522i c1522iM7188r = m7188r(new c(arrayDeque, bufferedReader), uri, dVar);
                        AbstractC0144e0.m408m(bufferedReader);
                        return c1522iM7188r;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    C1519f c1519fM7187q = m7187q(this.f6424a, this.f6425b, new c(arrayDeque, bufferedReader), uri, dVar);
                    AbstractC0144e0.m408m(bufferedReader);
                    return c1519fM7187q;
                }
            }
        } catch (Throwable th) {
            AbstractC0144e0.m408m(bufferedReader);
            throw th;
        }
    }

    public C1524k(C1522i c1522i, C1519f c1519f) {
        this.f6424a = c1522i;
        this.f6425b = c1519f;
    }
}
