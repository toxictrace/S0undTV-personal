package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4874q extends AbstractC4820k implements InterfaceC4847n {

    /* JADX INFO: renamed from: p */
    protected final List f21530p;

    /* JADX INFO: renamed from: q */
    protected final List f21531q;

    /* JADX INFO: renamed from: r */
    protected C4676T1 f21532r;

    private C4874q(C4874q c4874q) {
        super(c4874q.f21445n);
        ArrayList arrayList = new ArrayList(c4874q.f21530p.size());
        this.f21530p = arrayList;
        arrayList.addAll(c4874q.f21530p);
        ArrayList arrayList2 = new ArrayList(c4874q.f21531q.size());
        this.f21531q = arrayList2;
        arrayList2.addAll(c4874q.f21531q);
        this.f21532r = c4874q.f21532r;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4820k
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23789a(C4676T1 c4676t1, List list) {
        C4676T1 c4676t1M23998c = this.f21532r.m23998c();
        int i8 = 0;
        while (true) {
            List list2 = this.f21530p;
            if (i8 >= list2.size()) {
                break;
            }
            if (i8 < list.size()) {
                c4676t1M23998c.m24001f((String) list2.get(i8), c4676t1.m23996a((InterfaceC4883r) list.get(i8)));
            } else {
                c4676t1M23998c.m24001f((String) list2.get(i8), InterfaceC4883r.f21544c);
            }
            i8++;
        }
        for (InterfaceC4883r interfaceC4883r : this.f21531q) {
            InterfaceC4883r interfaceC4883rM23996a = c4676t1M23998c.m23996a(interfaceC4883r);
            if (interfaceC4883rM23996a instanceof C4892s) {
                interfaceC4883rM23996a = c4676t1M23998c.m23996a(interfaceC4883r);
            }
            if (interfaceC4883rM23996a instanceof C4793h) {
                return ((C4793h) interfaceC4883rM23996a).m24619a();
            }
        }
        return InterfaceC4883r.f21544c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4820k, com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: m */
    public final InterfaceC4883r mo24546m() {
        return new C4874q(this);
    }

    public C4874q(String str, List list, List list2, C4676T1 c4676t1) {
        super(str);
        this.f21530p = new ArrayList();
        this.f21532r = c4676t1;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f21530p.add(((InterfaceC4883r) it.next()).mo24541b());
            }
        }
        this.f21531q = new ArrayList(list2);
    }
}
