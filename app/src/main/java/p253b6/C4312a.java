package p253b6;

import p141P5.C1986m;
import p141P5.C1992s;
import p204W5.AbstractC2708l;
import p204W5.C2698b;
import p204W5.C2703g;
import p213X5.C2868b;

/* JADX INFO: renamed from: b6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4312a {

    /* JADX INFO: renamed from: a */
    private final C2698b f20128a;

    /* JADX INFO: renamed from: b */
    private final C2868b f20129b;

    public C4312a(C2698b c2698b) {
        this.f20128a = c2698b;
        this.f20129b = new C2868b(c2698b);
    }

    /* JADX INFO: renamed from: a */
    private C1992s m22604a(C1992s[] c1992sArr) {
        C1992s c1992s = c1992sArr[0];
        C1992s c1992s2 = c1992sArr[1];
        C1992s c1992s3 = c1992sArr[2];
        C1992s c1992s4 = c1992sArr[3];
        int iM22612j = m22612j(c1992s, c1992s4);
        C1992s c1992sM22610h = m22610h(c1992s, c1992s2, (m22612j(c1992s2, c1992s4) + 1) * 4);
        C1992s c1992sM22610h2 = m22610h(c1992s3, c1992s2, (iM22612j + 1) * 4);
        int iM22612j2 = m22612j(c1992sM22610h, c1992s4);
        int iM22612j3 = m22612j(c1992sM22610h2, c1992s4);
        float f9 = iM22612j2 + 1;
        C1992s c1992s5 = new C1992s(c1992s4.m9450c() + ((c1992s3.m9450c() - c1992s2.m9450c()) / f9), c1992s4.m9451d() + ((c1992s3.m9451d() - c1992s2.m9451d()) / f9));
        float f10 = iM22612j3 + 1;
        C1992s c1992s6 = new C1992s(c1992s4.m9450c() + ((c1992s.m9450c() - c1992s2.m9450c()) / f10), c1992s4.m9451d() + ((c1992s.m9451d() - c1992s2.m9451d()) / f10));
        if (m22607e(c1992s5)) {
            if (!m22607e(c1992s6) || m22612j(c1992sM22610h, c1992s5) + m22612j(c1992sM22610h2, c1992s5) > m22612j(c1992sM22610h, c1992s6) + m22612j(c1992sM22610h2, c1992s6)) {
                return c1992s5;
            }
        } else if (!m22607e(c1992s6)) {
            return null;
        }
        return c1992s6;
    }

    /* JADX INFO: renamed from: c */
    private C1992s[] m22605c(C1992s[] c1992sArr) {
        C1992s c1992s = c1992sArr[0];
        C1992s c1992s2 = c1992sArr[1];
        C1992s c1992s3 = c1992sArr[3];
        C1992s c1992s4 = c1992sArr[2];
        int iM22612j = m22612j(c1992s, c1992s2);
        int iM22612j2 = m22612j(c1992s2, c1992s3);
        int iM22612j3 = m22612j(c1992s3, c1992s4);
        int iM22612j4 = m22612j(c1992s4, c1992s);
        C1992s[] c1992sArr2 = {c1992s4, c1992s, c1992s2, c1992s3};
        if (iM22612j > iM22612j2) {
            c1992sArr2[0] = c1992s;
            c1992sArr2[1] = c1992s2;
            c1992sArr2[2] = c1992s3;
            c1992sArr2[3] = c1992s4;
            iM22612j = iM22612j2;
        }
        if (iM22612j > iM22612j3) {
            c1992sArr2[0] = c1992s2;
            c1992sArr2[1] = c1992s3;
            c1992sArr2[2] = c1992s4;
            c1992sArr2[3] = c1992s;
        } else {
            iM22612j3 = iM22612j;
        }
        if (iM22612j3 > iM22612j4) {
            c1992sArr2[0] = c1992s3;
            c1992sArr2[1] = c1992s4;
            c1992sArr2[2] = c1992s;
            c1992sArr2[3] = c1992s2;
        }
        return c1992sArr2;
    }

    /* JADX INFO: renamed from: d */
    private C1992s[] m22606d(C1992s[] c1992sArr) {
        C1992s c1992s = c1992sArr[0];
        C1992s c1992s2 = c1992sArr[1];
        C1992s c1992s3 = c1992sArr[2];
        C1992s c1992s4 = c1992sArr[3];
        int iM22612j = (m22612j(c1992s, c1992s4) + 1) * 4;
        if (m22612j(m22610h(c1992s2, c1992s3, iM22612j), c1992s) < m22612j(m22610h(c1992s3, c1992s2, iM22612j), c1992s4)) {
            c1992sArr[0] = c1992s;
            c1992sArr[1] = c1992s2;
            c1992sArr[2] = c1992s3;
            c1992sArr[3] = c1992s4;
            return c1992sArr;
        }
        c1992sArr[0] = c1992s2;
        c1992sArr[1] = c1992s3;
        c1992sArr[2] = c1992s4;
        c1992sArr[3] = c1992s;
        return c1992sArr;
    }

    /* JADX INFO: renamed from: e */
    private boolean m22607e(C1992s c1992s) {
        return c1992s.m9450c() >= 0.0f && c1992s.m9450c() <= ((float) (this.f20128a.m12706p() - 1)) && c1992s.m9451d() > 0.0f && c1992s.m9451d() <= ((float) (this.f20128a.m12703j() - 1));
    }

    /* JADX INFO: renamed from: f */
    private static C1992s m22608f(C1992s c1992s, float f9, float f10) {
        float fM9450c = c1992s.m9450c();
        float fM9451d = c1992s.m9451d();
        return new C1992s(fM9450c < f9 ? fM9450c - 1.0f : fM9450c + 1.0f, fM9451d < f10 ? fM9451d - 1.0f : fM9451d + 1.0f);
    }

    /* JADX INFO: renamed from: g */
    private static C2698b m22609g(C2698b c2698b, C1992s c1992s, C1992s c1992s2, C1992s c1992s3, C1992s c1992s4, int i8, int i9) {
        float f9 = i8 - 0.5f;
        float f10 = i9 - 0.5f;
        return AbstractC2708l.m12765b().mo12740c(c2698b, i8, i9, 0.5f, 0.5f, f9, 0.5f, f9, f10, 0.5f, f10, c1992s.m9450c(), c1992s.m9451d(), c1992s4.m9450c(), c1992s4.m9451d(), c1992s3.m9450c(), c1992s3.m9451d(), c1992s2.m9450c(), c1992s2.m9451d());
    }

    /* JADX INFO: renamed from: h */
    private static C1992s m22610h(C1992s c1992s, C1992s c1992s2, int i8) {
        float f9 = i8 + 1;
        return new C1992s(c1992s.m9450c() + ((c1992s2.m9450c() - c1992s.m9450c()) / f9), c1992s.m9451d() + ((c1992s2.m9451d() - c1992s.m9451d()) / f9));
    }

    /* JADX INFO: renamed from: i */
    private C1992s[] m22611i(C1992s[] c1992sArr) {
        C1992s c1992s = c1992sArr[0];
        C1992s c1992s2 = c1992sArr[1];
        C1992s c1992s3 = c1992sArr[2];
        C1992s c1992s4 = c1992sArr[3];
        int iM22612j = m22612j(c1992s, c1992s4) + 1;
        C1992s c1992sM22610h = m22610h(c1992s, c1992s2, (m22612j(c1992s3, c1992s4) + 1) * 4);
        C1992s c1992sM22610h2 = m22610h(c1992s3, c1992s2, iM22612j * 4);
        int iM22612j2 = m22612j(c1992sM22610h, c1992s4);
        int i8 = iM22612j2 + 1;
        int iM22612j3 = m22612j(c1992sM22610h2, c1992s4);
        int i9 = iM22612j3 + 1;
        if ((i8 & 1) == 1) {
            i8 = iM22612j2 + 2;
        }
        if ((i9 & 1) == 1) {
            i9 = iM22612j3 + 2;
        }
        float fM9450c = (((c1992s.m9450c() + c1992s2.m9450c()) + c1992s3.m9450c()) + c1992s4.m9450c()) / 4.0f;
        float fM9451d = (((c1992s.m9451d() + c1992s2.m9451d()) + c1992s3.m9451d()) + c1992s4.m9451d()) / 4.0f;
        C1992s c1992sM22608f = m22608f(c1992s, fM9450c, fM9451d);
        C1992s c1992sM22608f2 = m22608f(c1992s2, fM9450c, fM9451d);
        C1992s c1992sM22608f3 = m22608f(c1992s3, fM9450c, fM9451d);
        C1992s c1992sM22608f4 = m22608f(c1992s4, fM9450c, fM9451d);
        int i10 = i9 * 4;
        int i11 = i8 * 4;
        return new C1992s[]{m22610h(m22610h(c1992sM22608f, c1992sM22608f2, i10), c1992sM22608f4, i11), m22610h(m22610h(c1992sM22608f2, c1992sM22608f, i10), c1992sM22608f3, i11), m22610h(m22610h(c1992sM22608f3, c1992sM22608f4, i10), c1992sM22608f2, i11), m22610h(m22610h(c1992sM22608f4, c1992sM22608f3, i10), c1992sM22608f, i11)};
    }

    /* JADX INFO: renamed from: j */
    private int m22612j(C1992s c1992s, C1992s c1992s2) {
        int iM9450c = (int) c1992s.m9450c();
        int iM9451d = (int) c1992s.m9451d();
        int iM9450c2 = (int) c1992s2.m9450c();
        int iMin = Math.min(this.f20128a.m12703j() - 1, (int) c1992s2.m9451d());
        int i8 = 0;
        boolean z8 = Math.abs(iMin - iM9451d) > Math.abs(iM9450c2 - iM9450c);
        if (z8) {
            iM9451d = iM9450c;
            iM9450c = iM9451d;
            iMin = iM9450c2;
            iM9450c2 = iMin;
        }
        int iAbs = Math.abs(iM9450c2 - iM9450c);
        int iAbs2 = Math.abs(iMin - iM9451d);
        int i9 = (-iAbs) / 2;
        int i10 = iM9451d < iMin ? 1 : -1;
        int i11 = iM9450c >= iM9450c2 ? -1 : 1;
        boolean zM12700g = this.f20128a.m12700g(z8 ? iM9451d : iM9450c, z8 ? iM9450c : iM9451d);
        while (iM9450c != iM9450c2) {
            boolean zM12700g2 = this.f20128a.m12700g(z8 ? iM9451d : iM9450c, z8 ? iM9450c : iM9451d);
            if (zM12700g2 != zM12700g) {
                i8++;
                zM12700g = zM12700g2;
            }
            i9 += iAbs2;
            if (i9 > 0) {
                if (iM9451d == iMin) {
                    return i8;
                }
                iM9451d += i10;
                i9 -= iAbs;
            }
            iM9450c += i11;
        }
        return i8;
    }

    /* JADX INFO: renamed from: b */
    public C2703g m22613b() throws C1986m {
        int iMax;
        C1992s[] c1992sArrM22606d = m22606d(m22605c(this.f20129b.m13416c()));
        C1992s c1992sM22604a = m22604a(c1992sArrM22606d);
        c1992sArrM22606d[3] = c1992sM22604a;
        if (c1992sM22604a == null) {
            throw C1986m.m9436a();
        }
        C1992s[] c1992sArrM22611i = m22611i(c1992sArrM22606d);
        C1992s c1992s = c1992sArrM22611i[0];
        C1992s c1992s2 = c1992sArrM22611i[1];
        C1992s c1992s3 = c1992sArrM22611i[2];
        C1992s c1992s4 = c1992sArrM22611i[3];
        int iM22612j = m22612j(c1992s, c1992s4);
        int i8 = iM22612j + 1;
        int iM22612j2 = m22612j(c1992s3, c1992s4);
        int i9 = iM22612j2 + 1;
        if ((i8 & 1) == 1) {
            i8 = iM22612j + 2;
        }
        if ((i9 & 1) == 1) {
            i9 = iM22612j2 + 2;
        }
        if (i8 * 4 >= i9 * 6 || i9 * 4 >= i8 * 6) {
            iMax = i8;
        } else {
            iMax = Math.max(i8, i9);
            i9 = iMax;
        }
        return new C2703g(m22609g(this.f20128a, c1992s, c1992s2, c1992s3, c1992s4, iMax, i9), new C1992s[]{c1992s, c1992s2, c1992s3, c1992s4});
    }
}
