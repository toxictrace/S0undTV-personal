package p239a4;

import android.os.Parcel;
import android.os.Parcelable;
import org.joda.time.DateTimeConstants;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: a4.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3215F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        int iM22311r = -1;
        int iM22311r2 = 0;
        int iM22311r3 = 0;
        int iM22311r4 = 0;
        int iM22311r5 = 0;
        String strM22299f = null;
        String strM22299f2 = null;
        long jM22312s = 0;
        long jM22312s2 = 0;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            switch (AbstractC4253b.m22304k(iM22309p)) {
                case 1:
                    iM22311r2 = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 2:
                    iM22311r3 = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 3:
                    iM22311r4 = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 4:
                    jM22312s = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 5:
                    jM22312s2 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 6:
                    strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 7:
                    strM22299f2 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 8:
                    iM22311r5 = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                default:
                    AbstractC4253b.m22315v(parcel, iM22309p);
                    break;
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C3257l(iM22311r2, iM22311r3, iM22311r4, jM22312s, jM22312s2, strM22299f, strM22299f2, iM22311r5, iM22311r);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C3257l[i8];
    }
}
