package p398q7;

import p160R6.C2283o;

/* JADX INFO: renamed from: q7.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7082z {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7078x m33393a(InterfaceC6976B0 interfaceC6976B0) {
        return new C7080y(interfaceC6976B0);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC7078x m33394b(InterfaceC6976B0 interfaceC6976B0, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            interfaceC6976B0 = null;
        }
        return m33393a(interfaceC6976B0);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m33395c(InterfaceC7078x interfaceC7078x, Object obj) {
        Throwable thM10696d = C2283o.m10696d(obj);
        return thM10696d == null ? interfaceC7078x.mo33392H0(obj) : interfaceC7078x.mo33391F0(thM10696d);
    }
}
