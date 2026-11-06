package p376o4;

import android.os.Parcel;
import org.joda.time.DateTimeConstants;
import p322i4.AbstractBinderC6352b;
import p322i4.AbstractC6353c;

/* JADX INFO: renamed from: o4.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC6781e extends AbstractBinderC6352b implements InterfaceC6782f {
    public AbstractBinderC6781e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // p322i4.AbstractBinderC6352b
    /* JADX INFO: renamed from: c0 */
    protected final boolean mo31372c0(int i8, Parcel parcel, Parcel parcel2, int i9) {
        switch (i8) {
            case 3:
                AbstractC6353c.m31374b(parcel);
                break;
            case 4:
                AbstractC6353c.m31374b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                AbstractC6353c.m31374b(parcel);
                break;
            case 7:
                AbstractC6353c.m31374b(parcel);
                break;
            case 8:
                C6788l c6788l = (C6788l) AbstractC6353c.m31373a(parcel, C6788l.CREATOR);
                AbstractC6353c.m31374b(parcel);
                mo14067m(c6788l);
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                AbstractC6353c.m31374b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
