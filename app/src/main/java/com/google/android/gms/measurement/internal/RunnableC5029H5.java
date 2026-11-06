package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.H5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5029H5 implements Runnable {

    /* JADX INFO: renamed from: n */
    final long f21899n;

    /* JADX INFO: renamed from: o */
    final long f21900o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ C5037I5 f21901p;

    RunnableC5029H5(C5037I5 c5037i5, long j8, long j9) {
        Objects.requireNonNull(c5037i5);
        this.f21901p = c5037i5;
        this.f21899n = j8;
        this.f21900o = j9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21901p.f21911b.f21719a.mo25155b().m25375t(new Runnable() { // from class: com.google.android.gms.measurement.internal.G5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                RunnableC5029H5 runnableC5029H5 = this.f21892n;
                C5074N5 c5074n5 = runnableC5029H5.f21901p.f21911b;
                c5074n5.mo25160h();
                C5140X2 c5140x2 = c5074n5.f21719a;
                c5140x2.mo25154a().m25594v().m25570a("Application going to the background");
                c5140x2.m25423x().f21839t.m26071b(true);
                c5074n5.m25299o(true);
                if (!c5140x2.m25422w().m25542N()) {
                    long j8 = runnableC5029H5.f21900o;
                    C5060L5 c5060l5 = c5074n5.f21988f;
                    c5060l5.m25275d(false, false, j8);
                    c5060l5.m25273b(j8);
                }
                c5140x2.mo25154a().m25593u().m25571b("Application backgrounded at: timestamp_millis", Long.valueOf(runnableC5029H5.f21899n));
                C5140X2 c5140x3 = c5074n5.f21719a;
                C5347x4 c5347x4M25396B = c5140x3.m25396B();
                c5347x4M25396B.mo25160h();
                C5140X2 c5140x4 = c5347x4M25396B.f21719a;
                c5347x4M25396B.m25484j();
                C5340w5 c5340w5M25404J = c5140x4.m25404J();
                c5340w5M25404J.mo25160h();
                c5340w5M25404J.m25484j();
                if (!c5340w5M25404J.m25982y() || c5340w5M25404J.f21719a.m25397C().m26123W() >= 242600) {
                    c5140x4.m25404J().m25977t();
                }
                if (c5140x2.m25422w().m25536H(null, AbstractC5185d2.f22278O0)) {
                    long jM25532D = c5140x2.m25397C().m26117P(c5140x2.mo25157e().getPackageName(), c5140x2.m25422w().m25546R()) ? 1000L : c5140x2.m25422w().m25532D(c5140x2.mo25157e().getPackageName(), AbstractC5185d2.f22257E);
                    c5140x2.mo25154a().m25595w().m25571b("[sgtm] Scheduling batch upload with minimum latency in millis", Long.valueOf(jM25532D));
                    c5140x3.m25408N().m25199o(jM25532D);
                }
            }
        });
    }
}
