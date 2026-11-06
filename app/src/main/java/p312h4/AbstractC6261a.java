package p312h4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: h4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6261a implements IInterface {

    /* JADX INFO: renamed from: d */
    private final IBinder f28005d;

    /* JADX INFO: renamed from: e */
    private final String f28006e = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";

    protected AbstractC6261a(IBinder iBinder, String str) {
        this.f28005d = iBinder;
    }

    /* JADX INFO: renamed from: a */
    protected final Parcel m31116a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f28006e);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f28005d;
    }

    /* JADX INFO: renamed from: h */
    protected final Parcel m31117h(int i8, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f28005d.transact(i8, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e9) {
                parcelObtain.recycle();
                throw e9;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }
}
