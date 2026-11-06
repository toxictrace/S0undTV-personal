package p301g3;

import android.content.Context;
import android.util.Log;
import p027D.AbstractC0274b;

/* JADX INFO: renamed from: g3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6184e implements InterfaceC6182c {
    @Override // p301g3.InterfaceC6182c
    /* JADX INFO: renamed from: a */
    public InterfaceC6181b mo30869a(Context context, InterfaceC6181b.a aVar) {
        boolean z8 = AbstractC0274b.m1178a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z8 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z8 ? new C6183d(context, aVar) : new C6193n();
    }
}
