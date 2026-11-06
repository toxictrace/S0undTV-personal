package p238a3;

import p156R2.C2255h;

/* JADX INFO: renamed from: a3.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3199p {

    /* JADX INFO: renamed from: a */
    public static final AbstractC3199p f13042a = new a();

    /* JADX INFO: renamed from: b */
    public static final AbstractC3199p f13043b = new b();

    /* JADX INFO: renamed from: c */
    public static final AbstractC3199p f13044c = new e();

    /* JADX INFO: renamed from: d */
    public static final AbstractC3199p f13045d = new c();

    /* JADX INFO: renamed from: e */
    public static final AbstractC3199p f13046e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC3199p f13047f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC3199p f13048g;

    /* JADX INFO: renamed from: h */
    public static final C2255h f13049h;

    /* JADX INFO: renamed from: i */
    static final boolean f13050i;

    /* JADX INFO: renamed from: a3.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends AbstractC3199p {
        a() {
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: a */
        public g mo14452a(int i8, int i9, int i10, int i11) {
            return g.QUALITY;
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: b */
        public float mo14453b(int i8, int i9, int i10, int i11) {
            int iMin = Math.min(i9 / i11, i8 / i10);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    /* JADX INFO: renamed from: a3.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends AbstractC3199p {
        b() {
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: a */
        public g mo14452a(int i8, int i9, int i10, int i11) {
            return g.MEMORY;
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: b */
        public float mo14453b(int i8, int i9, int i10, int i11) {
            int iCeil = (int) Math.ceil(Math.max(i9 / i11, i8 / i10));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    /* JADX INFO: renamed from: a3.p$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends AbstractC3199p {
        c() {
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: a */
        public g mo14452a(int i8, int i9, int i10, int i11) {
            return mo14453b(i8, i9, i10, i11) == 1.0f ? g.QUALITY : AbstractC3199p.f13044c.mo14452a(i8, i9, i10, i11);
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: b */
        public float mo14453b(int i8, int i9, int i10, int i11) {
            return Math.min(1.0f, AbstractC3199p.f13044c.mo14453b(i8, i9, i10, i11));
        }
    }

    /* JADX INFO: renamed from: a3.p$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends AbstractC3199p {
        d() {
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: a */
        public g mo14452a(int i8, int i9, int i10, int i11) {
            return g.QUALITY;
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: b */
        public float mo14453b(int i8, int i9, int i10, int i11) {
            return Math.max(i10 / i8, i11 / i9);
        }
    }

    /* JADX INFO: renamed from: a3.p$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class e extends AbstractC3199p {
        e() {
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: a */
        public g mo14452a(int i8, int i9, int i10, int i11) {
            return AbstractC3199p.f13050i ? g.QUALITY : g.MEMORY;
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: b */
        public float mo14453b(int i8, int i9, int i10, int i11) {
            if (AbstractC3199p.f13050i) {
                return Math.min(i10 / i8, i11 / i9);
            }
            int iMax = Math.max(i9 / i11, i8 / i10);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    /* JADX INFO: renamed from: a3.p$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class f extends AbstractC3199p {
        f() {
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: a */
        public g mo14452a(int i8, int i9, int i10, int i11) {
            return g.QUALITY;
        }

        @Override // p238a3.AbstractC3199p
        /* JADX INFO: renamed from: b */
        public float mo14453b(int i8, int i9, int i10, int i11) {
            return 1.0f;
        }
    }

    /* JADX INFO: renamed from: a3.p$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        d dVar = new d();
        f13046e = dVar;
        f13047f = new f();
        f13048g = dVar;
        f13049h = C2255h.m10635f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", dVar);
        f13050i = true;
    }

    /* JADX INFO: renamed from: a */
    public abstract g mo14452a(int i8, int i9, int i10, int i11);

    /* JADX INFO: renamed from: b */
    public abstract float mo14453b(int i8, int i9, int i10, int i11);
}
