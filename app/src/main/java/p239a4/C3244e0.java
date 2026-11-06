package p239a4;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: a4.e0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3244e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        C3265p c3265p = null;
        int[] iArrM22296c = null;
        int[] iArrM22296c2 = null;
        boolean zM22305l = false;
        boolean zM22305l2 = false;
        int iM22311r = 0;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            switch (AbstractC4253b.m22304k(iM22309p)) {
                case 1:
                    c3265p = (C3265p) AbstractC4253b.m22298e(parcel, iM22309p, C3265p.CREATOR);
                    break;
                case 2:
                    zM22305l = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 3:
                    zM22305l2 = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 4:
                    iArrM22296c = AbstractC4253b.m22296c(parcel, iM22309p);
                    break;
                case 5:
                    iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 6:
                    iArrM22296c2 = AbstractC4253b.m22296c(parcel, iM22309p);
                    break;
                default:
                    AbstractC4253b.m22315v(parcel, iM22309p);
                    break;
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C3243e(c3265p, zM22305l, zM22305l2, iArrM22296c, iM22311r, iArrM22296c2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C3243e[i8];
    }
}
