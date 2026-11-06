package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4830l0 {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f21451a = new C4821k0();

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m24657a(Context context, String str, int i8, AbstractC4785g0 abstractC4785g0) {
        AbstractC4731a0.m24376a();
        SharedPreferencesC4812j0 sharedPreferencesC4812j0 = str.equals("") ? new SharedPreferencesC4812j0() : null;
        if (sharedPreferencesC4812j0 != null) {
            return sharedPreferencesC4812j0;
        }
        ThreadLocal threadLocal = f21451a;
        AbstractC1315o.m5650d(((Boolean) threadLocal.get()).booleanValue());
        threadLocal.set(Boolean.FALSE);
        try {
            return context.getSharedPreferences(str, 0);
        } finally {
            f21451a.set(Boolean.TRUE);
        }
    }
}
