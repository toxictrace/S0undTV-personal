package p312h4;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: h4.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC6265e extends AbstractBinderC6262b implements InterfaceC6266f {
    /* JADX INFO: renamed from: a */
    public static InterfaceC6266f m31122a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC6266f ? (InterfaceC6266f) iInterfaceQueryLocalInterface : new C6264d(iBinder);
    }
}
