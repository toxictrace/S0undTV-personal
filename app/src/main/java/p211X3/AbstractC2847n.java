package p211X3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import com.google.android.gms.common.util.AbstractC4474i;
import com.google.android.gms.common.util.AbstractC4482q;
import com.google.android.gms.common.util.AbstractC4483r;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p239a4.AbstractC3227S;
import p239a4.AbstractC3261n;
import p282e4.C5986e;

/* JADX INFO: renamed from: X3.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2847n {

    /* JADX INFO: renamed from: a */
    public static final int f11890a = 12451000;

    /* JADX INFO: renamed from: c */
    private static boolean f11892c = false;

    /* JADX INFO: renamed from: d */
    static boolean f11893d = false;

    /* JADX INFO: renamed from: b */
    static final AtomicBoolean f11891b = new AtomicBoolean();

    /* JADX INFO: renamed from: e */
    private static final AtomicBoolean f11894e = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public static int m13375a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m13376b(int i8) {
        return C2835b.m13337o(i8);
    }

    /* JADX INFO: renamed from: c */
    public static Resources m13377c(Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m13378d(Context context) {
        try {
            if (!f11893d) {
                PackageInfo packageInfoM30035d = C5986e.m30038a(context).m30035d("com.google.android.gms", 64);
                C2848o.m13385a(context);
                if (packageInfoM30035d == null || C2848o.m13387e(packageInfoM30035d, false) || !C2848o.m13387e(packageInfoM30035d, true)) {
                    f11892c = false;
                } else {
                    f11892c = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e9) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e9);
        } finally {
            f11893d = true;
        }
        return f11892c || !AbstractC4474i.m23450b();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x0106  */
    /* JADX WARN: Code duplicated, block: B:61:0x0122 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0124 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x00de, please report this as an issue */
    /* JADX INFO: renamed from: e */
    public static int m13379e(Context context, int i8) {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        try {
            context.getResources().getString(AbstractC2849p.f11898a);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !f11894e.get()) {
            int iM14513a = AbstractC3227S.m14513a(context);
            if (iM14513a == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (iM14513a != f11890a) {
                throw new GooglePlayServicesIncorrectManifestValueException(iM14513a);
            }
        }
        boolean z8 = (AbstractC4474i.m23452d(context) || AbstractC4474i.m23454f(context)) ? false : true;
        AbstractC3261n.m14634a(i8 >= 0);
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        if (z8) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
            } catch (PackageManager.NameNotFoundException unused2) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing."));
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 64);
            C2848o.m13385a(context);
            if (!C2848o.m13387e(packageInfo2, true)) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid."));
            } else {
                if (!z8) {
                    if (z8) {
                    }
                    if (AbstractC4483r.m23474a(packageInfo2.versionCode) < AbstractC4483r.m23474a(i8)) {
                        applicationInfo = packageInfo2.applicationInfo;
                        if (applicationInfo == null) {
                            applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                        }
                        if (applicationInfo.enabled) {
                            return 0;
                        }
                        return 3;
                    }
                    Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i8 + " but found " + packageInfo2.versionCode);
                    return 2;
                }
                AbstractC3261n.m14643j(packageInfo);
                if (!C2848o.m13387e(packageInfo, true)) {
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid."));
                } else {
                    if (z8 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                        if (AbstractC4483r.m23474a(packageInfo2.versionCode) < AbstractC4483r.m23474a(i8)) {
                            applicationInfo = packageInfo2.applicationInfo;
                            if (applicationInfo == null) {
                                try {
                                    applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                                } catch (PackageManager.NameNotFoundException e9) {
                                    Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e9);
                                    return 1;
                                }
                            }
                            if (applicationInfo.enabled) {
                                return 3;
                            }
                            return 0;
                        }
                        Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i8 + " but found " + packageInfo2.versionCode);
                        return 2;
                    }
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
                }
            }
            return 9;
        } catch (PackageManager.NameNotFoundException unused3) {
            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
            return 1;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m13380f(Context context, int i8) {
        if (i8 == 18) {
            return true;
        }
        if (i8 == 1) {
            return m13384j(context, "com.google.android.gms");
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m13381g(Context context) {
        Object systemService = context.getSystemService("user");
        AbstractC3261n.m14643j(systemService);
        Bundle applicationRestrictions = ((UserManager) systemService).getApplicationRestrictions(context.getPackageName());
        return applicationRestrictions != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m13382h(int i8) {
        return i8 == 1 || i8 == 2 || i8 == 3 || i8 == 9;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m13383i(Context context, int i8, String str) {
        return AbstractC4482q.m23473b(context, i8, str);
    }

    /* JADX INFO: renamed from: j */
    static boolean m13384j(Context context, String str) throws PackageManager.NameNotFoundException {
        boolean zEquals = str.equals("com.google.android.gms");
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 8192);
            if (zEquals) {
                return applicationInfo.enabled;
            }
            return applicationInfo.enabled && !m13381g(context);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
    }
}
