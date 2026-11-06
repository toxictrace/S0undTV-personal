package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: androidx.room.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4131b extends IInterface {

    /* JADX INFO: renamed from: b */
    public static final String f19281b = "androidx$room$IMultiInstanceInvalidationService".replace('$', '.');

    /* JADX INFO: renamed from: W */
    void mo21646W(int i8, String[] strArr);

    /* JADX INFO: renamed from: X */
    void mo21647X(InterfaceC4130a interfaceC4130a, int i8);

    /* JADX INFO: renamed from: t */
    int mo21648t(InterfaceC4130a interfaceC4130a, String str);

    /* JADX INFO: renamed from: androidx.room.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a extends Binder implements InterfaceC4131b {

        /* JADX INFO: renamed from: androidx.room.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static class C8102a implements InterfaceC4131b {

            /* JADX INFO: renamed from: d */
            private IBinder f19282d;

            C8102a(IBinder iBinder) {
                this.f19282d = iBinder;
            }

            @Override // androidx.room.InterfaceC4131b
            /* JADX INFO: renamed from: W */
            public void mo21646W(int i8, String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC4131b.f19281b);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeStringArray(strArr);
                    this.f19282d.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.InterfaceC4131b
            /* JADX INFO: renamed from: X */
            public void mo21647X(InterfaceC4130a interfaceC4130a, int i8) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC4131b.f19281b);
                    parcelObtain.writeStrongInterface(interfaceC4130a);
                    parcelObtain.writeInt(i8);
                    this.f19282d.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f19282d;
            }

            @Override // androidx.room.InterfaceC4131b
            /* JADX INFO: renamed from: t */
            public int mo21648t(InterfaceC4130a interfaceC4130a, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC4131b.f19281b);
                    parcelObtain.writeStrongInterface(interfaceC4130a);
                    parcelObtain.writeString(str);
                    this.f19282d.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, InterfaceC4131b.f19281b);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC4131b m21652a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC4131b.f19281b);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4131b)) ? new C8102a(iBinder) : (InterfaceC4131b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
            String str = InterfaceC4131b.f19281b;
            if (i8 >= 1 && i8 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i8 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i8 == 1) {
                int iMo21648t = mo21648t(InterfaceC4130a.a.m21651a(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iMo21648t);
            } else if (i8 == 2) {
                mo21647X(InterfaceC4130a.a.m21651a(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i8 != 3) {
                    return super.onTransact(i8, parcel, parcel2, i9);
                }
                mo21646W(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
