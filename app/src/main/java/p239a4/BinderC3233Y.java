package p239a4;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: renamed from: a4.Y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC3233Y extends AbstractBinderC3222M {

    /* JADX INFO: renamed from: d */
    private AbstractC3239c f13100d;

    /* JADX INFO: renamed from: e */
    private final int f13101e;

    public BinderC3233Y(AbstractC3239c abstractC3239c, int i8) {
        this.f13100d = abstractC3239c;
        this.f13101e = i8;
    }

    @Override // p239a4.InterfaceC3253j
    /* JADX INFO: renamed from: F */
    public final void mo14520F(int i8, IBinder iBinder, Bundle bundle) {
        AbstractC3261n.m14644k(this.f13100d, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f13100d.m14552N(i8, iBinder, bundle, this.f13101e);
        this.f13100d = null;
    }

    @Override // p239a4.InterfaceC3253j
    /* JADX INFO: renamed from: P */
    public final void mo14521P(int i8, IBinder iBinder, C3240c0 c3240c0) {
        AbstractC3239c abstractC3239c = this.f13100d;
        AbstractC3261n.m14644k(abstractC3239c, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        AbstractC3261n.m14643j(c3240c0);
        AbstractC3239c.m14533c0(abstractC3239c, c3240c0);
        mo14520F(i8, iBinder, c3240c0.f13139n);
    }

    @Override // p239a4.InterfaceC3253j
    /* JADX INFO: renamed from: v */
    public final void mo14522v(int i8, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
