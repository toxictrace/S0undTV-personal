package p248b1;

import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p095K4.AbstractC1451w;
import p463y0.C7889x;

/* JADX INFO: renamed from: b1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4236g implements InterfaceC4230a {

    /* JADX INFO: renamed from: a */
    public final C7889x f19896a;

    public C4236g(C7889x c7889x) {
        this.f19896a = c7889x;
    }

    /* JADX INFO: renamed from: b */
    private static String m22247b(int i8) {
        switch (i8) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m22248c(int i8) {
        if (i8 == 1) {
            return "audio/raw";
        }
        if (i8 == 85) {
            return "audio/mpeg";
        }
        if (i8 == 255) {
            return "audio/mp4a-latm";
        }
        if (i8 == 8192) {
            return "audio/ac3";
        }
        if (i8 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    /* JADX INFO: renamed from: d */
    private static InterfaceC4230a m22249d(C0118I c0118i) {
        c0118i.m180j0(4);
        int iM146G = c0118i.m146G();
        int iM146G2 = c0118i.m146G();
        c0118i.m180j0(4);
        int iM146G3 = c0118i.m146G();
        String strM22247b = m22247b(iM146G3);
        if (strM22247b != null) {
            C7889x.b bVar = new C7889x.b();
            bVar.m37103O0(iM146G).m37123n0(iM146G2).m37095G0(strM22247b);
            return new C4236g(bVar.m37104U());
        }
        AbstractC0172u.m613h("StreamFormatChunk", "Ignoring track with unsupported compression " + iM146G3);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC4230a m22250e(int i8, C0118I c0118i) {
        if (i8 == 2) {
            return m22249d(c0118i);
        }
        if (i8 == 1) {
            return m22251f(c0118i);
        }
        AbstractC0172u.m613h("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + AbstractC0144e0.m448z0(i8));
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static InterfaceC4230a m22251f(C0118I c0118i) {
        int iM151L = c0118i.m151L();
        String strM22248c = m22248c(iM151L);
        if (strM22248c == null) {
            AbstractC0172u.m613h("StreamFormatChunk", "Ignoring track with unsupported format tag " + iM151L);
            return null;
        }
        int iM151L2 = c0118i.m151L();
        int iM146G = c0118i.m146G();
        c0118i.m180j0(6);
        int iM412n0 = AbstractC0144e0.m412n0(c0118i.m151L());
        int iM151L3 = c0118i.m167b() > 0 ? c0118i.m151L() : 0;
        C7889x.b bVar = new C7889x.b();
        bVar.m37095G0(strM22248c).m37108Y(iM151L2).m37096H0(iM146G);
        if (strM22248c.equals("audio/raw") && iM412n0 != 0) {
            bVar.m37135z0(iM412n0);
        }
        if (strM22248c.equals("audio/mp4a-latm") && iM151L3 > 0) {
            byte[] bArr = new byte[iM151L3];
            c0118i.m189x(bArr, 0, iM151L3);
            bVar.m37126q0(AbstractC1451w.m6716C(bArr));
        }
        return new C4236g(bVar.m37104U());
    }

    @Override // p248b1.InterfaceC4230a
    /* JADX INFO: renamed from: a */
    public int mo22213a() {
        return 1718776947;
    }
}
