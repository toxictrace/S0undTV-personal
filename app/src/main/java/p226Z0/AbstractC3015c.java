package p226Z0;

import java.nio.ByteBuffer;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0115F;
import p010B0.C0118I;
import p463y0.C7849G;
import p463y0.C7884s;
import p463y0.C7889x;

/* JADX INFO: renamed from: Z0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3015c {

    /* JADX INFO: renamed from: a */
    private static final int[] f12585a = {2002, 2000, 1920, 1601, 1600, 1001, DateTimeConstants.MILLIS_PER_SECOND, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX INFO: renamed from: Z0.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public boolean f12586a;

        /* JADX INFO: renamed from: b */
        public int f12587b;

        /* JADX INFO: renamed from: c */
        public int f12588c;

        /* JADX INFO: renamed from: d */
        public boolean f12589d;

        /* JADX INFO: renamed from: e */
        public int f12590e;

        /* JADX INFO: renamed from: f */
        public int f12591f;

        /* JADX INFO: renamed from: g */
        public int f12592g;

        private b() {
            this.f12586a = true;
            this.f12587b = -1;
            this.f12588c = -1;
            this.f12589d = true;
            this.f12590e = 2;
            this.f12591f = 1;
            this.f12592g = 0;
        }
    }

    /* JADX INFO: renamed from: Z0.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f12593a;

        /* JADX INFO: renamed from: b */
        public final int f12594b;

        /* JADX INFO: renamed from: c */
        public final int f12595c;

        /* JADX INFO: renamed from: d */
        public final int f12596d;

        /* JADX INFO: renamed from: e */
        public final int f12597e;

        private c(int i8, int i9, int i10, int i11, int i12) {
            this.f12593a = i8;
            this.f12595c = i9;
            this.f12594b = i10;
            this.f12596d = i11;
            this.f12597e = i12;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m13895a(int i8, int i9, int i10) {
        return AbstractC0144e0.m332G("ac-4.%02d.%02d.%02d", Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    public static void m13896b(int i8, C0118I c0118i) {
        c0118i.m173e0(7);
        byte[] bArrM175g = c0118i.m175g();
        bArrM175g[0] = -84;
        bArrM175g[1] = 64;
        bArrM175g[2] = -1;
        bArrM175g[3] = -1;
        bArrM175g[4] = (byte) ((i8 >> 16) & 255);
        bArrM175g[5] = (byte) ((i8 >> 8) & 255);
        bArrM175g[6] = (byte) (i8 & 255);
    }

    /* JADX INFO: renamed from: c */
    private static int m13897c(int i8, boolean z8, int i9) {
        int iM13898d = m13898d(i8);
        if (i8 != 11 && i8 != 12 && i8 != 13 && i8 != 14) {
            return iM13898d;
        }
        if (!z8) {
            iM13898d -= 2;
        }
        if (i9 != 0) {
            return i9 != 1 ? iM13898d : iM13898d - 2;
        }
        return iM13898d - 4;
    }

    /* JADX INFO: renamed from: d */
    private static int m13898d(int i8) {
        switch (i8) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 5;
            case 4:
                return 6;
            case 5:
            case 7:
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return 7;
            case 6:
            case 8:
            case DateTimeConstants.OCTOBER /* 10 */:
                return 8;
            case DateTimeConstants.NOVEMBER /* 11 */:
                return 11;
            case DateTimeConstants.DECEMBER /* 12 */:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 24;
            default:
                return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x011e  */
    /* JADX WARN: Code duplicated, block: B:73:0x013f  */
    /* JADX INFO: renamed from: e */
    public static C7889x m13899e(C0118I c0118i, String str, String str2, C7884s c7884s) throws C7849G {
        int i8;
        int i9;
        int iM13897c;
        boolean zM114g;
        int iM115h;
        int iM115h2;
        int iM115h3;
        int i10;
        boolean z8;
        boolean zM114g2;
        int i11;
        int iM115h4;
        C0115F c0115f = new C0115F();
        c0115f.m120m(c0118i);
        int iM109b = c0115f.m109b();
        int iM115h5 = c0115f.m115h(3);
        if (iM115h5 > 1) {
            throw C7849G.m36774e("Unsupported AC-4 DSI version: " + iM115h5);
        }
        int iM115h6 = c0115f.m115h(7);
        int i12 = c0115f.m114g() ? 48000 : 44100;
        c0115f.m125r(4);
        int iM115h7 = c0115f.m115h(9);
        if (iM115h6 > 1) {
            if (iM115h5 == 0) {
                throw C7849G.m36774e("Invalid AC-4 DSI version: " + iM115h5);
            }
            if (c0115f.m114g()) {
                c0115f.m125r(16);
                if (c0115f.m114g()) {
                    c0115f.m125r(128);
                }
            }
        }
        if (iM115h5 == 1) {
            if (!m13906l(c0115f)) {
                throw C7849G.m36774e("Invalid AC-4 DSI bitrate.");
            }
            c0115f.m110c();
        }
        b bVar = new b();
        int i13 = 0;
        while (true) {
            if (i13 < iM115h7) {
                if (iM115h5 == 0) {
                    zM114g = c0115f.m114g();
                    iM115h = c0115f.m115h(5);
                    iM115h2 = c0115f.m115h(5);
                    iM115h3 = 0;
                    i10 = 0;
                    z8 = false;
                } else {
                    int iM115h8 = c0115f.m115h(8);
                    iM115h3 = c0115f.m115h(8);
                    if (iM115h3 == 255) {
                        iM115h3 += c0115f.m115h(16);
                    }
                    if (iM115h8 > 2) {
                        c0115f.m125r(iM115h3 * 8);
                        i13++;
                    } else {
                        int iM109b2 = (iM109b - c0115f.m109b()) / 8;
                        int iM115h9 = c0115f.m115h(5);
                        iM115h2 = iM115h8;
                        iM115h = iM115h9;
                        z8 = iM115h9 == 31;
                        i10 = iM109b2;
                        zM114g = false;
                    }
                }
                bVar.f12591f = iM115h2;
                if (zM114g || z8 || iM115h != 6) {
                    bVar.f12592g = c0115f.m115h(3);
                    if (c0115f.m114g()) {
                        c0115f.m125r(5);
                    }
                    c0115f.m125r(2);
                    int i14 = 1;
                    if (iM115h5 == 1 && (iM115h2 == 1 || iM115h2 == 2)) {
                        c0115f.m125r(2);
                    }
                    c0115f.m125r(5);
                    c0115f.m125r(10);
                    if (iM115h5 == 1) {
                        if (iM115h2 > 0) {
                            bVar.f12586a = c0115f.m114g();
                        }
                        if (bVar.f12586a) {
                            if (iM115h2 != 1) {
                                i11 = 2;
                                if (iM115h2 == 2) {
                                    iM115h4 = c0115f.m115h(5);
                                    if (iM115h4 >= 0 && iM115h4 <= 15) {
                                        bVar.f12587b = iM115h4;
                                    }
                                    if (iM115h4 >= 11 || iM115h4 > 14) {
                                        i11 = 2;
                                    } else {
                                        bVar.f12589d = c0115f.m114g();
                                        i11 = 2;
                                        bVar.f12590e = c0115f.m115h(2);
                                    }
                                }
                            } else {
                                iM115h4 = c0115f.m115h(5);
                                if (iM115h4 >= 0) {
                                    bVar.f12587b = iM115h4;
                                }
                                if (iM115h4 >= 11) {
                                    i11 = 2;
                                } else {
                                    i11 = 2;
                                }
                            }
                            c0115f.m125r(24);
                            i14 = 1;
                        } else {
                            i11 = 2;
                        }
                        if (iM115h2 == i14 || iM115h2 == i11) {
                            if (c0115f.m114g() && c0115f.m114g()) {
                                c0115f.m125r(i11);
                            }
                            if (c0115f.m114g()) {
                                c0115f.m124q();
                                int i15 = 8;
                                int iM115h10 = c0115f.m115h(8);
                                int i16 = 0;
                                while (i16 < iM115h10) {
                                    c0115f.m125r(i15);
                                    i16++;
                                    i15 = 8;
                                }
                            }
                        }
                    }
                    if (!zM114g && !z8) {
                        c0115f.m124q();
                        if (iM115h == 0 || iM115h == 1 || iM115h == 2) {
                            if (iM115h2 == 0) {
                                for (int i17 = 0; i17 < 2; i17++) {
                                    m13903i(c0115f, bVar);
                                }
                            } else {
                                for (int i18 = 0; i18 < 2; i18++) {
                                    m13904j(c0115f, bVar);
                                }
                            }
                        } else if (iM115h == 3 || iM115h == 4) {
                            if (iM115h2 == 0) {
                                for (int i19 = 0; i19 < 3; i19++) {
                                    m13903i(c0115f, bVar);
                                }
                            } else {
                                for (int i20 = 0; i20 < 3; i20++) {
                                    m13904j(c0115f, bVar);
                                }
                            }
                        } else if (iM115h != 5) {
                            int iM115h11 = c0115f.m115h(7);
                            for (int i21 = 0; i21 < iM115h11; i21++) {
                                c0115f.m125r(8);
                            }
                        } else if (iM115h2 == 0) {
                            m13903i(c0115f, bVar);
                        } else {
                            int iM115h12 = c0115f.m115h(3);
                            for (int i22 = 0; i22 < iM115h12 + 2; i22++) {
                                m13904j(c0115f, bVar);
                            }
                        }
                    } else if (iM115h2 == 0) {
                        m13903i(c0115f, bVar);
                    } else {
                        m13904j(c0115f, bVar);
                    }
                    c0115f.m124q();
                    zM114g2 = c0115f.m114g();
                } else {
                    zM114g2 = true;
                }
                if (zM114g2) {
                    int iM115h13 = c0115f.m115h(7);
                    for (int i23 = 0; i23 < iM115h13; i23++) {
                        c0115f.m125r(15);
                    }
                }
                if (iM115h2 > 0) {
                    if (c0115f.m114g() && !m13906l(c0115f)) {
                        throw C7849G.m36774e("Can't parse bitrate DSI.");
                    }
                    if (c0115f.m114g()) {
                        c0115f.m110c();
                        c0115f.m126s(c0115f.m115h(16));
                        int iM115h14 = c0115f.m115h(5);
                        for (int i24 = 0; i24 < iM115h14; i24++) {
                            c0115f.m125r(3);
                            c0115f.m125r(8);
                        }
                    }
                }
                i8 = 8;
                c0115f.m110c();
                if (iM115h5 == 1) {
                    int iM109b3 = ((iM109b - c0115f.m109b()) / 8) - i10;
                    if (iM115h3 < iM109b3) {
                        throw C7849G.m36774e("pres_bytes is smaller than presentation bytes read.");
                    }
                    c0115f.m126s(iM115h3 - iM109b3);
                }
                if (bVar.f12586a && bVar.f12587b == -1) {
                    throw C7849G.m36774e("Can't determine channel mode of presentation " + i13);
                }
            } else {
                i8 = 8;
            }
            if (bVar.f12586a) {
                iM13897c = m13897c(bVar.f12587b, bVar.f12589d, bVar.f12590e);
            } else {
                int i25 = bVar.f12588c;
                if (i25 > 0) {
                    int i26 = i25 + 1;
                    if (bVar.f12592g == 4 && i26 == 17) {
                        i26 = 21;
                    }
                    iM13897c = i26;
                } else {
                    int i27 = bVar.f12592g;
                    if (i27 == 0) {
                        i9 = 2;
                    } else if (i27 != 1) {
                        i9 = 2;
                        if (i27 == 2) {
                            iM13897c = i8;
                        } else if (i27 == 3) {
                            iM13897c = 10;
                        } else if (i27 != 4) {
                            AbstractC0172u.m613h("Ac4Util", "AC-4 level " + bVar.f12592g + " has not been defined.");
                        } else {
                            iM13897c = 12;
                        }
                    } else {
                        iM13897c = 6;
                    }
                    iM13897c = i9;
                }
            }
            if (iM13897c > 0) {
                return new C7889x.b().m37125p0(str).m37095G0("audio/ac4").m37108Y(iM13897c).m37096H0(i12).m37118i0(c7884s).m37129t0(str2).m37110a0(m13895a(iM115h6, bVar.f12591f, bVar.f12592g)).m37104U();
            }
            throw C7849G.m36774e("Cannot determine channel count of presentation.");
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m13900f(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return m13901g(new C0115F(bArr)).f12597e;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX INFO: renamed from: g */
    public static c m13901g(C0115F c0115f) {
        int i8;
        int i9;
        int i10;
        int iM115h = c0115f.m115h(16);
        int iM115h2 = c0115f.m115h(16);
        if (iM115h2 == 65535) {
            iM115h2 = c0115f.m115h(24);
            i8 = 7;
        } else {
            i8 = 4;
        }
        int i11 = iM115h2 + i8;
        if (iM115h == 44097) {
            i11 += 2;
        }
        int i12 = i11;
        int iM115h3 = c0115f.m115h(2);
        if (iM115h3 == 3) {
            iM115h3 += m13905k(c0115f, 2);
        }
        int i13 = iM115h3;
        int iM115h4 = c0115f.m115h(10);
        if (c0115f.m114g() && c0115f.m115h(3) > 0) {
            c0115f.m125r(2);
        }
        int i14 = 48000;
        if (!c0115f.m114g()) {
            i14 = 44100;
        }
        int iM115h5 = c0115f.m115h(4);
        if (i14 != 44100 || iM115h5 != 13) {
            if (i14 == 48000) {
                int[] iArr = f12585a;
                if (iM115h5 < iArr.length) {
                    int i15 = iArr[iM115h5];
                    int i16 = iM115h4 % 5;
                    if (i16 == 1) {
                        if (iM115h5 != 3 || iM115h5 == 8) {
                            i9 = i15 + 1;
                        } else {
                            i10 = i15;
                        }
                    } else if (i16 != 2) {
                        if (i16 == 3) {
                            if (iM115h5 != 3) {
                            }
                            i9 = i15 + 1;
                        } else if (i16 == 4 && (iM115h5 == 3 || iM115h5 == 8 || iM115h5 == 11)) {
                            i9 = i15 + 1;
                        } else {
                            i10 = i15;
                        }
                    } else if (iM115h5 == 8 || iM115h5 == 11) {
                        i9 = i15 + 1;
                    } else {
                        i10 = i15;
                    }
                } else {
                    i9 = 0;
                }
            } else {
                i9 = 0;
            }
            return new c(i13, 2, i14, i12, i10);
        }
        i9 = f12585a[iM115h5];
        i10 = i9;
        return new c(i13, 2, i14, i12, i10);
    }

    /* JADX INFO: renamed from: h */
    public static int m13902h(byte[] bArr, int i8) {
        int i9 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i10 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i10 == 65535) {
            i10 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i9 = 4;
        }
        if (i8 == 44097) {
            i9 += 2;
        }
        return i10 + i9;
    }

    /* JADX INFO: renamed from: i */
    private static void m13903i(C0115F c0115f, b bVar) throws C7849G {
        int iM115h = c0115f.m115h(5);
        c0115f.m125r(2);
        if (c0115f.m114g()) {
            c0115f.m125r(5);
        }
        if (iM115h >= 7 && iM115h <= 10) {
            c0115f.m124q();
        }
        if (c0115f.m114g()) {
            int iM115h2 = c0115f.m115h(3);
            if (bVar.f12587b == -1 && iM115h >= 0 && iM115h <= 15 && (iM115h2 == 0 || iM115h2 == 1)) {
                bVar.f12587b = iM115h;
            }
            if (c0115f.m114g()) {
                m13907m(c0115f);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private static void m13904j(C0115F c0115f, b bVar) throws C7849G {
        c0115f.m125r(2);
        boolean zM114g = c0115f.m114g();
        int iM115h = c0115f.m115h(8);
        for (int i8 = 0; i8 < iM115h; i8++) {
            c0115f.m125r(2);
            if (c0115f.m114g()) {
                c0115f.m125r(5);
            }
            if (zM114g) {
                c0115f.m125r(24);
            } else {
                if (c0115f.m114g()) {
                    if (!c0115f.m114g()) {
                        c0115f.m125r(4);
                    }
                    bVar.f12588c = c0115f.m115h(6) + 1;
                }
                c0115f.m125r(4);
            }
        }
        if (c0115f.m114g()) {
            c0115f.m125r(3);
            if (c0115f.m114g()) {
                m13907m(c0115f);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static int m13905k(C0115F c0115f, int i8) {
        int i9 = 0;
        while (true) {
            int iM115h = i9 + c0115f.m115h(i8);
            if (!c0115f.m114g()) {
                return iM115h;
            }
            i9 = (iM115h + 1) << i8;
        }
    }

    /* JADX INFO: renamed from: l */
    private static boolean m13906l(C0115F c0115f) {
        if (c0115f.m109b() < 66) {
            return false;
        }
        c0115f.m125r(66);
        return true;
    }

    /* JADX INFO: renamed from: m */
    private static void m13907m(C0115F c0115f) throws C7849G {
        int iM115h = c0115f.m115h(6);
        if (iM115h < 2 || iM115h > 42) {
            throw C7849G.m36774e(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iM115h)));
        }
        c0115f.m125r(iM115h * 8);
    }
}
