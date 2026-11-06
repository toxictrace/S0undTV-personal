package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import p239a4.AbstractC3261n;
import p408s.C7161a;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.C0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4984C0 extends AbstractC5001E1 {

    /* JADX INFO: renamed from: b */
    private final Map f21791b;

    /* JADX INFO: renamed from: c */
    private final Map f21792c;

    /* JADX INFO: renamed from: d */
    private long f21793d;

    public C4984C0(C5140X2 c5140x2) {
        super(c5140x2);
        this.f21792c = new C7161a();
        this.f21791b = new C7161a();
    }

    /* JADX INFO: renamed from: o */
    private final void m25177o(long j8, C5004E4 c5004e4) {
        if (c5004e4 == null) {
            this.f21719a.mo25154a().m25595w().m25570a("Not logging ad exposure. No active activity");
            return;
        }
        if (j8 < 1000) {
            this.f21719a.mo25154a().m25595w().m25571b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j8));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j8);
        C5365z6.m26099k0(c5004e4, bundle, true);
        this.f21719a.m25396B().m26040t("am", "_xa", bundle);
    }

    /* JADX INFO: renamed from: p */
    private final void m25178p(String str, long j8, C5004E4 c5004e4) {
        if (c5004e4 == null) {
            this.f21719a.mo25154a().m25595w().m25570a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j8 < 1000) {
            this.f21719a.mo25154a().m25595w().m25571b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j8));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j8);
        C5365z6.m26099k0(c5004e4, bundle, true);
        this.f21719a.m25396B().m26040t("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void m25185n(long j8) {
        Map map = this.f21791b;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            map.put((String) it.next(), Long.valueOf(j8));
        }
        if (map.isEmpty()) {
            return;
        }
        this.f21793d = j8;
    }

    /* JADX INFO: renamed from: i */
    public final void m25180i(String str, long j8) {
        if (str == null || str.length() == 0) {
            this.f21719a.mo25154a().m25587o().m25570a("Ad unit id must be a non-empty string");
        } else {
            this.f21719a.mo25155b().m25375t(new RunnableC5158a(this, str, j8));
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m25181j(String str, long j8) {
        if (str == null || str.length() == 0) {
            this.f21719a.mo25154a().m25587o().m25570a("Ad unit id must be a non-empty string");
        } else {
            this.f21719a.mo25155b().m25375t(new RunnableC5358z(this, str, j8));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m25182k(long j8) {
        C5004E4 c5004e4M25285q = this.f21719a.m25403I().m25285q(false);
        Map map = this.f21791b;
        for (String str : map.keySet()) {
            m25178p(str, j8 - ((Long) map.get(str)).longValue(), c5004e4M25285q);
        }
        if (!map.isEmpty()) {
            m25177o(j8 - this.f21793d, c5004e4M25285q);
        }
        m25185n(j8);
    }

    /* JADX INFO: renamed from: l */
    final /* synthetic */ void m25183l(String str, long j8) {
        mo25160h();
        AbstractC3261n.m14637d(str);
        Map map = this.f21792c;
        if (map.isEmpty()) {
            this.f21793d = j8;
        }
        Integer num = (Integer) map.get(str);
        if (num != null) {
            map.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (map.size() >= 100) {
            this.f21719a.mo25154a().m25590r().m25570a("Too many ads visible");
        } else {
            map.put(str, 1);
            this.f21791b.put(str, Long.valueOf(j8));
        }
    }

    /* JADX INFO: renamed from: m */
    final /* synthetic */ void m25184m(String str, long j8) {
        mo25160h();
        AbstractC3261n.m14637d(str);
        Map map = this.f21792c;
        Integer num = (Integer) map.get(str);
        if (num == null) {
            this.f21719a.mo25154a().m25587o().m25571b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        C5004E4 c5004e4M25285q = this.f21719a.m25403I().m25285q(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            map.put(str, Integer.valueOf(iIntValue));
            return;
        }
        map.remove(str);
        Map map2 = this.f21791b;
        Long l8 = (Long) map2.get(str);
        if (l8 == null) {
            this.f21719a.mo25154a().m25587o().m25570a("First ad unit exposure time was never set");
        } else {
            long jLongValue = j8 - l8.longValue();
            map2.remove(str);
            m25178p(str, jLongValue, c5004e4M25285q);
        }
        if (map.isEmpty()) {
            long j9 = this.f21793d;
            if (j9 == 0) {
                this.f21719a.mo25154a().m25587o().m25570a("First ad exposure time was never set");
            } else {
                m25177o(j8 - j9, c5004e4M25285q);
                this.f21793d = 0L;
            }
        }
    }
}
