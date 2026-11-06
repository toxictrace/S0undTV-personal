package p194V4;

/* JADX INFO: renamed from: V4.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2629r {

    /* JADX INFO: renamed from: a */
    private final C2610F f11113a;

    /* JADX INFO: renamed from: b */
    private final int f11114b;

    /* JADX INFO: renamed from: c */
    private final int f11115c;

    private C2629r(Class cls, int i8, int i9) {
        this(C2610F.m12313b(cls), i8, i9);
    }

    /* JADX INFO: renamed from: a */
    public static C2629r m12392a(Class cls) {
        return new C2629r(cls, 0, 2);
    }

    /* JADX INFO: renamed from: b */
    private static String m12393b(int i8) {
        if (i8 == 0) {
            return "direct";
        }
        if (i8 == 1) {
            return "provider";
        }
        if (i8 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i8);
    }

    /* JADX INFO: renamed from: h */
    public static C2629r m12394h(Class cls) {
        return new C2629r(cls, 0, 1);
    }

    /* JADX INFO: renamed from: i */
    public static C2629r m12395i(C2610F c2610f) {
        return new C2629r(c2610f, 1, 0);
    }

    /* JADX INFO: renamed from: j */
    public static C2629r m12396j(Class cls) {
        return new C2629r(cls, 1, 0);
    }

    /* JADX INFO: renamed from: k */
    public static C2629r m12397k(C2610F c2610f) {
        return new C2629r(c2610f, 1, 1);
    }

    /* JADX INFO: renamed from: l */
    public static C2629r m12398l(Class cls) {
        return new C2629r(cls, 1, 1);
    }

    /* JADX INFO: renamed from: m */
    public static C2629r m12399m(Class cls) {
        return new C2629r(cls, 2, 0);
    }

    /* JADX INFO: renamed from: c */
    public C2610F m12400c() {
        return this.f11113a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m12401d() {
        return this.f11115c == 2;
    }

    /* JADX INFO: renamed from: e */
    public boolean m12402e() {
        return this.f11115c == 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C2629r) {
            C2629r c2629r = (C2629r) obj;
            if (this.f11113a.equals(c2629r.f11113a) && this.f11114b == c2629r.f11114b && this.f11115c == c2629r.f11115c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m12403f() {
        return this.f11114b == 1;
    }

    /* JADX INFO: renamed from: g */
    public boolean m12404g() {
        return this.f11114b == 2;
    }

    public int hashCode() {
        return ((((this.f11113a.hashCode() ^ 1000003) * 1000003) ^ this.f11114b) * 1000003) ^ this.f11115c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f11113a);
        sb.append(", type=");
        int i8 = this.f11114b;
        if (i8 == 1) {
            str = "required";
        } else {
            str = i8 == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(m12393b(this.f11115c));
        sb.append("}");
        return sb.toString();
    }

    private C2629r(C2610F c2610f, int i8, int i9) {
        this.f11113a = (C2610F) AbstractC2609E.m12310c(c2610f, "Null dependency anInterface.");
        this.f11114b = i8;
        this.f11115c = i9;
    }
}
