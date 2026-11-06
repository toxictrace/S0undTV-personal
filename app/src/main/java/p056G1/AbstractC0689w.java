package p056G1;

import org.joda.time.DateTimeConstants;
import p010B0.C0115F;
import p086J4.AbstractC1315o;
import p113M4.AbstractC1607c;
import p113M4.AbstractC1608d;
import p463y0.C7849G;

/* JADX INFO: renamed from: G1.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0689w {

    /* JADX INFO: renamed from: G1.w$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f2958a;

        /* JADX INFO: renamed from: b */
        public long f2959b;

        /* JADX INFO: renamed from: c */
        public int f2960c;
    }

    /* JADX INFO: renamed from: G1.w$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int f2961a;

        /* JADX INFO: renamed from: b */
        public final int f2962b;

        /* JADX INFO: renamed from: c */
        public final int f2963c;

        /* JADX INFO: renamed from: d */
        public final byte[] f2964d;

        private c(int i8, int i9, int i10, byte[] bArr) {
            this.f2961a = i8;
            this.f2962b = i9;
            this.f2963c = i10;
            this.f2964d = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m3115a(int i8) throws C7849G {
        if (i8 == 0) {
            return 768;
        }
        if (i8 == 1) {
            return 1024;
        }
        if (i8 == 2 || i8 == 3) {
            return 2048;
        }
        if (i8 == 4) {
            return 4096;
        }
        throw C7849G.m36774e("Unsupported coreSbrFrameLengthIndex " + i8);
    }

    /* JADX INFO: renamed from: b */
    private static double m3116b(int i8) throws C7849G {
        switch (i8) {
            case 14700:
            case 16000:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case 32000:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case 48000:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw C7849G.m36774e("Unsupported sampling rate " + i8);
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m3117c(int i8) throws C7849G {
        switch (i8) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return 48000;
            case 4:
                return 44100;
            case 5:
                return 32000;
            case 6:
                return 24000;
            case 7:
                return 22050;
            case 8:
                return 16000;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return 12000;
            case DateTimeConstants.OCTOBER /* 10 */:
                return 11025;
            case DateTimeConstants.NOVEMBER /* 11 */:
                return 8000;
            case DateTimeConstants.DECEMBER /* 12 */:
                return 7350;
            case 13:
            case 14:
            default:
                throw C7849G.m36774e("Unsupported sampling rate index " + i8);
            case 15:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return 40000;
            case 18:
                return 38400;
            case 19:
                return 34150;
            case 20:
                return 28800;
            case 21:
                return 25600;
            case 22:
                return 20000;
            case 23:
                return 19200;
            case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                return 17075;
            case 25:
                return 14400;
            case 26:
                return 12800;
            case 27:
                return 9600;
        }
    }

    /* JADX INFO: renamed from: d */
    private static int m3118d(int i8) throws C7849G {
        if (i8 == 0 || i8 == 1) {
            return 0;
        }
        int i9 = 2;
        if (i8 != 2) {
            i9 = 3;
            if (i8 != 3) {
                if (i8 == 4) {
                    return 1;
                }
                throw C7849G.m36774e("Unsupported coreSbrFrameLengthIndex " + i8);
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3119e(int i8) {
        return (i8 & 16777215) == 12583333;
    }

    /* JADX INFO: renamed from: f */
    public static int m3120f(C0115F c0115f) {
        if (!c0115f.m114g()) {
            return 0;
        }
        c0115f.m125r(2);
        return c0115f.m115h(13);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m3121g(C0115F c0115f, b bVar) throws C7849G {
        c0115f.m111d();
        int iM3125k = m3125k(c0115f, 3, 8, 8);
        bVar.f2958a = iM3125k;
        if (iM3125k == -1) {
            return false;
        }
        long jM3126l = m3126l(c0115f, 2, 8, 32);
        bVar.f2959b = jM3126l;
        if (jM3126l == -1) {
            return false;
        }
        if (jM3126l > 16) {
            throw C7849G.m36774e("Contains sub-stream with an invalid packet label " + bVar.f2959b);
        }
        if (jM3126l == 0) {
            int i8 = bVar.f2958a;
            if (i8 == 1) {
                throw C7849G.m36770a("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i8 == 2) {
                throw C7849G.m36770a("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i8 == 17) {
                throw C7849G.m36770a("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iM3125k2 = m3125k(c0115f, 11, 24, 24);
        bVar.f2960c = iM3125k2;
        return iM3125k2 != -1;
    }

    /* JADX INFO: renamed from: h */
    public static c m3122h(C0115F c0115f) throws C7849G {
        int iM115h = c0115f.m115h(8);
        int iM115h2 = c0115f.m115h(5);
        int iM115h3 = iM115h2 == 31 ? c0115f.m115h(24) : m3117c(iM115h2);
        int iM115h4 = c0115f.m115h(3);
        int iM3115a = m3115a(iM115h4);
        int iM3118d = m3118d(iM115h4);
        c0115f.m125r(2);
        m3130p(c0115f);
        m3127m(c0115f, m3124j(c0115f), iM3118d);
        byte[] bArr = null;
        if (c0115f.m114g()) {
            int iM3125k = m3125k(c0115f, 2, 4, 8) + 1;
            for (int i8 = 0; i8 < iM3125k; i8++) {
                int iM3125k2 = m3125k(c0115f, 4, 8, 16);
                int iM3125k3 = m3125k(c0115f, 4, 8, 16);
                if (iM3125k2 == 7) {
                    int iM115h5 = c0115f.m115h(4) + 1;
                    c0115f.m125r(4);
                    byte[] bArr2 = new byte[iM115h5];
                    for (int i9 = 0; i9 < iM115h5; i9++) {
                        bArr2[i9] = (byte) c0115f.m115h(8);
                    }
                    bArr = bArr2;
                } else {
                    c0115f.m125r(iM3125k3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double dM3116b = m3116b(iM115h3);
        return new c(iM115h, (int) (((double) iM115h3) * dM3116b), (int) (((double) iM3115a) * dM3116b), bArr3);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m3123i(C0115F c0115f) {
        c0115f.m125r(3);
        boolean zM114g = c0115f.m114g();
        if (zM114g) {
            c0115f.m125r(13);
        }
        return zM114g;
    }

    /* JADX INFO: renamed from: j */
    private static int m3124j(C0115F c0115f) {
        int iM115h = c0115f.m115h(5);
        int iM3125k = 0;
        for (int i8 = 0; i8 < iM115h + 1; i8++) {
            int iM115h2 = c0115f.m115h(3);
            iM3125k += m3125k(c0115f, 5, 8, 16) + 1;
            if ((iM115h2 == 0 || iM115h2 == 2) && c0115f.m114g()) {
                m3130p(c0115f);
            }
        }
        return iM3125k;
    }

    /* JADX INFO: renamed from: k */
    private static int m3125k(C0115F c0115f, int i8, int i9, int i10) {
        AbstractC1315o.m5650d(Math.max(Math.max(i8, i9), i10) <= 31);
        int i11 = (1 << i8) - 1;
        int i12 = (1 << i9) - 1;
        AbstractC1607c.m7530a(AbstractC1607c.m7530a(i11, i12), 1 << i10);
        if (c0115f.m109b() < i8) {
            return -1;
        }
        int iM115h = c0115f.m115h(i8);
        if (iM115h != i11) {
            return iM115h;
        }
        if (c0115f.m109b() < i9) {
            return -1;
        }
        int iM115h2 = c0115f.m115h(i9);
        int i13 = iM115h + iM115h2;
        if (iM115h2 != i12) {
            return i13;
        }
        if (c0115f.m109b() < i10) {
            return -1;
        }
        return i13 + c0115f.m115h(i10);
    }

    /* JADX INFO: renamed from: l */
    private static long m3126l(C0115F c0115f, int i8, int i9, int i10) {
        AbstractC1315o.m5650d(Math.max(Math.max(i8, i9), i10) <= 63);
        long j8 = (1 << i8) - 1;
        long j9 = (1 << i9) - 1;
        AbstractC1608d.m7536a(AbstractC1608d.m7536a(j8, j9), 1 << i10);
        if (c0115f.m109b() < i8) {
            return -1L;
        }
        long jM117j = c0115f.m117j(i8);
        if (jM117j != j8) {
            return jM117j;
        }
        if (c0115f.m109b() < i9) {
            return -1L;
        }
        long jM117j2 = c0115f.m117j(i9);
        long j10 = jM117j + jM117j2;
        if (jM117j2 != j9) {
            return j10;
        }
        if (c0115f.m109b() < i10) {
            return -1L;
        }
        return j10 + c0115f.m117j(i10);
    }

    /* JADX INFO: renamed from: m */
    private static void m3127m(C0115F c0115f, int i8, int i9) {
        int iM115h;
        int iM3125k = m3125k(c0115f, 4, 8, 16) + 1;
        c0115f.m124q();
        for (int i10 = 0; i10 < iM3125k; i10++) {
            int iM115h2 = c0115f.m115h(2);
            if (iM115h2 == 0) {
                m3123i(c0115f);
                if (i9 > 0) {
                    m3129o(c0115f);
                }
            } else if (iM115h2 == 1) {
                if (m3123i(c0115f)) {
                    c0115f.m124q();
                }
                if (i9 > 0) {
                    m3129o(c0115f);
                    iM115h = c0115f.m115h(2);
                } else {
                    iM115h = 0;
                }
                if (iM115h > 0) {
                    c0115f.m125r(6);
                    int iM115h3 = c0115f.m115h(2);
                    c0115f.m125r(4);
                    if (c0115f.m114g()) {
                        c0115f.m125r(5);
                    }
                    if (iM115h == 2 || iM115h == 3) {
                        c0115f.m125r(6);
                    }
                    if (iM115h3 == 2) {
                        c0115f.m124q();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i8 - 1) / Math.log(2.0d))) + 1;
                int iM115h4 = c0115f.m115h(2);
                if (iM115h4 > 0 && c0115f.m114g()) {
                    c0115f.m125r(iFloor);
                }
                if (c0115f.m114g()) {
                    c0115f.m125r(iFloor);
                }
                if (i9 == 0 && iM115h4 == 0) {
                    c0115f.m124q();
                }
            } else if (iM115h2 == 3) {
                m3125k(c0115f, 4, 8, 16);
                int iM3125k2 = m3125k(c0115f, 4, 8, 16);
                if (c0115f.m114g()) {
                    m3125k(c0115f, 8, 16, 0);
                }
                c0115f.m124q();
                if (iM3125k2 > 0) {
                    c0115f.m125r(iM3125k2 * 8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private static void m3128n(C0115F c0115f, int i8) {
        int iM115h;
        boolean zM114g = c0115f.m114g();
        int i9 = zM114g ? 1 : 5;
        int i10 = zM114g ? 7 : 5;
        int i11 = zM114g ? 8 : 6;
        int i12 = 0;
        while (i12 < i8) {
            if (c0115f.m114g()) {
                c0115f.m125r(7);
                iM115h = 0;
            } else {
                if (c0115f.m115h(2) == 3 && c0115f.m115h(i10) * i9 != 0) {
                    c0115f.m124q();
                }
                iM115h = c0115f.m115h(i11) * i9;
                if (iM115h != 0 && iM115h != 180) {
                    c0115f.m124q();
                }
                c0115f.m124q();
            }
            if (iM115h != 0 && iM115h != 180 && c0115f.m114g()) {
                i12++;
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: o */
    private static void m3129o(C0115F c0115f) {
        c0115f.m125r(3);
        c0115f.m125r(8);
        boolean zM114g = c0115f.m114g();
        boolean zM114g2 = c0115f.m114g();
        if (zM114g) {
            c0115f.m125r(5);
        }
        if (zM114g2) {
            c0115f.m125r(6);
        }
    }

    /* JADX INFO: renamed from: p */
    private static void m3130p(C0115F c0115f) {
        int iM115h = c0115f.m115h(2);
        if (iM115h == 0) {
            c0115f.m125r(6);
            return;
        }
        int iM3125k = m3125k(c0115f, 5, 8, 16) + 1;
        if (iM115h == 1) {
            c0115f.m125r(iM3125k * 7);
        } else if (iM115h == 2) {
            m3128n(c0115f, iM3125k);
        }
    }
}
