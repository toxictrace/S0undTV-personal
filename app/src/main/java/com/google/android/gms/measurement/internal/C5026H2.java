package com.google.android.gms.measurement.internal;

import p282e4.C5985d;
import p282e4.C5986e;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.H2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5026H2 {

    /* JADX INFO: renamed from: a */
    final C5140X2 f21896a;

    C5026H2(C5293q6 c5293q6) {
        this.f21896a = c5293q6.m25657g0();
    }

    /* JADX INFO: renamed from: a */
    final boolean m25258a() {
        try {
            C5140X2 c5140x2 = this.f21896a;
            C5985d c5985dM30038a = C5986e.m30038a(c5140x2.mo25157e());
            if (c5985dM30038a != null) {
                return c5985dM30038a.m30035d("com.android.vending", 128).versionCode >= 80837300;
            }
            c5140x2.mo25154a().m25595w().m25570a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e9) {
            this.f21896a.mo25154a().m25595w().m25571b("Failed to retrieve Play Store version for Install Referrer", e9);
            return false;
        }
    }
}
