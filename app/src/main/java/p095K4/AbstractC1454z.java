package p095K4;

import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: K4.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1454z extends AbstractC1432g implements Serializable {

    /* JADX INFO: renamed from: r */
    final transient AbstractC1453y f6029r;

    /* JADX INFO: renamed from: s */
    final transient int f6030s;

    /* JADX INFO: renamed from: K4.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC1435h0 {

        /* JADX INFO: renamed from: n */
        final Iterator f6031n;

        /* JADX INFO: renamed from: o */
        Object f6032o = null;

        /* JADX INFO: renamed from: p */
        Iterator f6033p = AbstractC1400F.m6398f();

        a() {
            this.f6031n = AbstractC1454z.this.f6029r.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!this.f6033p.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f6031n.next();
                this.f6032o = entry.getKey();
                this.f6033p = ((AbstractC1449u) entry.getValue()).iterator();
            }
            Object obj = this.f6032o;
            Objects.requireNonNull(obj);
            return AbstractC1403I.m6433h(obj, this.f6033p.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6033p.hasNext() || this.f6031n.hasNext();
        }
    }

    /* JADX INFO: renamed from: K4.z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC1435h0 {

        /* JADX INFO: renamed from: n */
        Iterator f6035n;

        /* JADX INFO: renamed from: o */
        Iterator f6036o = AbstractC1400F.m6398f();

        b() {
            this.f6035n = AbstractC1454z.this.f6029r.values().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6036o.hasNext() || this.f6035n.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f6036o.hasNext()) {
                this.f6036o = ((AbstractC1449u) this.f6035n.next()).iterator();
            }
            return this.f6036o.next();
        }
    }

    /* JADX INFO: renamed from: K4.z$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {

        /* JADX INFO: renamed from: a */
        Map f6038a;

        /* JADX INFO: renamed from: b */
        Comparator f6039b;

        /* JADX INFO: renamed from: c */
        Comparator f6040c;

        /* JADX INFO: renamed from: d */
        int f6041d = 4;

        /* JADX INFO: renamed from: a */
        public AbstractC1454z m6778a() {
            Map map = this.f6038a;
            if (map == null) {
                return C1452x.m6742w();
            }
            Collection collectionEntrySet = map.entrySet();
            Comparator comparator = this.f6039b;
            if (comparator != null) {
                collectionEntrySet = AbstractC1415V.m6525b(comparator).m6529e().m6528c(collectionEntrySet);
            }
            return C1452x.m6741u(collectionEntrySet, this.f6040c);
        }

        /* JADX INFO: renamed from: b */
        Map m6779b() {
            Map map = this.f6038a;
            if (map != null) {
                return map;
            }
            Map mapM6534d = AbstractC1416W.m6534d();
            this.f6038a = mapM6534d;
            return mapM6534d;
        }

        /* JADX INFO: renamed from: c */
        AbstractC1449u.b m6780c(int i8) {
            return AbstractC1451w.m6727v(i8);
        }

        /* JADX INFO: renamed from: d */
        public c m6781d(Object obj, Object obj2) {
            AbstractC1436i.m6616a(obj, obj2);
            AbstractC1449u.b bVarM6780c = (AbstractC1449u.b) m6779b().get(obj);
            if (bVarM6780c == null) {
                bVarM6780c = m6780c(this.f6041d);
                m6779b().put(obj, bVarM6780c);
            }
            bVarM6780c.mo6354a(obj2);
            return this;
        }
    }

    /* JADX INFO: renamed from: K4.z$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends AbstractC1449u {

        /* JADX INFO: renamed from: o */
        final AbstractC1454z f6042o;

        d(AbstractC1454z abstractC1454z) {
            this.f6042o = abstractC1454z;
        }

        @Override // p095K4.AbstractC1449u, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f6042o.mo6461c(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: n */
        public AbstractC1435h0 iterator() {
            return this.f6042o.mo6486i();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f6042o.size();
        }
    }

    /* JADX INFO: renamed from: K4.z$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e extends AbstractC1449u {

        /* JADX INFO: renamed from: o */
        private final transient AbstractC1454z f6043o;

        e(AbstractC1454z abstractC1454z) {
            this.f6043o = abstractC1454z;
        }

        @Override // p095K4.AbstractC1449u, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f6043o.mo6613d(obj);
        }

        @Override // p095K4.AbstractC1449u
        /* JADX INFO: renamed from: d */
        int mo6348d(Object[] objArr, int i8) {
            AbstractC1435h0 it = this.f6043o.f6029r.values().iterator();
            while (it.hasNext()) {
                i8 = ((AbstractC1449u) it.next()).mo6348d(objArr, i8);
            }
            return i8;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: n */
        public AbstractC1435h0 iterator() {
            return this.f6043o.mo6567k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f6043o.size();
        }
    }

    AbstractC1454z(AbstractC1453y abstractC1453y, int i8) {
        this.f6029r = abstractC1453y;
        this.f6030s = i8;
    }

    @Override // p095K4.AbstractC1430f, p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ boolean mo6461c(Object obj, Object obj2) {
        return super.mo6461c(obj, obj2);
    }

    @Override // p095K4.InterfaceC1405K
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: d */
    public boolean mo6613d(Object obj) {
        return obj != null && super.mo6613d(obj);
    }

    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: e */
    Map mo6476e() {
        throw new AssertionError("should never be called");
    }

    @Override // p095K4.AbstractC1430f
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: g */
    Set mo6477g() {
        throw new AssertionError("unreachable");
    }

    @Override // p095K4.AbstractC1430f
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo6614j() {
        return super.mo6614j();
    }

    @Override // p095K4.AbstractC1430f, p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: l */
    public AbstractC1453y mo6460b() {
        return this.f6029r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC1449u mo6484f() {
        return new d(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AbstractC1449u mo6485h() {
        return new e(this);
    }

    @Override // p095K4.AbstractC1430f, p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public AbstractC1449u mo6459a() {
        return (AbstractC1449u) super.mo6459a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractC1435h0 mo6486i() {
        return new a();
    }

    @Override // p095K4.InterfaceC1405K
    public final boolean put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // p095K4.AbstractC1430f, p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public AbstractC1397C keySet() {
        return this.f6029r.keySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p095K4.AbstractC1430f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public AbstractC1435h0 mo6567k() {
        return new b();
    }

    @Override // p095K4.AbstractC1430f, p095K4.InterfaceC1405K
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // p095K4.AbstractC1430f, p095K4.InterfaceC1405K
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public AbstractC1449u values() {
        return (AbstractC1449u) super.values();
    }

    @Override // p095K4.InterfaceC1405K
    public int size() {
        return this.f6030s;
    }

    @Override // p095K4.AbstractC1430f
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
