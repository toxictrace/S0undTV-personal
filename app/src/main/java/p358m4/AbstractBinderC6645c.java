package p358m4;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractBinderC4648Q;
import com.google.android.gms.internal.measurement.AbstractC4665S;
import com.google.android.gms.measurement.internal.C4982B6;
import com.google.android.gms.measurement.internal.C5015G;
import com.google.android.gms.measurement.internal.C5206g;
import com.google.android.gms.measurement.internal.C5222i;
import com.google.android.gms.measurement.internal.C5333v6;
import java.util.List;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: m4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC6645c extends AbstractBinderC4648Q implements InterfaceC6646d {
    public AbstractBinderC6645c() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC4648Q
    /* JADX INFO: renamed from: a */
    protected final boolean mo23531a(int i8, Parcel parcel, Parcel parcel2, int i9) {
        InterfaceC6652j c6650h = null;
        InterfaceC6649g c6647e = null;
        switch (i8) {
            case 1:
                C5015G c5015g = (C5015G) AbstractC4665S.m23984b(parcel, C5015G.CREATOR);
                C4982B6 c4982b6 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25460B(c5015g, c4982b6);
                parcel2.writeNoException();
                return true;
            case 2:
                C5333v6 c5333v6 = (C5333v6) AbstractC4665S.m23984b(parcel, C5333v6.CREATOR);
                C4982B6 c4982b7 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25465J(c5333v6, c4982b7);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            case 22:
            case 23:
            case 28:
            default:
                return false;
            case 4:
                C4982B6 c4982b8 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25468N(c4982b8);
                parcel2.writeNoException();
                return true;
            case 5:
                C5015G c5015g2 = (C5015G) AbstractC4665S.m23984b(parcel, C5015G.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                AbstractC4665S.m23988f(parcel);
                mo26088o(c5015g2, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                C4982B6 c4982b9 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25461D(c4982b9);
                parcel2.writeNoException();
                return true;
            case 7:
                C4982B6 c4982b10 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                boolean zM23983a = AbstractC4665S.m23983a(parcel);
                AbstractC4665S.m23988f(parcel);
                List listMo26076a0 = mo26076a0(c4982b10, zM23983a);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo26076a0);
                return true;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                C5015G c5015g3 = (C5015G) AbstractC4665S.m23984b(parcel, C5015G.CREATOR);
                String string3 = parcel.readString();
                AbstractC4665S.m23988f(parcel);
                byte[] bArrMo25464H = mo25464H(c5015g3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrMo25464H);
                return true;
            case DateTimeConstants.OCTOBER /* 10 */:
                long j8 = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                AbstractC4665S.m23988f(parcel);
                mo25477r(j8, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case DateTimeConstants.NOVEMBER /* 11 */:
                C4982B6 c4982b11 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                String strMo25471U = mo25471U(c4982b11);
                parcel2.writeNoException();
                parcel2.writeString(strMo25471U);
                return true;
            case DateTimeConstants.DECEMBER /* 12 */:
                C5222i c5222i = (C5222i) AbstractC4665S.m23984b(parcel, C5222i.CREATOR);
                C4982B6 c4982b12 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25476l(c5222i, c4982b12);
                parcel2.writeNoException();
                return true;
            case 13:
                C5222i c5222i2 = (C5222i) AbstractC4665S.m23984b(parcel, C5222i.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo26075I(c5222i2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zM23983a2 = AbstractC4665S.m23983a(parcel);
                C4982B6 c4982b13 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                List listMo25470T = mo25470T(string7, string8, zM23983a2, c4982b13);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo25470T);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zM23983a3 = AbstractC4665S.m23983a(parcel);
                AbstractC4665S.m23988f(parcel);
                List listMo25475j = mo25475j(string9, string10, string11, zM23983a3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo25475j);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                C4982B6 c4982b14 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                List listMo25472V = mo25472V(string12, string13, c4982b14);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo25472V);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                AbstractC4665S.m23988f(parcel);
                List listMo25479u = mo25479u(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo25479u);
                return true;
            case 18:
                C4982B6 c4982b15 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25478s(c4982b15);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                C4982B6 c4982b16 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25467L(bundle, c4982b16);
                parcel2.writeNoException();
                return true;
            case 20:
                C4982B6 c4982b17 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25473Y(c4982b17);
                parcel2.writeNoException();
                return true;
            case 21:
                C4982B6 c4982b18 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                C6643a c6643aMo25466K = mo25466K(c4982b18);
                parcel2.writeNoException();
                if (c6643aMo25466K == null) {
                    parcel2.writeInt(0);
                } else {
                    parcel2.writeInt(1);
                    c6643aMo25466K.writeToParcel(parcel2, 1);
                }
                return true;
            case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                C4982B6 c4982b19 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                Bundle bundle2 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                AbstractC4665S.m23988f(parcel);
                List listMo26089z = mo26089z(c4982b19, bundle2);
                parcel2.writeNoException();
                parcel2.writeTypedList(listMo26089z);
                return true;
            case 25:
                C4982B6 c4982b20 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25480x(c4982b20);
                parcel2.writeNoException();
                return true;
            case 26:
                C4982B6 c4982b21 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25462E(c4982b21);
                parcel2.writeNoException();
                return true;
            case 27:
                C4982B6 c4982b22 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25469Q(c4982b22);
                parcel2.writeNoException();
                return true;
            case 29:
                C4982B6 c4982b23 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                C6640N c6640n = (C6640N) AbstractC4665S.m23984b(parcel, C6640N.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
                    c6650h = iInterfaceQueryLocalInterface instanceof InterfaceC6652j ? (InterfaceC6652j) iInterfaceQueryLocalInterface : new C6650h(strongBinder);
                }
                AbstractC4665S.m23988f(parcel);
                mo25474Z(c4982b23, c6640n, c6650h);
                parcel2.writeNoException();
                return true;
            case 30:
                C4982B6 c4982b24 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                C5206g c5206g = (C5206g) AbstractC4665S.m23984b(parcel, C5206g.CREATOR);
                AbstractC4665S.m23988f(parcel);
                mo25463G(c4982b24, c5206g);
                parcel2.writeNoException();
                return true;
            case 31:
                C4982B6 c4982b25 = (C4982B6) AbstractC4665S.m23984b(parcel, C4982B6.CREATOR);
                Bundle bundle3 = (Bundle) AbstractC4665S.m23984b(parcel, Bundle.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
                    c6647e = iInterfaceQueryLocalInterface2 instanceof InterfaceC6649g ? (InterfaceC6649g) iInterfaceQueryLocalInterface2 : new C6647e(strongBinder2);
                }
                AbstractC4665S.m23988f(parcel);
                mo25481y(c4982b25, bundle3, c6647e);
                parcel2.writeNoException();
                return true;
        }
    }
}
