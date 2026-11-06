package p398q7;

/* JADX INFO: renamed from: q7.k0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7053k0 implements InterfaceC7079x0 {

    /* JADX INFO: renamed from: n */
    private final boolean f30743n;

    public C7053k0(boolean z8) {
        this.f30743n = z8;
    }

    @Override // p398q7.InterfaceC7079x0
    /* JADX INFO: renamed from: a */
    public boolean mo33084a() {
        return this.f30743n;
    }

    @Override // p398q7.InterfaceC7079x0
    /* JADX INFO: renamed from: b */
    public C6998M0 mo33085b() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(mo33084a() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
