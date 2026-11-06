package p365n2;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import p160R6.C2267A;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p305g7.C6242x;
import p320i2.AbstractC6340v;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: n2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6706c extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: b */
    public static final a f29434b = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC6123l f29435a;

    /* JADX INFO: renamed from: n2.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: n2.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8141a extends AbstractC6233o implements InterfaceC6112a {

            /* JADX INFO: renamed from: o */
            final /* synthetic */ C6242x f29436o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ ConnectivityManager f29437p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ C6706c f29438q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8141a(C6242x c6242x, ConnectivityManager connectivityManager, C6706c c6706c) {
                super(0);
                this.f29436o = c6242x;
                this.f29437p = connectivityManager;
                this.f29438q = c6706c;
            }

            /* JADX INFO: renamed from: b */
            public final void m32233b() {
                if (this.f29436o.f27880n) {
                    AbstractC6340v.m31329e().mo31332a(AbstractC6714k.f29470a, "NetworkRequestConstraintController unregister callback");
                    this.f29437p.unregisterNetworkCallback(this.f29438q);
                }
            }

            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public /* bridge */ /* synthetic */ Object mo1354c() {
                m32233b();
                return C2267A.f9604a;
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC6112a m32232a(ConnectivityManager connectivityManager, NetworkRequest networkRequest, InterfaceC6123l interfaceC6123l) {
            AbstractC6232n.m31003e(connectivityManager, "connManager");
            AbstractC6232n.m31003e(networkRequest, "networkRequest");
            AbstractC6232n.m31003e(interfaceC6123l, "onConstraintState");
            C6706c c6706c = new C6706c(interfaceC6123l, null);
            C6242x c6242x = new C6242x();
            try {
                AbstractC6340v.m31329e().mo31332a(AbstractC6714k.f29470a, "NetworkRequestConstraintController register callback");
                connectivityManager.registerNetworkCallback(networkRequest, c6706c);
                c6242x.f27880n = true;
            } catch (RuntimeException e9) {
                String name = e9.getClass().getName();
                AbstractC6232n.m31002d(name, "ex.javaClass.name");
                if (!AbstractC6817n.m32621B(name, "TooManyRequestsException", false, 2, null)) {
                    throw e9;
                }
                AbstractC6340v.m31329e().mo31333b(AbstractC6714k.f29470a, "NetworkRequestConstraintController couldn't register callback", e9);
                interfaceC6123l.mo103a(new AbstractC6705b.b(7));
            }
            return new C8141a(c6242x, connectivityManager, c6706c);
        }

        private a() {
        }
    }

    public /* synthetic */ C6706c(InterfaceC6123l interfaceC6123l, AbstractC6226h abstractC6226h) {
        this(interfaceC6123l);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        AbstractC6232n.m31003e(network, "network");
        AbstractC6232n.m31003e(networkCapabilities, "networkCapabilities");
        AbstractC6340v.m31329e().mo31332a(AbstractC6714k.f29470a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        this.f29435a.mo103a(AbstractC6705b.a.f29432a);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        AbstractC6232n.m31003e(network, "network");
        AbstractC6340v.m31329e().mo31332a(AbstractC6714k.f29470a, "NetworkRequestConstraintController onLost callback");
        this.f29435a.mo103a(new AbstractC6705b.b(7));
    }

    private C6706c(InterfaceC6123l interfaceC6123l) {
        this.f29435a = interfaceC6123l;
    }
}
