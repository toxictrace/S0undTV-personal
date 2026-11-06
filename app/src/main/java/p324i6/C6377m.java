package p324i6;

/* JADX INFO: renamed from: i6.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6377m {

    /* JADX INFO: renamed from: a */
    private int f28243a = 0;

    /* JADX INFO: renamed from: b */
    private a f28244b = a.NUMERIC;

    /* JADX INFO: renamed from: i6.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    C6377m() {
    }

    /* JADX INFO: renamed from: a */
    int m31412a() {
        return this.f28243a;
    }

    /* JADX INFO: renamed from: b */
    void m31413b(int i8) {
        this.f28243a += i8;
    }

    /* JADX INFO: renamed from: c */
    boolean m31414c() {
        return this.f28244b == a.ALPHA;
    }

    /* JADX INFO: renamed from: d */
    boolean m31415d() {
        return this.f28244b == a.ISO_IEC_646;
    }

    /* JADX INFO: renamed from: e */
    void m31416e() {
        this.f28244b = a.ALPHA;
    }

    /* JADX INFO: renamed from: f */
    void m31417f() {
        this.f28244b = a.ISO_IEC_646;
    }

    /* JADX INFO: renamed from: g */
    void m31418g() {
        this.f28244b = a.NUMERIC;
    }

    /* JADX INFO: renamed from: h */
    void m31419h(int i8) {
        this.f28243a = i8;
    }
}
