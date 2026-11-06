package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.H6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5030H6 {

    /* JADX INFO: renamed from: a */
    private final C5140X2 f21902a;

    public C5030H6(C5140X2 c5140x2) {
        this.f21902a = c5140x2;
    }

    /* JADX INFO: renamed from: a */
    final void m25259a() {
        C5140X2 c5140x2 = this.f21902a;
        c5140x2.mo25155b().mo25160h();
        if (m25263e()) {
            if (m25262d()) {
                c5140x2.m25423x().f21843x.m25194b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                c5140x2.m25396B().m26040t("auto", "_cmpx", bundle);
            } else {
                String strM25193a = c5140x2.m25423x().f21843x.m25193a();
                if (TextUtils.isEmpty(strM25193a)) {
                    c5140x2.mo25154a().m25588p().m25570a("Cache still valid but referrer not found");
                } else {
                    long jM25167a = c5140x2.m25423x().f21844y.m25167a() / 3600000;
                    Uri uri = Uri.parse(strM25193a);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", (jM25167a - 1) * 3600000);
                    Object obj = pair.first;
                    c5140x2.m25396B().m26040t(obj == null ? "app" : (String) obj, "_cmp", (Bundle) pair.second);
                }
                c5140x2.m25423x().f21843x.m25194b(null);
            }
            c5140x2.m25423x().f21844y.m25168b(0L);
        }
    }

    /* JADX INFO: renamed from: b */
    final void m25260b(String str, Bundle bundle) {
        String string;
        C5140X2 c5140x2 = this.f21902a;
        c5140x2.mo25155b().mo25160h();
        if (c5140x2.m25411g()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        c5140x2.m25423x().f21843x.m25194b(string);
        c5140x2.m25423x().f21844y.m25168b(c5140x2.mo25158f().mo23442a());
    }

    /* JADX INFO: renamed from: c */
    final void m25261c() {
        if (m25263e() && m25262d()) {
            this.f21902a.m25423x().f21843x.m25194b(null);
        }
    }

    /* JADX INFO: renamed from: d */
    final boolean m25262d() {
        if (!m25263e()) {
            return false;
        }
        C5140X2 c5140x2 = this.f21902a;
        return c5140x2.mo25158f().mo23442a() - c5140x2.m25423x().f21844y.m25167a() > c5140x2.m25422w().m25532D(null, AbstractC5185d2.f22332k0);
    }

    /* JADX INFO: renamed from: e */
    final boolean m25263e() {
        return this.f21902a.m25423x().f21844y.m25167a() > 0;
    }
}
