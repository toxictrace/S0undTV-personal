package p073I0;

/* JADX INFO: renamed from: I0.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1094t {

    /* JADX INFO: renamed from: d */
    public static final C1094t f4273d = new b().m4841d();

    /* JADX INFO: renamed from: a */
    public final boolean f4274a;

    /* JADX INFO: renamed from: b */
    public final boolean f4275b;

    /* JADX INFO: renamed from: c */
    public final boolean f4276c;

    /* JADX INFO: renamed from: I0.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private boolean f4277a;

        /* JADX INFO: renamed from: b */
        private boolean f4278b;

        /* JADX INFO: renamed from: c */
        private boolean f4279c;

        /* JADX INFO: renamed from: d */
        public C1094t m4841d() {
            if (this.f4277a || !(this.f4278b || this.f4279c)) {
                return new C1094t(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        /* JADX INFO: renamed from: e */
        public b m4842e(boolean z8) {
            this.f4277a = z8;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m4843f(boolean z8) {
            this.f4278b = z8;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m4844g(boolean z8) {
            this.f4279c = z8;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1094t.class == obj.getClass()) {
            C1094t c1094t = (C1094t) obj;
            if (this.f4274a == c1094t.f4274a && this.f4275b == c1094t.f4275b && this.f4276c == c1094t.f4276c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4274a ? 1 : 0) << 2) + ((this.f4275b ? 1 : 0) << 1) + (this.f4276c ? 1 : 0);
    }

    private C1094t(b bVar) {
        this.f4274a = bVar.f4277a;
        this.f4275b = bVar.f4278b;
        this.f4276c = bVar.f4279c;
    }
}
