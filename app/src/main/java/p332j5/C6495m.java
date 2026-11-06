package p332j5;

import org.joda.time.DateTimeConstants;
import org.json.JSONObject;
import p252b5.InterfaceC4260F;

/* JADX INFO: renamed from: j5.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C6495m implements InterfaceC6491i {
    C6495m() {
    }

    /* JADX INFO: renamed from: b */
    private static C6486d.a m31813b(JSONObject jSONObject) {
        return new C6486d.a(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false), jSONObject.optBoolean("collect_build_ids", false));
    }

    /* JADX INFO: renamed from: c */
    private static C6486d.b m31814c(JSONObject jSONObject) {
        return new C6486d.b(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    /* JADX INFO: renamed from: d */
    private static long m31815d(InterfaceC4260F interfaceC4260F, long j8, JSONObject jSONObject) {
        return jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : interfaceC4260F.mo22402a() + (j8 * 1000);
    }

    @Override // p332j5.InterfaceC6491i
    /* JADX INFO: renamed from: a */
    public C6486d mo31780a(InterfaceC4260F interfaceC4260F, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", DateTimeConstants.SECONDS_PER_HOUR);
        return new C6486d(m31815d(interfaceC4260F, iOptInt2, jSONObject), jSONObject.has("session") ? m31814c(jSONObject.getJSONObject("session")) : m31814c(new JSONObject()), m31813b(jSONObject.getJSONObject("features")), iOptInt, iOptInt2, jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d), jSONObject.optDouble("on_demand_backoff_base", 1.2d), jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60));
    }
}
