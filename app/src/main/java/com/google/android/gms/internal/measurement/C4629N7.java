package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.N7 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4629N7 extends AbstractC4820k {

    /* JADX INFO: renamed from: p */
    private final Callable f21040p;

    public C4629N7(String str, Callable callable) {
        super("internal.appMetadata");
        this.f21040p = callable;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4820k
    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r mo23789a(C4676T1 c4676t1, List list) {
        try {
            return AbstractC4693V2.m24043a(this.f21040p.call());
        } catch (Exception unused) {
            return InterfaceC4883r.f21544c;
        }
    }
}
