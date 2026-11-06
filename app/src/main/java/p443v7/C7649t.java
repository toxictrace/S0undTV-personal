package p443v7;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import p370n7.AbstractC6746g;
import p398q7.AbstractC6996L0;

/* JADX INFO: renamed from: v7.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7649t {

    /* JADX INFO: renamed from: a */
    public static final C7649t f32904a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC6996L0 f32905b;

    static {
        C7649t c7649t = new C7649t();
        f32904a = c7649t;
        AbstractC7616F.m35188f("kotlinx.coroutines.fast.service.loader", true);
        f32905b = c7649t.m35313a();
    }

    private C7649t() {
    }

    /* JADX INFO: renamed from: a */
    private final AbstractC6996L0 m35313a() {
        Object next;
        AbstractC6996L0 abstractC6996L0M35318e;
        try {
            List listK = AbstractC6746g.m32388k(AbstractC6746g.m32380c(ServiceLoader.load(InterfaceC7648s.class, InterfaceC7648s.class.getClassLoader()).iterator()));
            Iterator it = listK.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iMo33779c = ((InterfaceC7648s) next).mo33779c();
                    do {
                        Object next2 = it.next();
                        int iMo33779c2 = ((InterfaceC7648s) next2).mo33779c();
                        if (iMo33779c < iMo33779c2) {
                            next = next2;
                            iMo33779c = iMo33779c2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            InterfaceC7648s interfaceC7648s = (InterfaceC7648s) next;
            if (interfaceC7648s != null && (abstractC6996L0M35318e = AbstractC7650u.m35318e(interfaceC7648s, listK)) != null) {
                return abstractC6996L0M35318e;
            }
            AbstractC7650u.m35315b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            AbstractC7650u.m35315b(th, null, 2, null);
            return null;
        }
    }
}
