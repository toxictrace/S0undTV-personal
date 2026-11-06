package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4831l1 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Bundle f21452r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Activity f21453s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ C4903t1 f21454t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4831l1(C4903t1 c4903t1, Bundle bundle, Activity activity) {
        super(c4903t1.f21574n, true);
        this.f21452r = bundle;
        this.f21453s = activity;
        Objects.requireNonNull(c4903t1);
        this.f21454t = c4903t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    final void mo23847a() {
        Bundle bundle;
        Bundle bundle2 = this.f21452r;
        if (bundle2 != null) {
            bundle = new Bundle();
            if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = bundle2.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        InterfaceC4929w0 interfaceC4929w0 = (InterfaceC4929w0) AbstractC3261n.m14643j(this.f21454t.f21574n.m24949j());
        Activity activity = this.f21453s;
        interfaceC4929w0.onActivityCreatedByScionActivityInfo(C4604L0.m23760d(activity), bundle, this.f21415o);
    }
}
