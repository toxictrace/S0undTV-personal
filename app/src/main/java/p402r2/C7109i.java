package p402r2;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: r2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7109i {

    /* JADX INFO: renamed from: a */
    public final String f30988a;

    /* JADX INFO: renamed from: b */
    private final int f30989b;

    /* JADX INFO: renamed from: c */
    public final int f30990c;

    public C7109i(String str, int i8, int i9) {
        AbstractC6232n.m31003e(str, "workSpecId");
        this.f30988a = str;
        this.f30989b = i8;
        this.f30990c = i9;
    }

    /* JADX INFO: renamed from: a */
    public final int m33527a() {
        return this.f30989b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7109i)) {
            return false;
        }
        C7109i c7109i = (C7109i) obj;
        return AbstractC6232n.m30999a(this.f30988a, c7109i.f30988a) && this.f30989b == c7109i.f30989b && this.f30990c == c7109i.f30990c;
    }

    public int hashCode() {
        return (((this.f30988a.hashCode() * 31) + this.f30989b) * 31) + this.f30990c;
    }

    public String toString() {
        return "SystemIdInfo(workSpecId=" + this.f30988a + ", generation=" + this.f30989b + ", systemId=" + this.f30990c + ')';
    }
}
