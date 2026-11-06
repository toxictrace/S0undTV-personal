package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4611L7 extends AbstractC4820k {

    /* JADX INFO: renamed from: p */
    final boolean f21026p;

    /* JADX INFO: renamed from: q */
    final boolean f21027q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ C4620M7 f21028r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4611L7(C4620M7 c4620m7, boolean z8, boolean z9) {
        super("log");
        Objects.requireNonNull(c4620m7);
        this.f21028r = c4620m7;
        this.f21026p = z8;
        this.f21027q = z9;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x008f A[LOOP:0: B:23:0x0085->B:25:0x008f, LOOP_END] */
    @Override // com.google.android.gms.internal.measurement.AbstractC4820k
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23789a(C4676T1 c4676t1, List list) {
        int i8;
        int i9;
        String strMo24541b;
        ArrayList arrayList;
        AbstractC4913u2.m24963b("log", 1, list);
        if (list.size() == 1) {
            C4620M7 c4620m7 = this.f21028r;
            c4620m7.m23846g().mo24761a(3, c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24541b(), Collections.EMPTY_LIST, this.f21026p, this.f21027q);
            return InterfaceC4883r.f21544c;
        }
        int iM24968g = AbstractC4913u2.m24968g(c4676t1.m23996a((InterfaceC4883r) list.get(0)).mo24542d().doubleValue());
        if (iM24968g != 2) {
            i8 = 3;
            if (iM24968g == 3) {
                i9 = 1;
            } else if (iM24968g == 5) {
                i9 = 5;
            } else if (iM24968g == 6) {
                i9 = 2;
            }
            strMo24541b = c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24541b();
            if (list.size() == 2) {
                C4620M7 c4620m8 = this.f21028r;
                c4620m8.m23846g().mo24761a(i9, strMo24541b, Collections.EMPTY_LIST, this.f21026p, this.f21027q);
                return InterfaceC4883r.f21544c;
            }
            arrayList = new ArrayList();
            for (int i10 = 2; i10 < Math.min(list.size(), 5); i10++) {
                arrayList.add(c4676t1.m23996a((InterfaceC4883r) list.get(i10)).mo24541b());
            }
            this.f21028r.m23846g().mo24761a(i9, strMo24541b, arrayList, this.f21026p, this.f21027q);
            return InterfaceC4883r.f21544c;
        }
        i8 = 4;
        i9 = i8;
        strMo24541b = c4676t1.m23996a((InterfaceC4883r) list.get(1)).mo24541b();
        if (list.size() == 2) {
            C4620M7 c4620m9 = this.f21028r;
            c4620m9.m23846g().mo24761a(i9, strMo24541b, Collections.EMPTY_LIST, this.f21026p, this.f21027q);
            return InterfaceC4883r.f21544c;
        }
        arrayList = new ArrayList();
        while (i10 < Math.min(list.size(), 5)) {
            arrayList.add(c4676t1.m23996a((InterfaceC4883r) list.get(i10)).mo24541b());
        }
        this.f21028r.m23846g().mo24761a(i9, strMo24541b, arrayList, this.f21026p, this.f21027q);
        return InterfaceC4883r.f21544c;
    }
}
