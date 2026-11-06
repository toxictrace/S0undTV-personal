package p268d0;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5853a {
    /* JADX INFO: renamed from: a */
    public static final Set m29384a(Set set) {
        AbstractC6232n.m31003e(set, "set");
        Set setUnmodifiableSet = Collections.unmodifiableSet(AbstractC2370p.m11093o0(set));
        AbstractC6232n.m31002d(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
        return setUnmodifiableSet;
    }

    /* JADX INFO: renamed from: b */
    public static final Map m29385b(Map map) {
        AbstractC6232n.m31003e(map, "map");
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        AbstractC6232n.m31002d(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }
}
