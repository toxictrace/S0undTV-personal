package p384p2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p365n2.C6708e;
import p411s2.AbstractC7219o;
import p411s2.AbstractC7221q;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: p2.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6857j extends AbstractC6855h {

    /* JADX INFO: renamed from: f */
    private final ConnectivityManager f29816f;

    /* JADX INFO: renamed from: g */
    private final a f29817g;

    /* JADX INFO: renamed from: p2.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends ConnectivityManager.NetworkCallback {
        a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            AbstractC6232n.m31003e(network, "network");
            AbstractC6232n.m31003e(networkCapabilities, "capabilities");
            AbstractC6340v.m31329e().mo31332a(AbstractC6858k.f29819a, "Network capabilities changed: " + networkCapabilities);
            C6857j c6857j = C6857j.this;
            c6857j.m32713g(Build.VERSION.SDK_INT >= 28 ? AbstractC6858k.m32720d(networkCapabilities) : AbstractC6858k.m32719c(c6857j.f29816f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            AbstractC6232n.m31003e(network, "network");
            AbstractC6340v.m31329e().mo31332a(AbstractC6858k.f29819a, "Network connection lost");
            C6857j c6857j = C6857j.this;
            c6857j.m32713g(AbstractC6858k.m32719c(c6857j.f29816f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6857j(Context context, InterfaceC7330c interfaceC7330c) {
        super(context, interfaceC7330c);
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(interfaceC7330c, "taskExecutor");
        Object systemService = m32711d().getSystemService("connectivity");
        AbstractC6232n.m31001c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f29816f = (ConnectivityManager) systemService;
        this.f29817g = new a();
    }

    @Override // p384p2.AbstractC6855h
    /* JADX INFO: renamed from: h */
    public void mo32705h() {
        try {
            AbstractC6340v.m31329e().mo31332a(AbstractC6858k.f29819a, "Registering network callback");
            AbstractC7221q.m34008a(this.f29816f, this.f29817g);
        } catch (IllegalArgumentException e9) {
            AbstractC6340v.m31329e().mo31335d(AbstractC6858k.f29819a, "Received exception while registering network callback", e9);
        } catch (SecurityException e10) {
            AbstractC6340v.m31329e().mo31335d(AbstractC6858k.f29819a, "Received exception while registering network callback", e10);
        }
    }

    @Override // p384p2.AbstractC6855h
    /* JADX INFO: renamed from: i */
    public void mo32706i() {
        try {
            AbstractC6340v.m31329e().mo31332a(AbstractC6858k.f29819a, "Unregistering network callback");
            AbstractC7219o.m34006c(this.f29816f, this.f29817g);
        } catch (IllegalArgumentException e9) {
            AbstractC6340v.m31329e().mo31335d(AbstractC6858k.f29819a, "Received exception while unregistering network callback", e9);
        } catch (SecurityException e10) {
            AbstractC6340v.m31329e().mo31335d(AbstractC6858k.f29819a, "Received exception while unregistering network callback", e10);
        }
    }

    @Override // p384p2.AbstractC6855h
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public C6708e mo32698e() {
        return AbstractC6858k.m32719c(this.f29816f);
    }
}
