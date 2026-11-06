package p239a4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import p211X3.C2835b;

/* JADX INFO: renamed from: a4.a0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3236a0 extends AbstractC3220K {

    /* JADX INFO: renamed from: g */
    public final IBinder f13104g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ AbstractC3239c f13105h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3236a0(AbstractC3239c abstractC3239c, int i8, IBinder iBinder, Bundle bundle) {
        super(abstractC3239c, i8, bundle);
        this.f13105h = abstractC3239c;
        this.f13104g = iBinder;
    }

    @Override // p239a4.AbstractC3220K
    /* JADX INFO: renamed from: f */
    protected final void mo14504f(C2835b c2835b) {
        if (this.f13105h.f13133v != null) {
            this.f13105h.f13133v.mo14496h(c2835b);
        }
        this.f13105h.m14550L(c2835b);
    }

    @Override // p239a4.AbstractC3220K
    /* JADX INFO: renamed from: g */
    protected final boolean mo14505g() {
        try {
            IBinder iBinder = this.f13104g;
            AbstractC3261n.m14643j(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            if (!this.f13105h.mo14543E().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + this.f13105h.mo14543E() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceMo14573s = this.f13105h.mo14573s(this.f13104g);
            if (iInterfaceMo14573s == null || !(AbstractC3239c.m14536g0(this.f13105h, 2, 4, iInterfaceMo14573s) || AbstractC3239c.m14536g0(this.f13105h, 3, 4, iInterfaceMo14573s))) {
                return false;
            }
            this.f13105h.f13137z = null;
            AbstractC3239c abstractC3239c = this.f13105h;
            Bundle bundleM14578x = abstractC3239c.m14578x();
            if (abstractC3239c.f13132u == null) {
                return true;
            }
            this.f13105h.f13132u.mo14495i(bundleM14578x);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
