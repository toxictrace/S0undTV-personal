package p241a6;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import p141P5.C1981h;

/* JADX INFO: renamed from: a6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3285e {

    /* JADX INFO: renamed from: h */
    private static final C3285e[] f13268h = m14706a();

    /* JADX INFO: renamed from: a */
    private final int f13269a;

    /* JADX INFO: renamed from: b */
    private final int f13270b;

    /* JADX INFO: renamed from: c */
    private final int f13271c;

    /* JADX INFO: renamed from: d */
    private final int f13272d;

    /* JADX INFO: renamed from: e */
    private final int f13273e;

    /* JADX INFO: renamed from: f */
    private final c f13274f;

    /* JADX INFO: renamed from: g */
    private final int f13275g;

    /* JADX INFO: renamed from: a6.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b {

        /* JADX INFO: renamed from: a */
        private final int f13276a;

        /* JADX INFO: renamed from: b */
        private final int f13277b;

        /* JADX INFO: renamed from: a */
        int m14715a() {
            return this.f13276a;
        }

        /* JADX INFO: renamed from: b */
        int m14716b() {
            return this.f13277b;
        }

        private b(int i8, int i9) {
            this.f13276a = i8;
            this.f13277b = i9;
        }
    }

    private C3285e(int i8, int i9, int i10, int i11, int i12, c cVar) {
        this.f13269a = i8;
        this.f13270b = i9;
        this.f13271c = i10;
        this.f13272d = i11;
        this.f13273e = i12;
        this.f13274f = cVar;
        int iM14718b = cVar.m14718b();
        int iM14715a = 0;
        for (b bVar : cVar.m14717a()) {
            iM14715a += bVar.m14715a() * (bVar.m14716b() + iM14718b);
        }
        this.f13275g = iM14715a;
    }

    /* JADX INFO: renamed from: a */
    private static C3285e[] m14706a() {
        int i8 = 1;
        int i9 = 5;
        C3285e c3285e = new C3285e(1, 10, 10, 8, 8, new c(i9, new b(i8, 3)));
        C3285e c3285e2 = new C3285e(2, 12, 12, 10, 10, new c(7, new b(i8, i9)));
        C3285e c3285e3 = new C3285e(3, 14, 14, 12, 12, new c(10, new b(i8, 8)));
        int i10 = 12;
        C3285e c3285e4 = new C3285e(4, 16, 16, 14, 14, new c(i10, new b(i8, i10)));
        int i11 = 18;
        C3285e c3285e5 = new C3285e(5, 18, 18, 16, 16, new c(14, new b(i8, i11)));
        C3285e c3285e6 = new C3285e(6, 20, 20, 18, 18, new c(i11, new b(i8, 22)));
        C3285e c3285e7 = new C3285e(7, 22, 22, 20, 20, new c(20, new b(i8, 30)));
        int i12 = 36;
        C3285e c3285e8 = new C3285e(8, 24, 24, 22, 22, new c(24, new b(i8, i12)));
        C3285e c3285e9 = new C3285e(9, 26, 26, 24, 24, new c(28, new b(i8, 44)));
        C3285e c3285e10 = new C3285e(10, 32, 32, 14, 14, new c(i12, new b(i8, 62)));
        int i13 = 42;
        C3285e c3285e11 = new C3285e(11, 36, 36, 16, 16, new c(i13, new b(i8, 86)));
        int i14 = 114;
        int i15 = 48;
        C3285e c3285e12 = new C3285e(12, 40, 40, 18, 18, new c(i15, new b(i8, i14)));
        int i16 = 144;
        int i17 = 56;
        C3285e c3285e13 = new C3285e(13, 44, 44, 20, 20, new c(i17, new b(i8, i16)));
        C3285e c3285e14 = new C3285e(14, 48, 48, 22, 22, new c(68, new b(i8, 174)));
        int i18 = 2;
        C3285e c3285e15 = new C3285e(15, 52, 52, 24, 24, new c(i13, new b(i18, 102)));
        C3285e c3285e16 = new C3285e(16, 64, 64, 14, 14, new c(i17, new b(i18, 140)));
        int i19 = 4;
        C3285e c3285e17 = new C3285e(17, 72, 72, 16, 16, new c(i12, new b(i19, 92)));
        C3285e c3285e18 = new C3285e(18, 80, 80, 18, 18, new c(i15, new b(i19, i14)));
        C3285e c3285e19 = new C3285e(19, 88, 88, 20, 20, new c(i17, new b(i19, i16)));
        C3285e c3285e20 = new C3285e(20, 96, 96, 22, 22, new c(68, new b(i19, 174)));
        int i20 = 6;
        C3285e c3285e21 = new C3285e(21, 104, 104, 24, 24, new c(i17, new b(i20, 136)));
        C3285e c3285e22 = new C3285e(22, 120, 120, 18, 18, new c(68, new b(i20, 175)));
        C3285e c3285e23 = new C3285e(23, 132, 132, 20, 20, new c(62, new b(8, 163)));
        C3285e c3285e24 = new C3285e(24, 144, 144, 22, 22, new c(62, new b(8, 156), new b(i18, ModuleDescriptor.MODULE_VERSION)));
        int i21 = 1;
        C3285e c3285e25 = new C3285e(25, 8, 18, 6, 16, new c(7, new b(i21, 5)));
        C3285e c3285e26 = new C3285e(26, 8, 32, 6, 14, new c(11, new b(i21, 10)));
        int i22 = 1;
        C3285e c3285e27 = new C3285e(27, 12, 26, 10, 24, new c(14, new b(i22, 16)));
        C3285e c3285e28 = new C3285e(28, 12, 36, 10, 16, new c(18, new b(i22, 22)));
        int i23 = 32;
        C3285e c3285e29 = new C3285e(29, 16, 36, 14, 16, new c(24, new b(1, i23)));
        int i24 = 1;
        C3285e c3285e30 = new C3285e(30, 16, 48, 14, 22, new c(28, new b(i24, 49)));
        C3285e c3285e31 = new C3285e(31, 8, 48, 6, 22, new c(15, new b(i24, 18)));
        int i25 = 1;
        C3285e c3285e32 = new C3285e(32, 8, 64, 6, 14, new c(18, new b(i25, 24)));
        C3285e c3285e33 = new C3285e(33, 8, 80, 6, 18, new c(22, new b(i25, i23)));
        int i26 = 38;
        int i27 = 1;
        return new C3285e[]{c3285e, c3285e2, c3285e3, c3285e4, c3285e5, c3285e6, c3285e7, c3285e8, c3285e9, c3285e10, c3285e11, c3285e12, c3285e13, c3285e14, c3285e15, c3285e16, c3285e17, c3285e18, c3285e19, c3285e20, c3285e21, c3285e22, c3285e23, c3285e24, c3285e25, c3285e26, c3285e27, c3285e28, c3285e29, c3285e30, c3285e31, c3285e32, c3285e33, new C3285e(34, 8, 96, 6, 22, new c(28, new b(1, i26))), new C3285e(35, 8, 120, 6, 18, new c(i23, new b(1, 49))), new C3285e(36, 8, 144, 6, 22, new c(i12, new b(1, 63))), new C3285e(37, 12, 64, 10, 14, new c(27, new b(1, 43))), new C3285e(38, 12, 88, 10, 20, new c(i12, new b(i27, 64))), new C3285e(39, 16, 64, 14, 14, new c(i12, new b(i27, 62))), new C3285e(40, 20, 36, 18, 16, new c(28, new b(i27, 44))), new C3285e(41, 20, 44, 18, 20, new c(34, new b(i27, i17))), new C3285e(42, 20, 64, 18, 14, new c(42, new b(1, 84))), new C3285e(43, 22, 48, 20, 22, new c(i26, new b(1, 72))), new C3285e(44, 24, 48, 22, 22, new c(41, new b(1, 80))), new C3285e(45, 24, 64, 22, 14, new c(46, new b(1, 108))), new C3285e(46, 26, 40, 24, 18, new c(i26, new b(1, 70))), new C3285e(47, 26, 48, 24, 22, new c(42, new b(1, 90))), new C3285e(48, 26, 64, 24, 14, new c(50, new b(1, 118)))};
    }

    /* JADX INFO: renamed from: h */
    public static C3285e m14707h(int i8, int i9) throws C1981h {
        if ((i8 & 1) != 0 || (i9 & 1) != 0) {
            throw C1981h.m9421a();
        }
        for (C3285e c3285e : f13268h) {
            if (c3285e.f13270b == i8 && c3285e.f13271c == i9) {
                return c3285e;
            }
        }
        throw C1981h.m9421a();
    }

    /* JADX INFO: renamed from: b */
    public int m14708b() {
        return this.f13273e;
    }

    /* JADX INFO: renamed from: c */
    public int m14709c() {
        return this.f13272d;
    }

    /* JADX INFO: renamed from: d */
    c m14710d() {
        return this.f13274f;
    }

    /* JADX INFO: renamed from: e */
    public int m14711e() {
        return this.f13271c;
    }

    /* JADX INFO: renamed from: f */
    public int m14712f() {
        return this.f13270b;
    }

    /* JADX INFO: renamed from: g */
    public int m14713g() {
        return this.f13275g;
    }

    /* JADX INFO: renamed from: i */
    public int m14714i() {
        return this.f13269a;
    }

    public String toString() {
        return String.valueOf(this.f13269a);
    }

    /* JADX INFO: renamed from: a6.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c {

        /* JADX INFO: renamed from: a */
        private final int f13278a;

        /* JADX INFO: renamed from: b */
        private final b[] f13279b;

        /* JADX INFO: renamed from: a */
        b[] m14717a() {
            return this.f13279b;
        }

        /* JADX INFO: renamed from: b */
        int m14718b() {
            return this.f13278a;
        }

        private c(int i8, b bVar) {
            this.f13278a = i8;
            this.f13279b = new b[]{bVar};
        }

        private c(int i8, b bVar, b bVar2) {
            this.f13278a = i8;
            this.f13279b = new b[]{bVar, bVar2};
        }
    }
}
