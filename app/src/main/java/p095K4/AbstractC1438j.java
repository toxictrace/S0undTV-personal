package p095K4;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;
import p086J4.InterfaceC1316p;

/* JADX INFO: renamed from: K4.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1438j {

    /* JADX INFO: renamed from: K4.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends AbstractCollection {

        /* JADX INFO: renamed from: n */
        final Collection f5972n;

        /* JADX INFO: renamed from: o */
        final InterfaceC1316p f5973o;

        a(Collection collection, InterfaceC1316p interfaceC1316p) {
            this.f5972n = collection;
            this.f5973o = interfaceC1316p;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            AbstractC1315o.m5650d(this.f5973o.apply(obj));
            return this.f5972n.add(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                AbstractC1315o.m5650d(this.f5973o.apply(it.next()));
            }
            return this.f5972n.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractC1399E.m6389h(this.f5972n, this.f5973o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (AbstractC1438j.m6622c(this.f5972n, obj)) {
                return this.f5973o.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            return AbstractC1438j.m6620a(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !AbstractC1399E.m6382a(this.f5972n, this.f5973o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1400F.m6401i(this.f5972n.iterator(), this.f5973o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return contains(obj) && this.f5972n.remove(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            Iterator it = this.f5972n.iterator();
            boolean z8 = false;
            while (it.hasNext()) {
                Object next = it.next();
                if (this.f5973o.apply(next) && collection.contains(next)) {
                    it.remove();
                    z8 = true;
                }
            }
            return z8;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            Iterator it = this.f5972n.iterator();
            boolean z8 = false;
            while (it.hasNext()) {
                Object next = it.next();
                if (this.f5973o.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z8 = true;
                }
            }
            return z8;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator it = this.f5972n.iterator();
            int i8 = 0;
            while (it.hasNext()) {
                if (this.f5973o.apply(it.next())) {
                    i8++;
                }
            }
            return i8;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return AbstractC1402H.m6424h(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return AbstractC1402H.m6424h(iterator()).toArray(objArr);
        }
    }

    /* JADX INFO: renamed from: K4.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends AbstractCollection {

        /* JADX INFO: renamed from: n */
        final Collection f5974n;

        /* JADX INFO: renamed from: o */
        final InterfaceC1306f f5975o;

        b(Collection collection, InterfaceC1306f interfaceC1306f) {
            this.f5974n = (Collection) AbstractC1315o.m5662p(collection);
            this.f5975o = (InterfaceC1306f) AbstractC1315o.m5662p(interfaceC1306f);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f5974n.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f5974n.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1400F.m6412t(this.f5974n.iterator(), this.f5975o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f5974n.size();
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m6620a(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    static StringBuilder m6621b(int i8) {
        AbstractC1436i.m6617b(i8, "size");
        return new StringBuilder((int) Math.min(((long) i8) * 8, 1073741824L));
    }

    /* JADX INFO: renamed from: c */
    static boolean m6622c(Collection collection, Object obj) {
        AbstractC1315o.m5662p(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Collection m6623d(Collection collection, InterfaceC1306f interfaceC1306f) {
        return new b(collection, interfaceC1306f);
    }
}
