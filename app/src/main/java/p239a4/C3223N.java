package p239a4;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: a4.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3223N implements InterfaceC3255k {

    /* JADX INFO: renamed from: d */
    private final IBinder f13090d;

    C3223N(IBinder iBinder) {
        this.f13090d = iBinder;
    }

    @Override // p239a4.InterfaceC3255k
    /* JADX INFO: renamed from: R */
    public final void mo14507R(InterfaceC3253j interfaceC3253j, C3245f c3245f) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(interfaceC3253j != null ? interfaceC3253j.asBinder() : null);
            if (c3245f != null) {
                parcelObtain.writeInt(1);
                C3246f0.m14602a(c3245f, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f13090d.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f13090d;
    }
}
