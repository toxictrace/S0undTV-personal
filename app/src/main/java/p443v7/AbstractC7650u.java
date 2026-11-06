package p443v7;

import java.util.List;
import p160R6.C2272d;
import p398q7.AbstractC6996L0;

/* JADX INFO: renamed from: v7.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7650u {
    /* JADX INFO: renamed from: a */
    private static final AbstractC7651v m35314a(Throwable th, String str) throws Throwable {
        if (th != null) {
            throw th;
        }
        m35317d();
        throw new C2272d();
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ AbstractC7651v m35315b(Throwable th, String str, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            th = null;
        }
        if ((i8 & 2) != 0) {
            str = null;
        }
        return m35314a(th, str);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m35316c(AbstractC6996L0 abstractC6996L0) {
        return abstractC6996L0.mo33189j1() instanceof AbstractC7651v;
    }

    /* JADX INFO: renamed from: d */
    public static final Void m35317d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC6996L0 m35318e(InterfaceC7648s interfaceC7648s, List list) {
        try {
            return interfaceC7648s.mo33778b(list);
        } catch (Throwable th) {
            return m35314a(th, interfaceC7648s.mo33777a());
        }
    }
}
