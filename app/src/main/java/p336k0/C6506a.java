package p336k0;

import androidx.fragment.app.ComponentCallbacksC3594i;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: k0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6506a extends AbstractC6512g {

    /* JADX INFO: renamed from: o */
    private final String f28701o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6506a(ComponentCallbacksC3594i componentCallbacksC3594i, String str) {
        super(componentCallbacksC3594i, "Attempting to reuse fragment " + componentCallbacksC3594i + " with previous ID " + str);
        AbstractC6232n.m31003e(componentCallbacksC3594i, "fragment");
        AbstractC6232n.m31003e(str, "previousFragmentId");
        this.f28701o = str;
    }
}
