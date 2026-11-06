package p252b5;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import p149Q4.C2178f;
import p221Y4.C2969g;
import p262c5.AbstractC4348b;
import p386p4.AbstractC6895l;
import p386p4.C6896m;

/* JADX INFO: renamed from: b5.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4261G {

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f19973a;

    /* JADX INFO: renamed from: b */
    private final C2178f f19974b;

    /* JADX INFO: renamed from: c */
    private final Object f19975c;

    /* JADX INFO: renamed from: d */
    C6896m f19976d;

    /* JADX INFO: renamed from: e */
    boolean f19977e;

    /* JADX INFO: renamed from: f */
    private boolean f19978f;

    /* JADX INFO: renamed from: g */
    private Boolean f19979g;

    /* JADX INFO: renamed from: h */
    private final C6896m f19980h;

    public C4261G(C2178f c2178f) {
        Object obj = new Object();
        this.f19975c = obj;
        this.f19976d = new C6896m();
        this.f19977e = false;
        this.f19978f = false;
        this.f19980h = new C6896m();
        Context contextM10307k = c2178f.m10307k();
        this.f19974b = c2178f;
        this.f19973a = AbstractC4295j.m22526q(contextM10307k);
        Boolean boolM22404b = m22404b();
        this.f19979g = boolM22404b == null ? m22403a(contextM10307k) : boolM22404b;
        synchronized (obj) {
            try {
                if (m22409d()) {
                    this.f19976d.m32786d(null);
                    this.f19977e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private Boolean m22403a(Context context) {
        Boolean boolM22407g = m22407g(context);
        if (boolM22407g == null) {
            this.f19978f = false;
            return null;
        }
        this.f19978f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolM22407g));
    }

    /* JADX INFO: renamed from: b */
    private Boolean m22404b() {
        if (!this.f19973a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f19978f = false;
        return Boolean.valueOf(this.f19973a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    /* JADX INFO: renamed from: e */
    private boolean m22405e() {
        try {
            return this.f19974b.m10311t();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private void m22406f(boolean z8) {
        String str;
        String str2 = z8 ? "ENABLED" : "DISABLED";
        if (this.f19979g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f19978f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        C2969g.m13753f().m13754b(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    /* JADX INFO: renamed from: g */
    private static Boolean m22407g(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e9) {
            C2969g.m13753f().m13757e("Could not read data collection permission from manifest", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m22408c(boolean z8) {
        if (!z8) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f19980h.m32786d(null);
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m22409d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f19979g;
            zBooleanValue = bool != null ? bool.booleanValue() : m22405e();
            m22406f(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC6895l m22410h() {
        AbstractC6895l abstractC6895lM32783a;
        synchronized (this.f19975c) {
            abstractC6895lM32783a = this.f19976d.m32783a();
        }
        return abstractC6895lM32783a;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC6895l m22411i() {
        return AbstractC4348b.m22773b(this.f19980h.m32783a(), m22410h());
    }
}
