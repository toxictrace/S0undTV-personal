package p239a4;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p211X3.C2835b;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: a4.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3219J implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        int iM22311r = 0;
        boolean zM22305l = false;
        boolean zM22305l2 = false;
        IBinder iBinderM22310q = null;
        C2835b c2835b = null;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            int iM22304k = AbstractC4253b.m22304k(iM22309p);
            if (iM22304k == 1) {
                iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
            } else if (iM22304k == 2) {
                iBinderM22310q = AbstractC4253b.m22310q(parcel, iM22309p);
            } else if (iM22304k == 3) {
                c2835b = (C2835b) AbstractC4253b.m22298e(parcel, iM22309p, C2835b.CREATOR);
            } else if (iM22304k == 4) {
                zM22305l = AbstractC4253b.m22305l(parcel, iM22309p);
            } else if (iM22304k != 5) {
                AbstractC4253b.m22315v(parcel, iM22309p);
            } else {
                zM22305l2 = AbstractC4253b.m22305l(parcel, iM22309p);
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C3218I(iM22311r, iBinderM22310q, c2835b, zM22305l, zM22305l2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C3218I[i8];
    }
}
