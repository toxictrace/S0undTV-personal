package p051F5;

import p305g7.AbstractC6232n;
import p320i2.AbstractC6323e;

/* JADX INFO: renamed from: F5.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0493D {

    /* JADX INFO: renamed from: a */
    private final String f2143a;

    /* JADX INFO: renamed from: b */
    private final int f2144b;

    /* JADX INFO: renamed from: c */
    private final int f2145c;

    /* JADX INFO: renamed from: d */
    private final boolean f2146d;

    public C0493D(String str, int i8, int i9, boolean z8) {
        AbstractC6232n.m31003e(str, "processName");
        this.f2143a = str;
        this.f2144b = i8;
        this.f2145c = i9;
        this.f2146d = z8;
    }

    /* JADX INFO: renamed from: a */
    public final int m2467a() {
        return this.f2145c;
    }

    /* JADX INFO: renamed from: b */
    public final int m2468b() {
        return this.f2144b;
    }

    /* JADX INFO: renamed from: c */
    public final String m2469c() {
        return this.f2143a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2470d() {
        return this.f2146d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0493D)) {
            return false;
        }
        C0493D c0493d = (C0493D) obj;
        return AbstractC6232n.m30999a(this.f2143a, c0493d.f2143a) && this.f2144b == c0493d.f2144b && this.f2145c == c0493d.f2145c && this.f2146d == c0493d.f2146d;
    }

    public int hashCode() {
        return (((((this.f2143a.hashCode() * 31) + this.f2144b) * 31) + this.f2145c) * 31) + AbstractC6323e.m31291a(this.f2146d);
    }

    public String toString() {
        return "ProcessDetails(processName=" + this.f2143a + ", pid=" + this.f2144b + ", importance=" + this.f2145c + ", isDefaultProcess=" + this.f2146d + ')';
    }
}
