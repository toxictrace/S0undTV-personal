package p305g7;

/* JADX INFO: renamed from: g7.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6234p implements InterfaceC6223e {

    /* JADX INFO: renamed from: a */
    private final Class f27877a;

    /* JADX INFO: renamed from: b */
    private final String f27878b;

    public C6234p(Class cls, String str) {
        AbstractC6232n.m31003e(cls, "jClass");
        AbstractC6232n.m31003e(str, "moduleName");
        this.f27877a = cls;
        this.f27878b = str;
    }

    @Override // p305g7.InterfaceC6223e
    /* JADX INFO: renamed from: d */
    public Class mo30984d() {
        return this.f27877a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C6234p) && AbstractC6232n.m30999a(mo30984d(), ((C6234p) obj).mo30984d());
    }

    public int hashCode() {
        return mo30984d().hashCode();
    }

    public String toString() {
        return mo30984d().toString() + " (Kotlin reflection is not available)";
    }
}
