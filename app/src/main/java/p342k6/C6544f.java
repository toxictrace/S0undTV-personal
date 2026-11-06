package p342k6;

import java.util.Formatter;

/* JADX INFO: renamed from: k6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6544f {

    /* JADX INFO: renamed from: a */
    private final C6539a f28837a;

    /* JADX INFO: renamed from: b */
    private final C6545g[] f28838b;

    /* JADX INFO: renamed from: c */
    private C6541c f28839c;

    /* JADX INFO: renamed from: d */
    private final int f28840d;

    C6544f(C6539a c6539a, C6541c c6541c) {
        this.f28837a = c6539a;
        int iM31924a = c6539a.m31924a();
        this.f28840d = iM31924a;
        this.f28839c = c6541c;
        this.f28838b = new C6545g[iM31924a + 2];
    }

    /* JADX INFO: renamed from: a */
    private void m31959a(C6545g c6545g) {
        if (c6545g != null) {
            ((C6546h) c6545g).m31985g(this.f28837a);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m31960b(C6542d c6542d, C6542d c6542d2) {
        if (c6542d2 == null || !c6542d2.m31947g() || c6542d2.m31941a() != c6542d.m31941a()) {
            return false;
        }
        c6542d.m31949i(c6542d2.m31943c());
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static int m31961c(int i8, int i9, C6542d c6542d) {
        if (c6542d == null || c6542d.m31947g()) {
            return i9;
        }
        if (!c6542d.m31948h(i8)) {
            return i9 + 1;
        }
        c6542d.m31949i(i8);
        return 0;
    }

    /* JADX INFO: renamed from: d */
    private int m31962d() {
        int iM31964f = m31964f();
        if (iM31964f == 0) {
            return 0;
        }
        for (int i8 = 1; i8 < this.f28840d + 1; i8++) {
            C6542d[] c6542dArrM31979d = this.f28838b[i8].m31979d();
            for (int i9 = 0; i9 < c6542dArrM31979d.length; i9++) {
                C6542d c6542d = c6542dArrM31979d[i9];
                if (c6542d != null && !c6542d.m31947g()) {
                    m31963e(i8, i9, c6542dArrM31979d);
                }
            }
        }
        return iM31964f;
    }

    /* JADX INFO: renamed from: e */
    private void m31963e(int i8, int i9, C6542d[] c6542dArr) {
        C6542d c6542d = c6542dArr[i9];
        C6542d[] c6542dArrM31979d = this.f28838b[i8 - 1].m31979d();
        C6545g c6545g = this.f28838b[i8 + 1];
        C6542d[] c6542dArrM31979d2 = c6545g != null ? c6545g.m31979d() : c6542dArrM31979d;
        C6542d[] c6542dArr2 = new C6542d[14];
        c6542dArr2[2] = c6542dArrM31979d[i9];
        c6542dArr2[3] = c6542dArrM31979d2[i9];
        if (i9 > 0) {
            int i10 = i9 - 1;
            c6542dArr2[0] = c6542dArr[i10];
            c6542dArr2[4] = c6542dArrM31979d[i10];
            c6542dArr2[5] = c6542dArrM31979d2[i10];
        }
        if (i9 > 1) {
            int i11 = i9 - 2;
            c6542dArr2[8] = c6542dArr[i11];
            c6542dArr2[10] = c6542dArrM31979d[i11];
            c6542dArr2[11] = c6542dArrM31979d2[i11];
        }
        if (i9 < c6542dArr.length - 1) {
            int i12 = i9 + 1;
            c6542dArr2[1] = c6542dArr[i12];
            c6542dArr2[6] = c6542dArrM31979d[i12];
            c6542dArr2[7] = c6542dArrM31979d2[i12];
        }
        if (i9 < c6542dArr.length - 2) {
            int i13 = i9 + 2;
            c6542dArr2[9] = c6542dArr[i13];
            c6542dArr2[12] = c6542dArrM31979d[i13];
            c6542dArr2[13] = c6542dArrM31979d2[i13];
        }
        for (int i14 = 0; i14 < 14 && !m31960b(c6542d, c6542dArr2[i14]); i14++) {
        }
    }

    /* JADX INFO: renamed from: f */
    private int m31964f() {
        m31965g();
        return m31966h() + m31967i();
    }

    /* JADX INFO: renamed from: g */
    private void m31965g() {
        C6545g[] c6545gArr = this.f28838b;
        C6545g c6545g = c6545gArr[0];
        if (c6545g == null || c6545gArr[this.f28840d + 1] == null) {
            return;
        }
        C6542d[] c6542dArrM31979d = c6545g.m31979d();
        C6542d[] c6542dArrM31979d2 = this.f28838b[this.f28840d + 1].m31979d();
        for (int i8 = 0; i8 < c6542dArrM31979d.length; i8++) {
            C6542d c6542d = c6542dArrM31979d[i8];
            if (c6542d != null && c6542dArrM31979d2[i8] != null && c6542d.m31943c() == c6542dArrM31979d2[i8].m31943c()) {
                for (int i9 = 1; i9 <= this.f28840d; i9++) {
                    C6542d c6542d2 = this.f28838b[i9].m31979d()[i8];
                    if (c6542d2 != null) {
                        c6542d2.m31949i(c6542dArrM31979d[i8].m31943c());
                        if (!c6542d2.m31947g()) {
                            this.f28838b[i9].m31979d()[i8] = null;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private int m31966h() {
        C6545g c6545g = this.f28838b[0];
        if (c6545g == null) {
            return 0;
        }
        C6542d[] c6542dArrM31979d = c6545g.m31979d();
        int i8 = 0;
        for (int i9 = 0; i9 < c6542dArrM31979d.length; i9++) {
            C6542d c6542d = c6542dArrM31979d[i9];
            if (c6542d != null) {
                int iM31943c = c6542d.m31943c();
                int iM31961c = 0;
                for (int i10 = 1; i10 < this.f28840d + 1 && iM31961c < 2; i10++) {
                    C6542d c6542d2 = this.f28838b[i10].m31979d()[i9];
                    if (c6542d2 != null) {
                        iM31961c = m31961c(iM31943c, iM31961c, c6542d2);
                        if (!c6542d2.m31947g()) {
                            i8++;
                        }
                    }
                }
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: i */
    private int m31967i() {
        C6545g[] c6545gArr = this.f28838b;
        int i8 = this.f28840d;
        if (c6545gArr[i8 + 1] == null) {
            return 0;
        }
        C6542d[] c6542dArrM31979d = c6545gArr[i8 + 1].m31979d();
        int i9 = 0;
        for (int i10 = 0; i10 < c6542dArrM31979d.length; i10++) {
            C6542d c6542d = c6542dArrM31979d[i10];
            if (c6542d != null) {
                int iM31943c = c6542d.m31943c();
                int iM31961c = 0;
                for (int i11 = this.f28840d + 1; i11 > 0 && iM31961c < 2; i11--) {
                    C6542d c6542d2 = this.f28838b[i11].m31979d()[i10];
                    if (c6542d2 != null) {
                        iM31961c = m31961c(iM31943c, iM31961c, c6542d2);
                        if (!c6542d2.m31947g()) {
                            i9++;
                        }
                    }
                }
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: j */
    int m31968j() {
        return this.f28840d;
    }

    /* JADX INFO: renamed from: k */
    int m31969k() {
        return this.f28837a.m31925b();
    }

    /* JADX INFO: renamed from: l */
    int m31970l() {
        return this.f28837a.m31926c();
    }

    /* JADX INFO: renamed from: m */
    C6541c m31971m() {
        return this.f28839c;
    }

    /* JADX INFO: renamed from: n */
    C6545g m31972n(int i8) {
        return this.f28838b[i8];
    }

    /* JADX INFO: renamed from: o */
    C6545g[] m31973o() {
        m31959a(this.f28838b[0]);
        m31959a(this.f28838b[this.f28840d + 1]);
        int i8 = 928;
        while (true) {
            int iM31962d = m31962d();
            if (iM31962d <= 0 || iM31962d >= i8) {
                break;
            }
            i8 = iM31962d;
        }
        return this.f28838b;
    }

    /* JADX INFO: renamed from: p */
    void m31974p(C6541c c6541c) {
        this.f28839c = c6541c;
    }

    /* JADX INFO: renamed from: q */
    void m31975q(int i8, C6545g c6545g) {
        this.f28838b[i8] = c6545g;
    }

    public String toString() {
        C6545g[] c6545gArr = this.f28838b;
        C6545g c6545g = c6545gArr[0];
        if (c6545g == null) {
            c6545g = c6545gArr[this.f28840d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i8 = 0; i8 < c6545g.m31979d().length; i8++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i8));
                for (int i9 = 0; i9 < this.f28840d + 2; i9++) {
                    C6545g c6545g2 = this.f28838b[i9];
                    if (c6545g2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        C6542d c6542d = c6545g2.m31979d()[i8];
                        if (c6542d == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(c6542d.m31943c()), Integer.valueOf(c6542d.m31945e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    formatter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }
}
