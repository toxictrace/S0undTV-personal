package p169S6;

import java.util.Collections;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import p160R6.C2282n;
import p178T6.C2471d;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2347I extends AbstractC2346H {
    /* JADX INFO: renamed from: b */
    public static Map m10917b(Map map) {
        AbstractC6232n.m31003e(map, "builder");
        return ((C2471d) map).m11684k();
    }

    /* JADX INFO: renamed from: c */
    public static Map m10918c() {
        return new C2471d();
    }

    /* JADX INFO: renamed from: d */
    public static Map m10919d(int i8) {
        return new C2471d(i8);
    }

    /* JADX INFO: renamed from: e */
    public static int m10920e(int i8) {
        if (i8 < 0) {
            return i8;
        }
        if (i8 < 3) {
            return i8 + 1;
        }
        if (i8 < 1073741824) {
            return (int) ((i8 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: f */
    public static Map m10921f(C2282n c2282n) {
        AbstractC6232n.m31003e(c2282n, "pair");
        Map mapSingletonMap = Collections.singletonMap(c2282n.m10691c(), c2282n.m10692d());
        AbstractC6232n.m31002d(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: g */
    public static final Map m10922g(Map map) {
        AbstractC6232n.m31003e(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        AbstractC6232n.m31002d(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: h */
    public static SortedMap m10923h(Map map) {
        AbstractC6232n.m31003e(map, "<this>");
        return new TreeMap(map);
    }
}
