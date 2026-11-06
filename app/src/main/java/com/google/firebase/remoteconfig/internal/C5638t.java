package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p015B5.C0199m;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5638t {

    /* JADX INFO: renamed from: f */
    static final Date f24447f = new Date(-1);

    /* JADX INFO: renamed from: g */
    static final Date f24448g = new Date(-1);

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f24449a;

    /* JADX INFO: renamed from: b */
    private final Object f24450b = new Object();

    /* JADX INFO: renamed from: c */
    private final Object f24451c = new Object();

    /* JADX INFO: renamed from: d */
    private final Object f24452d = new Object();

    /* JADX INFO: renamed from: e */
    private final Object f24453e = new Object();

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        private int f24454a;

        /* JADX INFO: renamed from: b */
        private Date f24455b;

        a(int i8, Date date) {
            this.f24454a = i8;
            this.f24455b = date;
        }

        /* JADX INFO: renamed from: a */
        Date m28075a() {
            return this.f24455b;
        }

        /* JADX INFO: renamed from: b */
        int m28076b() {
            return this.f24454a;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private int f24456a;

        /* JADX INFO: renamed from: b */
        private Date f24457b;

        public b(int i8, Date date) {
            this.f24456a = i8;
            this.f24457b = date;
        }

        /* JADX INFO: renamed from: a */
        Date m28077a() {
            return this.f24457b;
        }

        /* JADX INFO: renamed from: b */
        int m28078b() {
            return this.f24456a;
        }
    }

    public C5638t(SharedPreferences sharedPreferences) {
        this.f24449a = sharedPreferences;
    }

    /* JADX INFO: renamed from: a */
    a m28056a() {
        a aVar;
        synchronized (this.f24451c) {
            aVar = new a(this.f24449a.getInt("num_failed_fetches", 0), new Date(this.f24449a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public Map m28057b() {
        try {
            JSONObject jSONObject = new JSONObject(this.f24449a.getString("customSignals", "{}"));
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    /* JADX INFO: renamed from: c */
    public long m28058c() {
        return this.f24449a.getLong("fetch_timeout_in_seconds", 60L);
    }

    /* JADX INFO: renamed from: d */
    String m28059d() {
        return this.f24449a.getString("last_fetch_etag", null);
    }

    /* JADX INFO: renamed from: e */
    Date m28060e() {
        return new Date(this.f24449a.getLong("last_fetch_time_in_millis", -1L));
    }

    /* JADX INFO: renamed from: f */
    long m28061f() {
        return this.f24449a.getLong("last_template_version", 0L);
    }

    /* JADX INFO: renamed from: g */
    public long m28062g() {
        return this.f24449a.getLong("minimum_fetch_interval_in_seconds", C5631m.f24380j);
    }

    /* JADX INFO: renamed from: h */
    public b m28063h() {
        b bVar;
        synchronized (this.f24452d) {
            bVar = new b(this.f24449a.getInt("num_failed_realtime_streams", 0), new Date(this.f24449a.getLong("realtime_backoff_end_time_in_millis", -1L)));
        }
        return bVar;
    }

    /* JADX INFO: renamed from: i */
    void m28064i() {
        m28066k(0, f24448g);
    }

    /* JADX INFO: renamed from: j */
    void m28065j() {
        m28071p(0, f24448g);
    }

    /* JADX INFO: renamed from: k */
    void m28066k(int i8, Date date) {
        synchronized (this.f24451c) {
            this.f24449a.edit().putInt("num_failed_fetches", i8).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m28067l(C0199m c0199m) {
        synchronized (this.f24450b) {
            this.f24449a.edit().putLong("fetch_timeout_in_seconds", c0199m.m739a()).putLong("minimum_fetch_interval_in_seconds", c0199m.m740b()).commit();
        }
    }

    /* JADX INFO: renamed from: m */
    void m28068m(String str) {
        synchronized (this.f24450b) {
            this.f24449a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    /* JADX INFO: renamed from: n */
    void m28069n(long j8) {
        synchronized (this.f24450b) {
            this.f24449a.edit().putLong("last_template_version", j8).apply();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m28070o(Date date) {
        synchronized (this.f24452d) {
            this.f24449a.edit().putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* JADX INFO: renamed from: p */
    void m28071p(int i8, Date date) {
        synchronized (this.f24452d) {
            this.f24449a.edit().putInt("num_failed_realtime_streams", i8).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* JADX INFO: renamed from: q */
    void m28072q() {
        synchronized (this.f24450b) {
            this.f24449a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    /* JADX INFO: renamed from: r */
    void m28073r(Date date) {
        synchronized (this.f24450b) {
            this.f24449a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    /* JADX INFO: renamed from: s */
    void m28074s() {
        synchronized (this.f24450b) {
            this.f24449a.edit().putInt("last_fetch_status", 2).apply();
        }
    }
}
