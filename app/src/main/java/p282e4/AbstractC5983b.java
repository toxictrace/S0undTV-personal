package p282e4;

import android.content.Context;
import com.google.android.gms.common.util.AbstractC4477l;

/* JADX INFO: renamed from: e4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5983b {

    /* JADX INFO: renamed from: a */
    private static Context f26657a;

    /* JADX INFO: renamed from: b */
    private static Boolean f26658b;

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m30030a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f26657a;
        if (context2 != null && (bool = f26658b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f26658b = null;
        if (AbstractC4477l.m23462d()) {
            f26658b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f26658b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f26658b = Boolean.FALSE;
            }
        }
        f26657a = applicationContext;
        return f26658b.booleanValue();
    }
}
