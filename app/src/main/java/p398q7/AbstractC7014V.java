package p398q7;

import p443v7.AbstractC7616F;
import p443v7.AbstractC7650u;

/* JADX INFO: renamed from: q7.V */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7014V {

    /* JADX INFO: renamed from: a */
    private static final boolean f30709a = AbstractC7616F.m35188f("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b */
    private static final InterfaceC7020Y f30710b = m33218b();

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7020Y m33217a() {
        return f30710b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private static final InterfaceC7020Y m33218b() {
        if (!f30709a) {
            return RunnableC7012U.f30707v;
        }
        AbstractC6996L0 abstractC6996L0M33279c = C7040f0.m33279c();
        return (AbstractC7650u.m35316c(abstractC6996L0M33279c) || !(abstractC6996L0M33279c instanceof InterfaceC7020Y)) ? RunnableC7012U.f30707v : (InterfaceC7020Y) abstractC6996L0M33279c;
    }
}
