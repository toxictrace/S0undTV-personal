package p169S6;

import java.util.Map;
import java.util.NoSuchElementException;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: S6.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC2346H {
    /* JADX INFO: renamed from: a */
    public static final Object m10916a(Map map, Object obj) {
        AbstractC6232n.m31003e(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }
}
