package p169S6;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p160R6.C2282n;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2348J extends AbstractC2347I {
    /* JADX INFO: renamed from: i */
    public static Map m10924i() {
        C2341C c2341c = C2341C.f9750n;
        AbstractC6232n.m31001c(c2341c, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return c2341c;
    }

    /* JADX INFO: renamed from: j */
    public static Object m10925j(Map map, Object obj) {
        AbstractC6232n.m31003e(map, "<this>");
        return AbstractC2346H.m10916a(map, obj);
    }

    /* JADX INFO: renamed from: k */
    public static Map m10926k(C2282n... c2282nArr) {
        AbstractC6232n.m31003e(c2282nArr, "pairs");
        return c2282nArr.length > 0 ? m10935t(c2282nArr, new LinkedHashMap(AbstractC2347I.m10920e(c2282nArr.length))) : m10924i();
    }

    /* JADX INFO: renamed from: l */
    public static Map m10927l(C2282n... c2282nArr) {
        AbstractC6232n.m31003e(c2282nArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC2347I.m10920e(c2282nArr.length));
        m10931p(linkedHashMap, c2282nArr);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: m */
    public static final Map m10928m(Map map) {
        AbstractC6232n.m31003e(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : AbstractC2347I.m10922g(map);
        }
        return m10924i();
    }

    /* JADX INFO: renamed from: n */
    public static Map m10929n(Map map, C2282n c2282n) {
        AbstractC6232n.m31003e(map, "<this>");
        AbstractC6232n.m31003e(c2282n, "pair");
        if (map.isEmpty()) {
            return AbstractC2347I.m10921f(c2282n);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(c2282n.m10691c(), c2282n.m10692d());
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: o */
    public static final void m10930o(Map map, Iterable iterable) {
        AbstractC6232n.m31003e(map, "<this>");
        AbstractC6232n.m31003e(iterable, "pairs");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C2282n c2282n = (C2282n) it.next();
            map.put(c2282n.m10689a(), c2282n.m10690b());
        }
    }

    /* JADX INFO: renamed from: p */
    public static final void m10931p(Map map, C2282n[] c2282nArr) {
        AbstractC6232n.m31003e(map, "<this>");
        AbstractC6232n.m31003e(c2282nArr, "pairs");
        for (C2282n c2282n : c2282nArr) {
            map.put(c2282n.m10689a(), c2282n.m10690b());
        }
    }

    /* JADX INFO: renamed from: q */
    public static Map m10932q(Iterable iterable) {
        AbstractC6232n.m31003e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return m10928m(m10933r(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return m10924i();
        }
        if (size != 1) {
            return m10933r(iterable, new LinkedHashMap(AbstractC2347I.m10920e(collection.size())));
        }
        return AbstractC2347I.m10921f((C2282n) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    /* JADX INFO: renamed from: r */
    public static final Map m10933r(Iterable iterable, Map map) {
        AbstractC6232n.m31003e(iterable, "<this>");
        AbstractC6232n.m31003e(map, "destination");
        m10930o(map, iterable);
        return map;
    }

    /* JADX INFO: renamed from: s */
    public static Map m10934s(Map map) {
        AbstractC6232n.m31003e(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? m10936u(map) : AbstractC2347I.m10922g(map);
        }
        return m10924i();
    }

    /* JADX INFO: renamed from: t */
    public static final Map m10935t(C2282n[] c2282nArr, Map map) {
        AbstractC6232n.m31003e(c2282nArr, "<this>");
        AbstractC6232n.m31003e(map, "destination");
        m10931p(map, c2282nArr);
        return map;
    }

    /* JADX INFO: renamed from: u */
    public static Map m10936u(Map map) {
        AbstractC6232n.m31003e(map, "<this>");
        return new LinkedHashMap(map);
    }
}
