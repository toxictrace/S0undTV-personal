package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.InterfaceC4690V;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p272d4.C5868b;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.F2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5010F2 implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ InterfaceC4690V f21860n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ServiceConnection f21861o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ServiceConnectionC5018G2 f21862p;

    RunnableC5010F2(ServiceConnectionC5018G2 serviceConnectionC5018G2, InterfaceC4690V interfaceC4690V, ServiceConnection serviceConnection) {
        this.f21860n = interfaceC4690V;
        this.f21861o = serviceConnection;
        Objects.requireNonNull(serviceConnectionC5018G2);
        this.f21862p = serviceConnectionC5018G2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleMo23995w;
        ServiceConnectionC5018G2 serviceConnectionC5018G2 = this.f21862p;
        C5026H2 c5026h2 = serviceConnectionC5018G2.f21879b;
        C5140X2 c5140x2 = c5026h2.f21896a;
        c5140x2.mo25155b().mo25160h();
        Bundle bundle = new Bundle();
        String strM25255a = serviceConnectionC5018G2.m25255a();
        bundle.putString("package_name", strM25255a);
        try {
            bundleMo23995w = this.f21860n.mo23995w(bundle);
            if (bundleMo23995w == null) {
                c5140x2.mo25154a().m25587o().m25570a("Install Referrer Service returned a null response");
                bundleMo23995w = null;
            }
        } catch (Exception e9) {
            c5026h2.f21896a.mo25154a().m25587o().m25571b("Exception occurred while retrieving the Install Referrer", e9.getMessage());
        }
        C5140X2 c5140x3 = c5026h2.f21896a;
        c5140x3.mo25155b().mo25160h();
        C5140X2.m25390q();
        if (bundleMo23995w != null) {
            long j8 = bundleMo23995w.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j8 == 0) {
                c5140x3.mo25154a().m25590r().m25570a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleMo23995w.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    c5140x3.mo25154a().m25587o().m25570a("No referrer defined in Install Referrer response");
                } else {
                    c5140x3.mo25154a().m25595w().m25571b("InstallReferrer API result", string);
                    Bundle bundleM26143s0 = c5140x3.m25397C().m26143s0(Uri.parse("?".concat(string)));
                    if (bundleM26143s0 == null) {
                        c5140x3.mo25154a().m25587o().m25570a("No campaign params defined in Install Referrer result");
                    } else {
                        List listAsList = Arrays.asList(((String) AbstractC5185d2.f22324h1.m25442b(null)).split(","));
                        Iterator<String> it = bundleM26143s0.keySet().iterator();
                        while (it.hasNext()) {
                            if (listAsList.contains(it.next())) {
                                long j9 = bundleMo23995w.getLong("referrer_click_timestamp_server_seconds", 0L) * 1000;
                                if (j9 <= 0) {
                                    break;
                                }
                                bundleM26143s0.putLong("click_timestamp", j9);
                                break;
                            }
                        }
                        if (j8 == c5140x3.m25423x().f21826g.m25167a()) {
                            c5140x3.mo25154a().m25595w().m25570a("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (c5140x3.m25411g()) {
                            c5140x3.m25423x().f21826g.m25168b(j8);
                            c5140x3.mo25154a().m25595w().m25571b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            bundleM26143s0.putString("_cis", "referrer API v2");
                            c5140x3.m25396B().m26046w("auto", "_cmp", bundleM26143s0, strM25255a);
                        }
                    }
                }
            }
        }
        C5868b.m29429b().m29435c(c5140x3.mo25157e(), this.f21861o);
    }
}
