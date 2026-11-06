package p342k6;

/* JADX INFO: renamed from: k6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6542d {

    /* JADX INFO: renamed from: a */
    private final int f28822a;

    /* JADX INFO: renamed from: b */
    private final int f28823b;

    /* JADX INFO: renamed from: c */
    private final int f28824c;

    /* JADX INFO: renamed from: d */
    private final int f28825d;

    /* JADX INFO: renamed from: e */
    private int f28826e = -1;

    C6542d(int i8, int i9, int i10, int i11) {
        this.f28822a = i8;
        this.f28823b = i9;
        this.f28824c = i10;
        this.f28825d = i11;
    }

    /* JADX INFO: renamed from: a */
    int m31941a() {
        return this.f28824c;
    }

    /* JADX INFO: renamed from: b */
    int m31942b() {
        return this.f28823b;
    }

    /* JADX INFO: renamed from: c */
    int m31943c() {
        return this.f28826e;
    }

    /* JADX INFO: renamed from: d */
    int m31944d() {
        return this.f28822a;
    }

    /* JADX INFO: renamed from: e */
    int m31945e() {
        return this.f28825d;
    }

    /* JADX INFO: renamed from: f */
    int m31946f() {
        return this.f28823b - this.f28822a;
    }

    /* JADX INFO: renamed from: g */
    boolean m31947g() {
        return m31948h(this.f28826e);
    }

    /* JADX INFO: renamed from: h */
    boolean m31948h(int i8) {
        return i8 != -1 && this.f28824c == (i8 % 3) * 3;
    }

    /* JADX INFO: renamed from: i */
    void m31949i(int i8) {
        this.f28826e = i8;
    }

    /* JADX INFO: renamed from: j */
    void m31950j() {
        this.f28826e = ((this.f28825d / 30) * 3) + (this.f28824c / 3);
    }

    public String toString() {
        return this.f28826e + "|" + this.f28825d;
    }
}
