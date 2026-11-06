package p252b5;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: b5.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4265K {

    /* JADX INFO: renamed from: a */
    private final String f19998a;

    /* JADX INFO: renamed from: b */
    private final String f19999b;

    public C4265K(String str, String str2) {
        this.f19998a = str;
        this.f19999b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m22425a() {
        return this.f19999b;
    }

    /* JADX INFO: renamed from: b */
    public final String m22426b() {
        return this.f19998a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4265K)) {
            return false;
        }
        C4265K c4265k = (C4265K) obj;
        return AbstractC6232n.m30999a(this.f19998a, c4265k.f19998a) && AbstractC6232n.m30999a(this.f19999b, c4265k.f19999b);
    }

    public int hashCode() {
        String str = this.f19998a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f19999b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FirebaseInstallationId(fid=" + this.f19998a + ", authToken=" + this.f19999b + ')';
    }
}
