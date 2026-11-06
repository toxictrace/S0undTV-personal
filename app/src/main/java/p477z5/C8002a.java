package p477z5;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import p027D.AbstractC0274b;
import p414s5.InterfaceC7248c;

/* JADX INFO: renamed from: z5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C8002a {

    /* JADX INFO: renamed from: a */
    private final Context f35453a;

    /* JADX INFO: renamed from: b */
    private final SharedPreferences f35454b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7248c f35455c;

    /* JADX INFO: renamed from: d */
    private boolean f35456d;

    public C8002a(Context context, String str, InterfaceC7248c interfaceC7248c) {
        Context contextM37516a = m37516a(context);
        this.f35453a = contextM37516a;
        this.f35454b = contextM37516a.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f35455c = interfaceC7248c;
        this.f35456d = m37517c();
    }

    /* JADX INFO: renamed from: a */
    private static Context m37516a(Context context) {
        return Build.VERSION.SDK_INT < 24 ? context : AbstractC0274b.m1179b(context);
    }

    /* JADX INFO: renamed from: c */
    private boolean m37517c() {
        return this.f35454b.contains("firebase_data_collection_default_enabled") ? this.f35454b.getBoolean("firebase_data_collection_default_enabled", true) : m37518d();
    }

    /* JADX INFO: renamed from: d */
    private boolean m37518d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f35453a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f35453a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m37519b() {
        return this.f35456d;
    }
}
