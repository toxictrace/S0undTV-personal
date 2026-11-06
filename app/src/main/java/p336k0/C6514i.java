package p336k0;

import androidx.fragment.app.ComponentCallbacksC3594i;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: k0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6514i extends AbstractC6512g {

    /* JADX INFO: renamed from: o */
    private final ComponentCallbacksC3594i f28723o;

    /* JADX INFO: renamed from: p */
    private final int f28724p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6514i(ComponentCallbacksC3594i componentCallbacksC3594i, ComponentCallbacksC3594i componentCallbacksC3594i2, int i8) {
        super(componentCallbacksC3594i, "Attempting to nest fragment " + componentCallbacksC3594i + " within the view of parent fragment " + componentCallbacksC3594i2 + " via container with ID " + i8 + " without using parent's childFragmentManager");
        AbstractC6232n.m31003e(componentCallbacksC3594i, "fragment");
        AbstractC6232n.m31003e(componentCallbacksC3594i2, "expectedParentFragment");
        this.f28723o = componentCallbacksC3594i2;
        this.f28724p = i8;
    }
}
