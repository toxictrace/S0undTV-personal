package p149Q4;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.util.AbstractC4481p;
import p239a4.AbstractC3259m;
import p239a4.AbstractC3261n;
import p239a4.C3267q;

/* JADX INFO: renamed from: Q4.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2187o {

    /* JADX INFO: renamed from: a */
    private final String f9262a;

    /* JADX INFO: renamed from: b */
    private final String f9263b;

    /* JADX INFO: renamed from: c */
    private final String f9264c;

    /* JADX INFO: renamed from: d */
    private final String f9265d;

    /* JADX INFO: renamed from: e */
    private final String f9266e;

    /* JADX INFO: renamed from: f */
    private final String f9267f;

    /* JADX INFO: renamed from: g */
    private final String f9268g;

    private C2187o(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        AbstractC3261n.m14647n(!AbstractC4481p.m23471a(str), "ApplicationId must be set.");
        this.f9263b = str;
        this.f9262a = str2;
        this.f9264c = str3;
        this.f9265d = str4;
        this.f9266e = str5;
        this.f9267f = str6;
        this.f9268g = str7;
    }

    /* JADX INFO: renamed from: a */
    public static C2187o m10321a(Context context) {
        C3267q c3267q = new C3267q(context);
        String strM14659a = c3267q.m14659a("google_app_id");
        if (TextUtils.isEmpty(strM14659a)) {
            return null;
        }
        return new C2187o(strM14659a, c3267q.m14659a("google_api_key"), c3267q.m14659a("firebase_database_url"), c3267q.m14659a("ga_trackingId"), c3267q.m14659a("gcm_defaultSenderId"), c3267q.m14659a("google_storage_bucket"), c3267q.m14659a("project_id"));
    }

    /* JADX INFO: renamed from: b */
    public String m10322b() {
        return this.f9262a;
    }

    /* JADX INFO: renamed from: c */
    public String m10323c() {
        return this.f9263b;
    }

    /* JADX INFO: renamed from: d */
    public String m10324d() {
        return this.f9266e;
    }

    /* JADX INFO: renamed from: e */
    public String m10325e() {
        return this.f9268g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2187o)) {
            return false;
        }
        C2187o c2187o = (C2187o) obj;
        return AbstractC3259m.m14630a(this.f9263b, c2187o.f9263b) && AbstractC3259m.m14630a(this.f9262a, c2187o.f9262a) && AbstractC3259m.m14630a(this.f9264c, c2187o.f9264c) && AbstractC3259m.m14630a(this.f9265d, c2187o.f9265d) && AbstractC3259m.m14630a(this.f9266e, c2187o.f9266e) && AbstractC3259m.m14630a(this.f9267f, c2187o.f9267f) && AbstractC3259m.m14630a(this.f9268g, c2187o.f9268g);
    }

    public int hashCode() {
        return AbstractC3259m.m14631b(this.f9263b, this.f9262a, this.f9264c, this.f9265d, this.f9266e, this.f9267f, this.f9268g);
    }

    public String toString() {
        return AbstractC3259m.m14632c(this).m14633a("applicationId", this.f9263b).m14633a("apiKey", this.f9262a).m14633a("databaseUrl", this.f9264c).m14633a("gcmSenderId", this.f9266e).m14633a("storageBucket", this.f9267f).m14633a("projectId", this.f9268g).toString();
    }
}
