package p292f4;

import android.os.IBinder;
import android.os.IInterface;
import p331j4.AbstractBinderC6478d;

/* JADX INFO: renamed from: f4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6071a extends IInterface {

    /* JADX INFO: renamed from: f4.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a extends AbstractBinderC6478d implements InterfaceC6071a {
        public a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        /* JADX INFO: renamed from: h */
        public static InterfaceC6071a m30587h(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return iInterfaceQueryLocalInterface instanceof InterfaceC6071a ? (InterfaceC6071a) iInterfaceQueryLocalInterface : new C6073c(iBinder);
        }
    }
}
