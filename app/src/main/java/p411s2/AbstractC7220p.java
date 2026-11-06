package p411s2;

import android.net.ConnectivityManager;
import android.net.Network;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: s2.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7220p {
    /* JADX INFO: renamed from: a */
    public static final Network m34007a(ConnectivityManager connectivityManager) {
        AbstractC6232n.m31003e(connectivityManager, "<this>");
        return connectivityManager.getActiveNetwork();
    }
}
