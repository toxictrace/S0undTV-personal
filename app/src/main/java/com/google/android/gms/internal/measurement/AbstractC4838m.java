package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC4838m {
    /* JADX INFO: renamed from: a */
    public static InterfaceC4883r m24663a(InterfaceC4847n interfaceC4847n, InterfaceC4883r interfaceC4883r, C4676T1 c4676t1, List list) {
        if (interfaceC4847n.mo24549r(interfaceC4883r.mo24541b())) {
            InterfaceC4883r interfaceC4883rMo24545l = interfaceC4847n.mo24545l(interfaceC4883r.mo24541b());
            if (interfaceC4883rMo24545l instanceof AbstractC4820k) {
                return ((AbstractC4820k) interfaceC4883rMo24545l).mo23789a(c4676t1, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", interfaceC4883r.mo24541b()));
        }
        if (!"hasOwnProperty".equals(interfaceC4883r.mo24541b())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", interfaceC4883r.mo24541b()));
        }
        AbstractC4913u2.m24962a("hasOwnProperty", 1, list);
        return interfaceC4847n.mo24549r(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b()) ? InterfaceC4883r.f21549h : InterfaceC4883r.f21550i;
    }

    /* JADX INFO: renamed from: b */
    public static Iterator m24664b(Map map) {
        return new C4829l(map.keySet().iterator());
    }
}
