package p071H7;

import java.util.Map;
import p035D7.InterfaceC0368d;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: H7.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0995k {

    /* JADX INFO: renamed from: a */
    private final Map f3931a = AbstractC0994j.m4335a(16);

    /* JADX INFO: renamed from: H7.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
    }

    /* JADX INFO: renamed from: a */
    public final Object m4336a(InterfaceC0368d interfaceC0368d, a aVar) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        AbstractC6232n.m31003e(aVar, "key");
        Map map = (Map) this.f3931a.get(interfaceC0368d);
        Object obj = map != null ? map.get(aVar) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public final Object m4337b(InterfaceC0368d interfaceC0368d, a aVar, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        AbstractC6232n.m31003e(aVar, "key");
        AbstractC6232n.m31003e(interfaceC6112a, "defaultValue");
        Object objM4336a = m4336a(interfaceC0368d, aVar);
        if (objM4336a != null) {
            return objM4336a;
        }
        Object objMo1354c = interfaceC6112a.mo1354c();
        m4338c(interfaceC0368d, aVar, objMo1354c);
        return objMo1354c;
    }

    /* JADX INFO: renamed from: c */
    public final void m4338c(InterfaceC0368d interfaceC0368d, a aVar, Object obj) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        AbstractC6232n.m31003e(aVar, "key");
        AbstractC6232n.m31003e(obj, "value");
        Map map = this.f3931a;
        Object objM4335a = map.get(interfaceC0368d);
        if (objM4335a == null) {
            objM4335a = AbstractC0994j.m4335a(2);
            map.put(interfaceC0368d, objM4335a);
        }
        ((Map) objM4335a).put(aVar, obj);
    }
}
