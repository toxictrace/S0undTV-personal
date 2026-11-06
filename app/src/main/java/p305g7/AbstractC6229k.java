package p305g7;

import p361m7.InterfaceC6676a;
import p361m7.InterfaceC6679d;

/* JADX INFO: renamed from: g7.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6229k extends AbstractC6222d implements InterfaceC6228j, InterfaceC6679d {

    /* JADX INFO: renamed from: u */
    private final int f27874u;

    /* JADX INFO: renamed from: v */
    private final int f27875v;

    public AbstractC6229k(int i8, Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, (i9 & 1) == 1);
        this.f27874u = i8;
        this.f27875v = i9 >> 1;
    }

    @Override // p305g7.AbstractC6222d
    /* JADX INFO: renamed from: d */
    protected InterfaceC6676a mo30977d() {
        return AbstractC6215C.m30952a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6229k) {
            AbstractC6229k abstractC6229k = (AbstractC6229k) obj;
            return m30979h().equals(abstractC6229k.m30979h()) && m30982l().equals(abstractC6229k.m30982l()) && this.f27875v == abstractC6229k.f27875v && this.f27874u == abstractC6229k.f27874u && AbstractC6232n.m30999a(m30978g(), abstractC6229k.m30978g()) && AbstractC6232n.m30999a(m30980j(), abstractC6229k.m30980j());
        }
        if (obj instanceof InterfaceC6679d) {
            return obj.equals(mo30976b());
        }
        return false;
    }

    @Override // p305g7.InterfaceC6228j
    public int getArity() {
        return this.f27874u;
    }

    public int hashCode() {
        return (((m30980j() == null ? 0 : m30980j().hashCode() * 31) + m30979h().hashCode()) * 31) + m30982l().hashCode();
    }

    public String toString() {
        InterfaceC6676a interfaceC6676aMo30976b = mo30976b();
        if (interfaceC6676aMo30976b != this) {
            return interfaceC6676aMo30976b.toString();
        }
        if ("<init>".equals(m30979h())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + m30979h() + " (Kotlin reflection is not available)";
    }
}
