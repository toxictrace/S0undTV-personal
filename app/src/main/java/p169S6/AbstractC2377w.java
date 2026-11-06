package p169S6;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2377w extends AbstractC2376v {
    /* JADX INFO: renamed from: A */
    private static final boolean m11051A(Iterable iterable, InterfaceC6123l interfaceC6123l, boolean z8) {
        Iterator it = iterable.iterator();
        boolean z9 = false;
        while (it.hasNext()) {
            if (((Boolean) interfaceC6123l.mo103a(it.next())).booleanValue() == z8) {
                it.remove();
                z9 = true;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m11052B(Iterable iterable, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(iterable, "<this>");
        AbstractC6232n.m31003e(interfaceC6123l, "predicate");
        return m11051A(iterable, interfaceC6123l, true);
    }

    /* JADX INFO: renamed from: C */
    public static Object m11053C(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(AbstractC2372r.m11038l(list));
    }

    /* JADX INFO: renamed from: D */
    public static Object m11054D(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(AbstractC2372r.m11038l(list));
    }

    /* JADX INFO: renamed from: E */
    public static boolean m11055E(Iterable iterable, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(iterable, "<this>");
        AbstractC6232n.m31003e(interfaceC6123l, "predicate");
        return m11051A(iterable, interfaceC6123l, false);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m11056y(Collection collection, Iterable iterable) {
        AbstractC6232n.m31003e(collection, "<this>");
        AbstractC6232n.m31003e(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        boolean z8 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z8 = true;
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m11057z(Collection collection, Object[] objArr) {
        AbstractC6232n.m31003e(collection, "<this>");
        AbstractC6232n.m31003e(objArr, "elements");
        return collection.addAll(AbstractC2367m.m10982e(objArr));
    }
}
