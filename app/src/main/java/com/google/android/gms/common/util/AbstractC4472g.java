package com.google.android.gms.common.util;

import android.content.Context;
import android.util.Log;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.common.util.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4472g {

    /* JADX INFO: renamed from: a */
    private static final String[] f20879a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    /* JADX INFO: renamed from: a */
    public static boolean m23447a(Context context, Throwable th) {
        try {
            AbstractC3261n.m14643j(context);
            AbstractC3261n.m14643j(th);
            return false;
        } catch (Exception e9) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e9);
            return false;
        }
    }
}
