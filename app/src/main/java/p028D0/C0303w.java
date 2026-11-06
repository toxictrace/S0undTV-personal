package p028D0;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: D0.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0303w {

    /* JADX INFO: renamed from: a */
    private final Map f1163a = new HashMap();

    /* JADX INFO: renamed from: b */
    private Map f1164b;

    /* JADX INFO: renamed from: a */
    public synchronized void m1281a(Map map) {
        this.f1164b = null;
        this.f1163a.clear();
        this.f1163a.putAll(map);
    }

    /* JADX INFO: renamed from: b */
    public synchronized Map m1282b() {
        try {
            if (this.f1164b == null) {
                this.f1164b = Collections.unmodifiableMap(new HashMap(this.f1163a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f1164b;
    }
}
