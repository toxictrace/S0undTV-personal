package p443v7;

import p205W6.InterfaceC2721i;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: v7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7634e implements InterfaceC7001O {

    /* JADX INFO: renamed from: n */
    private final InterfaceC2721i f32871n;

    public C7634e(InterfaceC2721i interfaceC2721i) {
        this.f32871n = interfaceC2721i;
    }

    @Override // p398q7.InterfaceC7001O
    /* JADX INFO: renamed from: h */
    public InterfaceC2721i mo33193h() {
        return this.f32871n;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + mo33193h() + ')';
    }
}
