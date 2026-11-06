package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.T5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5115T5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        int iM22311r = 0;
        long jM22312s = 0;
        String strM22299f = null;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            int iM22304k = AbstractC4253b.m22304k(iM22309p);
            if (iM22304k == 1) {
                strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
            } else if (iM22304k == 2) {
                jM22312s = AbstractC4253b.m22312s(parcel, iM22309p);
            } else if (iM22304k != 3) {
                AbstractC4253b.m22315v(parcel, iM22309p);
            } else {
                iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C5108S5(strM22299f, jM22312s, iM22311r);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C5108S5[i8];
    }
}
