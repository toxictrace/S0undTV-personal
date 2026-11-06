package p398q7;

import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.C2267A;
import p160R6.C2280l;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p389p7.AbstractC6924c;
import p389p7.C6922a;
import p389p7.EnumC6925d;

/* JADX INFO: renamed from: q7.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7022Z {
    /* JADX INFO: renamed from: a */
    public static final Object m33234a(long j8, InterfaceC2717e interfaceC2717e) {
        if (j8 <= 0) {
            return C2267A.f9604a;
        }
        C7062p c7062p = new C7062p(AbstractC2870b.m13420c(interfaceC2717e), 1);
        c7062p.m33365G();
        if (j8 < Long.MAX_VALUE) {
            m33235b(c7062p.getContext()).mo33228O(j8, c7062p);
        }
        Object objM33363A = c7062p.m33363A();
        if (objM33363A == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objM33363A == AbstractC2870b.m13422e() ? objM33363A : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC7020Y m33235b(InterfaceC2721i interfaceC2721i) {
        InterfaceC2721i.b bVarMo10367c = interfaceC2721i.mo10367c(InterfaceC2718f.f11419a);
        InterfaceC7020Y interfaceC7020Y = bVarMo10367c instanceof InterfaceC7020Y ? (InterfaceC7020Y) bVarMo10367c : null;
        return interfaceC7020Y == null ? AbstractC7014V.m33217a() : interfaceC7020Y;
    }

    /* JADX INFO: renamed from: c */
    public static final long m33236c(long j8) {
        boolean zM32867G = C6922a.m32867G(j8);
        if (zM32867G) {
            return C6922a.m32882s(C6922a.m32868H(j8, AbstractC6924c.m32908p(999999L, EnumC6925d.NANOSECONDS)));
        }
        if (zM32867G) {
            throw new C2280l();
        }
        return 0L;
    }
}
