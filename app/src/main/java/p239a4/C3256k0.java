package p239a4;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
import p211X3.C2835b;
import p272d4.C5868b;
import p331j4.HandlerC6480f;

/* JADX INFO: renamed from: a4.k0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3256k0 extends AbstractC3249h {

    /* JADX INFO: renamed from: g */
    private final HashMap f13203g = new HashMap();

    /* JADX INFO: renamed from: h */
    private final Context f13204h;

    /* JADX INFO: renamed from: i */
    private volatile Handler f13205i;

    /* JADX INFO: renamed from: j */
    private final C3252i0 f13206j;

    /* JADX INFO: renamed from: k */
    private final C5868b f13207k;

    /* JADX INFO: renamed from: l */
    private final long f13208l;

    /* JADX INFO: renamed from: m */
    private final long f13209m;

    /* JADX INFO: renamed from: n */
    private volatile Executor f13210n;

    C3256k0(Context context, Looper looper, Executor executor) {
        C3252i0 c3252i0 = new C3252i0(this, null);
        this.f13206j = c3252i0;
        this.f13204h = context.getApplicationContext();
        this.f13205i = new HandlerC6480f(looper, c3252i0);
        this.f13207k = C5868b.m29429b();
        this.f13208l = 5000L;
        this.f13209m = 300000L;
        this.f13210n = executor;
    }

    @Override // p239a4.AbstractC3249h
    /* JADX INFO: renamed from: c */
    protected final C2835b mo14610c(C3248g0 c3248g0, ServiceConnection serviceConnection, String str, Executor executor) {
        C2835b c2835bM14613d;
        AbstractC3261n.m14644k(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f13203g) {
            try {
                ServiceConnectionC3250h0 serviceConnectionC3250h0 = (ServiceConnectionC3250h0) this.f13203g.get(c3248g0);
                if (executor == null) {
                    executor = this.f13210n;
                }
                if (serviceConnectionC3250h0 == null) {
                    serviceConnectionC3250h0 = new ServiceConnectionC3250h0(this, c3248g0);
                    serviceConnectionC3250h0.m14617e(serviceConnection, serviceConnection, str);
                    c2835bM14613d = ServiceConnectionC3250h0.m14613d(serviceConnectionC3250h0, str, executor);
                    this.f13203g.put(c3248g0, serviceConnectionC3250h0);
                } else {
                    this.f13205i.removeMessages(0, c3248g0);
                    if (serviceConnectionC3250h0.m14620h(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + c3248g0.toString());
                    }
                    serviceConnectionC3250h0.m14617e(serviceConnection, serviceConnection, str);
                    int iM14614a = serviceConnectionC3250h0.m14614a();
                    if (iM14614a == 1) {
                        serviceConnection.onServiceConnected(serviceConnectionC3250h0.m14615b(), serviceConnectionC3250h0.m14616c());
                    } else if (iM14614a == 2) {
                        c2835bM14613d = ServiceConnectionC3250h0.m14613d(serviceConnectionC3250h0, str, executor);
                    }
                    c2835bM14613d = null;
                }
                if (serviceConnectionC3250h0.m14622j()) {
                    return C2835b.f11871r;
                }
                if (c2835bM14613d == null) {
                    c2835bM14613d = new C2835b(-1);
                }
                return c2835bM14613d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p239a4.AbstractC3249h
    /* JADX INFO: renamed from: d */
    protected final void mo14611d(C3248g0 c3248g0, ServiceConnection serviceConnection, String str) {
        AbstractC3261n.m14644k(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f13203g) {
            try {
                ServiceConnectionC3250h0 serviceConnectionC3250h0 = (ServiceConnectionC3250h0) this.f13203g.get(c3248g0);
                if (serviceConnectionC3250h0 == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + c3248g0.toString());
                }
                if (!serviceConnectionC3250h0.m14620h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + c3248g0.toString());
                }
                serviceConnectionC3250h0.m14618f(serviceConnection, str);
                if (serviceConnectionC3250h0.m14621i()) {
                    this.f13205i.sendMessageDelayed(this.f13205i.obtainMessage(0, c3248g0), this.f13208l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
