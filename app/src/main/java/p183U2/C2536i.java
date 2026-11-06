package p183U2;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: U2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2536i implements InterfaceC2529b {

    /* JADX INFO: renamed from: a */
    private final C2534g f10798a = new C2534g();

    /* JADX INFO: renamed from: b */
    private final b f10799b = new b();

    /* JADX INFO: renamed from: c */
    private final Map f10800c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final Map f10801d = new HashMap();

    /* JADX INFO: renamed from: e */
    private final int f10802e;

    /* JADX INFO: renamed from: f */
    private int f10803f;

    /* JADX INFO: renamed from: U2.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC2539l {

        /* JADX INFO: renamed from: a */
        private final b f10804a;

        /* JADX INFO: renamed from: b */
        int f10805b;

        /* JADX INFO: renamed from: c */
        private Class f10806c;

        a(b bVar) {
            this.f10804a = bVar;
        }

        @Override // p183U2.InterfaceC2539l
        /* JADX INFO: renamed from: a */
        public void mo12090a() {
            this.f10804a.m12058c(this);
        }

        /* JADX INFO: renamed from: b */
        void m12091b(int i8, Class cls) {
            this.f10805b = i8;
            this.f10806c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f10805b == aVar.f10805b && this.f10806c == aVar.f10806c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i8 = this.f10805b * 31;
            Class cls = this.f10806c;
            return i8 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f10805b + "array=" + this.f10806c + '}';
        }
    }

    /* JADX INFO: renamed from: U2.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends AbstractC2530c {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p183U2.AbstractC2530c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo12056a() {
            return new a(this);
        }

        /* JADX INFO: renamed from: e */
        a m12093e(int i8, Class cls) {
            a aVar = (a) m12057b();
            aVar.m12091b(i8, cls);
            return aVar;
        }
    }

    public C2536i(int i8) {
        this.f10802e = i8;
    }

    /* JADX INFO: renamed from: f */
    private void m12079f(int i8, Class cls) {
        NavigableMap navigableMapM12086m = m12086m(cls);
        Integer num = (Integer) navigableMapM12086m.get(Integer.valueOf(i8));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM12086m.remove(Integer.valueOf(i8));
                return;
            } else {
                navigableMapM12086m.put(Integer.valueOf(i8), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i8 + ", this: " + this);
    }

    /* JADX INFO: renamed from: g */
    private void m12080g() {
        m12081h(this.f10802e);
    }

    /* JADX INFO: renamed from: h */
    private void m12081h(int i8) {
        while (this.f10803f > i8) {
            Object objM12073f = this.f10798a.m12073f();
            AbstractC6725k.m32302e(objM12073f);
            InterfaceC2528a interfaceC2528aM12082i = m12082i(objM12073f);
            this.f10803f -= interfaceC2528aM12082i.mo12050c(objM12073f) * interfaceC2528aM12082i.mo12049b();
            m12079f(interfaceC2528aM12082i.mo12050c(objM12073f), objM12073f.getClass());
            if (Log.isLoggable(interfaceC2528aM12082i.mo12048a(), 2)) {
                Log.v(interfaceC2528aM12082i.mo12048a(), "evicted: " + interfaceC2528aM12082i.mo12050c(objM12073f));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private InterfaceC2528a m12082i(Object obj) {
        return m12083j(obj.getClass());
    }

    /* JADX INFO: renamed from: j */
    private InterfaceC2528a m12083j(Class cls) {
        InterfaceC2528a c2533f;
        InterfaceC2528a interfaceC2528a = (InterfaceC2528a) this.f10801d.get(cls);
        if (interfaceC2528a != null) {
            return interfaceC2528a;
        }
        if (cls.equals(int[].class)) {
            c2533f = new C2535h();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            c2533f = new C2533f();
        }
        this.f10801d.put(cls, c2533f);
        return c2533f;
    }

    /* JADX INFO: renamed from: k */
    private Object m12084k(a aVar) {
        return this.f10798a.m12071a(aVar);
    }

    /* JADX INFO: renamed from: l */
    private Object m12085l(a aVar, Class cls) {
        InterfaceC2528a interfaceC2528aM12083j = m12083j(cls);
        Object objM12084k = m12084k(aVar);
        if (objM12084k != null) {
            this.f10803f -= interfaceC2528aM12083j.mo12050c(objM12084k) * interfaceC2528aM12083j.mo12049b();
            m12079f(interfaceC2528aM12083j.mo12050c(objM12084k), cls);
        }
        if (objM12084k != null) {
            return objM12084k;
        }
        if (Log.isLoggable(interfaceC2528aM12083j.mo12048a(), 2)) {
            Log.v(interfaceC2528aM12083j.mo12048a(), "Allocated " + aVar.f10805b + " bytes");
        }
        return interfaceC2528aM12083j.newArray(aVar.f10805b);
    }

    /* JADX INFO: renamed from: m */
    private NavigableMap m12086m(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f10800c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f10800c.put(cls, treeMap);
        return treeMap;
    }

    /* JADX INFO: renamed from: n */
    private boolean m12087n() {
        int i8 = this.f10803f;
        return i8 == 0 || this.f10802e / i8 >= 2;
    }

    /* JADX INFO: renamed from: o */
    private boolean m12088o(int i8) {
        return i8 <= this.f10802e / 2;
    }

    /* JADX INFO: renamed from: p */
    private boolean m12089p(int i8, Integer num) {
        if (num != null) {
            return m12087n() || num.intValue() <= i8 * 8;
        }
        return false;
    }

    @Override // p183U2.InterfaceC2529b
    /* JADX INFO: renamed from: a */
    public synchronized void mo12051a(int i8) {
        try {
            if (i8 >= 40) {
                mo12052b();
            } else if (i8 >= 20 || i8 == 15) {
                m12081h(this.f10802e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p183U2.InterfaceC2529b
    /* JADX INFO: renamed from: b */
    public synchronized void mo12052b() {
        m12081h(0);
    }

    @Override // p183U2.InterfaceC2529b
    /* JADX INFO: renamed from: c */
    public synchronized Object mo12053c(int i8, Class cls) {
        return m12085l(this.f10799b.m12093e(i8, cls), cls);
    }

    @Override // p183U2.InterfaceC2529b
    /* JADX INFO: renamed from: d */
    public void mo12054d(Object obj, Class cls) {
        put(obj);
    }

    @Override // p183U2.InterfaceC2529b
    /* JADX INFO: renamed from: e */
    public synchronized Object mo12055e(int i8, Class cls) {
        Integer num;
        try {
            num = (Integer) m12086m(cls).ceilingKey(Integer.valueOf(i8));
        } catch (Throwable th) {
            throw th;
        }
        return m12085l(m12089p(i8, num) ? this.f10799b.m12093e(num.intValue(), cls) : this.f10799b.m12093e(i8, cls), cls);
    }

    @Override // p183U2.InterfaceC2529b
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        InterfaceC2528a interfaceC2528aM12083j = m12083j(cls);
        int iMo12050c = interfaceC2528aM12083j.mo12050c(obj);
        int iMo12049b = interfaceC2528aM12083j.mo12049b() * iMo12050c;
        if (m12088o(iMo12049b)) {
            a aVarM12093e = this.f10799b.m12093e(iMo12050c, cls);
            this.f10798a.m12072d(aVarM12093e, obj);
            NavigableMap navigableMapM12086m = m12086m(cls);
            Integer num = (Integer) navigableMapM12086m.get(Integer.valueOf(aVarM12093e.f10805b));
            Integer numValueOf = Integer.valueOf(aVarM12093e.f10805b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM12086m.put(numValueOf, Integer.valueOf(iIntValue));
            this.f10803f += iMo12049b;
            m12080g();
        }
    }
}
