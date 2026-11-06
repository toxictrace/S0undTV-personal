package p239a4;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: renamed from: a4.i0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3252i0 implements Handler.Callback {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C3256k0 f13202n;

    /* synthetic */ C3252i0(C3256k0 c3256k0, AbstractC3254j0 abstractC3254j0) {
        this.f13202n = c3256k0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i8 = message.what;
        if (i8 == 0) {
            synchronized (this.f13202n.f13203g) {
                try {
                    C3248g0 c3248g0 = (C3248g0) message.obj;
                    ServiceConnectionC3250h0 serviceConnectionC3250h0 = (ServiceConnectionC3250h0) this.f13202n.f13203g.get(c3248g0);
                    if (serviceConnectionC3250h0 != null && serviceConnectionC3250h0.m14621i()) {
                        if (serviceConnectionC3250h0.m14622j()) {
                            serviceConnectionC3250h0.m14619g("GmsClientSupervisor");
                        }
                        this.f13202n.f13203g.remove(c3248g0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i8 != 1) {
            return false;
        }
        synchronized (this.f13202n.f13203g) {
            try {
                C3248g0 c3248g1 = (C3248g0) message.obj;
                ServiceConnectionC3250h0 serviceConnectionC3250h1 = (ServiceConnectionC3250h0) this.f13202n.f13203g.get(c3248g1);
                if (serviceConnectionC3250h1 != null && serviceConnectionC3250h1.m14614a() == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(c3248g1), new Exception());
                    ComponentName componentNameM14615b = serviceConnectionC3250h1.m14615b();
                    if (componentNameM14615b == null) {
                        componentNameM14615b = c3248g1.m14605a();
                    }
                    if (componentNameM14615b == null) {
                        String strM14607c = c3248g1.m14607c();
                        AbstractC3261n.m14643j(strM14607c);
                        componentNameM14615b = new ComponentName(strM14607c, "unknown");
                    }
                    serviceConnectionC3250h1.onServiceDisconnected(componentNameM14615b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
