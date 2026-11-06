package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3492D extends LinkedHashMap {

    /* JADX INFO: renamed from: o */
    private static final C3492D f15127o;

    /* JADX INFO: renamed from: n */
    private boolean f15128n;

    static {
        C3492D c3492d = new C3492D();
        f15127o = c3492d;
        c3492d.m16033j();
    }

    private C3492D() {
        this.f15128n = true;
    }

    /* JADX INFO: renamed from: a */
    static int m16025a(Map map) {
        int iM16026b = 0;
        for (Map.Entry entry : map.entrySet()) {
            iM16026b += m16026b(entry.getValue()) ^ m16026b(entry.getKey());
        }
        return iM16026b;
    }

    /* JADX INFO: renamed from: b */
    private static int m16026b(Object obj) {
        return obj instanceof byte[] ? AbstractC3546u.m16797d((byte[]) obj) : obj.hashCode();
    }

    /* JADX INFO: renamed from: c */
    private static void m16027c(Map map) {
        for (Object obj : map.keySet()) {
            AbstractC3546u.m16794a(obj);
            AbstractC3546u.m16794a(map.get(obj));
        }
    }

    /* JADX INFO: renamed from: d */
    public static C3492D m16028d() {
        return f15127o;
    }

    /* JADX INFO: renamed from: e */
    private void m16029e() {
        if (!m16032i()) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m16030g(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    /* JADX INFO: renamed from: h */
    static boolean m16031h(Map map, Map map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !m16030g(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        m16029e();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && m16031h(this, (Map) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return m16025a(this);
    }

    /* JADX INFO: renamed from: i */
    public boolean m16032i() {
        return this.f15128n;
    }

    /* JADX INFO: renamed from: j */
    public void m16033j() {
        this.f15128n = false;
    }

    /* JADX INFO: renamed from: l */
    public void m16034l(C3492D c3492d) {
        m16029e();
        if (c3492d.isEmpty()) {
            return;
        }
        putAll(c3492d);
    }

    /* JADX INFO: renamed from: o */
    public C3492D m16035o() {
        return isEmpty() ? new C3492D() : new C3492D(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        m16029e();
        AbstractC3546u.m16794a(obj);
        AbstractC3546u.m16794a(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        m16029e();
        m16027c(map);
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        m16029e();
        return super.remove(obj);
    }

    private C3492D(Map map) {
        super(map);
        this.f15128n = true;
    }
}
