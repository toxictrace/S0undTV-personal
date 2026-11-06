package p246b;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: b.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4225a extends IInterface {

    /* JADX INFO: renamed from: c */
    public static final String f19821c = "android$support$v4$os$IResultReceiver".replace('$', '.');

    /* JADX INFO: renamed from: b0 */
    void mo22200b0(int i8, Bundle bundle);

    /* JADX INFO: renamed from: b.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a extends Binder implements InterfaceC4225a {

        /* JADX INFO: renamed from: b.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static class C8107a implements InterfaceC4225a {

            /* JADX INFO: renamed from: d */
            private IBinder f19822d;

            C8107a(IBinder iBinder) {
                this.f19822d = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f19822d;
            }
        }

        public a() {
            attachInterface(this, InterfaceC4225a.f19821c);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC4225a m22201a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC4225a.f19821c);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4225a)) ? new C8107a(iBinder) : (InterfaceC4225a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i8, Parcel parcel, Parcel parcel2, int i9) {
            String str = InterfaceC4225a.f19821c;
            if (i8 >= 1 && i8 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i8 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i8 != 1) {
                return super.onTransact(i8, parcel, parcel2, i9);
            }
            mo22200b0(parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
