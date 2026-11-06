package p398q7;

import p443v7.C7615E;

/* JADX INFO: renamed from: q7.I0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6990I0 {

    /* JADX INFO: renamed from: a */
    private static final C7615E f30681a = new C7615E("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b */
    public static final C7615E f30682b = new C7615E("COMPLETING_WAITING_CHILDREN");

    /* JADX INFO: renamed from: c */
    private static final C7615E f30683c = new C7615E("COMPLETING_RETRY");

    /* JADX INFO: renamed from: d */
    private static final C7615E f30684d = new C7615E("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e */
    private static final C7615E f30685e = new C7615E("SEALED");

    /* JADX INFO: renamed from: f */
    private static final C7053k0 f30686f = new C7053k0(false);

    /* JADX INFO: renamed from: g */
    private static final C7053k0 f30687g = new C7053k0(true);

    /* JADX INFO: renamed from: g */
    public static final Object m33180g(Object obj) {
        return obj instanceof InterfaceC7079x0 ? new C7081y0((InterfaceC7079x0) obj) : obj;
    }

    /* JADX INFO: renamed from: h */
    public static final Object m33181h(Object obj) {
        InterfaceC7079x0 interfaceC7079x0;
        C7081y0 c7081y0 = obj instanceof C7081y0 ? (C7081y0) obj : null;
        return (c7081y0 == null || (interfaceC7079x0 = c7081y0.f30774a) == null) ? obj : interfaceC7079x0;
    }
}
