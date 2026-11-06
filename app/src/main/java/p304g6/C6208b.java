package p304g6;

/* JADX INFO: renamed from: g6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6208b {

    /* JADX INFO: renamed from: a */
    private final int f27832a;

    /* JADX INFO: renamed from: b */
    private final int f27833b;

    public C6208b(int i8, int i9) {
        this.f27832a = i8;
        this.f27833b = i9;
    }

    /* JADX INFO: renamed from: a */
    public final int m30934a() {
        return this.f27833b;
    }

    /* JADX INFO: renamed from: b */
    public final int m30935b() {
        return this.f27832a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6208b)) {
            return false;
        }
        C6208b c6208b = (C6208b) obj;
        return this.f27832a == c6208b.f27832a && this.f27833b == c6208b.f27833b;
    }

    public final int hashCode() {
        return this.f27832a ^ this.f27833b;
    }

    public final String toString() {
        return this.f27832a + "(" + this.f27833b + ')';
    }
}
