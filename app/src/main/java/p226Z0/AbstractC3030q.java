package p226Z0;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p010B0.C0115F;
import p010B0.C0118I;
import p086J4.AbstractC1315o;
import p463y0.C7849G;
import p463y0.C7884s;
import p463y0.C7889x;

/* JADX INFO: renamed from: Z0.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3030q {

    /* JADX INFO: renamed from: a */
    private static final int[] f12691a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b */
    private static final int[] f12692b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* JADX INFO: renamed from: c */
    private static final int[] f12693c = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: d */
    private static final int[] f12694d = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* JADX INFO: renamed from: e */
    private static final int[] f12695e = {5, 8, 10, 12};

    /* JADX INFO: renamed from: f */
    private static final int[] f12696f = {6, 9, 12, 15};

    /* JADX INFO: renamed from: g */
    private static final int[] f12697g = {2, 4, 6, 8};

    /* JADX INFO: renamed from: h */
    private static final int[] f12698h = {9, 11, 13, 16};

    /* JADX INFO: renamed from: i */
    private static final int[] f12699i = {5, 8, 10, 12};

    /* JADX INFO: renamed from: Z0.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f12700a;

        /* JADX INFO: renamed from: b */
        public final int f12701b;

        /* JADX INFO: renamed from: c */
        public final int f12702c;

        /* JADX INFO: renamed from: d */
        public final int f12703d;

        /* JADX INFO: renamed from: e */
        public final long f12704e;

        /* JADX INFO: renamed from: f */
        public final int f12705f;

        private b(String str, int i8, int i9, int i10, long j8, int i11) {
            this.f12700a = str;
            this.f12702c = i8;
            this.f12701b = i9;
            this.f12703d = i10;
            this.f12704e = j8;
            this.f12705f = i11;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m13985a(byte[] bArr, int i8) throws C7849G {
        int i9 = i8 - 2;
        if (((bArr[i8 - 1] & 255) | ((bArr[i9] << 8) & 65535)) != AbstractC0144e0.m435v(bArr, 0, i9, 65535)) {
            throw C7849G.m36770a("CRC check failed", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static int m13986b(byte[] bArr) {
        int i8;
        byte b9;
        int i9;
        int i10;
        byte b10;
        boolean z8 = false;
        byte b11 = bArr[0];
        if (b11 != -2) {
            if (b11 == -1) {
                i10 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b10 = bArr[9];
            } else if (b11 != 31) {
                i8 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b9 = bArr[7];
            } else {
                i10 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b10 = bArr[8];
            }
            i9 = (((b10 & 60) >> 2) | i10) + 1;
            z8 = true;
            if (z8) {
                return (i9 * 16) / 14;
            }
            return i9;
        }
        i8 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b9 = bArr[6];
        i9 = (((b9 & 240) >> 4) | i8) + 1;
        if (z8) {
            return (i9 * 16) / 14;
        }
        return i9;
    }

    /* JADX INFO: renamed from: c */
    public static int m13987c(int i8) {
        if (i8 == 2147385345 || i8 == -25230976 || i8 == 536864768 || i8 == -14745368) {
            return 1;
        }
        if (i8 == 1683496997 || i8 == 622876772) {
            return 2;
        }
        if (i8 == 1078008818 || i8 == -233094848) {
            return 3;
        }
        return (i8 == 1908687592 || i8 == -398277519) ? 4 : 0;
    }

    /* JADX INFO: renamed from: d */
    private static C0115F m13988d(byte[] bArr) {
        byte b9 = bArr[0];
        if (b9 == 127 || b9 == 100 || b9 == 64 || b9 == 113) {
            return new C0115F(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (m13991g(bArrCopyOf)) {
            for (int i8 = 0; i8 < bArrCopyOf.length - 1; i8 += 2) {
                byte b10 = bArrCopyOf[i8];
                int i9 = i8 + 1;
                bArrCopyOf[i8] = bArrCopyOf[i9];
                bArrCopyOf[i9] = b10;
            }
        }
        C0115F c0115f = new C0115F(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            C0115F c0115f2 = new C0115F(bArrCopyOf);
            while (c0115f2.m109b() >= 16) {
                c0115f2.m125r(2);
                c0115f.m113f(c0115f2.m115h(14), 14);
            }
        }
        c0115f.m121n(bArrCopyOf);
        return c0115f;
    }

    /* JADX INFO: renamed from: e */
    private static int m13989e(int i8) {
        int i9 = (i8 & 1) != 0 ? 1 : 0;
        if ((i8 & 2) != 0) {
            i9 += 2;
        }
        if ((i8 & 4) != 0) {
            i9 += 2;
        }
        if ((i8 & 8) != 0) {
            i9++;
        }
        if ((i8 & 16) != 0) {
            i9++;
        }
        if ((i8 & 32) != 0) {
            i9 += 2;
        }
        if ((i8 & 64) != 0) {
            i9 += 2;
        }
        if ((i8 & 128) != 0) {
            i9++;
        }
        if ((i8 & 256) != 0) {
            i9++;
        }
        if ((i8 & 512) != 0) {
            i9 += 2;
        }
        if ((i8 & 1024) != 0) {
            i9 += 2;
        }
        if ((i8 & 2048) != 0) {
            i9 += 2;
        }
        if ((i8 & 4096) != 0) {
            i9++;
        }
        if ((i8 & 8192) != 0) {
            i9 += 2;
        }
        if ((i8 & 16384) != 0) {
            i9++;
        }
        return (i8 & 32768) != 0 ? i9 + 2 : i9;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m13990f(String str) {
        return Objects.equals(str, "audio/vnd.dts") || Objects.equals(str, "audio/vnd.dts.hd");
    }

    /* JADX INFO: renamed from: g */
    private static boolean m13991g(byte[] bArr) {
        byte b9 = bArr[0];
        return b9 == -2 || b9 == -1 || b9 == 37 || b9 == -14 || b9 == -24;
    }

    /* JADX INFO: renamed from: h */
    private static void m13992h(C0115F c0115f, boolean z8, boolean z9, int i8, boolean z10, int[] iArr) {
        boolean zM114g = c0115f.m114g();
        if (zM114g) {
            c0115f.m125r(8);
        }
        if (c0115f.m114g()) {
            c0115f.m125r(5);
        }
        if (zM114g && z8) {
            c0115f.m125r(8);
        }
        if (z10 && c0115f.m114g()) {
            AbstractC1315o.m5662p(iArr);
            c0115f.m125r(7);
            if (c0115f.m115h(2) < 3) {
                c0115f.m125r(3);
            } else {
                c0115f.m125r(8);
            }
            boolean zM114g2 = c0115f.m114g();
            for (int i9 : iArr) {
                if (zM114g2) {
                    c0115f.m125r(i9 * 6);
                } else {
                    c0115f.m125r(6);
                }
            }
            int[] iArr2 = new int[3];
            iArr2[0] = i8;
            int i10 = 1;
            if (z9) {
                iArr2[1] = 6;
                i10 = 2;
            }
            if (z8) {
                iArr2[i10] = 2;
                i10++;
            }
            for (int i11 : iArr) {
                for (int i12 = 0; i12 < i10; i12++) {
                    int i13 = iArr2[i12];
                    for (int i14 = 0; i14 < i13; i14++) {
                        c0115f.m125r(Integer.bitCount(c0115f.m115h(i11)) * 6);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static String m13993i(C0115F c0115f) throws C7849G {
        int iM115h = c0115f.m115h(2);
        if (iM115h == 0) {
            return (c0115f.m115h(12) & 256) != 0 ? "audio/vnd.dts.hd;profile=lbr" : "audio/vnd.dts.hd";
        }
        if (iM115h == 1) {
            return "audio/vnd.dts.hd";
        }
        if (iM115h == 2) {
            return "audio/vnd.dts.hd;profile=lbr";
        }
        throw C7849G.m36770a("Unsupported coding mode in DTS HD header: " + iM115h, null);
    }

    /* JADX INFO: renamed from: j */
    public static int m13994j(ByteBuffer byteBuffer) {
        int i8;
        byte b9;
        int i9;
        byte b10;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b11 = byteBuffer.get(iPosition);
        if (b11 != -2) {
            if (b11 == -1) {
                i8 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b10 = byteBuffer.get(iPosition + 7);
            } else if (b11 != 31) {
                i8 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b9 = byteBuffer.get(iPosition + 5);
            } else {
                i8 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b10 = byteBuffer.get(iPosition + 6);
            }
            i9 = b10 & 60;
            return (((i9 >> 2) | i8) + 1) * 32;
        }
        i8 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b9 = byteBuffer.get(iPosition + 4);
        i9 = b9 & 252;
        return (((i9 >> 2) | i8) + 1) * 32;
    }

    /* JADX INFO: renamed from: k */
    public static int m13995k(byte[] bArr) {
        int i8;
        byte b9;
        int i9;
        byte b10;
        byte b11 = bArr[0];
        if (b11 != -2) {
            if (b11 == -1) {
                i8 = (bArr[4] & 7) << 4;
                b10 = bArr[7];
            } else if (b11 != 31) {
                i8 = (bArr[4] & 1) << 6;
                b9 = bArr[5];
            } else {
                i8 = (bArr[5] & 7) << 4;
                b10 = bArr[6];
            }
            i9 = b10 & 60;
            return (((i9 >> 2) | i8) + 1) * 32;
        }
        i8 = (bArr[5] & 1) << 6;
        b9 = bArr[4];
        i9 = b9 & 252;
        return (((i9 >> 2) | i8) + 1) * 32;
    }

    /* JADX INFO: renamed from: l */
    public static C7889x m13996l(byte[] bArr, String str, String str2, int i8, String str3, C7884s c7884s) {
        C0115F c0115fM13988d = m13988d(bArr);
        c0115fM13988d.m125r(60);
        int i9 = f12691a[c0115fM13988d.m115h(6)];
        int i10 = f12692b[c0115fM13988d.m115h(4)];
        int iM115h = c0115fM13988d.m115h(5);
        int[] iArr = f12693c;
        int i11 = iM115h >= iArr.length ? -1 : (iArr[iM115h] * DateTimeConstants.MILLIS_PER_SECOND) / 2;
        c0115fM13988d.m125r(10);
        return new C7889x.b().m37125p0(str).m37112c0(str3).m37095G0("audio/vnd.dts").m37107X(i11).m37108Y(i9 + (c0115fM13988d.m115h(2) > 0 ? 1 : 0)).m37096H0(i10).m37118i0(c7884s).m37129t0(str2).m37093E0(i8).m37104U();
    }

    /* JADX INFO: renamed from: m */
    public static b m13997m(byte[] bArr) throws C7849G {
        int i8;
        int i9;
        boolean zM114g;
        int[] iArr;
        int iM115h;
        int iM115h2;
        int i10;
        String strM13993i;
        int i11;
        long jM407l1;
        int i12;
        boolean z8;
        boolean z9;
        boolean z10;
        int iM115h3;
        int[] iArr2;
        C0115F c0115fM13988d = m13988d(bArr);
        c0115fM13988d.m125r(40);
        int iM115h4 = c0115fM13988d.m115h(2);
        if (c0115fM13988d.m114g()) {
            i8 = 20;
            i9 = 12;
        } else {
            i8 = 16;
            i9 = 8;
        }
        c0115fM13988d.m125r(i9);
        int i13 = 1;
        int iM115h5 = c0115fM13988d.m115h(i8) + 1;
        boolean zM114g2 = c0115fM13988d.m114g();
        if (zM114g2) {
            iM115h = c0115fM13988d.m115h(2);
            iM115h2 = (c0115fM13988d.m115h(3) + 1) * 512;
            if (c0115fM13988d.m114g()) {
                c0115fM13988d.m125r(36);
            }
            int iM115h6 = c0115fM13988d.m115h(3) + 1;
            int iM115h7 = c0115fM13988d.m115h(3) + 1;
            if (iM115h6 != 1 || iM115h7 != 1) {
                throw C7849G.m36774e("Multiple audio presentations or assets not supported");
            }
            int i14 = iM115h4 + 1;
            int iM115h8 = c0115fM13988d.m115h(i14);
            for (int i15 = 0; i15 < i14; i15++) {
                if (((iM115h8 >> i15) & 1) == 1) {
                    c0115fM13988d.m125r(8);
                }
            }
            zM114g = c0115fM13988d.m114g();
            if (zM114g) {
                c0115fM13988d.m125r(2);
                int iM115h9 = (c0115fM13988d.m115h(2) + 1) << 2;
                int iM115h10 = c0115fM13988d.m115h(2) + 1;
                iArr2 = new int[iM115h10];
                for (int i16 = 0; i16 < iM115h10; i16++) {
                    iArr2[i16] = m13989e(c0115fM13988d.m115h(iM115h9));
                }
            } else {
                iArr2 = null;
            }
            iArr = iArr2;
        } else {
            zM114g = false;
            iArr = null;
            iM115h = -1;
            iM115h2 = 0;
        }
        c0115fM13988d.m125r(i8);
        c0115fM13988d.m125r(12);
        if (zM114g2) {
            if (c0115fM13988d.m114g()) {
                c0115fM13988d.m125r(4);
            }
            if (c0115fM13988d.m114g()) {
                c0115fM13988d.m125r(24);
            }
            if (c0115fM13988d.m114g()) {
                c0115fM13988d.m126s(c0115fM13988d.m115h(10) + 1);
            }
            int i17 = 5;
            c0115fM13988d.m125r(5);
            int i18 = f12694d[c0115fM13988d.m115h(4)];
            int iM115h11 = c0115fM13988d.m115h(8) + 1;
            if (c0115fM13988d.m114g()) {
                boolean zM114g3 = iM115h11 > 2 ? c0115fM13988d.m114g() : false;
                boolean zM114g4 = iM115h11 > 6 ? c0115fM13988d.m114g() : false;
                if (c0115fM13988d.m114g()) {
                    iM115h3 = (c0115fM13988d.m115h(2) + 1) << 2;
                    c0115fM13988d.m125r(iM115h3);
                } else {
                    iM115h3 = 0;
                }
                int iM115h12 = c0115fM13988d.m115h(3);
                int[] iArr3 = new int[iM115h12];
                for (int i19 = 0; i19 < iM115h12; i19++) {
                    iArr3[i19] = c0115fM13988d.m115h(iM115h3);
                }
                int i20 = 0;
                while (i20 < iM115h12) {
                    int iM13989e = m13989e(iArr3[i20]);
                    int i21 = i17;
                    int iM115h13 = c0115fM13988d.m115h(i17) + 1;
                    boolean z11 = zM114g;
                    for (int i22 = 0; i22 < iM13989e; i22++) {
                        c0115fM13988d.m125r(Integer.bitCount(c0115fM13988d.m115h(iM115h13)) * 5);
                    }
                    i20++;
                    i17 = i21;
                    zM114g = z11;
                }
                boolean z12 = zM114g3;
                z8 = zM114g;
                z9 = z12;
                z10 = zM114g4;
            } else {
                c0115fM13988d.m125r(3);
                z8 = zM114g;
                z9 = false;
                z10 = false;
            }
            m13992h(c0115fM13988d, z9, z10, iM115h11, z8, iArr);
            i11 = iM115h11;
            i10 = i18;
            strM13993i = m13993i(c0115fM13988d);
        } else {
            i13 = 1;
            i10 = -2147483647;
            strM13993i = null;
            i11 = -1;
        }
        if (zM114g2) {
            if (iM115h == 0) {
                i12 = 32000;
            } else if (iM115h == i13) {
                i12 = 44100;
            } else {
                if (iM115h != 2) {
                    throw C7849G.m36770a("Unsupported reference clock code in DTS HD header: " + iM115h, null);
                }
                i12 = 48000;
            }
            jM407l1 = AbstractC0144e0.m407l1(iM115h2, 1000000L, i12);
        } else {
            jM407l1 = -9223372036854775807L;
        }
        return new b(strM13993i, i11, i10, iM115h5, jM407l1, 0);
    }

    /* JADX INFO: renamed from: n */
    public static int m13998n(byte[] bArr) {
        C0115F c0115fM13988d = m13988d(bArr);
        c0115fM13988d.m125r(42);
        return c0115fM13988d.m115h(c0115fM13988d.m114g() ? 12 : 8) + 1;
    }

    /* JADX INFO: renamed from: o */
    public static b m13999o(byte[] bArr, AtomicInteger atomicInteger) throws C7849G {
        int iM115h;
        long jM407l1;
        AtomicInteger atomicInteger2;
        int i8;
        int i9;
        C0115F c0115fM13988d = m13988d(bArr);
        int i10 = c0115fM13988d.m115h(32) == 1078008818 ? 1 : 0;
        int iM14001q = m14001q(c0115fM13988d, f12695e, true) + 1;
        if (i10 == 0) {
            iM115h = -2147483647;
            jM407l1 = -9223372036854775807L;
        } else {
            if (!c0115fM13988d.m114g()) {
                throw C7849G.m36774e("Only supports full channel mask-based audio presentation");
            }
            m13985a(bArr, iM14001q);
            int iM115h2 = c0115fM13988d.m115h(2);
            if (iM115h2 == 0) {
                i8 = 512;
            } else if (iM115h2 == 1) {
                i8 = 480;
            } else {
                if (iM115h2 != 2) {
                    throw C7849G.m36770a("Unsupported base duration index in DTS UHD header: " + iM115h2, null);
                }
                i8 = 384;
            }
            int iM115h3 = i8 * (c0115fM13988d.m115h(3) + 1);
            int iM115h4 = c0115fM13988d.m115h(2);
            if (iM115h4 == 0) {
                i9 = 32000;
            } else if (iM115h4 == 1) {
                i9 = 44100;
            } else {
                if (iM115h4 != 2) {
                    throw C7849G.m36770a("Unsupported clock rate index in DTS UHD header: " + iM115h4, null);
                }
                i9 = 48000;
            }
            if (c0115fM13988d.m114g()) {
                c0115fM13988d.m125r(36);
            }
            iM115h = (1 << c0115fM13988d.m115h(2)) * i9;
            jM407l1 = AbstractC0144e0.m407l1(iM115h3, 1000000L, i9);
        }
        int i11 = iM115h;
        long j8 = jM407l1;
        int iM14001q2 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            iM14001q2 += m14001q(c0115fM13988d, f12696f, true);
        }
        if (i10 != 0) {
            atomicInteger2 = atomicInteger;
            atomicInteger2.set(m14001q(c0115fM13988d, f12697g, true));
        } else {
            atomicInteger2 = atomicInteger;
        }
        return new b("audio/vnd.dts.uhd;profile=p2", 2, i11, iM14001q + iM14001q2 + (atomicInteger2.get() != 0 ? m14001q(c0115fM13988d, f12698h, true) : 0), j8, 0);
    }

    /* JADX INFO: renamed from: p */
    public static int m14000p(byte[] bArr) {
        C0115F c0115fM13988d = m13988d(bArr);
        c0115fM13988d.m125r(32);
        return m14001q(c0115fM13988d, f12699i, true) + 1;
    }

    /* JADX INFO: renamed from: q */
    private static int m14001q(C0115F c0115f, int[] iArr, boolean z8) {
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < 3 && c0115f.m114g(); i10++) {
            i9++;
        }
        if (z8) {
            int i11 = 0;
            while (i8 < i9) {
                i11 += 1 << iArr[i8];
                i8++;
            }
            i8 = i11;
        }
        return i8 + c0115f.m115h(iArr[i9]);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX INFO: renamed from: r */
    public static C7889x m14002r(InterfaceC3033t interfaceC3033t, int i8, C7889x c7889x) {
        int iM13998n;
        String str;
        C0118I c0118i = new C0118I(i8);
        if (interfaceC3033t.mo13829e(c0118i.m175g(), 0, i8, true)) {
            interfaceC3033t.mo13833j();
            int iM185s = c0118i.m185s();
            if (m13987c(iM185s) != 1) {
                if (m13987c(iM185s) == 2 && c0118i.m167b() >= 7) {
                    int iM177h = c0118i.m177h();
                    byte[] bArr = new byte[7];
                    c0118i.m189x(bArr, 0, 7);
                    c0118i.m179i0(iM177h);
                    iM13998n = m13998n(bArr);
                    if (iM13998n > 0 && c0118i.m167b() >= iM13998n) {
                        byte[] bArr2 = new byte[iM13998n];
                        c0118i.m189x(bArr2, 0, iM13998n);
                        str = m13997m(bArr2).f12700a;
                        if (str == null) {
                            str = "audio/vnd.dts.hd";
                        }
                        if (Objects.equals(c7889x.f34893q, str)) {
                            return c7889x;
                        }
                        return c7889x.m37038b().m37095G0(str).m37104U();
                    }
                }
            } else if (c0118i.m167b() >= 10) {
                byte[] bArr3 = new byte[10];
                c0118i.m189x(bArr3, 0, 10);
                int iM13986b = m13986b(bArr3);
                if (iM13986b > 0 && c0118i.m182l() >= iM13986b + 4) {
                    c0118i.m179i0(iM13986b);
                    iM185s = c0118i.m185s();
                    if (m13987c(iM185s) == 2) {
                        int iM177h2 = c0118i.m177h();
                        byte[] bArr4 = new byte[7];
                        c0118i.m189x(bArr4, 0, 7);
                        c0118i.m179i0(iM177h2);
                        iM13998n = m13998n(bArr4);
                        if (iM13998n > 0) {
                            byte[] bArr5 = new byte[iM13998n];
                            c0118i.m189x(bArr5, 0, iM13998n);
                            str = m13997m(bArr5).f12700a;
                            if (str == null) {
                                str = "audio/vnd.dts.hd";
                            }
                            if (Objects.equals(c7889x.f34893q, str)) {
                                return c7889x;
                            }
                            return c7889x.m37038b().m37095G0(str).m37104U();
                        }
                    }
                }
            }
        }
        return c7889x;
    }
}
