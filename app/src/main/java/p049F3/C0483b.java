package p049F3;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0483b extends C0485d.b {

    /* JADX INFO: renamed from: r */
    public static final a f2068r = new a(null);

    /* JADX INFO: renamed from: s */
    private static final C0485d f2069s;

    /* JADX INFO: renamed from: p */
    public double f2070p;

    /* JADX INFO: renamed from: q */
    public double f2071q;

    /* JADX INFO: renamed from: F3.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C0483b m2343a(double d9, double d10) {
            C0483b c0483b = (C0483b) C0483b.f2069s.m2357e();
            c0483b.f2070p = d9;
            c0483b.f2071q = d10;
            return c0483b;
        }

        /* JADX INFO: renamed from: b */
        public final void m2344b(C0483b c0483b) {
            AbstractC6232n.m31003e(c0483b, "instance");
            C0483b.f2069s.m2358f(c0483b);
        }

        private a() {
        }
    }

    static {
        C0485d c0485dM2360a = C0485d.f2076g.m2360a(64, new C0483b(0.0d, 0.0d));
        c0485dM2360a.m2359j(0.5f);
        f2069s = c0485dM2360a;
    }

    public C0483b(double d9, double d10) {
        this.f2070p = d9;
        this.f2071q = d10;
    }

    @Override // p049F3.C0485d.b
    /* JADX INFO: renamed from: b */
    public C0485d.b mo1096b() {
        return new C0483b(0.0d, 0.0d);
    }

    public String toString() {
        return "MPPointD, x: " + this.f2070p + ", y: " + this.f2071q;
    }
}
