package p194V4;

/* JADX INFO: renamed from: V4.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2610F {

    /* JADX INFO: renamed from: a */
    private final Class f11056a;

    /* JADX INFO: renamed from: b */
    private final Class f11057b;

    /* JADX INFO: renamed from: V4.F$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private @interface a {
    }

    public C2610F(Class cls, Class cls2) {
        this.f11056a = cls;
        this.f11057b = cls2;
    }

    /* JADX INFO: renamed from: a */
    public static C2610F m12312a(Class cls, Class cls2) {
        return new C2610F(cls, cls2);
    }

    /* JADX INFO: renamed from: b */
    public static C2610F m12313b(Class cls) {
        return new C2610F(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2610F.class != obj.getClass()) {
            return false;
        }
        C2610F c2610f = (C2610F) obj;
        if (this.f11057b.equals(c2610f.f11057b)) {
            return this.f11056a.equals(c2610f.f11056a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f11057b.hashCode() * 31) + this.f11056a.hashCode();
    }

    public String toString() {
        if (this.f11056a == a.class) {
            return this.f11057b.getName();
        }
        return "@" + this.f11056a.getName() + " " + this.f11057b.getName();
    }
}
