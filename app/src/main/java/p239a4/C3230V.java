package p239a4;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: a4.V */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3230V implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        int iM22311r = 0;
        boolean zM22305l = false;
        boolean zM22305l2 = false;
        int iM22311r2 = 0;
        int iM22311r3 = 0;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            int iM22304k = AbstractC4253b.m22304k(iM22309p);
            if (iM22304k == 1) {
                iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
            } else if (iM22304k == 2) {
                zM22305l = AbstractC4253b.m22305l(parcel, iM22309p);
            } else if (iM22304k == 3) {
                zM22305l2 = AbstractC4253b.m22305l(parcel, iM22309p);
            } else if (iM22304k == 4) {
                iM22311r2 = AbstractC4253b.m22311r(parcel, iM22309p);
            } else if (iM22304k != 5) {
                AbstractC4253b.m22315v(parcel, iM22309p);
            } else {
                iM22311r3 = AbstractC4253b.m22311r(parcel, iM22309p);
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C3265p(iM22311r, zM22305l, zM22305l2, iM22311r2, iM22311r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C3265p[i8];
    }
}
