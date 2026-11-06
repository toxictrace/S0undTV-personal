package p296f8;

/* JADX INFO: renamed from: f8.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6151q {

    /* JADX INFO: renamed from: a */
    final Object f27371a;

    /* JADX INFO: renamed from: b */
    final C6149o f27372b;

    /* JADX INFO: renamed from: c */
    volatile boolean f27373c = true;

    C6151q(Object obj, C6149o c6149o) {
        this.f27371a = obj;
        this.f27372b = c6149o;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6151q) {
            C6151q c6151q = (C6151q) obj;
            if (this.f27371a == c6151q.f27371a && this.f27372b.equals(c6151q.f27372b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f27371a.hashCode() + this.f27372b.f27358f.hashCode();
    }
}
