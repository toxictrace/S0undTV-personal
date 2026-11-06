package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4522C implements Comparator {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractC4820k f20920n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C4676T1 f20921o;

    C4522C(AbstractC4820k abstractC4820k, C4676T1 c4676t1) {
        this.f20920n = abstractC4820k;
        this.f20921o = c4676t1;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        InterfaceC4883r interfaceC4883r = (InterfaceC4883r) obj;
        InterfaceC4883r interfaceC4883r2 = (InterfaceC4883r) obj2;
        if (interfaceC4883r instanceof C4928w) {
            return !(interfaceC4883r2 instanceof C4928w) ? 1 : 0;
        }
        if (interfaceC4883r2 instanceof C4928w) {
            return -1;
        }
        AbstractC4820k abstractC4820k = this.f20920n;
        return abstractC4820k == null ? interfaceC4883r.mo24541b().compareTo(interfaceC4883r2.mo24541b()) : (int) AbstractC4913u2.m24970i(abstractC4820k.mo23789a(this.f20921o, Arrays.asList(interfaceC4883r, interfaceC4883r2)).mo24542d().doubleValue());
    }
}
