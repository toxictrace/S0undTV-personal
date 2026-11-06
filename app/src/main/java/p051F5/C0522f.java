package p051F5;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F5.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0522f {

    /* JADX INFO: renamed from: a */
    private final EnumC0520d f2315a;

    /* JADX INFO: renamed from: b */
    private final EnumC0520d f2316b;

    /* JADX INFO: renamed from: c */
    private final double f2317c;

    public C0522f(EnumC0520d enumC0520d, EnumC0520d enumC0520d2, double d9) {
        AbstractC6232n.m31003e(enumC0520d, "performance");
        AbstractC6232n.m31003e(enumC0520d2, "crashlytics");
        this.f2315a = enumC0520d;
        this.f2316b = enumC0520d2;
        this.f2317c = d9;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC0520d m2591a() {
        return this.f2316b;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC0520d m2592b() {
        return this.f2315a;
    }

    /* JADX INFO: renamed from: c */
    public final double m2593c() {
        return this.f2317c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0522f)) {
            return false;
        }
        C0522f c0522f = (C0522f) obj;
        return this.f2315a == c0522f.f2315a && this.f2316b == c0522f.f2316b && Double.compare(this.f2317c, c0522f.f2317c) == 0;
    }

    public int hashCode() {
        return (((this.f2315a.hashCode() * 31) + this.f2316b.hashCode()) * 31) + AbstractC0521e.m2590a(this.f2317c);
    }

    public String toString() {
        return "DataCollectionStatus(performance=" + this.f2315a + ", crashlytics=" + this.f2316b + ", sessionSamplingRate=" + this.f2317c + ')';
    }
}
