package p038E1;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.zip.Inflater;
import p001A0.C0003a;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0115F;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p095K4.AbstractC1451w;
import p446w1.AbstractC7678s;
import p446w1.C7664e;
import p446w1.InterfaceC7670k;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: E1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0374a implements InterfaceC7679t {

    /* JADX INFO: renamed from: e */
    public static final C7664e f1453e = new C7664e(AbstractC1451w.m6715B(), -9223372036854775807L, -9223372036854775807L);

    /* JADX INFO: renamed from: a */
    private final C0118I f1454a = new C0118I();

    /* JADX INFO: renamed from: b */
    private final C0118I f1455b = new C0118I();

    /* JADX INFO: renamed from: c */
    private final b f1456c;

    /* JADX INFO: renamed from: d */
    private Inflater f1457d;

    /* JADX INFO: renamed from: E1.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: d */
        private boolean f1461d;

        /* JADX INFO: renamed from: e */
        private boolean f1462e;

        /* JADX INFO: renamed from: f */
        private int[] f1463f;

        /* JADX INFO: renamed from: g */
        private int f1464g;

        /* JADX INFO: renamed from: h */
        private int f1465h;

        /* JADX INFO: renamed from: i */
        private Rect f1466i;

        /* JADX INFO: renamed from: b */
        private long f1459b = -9223372036854775807L;

        /* JADX INFO: renamed from: c */
        private long f1460c = -9223372036854775807L;

        /* JADX INFO: renamed from: a */
        private final int[] f1458a = new int[4];

        /* JADX INFO: renamed from: j */
        private int f1467j = -1;

        /* JADX INFO: renamed from: k */
        private int f1468k = -1;

        /* JADX INFO: renamed from: E1.a$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class a {

            /* JADX INFO: renamed from: a */
            public int f1469a;

            /* JADX INFO: renamed from: b */
            public int f1470b;

            private a() {
            }
        }

        /* JADX INFO: renamed from: e */
        private static int m1655e(int[] iArr, int i8) {
            return (i8 < 0 || i8 >= iArr.length) ? iArr[0] : iArr[i8];
        }

        /* JADX INFO: renamed from: f */
        private static int m1656f(String str) {
            try {
                return Integer.parseInt(str, 16);
            } catch (RuntimeException e9) {
                AbstractC0172u.m614i("VobsubParser", "Parsing color failed", e9);
                return 0;
            }
        }

        /* JADX INFO: renamed from: g */
        private boolean m1657g(long j8, C0118I c0118i) {
            int iM159T = c0118i.m159T();
            if (iM159T == 255) {
                return false;
            }
            switch (iM159T) {
                case 1:
                    this.f1459b = j8;
                case 0:
                    return true;
                case 2:
                    this.f1460c = j8;
                    return true;
                case 3:
                    return m1660j(c0118i);
                case 4:
                    return m1658h(c0118i);
                case 5:
                    return m1659i(c0118i);
                case 6:
                    return m1661k(c0118i);
                default:
                    AbstractC0172u.m613h("VobsubParser", "Unrecognized command: " + iM159T);
                    return false;
            }
        }

        /* JADX INFO: renamed from: h */
        private boolean m1658h(C0118I c0118i) {
            if (c0118i.m167b() < 2) {
                AbstractC0172u.m613h("VobsubParser", "Incomplete alpha command");
                return false;
            }
            if (!this.f1462e) {
                AbstractC0172u.m613h("VobsubParser", "Ignoring alpha command before color command");
                return false;
            }
            int iM159T = c0118i.m159T();
            int iM159T2 = c0118i.m159T();
            int[] iArr = this.f1458a;
            iArr[3] = m1666r(iArr[3], iM159T >> 4);
            int[] iArr2 = this.f1458a;
            iArr2[2] = m1666r(iArr2[2], iM159T & 15);
            int[] iArr3 = this.f1458a;
            iArr3[1] = m1666r(iArr3[1], iM159T2 >> 4);
            int[] iArr4 = this.f1458a;
            iArr4[0] = m1666r(iArr4[0], iM159T2 & 15);
            return true;
        }

        /* JADX INFO: renamed from: i */
        private boolean m1659i(C0118I c0118i) {
            if (c0118i.m167b() < 6) {
                AbstractC0172u.m613h("VobsubParser", "Incomplete area command");
                return false;
            }
            int iM159T = c0118i.m159T();
            int iM159T2 = c0118i.m159T();
            int i8 = (iM159T << 4) | (iM159T2 >> 4);
            int iM159T3 = ((iM159T2 & 15) << 8) | c0118i.m159T();
            int iM159T4 = c0118i.m159T();
            int iM159T5 = c0118i.m159T();
            this.f1466i = new Rect(i8, (iM159T4 << 4) | (iM159T5 >> 4), iM159T3 + 1, (c0118i.m159T() | ((iM159T5 & 15) << 8)) + 1);
            return true;
        }

        /* JADX INFO: renamed from: j */
        private boolean m1660j(C0118I c0118i) {
            if (c0118i.m167b() < 2) {
                AbstractC0172u.m613h("VobsubParser", "Incomplete color command");
                return false;
            }
            int iM159T = c0118i.m159T();
            int iM159T2 = c0118i.m159T();
            this.f1458a[3] = m1655e(this.f1463f, iM159T >> 4);
            this.f1458a[2] = m1655e(this.f1463f, iM159T & 15);
            this.f1458a[1] = m1655e(this.f1463f, iM159T2 >> 4);
            this.f1458a[0] = m1655e(this.f1463f, iM159T2 & 15);
            this.f1462e = true;
            return true;
        }

        /* JADX INFO: renamed from: k */
        private boolean m1661k(C0118I c0118i) {
            if (c0118i.m167b() < 4) {
                AbstractC0172u.m613h("VobsubParser", "Incomplete offsets command");
                return false;
            }
            this.f1467j = c0118i.m168b0();
            this.f1468k = c0118i.m168b0();
            return true;
        }

        /* JADX INFO: renamed from: l */
        private boolean m1662l(C0118I c0118i, int i8) {
            boolean z8 = false;
            if (c0118i.m167b() < 4) {
                return false;
            }
            int iM177h = c0118i.m177h();
            int iM168b0 = c0118i.m168b0() * 10000;
            int iM168b1 = i8 + c0118i.m168b0();
            boolean zM1657g = true;
            if (iM168b1 != iM177h && iM168b1 < c0118i.m182l()) {
                z8 = true;
            }
            int iM182l = z8 ? iM168b1 : c0118i.m182l();
            while (c0118i.m177h() < iM182l && zM1657g) {
                zM1657g = m1657g(iM168b0, c0118i);
            }
            if (z8) {
                c0118i.m179i0(iM168b1);
            }
            return z8;
        }

        /* JADX INFO: renamed from: n */
        private void m1663n(C0115F c0115f, boolean z8, Rect rect, int[] iArr) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            int i8 = !z8 ? 1 : 0;
            int i9 = i8 * iWidth;
            a aVar = new a();
            while (true) {
                int i10 = 0;
                do {
                    m1664o(c0115f, iWidth, aVar);
                    int iMin = Math.min(aVar.f1470b, iWidth - i10);
                    if (iMin > 0) {
                        int i11 = i9 + iMin;
                        Arrays.fill(iArr, i9, i11, this.f1458a[aVar.f1469a]);
                        i10 += iMin;
                        i9 = i11;
                    }
                } while (i10 < iWidth);
                i8 += 2;
                if (i8 >= iHeight) {
                    return;
                }
                i9 = i8 * iWidth;
                c0115f.m110c();
            }
        }

        /* JADX INFO: renamed from: o */
        private static void m1664o(C0115F c0115f, int i8, a aVar) {
            int iM115h = 0;
            for (int i9 = 1; iM115h < i9 && i9 <= 64; i9 <<= 2) {
                if (c0115f.m109b() < 4) {
                    aVar.f1469a = -1;
                    aVar.f1470b = 0;
                    return;
                }
                iM115h = (iM115h << 4) | c0115f.m115h(4);
            }
            aVar.f1469a = iM115h & 3;
            if (iM115h >= 4) {
                i8 = iM115h >> 2;
            }
            aVar.f1470b = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public void m1665p(C0118I c0118i) {
            if (this.f1463f == null) {
                AbstractC0172u.m613h("VobsubParser", "Skipping SPU (no palette)");
            } else {
                if (!this.f1461d) {
                    AbstractC0172u.m613h("VobsubParser", "Skipping SPU (no plane)");
                    return;
                }
                int iM177h = c0118i.m177h() - 2;
                c0118i.m179i0(c0118i.m168b0() + iM177h);
                while (m1662l(c0118i, iM177h)) {
                }
            }
        }

        /* JADX INFO: renamed from: r */
        private static int m1666r(int i8, int i9) {
            return (i8 & 16777215) | ((i9 * 17) << 24);
        }

        /* JADX INFO: renamed from: d */
        public C0003a m1667d(C0118I c0118i) {
            Rect rect;
            if (this.f1463f == null || !this.f1461d || !this.f1462e || (rect = this.f1466i) == null || this.f1467j == -1 || this.f1468k == -1 || rect.width() < 2 || this.f1466i.height() < 2) {
                return null;
            }
            Rect rect2 = this.f1466i;
            int[] iArr = new int[rect2.width() * rect2.height()];
            C0115F c0115f = new C0115F();
            c0118i.m179i0(this.f1467j);
            c0115f.m120m(c0118i);
            m1663n(c0115f, true, rect2, iArr);
            c0118i.m179i0(this.f1468k);
            c0115f.m120m(c0118i);
            m1663n(c0115f, false, rect2, iArr);
            return new C0003a.b().m9f(Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888)).m14k(rect2.left / this.f1464g).m15l(0).m11h(rect2.top / this.f1465h, 0).m12i(0).m17n(rect2.width() / this.f1464g).m10g(rect2.height() / this.f1465h).m4a();
        }

        /* JADX INFO: renamed from: m */
        public void m1668m(String str) {
            for (String str2 : AbstractC0144e0.m428s1(str.trim(), "\\r?\\n")) {
                if (str2.startsWith("palette: ")) {
                    String[] strArrM428s1 = AbstractC0144e0.m428s1(str2.substring(9), ",");
                    this.f1463f = new int[strArrM428s1.length];
                    for (int i8 = 0; i8 < strArrM428s1.length; i8++) {
                        this.f1463f[i8] = m1656f(strArrM428s1[i8].trim());
                    }
                } else if (str2.startsWith("size: ")) {
                    String[] strArrM428s2 = AbstractC0144e0.m428s1(str2.substring(6).trim(), "x");
                    if (strArrM428s2.length != 2) {
                        AbstractC0172u.m613h("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                    } else {
                        try {
                            this.f1464g = Integer.parseInt(strArrM428s2[0]);
                            this.f1465h = Integer.parseInt(strArrM428s2[1]);
                            this.f1461d = true;
                        } catch (RuntimeException e9) {
                            AbstractC0172u.m614i("VobsubParser", "Parsing IDX failed", e9);
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: q */
        public void m1669q() {
            this.f1459b = -9223372036854775807L;
            this.f1460c = -9223372036854775807L;
            this.f1462e = false;
            this.f1466i = null;
            this.f1467j = -1;
            this.f1468k = -1;
        }
    }

    public C0374a(List list) {
        b bVar = new b();
        this.f1456c = bVar;
        bVar.m1668m(new String((byte[]) list.get(0), StandardCharsets.UTF_8));
    }

    /* JADX INFO: renamed from: d */
    private C7664e m1651d() {
        if (this.f1457d == null) {
            this.f1457d = new Inflater();
        }
        if (AbstractC0144e0.m361U0(this.f1454a, this.f1455b, this.f1457d)) {
            this.f1454a.m176g0(this.f1455b.m175g(), this.f1455b.m182l());
        }
        this.f1456c.m1669q();
        int iM167b = this.f1454a.m167b();
        if (iM167b < 2 || this.f1454a.m168b0() != iM167b) {
            return f1453e;
        }
        this.f1456c.m1665p(this.f1454a);
        C0003a c0003aM1667d = this.f1456c.m1667d(this.f1454a);
        long j8 = -9223372036854775807L;
        if (this.f1456c.f1460c != -9223372036854775807L) {
            j8 = (this.f1456c.f1459b == -9223372036854775807L || this.f1456c.f1460c <= this.f1456c.f1459b) ? this.f1456c.f1460c : this.f1456c.f1460c - this.f1456c.f1459b;
        }
        return new C7664e(c0003aM1667d != null ? AbstractC1451w.m6716C(c0003aM1667d) : AbstractC1451w.m6715B(), this.f1456c.f1459b, j8);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: a */
    public /* synthetic */ InterfaceC7670k mo51a(byte[] bArr, int i8, int i9) {
        return AbstractC7678s.m35355a(this, bArr, i8, i9);
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: b */
    public void mo52b(byte[] bArr, int i8, int i9, InterfaceC7679t.b bVar, InterfaceC0157l interfaceC0157l) {
        this.f1454a.m176g0(bArr, i9 + i8);
        this.f1454a.m179i0(i8);
        interfaceC0157l.accept(m1651d());
    }

    @Override // p446w1.InterfaceC7679t
    /* JADX INFO: renamed from: c */
    public int mo53c() {
        return 2;
    }

    @Override // p446w1.InterfaceC7679t
    public /* synthetic */ void reset() {
        AbstractC7678s.m35356b(this);
    }
}
