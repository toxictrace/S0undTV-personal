package p434u7;

import kotlin.coroutines.jvm.internal.AbstractC6550a;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6218F;
import p425t7.InterfaceC7385f;
import p443v7.AbstractC7622L;

/* JADX INFO: renamed from: u7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7461f {
    /* JADX INFO: renamed from: b */
    public static final Object m35126b(InterfaceC2721i interfaceC2721i, Object obj, Object obj2, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        Object objM35207i = AbstractC7622L.m35207i(interfaceC2721i, obj2);
        try {
            C7480y c7480y = new C7480y(interfaceC2717e, interfaceC2721i);
            Object objD = !(interfaceC6127p instanceof AbstractC6550a) ? AbstractC2870b.m13421d(interfaceC6127p, obj, c7480y) : ((InterfaceC6127p) AbstractC6218F.m30968a(interfaceC6127p, 2)).invoke(obj, c7480y);
            AbstractC7622L.m35204f(interfaceC2721i, objM35207i);
            if (objD == AbstractC2870b.m13422e()) {
                AbstractC6557h.m32030c(interfaceC2717e);
            }
            return objD;
        } catch (Throwable th) {
            AbstractC7622L.m35204f(interfaceC2721i, objM35207i);
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m35127c(InterfaceC2721i interfaceC2721i, Object obj, Object obj2, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e, int i8, Object obj3) {
        if ((i8 & 4) != 0) {
            obj2 = AbstractC7622L.m35205g(interfaceC2721i);
        }
        return m35126b(interfaceC2721i, obj, obj2, interfaceC6127p, interfaceC2717e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC7385f m35128d(InterfaceC7385f interfaceC7385f, InterfaceC2721i interfaceC2721i) {
        return ((interfaceC7385f instanceof C7479x) || (interfaceC7385f instanceof C7472q)) ? interfaceC7385f : new C7481z(interfaceC7385f, interfaceC2721i);
    }
}
