package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4955z {

    /* JADX INFO: renamed from: a */
    final Map f21695a = new HashMap();

    /* JADX INFO: renamed from: b */
    final C4612M f21696b = new C4612M();

    public C4955z() {
        m25107a(new C4937x());
        m25107a(new C4504A());
        m25107a(new C4513B());
        m25107a(new C4549F());
        m25107a(new C4594K());
        m25107a(new C4603L());
        m25107a(new C4621N());
    }

    /* JADX INFO: renamed from: a */
    final void m25107a(AbstractC4946y abstractC4946y) {
        Iterator it = abstractC4946y.f21690a.iterator();
        while (it.hasNext()) {
            this.f21695a.put(((EnumC4630O) it.next()).m23879f().toString(), abstractC4946y);
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC4883r m25108b(C4676T1 c4676t1, InterfaceC4883r interfaceC4883r) {
        AbstractC4913u2.m24973l(c4676t1);
        if (!(interfaceC4883r instanceof C4892s)) {
            return interfaceC4883r;
        }
        C4892s c4892s = (C4892s) interfaceC4883r;
        ArrayList arrayListM24763c = c4892s.m24763c();
        String strM24762a = c4892s.m24762a();
        Map map = this.f21695a;
        return (map.containsKey(strM24762a) ? (AbstractC4946y) map.get(strM24762a) : this.f21696b).mo23505a(strM24762a, c4676t1, arrayListM24763c);
    }
}
