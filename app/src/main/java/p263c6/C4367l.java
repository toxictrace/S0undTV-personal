package p263c6;

import p141P5.AbstractC1979f;

/* JADX INFO: renamed from: c6.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4367l {

    /* JADX INFO: renamed from: i */
    static final C4367l[] f20292i;

    /* JADX INFO: renamed from: j */
    private static C4367l[] f20293j;

    /* JADX INFO: renamed from: a */
    private final boolean f20294a;

    /* JADX INFO: renamed from: b */
    private final int f20295b;

    /* JADX INFO: renamed from: c */
    private final int f20296c;

    /* JADX INFO: renamed from: d */
    public final int f20297d;

    /* JADX INFO: renamed from: e */
    public final int f20298e;

    /* JADX INFO: renamed from: f */
    private final int f20299f;

    /* JADX INFO: renamed from: g */
    private final int f20300g;

    /* JADX INFO: renamed from: h */
    private final int f20301h;

    static {
        C4367l[] c4367lArr = {new C4367l(false, 3, 5, 8, 8, 1), new C4367l(false, 5, 7, 10, 10, 1), new C4367l(true, 5, 7, 16, 6, 1), new C4367l(false, 8, 10, 12, 12, 1), new C4367l(true, 10, 11, 14, 6, 2), new C4367l(false, 12, 12, 14, 14, 1), new C4367l(true, 16, 14, 24, 10, 1), new C4367l(false, 18, 14, 16, 16, 1), new C4367l(false, 22, 18, 18, 18, 1), new C4367l(true, 22, 18, 16, 10, 2), new C4367l(false, 30, 20, 20, 20, 1), new C4367l(true, 32, 24, 16, 14, 2), new C4367l(false, 36, 24, 22, 22, 1), new C4367l(false, 44, 28, 24, 24, 1), new C4367l(true, 49, 28, 22, 14, 2), new C4367l(false, 62, 36, 14, 14, 4), new C4367l(false, 86, 42, 16, 16, 4), new C4367l(false, 114, 48, 18, 18, 4), new C4367l(false, 144, 56, 20, 20, 4), new C4367l(false, 174, 68, 22, 22, 4), new C4367l(false, 204, 84, 24, 24, 4, 102, 42), new C4367l(false, 280, 112, 14, 14, 16, 140, 56), new C4367l(false, 368, 144, 16, 16, 16, 92, 36), new C4367l(false, 456, 192, 18, 18, 16, 114, 48), new C4367l(false, 576, 224, 20, 20, 16, 144, 56), new C4367l(false, 696, 272, 22, 22, 16, 174, 68), new C4367l(false, 816, 336, 24, 24, 16, 136, 56), new C4367l(false, 1050, 408, 18, 18, 36, 175, 68), new C4367l(false, 1304, 496, 20, 20, 36, 163, 62), new C4359d()};
        f20292i = c4367lArr;
        f20293j = c4367lArr;
    }

    public C4367l(boolean z8, int i8, int i9, int i10, int i11, int i12) {
        this(z8, i8, i9, i10, i11, i12, i8, i9);
    }

    /* JADX INFO: renamed from: e */
    private int m22923e() {
        int i8 = this.f20299f;
        int i9 = 1;
        if (i8 != 1) {
            i9 = 2;
            if (i8 != 2 && i8 != 4) {
                if (i8 == 16) {
                    return 4;
                }
                if (i8 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: k */
    private int m22924k() {
        int i8 = this.f20299f;
        if (i8 == 1 || i8 == 2) {
            return 1;
        }
        if (i8 == 4) {
            return 2;
        }
        if (i8 == 16) {
            return 4;
        }
        if (i8 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    /* JADX INFO: renamed from: l */
    public static C4367l m22925l(int i8, EnumC4368m enumC4368m, AbstractC1979f abstractC1979f, AbstractC1979f abstractC1979f2, boolean z8) {
        for (C4367l c4367l : f20293j) {
            if (!(enumC4368m == EnumC4368m.FORCE_SQUARE && c4367l.f20294a) && ((enumC4368m != EnumC4368m.FORCE_RECTANGLE || c4367l.f20294a) && i8 <= c4367l.f20295b)) {
                return c4367l;
            }
        }
        if (!z8) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i8);
    }

    /* JADX INFO: renamed from: a */
    public final int m22926a() {
        return this.f20295b;
    }

    /* JADX INFO: renamed from: b */
    public int mo22819b(int i8) {
        return this.f20300g;
    }

    /* JADX INFO: renamed from: c */
    public final int m22927c() {
        return this.f20296c;
    }

    /* JADX INFO: renamed from: d */
    public final int m22928d(int i8) {
        return this.f20301h;
    }

    /* JADX INFO: renamed from: f */
    public int mo22820f() {
        return this.f20295b / this.f20300g;
    }

    /* JADX INFO: renamed from: g */
    public final int m22929g() {
        return m22924k() * this.f20298e;
    }

    /* JADX INFO: renamed from: h */
    public final int m22930h() {
        return m22923e() * this.f20297d;
    }

    /* JADX INFO: renamed from: i */
    public final int m22931i() {
        return m22929g() + (m22924k() * 2);
    }

    /* JADX INFO: renamed from: j */
    public final int m22932j() {
        return m22930h() + (m22923e() * 2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f20294a ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f20297d);
        sb.append('x');
        sb.append(this.f20298e);
        sb.append(", symbol size ");
        sb.append(m22932j());
        sb.append('x');
        sb.append(m22931i());
        sb.append(", symbol data size ");
        sb.append(m22930h());
        sb.append('x');
        sb.append(m22929g());
        sb.append(", codewords ");
        sb.append(this.f20295b);
        sb.append('+');
        sb.append(this.f20296c);
        return sb.toString();
    }

    C4367l(boolean z8, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f20294a = z8;
        this.f20295b = i8;
        this.f20296c = i9;
        this.f20297d = i10;
        this.f20298e = i11;
        this.f20299f = i12;
        this.f20300g = i13;
        this.f20301h = i14;
    }
}
