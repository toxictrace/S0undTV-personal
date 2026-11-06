package p209X1;

import android.os.Bundle;
import java.util.List;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X1.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2790j {
    /* JADX INFO: renamed from: a */
    public static Bundle m13198a(Bundle bundle) {
        AbstractC6232n.m31003e(bundle, "source");
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static final void m13199b(Bundle bundle, Bundle bundle2) {
        AbstractC6232n.m31003e(bundle2, "from");
        bundle.putAll(bundle2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m13200c(Bundle bundle, String str, Bundle bundle2) {
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(bundle2, "value");
        bundle.putBundle(str, bundle2);
    }

    /* JADX INFO: renamed from: d */
    public static final void m13201d(Bundle bundle, String str, List list) {
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(list, "value");
        bundle.putStringArrayList(str, AbstractC2791k.m13203a(list));
    }

    /* JADX INFO: renamed from: e */
    public static final void m13202e(Bundle bundle, String str) {
        AbstractC6232n.m31003e(str, "key");
        bundle.remove(str);
    }
}
