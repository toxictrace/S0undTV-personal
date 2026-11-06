package p239a4;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import p331j4.AbstractBinderC6478d;

/* JADX INFO: renamed from: a4.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3251i extends IInterface {

    /* JADX INFO: renamed from: a4.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a extends AbstractBinderC6478d implements InterfaceC3251i {
        /* JADX INFO: renamed from: h */
        public static InterfaceC3251i m14624h(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof InterfaceC3251i ? (InterfaceC3251i) iInterfaceQueryLocalInterface : new C3264o0(iBinder);
        }
    }

    /* JADX INFO: renamed from: c */
    Account mo14623c();
}
