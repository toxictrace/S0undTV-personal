package p053F7;

import java.util.List;
import p035D7.AbstractC0370f;
import p035D7.AbstractC0371g;
import p035D7.InterfaceC0368d;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: F7.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0556k implements InterfaceC0368d {

    /* JADX INFO: renamed from: a */
    private final String f2378a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0368d f2379b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0368d f2380c;

    /* JADX INFO: renamed from: d */
    private final int f2381d;

    public /* synthetic */ AbstractC0556k(String str, InterfaceC0368d interfaceC0368d, InterfaceC0368d interfaceC0368d2, AbstractC6226h abstractC6226h) {
        this(str, interfaceC0368d, interfaceC0368d2);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: a */
    public String mo1624a() {
        return this.f2378a;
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
        Integer numS = AbstractC6817n.m32616s(str);
        if (numS != null) {
            return numS.intValue();
        }
        throw new IllegalArgumentException(str + " is not a valid map index");
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: e */
    public AbstractC0370f mo1627e() {
        return AbstractC0371g.c.f1431a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC0556k)) {
            return false;
        }
        AbstractC0556k abstractC0556k = (AbstractC0556k) obj;
        return AbstractC6232n.m30999a(mo1624a(), abstractC0556k.mo1624a()) && AbstractC6232n.m30999a(this.f2379b, abstractC0556k.f2379b) && AbstractC6232n.m30999a(this.f2380c, abstractC0556k.f2380c);
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: f */
    public int mo1628f() {
        return this.f2381d;
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: g */
    public String mo1629g(int i8) {
        return String.valueOf(i8);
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
        return (((mo1624a().hashCode() * 31) + this.f2379b.hashCode()) * 31) + this.f2380c.hashCode();
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: i */
    public List mo1631i(int i8) {
        if (i8 >= 0) {
            return AbstractC2370p.m11036j();
        }
        throw new IllegalArgumentException(("Illegal index " + i8 + ", " + mo1624a() + " expects only non-negative indices").toString());
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: j */
    public InterfaceC0368d mo1632j(int i8) {
        if (i8 >= 0) {
            int i9 = i8 % 2;
            if (i9 == 0) {
                return this.f2379b;
            }
            if (i9 == 1) {
                return this.f2380c;
            }
            throw new IllegalStateException("Unreached");
        }
        throw new IllegalArgumentException(("Illegal index " + i8 + ", " + mo1624a() + " expects only non-negative indices").toString());
    }

    @Override // p035D7.InterfaceC0368d
    /* JADX INFO: renamed from: k */
    public boolean mo1633k(int i8) {
        if (i8 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i8 + ", " + mo1624a() + " expects only non-negative indices").toString());
    }

    public String toString() {
        return mo1624a() + '(' + this.f2379b + ", " + this.f2380c + ')';
    }

    private AbstractC0556k(String str, InterfaceC0368d interfaceC0368d, InterfaceC0368d interfaceC0368d2) {
        this.f2378a = str;
        this.f2379b = interfaceC0368d;
        this.f2380c = interfaceC0368d2;
        this.f2381d = 2;
    }
}
