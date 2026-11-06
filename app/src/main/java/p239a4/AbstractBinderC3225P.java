package p239a4;

import android.os.IBinder;
import android.os.IInterface;
import p331j4.AbstractBinderC6478d;

/* JADX INFO: renamed from: a4.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC3225P extends AbstractBinderC6478d implements InterfaceC3226Q {
    /* JADX INFO: renamed from: h */
    public static InterfaceC3226Q m14512h(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return iInterfaceQueryLocalInterface instanceof InterfaceC3226Q ? (InterfaceC3226Q) iInterfaceQueryLocalInterface : new C3224O(iBinder);
    }
}
