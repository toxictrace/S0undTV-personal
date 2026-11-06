package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import p211X3.AbstractC2847n;

/* JADX INFO: renamed from: com.google.android.gms.common.util.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4474i {

    /* JADX INFO: renamed from: a */
    private static Boolean f20881a;

    /* JADX INFO: renamed from: b */
    private static Boolean f20882b;

    /* JADX INFO: renamed from: c */
    private static Boolean f20883c;

    /* JADX INFO: renamed from: d */
    private static Boolean f20884d;

    /* JADX INFO: renamed from: a */
    public static boolean m23449a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f20884d == null) {
            boolean z8 = false;
            if (AbstractC4477l.m23462d() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z8 = true;
            }
            f20884d = Boolean.valueOf(z8);
        }
        return f20884d.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m23450b() {
        int i8 = AbstractC2847n.f11890a;
        return "user".equals(Build.TYPE);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m23451c(Context context) {
        return m23455g(context.getPackageManager());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m23452d(Context context) {
        if (m23451c(context) && !AbstractC4477l.m23461c()) {
            return true;
        }
        if (m23453e(context)) {
            return !AbstractC4477l.m23462d() || AbstractC4477l.m23465g();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m23453e(Context context) {
        if (f20882b == null) {
            f20882b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f20882b.booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m23454f(Context context) {
        if (f20883c == null) {
            boolean z8 = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z8 = false;
            }
            f20883c = Boolean.valueOf(z8);
        }
        return f20883c.booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m23455g(PackageManager packageManager) {
        if (f20881a == null) {
            f20881a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f20881a.booleanValue();
    }
}
