package p211X3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: X3.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2848o {

    /* JADX INFO: renamed from: c */
    private static C2848o f11895c;

    /* JADX INFO: renamed from: a */
    private final Context f11896a;

    /* JADX INFO: renamed from: b */
    private volatile String f11897b;

    public C2848o(Context context) {
        this.f11896a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C2848o m13385a(Context context) {
        AbstractC3261n.m14643j(context);
        synchronized (C2848o.class) {
            try {
                if (f11895c == null) {
                    AbstractC2823E.m13319d(context);
                    f11895c = new C2848o(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f11895c;
    }

    /* JADX INFO: renamed from: d */
    static final AbstractBinderC2819A m13386d(PackageInfo packageInfo, AbstractBinderC2819A... abstractBinderC2819AArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            BinderC2820B binderC2820B = new BinderC2820B(packageInfo.signatures[0].toByteArray());
            for (int i8 = 0; i8 < abstractBinderC2819AArr.length; i8++) {
                if (abstractBinderC2819AArr[i8].equals(binderC2820B)) {
                    return abstractBinderC2819AArr[i8];
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m13387e(PackageInfo packageInfo, boolean z8) {
        PackageInfo packageInfo2;
        if (!z8) {
            packageInfo2 = packageInfo;
        } else if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z8 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if ((z8 ? m13386d(packageInfo2, AbstractC2822D.f11841a) : m13386d(packageInfo2, AbstractC2822D.f11841a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private final C2832N m13388f(String str, boolean z8, boolean z9) {
        C2832N c2832nM13330c;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return C2832N.m13330c("null pkg");
        }
        if (str.equals(this.f11897b)) {
            return C2832N.m13329b();
        }
        if (AbstractC2823E.m13320e()) {
            c2832nM13330c = AbstractC2823E.m13317b(str, AbstractC2847n.m13378d(this.f11896a), false, false);
        } else {
            try {
                PackageInfo packageInfo = this.f11896a.getPackageManager().getPackageInfo(str, 64);
                boolean zM13378d = AbstractC2847n.m13378d(this.f11896a);
                if (packageInfo == null) {
                    c2832nM13330c = C2832N.m13330c("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        c2832nM13330c = C2832N.m13330c("single cert required");
                    } else {
                        BinderC2820B binderC2820B = new BinderC2820B(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        C2832N c2832nM13316a = AbstractC2823E.m13316a(str2, binderC2820B, zM13378d, false);
                        c2832nM13330c = (!c2832nM13316a.f11865a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !AbstractC2823E.m13316a(str2, binderC2820B, false, true).f11865a) ? c2832nM13316a : C2832N.m13330c("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e9) {
                return C2832N.m13331d("no pkg ".concat(str), e9);
            }
        }
        if (c2832nM13330c.f11865a) {
            this.f11897b = str;
        }
        return c2832nM13330c;
    }

    /* JADX INFO: renamed from: b */
    public boolean m13389b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (m13387e(packageInfo, false)) {
            return true;
        }
        if (m13387e(packageInfo, true)) {
            if (AbstractC2847n.m13378d(this.f11896a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m13390c(int i8) {
        C2832N c2832nM13330c;
        String[] packagesForUid = this.f11896a.getPackageManager().getPackagesForUid(i8);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            c2832nM13330c = C2832N.m13330c("no pkgs");
        } else {
            c2832nM13330c = null;
            for (String str : packagesForUid) {
                c2832nM13330c = m13388f(str, false, false);
                if (!c2832nM13330c.f11865a) {
                }
            }
            AbstractC3261n.m14643j(c2832nM13330c);
        }
        c2832nM13330c.m13334e();
        return c2832nM13330c.f11865a;
    }
}
