package p411s2;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: s2.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7219o {
    /* JADX INFO: renamed from: a */
    public static final NetworkCapabilities m34004a(ConnectivityManager connectivityManager, Network network) {
        AbstractC6232n.m31003e(connectivityManager, "<this>");
        return connectivityManager.getNetworkCapabilities(network);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m34005b(NetworkCapabilities networkCapabilities, int i8) {
        AbstractC6232n.m31003e(networkCapabilities, "<this>");
        return networkCapabilities.hasCapability(i8);
    }

    /* JADX INFO: renamed from: c */
    public static final void m34006c(ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback) {
        AbstractC6232n.m31003e(connectivityManager, "<this>");
        AbstractC6232n.m31003e(networkCallback, "networkCallback");
        connectivityManager.unregisterNetworkCallback(networkCallback);
    }
}
