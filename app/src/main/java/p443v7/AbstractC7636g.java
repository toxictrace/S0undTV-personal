package p443v7;

import java.util.Iterator;
import p160R6.AbstractC2269a;
import p205W6.InterfaceC2721i;
import p398q7.AbstractC6997M;
import p398q7.InterfaceC6995L;

/* JADX INFO: renamed from: v7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7636g {
    /* JADX INFO: renamed from: a */
    public static final void m35246a(InterfaceC2721i interfaceC2721i, Throwable th) {
        Iterator it = AbstractC7635f.m35244a().iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC6995L) it.next()).mo33188c0(interfaceC2721i, th);
            } catch (Throwable th2) {
                AbstractC7635f.m35245b(AbstractC6997M.m33192b(th, th2));
            }
        }
        try {
            AbstractC2269a.m10681a(th, new C7637h(interfaceC2721i));
        } catch (Throwable unused) {
        }
        AbstractC7635f.m35245b(th);
    }
}
