package p209X1;

import android.os.Bundle;
import java.util.List;
import java.util.Map;
import p160R6.C2272d;
import p169S6.AbstractC2345G;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2783c {
    /* JADX INFO: renamed from: a */
    public static Bundle m13175a(Bundle bundle) {
        AbstractC6232n.m31003e(bundle, "source");
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m13176b(Bundle bundle, String str) {
        AbstractC6232n.m31003e(str, "key");
        return bundle.containsKey(str);
    }

    /* JADX INFO: renamed from: c */
    public static final Bundle m13177c(Bundle bundle, String str) {
        AbstractC6232n.m31003e(str, "key");
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        AbstractC2784d.m13182a(str);
        throw new C2272d();
    }

    /* JADX INFO: renamed from: d */
    public static final Bundle m13178d(Bundle bundle, String str) {
        AbstractC6232n.m31003e(str, "key");
        return bundle.getBundle(str);
    }

    /* JADX INFO: renamed from: e */
    public static final List m13179e(Bundle bundle, String str) {
        AbstractC6232n.m31003e(str, "key");
        return bundle.getStringArrayList(str);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m13180f(Bundle bundle) {
        return bundle.isEmpty();
    }

    /* JADX INFO: renamed from: g */
    public static final Map m13181g(Bundle bundle) {
        Map mapD = AbstractC2345G.m10919d(bundle.size());
        for (String str : bundle.keySet()) {
            AbstractC6232n.m31000b(str);
            mapD.put(str, bundle.get(str));
        }
        return AbstractC2345G.m10917b(mapD);
    }
}
