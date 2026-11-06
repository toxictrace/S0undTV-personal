package p402r2;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: r2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7114n {

    /* JADX INFO: renamed from: a */
    private final String f30998a;

    /* JADX INFO: renamed from: b */
    private final int f30999b;

    public C7114n(String str, int i8) {
        AbstractC6232n.m31003e(str, "workSpecId");
        this.f30998a = str;
        this.f30999b = i8;
    }

    /* JADX INFO: renamed from: a */
    public final int m33540a() {
        return this.f30999b;
    }

    /* JADX INFO: renamed from: b */
    public final String m33541b() {
        return this.f30998a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7114n)) {
            return false;
        }
        C7114n c7114n = (C7114n) obj;
        return AbstractC6232n.m30999a(this.f30998a, c7114n.f30998a) && this.f30999b == c7114n.f30999b;
    }

    public int hashCode() {
        return (this.f30998a.hashCode() * 31) + this.f30999b;
    }

    public String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f30998a + ", generation=" + this.f30999b + ')';
    }
}
