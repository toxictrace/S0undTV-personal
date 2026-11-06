package p366n3;

/* JADX INFO: renamed from: n3.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6724j {

    /* JADX INFO: renamed from: a */
    private Class f29502a;

    /* JADX INFO: renamed from: b */
    private Class f29503b;

    /* JADX INFO: renamed from: c */
    private Class f29504c;

    public C6724j() {
    }

    /* JADX INFO: renamed from: a */
    public void m32297a(Class cls, Class cls2, Class cls3) {
        this.f29502a = cls;
        this.f29503b = cls2;
        this.f29504c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6724j.class != obj.getClass()) {
            return false;
        }
        C6724j c6724j = (C6724j) obj;
        return this.f29502a.equals(c6724j.f29502a) && this.f29503b.equals(c6724j.f29503b) && AbstractC6726l.m32308e(this.f29504c, c6724j.f29504c);
    }

    public int hashCode() {
        int iHashCode = ((this.f29502a.hashCode() * 31) + this.f29503b.hashCode()) * 31;
        Class cls = this.f29504c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f29502a + ", second=" + this.f29503b + '}';
    }

    public C6724j(Class cls, Class cls2, Class cls3) {
        m32297a(cls, cls2, cls3);
    }
}
