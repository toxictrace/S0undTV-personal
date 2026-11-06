package p095K4;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p086J4.AbstractC1311k;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;

/* JADX INFO: renamed from: K4.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1402H {

    /* JADX INFO: renamed from: K4.H$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends AbstractList implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: n */
        final List f5834n;

        /* JADX INFO: renamed from: o */
        final InterfaceC1306f f5835o;

        /* JADX INFO: renamed from: K4.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8037a extends AbstractC1433g0 {
            C8037a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // p095K4.AbstractC1431f0
            /* JADX INFO: renamed from: c */
            Object mo6414c(Object obj) {
                return a.this.f5835o.apply(obj);
            }
        }

        a(List list, InterfaceC1306f interfaceC1306f) {
            this.f5834n = (List) AbstractC1315o.m5662p(list);
            this.f5835o = (InterfaceC1306f) AbstractC1315o.m5662p(interfaceC1306f);
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i8) {
            return this.f5835o.apply(this.f5834n.get(i8));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f5834n.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i8) {
            return new C8037a(this.f5834n.listIterator(i8));
        }

        @Override // java.util.AbstractList, java.util.List
        public Object remove(int i8) {
            return this.f5835o.apply(this.f5834n.remove(i8));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i8, int i9) {
            this.f5834n.subList(i8, i9).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f5834n.size();
        }
    }

    /* JADX INFO: renamed from: K4.H$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends AbstractSequentialList implements Serializable {

        /* JADX INFO: renamed from: n */
        final List f5837n;

        /* JADX INFO: renamed from: o */
        final InterfaceC1306f f5838o;

        /* JADX INFO: renamed from: K4.H$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends AbstractC1433g0 {
            a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // p095K4.AbstractC1431f0
            /* JADX INFO: renamed from: c */
            Object mo6414c(Object obj) {
                return b.this.f5838o.apply(obj);
            }
        }

        b(List list, InterfaceC1306f interfaceC1306f) {
            this.f5837n = (List) AbstractC1315o.m5662p(list);
            this.f5838o = (InterfaceC1306f) AbstractC1315o.m5662p(interfaceC1306f);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f5837n.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i8) {
            return new a(this.f5837n.listIterator(i8));
        }

        @Override // java.util.AbstractList
        protected void removeRange(int i8, int i9) {
            this.f5837n.subList(i8, i9).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f5837n.size();
        }
    }

    /* JADX INFO: renamed from: a */
    static List m6417a(Iterable iterable) {
        return (List) iterable;
    }

    /* JADX INFO: renamed from: b */
    static boolean m6418b(List list, Object obj) {
        if (obj == AbstractC1315o.m5662p(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return AbstractC1400F.m6397e(list.iterator(), list2.iterator());
        }
        for (int i8 = 0; i8 < size; i8++) {
            if (!AbstractC1311k.m5637a(list.get(i8), list2.get(i8))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    static int m6419c(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m6420d(list, obj);
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (AbstractC1311k.m5637a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    private static int m6420d(List list, Object obj) {
        int size = list.size();
        int i8 = 0;
        if (obj == null) {
            while (i8 < size) {
                if (list.get(i8) == null) {
                    return i8;
                }
                i8++;
            }
            return -1;
        }
        while (i8 < size) {
            if (obj.equals(list.get(i8))) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    static int m6421e(List list, Object obj) {
        if (list instanceof RandomAccess) {
            return m6422f(list, obj);
        }
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (AbstractC1311k.m5637a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    private static int m6422f(List list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public static ArrayList m6423g() {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: h */
    public static ArrayList m6424h(Iterator it) {
        ArrayList arrayListM6423g = m6423g();
        AbstractC1400F.m6393a(arrayListM6423g, it);
        return arrayListM6423g;
    }

    /* JADX INFO: renamed from: i */
    public static List m6425i(List list, InterfaceC1306f interfaceC1306f) {
        return list instanceof RandomAccess ? new a(list, interfaceC1306f) : new b(list, interfaceC1306f);
    }
}
