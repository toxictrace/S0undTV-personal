package p239a4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: a4.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC3234Z implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private final int f13102a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AbstractC3239c f13103b;

    public ServiceConnectionC3234Z(AbstractC3239c abstractC3239c, int i8) {
        this.f13103b = abstractC3239c;
        this.f13102a = i8;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC3239c abstractC3239c = this.f13103b;
        if (iBinder == null) {
            AbstractC3239c.m14534d0(abstractC3239c, 16);
            return;
        }
        synchronized (abstractC3239c.f13125n) {
            try {
                AbstractC3239c abstractC3239c2 = this.f13103b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC3239c2.f13126o = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3255k)) ? new C3223N(iBinder) : (InterfaceC3255k) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f13103b.m14563e0(0, null, this.f13102a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f13103b.f13125n) {
            this.f13103b.f13126o = null;
        }
        AbstractC3239c abstractC3239c = this.f13103b;
        int i8 = this.f13102a;
        Handler handler = abstractC3239c.f13123l;
        handler.sendMessage(handler.obtainMessage(6, i8, 1));
    }
}
