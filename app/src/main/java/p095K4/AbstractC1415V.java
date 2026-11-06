package p095K4;

import java.util.Comparator;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;

/* JADX INFO: renamed from: K4.V */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1415V implements Comparator {
    protected AbstractC1415V() {
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1415V m6525b(Comparator comparator) {
        return comparator instanceof AbstractC1415V ? (AbstractC1415V) comparator : new C1441m(comparator);
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC1415V m6526d() {
        return C1411Q.f5866n;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1415V m6527a(Comparator comparator) {
        return new C1443o(this, (Comparator) AbstractC1315o.m5662p(comparator));
    }

    /* JADX INFO: renamed from: c */
    public AbstractC1451w m6528c(Iterable iterable) {
        return AbstractC1451w.m6723J(this, iterable);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    /* JADX INFO: renamed from: e */
    AbstractC1415V m6529e() {
        return m6530f(AbstractC1403I.m6434i());
    }

    /* JADX INFO: renamed from: f */
    public AbstractC1415V m6530f(InterfaceC1306f interfaceC1306f) {
        return new C1434h(interfaceC1306f, this);
    }

    /* JADX INFO: renamed from: g */
    public AbstractC1415V mo6493g() {
        return new C1425c0(this);
    }
}
