package p402r2;

import java.util.Iterator;
import java.util.Set;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: r2.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC7097B {
    /* JADX INFO: renamed from: a */
    public static void m33493a(InterfaceC7098C interfaceC7098C, String str, Set set) {
        AbstractC6232n.m31003e(str, "id");
        AbstractC6232n.m31003e(set, "tags");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            interfaceC7098C.mo33495b(new C7096A((String) it.next(), str));
        }
    }
}
