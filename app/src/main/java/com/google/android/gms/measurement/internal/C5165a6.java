package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5165a6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        ArrayList arrayListM22302i = null;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            if (AbstractC4253b.m22304k(iM22309p) != 1) {
                AbstractC4253b.m22315v(parcel, iM22309p);
            } else {
                arrayListM22302i = AbstractC4253b.m22302i(parcel, iM22309p, C5143X5.CREATOR);
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C5157Z5(arrayListM22302i);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C5157Z5[i8];
    }
}
