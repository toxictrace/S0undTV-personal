package p400r0;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import androidx.leanback.widget.C3763t0;

/* JADX INFO: renamed from: r0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7088a {

    /* JADX INFO: renamed from: c */
    private static C7088a f30795c;

    /* JADX INFO: renamed from: a */
    private boolean f30796a;

    /* JADX INFO: renamed from: b */
    private boolean f30797b;

    /* JADX INFO: renamed from: r0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        Resources f30798a;

        /* JADX INFO: renamed from: b */
        String f30799b;

        public a(Resources resources, String str) {
            this.f30798a = resources;
            this.f30799b = str;
        }

        /* JADX INFO: renamed from: a */
        public boolean m33403a(String str, boolean z8) {
            int identifier = this.f30798a.getIdentifier(str, "bool", this.f30799b);
            return identifier > 0 ? this.f30798a.getBoolean(identifier) : z8;
        }
    }

    private C7088a(Context context) {
        m33397a(m33398b(context), context);
    }

    /* JADX INFO: renamed from: a */
    private void m33397a(a aVar, Context context) {
        if (C3763t0.m18734b()) {
            this.f30796a = false;
            if (aVar != null) {
                this.f30796a = aVar.m33403a("leanback_prefer_static_shadows", false);
            }
        } else {
            this.f30796a = true;
        }
        boolean zIsLowRamDevice = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
        this.f30797b = zIsLowRamDevice;
        if (aVar != null) {
            this.f30797b = aVar.m33403a("leanback_outline_clipping_disabled", zIsLowRamDevice);
        }
    }

    /* JADX INFO: renamed from: b */
    private a m33398b(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Resources resourcesForApplication = null;
        String str = null;
        for (ResolveInfo resolveInfo : packageManager.queryBroadcastReceivers(new Intent("android.support.v17.leanback.action.PARTNER_CUSTOMIZATION"), 0)) {
            String str2 = resolveInfo.activityInfo.packageName;
            if (str2 != null && m33400e(resolveInfo)) {
                try {
                    resourcesForApplication = packageManager.getResourcesForApplication(str2);
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            if (resourcesForApplication != null) {
                str = str2;
                break;
            }
            str = str2;
        }
        if (resourcesForApplication == null) {
            return null;
        }
        return new a(resourcesForApplication, str);
    }

    /* JADX INFO: renamed from: c */
    public static C7088a m33399c(Context context) {
        if (f30795c == null) {
            f30795c = new C7088a(context);
        }
        return f30795c;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m33400e(ResolveInfo resolveInfo) {
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        return (activityInfo == null || (activityInfo.applicationInfo.flags & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m33401d() {
        return this.f30797b;
    }

    /* JADX INFO: renamed from: f */
    public boolean m33402f() {
        return this.f30796a;
    }
}
