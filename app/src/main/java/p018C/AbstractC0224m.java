package p018C;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: renamed from: C.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0224m {
    /* JADX INFO: renamed from: a */
    static int m853a(boolean z8, int i8) {
        int i9;
        if (!z8) {
            i9 = 67108864;
        } else {
            if (Build.VERSION.SDK_INT < 31) {
                return i8;
            }
            i9 = 33554432;
        }
        return i9 | i8;
    }

    /* JADX INFO: renamed from: b */
    public static PendingIntent m854b(Context context, int i8, Intent intent, int i9, boolean z8) {
        return PendingIntent.getActivity(context, i8, intent, m853a(z8, i9));
    }
}
