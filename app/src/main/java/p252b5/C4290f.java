package p252b5;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p221Y4.C2969g;

/* JADX INFO: renamed from: b5.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4290f {

    /* JADX INFO: renamed from: a */
    private final Float f20038a;

    /* JADX INFO: renamed from: b */
    private final boolean f20039b;

    private C4290f(Float f9, boolean z8) {
        this.f20039b = z8;
        this.f20038a = f9;
    }

    /* JADX INFO: renamed from: a */
    public static C4290f m22489a(Context context) {
        boolean zM22491e = false;
        Float fM22490d = null;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                zM22491e = m22491e(intentRegisterReceiver);
                fM22490d = m22490d(intentRegisterReceiver);
            }
        } catch (IllegalStateException e9) {
            C2969g.m13753f().m13757e("An error occurred getting battery state.", e9);
        }
        return new C4290f(fM22490d, zM22491e);
    }

    /* JADX INFO: renamed from: d */
    private static Float m22490d(Intent intent) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return Float.valueOf(intExtra / intExtra2);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m22491e(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    /* JADX INFO: renamed from: b */
    public Float m22492b() {
        return this.f20038a;
    }

    /* JADX INFO: renamed from: c */
    public int m22493c() {
        Float f9;
        if (!this.f20039b || (f9 = this.f20038a) == null) {
            return 1;
        }
        return ((double) f9.floatValue()) < 0.99d ? 2 : 3;
    }
}
