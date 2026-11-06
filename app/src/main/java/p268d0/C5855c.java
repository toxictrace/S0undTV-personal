package p268d0;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p160R6.C2282n;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: d0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5855c extends AbstractC5858f {

    /* JADX INFO: renamed from: a */
    private final Map f26271a;

    /* JADX INFO: renamed from: b */
    private final C5854b f26272b;

    /* JADX INFO: renamed from: d0.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6123l {

        /* JADX INFO: renamed from: o */
        public static final a f26273o = new a();

        a() {
            super(1);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CharSequence mo103a(Map.Entry entry) {
            AbstractC6232n.m31003e(entry, "entry");
            Object value = entry.getValue();
            return "  " + ((AbstractC5858f.a) entry.getKey()).m29403a() + " = " + (value instanceof byte[] ? AbstractC2364j.m11012L((byte[]) value, ", ", "[", "]", 0, null, null, 56, null) : String.valueOf(entry.getValue()));
        }
    }

    public /* synthetic */ C5855c(Map map, boolean z8, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? new LinkedHashMap() : map, (i8 & 2) != 0 ? true : z8);
    }

    @Override // p268d0.AbstractC5858f
    /* JADX INFO: renamed from: a */
    public Map mo29388a() {
        C2282n c2282n;
        Set<Map.Entry> setEntrySet = this.f26271a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC6584d.m32088b(AbstractC2345G.m10920e(AbstractC2370p.m11047u(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                AbstractC6232n.m31002d(bArrCopyOf, "copyOf(this, size)");
                c2282n = new C2282n(key, bArrCopyOf);
            } else {
                c2282n = new C2282n(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c2282n.m10691c(), c2282n.m10692d());
        }
        return AbstractC5853a.m29385b(linkedHashMap);
    }

    @Override // p268d0.AbstractC5858f
    /* JADX INFO: renamed from: b */
    public Object mo29389b(AbstractC5858f.a aVar) {
        AbstractC6232n.m31003e(aVar, "key");
        Object obj = this.f26271a.get(aVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC6232n.m31002d(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: e */
    public final void m29390e() {
        if (this.f26272b.m29386a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    public boolean equals(Object obj) {
        boolean zM30999a;
        if (!(obj instanceof C5855c)) {
            return false;
        }
        C5855c c5855c = (C5855c) obj;
        Map map = c5855c.f26271a;
        if (map == this.f26271a) {
            return true;
        }
        if (map.size() != this.f26271a.size()) {
            return false;
        }
        Map map2 = c5855c.f26271a;
        if (map2.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : map2.entrySet()) {
            Object obj2 = this.f26271a.get(entry.getKey());
            if (obj2 != null) {
                Object value = entry.getValue();
                if (!(value instanceof byte[])) {
                    zM30999a = AbstractC6232n.m30999a(value, obj2);
                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                    zM30999a = true;
                } else {
                    zM30999a = false;
                }
            } else {
                zM30999a = false;
            }
            if (!zM30999a) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m29391f() {
        this.f26272b.m29387b(true);
    }

    /* JADX INFO: renamed from: g */
    public final void m29392g(AbstractC5858f.b... bVarArr) {
        AbstractC6232n.m31003e(bVarArr, "pairs");
        m29390e();
        if (bVarArr.length <= 0) {
            return;
        }
        AbstractC5858f.b bVar = bVarArr[0];
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public final Object m29393h(AbstractC5858f.a aVar) {
        AbstractC6232n.m31003e(aVar, "key");
        m29390e();
        return this.f26271a.remove(aVar);
    }

    public int hashCode() {
        Iterator it = this.f26271a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m29394i(AbstractC5858f.a aVar, Object obj) {
        AbstractC6232n.m31003e(aVar, "key");
        m29395j(aVar, obj);
    }

    /* JADX INFO: renamed from: j */
    public final void m29395j(AbstractC5858f.a aVar, Object obj) {
        AbstractC6232n.m31003e(aVar, "key");
        m29390e();
        if (obj == null) {
            m29393h(aVar);
            return;
        }
        if (obj instanceof Set) {
            this.f26271a.put(aVar, AbstractC5853a.m29384a((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.f26271a.put(aVar, obj);
            return;
        }
        Map map = this.f26271a;
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC6232n.m31002d(bArrCopyOf, "copyOf(this, size)");
        map.put(aVar, bArrCopyOf);
    }

    public String toString() {
        return AbstractC2370p.m11073U(this.f26271a.entrySet(), ",\n", "{\n", "\n}", 0, null, a.f26273o, 24, null);
    }

    public C5855c(Map map, boolean z8) {
        AbstractC6232n.m31003e(map, "preferencesMap");
        this.f26271a = map;
        this.f26272b = new C5854b(z8);
    }
}
