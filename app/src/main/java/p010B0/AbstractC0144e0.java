package p010B0;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.s0und.s0undtv.model.AppRelease;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.joda.time.DateTimeConstants;
import p086J4.AbstractC1303c;
import p086J4.AbstractC1315o;
import p104L4.AbstractC1548a;
import p113M4.AbstractC1605a;
import p113M4.AbstractC1608d;
import p131O4.AbstractC1798h;
import p131O4.AbstractC1801k;
import p463y0.AbstractC7848F;
import p463y0.C7849G;
import p463y0.C7879n;
import p463y0.C7889x;
import p463y0.InterfaceC7852J;
import p472z0.AbstractC7970u;

/* JADX INFO: renamed from: B0.e0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0144e0 {

    /* JADX INFO: renamed from: a */
    public static final int f469a;

    /* JADX INFO: renamed from: b */
    public static final String f470b;

    /* JADX INFO: renamed from: c */
    public static final String f471c;

    /* JADX INFO: renamed from: d */
    public static final String f472d;

    /* JADX INFO: renamed from: e */
    public static final String f473e;

    /* JADX INFO: renamed from: f */
    public static final byte[] f474f;

    /* JADX INFO: renamed from: g */
    public static final long[] f475g;

    /* JADX INFO: renamed from: h */
    private static final Pattern f476h;

    /* JADX INFO: renamed from: i */
    private static final Pattern f477i;

    /* JADX INFO: renamed from: j */
    private static final Pattern f478j;

    /* JADX INFO: renamed from: k */
    private static final Pattern f479k;

    /* JADX INFO: renamed from: l */
    private static HashMap f480l;

    /* JADX INFO: renamed from: m */
    private static final String[] f481m;

    /* JADX INFO: renamed from: n */
    private static final String[] f482n;

    /* JADX INFO: renamed from: o */
    private static final int[] f483o;

    /* JADX INFO: renamed from: p */
    private static final int[] f484p;

    /* JADX INFO: renamed from: q */
    private static final int[] f485q;

    static {
        int i8 = Build.VERSION.SDK_INT;
        f469a = i8;
        String str = Build.DEVICE;
        f470b = str;
        String str2 = Build.MANUFACTURER;
        f471c = str2;
        String str3 = Build.MODEL;
        f472d = str3;
        f473e = str + ", " + str3 + ", " + str2 + ", " + i8;
        f474f = new byte[0];
        f475g = new long[0];
        f476h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?");
        f477i = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f478j = Pattern.compile("%([A-Fa-f0-9]{2})");
        f479k = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f481m = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f482n = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f483o = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f484p = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f485q = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, DateTimeConstants.HOURS_PER_WEEK, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, ModuleDescriptor.MODULE_VERSION, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    /* JADX INFO: renamed from: A */
    public static Handler m318A() {
        return m321B(null);
    }

    /* JADX INFO: renamed from: A0 */
    public static byte[] m319A0(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: A1 */
    public static long m320A1(int i8) {
        return ((long) i8) & 4294967295L;
    }

    /* JADX INFO: renamed from: B */
    public static Handler m321B(Handler.Callback callback) {
        return m447z((Looper) AbstractC1315o.m5662p(Looper.myLooper()), callback);
    }

    /* JADX INFO: renamed from: B0 */
    public static boolean m322B0(InterfaceC7852J interfaceC7852J) {
        if (interfaceC7852J == null || !interfaceC7852J.mo36783X(1)) {
            return false;
        }
        interfaceC7852J.pause();
        return true;
    }

    /* JADX INFO: renamed from: B1 */
    public static long m323B1(long j8) {
        return (j8 == -9223372036854775807L || j8 == Long.MIN_VALUE) ? j8 : j8 / 1000;
    }

    /* JADX INFO: renamed from: C */
    public static Handler m324C() {
        return m326D(null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e A[RETURN] */
    /* JADX INFO: renamed from: C0 */
    public static boolean m325C0(InterfaceC7852J interfaceC7852J) {
        boolean z8 = false;
        if (interfaceC7852J == null) {
            return false;
        }
        int iMo19366Q = interfaceC7852J.mo19366Q();
        if (iMo19366Q != 1 || !interfaceC7852J.mo36783X(2)) {
            if (iMo19366Q == 4 && interfaceC7852J.mo36783X(4)) {
                interfaceC7852J.mo36777A();
            }
            if (interfaceC7852J.mo36783X(1)) {
                return z8;
            }
            interfaceC7852J.mo36786g();
            return true;
        }
        interfaceC7852J.mo19375a();
        z8 = true;
        if (interfaceC7852J.mo36783X(1)) {
            return z8;
        }
        interfaceC7852J.mo36786g();
        return true;
    }

    /* JADX INFO: renamed from: D */
    public static Handler m326D(Handler.Callback callback) {
        return m447z(m370Z(), callback);
    }

    /* JADX INFO: renamed from: D0 */
    public static boolean m327D0(InterfaceC7852J interfaceC7852J, boolean z8) {
        return m425r1(interfaceC7852J, z8) ? m325C0(interfaceC7852J) : m322B0(interfaceC7852J);
    }

    /* JADX INFO: renamed from: E */
    private static HashMap m328E() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap map = new HashMap(iSOLanguages.length + f481m.length);
        int i8 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = f481m;
            if (i8 >= strArr.length) {
                return map;
            }
            map.put(strArr[i8], strArr[i8 + 1]);
            i8 += 2;
        }
    }

    /* JADX INFO: renamed from: E0 */
    public static int m329E0(Uri uri) {
        int iM331F0;
        String scheme = uri.getScheme();
        if (scheme != null && (AbstractC1303c.m5591a("rtsp", scheme) || AbstractC1303c.m5591a("rtspt", scheme))) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iM331F0 = m331F0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iM331F0;
        }
        Matcher matcher = f479k.matcher((CharSequence) AbstractC1315o.m5662p(uri.getPath()));
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: F */
    public static long m330F(long j8, int i8) {
        return m413n1(j8, i8, 1000000L, RoundingMode.UP);
    }

    /* JADX INFO: renamed from: F0 */
    public static int m331F0(String str) {
        String strM5596f = AbstractC1303c.m5596f(str);
        strM5596f.getClass();
        switch (strM5596f) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    /* JADX INFO: renamed from: G */
    public static String m332G(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: renamed from: G0 */
    public static int m333G0(Uri uri, String str) {
        if (str == null) {
            return m329E0(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    /* JADX INFO: renamed from: H */
    public static String m334H(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: H0 */
    public static boolean m335H0(C0118I c0118i, C0118I c0118i2, Inflater inflater) {
        if (c0118i.m167b() == 0) {
            return false;
        }
        if (c0118i2.m169c() < c0118i.m167b()) {
            c0118i2.m172e(c0118i.m167b() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(c0118i.m175g(), c0118i.m177h(), c0118i.m167b());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(c0118i2.m175g(), iInflate, c0118i2.m169c() - iInflate);
                if (inflater.finished()) {
                    c0118i2.m178h0(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == c0118i2.m169c()) {
                        c0118i2.m172e(c0118i2.m169c() * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th) {
                inflater.reset();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public static String m336I(byte[] bArr, int i8, int i9) {
        return new String(bArr, i8, i9, StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: I0 */
    public static String m337I0(int i8) {
        return Integer.toString(i8, 36);
    }

    /* JADX INFO: renamed from: J */
    public static int m338J(Context context) {
        int iGenerateAudioSessionId = AbstractC7970u.m37385c(context).generateAudioSessionId();
        if (iGenerateAudioSessionId != -1) {
            return iGenerateAudioSessionId;
        }
        return 0;
    }

    /* JADX INFO: renamed from: J0 */
    public static boolean m339J0(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    /* JADX INFO: renamed from: K */
    public static int m340K(int i8) {
        switch (i8) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case DateTimeConstants.SEPTEMBER /* 9 */:
            case DateTimeConstants.OCTOBER /* 10 */:
            case DateTimeConstants.NOVEMBER /* 11 */:
            case DateTimeConstants.DECEMBER /* 12 */:
            case 15:
            case 16:
            case 17:
            case 18:
                return 28;
            case 13:
            case 19:
            case 23:
            case DateTimeConstants.HOURS_PER_DAY /* 24 */:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            default:
                return Integer.MAX_VALUE;
            case 14:
                return 25;
            case 20:
                return 30;
            case 21:
            case 22:
                return 31;
            case 30:
            case 31:
                return 34;
        }
    }

    /* JADX INFO: renamed from: K0 */
    public static boolean m341K0(String str) {
        str.getClass();
        switch (str) {
            case "image/avif":
                return Build.VERSION.SDK_INT >= 34;
            case "image/heic":
            case "image/heif":
                return Build.VERSION.SDK_INT >= 26;
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: L */
    public static AudioFormat m342L(int i8, int i9, int i10) {
        return new AudioFormat.Builder().setSampleRate(i8).setChannelMask(i9).setEncoding(i10).build();
    }

    /* JADX INFO: renamed from: L0 */
    public static boolean m343L0(int i8) {
        return i8 == 21 || i8 == 1342177280 || i8 == 22 || i8 == 1610612736 || i8 == 4 || i8 == 1895825408 || i8 == 1879048192 || i8 == 1912602624;
    }

    /* JADX INFO: renamed from: M */
    public static int m344M(int i8) {
        if (i8 == 10) {
            return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
        }
        if (i8 == 16) {
            return Build.VERSION.SDK_INT >= 32 ? 205215996 : 0;
        }
        if (i8 == 24) {
            return Build.VERSION.SDK_INT >= 32 ? 67108860 : 0;
        }
        switch (i8) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                switch (i8) {
                    case DateTimeConstants.DECEMBER /* 12 */:
                        return 743676;
                    case 13:
                        return Build.VERSION.SDK_INT >= 32 ? 30136348 : 0;
                    case 14:
                        return Build.VERSION.SDK_INT >= 32 ? 202070268 : 0;
                    default:
                        return 0;
                }
        }
    }

    /* JADX INFO: renamed from: M0 */
    public static boolean m345M0(int i8) {
        return i8 == 3 || i8 == 2 || i8 == 268435456 || i8 == 21 || i8 == 1342177280 || i8 == 22 || i8 == 1610612736 || i8 == 4 || i8 == 1895825408 || i8 == 1879048192 || i8 == 1912602624;
    }

    /* JADX INFO: renamed from: N */
    public static int m346N(C7889x c7889x) {
        int i8 = c7889x.f34866L;
        return i8 != -1 ? i8 : m344M(c7889x.f34865K);
    }

    /* JADX INFO: renamed from: N0 */
    public static boolean m347N0(Context context) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i8 == 30) {
            String str = Build.MODEL;
            if (AbstractC1303c.m5591a(str, "moto g(20)") || AbstractC1303c.m5591a(str, "rmx3231")) {
                return true;
            }
        }
        return i8 == 34 && AbstractC1303c.m5591a(Build.MODEL, "sm-x200");
    }

    /* JADX INFO: renamed from: O */
    public static String m348O(int i8) {
        if (i8 == 0) {
            return "undefined";
        }
        if (i8 == 1) {
            return "original";
        }
        if (i8 == 2) {
            return "depth-linear";
        }
        if (i8 == 3) {
            return "depth-inverse";
        }
        if (i8 == 4) {
            return "depth metadata";
        }
        throw new IllegalStateException("Unsupported auxiliary track type");
    }

    /* JADX INFO: renamed from: O0 */
    public static boolean m349O0(int i8) {
        return i8 == 10 || i8 == 13;
    }

    /* JADX INFO: renamed from: P */
    public static InterfaceC7852J.b m350P(InterfaceC7852J interfaceC7852J, InterfaceC7852J.b bVar) {
        boolean zMo19377c = interfaceC7852J.mo19377c();
        boolean zMo36781O = interfaceC7852J.mo36781O();
        boolean zMo36778C = interfaceC7852J.mo36778C();
        boolean zMo36782T = interfaceC7852J.mo36782T();
        boolean zMo36795p0 = interfaceC7852J.mo36795p0();
        boolean zMo36784a0 = interfaceC7852J.mo36784a0();
        boolean zM36846q = interfaceC7852J.mo19383e0().m36846q();
        boolean z8 = false;
        InterfaceC7852J.b.a aVarM36802d = new InterfaceC7852J.b.a().m36800b(bVar).m36802d(4, !zMo19377c).m36802d(5, zMo36781O && !zMo19377c).m36802d(6, zMo36778C && !zMo19377c).m36802d(7, !zM36846q && (zMo36778C || !zMo36795p0 || zMo36781O) && !zMo19377c).m36802d(8, zMo36782T && !zMo19377c).m36802d(9, !zM36846q && (zMo36782T || (zMo36795p0 && zMo36784a0)) && !zMo19377c).m36802d(10, !zMo19377c).m36802d(11, zMo36781O && !zMo19377c);
        if (zMo36781O && !zMo19377c) {
            z8 = true;
        }
        return aVarM36802d.m36802d(12, z8).m36803e();
    }

    /* JADX INFO: renamed from: P0 */
    public static boolean m351P0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || Objects.equals(scheme, "file");
    }

    /* JADX INFO: renamed from: Q */
    public static int m352Q(ByteBuffer byteBuffer, int i8) {
        int i9 = byteBuffer.getInt(i8);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i9 : Integer.reverseBytes(i9);
    }

    /* JADX INFO: renamed from: Q0 */
    public static boolean m353Q0() {
        String strM5596f = AbstractC1303c.m5596f(Build.DEVICE);
        return strM5596f.contains("emulator") || strM5596f.contains("emu64a") || strM5596f.contains("emu64x") || strM5596f.contains("generic") || strM5596f.contains("vsoc");
    }

    /* JADX INFO: renamed from: R */
    public static int m354R(int i8) {
        if (i8 != 2) {
            if (i8 == 3) {
                return 1;
            }
            if (i8 != 4) {
                if (i8 != 21) {
                    if (i8 != 22) {
                        if (i8 != 268435456) {
                            if (i8 != 1342177280) {
                                if (i8 != 1610612736) {
                                    if (i8 == 1879048192) {
                                        return 8;
                                    }
                                    if (i8 != 1895825408) {
                                        if (i8 == 1912602624) {
                                            return 8;
                                        }
                                        throw new IllegalArgumentException();
                                    }
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    /* JADX INFO: renamed from: R0 */
    public static boolean m355R0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    /* JADX INFO: renamed from: S */
    public static int m356S(String str, int i8) {
        int i9 = 0;
        for (String str2 : m434u1(str)) {
            if (i8 == AbstractC7848F.m36761m(str2)) {
                i9++;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: S0 */
    public static boolean m357S0(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    /* JADX INFO: renamed from: T */
    public static String m358T(String str, int i8) {
        String[] strArrM434u1 = m434u1(str);
        if (strArrM434u1.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrM434u1) {
            if (i8 == AbstractC7848F.m36761m(str2)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public static int m359T0(int[] iArr, int i8) {
        for (int i9 = 0; i9 < iArr.length; i9++) {
            if (iArr[i9] == i8) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: U */
    public static String m360U(String str, int i8) {
        String[] strArrM434u1 = m434u1(str);
        if (strArrM434u1.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrM434u1) {
            if (i8 != AbstractC7848F.m36761m(str2)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public static boolean m361U0(C0118I c0118i, C0118I c0118i2, Inflater inflater) {
        return c0118i.m167b() > 0 && c0118i.m186t() == 120 && m335H0(c0118i, c0118i2, inflater);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX INFO: renamed from: V */
    public static C7879n m362V(String str, String str2, String str3) {
        int i8;
        int i9;
        if (str == null || !AbstractC7848F.m36764p(str, str2)) {
            return null;
        }
        int i10 = 6;
        if (!str.startsWith("dvhe") && !str.startsWith("dvh1") && !str.startsWith("dav1")) {
            if (str3 != null) {
                i8 = 2;
                if (!str3.equals("db1p")) {
                    if (str3.startsWith("db4")) {
                        i9 = 7;
                    } else {
                        i9 = -1;
                        i8 = -1;
                        i10 = -1;
                    }
                }
            } else {
                i9 = -1;
                i8 = -1;
                i10 = -1;
            }
            if (i10 == -1) {
                return null;
            }
            return new C7879n.b().m36998d(i10).m36997c(i8).m36999e(i9).m36995a();
        }
        i8 = 1;
        i9 = 6;
        if (i10 == -1) {
            return null;
        }
        return new C7879n.b().m36998d(i10).m36997c(i8).m36999e(i9).m36995a();
    }

    /* JADX INFO: renamed from: V0 */
    private static String m363V0(String str) {
        int i8 = 0;
        while (true) {
            String[] strArr = f482n;
            if (i8 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i8])) {
                return strArr[i8 + 1] + str.substring(strArr[i8].length());
            }
            i8 += 2;
        }
    }

    /* JADX INFO: renamed from: W */
    public static String m364W(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return AbstractC1303c.m5597g(networkCountryIso);
            }
        }
        return AbstractC1303c.m5597g(Locale.getDefault().getCountry());
    }

    /* JADX INFO: renamed from: W0 */
    public static long m365W0(long j8) {
        return (j8 == -9223372036854775807L || j8 == Long.MIN_VALUE) ? j8 : j8 * 1000;
    }

    /* JADX INFO: renamed from: X */
    public static Point m366X(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            display = ((WindowManager) AbstractC1315o.m5662p((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return m368Y(context, display);
    }

    /* JADX INFO: renamed from: X0 */
    public static ExecutorService m367X0(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: B0.c0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AbstractC0144e0.m375b(str, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: Y */
    public static Point m368Y(Context context, Display display) {
        if (display.getDisplayId() == 0 && m355R0(context)) {
            String strM445y0 = Build.VERSION.SDK_INT < 28 ? m445y0("sys.display-size") : m445y0("vendor.display-size");
            if (!TextUtils.isEmpty(strM445y0)) {
                try {
                    String[] strArrM428s1 = m428s1(strM445y0.trim(), "x");
                    if (strArrM428s1.length == 2) {
                        int i8 = Integer.parseInt(strArrM428s1[0]);
                        int i9 = Integer.parseInt(strArrM428s1[1]);
                        if (i8 > 0 && i9 > 0) {
                            return new Point(i8, i9);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                AbstractC0172u.m608c("Util", "Invalid display size: " + strM445y0);
            }
            if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        m376b0(display, point);
        return point;
    }

    /* JADX INFO: renamed from: Y0 */
    public static ScheduledExecutorService m369Y0(final String str) {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: B0.d0
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AbstractC0144e0.m372a(str, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: Z */
    public static Looper m370Z() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: Z0 */
    public static String m371Z0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strM5596f = AbstractC1303c.m5596f(str);
        String str2 = m431t1(strM5596f, "-")[0];
        if (f480l == null) {
            f480l = m328E();
        }
        String str3 = (String) f480l.get(str2);
        if (str3 != null) {
            strM5596f = str3 + strM5596f.substring(str2.length());
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? m363V0(strM5596f) : strM5596f;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Thread m372a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* JADX INFO: renamed from: a0 */
    public static Locale m373a0() {
        return Build.VERSION.SDK_INT >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
    }

    /* JADX INFO: renamed from: a1 */
    public static long m374a1(long j8) {
        return (j8 == -9223372036854775807L || j8 == Long.MIN_VALUE) ? j8 : j8 / 1000000;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Thread m375b(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    /* JADX INFO: renamed from: b0 */
    private static void m376b0(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    /* JADX INFO: renamed from: b1 */
    public static Object[] m377b1(Object[] objArr, Object obj) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        objArrCopyOf[objArr.length] = obj;
        return m399j(objArrCopyOf);
    }

    /* JADX INFO: renamed from: c */
    public static long m378c(long j8, long j9, long j10) {
        long jM7539d = AbstractC1608d.m7539d(j8, j9);
        return ((jM7539d != Long.MIN_VALUE || j8 + j9 == Long.MIN_VALUE) && (jM7539d != Long.MAX_VALUE || j8 + j9 == Long.MAX_VALUE)) ? jM7539d : j10;
    }

    /* JADX INFO: renamed from: c0 */
    public static Drawable m379c0(Context context, Resources resources, int i8) {
        return resources.getDrawable(i8, context.getTheme());
    }

    /* JADX INFO: renamed from: c1 */
    public static Object[] m380c1(Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + objArr2.length);
        System.arraycopy(objArr2, 0, objArrCopyOf, objArr.length, objArr2.length);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: d */
    public static int m381d(long[] jArr, long j8, boolean z8, boolean z9) {
        int i8;
        int i9;
        int iBinarySearch = Arrays.binarySearch(jArr, j8);
        if (iBinarySearch < 0) {
            i9 = ~iBinarySearch;
        } else {
            while (true) {
                i8 = iBinarySearch + 1;
                if (i8 >= jArr.length || jArr[i8] != j8) {
                    break;
                }
                iBinarySearch = i8;
            }
            i9 = z8 ? iBinarySearch : i8;
        }
        return z9 ? Math.min(jArr.length - 1, i9) : i9;
    }

    /* JADX INFO: renamed from: d0 */
    public static int m382d0(int i8) {
        if (i8 == 2 || i8 == 4) {
            return 6005;
        }
        if (i8 == 10) {
            return 6004;
        }
        if (i8 == 7) {
            return 6005;
        }
        if (i8 == 8) {
            return 6003;
        }
        switch (i8) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i8) {
                    case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    /* JADX INFO: renamed from: d1 */
    public static Object[] m383d1(Object[] objArr, int i8) {
        AbstractC1315o.m5650d(i8 <= objArr.length);
        return Arrays.copyOf(objArr, i8);
    }

    /* JADX INFO: renamed from: e */
    public static int m384e(C0173v c0173v, long j8, boolean z8, boolean z9) {
        int i8;
        int iM622d = c0173v.m622d() - 1;
        int i9 = 0;
        while (i9 <= iM622d) {
            int i10 = (i9 + iM622d) >>> 1;
            if (c0173v.m621c(i10) < j8) {
                i9 = i10 + 1;
            } else {
                iM622d = i10 - 1;
            }
        }
        if (z8 && (i8 = iM622d + 1) < c0173v.m622d() && c0173v.m621c(i8) == j8) {
            return i8;
        }
        if (z9 && iM622d == -1) {
            return 0;
        }
        return iM622d;
    }

    /* JADX INFO: renamed from: e0 */
    public static int m385e0(String str) {
        String[] strArrM428s1;
        int length;
        int i8 = 0;
        if (str == null || (length = (strArrM428s1 = m428s1(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrM428s1[length - 1];
        boolean z8 = length >= 3 && "neg".equals(strArrM428s1[length - 2]);
        try {
            i8 = Integer.parseInt((String) AbstractC1315o.m5662p(str2));
            if (z8) {
                return -i8;
            }
        } catch (NumberFormatException unused) {
        }
        return i8;
    }

    /* JADX INFO: renamed from: e1 */
    public static Object[] m386e1(Object[] objArr, int i8, int i9) {
        AbstractC1315o.m5650d(i8 >= 0);
        AbstractC1315o.m5650d(i9 <= objArr.length);
        return Arrays.copyOfRange(objArr, i8, i9);
    }

    /* JADX INFO: renamed from: f */
    public static int m387f(List list, Comparable comparable, boolean z8, boolean z9) {
        int i8;
        int i9;
        int iBinarySearch = Collections.binarySearch(list, comparable);
        if (iBinarySearch < 0) {
            i9 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i8 = iBinarySearch - 1;
                if (i8 < 0 || ((Comparable) list.get(i8)).compareTo(comparable) != 0) {
                    break;
                }
                iBinarySearch = i8;
            }
            i9 = z8 ? iBinarySearch : i8;
        }
        return z9 ? Math.max(0, i9) : i9;
    }

    /* JADX INFO: renamed from: f0 */
    public static int m388f0(int i8) {
        return m391g0(i8, ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: f1 */
    public static void m389f1(List list, Object[] objArr) {
        AbstractC1315o.m5667u(list.size() == objArr.length);
        list.toArray(objArr);
    }

    /* JADX INFO: renamed from: g */
    public static int m390g(int[] iArr, int i8, boolean z8, boolean z9) {
        int i9;
        int i10;
        int iBinarySearch = Arrays.binarySearch(iArr, i8);
        if (iBinarySearch < 0) {
            i10 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i9 = iBinarySearch - 1;
                if (i9 < 0 || iArr[i9] != i8) {
                    break;
                }
                iBinarySearch = i9;
            }
            i10 = z8 ? iBinarySearch : i9;
        }
        return z9 ? Math.max(0, i10) : i10;
    }

    /* JADX INFO: renamed from: g0 */
    public static int m391g0(int i8, ByteOrder byteOrder) {
        if (i8 == 32) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 4 : 1895825408;
        }
        if (i8 != 64) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 1879048192 : 1912602624;
    }

    /* JADX INFO: renamed from: g1 */
    public static long m392g1(String str) throws C7849G {
        Matcher matcher = f476h.matcher(str);
        if (!matcher.matches()) {
            throw C7849G.m36770a("Invalid date/time format: " + str, null);
        }
        int i8 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            int i9 = Integer.parseInt(matcher.group(12)) * 60;
            String strGroup = matcher.group(13);
            if (strGroup != null) {
                i9 += Integer.parseInt(strGroup);
            }
            i8 = i9;
            if ("-".equals(matcher.group(11))) {
                i8 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i8 != 0 ? timeInMillis - (((long) i8) * 60000) : timeInMillis;
    }

    /* JADX INFO: renamed from: h */
    public static int m393h(long[] jArr, long j8, boolean z8, boolean z9) {
        int i8;
        int i9;
        int iBinarySearch = Arrays.binarySearch(jArr, j8);
        if (iBinarySearch < 0) {
            i9 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i8 = iBinarySearch - 1;
                if (i8 < 0 || jArr[i8] != j8) {
                    break;
                }
                iBinarySearch = i8;
            }
            i9 = z8 ? iBinarySearch : i8;
        }
        return z9 ? Math.max(0, i9) : i9;
    }

    /* JADX INFO: renamed from: h0 */
    public static String m394h0(int i8) {
        if (i8 == 0) {
            return "NO";
        }
        if (i8 == 1) {
            return "NO_UNSUPPORTED_SUBTYPE";
        }
        if (i8 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i8 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i8 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: h1 */
    public static boolean m395h1(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (!looper.getThread().isAlive()) {
            return false;
        }
        if (looper != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    /* JADX INFO: renamed from: i0 */
    public static int m397i0(ByteBuffer byteBuffer, int i8) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byte b9 = byteBuffer.get(byteOrderOrder == byteOrder ? i8 : i8 + 2);
        byte b10 = byteBuffer.get(i8 + 1);
        if (byteBuffer.order() == byteOrder) {
            i8 += 2;
        }
        return (((byteBuffer.get(i8) << 8) & 65280) | (((b9 << 24) & (-16777216)) | ((b10 << 16) & 16711680))) >> 8;
    }

    /* JADX INFO: renamed from: i1 */
    public static void m398i1(ByteBuffer byteBuffer, int i8) {
        AbstractC1315o.m5657k(((-16777216) & i8) == 0 || (i8 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i8));
        AbstractC1315o.m5650d(byteBuffer.remaining() >= 3);
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byteBuffer.put((byte) (byteOrderOrder == byteOrder ? (i8 & 16711680) >> 16 : i8 & 255)).put((byte) ((65280 & i8) >> 8)).put((byte) (byteBuffer.order() == byteOrder ? i8 & 255 : (i8 & 16711680) >> 16));
    }

    /* JADX INFO: renamed from: j0 */
    public static String m400j0(Locale locale) {
        return locale.toLanguageTag();
    }

    /* JADX INFO: renamed from: j1 */
    public static void m401j1(List list, int i8, int i9) {
        if (i8 < 0 || i9 > list.size() || i8 > i9) {
            throw new IllegalArgumentException();
        }
        if (i8 != i9) {
            list.subList(i8, i9).clear();
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m402k(int i8, int i9) {
        return ((i8 + i9) - 1) / i9;
    }

    /* JADX INFO: renamed from: k0 */
    public static int m403k0(Context context) {
        return m347N0(context) ? 1 : 5;
    }

    /* JADX INFO: renamed from: k1 */
    public static long m404k1(long j8, int i8) {
        return m413n1(j8, 1000000L, i8, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: l */
    public static long m405l(long j8, long j9) {
        return ((j8 + j9) - 1) / j9;
    }

    /* JADX INFO: renamed from: l0 */
    public static long m406l0(long j8, float f9) {
        return f9 == 1.0f ? j8 : Math.round(j8 * ((double) f9));
    }

    /* JADX INFO: renamed from: l1 */
    public static long m407l1(long j8, long j9, long j10) {
        return m413n1(j8, j9, j10, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: m */
    public static void m408m(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    public static long m409m0(long j8) {
        return j8 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j8;
    }

    /* JADX INFO: renamed from: m1 */
    public static void m410m1(long[] jArr, long j8, long j9) {
        m419p1(jArr, j8, j9, RoundingMode.DOWN);
    }

    /* JADX INFO: renamed from: n */
    public static double m411n(double d9, double d10, double d11) {
        return Math.max(d10, Math.min(d9, d11));
    }

    /* JADX INFO: renamed from: n0 */
    public static int m412n0(int i8) {
        return m415o0(i8, ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: n1 */
    public static long m413n1(long j8, long j9, long j10, RoundingMode roundingMode) {
        if (j8 == 0 || j9 == 0) {
            return 0L;
        }
        if (j10 >= j9 && j10 % j9 == 0) {
            return AbstractC1608d.m7537b(j8, AbstractC1608d.m7537b(j10, j9, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j10 < j9 && j9 % j10 == 0) {
            return AbstractC1608d.m7540e(j8, AbstractC1608d.m7537b(j9, j10, RoundingMode.UNNECESSARY));
        }
        if (j10 < j8 || j10 % j8 != 0) {
            return (j10 >= j8 || j8 % j10 != 0) ? m416o1(j8, j9, j10, roundingMode) : AbstractC1608d.m7540e(j9, AbstractC1608d.m7537b(j8, j10, RoundingMode.UNNECESSARY));
        }
        return AbstractC1608d.m7537b(j9, AbstractC1608d.m7537b(j10, j8, RoundingMode.UNNECESSARY), roundingMode);
    }

    /* JADX INFO: renamed from: o */
    public static float m414o(float f9, float f10, float f11) {
        return Math.max(f10, Math.min(f9, f11));
    }

    /* JADX INFO: renamed from: o0 */
    public static int m415o0(int i8, ByteOrder byteOrder) {
        if (i8 == 8) {
            return 3;
        }
        if (i8 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i8 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i8 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    /* JADX INFO: renamed from: o1 */
    private static long m416o1(long j8, long j9, long j10, RoundingMode roundingMode) {
        long jM7540e = AbstractC1608d.m7540e(j8, j9);
        if (jM7540e != Long.MAX_VALUE && jM7540e != Long.MIN_VALUE) {
            return AbstractC1608d.m7537b(jM7540e, j10, roundingMode);
        }
        long jM7538c = AbstractC1608d.m7538c(Math.abs(j9), Math.abs(j10));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jM7537b = AbstractC1608d.m7537b(j9, jM7538c, roundingMode2);
        long jM7537b2 = AbstractC1608d.m7537b(j10, jM7538c, roundingMode2);
        long jM7538c2 = AbstractC1608d.m7538c(Math.abs(j8), Math.abs(jM7537b2));
        long jM7537b3 = AbstractC1608d.m7537b(j8, jM7538c2, roundingMode2);
        long jM7537b4 = AbstractC1608d.m7537b(jM7537b2, jM7538c2, roundingMode2);
        long jM7540e2 = AbstractC1608d.m7540e(jM7537b3, jM7537b);
        if (jM7540e2 != Long.MAX_VALUE && jM7540e2 != Long.MIN_VALUE) {
            return AbstractC1608d.m7537b(jM7540e2, jM7537b4, roundingMode);
        }
        double d9 = jM7537b3 * (jM7537b / jM7537b4);
        if (d9 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d9 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return AbstractC1605a.m7525f(d9, roundingMode);
    }

    /* JADX INFO: renamed from: p */
    public static int m417p(int i8, int i9, int i10) {
        return Math.max(i9, Math.min(i8, i10));
    }

    /* JADX INFO: renamed from: p0 */
    public static C7889x m418p0(int i8, int i9, int i10) {
        return new C7889x.b().m37095G0("audio/raw").m37108Y(i9).m37096H0(i10).m37135z0(i8).m37104U();
    }

    /* JADX INFO: renamed from: p1 */
    public static void m419p1(long[] jArr, long j8, long j9, RoundingMode roundingMode) {
        if (j8 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i8 = 0;
        if (j9 >= j8 && j9 % j8 == 0) {
            long jM7537b = AbstractC1608d.m7537b(j9, j8, RoundingMode.UNNECESSARY);
            while (i8 < jArr.length) {
                jArr[i8] = AbstractC1608d.m7537b(jArr[i8], jM7537b, roundingMode);
                i8++;
            }
            return;
        }
        if (j9 < j8 && j8 % j9 == 0) {
            long jM7537b2 = AbstractC1608d.m7537b(j8, j9, RoundingMode.UNNECESSARY);
            while (i8 < jArr.length) {
                jArr[i8] = AbstractC1608d.m7540e(jArr[i8], jM7537b2);
                i8++;
            }
            return;
        }
        for (int i9 = 0; i9 < jArr.length; i9++) {
            long j10 = jArr[i9];
            if (j10 != 0) {
                if (j9 >= j10 && j9 % j10 == 0) {
                    jArr[i9] = AbstractC1608d.m7537b(j8, AbstractC1608d.m7537b(j9, j10, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j9 >= j10 || j10 % j9 != 0) {
                    jArr[i9] = m416o1(j10, j8, j9, roundingMode);
                } else {
                    jArr[i9] = AbstractC1608d.m7540e(j8, AbstractC1608d.m7537b(j10, j9, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static long m420q(long j8, long j9, long j10) {
        return Math.max(j9, Math.min(j8, j10));
    }

    /* JADX INFO: renamed from: q0 */
    public static int m421q0(int i8, int i9) {
        return m354R(i8) * i9;
    }

    /* JADX INFO: renamed from: q1 */
    public static boolean m422q1(InterfaceC7852J interfaceC7852J) {
        if (interfaceC7852J == null) {
            return false;
        }
        int iMo19366Q = interfaceC7852J.mo19366Q();
        return (!interfaceC7852J.mo36783X(16) || interfaceC7852J.mo36794p() != null) && (interfaceC7852J.mo36783X(1) || (iMo19366Q == 1 && interfaceC7852J.mo36783X(2)) || (iMo19366Q == 4 && interfaceC7852J.mo36783X(4)));
    }

    /* JADX INFO: renamed from: r */
    public static boolean m423r(SparseArray sparseArray, int i8) {
        return sparseArray.indexOfKey(i8) >= 0;
    }

    /* JADX INFO: renamed from: r0 */
    public static long m424r0(long j8, float f9) {
        return f9 == 1.0f ? j8 : Math.round(j8 / ((double) f9));
    }

    /* JADX INFO: renamed from: r1 */
    public static boolean m425r1(InterfaceC7852J interfaceC7852J, boolean z8) {
        return interfaceC7852J == null || !interfaceC7852J.mo19393n() || interfaceC7852J.mo19366Q() == 1 || interfaceC7852J.mo19366Q() == 4 || !(!z8 || interfaceC7852J.mo19376b0() == 0 || interfaceC7852J.mo19376b0() == 4);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m426s(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (Objects.equals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: s0 */
    public static List m427s0(int i8) {
        ArrayList arrayList = new ArrayList();
        if ((i8 & 1) != 0) {
            arrayList.add("main");
        }
        if ((i8 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i8 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i8 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i8 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i8 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i8 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i8 & 128) != 0) {
            arrayList.add("subtitle");
        }
        if ((i8 & 256) != 0) {
            arrayList.add("sign");
        }
        if ((i8 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i8 & 1024) != 0) {
            arrayList.add("describes-music");
        }
        if ((i8 & 2048) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i8 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i8 & 8192) != 0) {
            arrayList.add("easy-read");
        }
        if ((i8 & 16384) != 0) {
            arrayList.add("trick-play");
        }
        if ((i8 & 32768) != 0) {
            arrayList.add("auxiliary");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s1 */
    public static String[] m428s1(String str, String str2) {
        return str.split(str2, -1);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m429t(SparseArray sparseArray, SparseArray sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2 == null;
        }
        if (sparseArray2 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentEquals(sparseArray2);
        }
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i8 = 0; i8 < size; i8++) {
            if (!Objects.equals(sparseArray.valueAt(i8), sparseArray2.get(sparseArray.keyAt(i8)))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t0 */
    public static List m430t0(int i8) {
        ArrayList arrayList = new ArrayList();
        if ((i8 & 4) != 0) {
            arrayList.add("auto");
        }
        if ((i8 & 1) != 0) {
            arrayList.add("default");
        }
        if ((i8 & 2) != 0) {
            arrayList.add("forced");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t1 */
    public static String[] m431t1(String str, String str2) {
        return str.split(str2, 2);
    }

    /* JADX INFO: renamed from: u */
    public static int m432u(SparseArray sparseArray) {
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentHashCode();
        }
        int iKeyAt = 17;
        for (int i8 = 0; i8 < sparseArray.size(); i8++) {
            iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i8)) * 31) + Objects.hashCode(sparseArray.valueAt(i8));
        }
        return iKeyAt;
    }

    /* JADX INFO: renamed from: u0 */
    public static String m433u0(StringBuilder sb, Formatter formatter, long j8) {
        if (j8 == -9223372036854775807L) {
            j8 = 0;
        }
        String str = j8 < 0 ? "-" : "";
        long jAbs = (Math.abs(j8) + 500) / 1000;
        long j9 = jAbs % 60;
        long j10 = (jAbs / 60) % 60;
        long j11 = jAbs / 3600;
        sb.setLength(0);
        return j11 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j11), Long.valueOf(j10), Long.valueOf(j9)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j10), Long.valueOf(j9)).toString();
    }

    /* JADX INFO: renamed from: u1 */
    public static String[] m434u1(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : m428s1(str.trim(), "(\\s*,\\s*)");
    }

    /* JADX INFO: renamed from: v */
    public static int m435v(byte[] bArr, int i8, int i9, int i10) {
        while (i8 < i9) {
            int iM8586b = AbstractC1801k.m8586b(bArr[i8]);
            i10 = m438w(iM8586b & 15, m438w(iM8586b >> 4, i10));
            i8++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: v0 */
    public static String[] m436v0() {
        String[] strArrM439w0 = m439w0();
        for (int i8 = 0; i8 < strArrM439w0.length; i8++) {
            strArrM439w0[i8] = m371Z0(strArrM439w0[i8]);
        }
        return strArrM439w0;
    }

    /* JADX INFO: renamed from: v1 */
    public static long m437v1(long j8, long j9, long j10) {
        long jM7541f = AbstractC1608d.m7541f(j8, j9);
        return ((jM7541f != Long.MIN_VALUE || j8 - j9 == Long.MIN_VALUE) && (jM7541f != Long.MAX_VALUE || j8 - j9 == Long.MAX_VALUE)) ? jM7541f : j10;
    }

    /* JADX INFO: renamed from: w */
    private static int m438w(int i8, int i9) {
        return (f484p[(i8 ^ ((i9 >> 12) & 255)) & 255] ^ ((i9 << 4) & 65535)) & 65535;
    }

    /* JADX INFO: renamed from: w0 */
    private static String[] m439w0() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        return Build.VERSION.SDK_INT >= 24 ? m442x0(configuration) : new String[]{m400j0(configuration.locale)};
    }

    /* JADX INFO: renamed from: w1 */
    public static String m440w1(int i8) {
        return new String(AbstractC1798h.m8573p(i8), StandardCharsets.US_ASCII);
    }

    /* JADX INFO: renamed from: x */
    public static int m441x(byte[] bArr, int i8, int i9, int i10) {
        while (i8 < i9) {
            i10 = f483o[((i10 >>> 24) ^ (bArr[i8] & 255)) & 255] ^ (i10 << 8);
            i8++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: x0 */
    private static String[] m442x0(Configuration configuration) {
        return m428s1(configuration.getLocales().toLanguageTags(), ",");
    }

    /* JADX INFO: renamed from: x1 */
    public static String m443x1(byte[] bArr) {
        return m446y1(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: y */
    public static int m444y(byte[] bArr, int i8, int i9, int i10) {
        while (i8 < i9) {
            i10 = f485q[i10 ^ (bArr[i8] & 255)];
            i8++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: y0 */
    public static String m445y0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e9) {
            AbstractC0172u.m609d("Util", "Failed to read system property " + str, e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: y1 */
    public static String m446y1(byte[] bArr, int i8, int i9) {
        return AbstractC1548a.m7277a().mo7280d().m7278b(bArr, i8, i9);
    }

    /* JADX INFO: renamed from: z */
    public static Handler m447z(Looper looper, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    /* JADX INFO: renamed from: z0 */
    public static String m448z0(int i8) {
        switch (i8) {
            case -2:
                return "none";
            case AppRelease.NO_UPDATE /* -1 */:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                if (i8 < 10000) {
                    return "?";
                }
                return "custom (" + i8 + ")";
        }
    }

    /* JADX INFO: renamed from: z1 */
    public static long m449z1(int i8, int i9) {
        return m320A1(i9) | (m320A1(i8) << 32);
    }

    /* JADX INFO: renamed from: i */
    public static Object m396i(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: j */
    public static Object[] m399j(Object[] objArr) {
        return objArr;
    }
}
