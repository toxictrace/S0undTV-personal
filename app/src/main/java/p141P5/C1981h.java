package p141P5;

/* JADX INFO: renamed from: P5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1981h extends AbstractC1989p {

    /* JADX INFO: renamed from: p */
    private static final C1981h f8465p;

    static {
        C1981h c1981h = new C1981h();
        f8465p = c1981h;
        c1981h.setStackTrace(AbstractC1989p.f8480o);
    }

    private C1981h() {
    }

    /* JADX INFO: renamed from: a */
    public static C1981h m9421a() {
        return AbstractC1989p.f8479n ? new C1981h() : f8465p;
    }

    /* JADX INFO: renamed from: b */
    public static C1981h m9422b(Throwable th) {
        return AbstractC1989p.f8479n ? new C1981h(th) : f8465p;
    }

    private C1981h(Throwable th) {
        super(th);
    }
}
