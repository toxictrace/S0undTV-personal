package p336k0;

import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC3594i;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: k0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6509d extends AbstractC6512g {

    /* JADX INFO: renamed from: o */
    private final ViewGroup f28720o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6509d(ComponentCallbacksC3594i componentCallbacksC3594i, ViewGroup viewGroup) {
        super(componentCallbacksC3594i, "Attempting to use <fragment> tag to add fragment " + componentCallbacksC3594i + " to container " + viewGroup);
        AbstractC6232n.m31003e(componentCallbacksC3594i, "fragment");
        this.f28720o = viewGroup;
    }
}
