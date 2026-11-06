package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import p211X3.C2848o;
import p282e4.C5986e;

/* JADX INFO: renamed from: com.google.android.gms.common.util.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4482q {
    /* JADX INFO: renamed from: a */
    public static boolean m23472a(Context context, int i8) {
        if (!m23473b(context, i8, "com.google.android.gms")) {
            return false;
        }
        try {
            return C2848o.m13385a(context).m13389b(context.getPackageManager().getPackageInfo("com.google.android.gms", 64));
        } catch (PackageManager.NameNotFoundException unused) {
            if (!Log.isLoggable("UidVerifier", 3)) {
                return false;
            }
            Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m23473b(Context context, int i8, String str) {
        return C5986e.m30038a(context).m30037f(i8, str);
    }
}
