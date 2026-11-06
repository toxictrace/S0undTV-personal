package p247b0;

import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: b0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4229c {

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f19845a;

    /* JADX INFO: renamed from: b */
    private final Set f19846b;

    public C4229c(SharedPreferences sharedPreferences, Set set) {
        AbstractC6232n.m31003e(sharedPreferences, "prefs");
        this.f19845a = sharedPreferences;
        this.f19846b = set;
    }

    /* JADX INFO: renamed from: a */
    public final Map m22212a() {
        Map<String, ?> all = this.f19845a.getAll();
        AbstractC6232n.m31002d(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Set set = this.f19846b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC2345G.m10920e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key2 = entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Set) {
                value = AbstractC2370p.m11093o0((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        return linkedHashMap2;
    }
}
