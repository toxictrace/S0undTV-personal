package p168S5;

import p141P5.C1986m;
import p141P5.C1992s;
import p150Q5.C2189a;
import p204W5.AbstractC2708l;
import p204W5.C2698b;
import p213X5.AbstractC2867a;
import p213X5.C2868b;
import p222Y5.C2975a;
import p222Y5.C2977c;
import p222Y5.C2979e;

/* JADX INFO: renamed from: S5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2338a {

    /* JADX INFO: renamed from: g */
    private static final int[] f9737g = {3808, 476, 2107, 1799};

    /* JADX INFO: renamed from: a */
    private final C2698b f9738a;

    /* JADX INFO: renamed from: b */
    private boolean f9739b;

    /* JADX INFO: renamed from: c */
    private int f9740c;

    /* JADX INFO: renamed from: d */
    private int f9741d;

    /* JADX INFO: renamed from: e */
    private int f9742e;

    /* JADX INFO: renamed from: f */
    private int f9743f;

    /* JADX INFO: renamed from: S5.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final int f9744a;

        /* JADX INFO: renamed from: b */
        private final int f9745b;

        a(int i8, int i9) {
            this.f9744a = i8;
            this.f9745b = i9;
        }

        /* JADX INFO: renamed from: a */
        int m10893a() {
            return this.f9744a;
        }

        /* JADX INFO: renamed from: b */
        int m10894b() {
            return this.f9745b;
        }
    }

    /* JADX INFO: renamed from: S5.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b {

        /* JADX INFO: renamed from: a */
        private final int f9746a;

        /* JADX INFO: renamed from: b */
        private final int f9747b;

        b(int i8, int i9) {
            this.f9746a = i8;
            this.f9747b = i9;
        }

        /* JADX INFO: renamed from: a */
        int m10895a() {
            return this.f9746a;
        }

        /* JADX INFO: renamed from: b */
        int m10896b() {
            return this.f9747b;
        }

        /* JADX INFO: renamed from: c */
        C1992s m10897c() {
            return new C1992s(this.f9746a, this.f9747b);
        }

        public String toString() {
            return "<" + this.f9746a + ' ' + this.f9747b + '>';
        }
    }

    public C2338a(C2698b c2698b) {
        this.f9738a = c2698b;
    }

    /* JADX INFO: renamed from: b */
    private static float m10875b(C1992s c1992s, C1992s c1992s2) {
        return AbstractC2867a.m13409a(c1992s.m9450c(), c1992s.m9451d(), c1992s2.m9450c(), c1992s2.m9451d());
    }

    /* JADX INFO: renamed from: c */
    private static float m10876c(b bVar, b bVar2) {
        return AbstractC2867a.m13410b(bVar.m10895a(), bVar.m10896b(), bVar2.m10895a(), bVar2.m10896b());
    }

    /* JADX INFO: renamed from: d */
    private static C1992s[] m10877d(C1992s[] c1992sArr, int i8, int i9) {
        float f9 = i9 / (i8 * 2.0f);
        float fM9450c = c1992sArr[0].m9450c() - c1992sArr[2].m9450c();
        float fM9451d = c1992sArr[0].m9451d() - c1992sArr[2].m9451d();
        float fM9450c2 = (c1992sArr[0].m9450c() + c1992sArr[2].m9450c()) / 2.0f;
        float fM9451d2 = (c1992sArr[0].m9451d() + c1992sArr[2].m9451d()) / 2.0f;
        float f10 = fM9450c * f9;
        float f11 = fM9451d * f9;
        C1992s c1992s = new C1992s(fM9450c2 + f10, fM9451d2 + f11);
        C1992s c1992s2 = new C1992s(fM9450c2 - f10, fM9451d2 - f11);
        float fM9450c3 = c1992sArr[1].m9450c() - c1992sArr[3].m9450c();
        float fM9451d3 = c1992sArr[1].m9451d() - c1992sArr[3].m9451d();
        float fM9450c4 = (c1992sArr[1].m9450c() + c1992sArr[3].m9450c()) / 2.0f;
        float fM9451d4 = (c1992sArr[1].m9451d() + c1992sArr[3].m9451d()) / 2.0f;
        float f12 = fM9450c3 * f9;
        float f13 = f9 * fM9451d3;
        return new C1992s[]{c1992s, new C1992s(fM9450c4 + f12, fM9451d4 + f13), c1992s2, new C1992s(fM9450c4 - f12, fM9451d4 - f13)};
    }

    /* JADX INFO: renamed from: e */
    private int m10878e(C1992s[] c1992sArr) throws C1986m {
        long j8;
        long j9;
        if (!m10888o(c1992sArr[0]) || !m10888o(c1992sArr[1]) || !m10888o(c1992sArr[2]) || !m10888o(c1992sArr[3])) {
            throw C1986m.m9436a();
        }
        int i8 = this.f9742e * 2;
        int[] iArr = {m10891r(c1992sArr[0], c1992sArr[1], i8), m10891r(c1992sArr[1], c1992sArr[2], i8), m10891r(c1992sArr[2], c1992sArr[3], i8), m10891r(c1992sArr[3], c1992sArr[0], i8)};
        this.f9743f = m10886m(iArr, i8);
        long j10 = 0;
        for (int i9 = 0; i9 < 4; i9++) {
            int i10 = iArr[(this.f9743f + i9) % 4];
            if (this.f9739b) {
                j8 = j10 << 7;
                j9 = (i10 >> 1) & 127;
            } else {
                j8 = j10 << 10;
                j9 = ((i10 >> 2) & 992) + ((i10 >> 1) & 31);
            }
            j10 = j8 + j9;
        }
        a aVarM10881h = m10881h(j10, this.f9739b);
        int iM10893a = aVarM10881h.m10893a();
        if (this.f9739b) {
            this.f9740c = (iM10893a >> 6) + 1;
            this.f9741d = (iM10893a & 63) + 1;
        } else {
            this.f9740c = (iM10893a >> 11) + 1;
            this.f9741d = (iM10893a & 2047) + 1;
        }
        return aVarM10881h.m10894b();
    }

    /* JADX INFO: renamed from: f */
    private C1992s[] m10879f(b bVar) throws C1986m {
        this.f9742e = 1;
        b bVar2 = bVar;
        b bVar3 = bVar2;
        b bVar4 = bVar3;
        boolean z8 = true;
        while (this.f9742e < 9) {
            b bVarM10883j = m10883j(bVar, z8, 1, -1);
            b bVarM10883j2 = m10883j(bVar2, z8, 1, 1);
            b bVarM10883j3 = m10883j(bVar3, z8, -1, 1);
            b bVarM10883j4 = m10883j(bVar4, z8, -1, -1);
            if (this.f9742e > 2) {
                double dM10876c = (m10876c(bVarM10883j4, bVarM10883j) * this.f9742e) / (m10876c(bVar4, bVar) * (this.f9742e + 2));
                if (dM10876c < 0.75d || dM10876c > 1.25d || !m10889p(bVarM10883j, bVarM10883j2, bVarM10883j3, bVarM10883j4)) {
                    break;
                }
            }
            z8 = !z8;
            this.f9742e++;
            bVar4 = bVarM10883j4;
            bVar = bVarM10883j;
            bVar2 = bVarM10883j2;
            bVar3 = bVarM10883j3;
        }
        int i8 = this.f9742e;
        if (i8 != 5 && i8 != 7) {
            throw C1986m.m9436a();
        }
        this.f9739b = i8 == 5;
        C1992s[] c1992sArr = {new C1992s(bVar.m10895a() + 0.5f, bVar.m10896b() - 0.5f), new C1992s(bVar2.m10895a() + 0.5f, bVar2.m10896b() + 0.5f), new C1992s(bVar3.m10895a() - 0.5f, bVar3.m10896b() + 0.5f), new C1992s(bVar4.m10895a() - 0.5f, bVar4.m10896b() - 0.5f)};
        int i9 = this.f9742e;
        return m10877d(c1992sArr, (i9 * 2) - 3, i9 * 2);
    }

    /* JADX INFO: renamed from: g */
    private int m10880g(b bVar, b bVar2) {
        float fM10876c = m10876c(bVar, bVar2);
        if (fM10876c == 0.0f) {
            return 0;
        }
        float fM10895a = (bVar2.m10895a() - bVar.m10895a()) / fM10876c;
        float fM10896b = (bVar2.m10896b() - bVar.m10896b()) / fM10876c;
        float fM10895a2 = bVar.m10895a();
        float fM10896b2 = bVar.m10896b();
        boolean zM12700g = this.f9738a.m12700g(bVar.m10895a(), bVar.m10896b());
        int iFloor = (int) Math.floor(fM10876c);
        int i8 = 0;
        for (int i9 = 0; i9 < iFloor; i9++) {
            if (this.f9738a.m12700g(AbstractC2867a.m13411c(fM10895a2), AbstractC2867a.m13411c(fM10896b2)) != zM12700g) {
                i8++;
            }
            fM10895a2 += fM10895a;
            fM10896b2 += fM10896b;
        }
        float f9 = i8 / fM10876c;
        if (f9 <= 0.1f || f9 >= 0.9f) {
            return (f9 <= 0.1f) == zM12700g ? 1 : -1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    private static a m10881h(long j8, boolean z8) throws C1986m {
        int i8;
        int i9;
        if (z8) {
            i8 = 7;
            i9 = 2;
        } else {
            i8 = 10;
            i9 = 4;
        }
        int i10 = i8 - i9;
        int[] iArr = new int[i8];
        for (int i11 = i8 - 1; i11 >= 0; i11--) {
            iArr[i11] = ((int) j8) & 15;
            j8 >>= 4;
        }
        try {
            int iM13796a = new C2977c(C2975a.f12451k).m13796a(iArr, i10);
            int i12 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                i12 = (i12 << 4) + iArr[i13];
            }
            return new a(i12, iM13796a);
        } catch (C2979e unused) {
            throw C1986m.m9436a();
        }
    }

    /* JADX INFO: renamed from: i */
    private int m10882i() {
        if (this.f9739b) {
            return (this.f9740c * 4) + 11;
        }
        int i8 = this.f9740c;
        return (i8 * 4) + ((((i8 * 2) + 6) / 15) * 2) + 15;
    }

    /* JADX INFO: renamed from: j */
    private b m10883j(b bVar, boolean z8, int i8, int i9) {
        int iM10895a = bVar.m10895a() + i8;
        int iM10896b = bVar.m10896b();
        while (true) {
            iM10896b += i9;
            if (!m10887n(iM10895a, iM10896b) || this.f9738a.m12700g(iM10895a, iM10896b) != z8) {
                break;
            }
            iM10895a += i8;
        }
        int i10 = iM10895a - i8;
        int i11 = iM10896b - i9;
        while (m10887n(i10, i11) && this.f9738a.m12700g(i10, i11) == z8) {
            i10 += i8;
        }
        int i12 = i10 - i8;
        while (m10887n(i12, i11) && this.f9738a.m12700g(i12, i11) == z8) {
            i11 += i9;
        }
        return new b(i12, i11 - i9);
    }

    /* JADX INFO: renamed from: k */
    private b m10884k() {
        C1992s c1992sM10897c;
        C1992s c1992s;
        C1992s c1992s2;
        C1992s c1992s3;
        C1992s c1992sM10897c2;
        C1992s c1992sM10897c3;
        C1992s c1992sM10897c4;
        C1992s c1992sM10897c5;
        try {
            C1992s[] c1992sArrM13416c = new C2868b(this.f9738a).m13416c();
            c1992s2 = c1992sArrM13416c[0];
            c1992s3 = c1992sArrM13416c[1];
            c1992s = c1992sArrM13416c[2];
            c1992sM10897c = c1992sArrM13416c[3];
        } catch (C1986m unused) {
            int iM12706p = this.f9738a.m12706p() / 2;
            int iM12703j = this.f9738a.m12703j() / 2;
            int i8 = iM12706p + 7;
            int i9 = iM12703j - 7;
            C1992s c1992sM10897c6 = m10883j(new b(i8, i9), false, 1, -1).m10897c();
            int i10 = iM12703j + 7;
            C1992s c1992sM10897c7 = m10883j(new b(i8, i10), false, 1, 1).m10897c();
            int i11 = iM12706p - 7;
            C1992s c1992sM10897c8 = m10883j(new b(i11, i10), false, -1, 1).m10897c();
            c1992sM10897c = m10883j(new b(i11, i9), false, -1, -1).m10897c();
            c1992s = c1992sM10897c8;
            c1992s2 = c1992sM10897c6;
            c1992s3 = c1992sM10897c7;
        }
        int iM13411c = AbstractC2867a.m13411c((((c1992s2.m9450c() + c1992sM10897c.m9450c()) + c1992s3.m9450c()) + c1992s.m9450c()) / 4.0f);
        int iM13411c2 = AbstractC2867a.m13411c((((c1992s2.m9451d() + c1992sM10897c.m9451d()) + c1992s3.m9451d()) + c1992s.m9451d()) / 4.0f);
        try {
            C1992s[] c1992sArrM13416c2 = new C2868b(this.f9738a, 15, iM13411c, iM13411c2).m13416c();
            c1992sM10897c2 = c1992sArrM13416c2[0];
            c1992sM10897c3 = c1992sArrM13416c2[1];
            c1992sM10897c4 = c1992sArrM13416c2[2];
            c1992sM10897c5 = c1992sArrM13416c2[3];
        } catch (C1986m unused2) {
            int i12 = iM13411c + 7;
            int i13 = iM13411c2 - 7;
            c1992sM10897c2 = m10883j(new b(i12, i13), false, 1, -1).m10897c();
            int i14 = iM13411c2 + 7;
            c1992sM10897c3 = m10883j(new b(i12, i14), false, 1, 1).m10897c();
            int i15 = iM13411c - 7;
            c1992sM10897c4 = m10883j(new b(i15, i14), false, -1, 1).m10897c();
            c1992sM10897c5 = m10883j(new b(i15, i13), false, -1, -1).m10897c();
        }
        return new b(AbstractC2867a.m13411c((((c1992sM10897c2.m9450c() + c1992sM10897c5.m9450c()) + c1992sM10897c3.m9450c()) + c1992sM10897c4.m9450c()) / 4.0f), AbstractC2867a.m13411c((((c1992sM10897c2.m9451d() + c1992sM10897c5.m9451d()) + c1992sM10897c3.m9451d()) + c1992sM10897c4.m9451d()) / 4.0f));
    }

    /* JADX INFO: renamed from: l */
    private C1992s[] m10885l(C1992s[] c1992sArr) {
        return m10877d(c1992sArr, this.f9742e * 2, m10882i());
    }

    /* JADX INFO: renamed from: m */
    private static int m10886m(int[] iArr, int i8) throws C1986m {
        int i9 = 0;
        for (int i10 : iArr) {
            i9 = (i9 << 3) + ((i10 >> (i8 - 2)) << 1) + (i10 & 1);
        }
        int i11 = ((i9 & 1) << 11) + (i9 >> 1);
        for (int i12 = 0; i12 < 4; i12++) {
            if (Integer.bitCount(f9737g[i12] ^ i11) <= 2) {
                return i12;
            }
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: n */
    private boolean m10887n(int i8, int i9) {
        return i8 >= 0 && i8 < this.f9738a.m12706p() && i9 >= 0 && i9 < this.f9738a.m12703j();
    }

    /* JADX INFO: renamed from: o */
    private boolean m10888o(C1992s c1992s) {
        return m10887n(AbstractC2867a.m13411c(c1992s.m9450c()), AbstractC2867a.m13411c(c1992s.m9451d()));
    }

    /* JADX INFO: renamed from: p */
    private boolean m10889p(b bVar, b bVar2, b bVar3, b bVar4) {
        b bVar5 = new b(Math.max(0, bVar.m10895a() - 3), Math.min(this.f9738a.m12703j() - 1, bVar.m10896b() + 3));
        b bVar6 = new b(Math.max(0, bVar2.m10895a() - 3), Math.max(0, bVar2.m10896b() - 3));
        b bVar7 = new b(Math.min(this.f9738a.m12706p() - 1, bVar3.m10895a() + 3), Math.max(0, Math.min(this.f9738a.m12703j() - 1, bVar3.m10896b() - 3)));
        b bVar8 = new b(Math.min(this.f9738a.m12706p() - 1, bVar4.m10895a() + 3), Math.min(this.f9738a.m12703j() - 1, bVar4.m10896b() + 3));
        int iM10880g = m10880g(bVar8, bVar5);
        return iM10880g != 0 && m10880g(bVar5, bVar6) == iM10880g && m10880g(bVar6, bVar7) == iM10880g && m10880g(bVar7, bVar8) == iM10880g;
    }

    /* JADX INFO: renamed from: q */
    private C2698b m10890q(C2698b c2698b, C1992s c1992s, C1992s c1992s2, C1992s c1992s3, C1992s c1992s4) {
        AbstractC2708l abstractC2708lM12765b = AbstractC2708l.m12765b();
        int iM10882i = m10882i();
        float f9 = iM10882i / 2.0f;
        int i8 = this.f9742e;
        float f10 = f9 - i8;
        float f11 = f9 + i8;
        return abstractC2708lM12765b.mo12740c(c2698b, iM10882i, iM10882i, f10, f10, f11, f10, f11, f11, f10, f11, c1992s.m9450c(), c1992s.m9451d(), c1992s2.m9450c(), c1992s2.m9451d(), c1992s3.m9450c(), c1992s3.m9451d(), c1992s4.m9450c(), c1992s4.m9451d());
    }

    /* JADX INFO: renamed from: r */
    private int m10891r(C1992s c1992s, C1992s c1992s2, int i8) {
        float fM10875b = m10875b(c1992s, c1992s2);
        float f9 = fM10875b / i8;
        float fM9450c = c1992s.m9450c();
        float fM9451d = c1992s.m9451d();
        float fM9450c2 = ((c1992s2.m9450c() - c1992s.m9450c()) * f9) / fM10875b;
        float fM9451d2 = (f9 * (c1992s2.m9451d() - c1992s.m9451d())) / fM10875b;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            float f10 = i10;
            if (this.f9738a.m12700g(AbstractC2867a.m13411c((f10 * fM9450c2) + fM9450c), AbstractC2867a.m13411c((f10 * fM9451d2) + fM9451d))) {
                i9 |= 1 << ((i8 - i10) - 1);
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: a */
    public C2189a m10892a(boolean z8) throws C1986m {
        C1992s[] c1992sArrM10879f = m10879f(m10884k());
        if (z8) {
            C1992s c1992s = c1992sArrM10879f[0];
            c1992sArrM10879f[0] = c1992sArrM10879f[2];
            c1992sArrM10879f[2] = c1992s;
        }
        int iM10878e = m10878e(c1992sArrM10879f);
        C2698b c2698b = this.f9738a;
        int i8 = this.f9743f;
        return new C2189a(m10890q(c2698b, c1992sArrM10879f[i8 % 4], c1992sArrM10879f[(i8 + 1) % 4], c1992sArrM10879f[(i8 + 2) % 4], c1992sArrM10879f[(i8 + 3) % 4]), m10885l(c1992sArrM10879f), this.f9739b, this.f9741d, this.f9740c, iM10878e);
    }
}
