package p239a4;

/* JADX INFO: renamed from: a4.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3263o {

    /* JADX INFO: renamed from: b */
    private static C3263o f13228b;

    /* JADX INFO: renamed from: c */
    private static final C3265p f13229c = new C3265p(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a */
    private C3265p f13230a;

    private C3263o() {
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C3263o m14651b() {
        try {
            if (f13228b == null) {
                f13228b = new C3263o();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f13228b;
    }

    /* JADX INFO: renamed from: a */
    public C3265p m14652a() {
        return this.f13230a;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m14653c(C3265p c3265p) {
        try {
            if (c3265p == null) {
                this.f13230a = f13229c;
                return;
            }
            C3265p c3265p2 = this.f13230a;
            if (c3265p2 == null || c3265p2.m14658n() < c3265p.m14658n()) {
                this.f13230a = c3265p;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
