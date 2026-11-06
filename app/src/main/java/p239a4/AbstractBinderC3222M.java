package p239a4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import p331j4.AbstractBinderC6478d;
import p331j4.AbstractC6479e;

/* JADX INFO: renamed from: a4.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC3222M extends AbstractBinderC6478d implements InterfaceC3253j {
    public AbstractBinderC3222M() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // p331j4.AbstractBinderC6478d
    /* JADX INFO: renamed from: a */
    protected final boolean mo14506a(int i8, Parcel parcel, Parcel parcel2, int i9) {
        if (i8 == 1) {
            int i10 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) AbstractC6479e.m31769a(parcel, Bundle.CREATOR);
            AbstractC6479e.m31770b(parcel);
            mo14520F(i10, strongBinder, bundle);
        } else if (i8 == 2) {
            int i11 = parcel.readInt();
            Bundle bundle2 = (Bundle) AbstractC6479e.m31769a(parcel, Bundle.CREATOR);
            AbstractC6479e.m31770b(parcel);
            mo14522v(i11, bundle2);
        } else {
            if (i8 != 3) {
                return false;
            }
            int i12 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            C3240c0 c3240c0 = (C3240c0) AbstractC6479e.m31769a(parcel, C3240c0.CREATOR);
            AbstractC6479e.m31770b(parcel);
            mo14521P(i12, strongBinder2, c3240c0);
        }
        parcel2.writeNoException();
        return true;
    }
}
