package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import p184U3.C2542a;
import p239a4.AbstractC3261n;
import p358m4.EnumC6664v;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.E2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5002E2 extends AbstractC4979B3 {

    /* JADX INFO: renamed from: A */
    static final Pair f21821A = new Pair("", 0L);

    /* JADX INFO: renamed from: c */
    private SharedPreferences f21822c;

    /* JADX INFO: renamed from: d */
    private SharedPreferences f21823d;

    /* JADX INFO: renamed from: e */
    public C4986C2 f21824e;

    /* JADX INFO: renamed from: f */
    public final C4978B2 f21825f;

    /* JADX INFO: renamed from: g */
    public final C4978B2 f21826g;

    /* JADX INFO: renamed from: h */
    public final C4994D2 f21827h;

    /* JADX INFO: renamed from: i */
    private String f21828i;

    /* JADX INFO: renamed from: j */
    private boolean f21829j;

    /* JADX INFO: renamed from: k */
    private long f21830k;

    /* JADX INFO: renamed from: l */
    public final C4978B2 f21831l;

    /* JADX INFO: renamed from: m */
    public final C5361z2 f21832m;

    /* JADX INFO: renamed from: n */
    public final C4994D2 f21833n;

    /* JADX INFO: renamed from: o */
    public final C4970A2 f21834o;

    /* JADX INFO: renamed from: p */
    public final C5361z2 f21835p;

    /* JADX INFO: renamed from: q */
    public final C4978B2 f21836q;

    /* JADX INFO: renamed from: r */
    public final C4978B2 f21837r;

    /* JADX INFO: renamed from: s */
    public boolean f21838s;

    /* JADX INFO: renamed from: t */
    public final C5361z2 f21839t;

    /* JADX INFO: renamed from: u */
    public final C5361z2 f21840u;

    /* JADX INFO: renamed from: v */
    public final C4978B2 f21841v;

    /* JADX INFO: renamed from: w */
    public final C4994D2 f21842w;

    /* JADX INFO: renamed from: x */
    public final C4994D2 f21843x;

    /* JADX INFO: renamed from: y */
    public final C4978B2 f21844y;

    /* JADX INFO: renamed from: z */
    public final C4970A2 f21845z;

    C5002E2(C5140X2 c5140x2) {
        super(c5140x2);
        this.f21831l = new C4978B2(this, "session_timeout", 1800000L);
        this.f21832m = new C5361z2(this, "start_new_session", true);
        this.f21836q = new C4978B2(this, "last_pause_time", 0L);
        this.f21837r = new C4978B2(this, "session_id", 0L);
        this.f21833n = new C4994D2(this, "non_personalized_ads", null);
        this.f21834o = new C4970A2(this, "last_received_uri_timestamps_by_source", null);
        this.f21835p = new C5361z2(this, "allow_remote_dynamite", false);
        this.f21825f = new C4978B2(this, "first_open_time", 0L);
        this.f21826g = new C4978B2(this, "app_install_time", 0L);
        this.f21827h = new C4994D2(this, "app_instance_id", null);
        this.f21839t = new C5361z2(this, "app_backgrounded", false);
        this.f21840u = new C5361z2(this, "deep_link_retrieval_complete", false);
        this.f21841v = new C4978B2(this, "deep_link_retrieval_attempts", 0L);
        this.f21842w = new C4994D2(this, "firebase_feature_rollouts", null);
        this.f21843x = new C4994D2(this, "deferred_attribution_cache", null);
        this.f21844y = new C4978B2(this, "deferred_attribution_cache_timestamp", 0L);
        this.f21845z = new C4970A2(this, "default_event_parameters", null);
    }

    /* JADX INFO: renamed from: A */
    final boolean m25220A(long j8) {
        return j8 - this.f21831l.m25167a() > this.f21836q.m25167a();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4979B3
    /* JADX INFO: renamed from: i */
    protected final boolean mo25148i() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4979B3
    /* JADX INFO: renamed from: j */
    protected final void mo25169j() {
        C5140X2 c5140x2 = this.f21719a;
        SharedPreferences sharedPreferences = c5140x2.mo25157e().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f21822c = sharedPreferences;
        boolean z8 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f21838s = z8;
        if (!z8) {
            SharedPreferences.Editor editorEdit = this.f21822c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        c5140x2.m25422w();
        this.f21824e = new C4986C2(this, "health_monitor", Math.max(0L, ((Long) AbstractC5185d2.f22310d.m25442b(null)).longValue()), null);
    }

    /* JADX INFO: renamed from: o */
    final Pair m25221o(String str) {
        mo25160h();
        if (!m25229w().m25248o(EnumC6664v.AD_STORAGE)) {
            return new Pair("", Boolean.FALSE);
        }
        C5140X2 c5140x2 = this.f21719a;
        long jMo23444c = c5140x2.mo25158f().mo23444c();
        String str2 = this.f21828i;
        if (str2 != null && jMo23444c < this.f21830k) {
            return new Pair(str2, Boolean.valueOf(this.f21829j));
        }
        this.f21830k = jMo23444c + c5140x2.m25422w().m25532D(str, AbstractC5185d2.f22304b);
        C2542a.m12123b(true);
        try {
            C2542a.a aVarM12122a = C2542a.m12122a(c5140x2.mo25157e());
            this.f21828i = "";
            String strM12129a = aVarM12122a.m12129a();
            if (strM12129a != null) {
                this.f21828i = strM12129a;
            }
            this.f21829j = aVarM12122a.m12130b();
        } catch (Exception e9) {
            this.f21719a.mo25154a().m25594v().m25571b("Unable to get advertising id", e9);
            this.f21828i = "";
        }
        C2542a.m12123b(false);
        return new Pair(this.f21828i, Boolean.valueOf(this.f21829j));
    }

    /* JADX INFO: renamed from: p */
    protected final SharedPreferences m25222p() {
        mo25160h();
        m25171l();
        AbstractC3261n.m14643j(this.f21822c);
        return this.f21822c;
    }

    /* JADX INFO: renamed from: q */
    protected final SharedPreferences m25223q() {
        mo25160h();
        m25171l();
        if (this.f21823d == null) {
            C5140X2 c5140x2 = this.f21719a;
            String strValueOf = String.valueOf(c5140x2.mo25157e().getPackageName());
            C5273o2 c5273o2M25595w = c5140x2.mo25154a().m25595w();
            String strConcat = strValueOf.concat("_preferences");
            c5273o2M25595w.m25571b("Default prefs file", strConcat);
            this.f21823d = c5140x2.mo25157e().getSharedPreferences(strConcat, 0);
        }
        return this.f21823d;
    }

    /* JADX INFO: renamed from: r */
    final SparseArray m25224r() {
        Bundle bundleM25152a = this.f21834o.m25152a();
        int[] intArray = bundleM25152a.getIntArray("uriSources");
        long[] longArray = bundleM25152a.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            this.f21719a.mo25154a().m25587o().m25570a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i8 = 0; i8 < intArray.length; i8++) {
            sparseArray.put(intArray[i8], Long.valueOf(longArray[i8]));
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: s */
    final void m25225s(Boolean bool) {
        mo25160h();
        SharedPreferences.Editor editorEdit = m25222p().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: t */
    final Boolean m25226t() {
        mo25160h();
        if (m25222p().contains("measurement_enabled")) {
            return Boolean.valueOf(m25222p().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    final C5350y m25227u() {
        mo25160h();
        return C5350y.m26053g(m25222p().getString("dma_consent_settings", null));
    }

    /* JADX INFO: renamed from: v */
    final boolean m25228v(int i8) {
        return C5003E3.m25242u(i8, m25222p().getInt("consent_source", 100));
    }

    /* JADX INFO: renamed from: w */
    final C5003E3 m25229w() {
        mo25160h();
        return C5003E3.m25236f(m25222p().getString("consent_settings", "G1"), m25222p().getInt("consent_source", 100));
    }

    /* JADX INFO: renamed from: x */
    protected final boolean m25230x(C5081O5 c5081o5) {
        mo25160h();
        String string = m25222p().getString("stored_tcf_param", "");
        String strM25308a = c5081o5.m25308a();
        if (strM25308a.equals(string)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = m25222p().edit();
        editorEdit.putString("stored_tcf_param", strM25308a);
        editorEdit.apply();
        return true;
    }

    /* JADX INFO: renamed from: y */
    final void m25231y(boolean z8) {
        mo25160h();
        this.f21719a.mo25154a().m25595w().m25571b("App measurement setting deferred collection", Boolean.valueOf(z8));
        SharedPreferences.Editor editorEdit = m25222p().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z8);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: z */
    final boolean m25232z() {
        SharedPreferences sharedPreferences = this.f21822c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }
}
