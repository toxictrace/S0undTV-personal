package p053F7;

import java.util.List;
import java.util.Set;
import p035D7.AbstractC0370f;
import p035D7.InterfaceC0368d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F7.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0569x implements InterfaceC0368d, InterfaceC0548c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0368d f2406a;

    /* JADX INFO: renamed from: b */
    private final String f2407b;

    /* JADX INFO: renamed from: c */
    private final Set f2408c;

    public C0569x(InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(interfaceC0368d, "original");
        this.f2406a = interfaceC0368d;
        this.f2407b = interfaceC0368d.mo1624a() + '?';
        this.f2408c = AbstractC0559n.m2655a(interfaceC0368d);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: a */
    public String mo1624a() {
        return this.f2407b;
    }

    @Override // p053F7.InterfaceC0548c
    /* JADX INFO: renamed from: b */
    public Set mo2631b() {
        return this.f2408c;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: c */
    public boolean mo1625c() {
        return true;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: d */
    public int mo1626d(String str) {
        AbstractC6232n.m31003e(str, "name");
        return this.f2406a.mo1626d(str);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: e */
    public AbstractC0370f mo1627e() {
        return this.f2406a.mo1627e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0569x) && AbstractC6232n.m30999a(this.f2406a, ((C0569x) obj).f2406a);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: f */
    public int mo1628f() {
        return this.f2406a.mo1628f();
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: g */
    public String mo1629g(int i8) {
        return this.f2406a.mo1629g(i8);
    }

    @Override // p035D7.InterfaceC0368d
    public List getAnnotations() {
        return this.f2406a.getAnnotations();
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: h */
    public boolean mo1630h() {
        return this.f2406a.mo1630h();
    }

    public int hashCode() {
        return this.f2406a.hashCode() * 31;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: i */
    public List mo1631i(int i8) {
        return this.f2406a.mo1631i(i8);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: j */
    public InterfaceC0368d mo1632j(int i8) {
        return this.f2406a.mo1632j(i8);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: k */
    public boolean mo1633k(int i8) {
        return this.f2406a.mo1633k(i8);
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC0368d m2674l() {
        return this.f2406a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2406a);
        sb.append('?');
        return sb.toString();
    }
}
