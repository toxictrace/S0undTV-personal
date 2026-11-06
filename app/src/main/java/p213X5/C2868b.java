package p213X5;

import p141P5.C1986m;
import p141P5.C1992s;
import p204W5.C2698b;

/* JADX INFO: renamed from: X5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2868b {

    /* JADX INFO: renamed from: a */
    private final C2698b f11917a;

    /* JADX INFO: renamed from: b */
    private final int f11918b;

    /* JADX INFO: renamed from: c */
    private final int f11919c;

    /* JADX INFO: renamed from: d */
    private final int f11920d;

    /* JADX INFO: renamed from: e */
    private final int f11921e;

    /* JADX INFO: renamed from: f */
    private final int f11922f;

    /* JADX INFO: renamed from: g */
    private final int f11923g;

    public C2868b(C2698b c2698b) {
        this(c2698b, 10, c2698b.m12706p() / 2, c2698b.m12703j() / 2);
    }

    /* JADX INFO: renamed from: a */
    private C1992s[] m13413a(C1992s c1992s, C1992s c1992s2, C1992s c1992s3, C1992s c1992s4) {
        float fM9450c = c1992s.m9450c();
        float fM9451d = c1992s.m9451d();
        float fM9450c2 = c1992s2.m9450c();
        float fM9451d2 = c1992s2.m9451d();
        float fM9450c3 = c1992s3.m9450c();
        float fM9451d3 = c1992s3.m9451d();
        float fM9450c4 = c1992s4.m9450c();
        float fM9451d4 = c1992s4.m9451d();
        return fM9450c < ((float) this.f11919c) / 2.0f ? new C1992s[]{new C1992s(fM9450c4 - 1.0f, fM9451d4 + 1.0f), new C1992s(fM9450c2 + 1.0f, fM9451d2 + 1.0f), new C1992s(fM9450c3 - 1.0f, fM9451d3 - 1.0f), new C1992s(fM9450c + 1.0f, fM9451d - 1.0f)} : new C1992s[]{new C1992s(fM9450c4 + 1.0f, fM9451d4 + 1.0f), new C1992s(fM9450c2 + 1.0f, fM9451d2 - 1.0f), new C1992s(fM9450c3 - 1.0f, fM9451d3 + 1.0f), new C1992s(fM9450c - 1.0f, fM9451d - 1.0f)};
    }

    /* JADX INFO: renamed from: b */
    private boolean m13414b(int i8, int i9, int i10, boolean z8) {
        if (z8) {
            while (i8 <= i9) {
                if (this.f11917a.m12700g(i8, i10)) {
                    return true;
                }
                i8++;
            }
            return false;
        }
        while (i8 <= i9) {
            if (this.f11917a.m12700g(i10, i8)) {
                return true;
            }
            i8++;
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private C1992s m13415d(float f9, float f10, float f11, float f12) {
        int iM13411c = AbstractC2867a.m13411c(AbstractC2867a.m13409a(f9, f10, f11, f12));
        float f13 = iM13411c;
        float f14 = (f11 - f9) / f13;
        float f15 = (f12 - f10) / f13;
        for (int i8 = 0; i8 < iM13411c; i8++) {
            float f16 = i8;
            int iM13411c2 = AbstractC2867a.m13411c((f16 * f14) + f9);
            int iM13411c3 = AbstractC2867a.m13411c((f16 * f15) + f10);
            if (this.f11917a.m12700g(iM13411c2, iM13411c3)) {
                return new C1992s(iM13411c2, iM13411c3);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public C1992s[] m13416c() throws C1986m {
        int i8 = this.f11920d;
        int i9 = this.f11921e;
        int i10 = this.f11923g;
        int i11 = this.f11922f;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = true;
        while (z13) {
            boolean z14 = false;
            boolean zM13414b = true;
            while (true) {
                if ((!zM13414b && z9) || i9 >= this.f11919c) {
                    break;
                }
                zM13414b = m13414b(i10, i11, i9, false);
                if (zM13414b) {
                    i9++;
                    z9 = true;
                    z14 = true;
                } else if (!z9) {
                    i9++;
                }
            }
            if (i9 < this.f11919c) {
                boolean zM13414b2 = true;
                while (true) {
                    if ((!zM13414b2 && z10) || i11 >= this.f11918b) {
                        break;
                    }
                    zM13414b2 = m13414b(i8, i9, i11, true);
                    if (zM13414b2) {
                        i11++;
                        z10 = true;
                        z14 = true;
                    } else if (!z10) {
                        i11++;
                    }
                }
                if (i11 < this.f11918b) {
                    boolean zM13414b3 = true;
                    while (true) {
                        if ((!zM13414b3 && z11) || i8 < 0) {
                            break;
                        }
                        zM13414b3 = m13414b(i10, i11, i8, false);
                        if (zM13414b3) {
                            i8--;
                            z11 = true;
                            z14 = true;
                        } else if (!z11) {
                            i8--;
                        }
                    }
                    if (i8 >= 0) {
                        z13 = z14;
                        boolean zM13414b4 = true;
                        while (true) {
                            if ((!zM13414b4 && z12) || i10 < 0) {
                                break;
                            }
                            zM13414b4 = m13414b(i8, i9, i10, true);
                            if (zM13414b4) {
                                i10--;
                                z13 = true;
                                z12 = true;
                            } else if (!z12) {
                                i10--;
                            }
                        }
                        if (i10 < 0) {
                        }
                    }
                }
            }
            z8 = true;
            break;
        }
        if (z8) {
            throw C1986m.m9436a();
        }
        int i12 = i9 - i8;
        C1992s c1992sM13415d = null;
        C1992s c1992sM13415d2 = null;
        for (int i13 = 1; c1992sM13415d2 == null && i13 < i12; i13++) {
            c1992sM13415d2 = m13415d(i8, i11 - i13, i8 + i13, i11);
        }
        if (c1992sM13415d2 == null) {
            throw C1986m.m9436a();
        }
        C1992s c1992sM13415d3 = null;
        for (int i14 = 1; c1992sM13415d3 == null && i14 < i12; i14++) {
            c1992sM13415d3 = m13415d(i8, i10 + i14, i8 + i14, i10);
        }
        if (c1992sM13415d3 == null) {
            throw C1986m.m9436a();
        }
        C1992s c1992sM13415d4 = null;
        for (int i15 = 1; c1992sM13415d4 == null && i15 < i12; i15++) {
            c1992sM13415d4 = m13415d(i9, i10 + i15, i9 - i15, i10);
        }
        if (c1992sM13415d4 == null) {
            throw C1986m.m9436a();
        }
        for (int i16 = 1; c1992sM13415d == null && i16 < i12; i16++) {
            c1992sM13415d = m13415d(i9, i11 - i16, i9 - i16, i11);
        }
        if (c1992sM13415d != null) {
            return m13413a(c1992sM13415d, c1992sM13415d2, c1992sM13415d4, c1992sM13415d3);
        }
        throw C1986m.m9436a();
    }

    public C2868b(C2698b c2698b, int i8, int i9, int i10) throws C1986m {
        this.f11917a = c2698b;
        int iM12703j = c2698b.m12703j();
        this.f11918b = iM12703j;
        int iM12706p = c2698b.m12706p();
        this.f11919c = iM12706p;
        int i11 = i8 / 2;
        int i12 = i9 - i11;
        this.f11920d = i12;
        int i13 = i9 + i11;
        this.f11921e = i13;
        int i14 = i10 - i11;
        this.f11923g = i14;
        int i15 = i10 + i11;
        this.f11922f = i15;
        if (i14 < 0 || i12 < 0 || i15 >= iM12703j || i13 >= iM12706p) {
            throw C1986m.m9436a();
        }
    }
}
