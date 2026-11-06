package p322i4;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: i4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6351a implements IInterface {

    /* JADX INFO: renamed from: d */
    private final IBinder f28204d;

    /* JADX INFO: renamed from: e */
    private final String f28205e;

    protected AbstractC6351a(IBinder iBinder, String str) {
        this.f28204d = iBinder;
        this.f28205e = str;
    }

    /* JADX INFO: renamed from: a */
    protected final Parcel m31369a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f28205e);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f28204d;
    }

    /* JADX INFO: renamed from: h */
    protected final void m31370h(int i8, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f28204d.transact(i8, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: i */
    protected final void m31371i(int i8, Parcel parcel) {
        try {
            this.f28204d.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
