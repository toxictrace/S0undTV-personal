package p169S6;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import p160R6.AbstractC2287s;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p370n7.InterfaceC6743d;
import p379o7.AbstractC6817n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2380z extends AbstractC2379y {

    /* JADX INFO: renamed from: S6.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC6743d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Iterable f9772a;

        public a(Iterable iterable) {
            this.f9772a = iterable;
        }

        @Override // p370n7.InterfaceC6743d
        public Iterator iterator() {
            return this.f9772a.iterator();
        }
    }

    /* JADX INFO: renamed from: F */
    public static InterfaceC6743d m11058F(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        return new a(iterable);
    }

    /* JADX INFO: renamed from: G */
    public static boolean m11059G(Iterable iterable, Object obj) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return m11069Q(iterable, obj) >= 0;
    }

    /* JADX INFO: renamed from: H */
    public static List m11060H(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        return m11089k0(m11092n0(iterable));
    }

    /* JADX INFO: renamed from: I */
    public static List m11061I(Iterable iterable, int i8) {
        ArrayList arrayList;
        AbstractC6232n.m31003e(iterable, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i8 + " is less than zero.").toString());
        }
        if (i8 == 0) {
            return m11089k0(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i8;
            if (size <= 0) {
                return AbstractC2372r.m11036j();
            }
            if (size == 1) {
                return AbstractC2371q.m11030d(m11074V(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i8 < size2) {
                        arrayList.add(list.get(i8));
                        i8++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i8);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i9 = 0;
        for (Object obj : iterable) {
            if (i9 >= i8) {
                arrayList.add(obj);
            } else {
                i9++;
            }
        }
        return AbstractC2372r.m11043q(arrayList);
    }

    /* JADX INFO: renamed from: J */
    public static List m11062J(List list, int i8) {
        AbstractC6232n.m31003e(list, "<this>");
        if (i8 >= 0) {
            return m11086h0(list, AbstractC6584d.m32088b(list.size() - i8, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i8 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: K */
    public static List m11063K(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        return (List) m11064L(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: L */
    public static final Collection m11064L(Iterable iterable, Collection collection) {
        AbstractC6232n.m31003e(iterable, "<this>");
        AbstractC6232n.m31003e(collection, "destination");
        for (Object obj : iterable) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    /* JADX INFO: renamed from: M */
    public static final Object m11065M(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (iterable instanceof List) {
            return m11066N((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: N */
    public static Object m11066N(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: O */
    public static Object m11067O(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    public static Object m11068P(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: Q */
    public static final int m11069Q(Iterable iterable, Object obj) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i8 = 0;
        for (Object obj2 : iterable) {
            if (i8 < 0) {
                AbstractC2372r.m11046t();
            }
            if (AbstractC6232n.m30999a(obj, obj2)) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: R */
    public static final Appendable m11070R(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l) throws IOException {
        AbstractC6232n.m31003e(iterable, "<this>");
        AbstractC6232n.m31003e(appendable, "buffer");
        AbstractC6232n.m31003e(charSequence, "separator");
        AbstractC6232n.m31003e(charSequence2, "prefix");
        AbstractC6232n.m31003e(charSequence3, "postfix");
        AbstractC6232n.m31003e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i9 = 0;
        for (Object obj : iterable) {
            i9++;
            if (i9 > 1) {
                appendable.append(charSequence);
            }
            if (i8 >= 0 && i9 > i8) {
                break;
            }
            AbstractC6817n.m32598a(appendable, obj, interfaceC6123l);
        }
        if (i8 >= 0 && i9 > i8) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    /* JADX INFO: renamed from: T */
    public static final String m11072T(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(iterable, "<this>");
        AbstractC6232n.m31003e(charSequence, "separator");
        AbstractC6232n.m31003e(charSequence2, "prefix");
        AbstractC6232n.m31003e(charSequence3, "postfix");
        AbstractC6232n.m31003e(charSequence4, "truncated");
        return ((StringBuilder) m11070R(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i8, charSequence4, interfaceC6123l)).toString();
    }

    /* JADX INFO: renamed from: U */
    public static /* synthetic */ String m11073U(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i9 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i9 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i9 & 8) != 0) {
            i8 = -1;
        }
        if ((i9 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i9 & 32) != 0) {
            interfaceC6123l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC6123l interfaceC6123l2 = interfaceC6123l;
        return m11072T(iterable, charSequence, charSequence2, charSequence3, i8, charSequence5, interfaceC6123l2);
    }

    /* JADX INFO: renamed from: V */
    public static final Object m11074V(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (iterable instanceof List) {
            return m11075W((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: W */
    public static Object m11075W(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(AbstractC2372r.m11038l(list));
    }

    /* JADX INFO: renamed from: X */
    public static Comparable m11076X(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: Y */
    public static Comparable m11077Y(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: Z */
    public static Comparable m11078Z(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: a0 */
    public static List m11079a0(Collection collection, Iterable iterable) {
        AbstractC6232n.m31003e(collection, "<this>");
        AbstractC6232n.m31003e(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            AbstractC2377w.m11056y(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: b0 */
    public static List m11080b0(Collection collection, Object obj) {
        AbstractC6232n.m31003e(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: c0 */
    public static Object m11081c0(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (iterable instanceof List) {
            return m11082d0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    /* JADX INFO: renamed from: d0 */
    public static final Object m11082d0(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    /* JADX INFO: renamed from: e0 */
    public static Object m11083e0(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public static List m11084f0(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listM11090l0 = m11090l0(iterable);
            AbstractC2376v.m11049w(listM11090l0);
            return listM11090l0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m11089k0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        AbstractC2367m.m10999v((Comparable[]) array);
        return AbstractC2367m.m10982e(array);
    }

    /* JADX INFO: renamed from: g0 */
    public static List m11085g0(Iterable iterable, Comparator comparator) {
        AbstractC6232n.m31003e(iterable, "<this>");
        AbstractC6232n.m31003e(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List listM11090l0 = m11090l0(iterable);
            AbstractC2376v.m11050x(listM11090l0, comparator);
            return listM11090l0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m11089k0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        AbstractC2367m.m11000w(array, comparator);
        return AbstractC2367m.m10982e(array);
    }

    /* JADX INFO: renamed from: h0 */
    public static final List m11086h0(Iterable iterable, int i8) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (i8 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i8 + " is less than zero.").toString());
        }
        if (i8 == 0) {
            return AbstractC2372r.m11036j();
        }
        if (iterable instanceof Collection) {
            if (i8 >= ((Collection) iterable).size()) {
                return m11089k0(iterable);
            }
            if (i8 == 1) {
                return AbstractC2371q.m11030d(m11065M(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i8);
        Iterator it = iterable.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i9++;
            if (i9 == i8) {
                break;
            }
        }
        return AbstractC2372r.m11043q(arrayList);
    }

    /* JADX INFO: renamed from: i0 */
    public static final Collection m11087i0(Iterable iterable, Collection collection) {
        AbstractC6232n.m31003e(iterable, "<this>");
        AbstractC6232n.m31003e(collection, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    /* JADX INFO: renamed from: j0 */
    public static int[] m11088j0(Collection collection) {
        AbstractC6232n.m31003e(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            iArr[i8] = ((Number) it.next()).intValue();
            i8++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: k0 */
    public static List m11089k0(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return AbstractC2372r.m11043q(m11090l0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return AbstractC2372r.m11036j();
        }
        if (size != 1) {
            return m11091m0(collection);
        }
        return AbstractC2371q.m11030d(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: l0 */
    public static final List m11090l0(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        return iterable instanceof Collection ? m11091m0((Collection) iterable) : (List) m11087i0(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: m0 */
    public static List m11091m0(Collection collection) {
        AbstractC6232n.m31003e(collection, "<this>");
        return new ArrayList(collection);
    }

    /* JADX INFO: renamed from: n0 */
    public static Set m11092n0(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) m11087i0(iterable, new LinkedHashSet());
    }

    /* JADX INFO: renamed from: o0 */
    public static Set m11093o0(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return AbstractC2353O.m10942f((Set) m11087i0(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return AbstractC2353O.m10940d();
        }
        if (size != 1) {
            return (Set) m11087i0(iterable, new LinkedHashSet(AbstractC2347I.m10920e(collection.size())));
        }
        return AbstractC2352N.m10939c(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: p0 */
    public static List m11094p0(Iterable iterable, Iterable iterable2) {
        AbstractC6232n.m31003e(iterable, "<this>");
        AbstractC6232n.m31003e(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(AbstractC2373s.m11047u(iterable, 10), AbstractC2373s.m11047u(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(AbstractC2287s.m10704a(it.next(), it2.next()));
        }
        return arrayList;
    }
}
