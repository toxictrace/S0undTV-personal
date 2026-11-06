package p384p2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import p090K.AbstractC1369a;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p365n2.C6708e;
import p411s2.AbstractC7219o;
import p411s2.AbstractC7220p;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: p2.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6858k {

    /* JADX INFO: renamed from: a */
    private static final String f29819a;

    static {
        String strM31331i = AbstractC6340v.m31331i("NetworkStateTracker");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"NetworkStateTracker\")");
        f29819a = strM31331i;
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC6855h m32717a(Context context, InterfaceC7330c interfaceC7330c) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(interfaceC7330c, "taskExecutor");
        return Build.VERSION.SDK_INT >= 24 ? new C6857j(context, interfaceC7330c) : new C6859l(context, interfaceC7330c);
    }

    /* JADX INFO: renamed from: c */
    public static final C6708e m32719c(ConnectivityManager connectivityManager) {
        AbstractC6232n.m31003e(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z8 = false;
        boolean z9 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zM32721e = m32721e(connectivityManager);
        boolean zM6192a = AbstractC1369a.m6192a(connectivityManager);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z8 = true;
        }
        return new C6708e(z9, zM32721e, zM6192a, z8);
    }

    /* JADX INFO: renamed from: d */
    public static final C6708e m32720d(NetworkCapabilities networkCapabilities) {
        AbstractC6232n.m31003e(networkCapabilities, "<this>");
        return new C6708e(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m32721e(ConnectivityManager connectivityManager) {
        AbstractC6232n.m31003e(connectivityManager, "<this>");
        try {
            NetworkCapabilities networkCapabilitiesM34004a = AbstractC7219o.m34004a(connectivityManager, AbstractC7220p.m34007a(connectivityManager));
            if (networkCapabilitiesM34004a != null) {
                return AbstractC7219o.m34005b(networkCapabilitiesM34004a, 16);
            }
            return false;
        } catch (SecurityException e9) {
            AbstractC6340v.m31329e().mo31335d(f29819a, "Unable to validate active network", e9);
            return false;
        }
    }
}
