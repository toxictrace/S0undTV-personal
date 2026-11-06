package p135P;

import android.graphics.Point;
import android.view.RoundedCorner;

/* JADX INFO: renamed from: P.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1859O {

    /* JADX INFO: renamed from: a */
    private final int f8139a;

    /* JADX INFO: renamed from: b */
    private final int f8140b;

    /* JADX INFO: renamed from: c */
    private final Point f8141c;

    public C1859O(int i8, int i9, int i10, int i11) {
        this.f8139a = i8;
        this.f8140b = i9;
        this.f8141c = new Point(i10, i11);
    }

    /* JADX INFO: renamed from: a */
    private String m8909a(int i8) {
        if (i8 == 0) {
            return "TopLeft";
        }
        if (i8 == 1) {
            return "TopRight";
        }
        if (i8 != 2) {
            return i8 != 3 ? "Invalid" : "BottomLeft";
        }
        return "BottomRight";
    }

    /* JADX INFO: renamed from: c */
    private static int m8910c(int i8) {
        if (i8 == 0) {
            return 0;
        }
        int i9 = 1;
        if (i8 != 1) {
            i9 = 2;
            if (i8 != 2) {
                if (i8 == 3) {
                    return 3;
                }
                throw new IllegalArgumentException("Invalid position: " + i8);
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: d */
    static C1859O m8911d(RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            return new C1859O(m8910c(roundedCorner.getPosition()), roundedCorner.getRadius(), roundedCorner.getCenter());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public int m8912b() {
        return this.f8140b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1859O) {
            C1859O c1859o = (C1859O) obj;
            if (this.f8139a == c1859o.f8139a && this.f8140b == c1859o.f8140b && this.f8141c.equals(c1859o.f8141c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f8139a * 31) + this.f8140b) * 31) + this.f8141c.hashCode();
    }

    public String toString() {
        return "RoundedCornerCompat{position=" + m8909a(this.f8139a) + ", radius=" + this.f8140b + ", center=" + this.f8141c + '}';
    }

    private C1859O(int i8, int i9, Point point) {
        this(i8, i9, point.x, point.y);
    }
}
