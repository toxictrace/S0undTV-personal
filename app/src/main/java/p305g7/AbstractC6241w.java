package p305g7;

import p361m7.InterfaceC6676a;
import p361m7.InterfaceC6683h;

/* JADX INFO: renamed from: g7.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6241w extends AbstractC6222d implements InterfaceC6683h {

    /* JADX INFO: renamed from: u */
    private final boolean f27879u;

    public AbstractC6241w(Object obj, Class cls, String str, String str2, int i8) {
        super(obj, cls, str, str2, (i8 & 1) == 1);
        this.f27879u = (i8 & 2) == 2;
    }

    @Override // p305g7.AbstractC6222d
    /* JADX INFO: renamed from: b */
    public InterfaceC6676a mo30976b() {
        return this.f27879u ? this : super.mo30976b();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6241w) {
            AbstractC6241w abstractC6241w = (AbstractC6241w) obj;
            return m30980j().equals(abstractC6241w.m30980j()) && m30979h().equals(abstractC6241w.m30979h()) && m30982l().equals(abstractC6241w.m30982l()) && AbstractC6232n.m30999a(m30978g(), abstractC6241w.m30978g());
        }
        if (obj instanceof InterfaceC6683h) {
            return obj.equals(mo30976b());
        }
        return false;
    }

    public int hashCode() {
        return (((m30980j().hashCode() * 31) + m30979h().hashCode()) * 31) + m30982l().hashCode();
    }

    /* JADX INFO: renamed from: n */
    protected InterfaceC6683h m31016n() {
        if (this.f27879u) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (InterfaceC6683h) super.m30981k();
    }

    public String toString() {
        InterfaceC6676a interfaceC6676aMo30976b = mo30976b();
        if (interfaceC6676aMo30976b != this) {
            return interfaceC6676aMo30976b.toString();
        }
        return "property " + m30979h() + " (Kotlin reflection is not available)";
    }
}
