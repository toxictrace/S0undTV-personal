package p322i4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p027D.AbstractC0274b;

/* JADX INFO: renamed from: i4.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6357g extends AbstractC0274b {
    /* JADX INFO: renamed from: n */
    public static Intent m31379n(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (AbstractC6355e.m31377a()) {
            return context.registerReceiver(broadcastReceiver, intentFilter, true != AbstractC6355e.m31377a() ? 0 : 2);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
