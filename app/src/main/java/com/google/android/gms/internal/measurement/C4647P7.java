package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.P7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4647P7 extends AbstractC4820k {

    /* JADX INFO: renamed from: p */
    private final C4932w3 f21132p;

    /* JADX INFO: renamed from: q */
    final Map f21133q;

    public C4647P7(C4932w3 c4932w3) {
        super("require");
        this.f21133q = new HashMap();
        this.f21132p = c4932w3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4820k
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23789a(C4676T1 c4676t1, List list) {
        InterfaceC4883r interfaceC4883r;
        AbstractC4913u2.m24962a("require", 1, list);
        String strMo24541b = c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b();
        Map map = this.f21133q;
        if (map.containsKey(strMo24541b)) {
            return (InterfaceC4883r) map.get(strMo24541b);
        }
        Map map2 = this.f21132p.f21683a;
        if (map2.containsKey(strMo24541b)) {
            try {
                interfaceC4883r = (InterfaceC4883r) ((Callable) map2.get(strMo24541b)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strMo24541b)));
            }
        } else {
            interfaceC4883r = InterfaceC4883r.f21544c;
        }
        if (interfaceC4883r instanceof AbstractC4820k) {
            this.f21133q.put(strMo24541b, (AbstractC4820k) interfaceC4883r);
        }
        return interfaceC4883r;
    }
}
