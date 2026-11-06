package p252b5;

/* JADX INFO: renamed from: b5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4286d extends InterfaceC4267M.a {

    /* JADX INFO: renamed from: a */
    private final String f20034a;

    /* JADX INFO: renamed from: b */
    private final String f20035b;

    /* JADX INFO: renamed from: c */
    private final String f20036c;

    C4286d(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f20034a = str;
        this.f20035b = str2;
        this.f20036c = str3;
    }

    @Override // p252b5.InterfaceC4267M.a
    /* JADX INFO: renamed from: c */
    public String mo22443c() {
        return this.f20034a;
    }

    @Override // p252b5.InterfaceC4267M.a
    /* JADX INFO: renamed from: d */
    public String mo22444d() {
        return this.f20036c;
    }

    @Override // p252b5.InterfaceC4267M.a
    /* JADX INFO: renamed from: e */
    public String mo22445e() {
        return this.f20035b;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC4267M.a) {
            InterfaceC4267M.a aVar = (InterfaceC4267M.a) obj;
            if (this.f20034a.equals(aVar.mo22443c()) && ((str = this.f20035b) != null ? str.equals(aVar.mo22445e()) : aVar.mo22445e() == null) && ((str2 = this.f20036c) != null ? str2.equals(aVar.mo22444d()) : aVar.mo22444d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f20034a.hashCode() ^ 1000003) * 1000003;
        String str = this.f20035b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f20036c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.f20034a + ", firebaseInstallationId=" + this.f20035b + ", firebaseAuthenticationToken=" + this.f20036c + "}";
    }
}
