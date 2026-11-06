package p049F3;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0482a extends C0485d.b {

    /* JADX INFO: renamed from: r */
    public static final a f2064r = new a(null);

    /* JADX INFO: renamed from: s */
    private static final C0485d f2065s;

    /* JADX INFO: renamed from: p */
    public float f2066p;

    /* JADX INFO: renamed from: q */
    public float f2067q;

    /* JADX INFO: renamed from: F3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C0482a m2340a(float f9, float f10) {
            C0482a c0482a = (C0482a) C0482a.f2065s.m2357e();
            c0482a.f2066p = f9;
            c0482a.f2067q = f10;
            return c0482a;
        }

        /* JADX INFO: renamed from: b */
        public final void m2341b(C0482a c0482a) {
            AbstractC6232n.m31003e(c0482a, "instance");
            C0482a.f2065s.m2358f(c0482a);
        }

        private a() {
        }
    }

    static {
        C0485d c0485dM2360a = C0485d.f2076g.m2360a(256, new C0482a(0.0f, 0.0f));
        c0485dM2360a.m2359j(0.5f);
        f2065s = c0485dM2360a;
    }

    public C0482a(float f9, float f10) {
        this.f2066p = f9;
        this.f2067q = f10;
    }

    @Override // p049F3.C0485d.b
    /* JADX INFO: renamed from: b */
    public C0485d.b mo1096b() {
        return new C0482a(0.0f, 0.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0482a)) {
            return false;
        }
        C0482a c0482a = (C0482a) obj;
        return this.f2066p == c0482a.f2066p && this.f2067q == c0482a.f2067q;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f2066p) ^ Float.floatToIntBits(this.f2067q);
    }

    public String toString() {
        return this.f2066p + "x" + this.f2067q;
    }
}
