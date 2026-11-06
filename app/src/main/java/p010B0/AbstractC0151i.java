package p010B0;

import android.R;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joda.time.DateTimeConstants;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p131O4.AbstractC1801k;
import p463y0.AbstractC7848F;
import p463y0.C7879n;
import p463y0.C7889x;

/* JADX INFO: renamed from: B0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0151i {

    /* JADX INFO: renamed from: a */
    private static final byte[] f500a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    private static final String[] f501b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: c */
    private static final Pattern f502c = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: d */
    private static final byte[] f503d = {-75, 0, -112, 0, 1};

    /* JADX INFO: renamed from: B0.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: d */
        public static final a f504d = new a(0, 0, false);

        /* JADX INFO: renamed from: a */
        private final int f505a;

        /* JADX INFO: renamed from: b */
        private final int f506b;

        /* JADX INFO: renamed from: c */
        private final boolean f507c;

        public a(int i8, int i9) {
            this(i8, i9, true);
        }

        /* JADX INFO: renamed from: a */
        public int m499a() {
            AbstractC1315o.m5667u(this.f507c);
            return this.f506b;
        }

        /* JADX INFO: renamed from: b */
        public int m500b() {
            AbstractC1315o.m5667u(this.f507c);
            return this.f505a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m501c() {
            return this.f507c;
        }

        private a(int i8, int i9, boolean z8) {
            this.f507c = z8;
            this.f505a = i8;
            this.f506b = i9;
        }
    }

    /* JADX INFO: renamed from: A */
    public static a m457A(C7889x c7889x) {
        String str = c7889x.f34888l;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(c7889x.f34893q)) {
            return m495w(c7889x.f34888l, strArrSplit);
        }
        byte b9 = 0;
        String str2 = strArrSplit[0];
        str2.getClass();
        switch (str2.hashCode()) {
            case 2986313:
                if (!str2.equals("ac-4")) {
                    b9 = -1;
                }
                break;
            case 3001066:
                b9 = !str2.equals("apv1") ? (byte) -1 : (byte) 1;
                break;
            case 3004662:
                b9 = !str2.equals("av01") ? (byte) -1 : (byte) 2;
                break;
            case 3006243:
                b9 = !str2.equals("avc1") ? (byte) -1 : (byte) 3;
                break;
            case 3006244:
                b9 = !str2.equals("avc2") ? (byte) -1 : (byte) 4;
                break;
            case 3199032:
                b9 = !str2.equals("hev1") ? (byte) -1 : (byte) 5;
                break;
            case 3214780:
                b9 = !str2.equals("hvc1") ? (byte) -1 : (byte) 6;
                break;
            case 3224753:
                b9 = !str2.equals("iamf") ? (byte) -1 : (byte) 7;
                break;
            case 3356560:
                b9 = !str2.equals("mp4a") ? (byte) -1 : (byte) 8;
                break;
            case 3475740:
                b9 = !str2.equals("s263") ? (byte) -1 : (byte) 9;
                break;
            case 3624515:
                b9 = !str2.equals("vp09") ? (byte) -1 : (byte) 10;
                break;
            case 3631854:
                b9 = !str2.equals("vvc1") ? (byte) -1 : (byte) 11;
                break;
            case 3632040:
                b9 = !str2.equals("vvi1") ? (byte) -1 : (byte) 12;
                break;
            default:
                b9 = -1;
                break;
        }
        switch (b9) {
            case 0:
                return m489q(c7889x.f34888l, strArrSplit);
            case 1:
                return m490r(c7889x.f34888l, strArrSplit);
            case 2:
                return m491s(c7889x.f34888l, strArrSplit, c7889x.f34863I);
            case 3:
            case 4:
                return m492t(c7889x.f34888l, strArrSplit);
            case 5:
            case 6:
                return m497y(c7889x.f34888l, strArrSplit, c7889x.f34863I);
            case 7:
                return m498z(c7889x.f34888l, strArrSplit);
            case 8:
                return m488p(c7889x.f34888l, strArrSplit);
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return m496x(c7889x.f34888l, strArrSplit);
            case DateTimeConstants.OCTOBER /* 10 */:
                return m458B(c7889x.f34888l, strArrSplit);
            case DateTimeConstants.NOVEMBER /* 11 */:
            case DateTimeConstants.DECEMBER /* 12 */:
                return m459C(c7889x.f34888l, strArrSplit, c7889x.f34863I);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: B */
    private static a m458B(String str, String[] strArr) {
        if (strArr.length < 3) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i8 = Integer.parseInt(strArr[1]);
            int i9 = Integer.parseInt(strArr[2]);
            int iM471O = m471O(i8);
            if (iM471O == -1) {
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown VP9 profile: " + i8);
                return a.f504d;
            }
            int iM470N = m470N(i9);
            if (iM470N != -1) {
                return new a(iM471O, iM470N);
            }
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown VP9 level: " + i9);
            return a.f504d;
        } catch (NumberFormatException unused) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    private static a m459C(String str, String[] strArr, C7879n c7879n) {
        if (strArr.length < 3) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed VVC codec string: " + str);
            return null;
        }
        int i8 = 1;
        try {
            int i9 = Integer.parseInt(strArr[1]);
            if (i9 == 1) {
                if (c7879n != null && c7879n.f34775c == 6) {
                    i8 = 4096;
                } else if (c7879n == null || c7879n.f34777e != 8) {
                    i8 = 2;
                }
            } else {
                if (i9 != 65) {
                    AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown VVC profile IDC: " + strArr[1]);
                    return a.f504d;
                }
                i8 = 4;
            }
            String str2 = strArr[2];
            Integer numM472P = m472P(str2);
            if (numM472P != null) {
                return new a(i8, numM472P.intValue());
            }
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown VVC level string: " + str2);
            return a.f504d;
        } catch (NumberFormatException unused) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed VVC codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    private static int m460D(int i8) {
        if (i8 == 10) {
            return 1;
        }
        if (i8 == 20) {
            return 2;
        }
        if (i8 == 30) {
            return 4;
        }
        if (i8 == 40) {
            return 8;
        }
        if (i8 == 45) {
            return 16;
        }
        if (i8 == 50) {
            return 32;
        }
        if (i8 != 60) {
            return i8 != 70 ? -1 : 128;
        }
        return 64;
    }

    /* JADX INFO: renamed from: E */
    private static int m461E(int i8) {
        switch (i8) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: F */
    private static Integer m462F(String str) {
        str.getClass();
        switch (str) {
            case "H30":
                return 2;
            case "H60":
                return 8;
            case "H63":
                return 32;
            case "H90":
                return 128;
            case "H93":
                return 512;
            case "L30":
                return 1;
            case "L60":
                return 4;
            case "L63":
                return 16;
            case "L90":
                return 64;
            case "L93":
                return 256;
            case "H120":
                return 2048;
            case "H123":
                return 8192;
            case "H150":
                return 32768;
            case "H153":
                return 131072;
            case "H156":
                return 524288;
            case "H180":
                return 2097152;
            case "H183":
                return 8388608;
            case "H186":
                return 33554432;
            case "L120":
                return 1024;
            case "L123":
                return 4096;
            case "L150":
                return 16384;
            case "L153":
                return 65536;
            case "L156":
                return 262144;
            case "L180":
                return 1048576;
            case "L183":
                return 4194304;
            case "L186":
                return 16777216;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: G */
    private static int m463G(String str, int i8) {
        str.getClass();
        switch (str) {
            case "Opus":
                if (i8 == 0) {
                    return R.attr.label;
                }
                if (i8 == 1) {
                    return R.id.checkbox;
                }
                if (i8 == 2) {
                    return R.string.copy;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized IAMF Opus profile: " + i8);
                return -1;
            case "fLaC":
                if (i8 == 0) {
                    return R.attr.manageSpaceActivity;
                }
                if (i8 == 1) {
                    return R.id.empty;
                }
                if (i8 == 2) {
                    return R.string.defaultVoiceMailAlphaTag;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized IAMF FLAC profile: " + i8);
                return -1;
            case "ipcm":
                if (i8 == 0) {
                    return R.attr.writePermission;
                }
                if (i8 == 1) {
                    return R.id.icon2;
                }
                if (i8 == 2) {
                    return R.string.httpErrorUnsupportedScheme;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized IAMF PCM profile: " + i8);
                return -1;
            case "mp4a":
                if (i8 == 0) {
                    return R.attr.icon;
                }
                if (i8 == 1) {
                    return R.id.content;
                }
                if (i8 == 2) {
                    return R.string.copyUrl;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized IAMF AAC profile: " + i8);
                return -1;
            default:
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized codec identifier for IAMF auxiliary profile: " + str);
                return -1;
        }
    }

    /* JADX INFO: renamed from: H */
    public static boolean m464H(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() < f503d.length) {
            return false;
        }
        int iPosition = byteBuffer.position();
        int i8 = 0;
        while (true) {
            byte[] bArr = f503d;
            if (i8 >= bArr.length) {
                return true;
            }
            if (byteBuffer.get(iPosition + i8) != bArr[i8]) {
                return false;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: I */
    public static boolean m465I(byte[] bArr, int i8) {
        if (i8 < f503d.length) {
            return false;
        }
        int i9 = 0;
        while (true) {
            byte[] bArr2 = f503d;
            if (i9 >= bArr2.length) {
                return true;
            }
            if (bArr[i9] != bArr2[i9]) {
                return false;
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: J */
    public static boolean m466J(C7889x c7889x) {
        if (!Objects.equals(c7889x.f34893q, "application/x-itut-t35")) {
            return false;
        }
        for (byte[] bArr : c7889x.f34896t) {
            if (m465I(bArr, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    private static int m467K(int i8) {
        int i9 = 17;
        if (i8 != 17) {
            i9 = 20;
            if (i8 != 20) {
                i9 = 23;
                if (i8 != 23) {
                    i9 = 29;
                    if (i8 != 29) {
                        i9 = 39;
                        if (i8 != 39) {
                            i9 = 42;
                            if (i8 != 42) {
                                switch (i8) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: L */
    public static int[] m468L(byte[] bArr) {
        C0118I c0118i = new C0118I(bArr);
        c0118i.m179i0(5);
        int iM159T = c0118i.m159T();
        c0118i.m179i0(9);
        int iM159T2 = c0118i.m159T();
        c0118i.m179i0(20);
        return new int[]{c0118i.m163X(), iM159T2, iM159T};
    }

    /* JADX INFO: renamed from: M */
    public static boolean m469M(List list) {
        return list.size() == 1 && ((byte[]) list.get(0)).length == 1 && ((byte[]) list.get(0))[0] == 1;
    }

    /* JADX INFO: renamed from: N */
    private static int m470N(int i8) {
        if (i8 == 10) {
            return 1;
        }
        if (i8 == 11) {
            return 2;
        }
        if (i8 == 20) {
            return 4;
        }
        if (i8 == 21) {
            return 8;
        }
        if (i8 == 30) {
            return 16;
        }
        if (i8 == 31) {
            return 32;
        }
        if (i8 == 40) {
            return 64;
        }
        if (i8 == 41) {
            return 128;
        }
        if (i8 == 50) {
            return 256;
        }
        if (i8 == 51) {
            return 512;
        }
        switch (i8) {
            case 60:
                return 2048;
            case 61:
                return 4096;
            case 62:
                return 8192;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: O */
    private static int m471O(int i8) {
        if (i8 == 0) {
            return 1;
        }
        if (i8 == 1) {
            return 2;
        }
        if (i8 != 2) {
            return i8 != 3 ? -1 : 8;
        }
        return 4;
    }

    /* JADX INFO: renamed from: P */
    private static Integer m472P(String str) {
        str.getClass();
        switch (str) {
            case "H64":
                return 64;
            case "H67":
                return 256;
            case "H80":
                return 1024;
            case "H83":
                return 4096;
            case "H86":
                return 16384;
            case "H96":
                return 65536;
            case "L16":
                return 1;
            case "L32":
                return 2;
            case "L35":
                return 4;
            case "L48":
                return 8;
            case "L51":
                return 16;
            case "L64":
                return 32;
            case "L67":
                return 128;
            case "L80":
                return 512;
            case "L83":
                return 2048;
            case "L86":
                return 8192;
            case "L96":
                return 32768;
            case "H112":
                return 262144;
            case "H128":
                return 1048576;
            case "H144":
                return 4194304;
            case "L112":
                return 131072;
            case "L128":
                return 524288;
            case "L144":
                return 2097152;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m473a(int i8, int i9) {
        if (i8 == 0) {
            return i9 == 0 ? 257 : -1;
        }
        if (i8 == 1) {
            if (i9 == 0) {
                return 513;
            }
            return i9 == 1 ? 514 : -1;
        }
        if (i8 != 2) {
            return -1;
        }
        if (i9 == 1) {
            return 1026;
        }
        return i9 == 2 ? 1028 : -1;
    }

    /* JADX INFO: renamed from: b */
    private static int m474b(int i8) {
        if (i8 == 0) {
            return 1;
        }
        if (i8 == 1) {
            return 2;
        }
        if (i8 == 2) {
            return 4;
        }
        if (i8 != 3) {
            return i8 != 4 ? -1 : 16;
        }
        return 8;
    }

    /* JADX INFO: renamed from: c */
    private static int m475c(int i8, int i9) {
        switch (i8) {
            case 30:
                if (i9 == 0) {
                    return 257;
                }
                if (i9 == 1) {
                    return 258;
                }
                if (i9 == 2) {
                    return 260;
                }
                if (i9 == 3) {
                    return 264;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 33:
                if (i9 == 0) {
                    return 513;
                }
                if (i9 == 1) {
                    return 514;
                }
                if (i9 == 2) {
                    return 516;
                }
                if (i9 == 3) {
                    return 520;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 60:
                if (i9 == 0) {
                    return 1025;
                }
                if (i9 == 1) {
                    return 1026;
                }
                if (i9 == 2) {
                    return 1028;
                }
                if (i9 == 3) {
                    return 1032;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 63:
                if (i9 == 0) {
                    return 2049;
                }
                if (i9 == 1) {
                    return 2050;
                }
                if (i9 == 2) {
                    return 2052;
                }
                if (i9 == 3) {
                    return 2056;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 90:
                if (i9 == 0) {
                    return 4097;
                }
                if (i9 == 1) {
                    return 4098;
                }
                if (i9 == 2) {
                    return 4100;
                }
                if (i9 == 3) {
                    return 4104;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 93:
                if (i9 == 0) {
                    return 8193;
                }
                if (i9 == 1) {
                    return 8194;
                }
                if (i9 == 2) {
                    return 8196;
                }
                if (i9 == 3) {
                    return 8200;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 120:
                if (i9 == 0) {
                    return 16385;
                }
                if (i9 == 1) {
                    return 16386;
                }
                if (i9 == 2) {
                    return 16388;
                }
                if (i9 == 3) {
                    return 16392;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 123:
                if (i9 == 0) {
                    return 32769;
                }
                if (i9 == 1) {
                    return 32770;
                }
                if (i9 == 2) {
                    return 32772;
                }
                if (i9 == 3) {
                    return 32776;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 150:
                if (i9 == 0) {
                    return 65537;
                }
                if (i9 == 1) {
                    return 65538;
                }
                if (i9 == 2) {
                    return 65540;
                }
                if (i9 == 3) {
                    return 65544;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 153:
                if (i9 == 0) {
                    return 131073;
                }
                if (i9 == 1) {
                    return 131074;
                }
                if (i9 == 2) {
                    return 131076;
                }
                if (i9 == 3) {
                    return 131080;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 180:
                if (i9 == 0) {
                    return 262145;
                }
                if (i9 == 1) {
                    return 262146;
                }
                if (i9 == 2) {
                    return 262148;
                }
                if (i9 == 3) {
                    return 262152;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 183:
                if (i9 == 0) {
                    return 524289;
                }
                if (i9 == 1) {
                    return 524290;
                }
                if (i9 == 2) {
                    return 524292;
                }
                if (i9 == 3) {
                    return 524296;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 210:
                if (i9 == 0) {
                    return 1048577;
                }
                if (i9 == 1) {
                    return 1048578;
                }
                if (i9 == 2) {
                    return 1048580;
                }
                if (i9 == 3) {
                    return 1048584;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            case 213:
                if (i9 == 0) {
                    return 2097153;
                }
                if (i9 == 1) {
                    return 2097154;
                }
                if (i9 == 2) {
                    return 2097156;
                }
                if (i9 == 3) {
                    return 2097160;
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV band: " + i9);
                return -1;
            default:
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV level index: " + i8);
                return -1;
        }
    }

    /* JADX INFO: renamed from: d */
    private static int m476d(int i8) {
        switch (i8) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return 512;
            case DateTimeConstants.OCTOBER /* 10 */:
                return 1024;
            case DateTimeConstants.NOVEMBER /* 11 */:
                return 2048;
            case DateTimeConstants.DECEMBER /* 12 */:
                return 4096;
            case 13:
                return 8192;
            case 14:
                return 16384;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return 1048576;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    private static int m477e(int i8) {
        switch (i8) {
            case DateTimeConstants.OCTOBER /* 10 */:
                return 1;
            case DateTimeConstants.NOVEMBER /* 11 */:
                return 4;
            case DateTimeConstants.DECEMBER /* 12 */:
                return 8;
            case 13:
                return 16;
            default:
                switch (i8) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i8) {
                            case 30:
                                return 256;
                            case 31:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i8) {
                                    case 40:
                                        return 2048;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return 8192;
                                    default:
                                        switch (i8) {
                                            case 50:
                                                return 16384;
                                            case 51:
                                                return 32768;
                                            case 52:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: f */
    private static int m478f(int i8) {
        if (i8 == 66) {
            return 1;
        }
        if (i8 == 77) {
            return 2;
        }
        if (i8 == 88) {
            return 4;
        }
        if (i8 == 100) {
            return 8;
        }
        if (i8 == 110) {
            return 16;
        }
        if (i8 != 122) {
            return i8 != 244 ? -1 : 64;
        }
        return 32;
    }

    /* JADX INFO: renamed from: g */
    public static String m479g(byte[] bArr) {
        AbstractC1315o.m5653g(bArr.length >= 17, "Invalid APV CSD length: %s", bArr.length);
        byte b9 = bArr[0];
        AbstractC1315o.m5653g(b9 == 1, "Invalid APV CSD version: %s", b9);
        return AbstractC0144e0.m332G("apv1.apvf%d.apvl%d.apvb%d", Integer.valueOf(AbstractC1801k.m8586b(bArr[5])), Integer.valueOf(AbstractC1801k.m8586b(bArr[6])), Integer.valueOf(AbstractC1801k.m8586b(bArr[7])));
    }

    /* JADX INFO: renamed from: h */
    public static String m480h(int i8, int i9, int i10) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: i */
    public static List m481i(boolean z8) {
        return Collections.singletonList(z8 ? new byte[]{1} : new byte[]{0});
    }

    /* JADX INFO: renamed from: j */
    public static String m482j(int i8, boolean z8, int i9, int i10, int[] iArr, int i11) {
        StringBuilder sb = new StringBuilder(AbstractC0144e0.m332G("hvc1.%s%d.%X.%c%d", f501b[i8], Integer.valueOf(i9), Integer.valueOf(i10), Character.valueOf(z8 ? 'H' : 'L'), Integer.valueOf(i11)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i12 = 0; i12 < length; i12++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i12])));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: k */
    public static String m483k(byte[] bArr) {
        C0118I c0118i = new C0118I(bArr);
        String strM332G = null;
        String strM156Q = null;
        while (c0118i.m167b() > 0 && (strM332G == null || strM156Q == null)) {
            int iM159T = c0118i.m159T();
            int i8 = iM159T >> 3;
            boolean z8 = (iM159T & 2) != 0;
            boolean z9 = (iM159T & 1) != 0;
            int iM164Y = c0118i.m164Y();
            if (i8 > 4 && i8 < 24 && z8) {
                c0118i.m181k0();
                c0118i.m181k0();
            }
            if (z9) {
                c0118i.m180j0(c0118i.m164Y());
            }
            int iM177h = c0118i.m177h() + iM164Y;
            if (i8 == 31) {
                c0118i.m180j0(4);
                strM332G = AbstractC0144e0.m332G("iamf.%03X.%03X", Integer.valueOf(c0118i.m159T()), Integer.valueOf(c0118i.m159T()));
            } else if (i8 == 0) {
                c0118i.m181k0();
                strM156Q = c0118i.m156Q(4);
                if (strM156Q.equals("mp4a")) {
                    c0118i.m181k0();
                    c0118i.m180j0(2);
                    C0115F c0115f = new C0115F();
                    c0115f.m120m(c0118i);
                    int iM115h = c0115f.m115h(5);
                    if (iM115h == 31) {
                        iM115h = c0115f.m115h(6) + 32;
                    }
                    strM156Q = strM156Q + ".40." + iM115h;
                }
            }
            c0118i.m179i0(iM177h);
        }
        if (strM332G == null || strM156Q == null) {
            return null;
        }
        return strM332G + "." + strM156Q;
    }

    /* JADX INFO: renamed from: l */
    public static byte[] m484l(byte[] bArr, int i8, int i9) {
        byte[] bArr2 = f500a;
        byte[] bArr3 = new byte[bArr2.length + i9];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i8, bArr3, bArr2.length, i9);
        return bArr3;
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC1451w m485m(byte b9, byte b10, byte b11, byte b12) {
        return AbstractC1451w.m6716C(new byte[]{1, 1, b9, 2, 1, b10, 3, 1, b11, 4, 1, b12});
    }

    /* JADX INFO: renamed from: n */
    private static Integer m486n(String str) {
        str.getClass();
        switch (str) {
            case "01":
                return 1;
            case "02":
                return 2;
            case "03":
                return 4;
            case "04":
                return 8;
            case "05":
                return 16;
            case "06":
                return 32;
            case "07":
                return 64;
            case "08":
                return 128;
            case "09":
                return 256;
            case "10":
                return 512;
            case "11":
                return 1024;
            case "12":
                return 2048;
            case "13":
                return 4096;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private static Integer m487o(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                return 16;
            case "05":
                return 32;
            case "06":
                return 64;
            case "07":
                return 128;
            case "08":
                return 256;
            case "09":
                return 512;
            case "10":
                return 1024;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: p */
    private static a m488p(String str, String[] strArr) {
        if (strArr.length != 3) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if ("audio/mp4a-latm".equals(AbstractC7848F.m36756h(Integer.parseInt(strArr[1], 16)))) {
                int iM467K = m467K(Integer.parseInt(strArr[2]));
                if (iM467K != -1) {
                    return new a(iM467K, 0);
                }
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized MP4A profile: " + iM467K);
                return a.f504d;
            }
        } catch (NumberFormatException unused) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    private static a m489q(String str, String[] strArr) {
        if (strArr.length != 4) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
        try {
            int i8 = Integer.parseInt(strArr[1]);
            int i9 = Integer.parseInt(strArr[2]);
            int i10 = Integer.parseInt(strArr[3]);
            int iM473a = m473a(i8, i9);
            if (iM473a == -1) {
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i8 + "." + i9);
                return a.f504d;
            }
            int iM474b = m474b(i10);
            if (iM474b != -1) {
                return new a(iM473a, iM474b);
            }
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown AC-4 level: " + i10);
            return a.f504d;
        } catch (NumberFormatException unused) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    private static a m490r(String str, String[] strArr) {
        if (strArr.length < 4) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str);
            return null;
        }
        int i8 = 1;
        try {
            int i9 = Integer.parseInt(strArr[1].substring(4));
            int i10 = Integer.parseInt(strArr[2].substring(4));
            int i11 = Integer.parseInt(strArr[3].substring(4));
            if (i9 != 33) {
                if (i9 != 44) {
                    AbstractC0172u.m613h("CodecSpecificDataUtil", "Unrecognized APV profile: " + i9);
                    return a.f504d;
                }
                i8 = 8192;
            }
            int iM475c = m475c(i10, i11);
            return iM475c == -1 ? a.f504d : new a(i8, iM475c);
        } catch (NumberFormatException e9) {
            AbstractC0172u.m614i("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str, e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    private static a m491s(String str, String[] strArr, C7879n c7879n) {
        int i8;
        if (strArr.length < 4) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i9 = 1;
        try {
            int i10 = Integer.parseInt(strArr[1]);
            int i11 = Integer.parseInt(strArr[2].substring(0, 2));
            int i12 = Integer.parseInt(strArr[3]);
            if (i10 != 0) {
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown AV1 profile: " + i10);
                return a.f504d;
            }
            if (i12 != 8 && i12 != 10) {
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown AV1 bit depth: " + i12);
                return a.f504d;
            }
            if (i12 != 8) {
                i9 = (c7879n == null || !(c7879n.f34776d != null || (i8 = c7879n.f34775c) == 7 || i8 == 6)) ? 2 : 4096;
            }
            int iM476d = m476d(i11);
            if (iM476d != -1) {
                return new a(i9, iM476d);
            }
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown AV1 level: " + i11);
            return a.f504d;
        } catch (NumberFormatException unused) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private static a m492t(String str, String[] strArr) {
        int i8;
        int i9;
        if (strArr.length < 2) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i9 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i8 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i10 = Integer.parseInt(strArr[1]);
                i8 = Integer.parseInt(strArr[2]);
                i9 = i10;
            }
            int iM478f = m478f(i9);
            if (iM478f == -1) {
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown AVC profile: " + i9);
                return a.f504d;
            }
            int iM477e = m477e(i8);
            if (iM477e != -1) {
                return new a(iM478f, iM477e);
            }
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown AVC level: " + i8);
            return a.f504d;
        } catch (NumberFormatException unused) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    public static Pair m493u(C7889x c7889x) {
        a aVarM457A = m457A(c7889x);
        if (aVarM457A == null || !aVarM457A.m501c()) {
            return null;
        }
        return new Pair(Integer.valueOf(aVarM457A.m500b()), Integer.valueOf(aVarM457A.m499a()));
    }

    /* JADX INFO: renamed from: v */
    public static String m494v(C7889x c7889x) {
        Pair pairM493u;
        if (!Objects.equals(c7889x.f34893q, "video/dolby-vision") || (pairM493u = m493u(c7889x)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairM493u.first).intValue();
        if (iIntValue == 16 || iIntValue == 32 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        if (iIntValue != 1024) {
            return null;
        }
        return "video/av01";
    }

    /* JADX INFO: renamed from: w */
    private static a m495w(String str, String[] strArr) {
        if (strArr.length < 3) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f502c.matcher(strArr[1]);
        if (!matcher.matches()) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String str2 = (String) AbstractC1315o.m5662p(matcher.group(1));
        Integer numM487o = m487o(str2);
        if (numM487o == null) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown Dolby Vision profile string: " + str2);
            return a.f504d;
        }
        String str3 = strArr[2];
        Integer numM486n = m486n(str3);
        if (numM486n != null) {
            return new a(numM487o.intValue(), numM486n.intValue());
        }
        AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown Dolby Vision level string: " + str3);
        return null;
    }

    /* JADX INFO: renamed from: x */
    private static a m496x(String str, String[] strArr) {
        if (strArr.length < 3) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: " + str);
            return null;
        }
        try {
            int i8 = Integer.parseInt(strArr[1]);
            int i9 = Integer.parseInt(strArr[2]);
            int iM461E = m461E(i8);
            if (iM461E == -1) {
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown H263 profile: " + i8);
                return a.f504d;
            }
            int iM460D = m460D(i9);
            if (iM460D != -1) {
                return new a(iM461E, iM460D);
            }
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown H263 level: " + i9);
            return a.f504d;
        } catch (NumberFormatException unused) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    public static a m497y(String str, String[] strArr, C7879n c7879n) {
        if (strArr.length < 4) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i8 = 1;
        Matcher matcher = f502c.matcher(strArr[1]);
        if (!matcher.matches()) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown HEVC profile string: " + strGroup);
                return a.f504d;
            }
            i8 = (c7879n == null || c7879n.f34775c != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        Integer numM462F = m462F(str2);
        if (numM462F != null) {
            return new a(i8, numM462F.intValue());
        }
        AbstractC0172u.m613h("CodecSpecificDataUtil", "Unknown HEVC level string: " + str2);
        return a.f504d;
    }

    /* JADX INFO: renamed from: z */
    private static a m498z(String str, String[] strArr) {
        if (strArr.length < 4) {
            AbstractC0172u.m613h("CodecSpecificDataUtil", "Ignoring malformed IAMF codec string: " + str);
            return null;
        }
        try {
            int iM463G = m463G(strArr[3], Integer.parseInt(strArr[1]));
            return iM463G == -1 ? a.f504d : new a(iM463G, 0);
        } catch (NumberFormatException e9) {
            AbstractC0172u.m614i("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + strArr[1], e9);
            return null;
        }
    }
}
