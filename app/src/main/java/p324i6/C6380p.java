package p324i6;

import p141P5.C1981h;

/* JADX INFO: renamed from: i6.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6380p extends AbstractC6381q {

    /* JADX INFO: renamed from: b */
    private final int f28253b;

    /* JADX INFO: renamed from: c */
    private final int f28254c;

    C6380p(int i8, int i9, int i10) throws C1981h {
        super(i8);
        if (i9 < 0 || i9 > 10 || i10 < 0 || i10 > 10) {
            throw C1981h.m9421a();
        }
        this.f28253b = i9;
        this.f28254c = i10;
    }

    /* JADX INFO: renamed from: b */
    int m31426b() {
        return this.f28253b;
    }

    /* JADX INFO: renamed from: c */
    int m31427c() {
        return this.f28254c;
    }

    /* JADX INFO: renamed from: d */
    boolean m31428d() {
        return this.f28253b == 10;
    }

    /* JADX INFO: renamed from: e */
    boolean m31429e() {
        return this.f28254c == 10;
    }
}
