package p226Z0;

import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p463y0.C7849G;

/* JADX INFO: renamed from: Z0.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3039z {

    /* JADX INFO: renamed from: Z0.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f12708a;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m14016a(C0118I c0118i, C2988C c2988c, int i8, long j8) {
        int iM14026k = m14026k(c0118i, i8);
        long j9 = c2988c.f12483j;
        return iM14026k != -1 && (((j9 > 0L ? 1 : (j9 == 0L ? 0 : -1)) == 0 || ((j8 + ((long) iM14026k)) > j9 ? 1 : ((j8 + ((long) iM14026k)) == j9 ? 0 : -1)) >= 0) || iM14026k >= c2988c.f12474a) && iM14026k <= c2988c.f12475b;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m14017b(C0118I c0118i, int i8) {
        return c0118i.m159T() == AbstractC0144e0.m444y(c0118i.m175g(), i8, c0118i.m177h() - 1, 0);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m14018c(C0118I c0118i, C2988C c2988c, boolean z8, a aVar) {
        try {
            long jM170c0 = c0118i.m170c0();
            if (!z8) {
                jM170c0 *= (long) c2988c.f12475b;
            }
            long j8 = c2988c.f12483j;
            if (j8 != 0 && jM170c0 > j8) {
                return false;
            }
            aVar.f12708a = jM170c0;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m14019d(C0118I c0118i, C2988C c2988c, int i8, a aVar) {
        int iM177h = c0118i.m177h();
        long jM161V = c0118i.m161V();
        long j8 = jM161V >>> 16;
        if (j8 != i8) {
            return false;
        }
        return m14022g((int) ((jM161V >> 4) & 15), c2988c) && m14021f((int) ((jM161V >> 1) & 7), c2988c) && !(((jM161V & 1) > 1L ? 1 : ((jM161V & 1) == 1L ? 0 : -1)) == 0) && m14018c(c0118i, c2988c, ((j8 & 1) > 1L ? 1 : ((j8 & 1) == 1L ? 0 : -1)) == 0, aVar) && m14016a(c0118i, c2988c, (int) ((jM161V >> 12) & 15), aVar.f12708a) && m14020e(c0118i, c2988c, (int) ((jM161V >> 8) & 15)) && m14017b(c0118i, iM177h) && m14023h(c0118i);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m14020e(C0118I c0118i, C2988C c2988c, int i8) {
        int i9 = c2988c.f12478e;
        if (i8 == 0) {
            return true;
        }
        if (i8 <= 11) {
            return i8 == c2988c.f12479f;
        }
        if (i8 == 12) {
            return c0118i.m159T() * DateTimeConstants.MILLIS_PER_SECOND == i9;
        }
        if (i8 <= 14) {
            int iM168b0 = c0118i.m168b0();
            if (i8 == 14) {
                iM168b0 *= 10;
            }
            if (iM168b0 == i9) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m14021f(int i8, C2988C c2988c) {
        return i8 == 0 || i8 == c2988c.f12482i;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m14022g(int i8, C2988C c2988c) {
        if (i8 <= 7) {
            return i8 == c2988c.f12480g - 1;
        }
        return i8 <= 10 && c2988c.f12480g == 2;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m14023h(C0118I c0118i) {
        if (c0118i.m167b() == 0) {
            return true;
        }
        int iM186t = c0118i.m186t();
        if ((iM186t & 128) != 0) {
            return false;
        }
        int i8 = (iM186t & 126) >> 1;
        if ((i8 < 2 || i8 > 7) && (i8 < 13 || i8 > 31)) {
            return true;
        }
        AbstractC0172u.m611f("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i8);
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m14024i(InterfaceC3033t interfaceC3033t, C2988C c2988c, int i8, a aVar) {
        long jMo13830f = interfaceC3033t.mo13830f();
        C0118I c0118i = new C0118I(17);
        interfaceC3033t.mo13836p(c0118i.m175g(), 0, 2);
        if (c0118i.m183o() != i8) {
            interfaceC3033t.mo13833j();
            interfaceC3033t.mo13831g((int) (jMo13830f - interfaceC3033t.getPosition()));
            return false;
        }
        c0118i.m178h0(AbstractC3035v.m14008d(interfaceC3033t, c0118i.m175g(), 2, 15) + 2);
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13831g((int) (jMo13830f - interfaceC3033t.getPosition()));
        return m14019d(c0118i, c2988c, i8, aVar);
    }

    /* JADX INFO: renamed from: j */
    public static long m14025j(InterfaceC3033t interfaceC3033t, C2988C c2988c) throws C7849G {
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13831g(1);
        byte[] bArr = new byte[1];
        interfaceC3033t.mo13836p(bArr, 0, 1);
        boolean z8 = (bArr[0] & 1) == 1;
        interfaceC3033t.mo13831g(2);
        int i8 = z8 ? 7 : 6;
        C0118I c0118i = new C0118I(i8);
        c0118i.m178h0(AbstractC3035v.m14008d(interfaceC3033t, c0118i.m175g(), 0, i8));
        interfaceC3033t.mo13833j();
        a aVar = new a();
        if (m14018c(c0118i, c2988c, z8, aVar)) {
            return aVar.f12708a;
        }
        throw C7849G.m36770a(null, null);
    }

    /* JADX INFO: renamed from: k */
    public static int m14026k(C0118I c0118i, int i8) {
        switch (i8) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i8 - 2);
            case 6:
                return c0118i.m159T() + 1;
            case 7:
                return c0118i.m168b0() + 1;
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
            case DateTimeConstants.OCTOBER /* 10 */:
            case DateTimeConstants.NOVEMBER /* 11 */:
            case DateTimeConstants.DECEMBER /* 12 */:
            case 13:
            case 14:
            case 15:
                return 256 << (i8 - 8);
            default:
                return -1;
        }
    }
}
