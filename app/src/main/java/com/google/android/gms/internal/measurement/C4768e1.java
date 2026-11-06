package com.google.android.gms.internal.measurement;

import java.util.Objects;
import p239a4.AbstractC3261n;
import p292f4.BinderC6072b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4768e1 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f21324r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Object f21325s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ C4912u1 f21326t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4768e1(C4912u1 c4912u1, boolean z8, int i8, String str, Object obj, Object obj2, Object obj3) {
        super(c4912u1, false);
        this.f21324r = str;
        this.f21325s = obj;
        Objects.requireNonNull(c4912u1);
        this.f21326t = c4912u1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        ((InterfaceC4929w0) AbstractC3261n.m14643j(this.f21326t.m24949j())).logHealthData(5, this.f21324r, BinderC6072b.m30588c0(this.f21325s), BinderC6072b.m30588c0(null), BinderC6072b.m30588c0(null));
    }
}
