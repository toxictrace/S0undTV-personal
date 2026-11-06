package p200W1;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: W1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2670f implements Comparable {

    /* JADX INFO: renamed from: n */
    private final int f11240n;

    /* JADX INFO: renamed from: o */
    private final int f11241o;

    /* JADX INFO: renamed from: p */
    private final String f11242p;

    /* JADX INFO: renamed from: q */
    private final String f11243q;

    public C2670f(int i8, int i9, String str, String str2) {
        AbstractC6232n.m31003e(str, "from");
        AbstractC6232n.m31003e(str2, "to");
        this.f11240n = i8;
        this.f11241o = i9;
        this.f11242p = str;
        this.f11243q = str2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2670f c2670f) {
        AbstractC6232n.m31003e(c2670f, "other");
        int i8 = this.f11240n - c2670f.f11240n;
        return i8 == 0 ? this.f11241o - c2670f.f11241o : i8;
    }

    /* JADX INFO: renamed from: f */
    public final String m12603f() {
        return this.f11242p;
    }

    /* JADX INFO: renamed from: i */
    public final int m12604i() {
        return this.f11240n;
    }

    /* JADX INFO: renamed from: j */
    public final String m12605j() {
        return this.f11243q;
    }
}
