package p239a4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p292f4.InterfaceC6071a;
import p331j4.AbstractBinderC6478d;
import p331j4.AbstractC6479e;

/* JADX INFO: renamed from: a4.q0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC3268q0 extends AbstractBinderC6478d implements InterfaceC3221L {
    public AbstractBinderC3268q0() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC3221L m14660h(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof InterfaceC3221L ? (InterfaceC3221L) iInterfaceQueryLocalInterface : new C3266p0(iBinder);
    }

    @Override // p331j4.AbstractBinderC6478d
    /* JADX INFO: renamed from: a */
    protected final boolean mo14506a(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 == 1) {
            InterfaceC6071a interfaceC6071aMo13314d = mo13314d();
            parcel2.writeNoException();
            AbstractC6479e.m31772d(parcel2, interfaceC6071aMo13314d);
        } else {
            if (i8 != 2) {
                return false;
            }
            int iMo13312b = mo13312b();
            parcel2.writeNoException();
            parcel2.writeInt(iMo13312b);
        }
        return true;
    }
}
