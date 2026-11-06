package p061G6;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Log;
import com.google.gson.C5653e;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.google.gson.C5677l;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p034D6.C0354d;
import p034D6.C0358h;
import p034D6.C0362l;
import p034D6.EnumC0356f;
import p089J7.AbstractC1335G;
import p089J7.C1331C;
import p089J7.C1334F;
import p089J7.C1336H;
import p102L2.AbstractC1541a;
import p115M6.AbstractC1622L;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.C1623M;
import p115M6.C1634Y;
import p433u6.AbstractC7453t;

/* JADX INFO: renamed from: G6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C0737e {

    /* JADX INFO: renamed from: k */
    private static String f3200k;

    /* JADX INFO: renamed from: a */
    private AbstractC1641d.g f3202a;

    /* JADX INFO: renamed from: b */
    private b f3203b;

    /* JADX INFO: renamed from: c */
    private String f3204c;

    /* JADX INFO: renamed from: d */
    private WeakReference f3205d;

    /* JADX INFO: renamed from: g */
    private C5675j f3208g;

    /* JADX INFO: renamed from: i */
    private static final Map f3198i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: j */
    private static AbstractC1641d.k f3199j = AbstractC1641d.k.NONE;

    /* JADX INFO: renamed from: l */
    private static final Pattern f3201l = Pattern.compile("(\\d+)p(\\d+)?");

    /* JADX INFO: renamed from: e */
    private Boolean f3206e = Boolean.FALSE;

    /* JADX INFO: renamed from: f */
    private String f3207f = "";

    /* JADX INFO: renamed from: h */
    private long f3209h = -1;

    /* JADX INFO: renamed from: G6.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f3210a;

        static {
            int[] iArr = new int[AbstractC1641d.k.values().length];
            f3210a = iArr;
            try {
                iArr[AbstractC1641d.k.CUSTOM1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3210a[AbstractC1641d.k.CUSTOM2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3210a[AbstractC1641d.k.CUSTOM3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: G6.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo3457a(ArrayList arrayList, String str);
    }

    public C0737e(Context context, String str, AbstractC1641d.g gVar, b bVar) {
        this.f3202a = gVar;
        this.f3203b = bVar;
        this.f3204c = str;
        this.f3205d = new WeakReference(context);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m3458a(final C0737e c0737e) {
        final ArrayList arrayListM3468l;
        AbstractC1641d.g gVar = c0737e.f3202a;
        if (gVar == AbstractC1641d.g.CLIP) {
            arrayListM3468l = c0737e.m3466j(c0737e.f3204c);
        } else {
            arrayListM3468l = gVar == AbstractC1641d.g.LIVE ? c0737e.m3468l(c0737e.f3204c) : c0737e.m3474r(c0737e.m3470n(c0737e.f3204c));
        }
        AbstractC1541a.m7236b(new AbstractC1541a.d() { // from class: G6.c
            @Override // p102L2.AbstractC1541a.d
            /* JADX INFO: renamed from: a */
            public final void mo95a() {
                C0737e c0737e2 = this.f3196a;
                c0737e2.f3203b.mo3457a(arrayListM3468l, c0737e2.f3207f);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m3461d(C0358h c0358h, C0737e c0737e, Runnable runnable, ArrayList arrayList, String str) {
        c0358h.m1546q0(false);
        if (arrayList.isEmpty()) {
            return;
        }
        c0358h.m1481F0(str);
        c0358h.m1493L0(arrayList);
        c0358h.m1550s0(((C0362l) arrayList.get(0)).m1613b(), c0737e.f3209h);
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m3462e(ArrayList arrayList) {
        if (C1634Y.m7685c()) {
            int size = arrayList.size();
            String str = null;
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                String strM1613b = ((C0362l) obj).m1613b();
                if (strM1613b.contains("/chunked/")) {
                    return;
                }
                if (str == null && strM1613b.endsWith("/index-dvr.m3u8")) {
                    str = strM1613b;
                }
            }
            if (str == null) {
                return;
            }
            String strReplaceFirst = str.replaceFirst("/[^/]+/index-dvr\\.m3u8$", "/chunked/index-dvr.m3u8");
            try {
                C1336H c1336hMo6046f = AbstractC1622L.m7628d().mo5793a(new C1334F.a().m5894s(strReplaceFirst).m5878b()).mo6046f();
                try {
                    if (c1336hMo6046f.m5913J0()) {
                        arrayList.add(new C0362l("Source", strReplaceFirst));
                        Log.d("GetHLSinBackground", this.f3204c + ": added the hidden source " + strReplaceFirst);
                    }
                    c1336hMo6046f.close();
                } catch (Throwable th) {
                    if (c1336hMo6046f != null) {
                        try {
                            c1336hMo6046f.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m3463f(String str, String str2, Long l8) {
        C0354d c0354d = (C0354d) f3198i.get(str);
        if (c0354d != null) {
            c0354d.m1461k(str2);
            c0354d.m1459i(EnumC0356f.DONE);
            c0354d.m1458h(l8.longValue());
        }
    }

    /* JADX INFO: renamed from: g */
    private static String m3464g() {
        for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
            String className = stackTraceElement.getClassName();
            if (!className.startsWith(C0737e.class.getName())) {
                String strSubstring = className.substring(className.lastIndexOf(46) + 1);
                if (strSubstring.indexOf(36) > 0) {
                    strSubstring = strSubstring.substring(0, strSubstring.indexOf(36));
                }
                String methodName = stackTraceElement.getMethodName();
                if (methodName.startsWith("lambda$") && methodName.split("\\$").length > 1) {
                    methodName = methodName.split("\\$")[1];
                }
                return strSubstring + "." + methodName + " (" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
            }
        }
        return "unknown";
    }

    /* JADX INFO: renamed from: i */
    private String m3465i(String str) {
        C0354d c0354d = (C0354d) f3198i.get(str);
        if (c0354d == null || c0354d.m1454c() == EnumC0356f.LOADING) {
            return null;
        }
        return c0354d.m1453b();
    }

    /* JADX INFO: renamed from: j */
    private ArrayList m3466j(String str) {
        ArrayList arrayList = new ArrayList();
        String str2 = String.format("{\"query\":\"query {\\r\\n  clip(slug: \\\"%s\\\") {\\r\\n    playbackAccessToken(params: {platform: \\\"web\\\", playerBackend: \\\"mediaplayer\\\", playerType: \\\"site\\\"}) {\\r\\n      signature\\r\\n      value\\r\\n    }\\r\\n    videoQualities {\\r\\n      quality\\r\\n      sourceURL\\r\\n    }\\r\\n  }\\r\\n}\",\"variables\":{}}", str);
        try {
            HashMap map = new HashMap();
            map.put("Client-ID", "kd1unb4b3q4t58fwlpcbzcbnm76a8fp");
            C5675j c5675jM28183m = new C5677l().m28327a(m3476t("https://gql.twitch.tv/gql", str2, map)).m28183m();
            if (c5675jM28183m != null) {
                C5675j c5675jM28319D = c5675jM28183m.m28319D("data").m28319D("clip");
                C5675j c5675jM28319D2 = c5675jM28319D.m28319D("playbackAccessToken");
                String strMo28179r = c5675jM28319D2.m28317B("signature").mo28179r();
                String strEncode = URLEncoder.encode(c5675jM28319D2.m28317B("value").mo28179r(), "utf-8");
                C5654f c5654fM28318C = c5675jM28319D.m28318C("videoQualities");
                if (c5654fM28318C != null && c5654fM28318C.size() > 0) {
                    arrayList.add(new C0362l("Source", c5654fM28318C.m28181z(0).m28183m().m28317B("sourceURL").mo28179r() + "?sig=" + strMo28179r + "&token=" + strEncode));
                    return arrayList;
                }
            }
            return arrayList;
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: k */
    private Long m3467k(String str) {
        return Long.valueOf(((C5675j) new C5653e().m28154l(str, C5675j.class)).m28317B("expires").mo28178o());
    }

    /* JADX INFO: renamed from: l */
    private ArrayList m3468l(String str) {
        String str2;
        Map map = f3198i;
        C0354d c0354d = (C0354d) map.get(str);
        if (c0354d != null && c0354d.m1454c() == EnumC0356f.DONE && c0354d.m1453b() != null && c0354d.m1457f() != null) {
            this.f3207f = c0354d.m1455d();
            this.f3209h = c0354d.m1452a();
            Log.d("GetHLSinBackground", str + ": found in cache, expires in " + m3477u(this.f3209h) + "s");
            return new ArrayList(c0354d.m1457f());
        }
        if (c0354d == null) {
            str2 = "not cached";
        } else if (c0354d.m1454c() == EnumC0356f.LOADING) {
            str2 = "another request is loading it";
        } else if (c0354d.m1453b() == null) {
            str2 = "expired, token expires in " + m3477u(c0354d.m1452a()) + "s";
        } else {
            str2 = "no qualities cached";
        }
        Log.d("GetHLSinBackground", str + ": not found in cache (" + str2 + "), loading");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strM3469m = m3469m(str);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        ArrayList arrayListM3474r = m3474r(strM3469m);
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        Log.d("GetHLSinBackground", str + ": loaded " + arrayListM3474r.size() + " qualities in " + (jElapsedRealtime3 - jElapsedRealtime) + "ms (access token " + (jElapsedRealtime2 - jElapsedRealtime) + "ms, master playlist " + (jElapsedRealtime3 - jElapsedRealtime2) + "ms)");
        C0354d c0354d2 = (C0354d) map.get(str);
        if (c0354d2 != null && strM3469m.equals(c0354d2.m1456e())) {
            this.f3209h = c0354d2.m1452a();
            if (!arrayListM3474r.isEmpty()) {
                c0354d2.m1462l(new ArrayList(arrayListM3474r));
                c0354d2.m1460j(this.f3207f);
            }
        }
        return arrayListM3474r;
    }

    /* JADX INFO: renamed from: m */
    private String m3469m(String str) {
        char c9;
        String strMo28179r;
        String strMo28179r2;
        String strM3465i = m3465i(str);
        if (strM3465i != null) {
            return strM3465i;
        }
        f3198i.put(str, new C0354d());
        long jM3467k = -1L;
        if (f3199j != AbstractC1641d.k.NONE && !f3200k.isEmpty()) {
            String strReplace = f3200k.replace("${channel}", str);
            if (!strReplace.contains("supported_codecs=")) {
                StringBuilder sb = new StringBuilder();
                sb.append(strReplace);
                sb.append(strReplace.contains("?") ? "&" : "?");
                sb.append("supported_codecs=");
                sb.append(C1634Y.m7684b());
                strReplace = sb.toString();
            }
            m3463f(str, strReplace, Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) + TimeUnit.MINUTES.toSeconds(15L)));
            return strReplace;
        }
        String strM7639f = AbstractC1640c.f7067Q.m7639f();
        String str2 = String.format("{\"query\":\"query {\\r\\n  streamPlaybackAccessToken(channelName: \\\"%s\\\", params: {\\r\\n    platform: \\\"%s\\\",\\r\\n    playerBackend:\\\"%s\\\"\\r\\n    playerType:\\\"%s\\\"\\r\\n  })    {    value    signature    __typename  }  \\r\\n}\",\"variables\":{}}", str, AbstractC1640c.f7067Q.m7636b(), AbstractC1640c.f7067Q.m7637c(), AbstractC1640c.f7067Q.m7638d());
        try {
            HashMap map = new HashMap();
            map.put("Client-ID", "kd1unb4b3q4t58fwlpcbzcbnm76a8fp");
            StringBuilder sb2 = new StringBuilder();
            c9 = 2;
            try {
                sb2.append("OAuth ");
                sb2.append(strM7639f);
                map.put("Authorization", sb2.toString());
                C5675j c5675jM28183m = new C5677l().m28327a(m3476t("https://gql.twitch.tv/gql", str2, map)).m28183m();
                if (c5675jM28183m != null) {
                    strMo28179r = c5675jM28183m.m28317B("data").m28183m().m28317B("streamPlaybackAccessToken").m28183m().m28317B("value").mo28179r();
                    try {
                        jM3467k = m3467k(strMo28179r);
                        m3481y(strMo28179r);
                        strMo28179r = URLEncoder.encode(strMo28179r, "utf-8");
                        strMo28179r2 = c5675jM28183m.m28317B("data").m28183m().m28317B("streamPlaybackAccessToken").m28183m().m28317B("signature").mo28179r();
                    } catch (Exception e9) {
                        e = e9;
                        e.printStackTrace();
                        AbstractC1642e.m7753b(e);
                        strMo28179r2 = "";
                    }
                } else {
                    strMo28179r2 = "";
                    strMo28179r = strMo28179r2;
                }
            } catch (Exception e10) {
                e = e10;
                strMo28179r = "";
                e.printStackTrace();
                AbstractC1642e.m7753b(e);
                strMo28179r2 = "";
                String strM7684b = C1634Y.m7684b();
                String str3 = "" + new Random().nextInt(6);
                Object[] objArr = new Object[5];
                objArr[0] = str;
                objArr[1] = strMo28179r;
                objArr[c9] = strMo28179r2;
                objArr[3] = strM7684b;
                objArr[4] = str3;
                String str4 = String.format("https://usher.ttvnw.net/api/channel/hls/%s.m3u8?player=twitchweb&&token=%s&sig=%s&allow_audio_only=true&allow_source=true&playlist_include_framerate=true&fast_bread=true&type=any&supported_codecs=%s&p=%s", objArr);
                m3463f(str, str4, jM3467k);
                return str4;
            }
        } catch (Exception e11) {
            e = e11;
            c9 = 2;
        }
        String strM7684b2 = C1634Y.m7684b();
        String str5 = "" + new Random().nextInt(6);
        Object[] objArr2 = new Object[5];
        objArr2[0] = str;
        objArr2[1] = strMo28179r;
        objArr2[c9] = strMo28179r2;
        objArr2[3] = strM7684b2;
        objArr2[4] = str5;
        String str6 = String.format("https://usher.ttvnw.net/api/channel/hls/%s.m3u8?player=twitchweb&&token=%s&sig=%s&allow_audio_only=true&allow_source=true&playlist_include_framerate=true&fast_bread=true&type=any&supported_codecs=%s&p=%s", objArr2);
        m3463f(str, str6, jM3467k);
        return str6;
    }

    /* JADX INFO: renamed from: n */
    private String m3470n(String str) {
        String strMo28179r;
        String strMo28179r2;
        C1623M c1623m = AbstractC1640c.f7067Q;
        if (c1623m != null && c1623m.m7639f() != null) {
            AbstractC1640c.f7067Q.m7639f();
        }
        String str2 = String.format("{\"query\":\"query {\\r\\n  videoPlaybackAccessToken(id: \\\"%s\\\", params: {\\r\\n    platform: \\\"%s\\\",\\r\\n    playerBackend:\\\"%s\\\"\\r\\n    playerType:\\\"%s\\\"\\r\\n  })    {    value    signature    __typename  }  \\r\\n}\",\"variables\":{}}", str, "android", "mediaplayer", "mobile");
        try {
            HashMap map = new HashMap();
            map.put("Client-ID", "kd1unb4b3q4t58fwlpcbzcbnm76a8fp");
            C5675j c5675jM28183m = new C5677l().m28327a(m3476t("https://gql.twitch.tv/gql", str2, map)).m28183m();
            if (c5675jM28183m != null) {
                strMo28179r = c5675jM28183m.m28317B("data").m28183m().m28317B("videoPlaybackAccessToken").m28183m().m28317B("value").mo28179r();
                try {
                    this.f3208g = new C5677l().m28327a(strMo28179r).m28183m();
                    strMo28179r = URLEncoder.encode(strMo28179r, "utf-8");
                    strMo28179r2 = c5675jM28183m.m28317B("data").m28183m().m28317B("videoPlaybackAccessToken").m28183m().m28317B("signature").mo28179r();
                } catch (Exception e9) {
                    e = e9;
                    e.printStackTrace();
                    AbstractC1642e.m7753b(e);
                    strMo28179r2 = "";
                }
            } else {
                strMo28179r2 = "";
                strMo28179r = strMo28179r2;
            }
        } catch (Exception e10) {
            e = e10;
            strMo28179r = "";
        }
        return String.format("https://usher.ttvnw.net/vod/%s.m3u8?player=twitchweb&&token=%s&sig=%s&allow_audio_only=true&allow_source=true&playlist_include_framerate=true&type=any&supported_codecs=%s&p=%s", str, strMo28179r, strMo28179r2, C1634Y.m7684b(), "" + new Random().nextInt(6));
    }

    /* JADX INFO: renamed from: o */
    private ArrayList m3471o(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile("((?<=NAME=\").+(?=\",)|http.+m3u8|PREMIUM_CONTENT)").matcher(str);
        if (this.f3202a == AbstractC1641d.g.VOD && (str.contains("vod_manifest_restricted") || str.contains("unauthorized_entitlements") || str.contains("Forbidden"))) {
            C5675j c5675j = this.f3208g;
            return AbstractC7453t.f32456a.m35108a((Context) this.f3205d.get(), this.f3204c, c5675j != null ? c5675j.m28319D("chansub").m28318C("restricted_bitrates") : null);
        }
        arrayList.add(new C0362l("Auto", str2));
        loop0: while (true) {
            String strGroup = "";
            String strGroup2 = strGroup;
            while (true) {
                if (!matcher.find()) {
                    break loop0;
                }
                if (strGroup.length() != 0) {
                    if (strGroup2.length() == 0) {
                        strGroup2 = matcher.group();
                        if (!strGroup2.equals("PREMIUM_CONTENT")) {
                            break;
                        }
                        break;
                    }
                    if (strGroup2.length() > 0 && strGroup.length() > 0) {
                        arrayList.add(new C0362l(strGroup, strGroup2));
                        break;
                    }
                } else {
                    strGroup = matcher.group();
                }
            }
        }
        if (this.f3202a == AbstractC1641d.g.VOD) {
            m3462e(arrayList);
        }
        m3480x(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public static void m3472p(Context context, final C0358h c0358h, boolean z8, final Runnable runnable) {
        c0358h.m1546q0(true);
        final C0737e c0737e = new C0737e(context, c0358h.m1474C(), c0358h.m1557w(), null);
        c0737e.f3203b = new b() { // from class: G6.a
            @Override // p061G6.C0737e.b
            /* JADX INFO: renamed from: a */
            public final void mo3457a(ArrayList arrayList, String str) {
                C0737e.m3461d(c0358h, c0737e, runnable, arrayList, str);
            }
        };
        c0737e.m3483z(Boolean.valueOf(z8));
        c0737e.m3482h();
    }

    /* JADX INFO: renamed from: q */
    public static void m3473q(SharedPreferences sharedPreferences) {
        AbstractC1641d.k kVar = AbstractC1641d.k.values()[Integer.parseInt(sharedPreferences.getString("pref_proxy_server_name", "0"))];
        int i8 = a.f3210a[kVar.ordinal()];
        String string = "";
        if (i8 == 1) {
            string = sharedPreferences.getString("pref_proxy_server_custom1_url", "");
        } else if (i8 == 2) {
            string = sharedPreferences.getString("pref_proxy_server_custom2_url", "");
        } else if (i8 == 3) {
            string = sharedPreferences.getString("pref_proxy_server_custom3_url", "");
        }
        m3478v(kVar, string);
    }

    /* JADX INFO: renamed from: r */
    private ArrayList m3474r(String str) {
        String strM3476t;
        if (str.isEmpty()) {
            return new ArrayList();
        }
        try {
            strM3476t = m3476t(str, null, new HashMap());
        } catch (Exception e9) {
            e9.printStackTrace();
            strM3476t = "";
        }
        new ArrayList();
        m3479w(strM3476t);
        return m3471o(strM3476t, str);
    }

    /* JADX INFO: renamed from: s */
    private static long m3475s(String str) {
        String lowerCase = str.toLowerCase();
        int i8 = (lowerCase.contains("source") || lowerCase.equals("chunked")) ? 1 : 0;
        if (lowerCase.contains("audio")) {
            return -1L;
        }
        Matcher matcher = f3201l.matcher(lowerCase);
        if (matcher.find()) {
            return (Long.parseLong(matcher.group(1)) * 10000) + ((matcher.group(2) != null ? Long.parseLong(matcher.group(2)) : 30L) * 10) + ((long) i8);
        }
        return i8 != 0 ? Long.MAX_VALUE : 0L;
    }

    /* JADX INFO: renamed from: t */
    private String m3476t(String str, String str2, Map map) {
        C1334F.a aVarM5894s = new C1334F.a().m5894s(str);
        for (Map.Entry entry : map.entrySet()) {
            aVarM5894s.m5888m((String) entry.getKey(), (String) entry.getValue());
        }
        if (str2 != null) {
            aVarM5894s.m5891p(AbstractC1335G.m5895c(str2, C1331C.m5773e("text/plain; charset=utf-8")));
        }
        C1336H c1336hMo6046f = AbstractC1622L.m7628d().mo5793a(aVarM5894s.m5878b()).mo6046f();
        try {
            String strM5955n = c1336hMo6046f.m5918b().m5955n();
            c1336hMo6046f.close();
            return strM5955n;
        } catch (Throwable th) {
            if (c1336hMo6046f != null) {
                try {
                    c1336hMo6046f.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: u */
    private static long m3477u(long j8) {
        return j8 - TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: v */
    public static void m3478v(AbstractC1641d.k kVar, String str) {
        if (kVar != f3199j || (kVar != AbstractC1641d.k.NONE && !str.equals(f3200k))) {
            f3198i.clear();
        }
        f3199j = kVar;
        if (kVar == AbstractC1641d.k.NONE) {
            return;
        }
        f3200k = str;
    }

    /* JADX INFO: renamed from: w */
    private void m3479w(String str) {
        try {
            Matcher matcher = Pattern.compile("MANIFEST-CLUSTER=\"(.*)\",ORIGIN=\"(.*)?(?=\",C)").matcher(str);
            String strGroup = "";
            while (matcher.find()) {
                strGroup = matcher.group(1);
            }
            if (strGroup.isEmpty()) {
                Matcher matcher2 = Pattern.compile("DATA-ID=\"MANIFEST-CLUSTER\",VALUE=\"([^\"]*)\"").matcher(str);
                if (matcher2.find()) {
                    strGroup = matcher2.group(1);
                }
            }
            this.f3207f = strGroup;
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: x */
    private static void m3480x(ArrayList arrayList) {
        C0362l c0362l = (arrayList.isEmpty() || !((C0362l) arrayList.get(0)).m1612a().equals("Auto")) ? null : (C0362l) arrayList.remove(0);
        Collections.sort(arrayList, new Comparator() { // from class: G6.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(C0737e.m3475s(((C0362l) obj2).m1612a()), C0737e.m3475s(((C0362l) obj).m1612a()));
            }
        });
        if (c0362l != null) {
            arrayList.add(0, c0362l);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m3482h() {
        Log.d("GetHLSinBackground", this.f3204c + ": " + this.f3202a + " stream URL requested by " + m3464g());
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: G6.b
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                C0737e.m3458a(this.f3195a);
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public void m3483z(Boolean bool) {
        this.f3206e = bool;
    }

    /* JADX INFO: renamed from: y */
    private void m3481y(String str) {
    }
}
