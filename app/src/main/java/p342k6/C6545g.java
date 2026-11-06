package p342k6;

import java.util.Formatter;

/* JADX INFO: renamed from: k6.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C6545g {

    /* JADX INFO: renamed from: a */
    private final C6541c f28841a;

    /* JADX INFO: renamed from: b */
    private final C6542d[] f28842b;

    C6545g(C6541c c6541c) {
        this.f28841a = new C6541c(c6541c);
        this.f28842b = new C6542d[(c6541c.m31936e() - c6541c.m31938g()) + 1];
    }

    /* JADX INFO: renamed from: a */
    final C6541c m31976a() {
        return this.f28841a;
    }

    /* JADX INFO: renamed from: b */
    final C6542d m31977b(int i8) {
        return this.f28842b[m31980e(i8)];
    }

    /* JADX INFO: renamed from: c */
    final C6542d m31978c(int i8) {
        C6542d c6542d;
        C6542d c6542d2;
        C6542d c6542dM31977b = m31977b(i8);
        if (c6542dM31977b != null) {
            return c6542dM31977b;
        }
        for (int i9 = 1; i9 < 5; i9++) {
            int iM31980e = m31980e(i8) - i9;
            if (iM31980e >= 0 && (c6542d2 = this.f28842b[iM31980e]) != null) {
                return c6542d2;
            }
            int iM31980e2 = m31980e(i8) + i9;
            C6542d[] c6542dArr = this.f28842b;
            if (iM31980e2 < c6542dArr.length && (c6542d = c6542dArr[iM31980e2]) != null) {
                return c6542d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    final C6542d[] m31979d() {
        return this.f28842b;
    }

    /* JADX INFO: renamed from: e */
    final int m31980e(int i8) {
        return i8 - this.f28841a.m31938g();
    }

    /* JADX INFO: renamed from: f */
    final void m31981f(int i8, C6542d c6542d) {
        this.f28842b[m31980e(i8)] = c6542d;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i8 = 0;
            for (C6542d c6542d : this.f28842b) {
                if (c6542d == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i8));
                    i8++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i8), Integer.valueOf(c6542d.m31943c()), Integer.valueOf(c6542d.m31945e()));
                    i8++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
        } catch (Throwable th) {
            try {
                formatter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
