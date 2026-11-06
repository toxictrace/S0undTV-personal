package p211X3;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: X3.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2825G implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        boolean zM22305l = false;
        boolean zM22305l2 = false;
        boolean zM22305l3 = false;
        boolean zM22305l4 = false;
        String strM22299f = null;
        IBinder iBinderM22310q = null;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            switch (AbstractC4253b.m22304k(iM22309p)) {
                case 1:
                    strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 2:
                    zM22305l = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 3:
                    zM22305l2 = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 4:
                    iBinderM22310q = AbstractC4253b.m22310q(parcel, iM22309p);
                    break;
                case 5:
                    zM22305l3 = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 6:
                    zM22305l4 = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                default:
                    AbstractC4253b.m22315v(parcel, iM22309p);
                    break;
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C2824F(strM22299f, zM22305l, zM22305l2, iBinderM22310q, zM22305l3, zM22305l4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C2824F[i8];
    }
}
