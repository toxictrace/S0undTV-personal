package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.I5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5037I5 {

    /* JADX INFO: renamed from: a */
    private RunnableC5029H5 f21910a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5074N5 f21911b;

    C5037I5(C5074N5 c5074n5) {
        Objects.requireNonNull(c5074n5);
        this.f21911b = c5074n5;
    }

    /* JADX INFO: renamed from: a */
    final void m25265a() {
        C5074N5 c5074n5 = this.f21911b;
        c5074n5.mo25160h();
        RunnableC5029H5 runnableC5029H5 = this.f21910a;
        if (runnableC5029H5 != null) {
            c5074n5.m25304t().removeCallbacks(runnableC5029H5);
        }
        C5140X2 c5140x2 = c5074n5.f21719a;
        c5140x2.m25423x().f21839t.m26071b(false);
        c5074n5.m25299o(false);
        if (c5140x2.m25422w().m25536H(null, AbstractC5185d2.f22290U0)) {
            C5140X2 c5140x3 = c5074n5.f21719a;
            if (c5140x3.m25396B().m26045v0()) {
                c5140x2.mo25154a().m25595w().m25570a("Retrying trigger URI registration in foreground");
                c5140x3.m25396B().m26049x0();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    final void m25266b(long j8) {
        C5074N5 c5074n5 = this.f21911b;
        this.f21910a = new RunnableC5029H5(this, c5074n5.f21719a.mo25158f().mo23442a(), j8);
        c5074n5.m25304t().postDelayed(this.f21910a, 2000L);
    }
}
