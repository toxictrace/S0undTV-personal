package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4612M extends AbstractC4946y {
    @Override // com.google.android.gms.internal.measurement.AbstractC4946y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23505a(String str, C4676T1 c4676t1, List list) {
        if (str == null || str.isEmpty() || !c4676t1.m23999d(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        InterfaceC4883r interfaceC4883rM24003h = c4676t1.m24003h(str);
        if (interfaceC4883rM24003h instanceof AbstractC4820k) {
            return ((AbstractC4820k) interfaceC4883rM24003h).mo23789a(c4676t1, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
