package p336k0;

import androidx.fragment.app.ComponentCallbacksC3594i;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: k0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6512g extends RuntimeException {

    /* JADX INFO: renamed from: n */
    private final ComponentCallbacksC3594i f28721n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6512g(ComponentCallbacksC3594i componentCallbacksC3594i, String str) {
        super(str);
        AbstractC6232n.m31003e(componentCallbacksC3594i, "fragment");
        this.f28721n = componentCallbacksC3594i;
    }

    /* JADX INFO: renamed from: a */
    public final ComponentCallbacksC3594i m31866a() {
        return this.f28721n;
    }
}
