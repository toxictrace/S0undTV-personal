package p342k6;

import p141P5.C1986m;
import p141P5.C1992s;
import p204W5.C2698b;

/* JADX INFO: renamed from: k6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6541c {

    /* JADX INFO: renamed from: a */
    private final C2698b f28813a;

    /* JADX INFO: renamed from: b */
    private final C1992s f28814b;

    /* JADX INFO: renamed from: c */
    private final C1992s f28815c;

    /* JADX INFO: renamed from: d */
    private final C1992s f28816d;

    /* JADX INFO: renamed from: e */
    private final C1992s f28817e;

    /* JADX INFO: renamed from: f */
    private final int f28818f;

    /* JADX INFO: renamed from: g */
    private final int f28819g;

    /* JADX INFO: renamed from: h */
    private final int f28820h;

    /* JADX INFO: renamed from: i */
    private final int f28821i;

    C6541c(C2698b c2698b, C1992s c1992s, C1992s c1992s2, C1992s c1992s3, C1992s c1992s4) throws C1986m {
        boolean z8 = c1992s == null || c1992s2 == null;
        boolean z9 = c1992s3 == null || c1992s4 == null;
        if (z8 && z9) {
            throw C1986m.m9436a();
        }
        if (z8) {
            c1992s = new C1992s(0.0f, c1992s3.m9451d());
            c1992s2 = new C1992s(0.0f, c1992s4.m9451d());
        } else if (z9) {
            c1992s3 = new C1992s(c2698b.m12706p() - 1, c1992s.m9451d());
            c1992s4 = new C1992s(c2698b.m12706p() - 1, c1992s2.m9451d());
        }
        this.f28813a = c2698b;
        this.f28814b = c1992s;
        this.f28815c = c1992s2;
        this.f28816d = c1992s3;
        this.f28817e = c1992s4;
        this.f28818f = (int) Math.min(c1992s.m9450c(), c1992s2.m9450c());
        this.f28819g = (int) Math.max(c1992s3.m9450c(), c1992s4.m9450c());
        this.f28820h = (int) Math.min(c1992s.m9451d(), c1992s3.m9451d());
        this.f28821i = (int) Math.max(c1992s2.m9451d(), c1992s4.m9451d());
    }

    /* JADX INFO: renamed from: j */
    static C6541c m31931j(C6541c c6541c, C6541c c6541c2) {
        if (c6541c == null) {
            return c6541c2;
        }
        return c6541c2 == null ? c6541c : new C6541c(c6541c.f28813a, c6541c.f28814b, c6541c.f28815c, c6541c2.f28816d, c6541c2.f28817e);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX INFO: renamed from: a */
    C6541c m31932a(int i8, int i9, boolean z8) {
        C1992s c1992s;
        C1992s c1992s2;
        C1992s c1992s3;
        C1992s c1992s4;
        C1992s c1992s5;
        int iM9451d;
        C1992s c1992s6;
        C1992s c1992s7 = this.f28814b;
        C1992s c1992s8 = this.f28815c;
        C1992s c1992s9 = this.f28816d;
        C1992s c1992s10 = this.f28817e;
        if (i8 > 0) {
            C1992s c1992s11 = z8 ? c1992s7 : c1992s9;
            int iM9451d2 = ((int) c1992s11.m9451d()) - i8;
            if (iM9451d2 < 0) {
                iM9451d2 = 0;
            }
            C1992s c1992s12 = new C1992s(c1992s11.m9450c(), iM9451d2);
            if (z8) {
                c1992s = c1992s12;
            } else {
                c1992s2 = c1992s12;
                c1992s = c1992s7;
            }
            if (i9 > 0) {
                if (z8) {
                    c1992s5 = this.f28815c;
                } else {
                    c1992s5 = this.f28817e;
                }
                iM9451d = ((int) c1992s5.m9451d()) + i9;
                if (iM9451d >= this.f28813a.m12703j()) {
                    iM9451d = this.f28813a.m12703j() - 1;
                }
                c1992s6 = new C1992s(c1992s5.m9450c(), iM9451d);
                if (z8) {
                    c1992s3 = c1992s6;
                } else {
                    c1992s4 = c1992s6;
                    c1992s3 = c1992s8;
                }
                return new C6541c(this.f28813a, c1992s, c1992s3, c1992s2, c1992s4);
            }
            c1992s3 = c1992s8;
            c1992s4 = c1992s10;
            return new C6541c(this.f28813a, c1992s, c1992s3, c1992s2, c1992s4);
        }
        c1992s = c1992s7;
        c1992s2 = c1992s9;
        if (i9 > 0) {
            if (z8) {
                c1992s5 = this.f28815c;
            } else {
                c1992s5 = this.f28817e;
            }
            iM9451d = ((int) c1992s5.m9451d()) + i9;
            if (iM9451d >= this.f28813a.m12703j()) {
                iM9451d = this.f28813a.m12703j() - 1;
            }
            c1992s6 = new C1992s(c1992s5.m9450c(), iM9451d);
            if (z8) {
                c1992s3 = c1992s6;
            } else {
                c1992s4 = c1992s6;
                c1992s3 = c1992s8;
            }
            return new C6541c(this.f28813a, c1992s, c1992s3, c1992s2, c1992s4);
        }
        c1992s3 = c1992s8;
        c1992s4 = c1992s10;
        return new C6541c(this.f28813a, c1992s, c1992s3, c1992s2, c1992s4);
    }

    /* JADX INFO: renamed from: b */
    C1992s m31933b() {
        return this.f28815c;
    }

    /* JADX INFO: renamed from: c */
    C1992s m31934c() {
        return this.f28817e;
    }

    /* JADX INFO: renamed from: d */
    int m31935d() {
        return this.f28819g;
    }

    /* JADX INFO: renamed from: e */
    int m31936e() {
        return this.f28821i;
    }

    /* JADX INFO: renamed from: f */
    int m31937f() {
        return this.f28818f;
    }

    /* JADX INFO: renamed from: g */
    int m31938g() {
        return this.f28820h;
    }

    /* JADX INFO: renamed from: h */
    C1992s m31939h() {
        return this.f28814b;
    }

    /* JADX INFO: renamed from: i */
    C1992s m31940i() {
        return this.f28816d;
    }

    C6541c(C6541c c6541c) {
        this.f28813a = c6541c.f28813a;
        this.f28814b = c6541c.f28814b;
        this.f28815c = c6541c.f28815c;
        this.f28816d = c6541c.f28816d;
        this.f28817e = c6541c.f28817e;
        this.f28818f = c6541c.f28818f;
        this.f28819g = c6541c.f28819g;
        this.f28820h = c6541c.f28820h;
        this.f28821i = c6541c.f28821i;
    }
}
