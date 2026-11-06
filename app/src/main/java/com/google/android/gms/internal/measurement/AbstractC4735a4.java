package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import p086J4.AbstractC1312l;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4735a4 {

    /* JADX INFO: renamed from: a */
    static volatile AbstractC1312l f21290a = AbstractC1312l.m5639a();

    /* JADX INFO: renamed from: b */
    private static final Object f21291b = new Object();

    /* JADX WARN: Code duplicated, block: B:29:0x0079 A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #1 {all -> 0x004b, blocks: (B:12:0x0035, B:14:0x003d, B:15:0x0049, B:19:0x004d, B:21:0x0059, B:25:0x0069, B:27:0x006f, B:34:0x008a, B:35:0x0094, B:29:0x0079, B:30:0x007d, B:31:0x0083), top: B:43:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX INFO: renamed from: a */
    public static boolean m24378a(Context context, Uri uri) {
        String authority = uri.getAuthority();
        boolean z8 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", String.valueOf(authority).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
            return false;
        }
        if (f21290a.mo5586c()) {
            return ((Boolean) f21290a.mo5585b()).booleanValue();
        }
        synchronized (f21291b) {
            try {
                if (f21290a.mo5586c()) {
                    return ((Boolean) f21290a.mo5585b()).booleanValue();
                }
                if (!"com.google.android.gms".equals(context.getPackageName())) {
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                    if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                        try {
                            if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                                z8 = true;
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                    }
                } else if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                    z8 = true;
                }
                f21290a = AbstractC1312l.m5640d(Boolean.valueOf(z8));
                return ((Boolean) f21290a.mo5585b()).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
