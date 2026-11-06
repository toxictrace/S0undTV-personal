package p019C0;

import java.util.Arrays;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p463y0.C7849G;

/* JADX INFO: renamed from: C0.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0241n {

    /* JADX INFO: renamed from: C0.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f885a;

        /* JADX INFO: renamed from: b */
        public final String[] f886b;

        /* JADX INFO: renamed from: c */
        public final int f887c;

        public a(String str, String[] strArr, int i8) {
            this.f885a = str;
            this.f886b = strArr;
            this.f887c = i8;
        }
    }

    /* JADX INFO: renamed from: C0.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final boolean f888a;

        /* JADX INFO: renamed from: b */
        public final int f889b;

        /* JADX INFO: renamed from: c */
        public final int f890c;

        /* JADX INFO: renamed from: d */
        public final int f891d;

        public b(boolean z8, int i8, int i9, int i10) {
            this.f888a = z8;
            this.f889b = i8;
            this.f890c = i9;
            this.f891d = i10;
        }
    }

    /* JADX INFO: renamed from: C0.n$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f892a;

        /* JADX INFO: renamed from: b */
        public final int f893b;

        /* JADX INFO: renamed from: c */
        public final int f894c;

        /* JADX INFO: renamed from: d */
        public final int f895d;

        /* JADX INFO: renamed from: e */
        public final int f896e;

        /* JADX INFO: renamed from: f */
        public final int f897f;

        /* JADX INFO: renamed from: g */
        public final int f898g;

        /* JADX INFO: renamed from: h */
        public final int f899h;

        /* JADX INFO: renamed from: i */
        public final boolean f900i;

        /* JADX INFO: renamed from: j */
        public final byte[] f901j;

        public c(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, boolean z8, byte[] bArr) {
            this.f892a = i8;
            this.f893b = i9;
            this.f894c = i10;
            this.f895d = i11;
            this.f896e = i12;
            this.f897f = i13;
            this.f898g = i14;
            this.f899h = i15;
            this.f900i = z8;
            this.f901j = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m962a(byte b9, c cVar, b[] bVarArr) {
        return bVarArr[m966e(b9, m964c(bVarArr.length - 1), 1)].f888a ? cVar.f899h : cVar.f898g;
    }

    /* JADX INFO: renamed from: b */
    public static int m963b(int i8, int i9, boolean z8) {
        if (z8) {
            return (i8 + i9) / 4;
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m964c(int i8) {
        int i9 = 0;
        while (i8 > 0) {
            i9++;
            i8 >>>= 1;
        }
        return i9;
    }

    /* JADX INFO: renamed from: d */
    private static long m965d(long j8, long j9) {
        return (long) Math.floor(Math.pow(j8, 1.0d / j9));
    }

    /* JADX INFO: renamed from: e */
    static int m966e(byte b9, int i8, int i9) {
        return (b9 >> i9) & (255 >>> (8 - i8));
    }

    /* JADX INFO: renamed from: f */
    private static void m967f(C0240m c0240m) throws C7849G {
        int iM960d = c0240m.m960d(6) + 1;
        for (int i8 = 0; i8 < iM960d; i8++) {
            int iM960d2 = c0240m.m960d(16);
            if (iM960d2 == 0) {
                c0240m.m961e(8);
                c0240m.m961e(16);
                c0240m.m961e(16);
                c0240m.m961e(6);
                c0240m.m961e(8);
                int iM960d3 = c0240m.m960d(4) + 1;
                for (int i9 = 0; i9 < iM960d3; i9++) {
                    c0240m.m961e(8);
                }
            } else {
                if (iM960d2 != 1) {
                    throw C7849G.m36770a("floor type greater than 1 not decodable: " + iM960d2, null);
                }
                int iM960d4 = c0240m.m960d(5);
                int[] iArr = new int[iM960d4];
                int i10 = -1;
                for (int i11 = 0; i11 < iM960d4; i11++) {
                    int iM960d5 = c0240m.m960d(4);
                    iArr[i11] = iM960d5;
                    if (iM960d5 > i10) {
                        i10 = iM960d5;
                    }
                }
                int i12 = i10 + 1;
                int[] iArr2 = new int[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    iArr2[i13] = c0240m.m960d(3) + 1;
                    int iM960d6 = c0240m.m960d(2);
                    if (iM960d6 > 0) {
                        c0240m.m961e(8);
                    }
                    for (int i14 = 0; i14 < (1 << iM960d6); i14++) {
                        c0240m.m961e(8);
                    }
                }
                c0240m.m961e(2);
                int iM960d7 = c0240m.m960d(4);
                int i15 = 0;
                int i16 = 0;
                for (int i17 = 0; i17 < iM960d4; i17++) {
                    i15 += iArr2[iArr[i17]];
                    while (i16 < i15) {
                        c0240m.m961e(iM960d7);
                        i16++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m968g(int i8, C0240m c0240m) throws C7849G {
        int iM960d = c0240m.m960d(6) + 1;
        for (int i9 = 0; i9 < iM960d; i9++) {
            int iM960d2 = c0240m.m960d(16);
            if (iM960d2 != 0) {
                AbstractC0172u.m608c("VorbisUtil", "mapping type other than 0 not supported: " + iM960d2);
            } else {
                int iM960d3 = c0240m.m959c() ? c0240m.m960d(4) + 1 : 1;
                if (c0240m.m959c()) {
                    int iM960d4 = c0240m.m960d(8) + 1;
                    for (int i10 = 0; i10 < iM960d4; i10++) {
                        int i11 = i8 - 1;
                        c0240m.m961e(m964c(i11));
                        c0240m.m961e(m964c(i11));
                    }
                }
                if (c0240m.m960d(2) != 0) {
                    throw C7849G.m36770a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iM960d3 > 1) {
                    for (int i12 = 0; i12 < i8; i12++) {
                        c0240m.m961e(4);
                    }
                }
                for (int i13 = 0; i13 < iM960d3; i13++) {
                    c0240m.m961e(8);
                    c0240m.m961e(8);
                    c0240m.m961e(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private static b[] m969h(C0240m c0240m) {
        int iM960d = c0240m.m960d(6) + 1;
        b[] bVarArr = new b[iM960d];
        for (int i8 = 0; i8 < iM960d; i8++) {
            bVarArr[i8] = new b(c0240m.m959c(), c0240m.m960d(16), c0240m.m960d(16), c0240m.m960d(8));
        }
        return bVarArr;
    }

    /* JADX INFO: renamed from: i */
    private static void m970i(C0240m c0240m) throws C7849G {
        int iM960d = c0240m.m960d(6) + 1;
        for (int i8 = 0; i8 < iM960d; i8++) {
            if (c0240m.m960d(16) > 2) {
                throw C7849G.m36770a("residueType greater than 2 is not decodable", null);
            }
            c0240m.m961e(24);
            c0240m.m961e(24);
            c0240m.m961e(24);
            int iM960d2 = c0240m.m960d(6) + 1;
            c0240m.m961e(8);
            int[] iArr = new int[iM960d2];
            for (int i9 = 0; i9 < iM960d2; i9++) {
                iArr[i9] = ((c0240m.m959c() ? c0240m.m960d(5) : 0) * 8) + c0240m.m960d(3);
            }
            for (int i10 = 0; i10 < iM960d2; i10++) {
                for (int i11 = 0; i11 < 8; i11++) {
                    if ((iArr[i10] & (1 << i11)) != 0) {
                        c0240m.m961e(8);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static a m971j(C0118I c0118i) {
        return m972k(c0118i, true, true);
    }

    /* JADX INFO: renamed from: k */
    public static a m972k(C0118I c0118i, boolean z8, boolean z9) throws C7849G {
        if (z8) {
            m976o(3, c0118i, false);
        }
        String strM156Q = c0118i.m156Q((int) c0118i.m149J());
        int length = strM156Q.length();
        long jM149J = c0118i.m149J();
        String[] strArr = new String[(int) jM149J];
        int length2 = length + 15;
        for (int i8 = 0; i8 < jM149J; i8++) {
            String strM156Q2 = c0118i.m156Q((int) c0118i.m149J());
            strArr[i8] = strM156Q2;
            length2 = length2 + 4 + strM156Q2.length();
        }
        if (z9 && (c0118i.m159T() & 1) == 0) {
            throw C7849G.m36770a("framing bit expected to be set", null);
        }
        return new a(strM156Q, strArr, length2 + 1);
    }

    /* JADX INFO: renamed from: l */
    public static c m973l(C0118I c0118i) throws C7849G {
        m976o(1, c0118i, false);
        int iM150K = c0118i.m150K();
        int iM159T = c0118i.m159T();
        int iM150K2 = c0118i.m150K();
        int iM146G = c0118i.m146G();
        if (iM146G <= 0) {
            iM146G = -1;
        }
        int iM146G2 = c0118i.m146G();
        if (iM146G2 <= 0) {
            iM146G2 = -1;
        }
        int iM146G3 = c0118i.m146G();
        if (iM146G3 <= 0) {
            iM146G3 = -1;
        }
        int iM159T2 = c0118i.m159T();
        return new c(iM150K, iM159T, iM150K2, iM146G, iM146G2, iM146G3, (int) Math.pow(2.0d, iM159T2 & 15), (int) Math.pow(2.0d, (iM159T2 & 240) >> 4), (c0118i.m159T() & 1) > 0, Arrays.copyOf(c0118i.m175g(), c0118i.m182l()));
    }

    /* JADX INFO: renamed from: m */
    public static b[] m974m(C0118I c0118i, int i8) throws C7849G {
        m976o(5, c0118i, false);
        int iM159T = c0118i.m159T() + 1;
        C0240m c0240m = new C0240m(c0118i.m175g());
        c0240m.m961e(c0118i.m177h() * 8);
        for (int i9 = 0; i9 < iM159T; i9++) {
            m975n(c0240m);
        }
        int iM960d = c0240m.m960d(6) + 1;
        for (int i10 = 0; i10 < iM960d; i10++) {
            if (c0240m.m960d(16) != 0) {
                throw C7849G.m36770a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        m967f(c0240m);
        m970i(c0240m);
        m968g(i8, c0240m);
        b[] bVarArrM969h = m969h(c0240m);
        if (c0240m.m959c()) {
            return bVarArrM969h;
        }
        throw C7849G.m36770a("framing bit after modes not set as expected", null);
    }

    /* JADX INFO: renamed from: n */
    private static void m975n(C0240m c0240m) throws C7849G {
        long jM965d;
        if (c0240m.m960d(24) != 5653314) {
            throw C7849G.m36770a("expected code book to start with [0x56, 0x43, 0x42] at " + c0240m.m958b(), null);
        }
        int iM960d = c0240m.m960d(16);
        int iM960d2 = c0240m.m960d(24);
        int iM960d3 = 0;
        if (c0240m.m959c()) {
            c0240m.m961e(5);
            while (iM960d3 < iM960d2) {
                iM960d3 += c0240m.m960d(m964c(iM960d2 - iM960d3));
            }
        } else {
            boolean zM959c = c0240m.m959c();
            while (iM960d3 < iM960d2) {
                if (!zM959c) {
                    c0240m.m961e(5);
                } else if (c0240m.m959c()) {
                    c0240m.m961e(5);
                }
                iM960d3++;
            }
        }
        int iM960d4 = c0240m.m960d(4);
        if (iM960d4 > 2) {
            throw C7849G.m36770a("lookup type greater than 2 not decodable: " + iM960d4, null);
        }
        if (iM960d4 == 1 || iM960d4 == 2) {
            c0240m.m961e(32);
            c0240m.m961e(32);
            int iM960d5 = c0240m.m960d(4) + 1;
            c0240m.m961e(1);
            if (iM960d4 == 1) {
                jM965d = iM960d != 0 ? m965d(iM960d2, iM960d) : 0L;
            } else {
                jM965d = ((long) iM960d) * ((long) iM960d2);
            }
            c0240m.m961e((int) (jM965d * ((long) iM960d5)));
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m976o(int i8, C0118I c0118i, boolean z8) throws C7849G {
        if (c0118i.m167b() < 7) {
            if (z8) {
                return false;
            }
            throw C7849G.m36770a("too short header: " + c0118i.m167b(), null);
        }
        if (c0118i.m159T() != i8) {
            if (z8) {
                return false;
            }
            throw C7849G.m36770a("expected header type " + Integer.toHexString(i8), null);
        }
        if (c0118i.m159T() == 118 && c0118i.m159T() == 111 && c0118i.m159T() == 114 && c0118i.m159T() == 98 && c0118i.m159T() == 105 && c0118i.m159T() == 115) {
            return true;
        }
        if (z8) {
            return false;
        }
        throw C7849G.m36770a("expected characters 'vorbis'", null);
    }
}
