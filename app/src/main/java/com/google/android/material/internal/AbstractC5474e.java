package com.google.android.material.internal;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.material.internal.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5474e {
    /* JADX INFO: renamed from: a */
    private static String m27201a() {
        String str = Build.MANUFACTURER;
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    /* JADX INFO: renamed from: b */
    public static boolean m27202b() {
        return m27201a().equals("meizu");
    }
}
