package p095K4;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1316p;

/* JADX INFO: renamed from: K4.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1399E {
    /* JADX INFO: renamed from: a */
    public static boolean m6382a(Iterable iterable, InterfaceC1316p interfaceC1316p) {
        return AbstractC1400F.m6394b(iterable.iterator(), interfaceC1316p);
    }

    /* JADX INFO: renamed from: b */
    private static Collection m6383b(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : AbstractC1402H.m6424h(iterable.iterator());
    }

    /* JADX INFO: renamed from: c */
    public static Object m6384c(Iterable iterable, Object obj) {
        return AbstractC1400F.m6405m(iterable.iterator(), obj);
    }

    /* JADX INFO: renamed from: d */
    public static Object m6385d(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return AbstractC1400F.m6403k(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return m6387f(list);
    }

    /* JADX INFO: renamed from: e */
    public static Object m6386e(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return obj;
            }
            if (iterable instanceof List) {
                return m6387f(AbstractC1402H.m6417a(iterable));
            }
        }
        return AbstractC1400F.m6404l(iterable.iterator(), obj);
    }

    /* JADX INFO: renamed from: f */
    private static Object m6387f(List list) {
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: g */
    public static Object m6388g(Iterable iterable) {
        return AbstractC1400F.m6406n(iterable.iterator());
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6389h(Iterable iterable, InterfaceC1316p interfaceC1316p) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? m6390i((List) iterable, (InterfaceC1316p) AbstractC1315o.m5662p(interfaceC1316p)) : AbstractC1400F.m6410r(iterable.iterator(), interfaceC1316p);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m6390i(List list, InterfaceC1316p interfaceC1316p) {
        int i8 = 0;
        int i9 = 0;
        while (i8 < list.size()) {
            Object obj = list.get(i8);
            if (!interfaceC1316p.apply(obj)) {
                if (i8 > i9) {
                    try {
                        list.set(i9, obj);
                    } catch (IllegalArgumentException unused) {
                        m6391j(list, interfaceC1316p, i9, i8);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        m6391j(list, interfaceC1316p, i9, i8);
                        return true;
                    }
                }
                i9++;
            }
            i8++;
        }
        list.subList(i9, list.size()).clear();
        return i8 != i9;
    }

    /* JADX INFO: renamed from: j */
    private static void m6391j(List list, InterfaceC1316p interfaceC1316p, int i8, int i9) {
        for (int size = list.size() - 1; size > i9; size--) {
            if (interfaceC1316p.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i10 = i9 - 1; i10 >= i8; i10--) {
            list.remove(i10);
        }
    }

    /* JADX INFO: renamed from: k */
    static Object[] m6392k(Iterable iterable) {
        return m6383b(iterable).toArray();
    }
}
