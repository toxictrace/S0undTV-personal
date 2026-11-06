package p135P;

import android.os.Build;
import android.view.DisplayCutout;
import p126O.AbstractC1765c;

/* JADX INFO: renamed from: P.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1924t {

    /* JADX INFO: renamed from: a */
    private final DisplayCutout f8261a;

    /* JADX INFO: renamed from: P.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static int m9233a(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        /* JADX INFO: renamed from: b */
        static int m9234b(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        /* JADX INFO: renamed from: c */
        static int m9235c(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        /* JADX INFO: renamed from: d */
        static int m9236d(DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    private C1924t(DisplayCutout displayCutout) {
        this.f8261a = displayCutout;
    }

    /* JADX INFO: renamed from: e */
    static C1924t m9228e(DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new C1924t(displayCutout);
    }

    /* JADX INFO: renamed from: a */
    public int m9229a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m9233a(this.f8261a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public int m9230b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m9234b(this.f8261a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public int m9231c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m9235c(this.f8261a);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int m9232d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.m9236d(this.f8261a);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1924t.class != obj.getClass()) {
            return false;
        }
        return AbstractC1765c.m8430a(this.f8261a, ((C1924t) obj).f8261a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f8261a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f8261a + "}";
    }
}
