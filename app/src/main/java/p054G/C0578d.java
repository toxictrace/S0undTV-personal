package p054G;

import android.graphics.Insets;
import android.graphics.Rect;

/* JADX INFO: renamed from: G.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0578d {

    /* JADX INFO: renamed from: e */
    public static final C0578d f2445e = new C0578d(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f2446a;

    /* JADX INFO: renamed from: b */
    public final int f2447b;

    /* JADX INFO: renamed from: c */
    public final int f2448c;

    /* JADX INFO: renamed from: d */
    public final int f2449d;

    /* JADX INFO: renamed from: G.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static Insets m2724a(int i8, int i9, int i10, int i11) {
            return Insets.of(i8, i9, i10, i11);
        }
    }

    private C0578d(int i8, int i9, int i10, int i11) {
        this.f2446a = i8;
        this.f2447b = i9;
        this.f2448c = i10;
        this.f2449d = i11;
    }

    /* JADX INFO: renamed from: a */
    public static C0578d m2718a(C0578d c0578d, C0578d c0578d2) {
        return m2720c(Math.max(c0578d.f2446a, c0578d2.f2446a), Math.max(c0578d.f2447b, c0578d2.f2447b), Math.max(c0578d.f2448c, c0578d2.f2448c), Math.max(c0578d.f2449d, c0578d2.f2449d));
    }

    /* JADX INFO: renamed from: b */
    public static C0578d m2719b(C0578d c0578d, C0578d c0578d2) {
        return m2720c(Math.min(c0578d.f2446a, c0578d2.f2446a), Math.min(c0578d.f2447b, c0578d2.f2447b), Math.min(c0578d.f2448c, c0578d2.f2448c), Math.min(c0578d.f2449d, c0578d2.f2449d));
    }

    /* JADX INFO: renamed from: c */
    public static C0578d m2720c(int i8, int i9, int i10, int i11) {
        return (i8 == 0 && i9 == 0 && i10 == 0 && i11 == 0) ? f2445e : new C0578d(i8, i9, i10, i11);
    }

    /* JADX INFO: renamed from: d */
    public static C0578d m2721d(Rect rect) {
        return m2720c(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: e */
    public static C0578d m2722e(Insets insets) {
        return m2720c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0578d.class != obj.getClass()) {
            return false;
        }
        C0578d c0578d = (C0578d) obj;
        return this.f2449d == c0578d.f2449d && this.f2446a == c0578d.f2446a && this.f2448c == c0578d.f2448c && this.f2447b == c0578d.f2447b;
    }

    /* JADX INFO: renamed from: f */
    public Insets m2723f() {
        return a.m2724a(this.f2446a, this.f2447b, this.f2448c, this.f2449d);
    }

    public int hashCode() {
        return (((((this.f2446a * 31) + this.f2447b) * 31) + this.f2448c) * 31) + this.f2449d;
    }

    public String toString() {
        return "Insets{left=" + this.f2446a + ", top=" + this.f2447b + ", right=" + this.f2448c + ", bottom=" + this.f2449d + '}';
    }
}
