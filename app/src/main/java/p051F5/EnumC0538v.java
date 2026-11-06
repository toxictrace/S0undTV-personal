package p051F5;

import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p396q5.InterfaceC6966f;

/* JADX INFO: renamed from: F5.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0538v implements InterfaceC6966f {
    LOG_ENVIRONMENT_UNKNOWN(0),
    LOG_ENVIRONMENT_AUTOPUSH(1),
    LOG_ENVIRONMENT_STAGING(2),
    LOG_ENVIRONMENT_PROD(3);


    /* JADX INFO: renamed from: t */
    private static final /* synthetic */ InterfaceC2980a f2353t = AbstractC2981b.m13799a(m2609b());

    /* JADX INFO: renamed from: n */
    private final int f2354n;

    EnumC0538v(int i8) {
        this.f2354n = i8;
    }

    @Override // p396q5.InterfaceC6966f
    /* JADX INFO: renamed from: e */
    public int mo2589e() {
        return this.f2354n;
    }
}
