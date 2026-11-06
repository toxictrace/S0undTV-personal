package p397q6;

import java.util.Map;
import p141P5.C1981h;
import p141P5.C1986m;
import p141P5.C1992s;
import p141P5.EnumC1978e;
import p141P5.InterfaceC1993t;
import p204W5.AbstractC2708l;
import p204W5.C2698b;
import p204W5.C2703g;
import p204W5.C2711o;
import p213X5.AbstractC2867a;
import p388p6.C6921j;

/* JADX INFO: renamed from: q6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6969c {

    /* JADX INFO: renamed from: a */
    private final C2698b f30642a;

    /* JADX INFO: renamed from: b */
    private InterfaceC1993t f30643b;

    public C6969c(C2698b c2698b) {
        this.f30642a = c2698b;
    }

    /* JADX INFO: renamed from: b */
    private float m33006b(C1992s c1992s, C1992s c1992s2) {
        float fM33011j = m33011j((int) c1992s.m9450c(), (int) c1992s.m9451d(), (int) c1992s2.m9450c(), (int) c1992s2.m9451d());
        float fM33011j2 = m33011j((int) c1992s2.m9450c(), (int) c1992s2.m9451d(), (int) c1992s.m9450c(), (int) c1992s.m9451d());
        if (Float.isNaN(fM33011j)) {
            return fM33011j2 / 7.0f;
        }
        return Float.isNaN(fM33011j2) ? fM33011j / 7.0f : (fM33011j + fM33011j2) / 14.0f;
    }

    /* JADX INFO: renamed from: c */
    private static int m33007c(C1992s c1992s, C1992s c1992s2, C1992s c1992s3, float f9) {
        int iM13411c = (AbstractC2867a.m13411c(C1992s.m9448b(c1992s, c1992s2) / f9) + AbstractC2867a.m13411c(C1992s.m9448b(c1992s, c1992s3) / f9)) / 2;
        int i8 = iM13411c + 7;
        int i9 = i8 & 3;
        if (i9 == 0) {
            return iM13411c + 8;
        }
        if (i9 != 2) {
            return i9 != 3 ? i8 : iM13411c + 5;
        }
        return iM13411c + 6;
    }

    /* JADX INFO: renamed from: d */
    private static C2711o m33008d(C1992s c1992s, C1992s c1992s2, C1992s c1992s3, C1992s c1992s4, int i8) {
        float fM9450c;
        float fM9451d;
        float f9;
        float f10 = i8 - 3.5f;
        if (c1992s4 != null) {
            fM9450c = c1992s4.m9450c();
            fM9451d = c1992s4.m9451d();
            f9 = f10 - 3.0f;
        } else {
            fM9450c = (c1992s2.m9450c() - c1992s.m9450c()) + c1992s3.m9450c();
            fM9451d = (c1992s2.m9451d() - c1992s.m9451d()) + c1992s3.m9451d();
            f9 = f10;
        }
        return C2711o.m12781b(3.5f, 3.5f, f10, 3.5f, f9, f9, 3.5f, f10, c1992s.m9450c(), c1992s.m9451d(), c1992s2.m9450c(), c1992s2.m9451d(), fM9450c, fM9451d, c1992s3.m9450c(), c1992s3.m9451d());
    }

    /* JADX INFO: renamed from: h */
    private static C2698b m33009h(C2698b c2698b, C2711o c2711o, int i8) {
        return AbstractC2708l.m12765b().mo12741d(c2698b, i8, i8, c2711o);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x008a A[RETURN] */
    /* JADX INFO: renamed from: i */
    private float m33010i(int i8, int i9, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = 1;
        boolean z8 = Math.abs(i11 - i9) > Math.abs(i10 - i8);
        if (z8) {
            i13 = i8;
            i12 = i9;
            i15 = i10;
            i14 = i11;
        } else {
            i12 = i8;
            i13 = i9;
            i14 = i10;
            i15 = i11;
        }
        int iAbs = Math.abs(i14 - i12);
        int iAbs2 = Math.abs(i15 - i13);
        int i18 = 2;
        int i19 = (-iAbs) / 2;
        int i20 = i12 < i14 ? 1 : -1;
        int i21 = i13 < i15 ? 1 : -1;
        int i22 = i14 + i20;
        int i23 = i12;
        int i24 = i13;
        int i25 = 0;
        while (i23 != i22) {
            boolean z9 = z8;
            if ((i25 == i17 ? i17 : 0) == this.f30642a.m12700g(z8 ? i24 : i23, z8 ? i23 : i24)) {
                if (i25 == 2) {
                    return AbstractC2867a.m13410b(i23, i24, i12, i13);
                }
                i25++;
            }
            i19 += iAbs2;
            if (i19 > 0) {
                if (i24 == i15) {
                    i16 = 2;
                    if (i25 == i16) {
                        return AbstractC2867a.m13410b(i22, i15, i12, i13);
                    }
                    return Float.NaN;
                }
                i24 += i21;
                i19 -= iAbs;
            }
            i23 += i20;
            iAbs = iAbs;
            z8 = z9;
            i17 = 1;
            i18 = 2;
        }
        i16 = i18;
        if (i25 == i16) {
            return AbstractC2867a.m13410b(i22, i15, i12, i13);
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: j */
    private float m33011j(int i8, int i9, int i10, int i11) {
        float fM12706p;
        float fM12703j;
        float fM33010i = m33010i(i8, i9, i10, i11);
        int iM12706p = i8 - (i10 - i8);
        int iM12703j = 0;
        if (iM12706p < 0) {
            fM12706p = i8 / (i8 - iM12706p);
            iM12706p = 0;
        } else if (iM12706p >= this.f30642a.m12706p()) {
            fM12706p = ((this.f30642a.m12706p() - 1) - i8) / (iM12706p - i8);
            iM12706p = this.f30642a.m12706p() - 1;
        } else {
            fM12706p = 1.0f;
        }
        float f9 = i9;
        int i12 = (int) (f9 - ((i11 - i9) * fM12706p));
        if (i12 < 0) {
            fM12703j = f9 / (i9 - i12);
        } else if (i12 >= this.f30642a.m12703j()) {
            fM12703j = ((this.f30642a.m12703j() - 1) - i9) / (i12 - i9);
            iM12703j = this.f30642a.m12703j() - 1;
        } else {
            iM12703j = i12;
            fM12703j = 1.0f;
        }
        return (fM33010i + m33010i(i8, i9, (int) (i8 + ((iM12706p - i8) * fM12703j)), iM12703j)) - 1.0f;
    }

    /* JADX INFO: renamed from: a */
    protected final float m33012a(C1992s c1992s, C1992s c1992s2, C1992s c1992s3) {
        return (m33006b(c1992s, c1992s2) + m33006b(c1992s, c1992s3)) / 2.0f;
    }

    /* JADX INFO: renamed from: e */
    public final C2703g m33013e(Map map) {
        this.f30643b = map == null ? null : (InterfaceC1993t) map.get(EnumC1978e.NEED_RESULT_POINT_CALLBACK);
        return m33015g(new C6971e(this.f30642a, this.f30643b).m33033g(map));
    }

    /* JADX INFO: renamed from: f */
    protected final C6967a m33014f(float f9, int i8, int i9, float f10) throws C1986m {
        int i10 = (int) (f10 * f9);
        int iMax = Math.max(0, i8 - i10);
        int iMin = Math.min(this.f30642a.m12706p() - 1, i8 + i10) - iMax;
        float f11 = 3.0f * f9;
        if (iMin < f11) {
            throw C1986m.m9436a();
        }
        int iMax2 = Math.max(0, i9 - i10);
        int iMin2 = Math.min(this.f30642a.m12703j() - 1, i9 + i10) - iMax2;
        if (iMin2 >= f11) {
            return new C6968b(this.f30642a, iMax, iMax2, iMin, iMin2, f9, this.f30643b).m33005c();
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: g */
    protected final C2703g m33015g(C6972f c6972f) throws C1986m, C1981h {
        C6967a c6967aM33014f;
        C6970d c6970dM33037b = c6972f.m33037b();
        C6970d c6970dM33038c = c6972f.m33038c();
        C6970d c6970dM33036a = c6972f.m33036a();
        float fM33012a = m33012a(c6970dM33037b, c6970dM33038c, c6970dM33036a);
        if (fM33012a < 1.0f) {
            throw C1986m.m9436a();
        }
        int iM33007c = m33007c(c6970dM33037b, c6970dM33038c, c6970dM33036a, fM33012a);
        C6921j c6921jM32847g = C6921j.m32847g(iM33007c);
        int iM32851e = c6921jM32847g.m32851e() - 7;
        if (c6921jM32847g.m32850d().length <= 0) {
            c6967aM33014f = null;
            break;
        }
        float fM9450c = (c6970dM33038c.m9450c() - c6970dM33037b.m9450c()) + c6970dM33036a.m9450c();
        float fM9451d = (c6970dM33038c.m9451d() - c6970dM33037b.m9451d()) + c6970dM33036a.m9451d();
        float f9 = 1.0f - (3.0f / iM32851e);
        int iM9450c = (int) (c6970dM33037b.m9450c() + ((fM9450c - c6970dM33037b.m9450c()) * f9));
        int iM9451d = (int) (c6970dM33037b.m9451d() + (f9 * (fM9451d - c6970dM33037b.m9451d())));
        int i8 = 4;
        while (true) {
            if (i8 > 16) {
                c6967aM33014f = null;
                break;
            }
            try {
                c6967aM33014f = m33014f(fM33012a, iM9450c, iM9451d, i8);
                break;
            } catch (C1986m unused) {
                i8 <<= 1;
            }
        }
        return new C2703g(m33009h(this.f30642a, m33008d(c6970dM33037b, c6970dM33038c, c6970dM33036a, c6967aM33014f, iM33007c), iM33007c), c6967aM33014f == null ? new C1992s[]{c6970dM33036a, c6970dM33037b, c6970dM33038c} : new C1992s[]{c6970dM33036a, c6970dM33037b, c6970dM33038c, c6967aM33014f});
    }
}
