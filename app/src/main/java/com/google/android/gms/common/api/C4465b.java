package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import p211X3.C2835b;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: com.google.android.gms.common.api.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4465b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        String strM22299f = null;
        C2835b c2835b = null;
        int iM22311r = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            int iM22304k = AbstractC4253b.m22304k(iM22309p);
            if (iM22304k == 1) {
                iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
            } else if (iM22304k == 2) {
                strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
            } else if (iM22304k == 3) {
                pendingIntent = (PendingIntent) AbstractC4253b.m22298e(parcel, iM22309p, PendingIntent.CREATOR);
            } else if (iM22304k != 4) {
                AbstractC4253b.m22315v(parcel, iM22309p);
            } else {
                c2835b = (C2835b) AbstractC4253b.m22298e(parcel, iM22309p, C2835b.CREATOR);
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new Status(iM22311r, strM22299f, pendingIntent, c2835b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new Status[i8];
    }
}
