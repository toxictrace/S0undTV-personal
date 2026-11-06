package p053F7;

import java.util.List;
import p035D7.AbstractC0367c;
import p035D7.InterfaceC0368d;
import p160R6.C2272d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F7.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0568w implements InterfaceC0368d {

    /* JADX INFO: renamed from: a */
    private final String f2404a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0367c f2405b;

    public C0568w(String str, AbstractC0367c abstractC0367c) {
        AbstractC6232n.m31003e(str, "serialName");
        AbstractC6232n.m31003e(abstractC0367c, "kind");
        this.f2404a = str;
        this.f2405b = abstractC0367c;
    }

    /* JADX INFO: renamed from: b */
    private final Void m2672b() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: a */
    public String mo1624a() {
        return this.f2404a;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: c */
    public boolean mo1625c() {
        return InterfaceC0368d.a.m1636c(this);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: d */
    public int mo1626d(String str) {
        AbstractC6232n.m31003e(str, "name");
        m2672b();
        throw new C2272d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0568w)) {
            return false;
        }
        C0568w c0568w = (C0568w) obj;
        return AbstractC6232n.m30999a(mo1624a(), c0568w.mo1624a()) && AbstractC6232n.m30999a(mo1627e(), c0568w.mo1627e());
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: f */
    public int mo1628f() {
        return 0;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: g */
    public String mo1629g(int i8) {
        m2672b();
        throw new C2272d();
    }

    @Override // p035D7.InterfaceC0368d
    public List getAnnotations() {
        return InterfaceC0368d.a.m1634a(this);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: h */
    public boolean mo1630h() {
        return InterfaceC0368d.a.m1635b(this);
    }

    public int hashCode() {
        return mo1624a().hashCode() + (mo1627e().hashCode() * 31);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: i */
    public List mo1631i(int i8) {
        m2672b();
        throw new C2272d();
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: j */
    public InterfaceC0368d mo1632j(int i8) {
        m2672b();
        throw new C2272d();
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: k */
    public boolean mo1633k(int i8) {
        m2672b();
        throw new C2272d();
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AbstractC0367c mo1627e() {
        return this.f2405b;
    }

    public String toString() {
        return "PrimitiveDescriptor(" + mo1624a() + ')';
    }
}
