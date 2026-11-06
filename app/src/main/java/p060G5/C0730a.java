package p060G5;

import p051F5.InterfaceC0509U;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: G5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0730a {

    /* JADX INFO: renamed from: a */
    public static final C0730a f3171a = new C0730a();

    /* JADX INFO: renamed from: b */
    public static InterfaceC0509U f3172b;

    private C0730a() {
    }

    /* JADX INFO: renamed from: b */
    public static final void m3441b() {
        try {
            if (f3172b == null) {
                f3171a.m3443c(InterfaceC0509U.f2204a.m2537a());
            }
            C0730a c0730a = f3171a;
            if (c0730a.m3442a().mo2534a()) {
                c0730a.m3442a().mo2535b();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC0509U m3442a() {
        InterfaceC0509U interfaceC0509U = f3172b;
        if (interfaceC0509U != null) {
            return interfaceC0509U;
        }
        AbstractC6232n.m31013o("sharedSessionRepository");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m3443c(InterfaceC0509U interfaceC0509U) {
        AbstractC6232n.m31003e(interfaceC0509U, "<set-?>");
        f3172b = interfaceC0509U;
    }
}
