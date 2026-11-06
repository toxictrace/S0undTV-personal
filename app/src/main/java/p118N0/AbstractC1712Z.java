package p118N0;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0151i;
import p010B0.AbstractC0172u;
import p019C0.AbstractC0235h;
import p086J4.AbstractC1303c;
import p095K4.AbstractC1451w;
import p463y0.AbstractC7848F;
import p463y0.C7879n;
import p463y0.C7889x;

/* JADX INFO: renamed from: N0.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1712Z {

    /* JADX INFO: renamed from: a */
    private static final HashMap f7508a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static int f7509b = -1;

    /* JADX INFO: renamed from: N0.Z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public final String f7510a;

        /* JADX INFO: renamed from: b */
        public final boolean f7511b;

        /* JADX INFO: renamed from: c */
        public final boolean f7512c;

        public b(String str, boolean z8, boolean z9) {
            this.f7510a = str;
            this.f7511b = z8;
            this.f7512c = z9;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == b.class) {
                b bVar = (b) obj;
                if (TextUtils.equals(this.f7510a, bVar.f7510a) && this.f7511b == bVar.f7511b && this.f7512c == bVar.f7512c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f7510a.hashCode() + 31) * 31) + (this.f7511b ? 1231 : 1237)) * 31) + (this.f7512c ? 1231 : 1237);
        }
    }

    /* JADX INFO: renamed from: N0.Z$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c extends Exception {
        private c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* JADX INFO: renamed from: N0.Z$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface d {
        /* JADX INFO: renamed from: a */
        MediaCodecInfo mo8181a(int i8);

        /* JADX INFO: renamed from: b */
        boolean mo8182b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: c */
        boolean mo8183c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: d */
        int mo8184d();

        /* JADX INFO: renamed from: e */
        boolean mo8185e();
    }

    /* JADX INFO: renamed from: N0.Z$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e implements d {
        private e() {
        }

        @Override // p118N0.AbstractC1712Z.d
        /* JADX INFO: renamed from: a */
        public MediaCodecInfo mo8181a(int i8) {
            return MediaCodecList.getCodecInfoAt(i8);
        }

        @Override // p118N0.AbstractC1712Z.d
        /* JADX INFO: renamed from: b */
        public boolean mo8182b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // p118N0.AbstractC1712Z.d
        /* JADX INFO: renamed from: c */
        public boolean mo8183c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // p118N0.AbstractC1712Z.d
        /* JADX INFO: renamed from: d */
        public int mo8184d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // p118N0.AbstractC1712Z.d
        /* JADX INFO: renamed from: e */
        public boolean mo8185e() {
            return false;
        }
    }

    /* JADX INFO: renamed from: N0.Z$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class f implements d {

        /* JADX INFO: renamed from: a */
        private final int f7513a;

        /* JADX INFO: renamed from: b */
        private MediaCodecInfo[] f7514b;

        public f(boolean z8, boolean z9, boolean z10) {
            this.f7513a = (z8 || z9 || z10) ? 1 : 0;
        }

        /* JADX INFO: renamed from: f */
        private void m8186f() {
            if (this.f7514b == null) {
                this.f7514b = new MediaCodecList(this.f7513a).getCodecInfos();
            }
        }

        @Override // p118N0.AbstractC1712Z.d
        /* JADX INFO: renamed from: a */
        public MediaCodecInfo mo8181a(int i8) {
            m8186f();
            return this.f7514b[i8];
        }

        @Override // p118N0.AbstractC1712Z.d
        /* JADX INFO: renamed from: b */
        public boolean mo8182b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // p118N0.AbstractC1712Z.d
        /* JADX INFO: renamed from: c */
        public boolean mo8183c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // p118N0.AbstractC1712Z.d
        /* JADX INFO: renamed from: d */
        public int mo8184d() {
            m8186f();
            return this.f7514b.length;
        }

        @Override // p118N0.AbstractC1712Z.d
        /* JADX INFO: renamed from: e */
        public boolean mo8185e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0.Z$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface g {
        /* JADX INFO: renamed from: a */
        int mo8152a(Object obj);
    }

    /* JADX INFO: renamed from: A */
    private static void m8153A(List list, final g gVar) {
        Collections.sort(list, new Comparator() { // from class: N0.X
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC1712Z.m8155a(gVar, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: B */
    private static boolean m8154B() {
        return !Objects.equals(Build.MANUFACTURER, "Google");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m8155a(g gVar, Object obj, Object obj2) {
        return gVar.mo8152a(obj2) - gVar.mo8152a(obj);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m8156b(C1690C c1690c) {
        return (c1690c.f7405i ? 2 : 0) + (!c1690c.f7406j ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m8157c(Context context, C7889x c7889x, C1690C c1690c) {
        return c1690c.m8022r(context, c7889x) ? 1 : 0;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m8158d(C1690C c1690c) {
        String str = c1690c.f7397a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: renamed from: e */
    private static void m8159e(String str, List list) {
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && list.size() == 1 && ((C1690C) list.get(0)).f7397a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(C1690C.m8000G("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            m8153A(list, new g() { // from class: N0.W
                @Override // p118N0.AbstractC1712Z.g
                /* JADX INFO: renamed from: a */
                public final int mo8152a(Object obj) {
                    return AbstractC1712Z.m8158d((C1690C) obj);
                }
            });
        }
        if (Build.VERSION.SDK_INT >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((C1690C) list.get(0)).f7397a)) {
            return;
        }
        list.add((C1690C) list.remove(0));
    }

    /* JADX INFO: renamed from: f */
    public static MediaCodecInfo.CodecProfileLevel m8160f(int i8, int i9) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i8;
        codecProfileLevel.level = i9;
        return codecProfileLevel;
    }

    /* JADX INFO: renamed from: g */
    public static String m8161g(C7889x c7889x) {
        AbstractC0151i.a aVarM457A;
        if ("audio/eac3-joc".equals(c7889x.f34893q)) {
            if (m8154B()) {
                return "audio/eac3";
            }
            return null;
        }
        if ("audio/vnd.dts.hd".equals(c7889x.f34893q) || "audio/vnd.dts.uhd;profile=p2".equals(c7889x.f34893q)) {
            return "audio/vnd.dts";
        }
        if ("video/dolby-vision".equals(c7889x.f34893q) && (aVarM457A = AbstractC0151i.m457A(c7889x)) != null && aVarM457A.m501c()) {
            int iM500b = aVarM457A.m500b();
            if (iM500b == 16 || iM500b == 256) {
                return "video/hevc";
            }
            if (iM500b == 512) {
                return "video/avc";
            }
            if (iM500b == 1024) {
                C7879n c7879n = c7889x.f34863I;
                if (c7879n != null && c7879n.f34775c == 6 && c7879n.f34774b == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(c7889x.f34893q)) {
            return "video/hevc";
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static List m8162h(InterfaceC1703P interfaceC1703P, C7889x c7889x, boolean z8, boolean z9) {
        String strM8161g = m8161g(c7889x);
        return strM8161g == null ? AbstractC1451w.m6715B() : interfaceC1703P.mo8146a(strM8161g, z8, z9);
    }

    /* JADX INFO: renamed from: i */
    private static String m8163i(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static C1690C m8164j(String str, boolean z8, boolean z9) {
        List listM8165k = m8165k(str, z8, z9);
        if (listM8165k.isEmpty()) {
            return null;
        }
        return (C1690C) listM8165k.get(0);
    }

    /* JADX INFO: renamed from: k */
    public static synchronized List m8165k(String str, boolean z8, boolean z9) {
        try {
            b bVar = new b(str, z8, z9);
            HashMap map = f7508a;
            List list = (List) map.get(bVar);
            if (list != null) {
                return list;
            }
            ArrayList arrayListM8166l = m8166l(bVar, new f(z8, z9, str.equals("video/mv-hevc")));
            if (z8 && arrayListM8166l.isEmpty() && Build.VERSION.SDK_INT == 23) {
                arrayListM8166l = m8166l(bVar, new e());
                if (!arrayListM8166l.isEmpty()) {
                    AbstractC0172u.m613h("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((C1690C) arrayListM8166l.get(0)).f7397a);
                }
            }
            m8159e(str, arrayListM8166l);
            AbstractC1451w abstractC1451wM6729x = AbstractC1451w.m6729x(arrayListM8166l);
            map.put(bVar, abstractC1451wM6729x);
            return abstractC1451wM6729x;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b A[PHI: r16
      0x008b: PHI (r16v9 boolean) = (r16v5 boolean), (r16v11 boolean) binds: [B:41:0x009b, B:33:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa A[Catch: Exception -> 0x0144, TRY_ENTER, TryCatch #4 {Exception -> 0x0144, blocks: (B:3:0x0008, B:5:0x001b, B:68:0x0119, B:8:0x002b, B:11:0x0036, B:62:0x00f2, B:65:0x00fa, B:67:0x0100, B:69:0x0121, B:70:0x0142), top: B:83:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0121 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: l */
    private static ArrayList m8166l(b bVar, d dVar) throws c {
        int i8;
        boolean z8;
        boolean z9;
        b bVar2 = bVar;
        try {
            ArrayList arrayList = new ArrayList();
            String str = bVar2.f7510a;
            int iMo8184d = dVar.mo8184d();
            boolean zMo8185e = dVar.mo8185e();
            int i9 = 0;
            while (i9 < iMo8184d) {
                MediaCodecInfo mediaCodecInfoMo8181a = dVar.mo8181a(i9);
                if (m8172r(mediaCodecInfoMo8181a)) {
                    z8 = zMo8185e;
                    i8 = i9;
                } else {
                    String name = mediaCodecInfoMo8181a.getName();
                    if (m8174t(mediaCodecInfoMo8181a, name, zMo8185e, str)) {
                        int i10 = i9;
                        String strM8163i = m8163i(mediaCodecInfoMo8181a, name, str);
                        if (strM8163i == null) {
                            z8 = zMo8185e;
                            i8 = i10;
                        } else {
                            boolean z10 = zMo8185e;
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoMo8181a.getCapabilitiesForType(strM8163i);
                                boolean zMo8182b = dVar.mo8182b("tunneled-playback", strM8163i, capabilitiesForType);
                                boolean zMo8183c = dVar.mo8183c("tunneled-playback", strM8163i, capabilitiesForType);
                                boolean z11 = bVar2.f7512c;
                                if ((z11 || !zMo8183c) && (!z11 || zMo8182b)) {
                                    boolean zMo8182b2 = dVar.mo8182b("secure-playback", strM8163i, capabilitiesForType);
                                    boolean zMo8183c2 = dVar.mo8183c("secure-playback", strM8163i, capabilitiesForType);
                                    boolean z12 = bVar2.f7511b;
                                    if ((z12 || !zMo8183c2) && (!z12 || zMo8182b2)) {
                                        try {
                                            boolean zM8175u = m8175u(mediaCodecInfoMo8181a, str);
                                            try {
                                                boolean zM8177w = m8177w(mediaCodecInfoMo8181a, str);
                                                boolean zM8179y = m8179y(mediaCodecInfoMo8181a);
                                                if (z10) {
                                                    z9 = zM8179y;
                                                    if (bVar2.f7511b == zMo8182b2) {
                                                        z8 = z10;
                                                        boolean z13 = z9;
                                                        i8 = i10;
                                                        try {
                                                            arrayList.add(C1690C.m8000G(name, str, strM8163i, capabilitiesForType, zM8175u, zM8177w, z13, false, false));
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            if (Build.VERSION.SDK_INT == 23) {
                                                            }
                                                            AbstractC0172u.m608c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strM8163i + ")");
                                                            throw e;
                                                        }
                                                    }
                                                } else {
                                                    z9 = zM8179y;
                                                }
                                                if (!z10) {
                                                    try {
                                                        if (!bVar2.f7511b) {
                                                            z8 = z10;
                                                            boolean z14 = z9;
                                                            i8 = i10;
                                                            arrayList.add(C1690C.m8000G(name, str, strM8163i, capabilitiesForType, zM8175u, zM8177w, z14, false, false));
                                                        }
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        i8 = i10;
                                                        z8 = z10;
                                                        if (Build.VERSION.SDK_INT == 23 || arrayList.isEmpty()) {
                                                            AbstractC0172u.m608c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strM8163i + ")");
                                                            throw e;
                                                        }
                                                        AbstractC0172u.m608c("MediaCodecUtil", "Skipping codec " + name + " (failed to query capabilities)");
                                                        i9 = i8 + 1;
                                                        bVar2 = bVar;
                                                        zMo8185e = z8;
                                                    }
                                                }
                                                z8 = z10;
                                                boolean z15 = z9;
                                                i8 = i10;
                                                if (!z8 && zMo8182b2) {
                                                    try {
                                                        arrayList.add(C1690C.m8000G(name + ".secure", str, strM8163i, capabilitiesForType, zM8175u, zM8177w, z15, false, true));
                                                        break;
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        if (Build.VERSION.SDK_INT == 23) {
                                                        }
                                                        AbstractC0172u.m608c("MediaCodecUtil", "Failed to query codec " + r6 + " (" + strM8163i + ")");
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                i8 = i10;
                                                z8 = z10;
                                            }
                                        } catch (Exception e13) {
                                            e = e13;
                                            z8 = z10;
                                            i8 = i10;
                                        }
                                    } else {
                                        i8 = i10;
                                        z8 = z10;
                                    }
                                } else {
                                    i8 = i10;
                                    z8 = z10;
                                }
                            } catch (Exception e14) {
                                e = e14;
                                i8 = i10;
                                z8 = z10;
                            }
                        }
                    } else {
                        z8 = zMo8185e;
                        i8 = i9;
                    }
                }
                i9 = i8 + 1;
                bVar2 = bVar;
                zMo8185e = z8;
            }
            return arrayList;
        } catch (Exception e15) {
            throw new c(e15);
        }
    }

    /* JADX INFO: renamed from: m */
    public static List m8167m(InterfaceC1703P interfaceC1703P, C7889x c7889x, boolean z8, boolean z9) {
        List listMo8146a = interfaceC1703P.mo8146a(c7889x.f34893q, z8, z9);
        return AbstractC1451w.m6726u().m6737j(listMo8146a).m6737j(m8162h(interfaceC1703P, c7889x, z8, z9)).m6738k();
    }

    /* JADX INFO: renamed from: n */
    public static List m8168n(final Context context, List list, final C7889x c7889x) {
        ArrayList arrayList = new ArrayList(list);
        m8153A(arrayList, new g() { // from class: N0.V
            @Override // p118N0.AbstractC1712Z.g
            /* JADX INFO: renamed from: a */
            public final int mo8152a(Object obj) {
                return AbstractC1712Z.m8157c(context, c7889x, (C1690C) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public static List m8169o(List list) {
        ArrayList arrayList = new ArrayList(list);
        m8153A(arrayList, new g() { // from class: N0.Y
            @Override // p118N0.AbstractC1712Z.g
            /* JADX INFO: renamed from: a */
            public final int mo8152a(Object obj) {
                return AbstractC1712Z.m8156b((C1690C) obj);
            }
        });
        return AbstractC1451w.m6729x(arrayList);
    }

    /* JADX INFO: renamed from: p */
    public static C1690C m8170p() {
        return m8164j("audio/raw", false, false);
    }

    /* JADX INFO: renamed from: q */
    public static AbstractC0151i.a m8171q(C7889x c7889x) {
        String strM892h = AbstractC0235h.m892h(c7889x.f34896t);
        if (strM892h == null) {
            return null;
        }
        return AbstractC0151i.m497y(strM892h, AbstractC0144e0.m428s1(strM892h.trim(), "\\."), c7889x.f34863I);
    }

    /* JADX INFO: renamed from: r */
    private static boolean m8172r(MediaCodecInfo mediaCodecInfo) {
        return Build.VERSION.SDK_INT >= 29 && m8173s(mediaCodecInfo);
    }

    /* JADX INFO: renamed from: s */
    private static boolean m8173s(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* JADX INFO: renamed from: t */
    private static boolean m8174t(MediaCodecInfo mediaCodecInfo, String str, boolean z8, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z8 && str.endsWith(".secure"))) {
            return false;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Build.MANUFACTURER))) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        return (i8 == 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    private static boolean m8175u(MediaCodecInfo mediaCodecInfo, String str) {
        return Build.VERSION.SDK_INT >= 29 ? m8176v(mediaCodecInfo) : !m8177w(mediaCodecInfo, str);
    }

    /* JADX INFO: renamed from: v */
    private static boolean m8176v(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* JADX INFO: renamed from: w */
    private static boolean m8177w(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m8178x(mediaCodecInfo);
        }
        if (AbstractC7848F.m36763o(str)) {
            return true;
        }
        String strM5596f = AbstractC1303c.m5596f(mediaCodecInfo.getName());
        if (strM5596f.startsWith("arc.")) {
            return false;
        }
        return strM5596f.startsWith("omx.google.") || strM5596f.startsWith("omx.ffmpeg.") || (strM5596f.startsWith("omx.sec.") && strM5596f.contains(".sw.")) || strM5596f.equals("omx.qcom.video.decoder.hevcswvdec") || strM5596f.startsWith("c2.android.") || strM5596f.startsWith("c2.google.") || !(strM5596f.startsWith("omx.") || strM5596f.startsWith("c2."));
    }

    /* JADX INFO: renamed from: x */
    private static boolean m8178x(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* JADX INFO: renamed from: y */
    private static boolean m8179y(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m8180z(mediaCodecInfo);
        }
        String strM5596f = AbstractC1303c.m5596f(mediaCodecInfo.getName());
        return (strM5596f.startsWith("omx.google.") || strM5596f.startsWith("c2.android.") || strM5596f.startsWith("c2.google.")) ? false : true;
    }

    /* JADX INFO: renamed from: z */
    private static boolean m8180z(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }
}
