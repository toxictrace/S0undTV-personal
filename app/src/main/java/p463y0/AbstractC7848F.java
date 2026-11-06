package p463y0;

import android.support.v4.media.session.AbstractC3307b;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1303c;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: y0.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7848F {

    /* JADX INFO: renamed from: a */
    private static final ArrayList f34437a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private static final Pattern f34438b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX INFO: renamed from: y0.F$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        public final int f34439a;

        /* JADX INFO: renamed from: b */
        public final int f34440b;

        public a(int i8, int i9) {
            this.f34439a = i8;
            this.f34440b = i9;
        }

        /* JADX INFO: renamed from: a */
        public int m36769a() {
            int i8 = this.f34440b;
            if (i8 == 2) {
                return 10;
            }
            if (i8 == 5) {
                return 11;
            }
            if (i8 == 29) {
                return 12;
            }
            if (i8 == 42) {
                return 16;
            }
            if (i8 != 22) {
                return i8 != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m36749a(String str, String str2) {
        a aVarM36757i;
        int iM36769a;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "application/vnd.dvb.ait":
            case "application/x-icy":
            case "application/x-camera-motion":
            case "application/id3":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "application/meta":
            case "audio/ac3":
            case "audio/raw":
            case "application/x-media3-cues":
            case "application/x-itut-t35":
            case "application/x-emsg":
            case "video/apv":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "application/x-scte35":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            case "audio/mp4a-latm":
                return (str2 == null || (aVarM36757i = m36757i(str2)) == null || (iM36769a = aVarM36757i.m36769a()) == 0 || iM36769a == 16) ? false : true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m36750b(String str, String str2) {
        return m36752d(str, str2) != null;
    }

    /* JADX INFO: renamed from: c */
    public static String m36751c(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : AbstractC0144e0.m434u1(str)) {
            String strM36755g = m36755g(str2);
            if (strM36755g != null && m36763o(strM36755g)) {
                return strM36755g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static String m36752d(String str, String str2) {
        if (str != null && str2 != null) {
            String[] strArrM434u1 = AbstractC0144e0.m434u1(str);
            StringBuilder sb = new StringBuilder();
            for (String str3 : strArrM434u1) {
                if (str2.equals(m36755g(str3))) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static String m36753e(String str) {
        ArrayList arrayList = f34437a;
        if (arrayList.size() <= 0) {
            return null;
        }
        AbstractC3307b.m14783a(arrayList.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static int m36754f(String str, String str2) {
        a aVarM36757i;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (aVarM36757i = m36757i(str2)) == null) {
                    return 0;
                }
                return aVarM36757i.m36769a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/dsd":
                return 31;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m36755g(String str) {
        a aVarM36757i;
        String strM36756h = null;
        if (str == null) {
            return null;
        }
        String strM5596f = AbstractC1303c.m5596f(str.trim());
        if (strM5596f.startsWith("avc1") || strM5596f.startsWith("avc3")) {
            return "video/avc";
        }
        if (strM5596f.startsWith("hev1") || strM5596f.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strM5596f.startsWith("vvc1") || strM5596f.startsWith("vvi1")) {
            return "video/vvc";
        }
        if (strM5596f.startsWith("dvav") || strM5596f.startsWith("dva1") || strM5596f.startsWith("dvhe") || strM5596f.startsWith("dvh1") || strM5596f.startsWith("dav1")) {
            return "video/dolby-vision";
        }
        if (strM5596f.startsWith("av01")) {
            return "video/av01";
        }
        if (strM5596f.startsWith("vp9") || strM5596f.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
        }
        if (strM5596f.startsWith("vp8") || strM5596f.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
        }
        if (strM5596f.startsWith("mp4a")) {
            if (strM5596f.startsWith("mp4a.") && (aVarM36757i = m36757i(strM5596f)) != null) {
                strM36756h = m36756h(aVarM36757i.f34439a);
            }
            return strM36756h == null ? "audio/mp4a-latm" : strM36756h;
        }
        if (strM5596f.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (strM5596f.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (strM5596f.startsWith("ac-3") || strM5596f.startsWith("dac3")) {
            return "audio/ac3";
        }
        if (strM5596f.startsWith("ec-3") || strM5596f.startsWith("dec3")) {
            return "audio/eac3";
        }
        if (strM5596f.startsWith("ec+3")) {
            return "audio/eac3-joc";
        }
        if (strM5596f.startsWith("ac-4") || strM5596f.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (strM5596f.startsWith("dtsc")) {
            return "audio/vnd.dts";
        }
        if (strM5596f.startsWith("dtse")) {
            return "audio/vnd.dts.hd;profile=lbr";
        }
        if (strM5596f.startsWith("dtsh") || strM5596f.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
        }
        if (strM5596f.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (strM5596f.startsWith("opus")) {
            return "audio/opus";
        }
        if (strM5596f.startsWith("vorbis")) {
            return "audio/vorbis";
        }
        if (strM5596f.startsWith("flac")) {
            return "audio/flac";
        }
        if (strM5596f.startsWith("stpp")) {
            return "application/ttml+xml";
        }
        if (strM5596f.startsWith("wvtt")) {
            return "text/vtt";
        }
        if (strM5596f.contains("cea708")) {
            return "application/cea-708";
        }
        return (strM5596f.contains("eia608") || strM5596f.contains("cea608")) ? "application/cea-608" : m36753e(strM5596f);
    }

    /* JADX INFO: renamed from: h */
    public static String m36756h(int i8) {
        if (i8 == 32) {
            return "video/mp4v-es";
        }
        if (i8 == 33) {
            return "video/avc";
        }
        if (i8 == 35) {
            return "video/hevc";
        }
        if (i8 == 64) {
            return "audio/mp4a-latm";
        }
        if (i8 == 163) {
            return "video/wvc1";
        }
        if (i8 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i8 == 221) {
            return "audio/vorbis";
        }
        if (i8 == 165) {
            return "audio/ac3";
        }
        if (i8 == 166) {
            return "audio/eac3";
        }
        switch (i8) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i8) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* JADX INFO: renamed from: i */
    static a m36757i(String str) {
        Matcher matcher = f34438b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) AbstractC1315o.m5662p(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new a(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private static String m36758j(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* JADX INFO: renamed from: k */
    public static int m36759k(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m36763o(str)) {
            return 1;
        }
        if (m36767s(str)) {
            return 2;
        }
        if (m36766r(str)) {
            return 3;
        }
        if (m36765q(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str) || "application/x-itut-t35".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        return m36760l(str);
    }

    /* JADX INFO: renamed from: l */
    private static int m36760l(String str) {
        ArrayList arrayList = f34437a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        AbstractC3307b.m14783a(arrayList.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public static int m36761m(String str) {
        return m36759k(m36755g(str));
    }

    /* JADX INFO: renamed from: n */
    public static String m36762n(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : AbstractC0144e0.m434u1(str)) {
            String strM36755g = m36755g(str2);
            if (strM36755g != null && m36767s(strM36755g)) {
                return strM36755g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m36763o(String str) {
        return "audio".equals(m36758j(str));
    }

    /* JADX INFO: renamed from: p */
    public static boolean m36764p(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1") || str.startsWith("dav1")) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        return (str2.startsWith("dvhe") && str.startsWith("hev1")) || (str2.startsWith("dvh1") && str.startsWith("hvc1")) || ((str2.startsWith("dvav") && str.startsWith("avc3")) || ((str2.startsWith("dva1") && str.startsWith("avc1")) || (str2.startsWith("dav1") && str.startsWith("av01"))));
    }

    /* JADX INFO: renamed from: q */
    public static boolean m36765q(String str) {
        return "image".equals(m36758j(str)) || "application/x-image-uri".equals(str);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m36766r(String str) {
        return "text".equals(m36758j(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m36767s(String str) {
        return "video".equals(m36758j(str));
    }

    /* JADX INFO: renamed from: t */
    public static String m36768t(String str) {
        if (str == null) {
            return null;
        }
        String strM5596f = AbstractC1303c.m5596f(str);
        strM5596f.getClass();
        switch (strM5596f) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return strM5596f;
        }
    }
}
