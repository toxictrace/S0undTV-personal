package p434u7;

import kotlin.coroutines.jvm.internal.InterfaceC6554e;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;

/* JADX INFO: renamed from: u7.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7480y implements InterfaceC2717e, InterfaceC6554e {

    /* JADX INFO: renamed from: n */
    private final InterfaceC2717e f32528n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC2721i f32529o;

    public C7480y(InterfaceC2717e interfaceC2717e, InterfaceC2721i interfaceC2721i) {
        this.f32528n = interfaceC2717e;
        this.f32529o = interfaceC2721i;
    }

    @Override // kotlin.coroutines.jvm.internal.InterfaceC6554e
    public InterfaceC6554e getCallerFrame() {
        InterfaceC2717e interfaceC2717e = this.f32528n;
        if (interfaceC2717e instanceof InterfaceC6554e) {
            return (InterfaceC6554e) interfaceC2717e;
        }
        return null;
    }

    @Override // p205W6.InterfaceC2717e
    public InterfaceC2721i getContext() {
        return this.f32529o;
    }

    @Override // p205W6.InterfaceC2717e
    public void resumeWith(Object obj) {
        this.f32528n.resumeWith(obj);
    }
}
