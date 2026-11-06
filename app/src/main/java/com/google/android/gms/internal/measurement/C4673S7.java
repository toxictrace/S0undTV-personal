package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.S7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4673S7 {

    /* JADX INFO: renamed from: a */
    final TreeMap f21168a = new TreeMap();

    /* JADX INFO: renamed from: b */
    final TreeMap f21169b = new TreeMap();

    /* JADX INFO: renamed from: c */
    private static final int m23992c(C4676T1 c4676t1, C4874q c4874q, InterfaceC4883r interfaceC4883r) {
        InterfaceC4883r interfaceC4883rMo23789a = c4874q.mo23789a(c4676t1, Collections.singletonList(interfaceC4883r));
        if (interfaceC4883rMo23789a instanceof C4811j) {
            return AbstractC4913u2.m24968g(interfaceC4883rMo23789a.mo24542d().doubleValue());
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m23993a(String str, int i8, C4874q c4874q, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f21169b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.f21168a;
        }
        if (treeMap.containsKey(Integer.valueOf(i8))) {
            i8 = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i8), c4874q);
    }

    /* JADX INFO: renamed from: b */
    public final void m23994b(C4676T1 c4676t1, C4748c c4748c) {
        C4951y4 c4951y4 = new C4951y4(c4748c);
        TreeMap treeMap = this.f21168a;
        for (Integer num : treeMap.keySet()) {
            C4739b c4739bClone = c4748c.m24423c().clone();
            int iM23992c = m23992c(c4676t1, (C4874q) treeMap.get(num), c4951y4);
            if (iM23992c == 2 || iM23992c == -1) {
                c4748c.m24424d(c4739bClone);
            }
        }
        TreeMap treeMap2 = this.f21169b;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            m23992c(c4676t1, (C4874q) treeMap2.get((Integer) it.next()), c4951y4);
        }
    }
}
