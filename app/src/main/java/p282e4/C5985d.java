package p282e4;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.common.util.AbstractC4477l;

/* JADX INFO: renamed from: e4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5985d {

    /* JADX INFO: renamed from: a */
    protected final Context f26659a;

    public C5985d(Context context) {
        this.f26659a = context;
    }

    /* JADX INFO: renamed from: a */
    public int m30032a(String str) {
        return this.f26659a.checkCallingOrSelfPermission(str);
    }

    /* JADX INFO: renamed from: b */
    public ApplicationInfo m30033b(String str, int i8) {
        return this.f26659a.getPackageManager().getApplicationInfo(str, i8);
    }

    /* JADX INFO: renamed from: c */
    public CharSequence m30034c(String str) {
        Context context = this.f26659a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    /* JADX INFO: renamed from: d */
    public PackageInfo m30035d(String str, int i8) {
        return this.f26659a.getPackageManager().getPackageInfo(str, i8);
    }

    /* JADX INFO: renamed from: e */
    public boolean m30036e() {
        String nameForUid;
        if (Binder.getCallingUid() == Process.myUid()) {
            return AbstractC5983b.m30030a(this.f26659a);
        }
        if (!AbstractC4477l.m23462d() || (nameForUid = this.f26659a.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return this.f26659a.getPackageManager().isInstantApp(nameForUid);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m30037f(int i8, String str) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) this.f26659a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i8, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
