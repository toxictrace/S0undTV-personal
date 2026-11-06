package p239a4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p211X3.C2837d;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: a4.d0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3242d0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        Bundle bundleM22294a = null;
        C3243e c3243e = null;
        int iM22311r = 0;
        C2837d[] c2837dArr = null;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            int iM22304k = AbstractC4253b.m22304k(iM22309p);
            if (iM22304k == 1) {
                bundleM22294a = AbstractC4253b.m22294a(parcel, iM22309p);
            } else if (iM22304k == 2) {
                c2837dArr = (C2837d[]) AbstractC4253b.m22301h(parcel, iM22309p, C2837d.CREATOR);
            } else if (iM22304k == 3) {
                iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
            } else if (iM22304k != 4) {
                AbstractC4253b.m22315v(parcel, iM22309p);
            } else {
                c3243e = (C3243e) AbstractC4253b.m22298e(parcel, iM22309p, C3243e.CREATOR);
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C3240c0(bundleM22294a, c2837dArr, iM22311r, c3243e);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C3240c0[i8];
    }
}
