package p226Z0;

import p010B0.AbstractC0172u;
import p010B0.C0115F;
import p463y0.C7849G;

/* JADX INFO: renamed from: Z0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3011a {

    /* JADX INFO: renamed from: a */
    private static final int[] f12555a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b */
    private static final int[] f12556b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: renamed from: Z0.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f12557a;

        /* JADX INFO: renamed from: b */
        public final int f12558b;

        /* JADX INFO: renamed from: c */
        public final String f12559c;

        private b(int i8, int i9, String str) {
            this.f12557a = i8;
            this.f12558b = i9;
            this.f12559c = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m13872a(int i8, int i9, int i10) {
        return new byte[]{(byte) (((i8 << 3) & 248) | ((i9 >> 1) & 7)), (byte) (((i9 << 7) & 128) | ((i10 << 3) & 120))};
    }

    /* JADX INFO: renamed from: b */
    private static int m13873b(C0115F c0115f) {
        int iM115h = c0115f.m115h(5);
        return iM115h == 31 ? c0115f.m115h(6) + 32 : iM115h;
    }

    /* JADX INFO: renamed from: c */
    private static int m13874c(C0115F c0115f) throws C7849G {
        int iM115h = c0115f.m115h(4);
        if (iM115h == 15) {
            if (c0115f.m109b() >= 24) {
                return c0115f.m115h(24);
            }
            throw C7849G.m36770a("AAC header insufficient data", null);
        }
        if (iM115h < 13) {
            return f12555a[iM115h];
        }
        throw C7849G.m36770a("AAC header wrong Sampling Frequency Index", null);
    }

    /* JADX INFO: renamed from: d */
    public static b m13875d(C0115F c0115f, boolean z8) throws C7849G {
        int iM13873b = m13873b(c0115f);
        int iM13874c = m13874c(c0115f);
        int iM115h = c0115f.m115h(4);
        String str = "mp4a.40." + iM13873b;
        if (iM13873b == 5 || iM13873b == 29) {
            iM13874c = m13874c(c0115f);
            iM13873b = m13873b(c0115f);
            if (iM13873b == 22) {
                iM115h = c0115f.m115h(4);
            }
        }
        if (z8) {
            if (iM13873b != 1 && iM13873b != 2 && iM13873b != 3 && iM13873b != 4 && iM13873b != 6 && iM13873b != 7 && iM13873b != 17) {
                switch (iM13873b) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw C7849G.m36774e("Unsupported audio object type: " + iM13873b);
                }
            }
            m13877f(c0115f, iM13873b, iM115h);
            switch (iM13873b) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM115h2 = c0115f.m115h(2);
                    if (iM115h2 == 2 || iM115h2 == 3) {
                        throw C7849G.m36774e("Unsupported epConfig: " + iM115h2);
                    }
                    break;
            }
        }
        int i8 = f12556b[iM115h];
        if (i8 != -1) {
            return new b(iM13874c, i8, str);
        }
        throw C7849G.m36770a(null, null);
    }

    /* JADX INFO: renamed from: e */
    public static b m13876e(byte[] bArr) {
        return m13875d(new C0115F(bArr), false);
    }

    /* JADX INFO: renamed from: f */
    private static void m13877f(C0115F c0115f, int i8, int i9) {
        if (c0115f.m114g()) {
            AbstractC0172u.m613h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (c0115f.m114g()) {
            c0115f.m125r(14);
        }
        boolean zM114g = c0115f.m114g();
        if (i9 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i8 == 6 || i8 == 20) {
            c0115f.m125r(3);
        }
        if (zM114g) {
            if (i8 == 22) {
                c0115f.m125r(16);
            }
            if (i8 == 17 || i8 == 19 || i8 == 20 || i8 == 23) {
                c0115f.m125r(3);
            }
            c0115f.m125r(1);
        }
    }
}
