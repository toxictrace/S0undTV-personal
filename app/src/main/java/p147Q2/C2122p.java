package p147Q2;

/* JADX INFO: renamed from: Q2.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2122p {

    /* JADX INFO: renamed from: c */
    public static final C2122p f9121c = new b().m10150f().m10147c();

    /* JADX INFO: renamed from: d */
    public static final C2122p f9122d = new b().m10149e().m10147c();

    /* JADX INFO: renamed from: e */
    public static final C2122p f9123e = new b().m10148d().m10147c();

    /* JADX INFO: renamed from: a */
    private c f9124a;

    /* JADX INFO: renamed from: b */
    private int f9125b;

    /* JADX INFO: renamed from: Q2.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private c f9126a;

        /* JADX INFO: renamed from: b */
        private int f9127b;

        /* JADX INFO: renamed from: c */
        public C2122p m10147c() {
            return new C2122p(this);
        }

        /* JADX INFO: renamed from: d */
        public b m10148d() {
            this.f9126a = c.CACHE_ALL;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m10149e() {
            this.f9126a = c.CACHE_AUTO;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m10150f() {
            this.f9126a = c.CACHE_NONE;
            return this;
        }
    }

    /* JADX INFO: renamed from: Q2.p$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum c {
        CACHE_NONE,
        CACHE_LIMITED,
        CACHE_AUTO,
        CACHE_ALL
    }

    /* JADX INFO: renamed from: a */
    public boolean m10142a() {
        return this.f9124a == c.CACHE_ALL;
    }

    /* JADX INFO: renamed from: b */
    public int m10143b() {
        return this.f9125b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m10144c() {
        return this.f9124a == c.CACHE_NONE;
    }

    private C2122p(b bVar) {
        this.f9124a = bVar.f9126a;
        this.f9125b = bVar.f9127b;
    }
}
