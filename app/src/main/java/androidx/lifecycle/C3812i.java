package androidx.lifecycle;

import java.util.Map;
import java.util.NoSuchElementException;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p408s.C7173m;

/* JADX INFO: renamed from: androidx.lifecycle.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3812i {

    /* JADX INFO: renamed from: a */
    private final C7173m f17281a = new C7173m(0, 1, null);

    /* JADX INFO: renamed from: b */
    private a f17282b;

    /* JADX INFO: renamed from: c */
    private a f17283c;

    /* JADX INFO: renamed from: androidx.lifecycle.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements Map.Entry {

        /* JADX INFO: renamed from: n */
        private final Object f17284n;

        /* JADX INFO: renamed from: o */
        private final Object f17285o;

        /* JADX INFO: renamed from: p */
        private a f17286p;

        /* JADX INFO: renamed from: q */
        private a f17287q;

        /* JADX INFO: renamed from: r */
        private boolean f17288r;

        public a(Object obj, Object obj2) {
            this.f17284n = obj;
            this.f17285o = obj2;
        }

        /* JADX INFO: renamed from: a */
        public final a m19007a() {
            return this.f17286p;
        }

        /* JADX INFO: renamed from: b */
        public final a m19008b() {
            return this.f17287q;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m19009c() {
            return this.f17288r;
        }

        /* JADX INFO: renamed from: d */
        public final void m19010d() {
            this.f17288r = true;
        }

        /* JADX INFO: renamed from: e */
        public final void m19011e(a aVar) {
            this.f17286p = aVar;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return AbstractC6232n.m30999a(this.f17284n, aVar.f17284n) && AbstractC6232n.m30999a(this.f17285o, aVar.f17285o);
        }

        /* JADX INFO: renamed from: f */
        public final void m19012f(a aVar) {
            this.f17287q = aVar;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f17284n;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f17285o;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object obj = this.f17284n;
            int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
            Object obj2 = this.f17285o;
            return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return "Entry(key=" + this.f17284n + ", value=" + this.f17285o + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    public final Map.Entry m18997a(Object obj) {
        AbstractC6232n.m31003e(obj, "key");
        a aVar = (a) this.f17281a.m33864b(obj);
        if (aVar != null) {
            return aVar.m19008b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m18998b(Object obj) {
        AbstractC6232n.m31003e(obj, "key");
        return this.f17281a.m33863a(obj);
    }

    /* JADX INFO: renamed from: c */
    public final Map.Entry m18999c() {
        a aVar = this.f17282b;
        if (aVar != null) {
            return aVar;
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: d */
    public final void m19000d(InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(interfaceC6123l, "action");
        for (a aVarM19008b = this.f17283c; aVarM19008b != null; aVarM19008b = aVarM19008b.m19008b()) {
            if (!aVarM19008b.m19009c()) {
                interfaceC6123l.mo103a(aVarM19008b);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m19001e(InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(interfaceC6123l, "action");
        for (a aVarM19007a = this.f17282b; aVarM19007a != null; aVarM19007a = aVarM19007a.m19007a()) {
            if (!aVarM19007a.m19009c()) {
                interfaceC6123l.mo103a(aVarM19007a);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final Map.Entry m19002f() {
        a aVar = this.f17283c;
        if (aVar != null) {
            return aVar;
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: g */
    public final Map.Entry m19003g() {
        return this.f17283c;
    }

    /* JADX INFO: renamed from: h */
    public final Object m19004h(Object obj, Object obj2) {
        AbstractC6232n.m31003e(obj, "key");
        AbstractC6232n.m31003e(obj2, "value");
        a aVar = (a) this.f17281a.m33864b(obj);
        if (aVar != null) {
            return aVar.getValue();
        }
        a aVar2 = new a(obj, obj2);
        this.f17281a.m33862p(obj, aVar2);
        a aVar3 = this.f17283c;
        if (aVar3 == null) {
            this.f17282b = aVar2;
            this.f17283c = aVar2;
            return null;
        }
        if (aVar3 != null) {
            aVar3.m19011e(aVar2);
        }
        aVar2.m19012f(this.f17283c);
        this.f17283c = aVar2;
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final Object m19005i(Object obj) {
        AbstractC6232n.m31003e(obj, "key");
        a aVar = (a) this.f17281a.m33859m(obj);
        if (aVar == null) {
            return null;
        }
        if (aVar.m19008b() == null) {
            this.f17282b = aVar.m19007a();
        } else {
            a aVarM19008b = aVar.m19008b();
            if (aVarM19008b != null) {
                aVarM19008b.m19011e(aVar.m19007a());
            }
        }
        if (aVar.m19007a() == null) {
            this.f17283c = aVar.m19008b();
        } else {
            a aVarM19007a = aVar.m19007a();
            if (aVarM19007a != null) {
                aVarM19007a.m19012f(aVar.m19008b());
            }
        }
        aVar.m19010d();
        return aVar.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final int m19006j() {
        return this.f17281a.m33866d();
    }
}
