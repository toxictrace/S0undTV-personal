package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.Y5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5150Y5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        byte[] bArrM22295b = null;
        String strM22299f = null;
        Bundle bundleM22294a = null;
        String strM22299f2 = null;
        long jM22312s = 0;
        long jM22312s2 = 0;
        int iM22311r = 0;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            switch (AbstractC4253b.m22304k(iM22309p)) {
                case 1:
                    jM22312s = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 2:
                    bArrM22295b = AbstractC4253b.m22295b(parcel, iM22309p);
                    break;
                case 3:
                    strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 4:
                    bundleM22294a = AbstractC4253b.m22294a(parcel, iM22309p);
                    break;
                case 5:
                    iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 6:
                    jM22312s2 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 7:
                    strM22299f2 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                default:
                    AbstractC4253b.m22315v(parcel, iM22309p);
                    break;
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C5143X5(jM22312s, bArrM22295b, strM22299f, bundleM22294a, iM22311r, jM22312s2, strM22299f2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C5143X5[i8];
    }
}
