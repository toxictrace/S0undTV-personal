package p095K4;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p086J4.AbstractC1311k;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;

/* JADX INFO: renamed from: K4.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1403I {

    /* JADX INFO: renamed from: K4.I$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC1306f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ i f5840n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Object f5841o;

        a(i iVar, Object obj) {
            this.f5840n = iVar;
            this.f5841o = obj;
        }

        @Override // p086J4.InterfaceC1306f
        public Object apply(Object obj) {
            return this.f5840n.mo6449a(this.f5841o, obj);
        }
    }

    /* JADX INFO: renamed from: K4.I$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements InterfaceC1306f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ i f5842n;

        b(i iVar) {
            this.f5842n = iVar;
        }

        @Override // p086J4.InterfaceC1306f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Map.Entry entry) {
            return this.f5842n.mo6449a(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: K4.I$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AbstractC1428e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Map.Entry f5843n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ i f5844o;

        c(Map.Entry entry, i iVar) {
            this.f5843n = entry;
            this.f5844o = iVar;
        }

        @Override // p095K4.AbstractC1428e, java.util.Map.Entry
        public Object getKey() {
            return this.f5843n.getKey();
        }

        @Override // p095K4.AbstractC1428e, java.util.Map.Entry
        public Object getValue() {
            return this.f5844o.mo6449a(this.f5843n.getKey(), this.f5843n.getValue());
        }
    }

    /* JADX INFO: renamed from: K4.I$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements InterfaceC1306f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ i f5845n;

        d(i iVar) {
            this.f5845n = iVar;
        }

        @Override // p086J4.InterfaceC1306f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry apply(Map.Entry entry) {
            return AbstractC1403I.m6442q(this.f5845n, entry);
        }
    }

    /* JADX INFO: renamed from: K4.I$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends AbstractC1431f0 {
        e(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p095K4.AbstractC1431f0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Object mo6414c(Map.Entry entry) {
            return entry.getValue();
        }
    }

    /* JADX INFO: renamed from: K4.I$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f implements i {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1306f f5846a;

        f(InterfaceC1306f interfaceC1306f) {
            this.f5846a = interfaceC1306f;
        }

        @Override // p095K4.AbstractC1403I.i
        /* JADX INFO: renamed from: a */
        public Object mo6449a(Object obj, Object obj2) {
            return this.f5846a.apply(obj2);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: K4.I$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class g implements InterfaceC1306f {

        /* JADX INFO: renamed from: n */
        public static final g f5847n = new a("KEY", 0);

        /* JADX INFO: renamed from: o */
        public static final g f5848o = new b("VALUE", 1);

        /* JADX INFO: renamed from: p */
        private static final /* synthetic */ g[] f5849p = m6450b();

        /* JADX INFO: renamed from: K4.I$g$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final enum a extends g {
            a(String str, int i8) {
                super(str, i8, null);
            }

            @Override // p086J4.InterfaceC1306f
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entry.getKey();
            }
        }

        /* JADX INFO: renamed from: K4.I$g$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final enum b extends g {
            b(String str, int i8) {
                super(str, i8, null);
            }

            @Override // p086J4.InterfaceC1306f
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entry.getValue();
            }
        }

        private g(String str, int i8) {
            super(str, i8);
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ g[] m6450b() {
            return new g[]{f5847n, f5848o};
        }

        public static g valueOf(String str) {
            return (g) Enum.valueOf(g.class, str);
        }

        public static g[] values() {
            return (g[]) f5849p.clone();
        }

        /* synthetic */ g(String str, int i8, AbstractC1404J abstractC1404J) {
            this(str, i8);
        }
    }

    /* JADX INFO: renamed from: K4.I$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class h extends AbstractC1427d0.e {
        h() {
        }

        /* JADX INFO: renamed from: b */
        abstract Map mo6453b();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo6453b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object objM6438m = AbstractC1403I.m6438m(mo6453b(), key);
                if (AbstractC1311k.m5637a(objM6438m, entry.getValue()) && (objM6438m != null || mo6453b().containsKey(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo6453b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj) && (obj instanceof Map.Entry)) {
                return mo6453b().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // p095K4.AbstractC1427d0.e, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) AbstractC1315o.m5662p(collection));
            } catch (UnsupportedOperationException unused) {
                return AbstractC1427d0.m6610j(this, collection.iterator());
            }
        }

        @Override // p095K4.AbstractC1427d0.e, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) AbstractC1315o.m5662p(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM6607g = AbstractC1427d0.m6607g(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetM6607g.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo6453b().keySet().retainAll(hashSetM6607g);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo6453b().size();
        }
    }

    /* JADX INFO: renamed from: K4.I$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface i {
        /* JADX INFO: renamed from: a */
        Object mo6449a(Object obj, Object obj2);
    }

    /* JADX INFO: renamed from: K4.I$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class j extends AbstractMap {

        /* JADX INFO: renamed from: K4.I$j$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends h {
            a() {
            }

            @Override // p095K4.AbstractC1403I.h
            /* JADX INFO: renamed from: b */
            Map mo6453b() {
                return j.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return j.this.mo6454a();
            }
        }

        j() {
        }

        /* JADX INFO: renamed from: a */
        abstract Iterator mo6454a();

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: K4.I$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class k extends AbstractC1427d0.e {

        /* JADX INFO: renamed from: n */
        final Map f5851n;

        k(Map map) {
            this.f5851n = (Map) AbstractC1315o.m5662p(map);
        }

        /* JADX INFO: renamed from: b */
        Map m6455b() {
            return this.f5851n;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return m6455b().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return m6455b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m6455b().size();
        }
    }

    /* JADX INFO: renamed from: K4.I$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class l extends j {

        /* JADX INFO: renamed from: n */
        final Map f5852n;

        /* JADX INFO: renamed from: o */
        final i f5853o;

        l(Map map, i iVar) {
            this.f5852n = (Map) AbstractC1315o.m5662p(map);
            this.f5853o = (i) AbstractC1315o.m5662p(iVar);
        }

        @Override // p095K4.AbstractC1403I.j
        /* JADX INFO: renamed from: a */
        Iterator mo6454a() {
            return AbstractC1400F.m6412t(this.f5852n.entrySet().iterator(), AbstractC1403I.m6426a(this.f5853o));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f5852n.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f5852n.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Object obj2 = this.f5852n.get(obj);
            if (obj2 != null || this.f5852n.containsKey(obj)) {
                return this.f5853o.mo6449a(obj, AbstractC1412S.m6495a(obj2));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f5852n.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            if (this.f5852n.containsKey(obj)) {
                return this.f5853o.mo6449a(obj, AbstractC1412S.m6495a(this.f5852n.remove(obj)));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f5852n.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            return new m(this);
        }
    }

    /* JADX INFO: renamed from: K4.I$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class m extends AbstractCollection {

        /* JADX INFO: renamed from: n */
        final Map f5854n;

        m(Map map) {
            this.f5854n = (Map) AbstractC1315o.m5662p(map);
        }

        /* JADX INFO: renamed from: b */
        final Map m6456b() {
            return this.f5854n;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m6456b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return m6456b().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m6456b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC1403I.m6445t(m6456b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry entry : m6456b().entrySet()) {
                    if (AbstractC1311k.m5637a(obj, entry.getValue())) {
                        m6456b().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) AbstractC1315o.m5662p(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM6606f = AbstractC1427d0.m6606f();
                for (Map.Entry entry : m6456b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM6606f.add(entry.getKey());
                    }
                }
                return m6456b().keySet().removeAll(hashSetM6606f);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) AbstractC1315o.m5662p(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM6606f = AbstractC1427d0.m6606f();
                for (Map.Entry entry : m6456b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM6606f.add(entry.getKey());
                    }
                }
                return m6456b().keySet().retainAll(hashSetM6606f);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m6456b().size();
        }
    }

    /* JADX INFO: renamed from: K4.I$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class n extends AbstractMap {

        /* JADX INFO: renamed from: n */
        private transient Set f5855n;

        /* JADX INFO: renamed from: o */
        private transient Collection f5856o;

        n() {
        }

        /* JADX INFO: renamed from: a */
        abstract Set mo6457a();

        /* JADX INFO: renamed from: b */
        Collection m6458b() {
            return new m(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.f5855n;
            if (set != null) {
                return set;
            }
            Set setMo6457a = mo6457a();
            this.f5855n = setMo6457a;
            return setMo6457a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            Collection collection = this.f5856o;
            if (collection != null) {
                return collection;
            }
            Collection collectionM6458b = m6458b();
            this.f5856o = collectionM6458b;
            return collectionM6458b;
        }
    }

    /* JADX INFO: renamed from: a */
    static InterfaceC1306f m6426a(i iVar) {
        AbstractC1315o.m5662p(iVar);
        return new d(iVar);
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC1306f m6427b(i iVar) {
        AbstractC1315o.m5662p(iVar);
        return new b(iVar);
    }

    /* JADX INFO: renamed from: c */
    static i m6428c(InterfaceC1306f interfaceC1306f) {
        AbstractC1315o.m5662p(interfaceC1306f);
        return new f(interfaceC1306f);
    }

    /* JADX INFO: renamed from: d */
    static InterfaceC1306f m6429d(i iVar, Object obj) {
        AbstractC1315o.m5662p(iVar);
        return new a(iVar, obj);
    }

    /* JADX INFO: renamed from: e */
    static int m6430e(int i8) {
        if (i8 < 3) {
            AbstractC1436i.m6617b(i8, "expectedSize");
            return i8 + 1;
        }
        if (i8 < 1073741824) {
            return (int) Math.ceil(((double) i8) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: f */
    static boolean m6431f(Map map, Object obj) {
        return AbstractC1400F.m6396d(m6445t(map.entrySet().iterator()), obj);
    }

    /* JADX INFO: renamed from: g */
    static boolean m6432g(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static Map.Entry m6433h(Object obj, Object obj2) {
        return new C1450v(obj, obj2);
    }

    /* JADX INFO: renamed from: i */
    static InterfaceC1306f m6434i() {
        return g.f5847n;
    }

    /* JADX INFO: renamed from: j */
    public static HashMap m6435j() {
        return new HashMap();
    }

    /* JADX INFO: renamed from: k */
    public static IdentityHashMap m6436k() {
        return new IdentityHashMap();
    }

    /* JADX INFO: renamed from: l */
    static boolean m6437l(Map map, Object obj) {
        AbstractC1315o.m5662p(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    static Object m6438m(Map map, Object obj) {
        AbstractC1315o.m5662p(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    static Object m6439n(Map map, Object obj) {
        AbstractC1315o.m5662p(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    static String m6440o(Map map) {
        StringBuilder sbM6621b = AbstractC1438j.m6621b(map.size());
        sbM6621b.append('{');
        boolean z8 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z8) {
                sbM6621b.append(", ");
            }
            sbM6621b.append(entry.getKey());
            sbM6621b.append('=');
            sbM6621b.append(entry.getValue());
            z8 = false;
        }
        sbM6621b.append('}');
        return sbM6621b.toString();
    }

    /* JADX INFO: renamed from: p */
    public static Map m6441p(Map map, i iVar) {
        return new l(map, iVar);
    }

    /* JADX INFO: renamed from: q */
    static Map.Entry m6442q(i iVar, Map.Entry entry) {
        AbstractC1315o.m5662p(iVar);
        AbstractC1315o.m5662p(entry);
        return new c(entry, iVar);
    }

    /* JADX INFO: renamed from: r */
    public static Map m6443r(Map map, InterfaceC1306f interfaceC1306f) {
        return m6441p(map, m6428c(interfaceC1306f));
    }

    /* JADX INFO: renamed from: s */
    static InterfaceC1306f m6444s() {
        return g.f5848o;
    }

    /* JADX INFO: renamed from: t */
    static Iterator m6445t(Iterator it) {
        return new e(it);
    }
}
