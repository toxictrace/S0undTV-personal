package p398q7;

import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p452w7.AbstractC7736b;

/* JADX INFO: renamed from: q7.b1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7029b1 {
    /* JADX INFO: renamed from: a */
    public static final C7023Z0 m33245a(long j8, InterfaceC7020Y interfaceC7020Y, InterfaceC6976B0 interfaceC6976B0) {
        return new C7023Z0("Timed out waiting for " + j8 + " ms", interfaceC6976B0);
    }

    /* JADX INFO: renamed from: b */
    private static final Object m33246b(RunnableC7026a1 runnableC7026a1, InterfaceC6127p interfaceC6127p) {
        AbstractC6982E0.m33070d(runnableC7026a1, AbstractC7022Z.m33235b(runnableC7026a1.f32845q.getContext()).mo33214Z(runnableC7026a1.f30716r, runnableC7026a1, runnableC7026a1.getContext()));
        return AbstractC7736b.m35628e(runnableC7026a1, runnableC7026a1, interfaceC6127p);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m33247c(long j8, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        if (j8 <= 0) {
            throw new C7023Z0("Timed out immediately");
        }
        Object objM33246b = m33246b(new RunnableC7026a1(j8, interfaceC2717e), interfaceC6127p);
        if (objM33246b == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33246b;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m33248d(long j8, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        return m33247c(AbstractC7022Z.m33236c(j8), interfaceC6127p, interfaceC2717e);
    }
}
