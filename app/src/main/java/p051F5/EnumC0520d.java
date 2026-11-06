package p051F5;

import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p396q5.InterfaceC6966f;

/* JADX INFO: renamed from: F5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0520d implements InterfaceC6966f {
    COLLECTION_UNKNOWN(0),
    COLLECTION_SDK_NOT_INSTALLED(1),
    COLLECTION_ENABLED(2),
    COLLECTION_DISABLED(3),
    COLLECTION_DISABLED_REMOTE(4),
    COLLECTION_SAMPLED(5);


    /* JADX INFO: renamed from: v */
    private static final /* synthetic */ InterfaceC2980a f2313v = AbstractC2981b.m13799a(m2588b());

    /* JADX INFO: renamed from: n */
    private final int f2314n;

    EnumC0520d(int i8) {
        this.f2314n = i8;
    }

    @Override // p396q5.InterfaceC6966f
    /* JADX INFO: renamed from: e */
    public int mo2589e() {
        return this.f2314n;
    }
}
