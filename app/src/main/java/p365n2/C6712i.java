package p365n2;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p160R6.C2267A;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p320i2.AbstractC6340v;

/* JADX INFO: renamed from: n2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6712i extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public static final C6712i f29455a = new C6712i();

    /* JADX INFO: renamed from: b */
    private static final Object f29456b = new Object();

    /* JADX INFO: renamed from: c */
    private static final Map f29457c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    private static NetworkCapabilities f29458d;

    /* JADX INFO: renamed from: e */
    private static boolean f29459e;

    /* JADX INFO: renamed from: n2.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6112a {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC6123l f29460o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ ConnectivityManager f29461p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ C6712i f29462q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC6123l interfaceC6123l, ConnectivityManager connectivityManager, C6712i c6712i) {
            super(0);
            this.f29460o = interfaceC6123l;
            this.f29461p = connectivityManager;
            this.f29462q = c6712i;
        }

        /* JADX INFO: renamed from: b */
        public final void m32254b() {
            Object obj = C6712i.f29456b;
            InterfaceC6123l interfaceC6123l = this.f29460o;
            ConnectivityManager connectivityManager = this.f29461p;
            C6712i c6712i = this.f29462q;
            synchronized (obj) {
                try {
                    C6712i.f29457c.remove(interfaceC6123l);
                    if (C6712i.f29457c.isEmpty()) {
                        AbstractC6340v.m31329e().mo31332a(AbstractC6714k.f29470a, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(c6712i);
                        C6712i c6712i2 = C6712i.f29455a;
                        c6712i2.m32252e(null);
                        c6712i2.m32253f(false);
                    }
                    C2267A c2267a = C2267A.f9604a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1354c() {
            m32254b();
            return C2267A.f9604a;
        }
    }

    private C6712i() {
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC6112a m32250c(ConnectivityManager connectivityManager, NetworkRequest networkRequest, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(connectivityManager, "connManager");
        AbstractC6232n.m31003e(networkRequest, "networkRequest");
        AbstractC6232n.m31003e(interfaceC6123l, "onConstraintState");
        synchronized (f29456b) {
            try {
                Map map = f29457c;
                boolean zIsEmpty = map.isEmpty();
                map.put(interfaceC6123l, networkRequest);
                if (zIsEmpty) {
                    AbstractC6340v.m31329e().mo31332a(AbstractC6714k.f29470a, "NetworkRequestConstraintController register shared callback");
                    connectivityManager.registerDefaultNetworkCallback(this);
                }
                AbstractC6340v.m31329e().mo31332a(AbstractC6714k.f29470a, "NetworkRequestConstraintController send initial capabilities");
                interfaceC6123l.mo103a(networkRequest.canBeSatisfiedBy(f29455a.m32251d(connectivityManager)) ? AbstractC6705b.a.f29432a : new AbstractC6705b.b(7));
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return new a(interfaceC6123l, connectivityManager, this);
    }

    /* JADX INFO: renamed from: d */
    public final NetworkCapabilities m32251d(ConnectivityManager connectivityManager) {
        AbstractC6232n.m31003e(connectivityManager, "<this>");
        if (f29459e) {
            return f29458d;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        f29458d = networkCapabilities;
        f29459e = true;
        return networkCapabilities;
    }

    /* JADX INFO: renamed from: e */
    public final void m32252e(NetworkCapabilities networkCapabilities) {
        f29458d = networkCapabilities;
    }

    /* JADX INFO: renamed from: f */
    public final void m32253f(boolean z8) {
        f29459e = z8;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        AbstractC6232n.m31003e(network, "network");
        AbstractC6232n.m31003e(networkCapabilities, "networkCapabilities");
        AbstractC6340v.m31329e().mo31332a(AbstractC6714k.f29470a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (f29456b) {
            try {
                f29458d = networkCapabilities;
                for (Map.Entry entry : f29457c.entrySet()) {
                    ((InterfaceC6123l) entry.getKey()).mo103a(((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities) ? AbstractC6705b.a.f29432a : new AbstractC6705b.b(7));
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        AbstractC6232n.m31003e(network, "network");
        AbstractC6340v.m31329e().mo31332a(AbstractC6714k.f29470a, "NetworkRequestConstraintController onLost callback");
        synchronized (f29456b) {
            try {
                f29458d = null;
                Iterator it = f29457c.keySet().iterator();
                while (it.hasNext()) {
                    ((InterfaceC6123l) it.next()).mo103a(new AbstractC6705b.b(7));
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
