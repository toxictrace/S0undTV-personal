package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4639P implements IInterface {

    /* JADX INFO: renamed from: d */
    private final IBinder f21122d;

    /* JADX INFO: renamed from: e */
    private final String f21123e;

    protected AbstractC4639P(IBinder iBinder, String str) {
        this.f21122d = iBinder;
        this.f21123e = str;
    }

    /* JADX INFO: renamed from: a */
    protected final Parcel m23914a(int i8, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f21122d.transact(i8, parcel, parcelObtain, 0);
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

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f21122d;
    }

    /* JADX INFO: renamed from: c0 */
    protected final void m23915c0(int i8, Parcel parcel) {
        try {
            this.f21122d.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    /* JADX INFO: renamed from: h */
    protected final Parcel m23916h() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f21123e);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: i */
    protected final void m23917i(int i8, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f21122d.transact(i8, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
