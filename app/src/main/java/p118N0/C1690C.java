package p118N0;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0151i;
import p010B0.AbstractC0172u;
import p055G0.C0628d;
import p086J4.AbstractC1315o;
import p086J4.AbstractC1320t;
import p086J4.AbstractC1322v;
import p086J4.InterfaceC1321u;
import p131O4.AbstractC1798h;
import p463y0.AbstractC7844B;
import p463y0.AbstractC7848F;
import p463y0.C7879n;
import p463y0.C7889x;

/* JADX INFO: renamed from: N0.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1690C {

    /* JADX INFO: renamed from: p */
    private static final InterfaceC1321u f7396p = AbstractC1322v.m5699a(new InterfaceC1321u() { // from class: N0.B
        @Override // p086J4.InterfaceC1321u
        public final Object get() {
            return AbstractC1798h.m8574q(AbstractC1320t.m5697d(AbstractC0144e0.m445y0("ro.vendor.api_level")));
        }
    });

    /* JADX INFO: renamed from: a */
    public final String f7397a;

    /* JADX INFO: renamed from: b */
    public final String f7398b;

    /* JADX INFO: renamed from: c */
    public final String f7399c;

    /* JADX INFO: renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f7400d;

    /* JADX INFO: renamed from: e */
    public final boolean f7401e;

    /* JADX INFO: renamed from: f */
    public final boolean f7402f;

    /* JADX INFO: renamed from: g */
    public final boolean f7403g;

    /* JADX INFO: renamed from: h */
    public final boolean f7404h;

    /* JADX INFO: renamed from: i */
    public final boolean f7405i;

    /* JADX INFO: renamed from: j */
    public final boolean f7406j;

    /* JADX INFO: renamed from: k */
    public final boolean f7407k;

    /* JADX INFO: renamed from: l */
    private final boolean f7408l;

    /* JADX INFO: renamed from: o */
    private float f7411o = -3.4028235E38f;

    /* JADX INFO: renamed from: m */
    private int f7409m = -1;

    /* JADX INFO: renamed from: n */
    private int f7410n = -1;

    C1690C(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f7397a = (String) AbstractC1315o.m5662p(str);
        this.f7398b = str2;
        this.f7399c = str3;
        this.f7400d = codecCapabilities;
        this.f7404h = z8;
        this.f7405i = z9;
        this.f7406j = z10;
        this.f7401e = z11;
        this.f7402f = z12;
        this.f7403g = z13;
        this.f7407k = z14;
        this.f7408l = AbstractC7848F.m36767s(str2);
    }

    /* JADX INFO: renamed from: A */
    private void m7994A(String str) {
        AbstractC0172u.m607b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.f7397a + ", " + this.f7398b + "] [" + AbstractC0144e0.f473e + "]");
    }

    /* JADX INFO: renamed from: B */
    private static boolean m7995B(String str) {
        return "audio/opus".equals(str);
    }

    /* JADX INFO: renamed from: C */
    private static boolean m7996C(String str) {
        return AbstractC7844B.m36653a() && Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* JADX INFO: renamed from: D */
    private static boolean m7997D() {
        Integer num = (Integer) f7396p.get();
        if (num == null || num.intValue() > 202604) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return str.equals("Xiaomi") || str.equals("OPPO") || str.equals("realme") || str.equals("motorola") || str.equals("LENOVO") || str.equals("Fairphone");
    }

    /* JADX INFO: renamed from: E */
    private static boolean m7998E(String str, int i8) {
        if (AbstractC7844B.m36653a() && "video/hevc".equals(str) && 2 == i8) {
            String str2 = Build.DEVICE;
            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    private static boolean m7999F(String str) {
        if (AbstractC7844B.m36653a()) {
            return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Build.DEVICE)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public static C1690C m8000G(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        return new C1690C(str, str2, str3, codecCapabilities, z8, z9, z10, (z11 || codecCapabilities == null || !m8008l(codecCapabilities)) ? false : true, codecCapabilities != null && m8014x(codecCapabilities), z12 || (codecCapabilities != null && m8013w(codecCapabilities)), m8011q(codecCapabilities));
    }

    /* JADX INFO: renamed from: b */
    private static int m8002b(String str, String str2, int i8) {
        int i9;
        if (i8 > 1 || ((Build.VERSION.SDK_INT >= 26 && i8 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i8;
        }
        if ("audio/ac3".equals(str2)) {
            i9 = 6;
        } else {
            i9 = "audio/eac3".equals(str2) ? 16 : 30;
        }
        AbstractC0172u.m613h("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i8 + " to " + i9 + "]");
        return i9;
    }

    /* JADX INFO: renamed from: d */
    private static Point m8003d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i8, int i9) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(AbstractC0144e0.m402k(i8, widthAlignment) * widthAlignment, AbstractC0144e0.m402k(i9, heightAlignment) * heightAlignment);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m8004e(MediaCodecInfo.VideoCapabilities videoCapabilities, int i8, int i9, double d9) {
        Range<Double> achievableFrameRatesFor;
        Point pointM8003d = m8003d(videoCapabilities, i8, i9);
        int i10 = pointM8003d.x;
        int i11 = pointM8003d.y;
        if (d9 == -1.0d || d9 < 1.0d) {
            return videoCapabilities.isSizeSupported(i10, i11);
        }
        double dFloor = Math.floor(d9);
        if (videoCapabilities.areSizeAndRateSupported(i10, i11, dFloor)) {
            return Build.VERSION.SDK_INT < 24 || (achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i10, i11)) == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private float m8005g(int i8, int i9) {
        float f9 = 1024.0f;
        if (m8026y(i8, i9, 1024.0f)) {
            return 1024.0f;
        }
        float f10 = 0.0f;
        while (true) {
            float f11 = f9 - f10;
            if (Math.abs(f11) <= 5.0f) {
                return f10;
            }
            float f12 = (f11 / 2.0f) + f10;
            if (m8026y(i8, i9, f12)) {
                f10 = f12;
            } else {
                f9 = f12;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static MediaCodecInfo.CodecProfileLevel[] m8006h(Context context, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        int i8 = ((codecCapabilities == null || (audioCapabilities = codecCapabilities.getAudioCapabilities()) == null) ? 2 : audioCapabilities.getMaxInputChannelCount()) > 18 ? 16 : 8;
        return AbstractC0144e0.m339J0(context) ? new MediaCodecInfo.CodecProfileLevel[]{AbstractC1712Z.m8160f(1026, i8)} : new MediaCodecInfo.CodecProfileLevel[]{AbstractC1712Z.m8160f(257, i8), AbstractC1712Z.m8160f(513, i8), AbstractC1712Z.m8160f(514, i8), AbstractC1712Z.m8160f(1026, i8), AbstractC1712Z.m8160f(1028, i8)};
    }

    /* JADX INFO: renamed from: i */
    private static MediaCodecInfo.CodecProfileLevel[] m8007i(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i8;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        if (iIntValue >= 180000000) {
            i8 = 1024;
        } else if (iIntValue >= 120000000) {
            i8 = 512;
        } else if (iIntValue >= 60000000) {
            i8 = 256;
        } else if (iIntValue >= 30000000) {
            i8 = 128;
        } else if (iIntValue >= 18000000) {
            i8 = 64;
        } else if (iIntValue >= 12000000) {
            i8 = 32;
        } else if (iIntValue >= 7200000) {
            i8 = 16;
        } else if (iIntValue >= 3600000) {
            i8 = 8;
        } else if (iIntValue >= 1800000) {
            i8 = 4;
        } else {
            i8 = iIntValue >= 800000 ? 2 : 1;
        }
        return new MediaCodecInfo.CodecProfileLevel[]{AbstractC1712Z.m8160f(1, i8)};
    }

    /* JADX INFO: renamed from: l */
    private static boolean m8008l(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* JADX INFO: renamed from: o */
    private boolean m8009o(Context context, C7889x c7889x, boolean z8) {
        AbstractC0151i.a aVarM457A = AbstractC0151i.m457A(c7889x);
        String str = c7889x.f34893q;
        if (str != null && str.equals("video/mv-hevc")) {
            String strM36768t = AbstractC7848F.m36768t(this.f7399c);
            if (strM36768t.equals("video/mv-hevc")) {
                return true;
            }
            if (strM36768t.equals("video/hevc")) {
                aVarM457A = AbstractC1712Z.m8171q(c7889x);
            }
        }
        if (aVarM457A == null) {
            return true;
        }
        if (!aVarM457A.m501c()) {
            return false;
        }
        int iM500b = aVarM457A.m500b();
        int iM499a = aVarM457A.m499a();
        if ("video/dolby-vision".equals(c7889x.f34893q)) {
            String str2 = this.f7398b;
            str2.getClass();
            switch (str2) {
                case "video/av01":
                case "video/hevc":
                    iM499a = 0;
                    iM500b = 2;
                    break;
                case "video/avc":
                    iM500b = 8;
                    iM499a = 0;
                    break;
            }
        }
        if (!this.f7408l && !this.f7398b.equals("audio/ac4") && iM500b != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM8019k = m8019k();
        if (this.f7398b.equals("audio/ac4") && codecProfileLevelArrM8019k.length == 0) {
            codecProfileLevelArrM8019k = m8006h(context, this.f7400d);
        }
        if (Build.VERSION.SDK_INT == 23 && "video/x-vnd.on2.vp9".equals(this.f7398b) && codecProfileLevelArrM8019k.length == 0) {
            codecProfileLevelArrM8019k = m8007i(this.f7400d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrM8019k) {
            if (codecProfileLevel.profile == iM500b && ((codecProfileLevel.level >= iM499a || !z8) && !m7998E(this.f7398b, iM500b))) {
                return true;
            }
        }
        m7994A("codec.profileLevel, " + c7889x.f34888l + ", " + this.f7399c);
        return false;
    }

    /* JADX INFO: renamed from: p */
    private boolean m8010p(C7889x c7889x) {
        return (Objects.equals(c7889x.f34893q, "audio/flac") && c7889x.f34868N == 22 && Build.VERSION.SDK_INT < 34 && this.f7397a.equals("c2.android.flac.decoder")) ? false : true;
    }

    /* JADX INFO: renamed from: q */
    private static boolean m8011q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Build.VERSION.SDK_INT >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface") && !m7997D();
    }

    /* JADX INFO: renamed from: u */
    private boolean m8012u(C7889x c7889x) {
        return this.f7398b.equals(c7889x.f34893q) || this.f7398b.equals(AbstractC1712Z.m8161g(c7889x));
    }

    /* JADX INFO: renamed from: w */
    private static boolean m8013w(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* JADX INFO: renamed from: x */
    private static boolean m8014x(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* JADX INFO: renamed from: z */
    private void m8015z(String str) {
        AbstractC0172u.m607b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.f7397a + ", " + this.f7398b + "] [" + AbstractC0144e0.f473e + "]");
    }

    /* JADX INFO: renamed from: c */
    public Point m8016c(int i8, int i9) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f7400d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m8003d(videoCapabilities, i8, i9);
    }

    /* JADX INFO: renamed from: f */
    public C0628d m8017f(C7889x c7889x, C7889x c7889x2) {
        C7889x c7889x3;
        C7889x c7889x4;
        int i8;
        int i9 = !Objects.equals(c7889x.f34893q, c7889x2.f34893q) ? 8 : 0;
        if (this.f7408l) {
            if (c7889x.f34858D != c7889x2.f34858D) {
                i9 |= 1024;
            }
            boolean z8 = (c7889x.f34900x == c7889x2.f34900x && c7889x.f34901y == c7889x2.f34901y) ? false : true;
            if (!this.f7401e && z8) {
                i9 |= 512;
            }
            if ((!C7879n.m36985h(c7889x.f34863I) || !C7879n.m36985h(c7889x2.f34863I)) && !Objects.equals(c7889x.f34863I, c7889x2.f34863I)) {
                i9 |= 2048;
            }
            if (m7996C(this.f7397a) && !c7889x.m37041f(c7889x2)) {
                i9 |= 2;
            }
            int i10 = c7889x.f34855A;
            if (i10 != -1 && (i8 = c7889x.f34856B) != -1 && i10 == c7889x2.f34855A && i8 == c7889x2.f34856B && z8) {
                i9 |= 2;
            }
            if (i9 == 0 && Objects.equals(c7889x2.f34893q, "video/dolby-vision")) {
                Pair pairM493u = AbstractC0151i.m493u(c7889x);
                Pair pairM493u2 = AbstractC0151i.m493u(c7889x2);
                if (pairM493u == null || pairM493u2 == null || !((Integer) pairM493u.first).equals(pairM493u2.first)) {
                    i9 |= 2;
                }
            }
            if (i9 == 0) {
                return new C0628d(this.f7397a, c7889x, c7889x2, c7889x.m37041f(c7889x2) ? 3 : 2, 0);
            }
            c7889x3 = c7889x;
            c7889x4 = c7889x2;
        } else {
            c7889x3 = c7889x;
            c7889x4 = c7889x2;
            if (c7889x3.f34865K != c7889x4.f34865K) {
                i9 |= 4096;
            }
            if (c7889x3.f34867M != c7889x4.f34867M) {
                i9 |= 8192;
            }
            if (c7889x3.f34868N != c7889x4.f34868N) {
                i9 |= 16384;
            }
            if (i9 == 0 && (this.f7398b.equals("audio/mp4a-latm") || this.f7398b.equals("audio/ac4"))) {
                Pair pairM493u3 = AbstractC0151i.m493u(c7889x3);
                Pair pairM493u4 = AbstractC0151i.m493u(c7889x4);
                if (pairM493u3 != null && pairM493u4 != null) {
                    int iIntValue = ((Integer) pairM493u3.first).intValue();
                    int iIntValue2 = ((Integer) pairM493u4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C0628d(this.f7397a, c7889x3, c7889x4, 3, 0);
                    }
                    if (this.f7398b.equals("audio/ac4") && pairM493u3.equals(pairM493u4)) {
                        return new C0628d(this.f7397a, c7889x3, c7889x4, 3, 0);
                    }
                }
            }
            if (i9 == 0 && (this.f7398b.equals("audio/eac3-joc") || this.f7398b.equals("audio/eac3"))) {
                return new C0628d(this.f7397a, c7889x3, c7889x4, 3, 0);
            }
            if (!c7889x3.m37041f(c7889x4)) {
                i9 |= 32;
            }
            if (m7995B(this.f7398b)) {
                i9 |= 2;
            }
            if (i9 == 0) {
                return new C0628d(this.f7397a, c7889x3, c7889x4, 1, 0);
            }
        }
        return new C0628d(this.f7397a, c7889x3, c7889x4, 0, i9);
    }

    /* JADX INFO: renamed from: j */
    public float m8018j(int i8, int i9) {
        if (!this.f7408l) {
            return -3.4028235E38f;
        }
        float f9 = this.f7411o;
        if (f9 != -3.4028235E38f && this.f7409m == i8 && this.f7410n == i9) {
            return f9;
        }
        float fM8005g = m8005g(i8, i9);
        this.f7411o = fM8005g;
        this.f7409m = i8;
        this.f7410n = i9;
        return fM8005g;
    }

    /* JADX INFO: renamed from: k */
    public MediaCodecInfo.CodecProfileLevel[] m8019k() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f7400d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* JADX INFO: renamed from: m */
    public boolean m8020m(int i8) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f7400d;
        if (codecCapabilities == null) {
            m7994A("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m7994A("channelCount.aCaps");
            return false;
        }
        if (m8002b(this.f7397a, this.f7398b, audioCapabilities.getMaxInputChannelCount()) >= i8) {
            return true;
        }
        m7994A("channelCount.support, " + i8);
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean m8021n(int i8) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f7400d;
        if (codecCapabilities == null) {
            m7994A("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m7994A("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i8)) {
            return true;
        }
        m7994A("sampleRate.support, " + i8);
        return false;
    }

    /* JADX INFO: renamed from: r */
    public boolean m8022r(Context context, C7889x c7889x) {
        return m8012u(c7889x) && m8009o(context, c7889x, false) && m8010p(c7889x);
    }

    /* JADX INFO: renamed from: s */
    public boolean m8023s(Context context, C7889x c7889x) {
        int i8;
        int i9;
        if (!m8012u(c7889x) || !m8009o(context, c7889x, true) || !m8010p(c7889x)) {
            return false;
        }
        if (!this.f7408l) {
            int i10 = c7889x.f34867M;
            return (i10 == -1 || m8021n(i10)) && ((i8 = c7889x.f34865K) == -1 || m8020m(i8));
        }
        int i11 = c7889x.f34900x;
        if (i11 <= 0 || (i9 = c7889x.f34901y) <= 0) {
            return true;
        }
        return m8026y(i11, i9, c7889x.f34857C);
    }

    /* JADX INFO: renamed from: t */
    public boolean m8024t() {
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(this.f7398b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m8019k()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public String toString() {
        return this.f7397a;
    }

    /* JADX INFO: renamed from: v */
    public boolean m8025v(C7889x c7889x) {
        if (this.f7408l) {
            return this.f7401e;
        }
        AbstractC0151i.a aVarM457A = AbstractC0151i.m457A(c7889x);
        return aVarM457A != null && aVarM457A.m501c() && aVarM457A.m500b() == 42;
    }

    /* JADX INFO: renamed from: y */
    public boolean m8026y(int i8, int i9, double d9) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f7400d;
        if (codecCapabilities == null) {
            m7994A("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m7994A("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int iM8034c = AbstractC1696I.m8034c(videoCapabilities, i8, i9, d9);
            if (iM8034c == 2) {
                return true;
            }
            if (iM8034c == 1) {
                m7994A("sizeAndRate.cover, " + i8 + "x" + i9 + "@" + d9);
                return false;
            }
        }
        if (!m8004e(videoCapabilities, i8, i9, d9)) {
            if (i8 >= i9 || !m7999F(this.f7397a) || !m8004e(videoCapabilities, i9, i8, d9)) {
                m7994A("sizeAndRate.support, " + i8 + "x" + i9 + "@" + d9);
                return false;
            }
            m8015z("sizeAndRate.rotated, " + i8 + "x" + i9 + "@" + d9);
        }
        return true;
    }
}
