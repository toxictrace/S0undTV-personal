package p049F3;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0484c extends C0485d.b {

    /* JADX INFO: renamed from: r */
    public static final a f2072r = new a(null);

    /* JADX INFO: renamed from: s */
    private static final C0485d f2073s;

    /* JADX INFO: renamed from: p */
    public float f2074p;

    /* JADX INFO: renamed from: q */
    public float f2075q;

    /* JADX INFO: renamed from: F3.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C0484c m2346a() {
            return (C0484c) C0484c.f2073s.m2357e();
        }

        /* JADX INFO: renamed from: b */
        public final C0484c m2347b(float f9, float f10) {
            C0484c c0484c = (C0484c) C0484c.f2073s.m2357e();
            c0484c.f2074p = f9;
            c0484c.f2075q = f10;
            return c0484c;
        }

        /* JADX INFO: renamed from: c */
        public final C0484c m2348c(C0484c c0484c) {
            AbstractC6232n.m31003e(c0484c, "copy");
            C0484c c0484c2 = (C0484c) C0484c.f2073s.m2357e();
            c0484c2.f2074p = c0484c.f2074p;
            c0484c2.f2075q = c0484c.f2075q;
            return c0484c2;
        }

        /* JADX INFO: renamed from: d */
        public final void m2349d(C0484c c0484c) {
            AbstractC6232n.m31003e(c0484c, "instance");
            C0484c.f2073s.m2358f(c0484c);
        }

        private a() {
        }
    }

    static {
        C0485d c0485dM2360a = C0485d.f2076g.m2360a(32, new C0484c(0.0f, 0.0f));
        c0485dM2360a.m2359j(0.5f);
        f2073s = c0485dM2360a;
    }

    public C0484c(float f9, float f10) {
        this.f2074p = f9;
        this.f2075q = f10;
    }

    @Override // p049F3.C0485d.b
    /* JADX INFO: renamed from: b */
    public C0485d.b mo1096b() {
        return new C0484c(0.0f, 0.0f);
    }

    public /* synthetic */ C0484c(float f9, float f10, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? 0.0f : f9, (i8 & 2) != 0 ? 0.0f : f10);
    }
}
