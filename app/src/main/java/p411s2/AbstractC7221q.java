package p411s2;

import android.net.ConnectivityManager;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: s2.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7221q {
    /* JADX INFO: renamed from: a */
    public static final void m34008a(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        AbstractC6232n.m31003e(connectivityManager, "<this>");
        AbstractC6232n.m31003e(networkCallback, "networkCallback");
        connectivityManager.registerDefaultNetworkCallback(networkCallback);
    }
}
