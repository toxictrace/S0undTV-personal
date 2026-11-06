package kotlin.coroutines.jvm.internal;

import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6559j extends AbstractC6550a {
    public AbstractC6559j(InterfaceC2717e interfaceC2717e) {
        super(interfaceC2717e);
        if (interfaceC2717e != null && interfaceC2717e.getContext() != C2722j.f11421n) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // p205W6.InterfaceC2717e
    public InterfaceC2721i getContext() {
        return C2722j.f11421n;
    }
}
