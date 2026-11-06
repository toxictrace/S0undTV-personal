package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.K0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4595K0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        Bundle bundleM22294a = null;
        String strM22299f = null;
        boolean zM22305l = false;
        long jM22312s = 0;
        long jM22312s2 = 0;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            int iM22304k = AbstractC4253b.m22304k(iM22309p);
            if (iM22304k == 1) {
                jM22312s = AbstractC4253b.m22312s(parcel, iM22309p);
            } else if (iM22304k == 2) {
                jM22312s2 = AbstractC4253b.m22312s(parcel, iM22309p);
            } else if (iM22304k == 3) {
                zM22305l = AbstractC4253b.m22305l(parcel, iM22309p);
            } else if (iM22304k == 7) {
                bundleM22294a = AbstractC4253b.m22294a(parcel, iM22309p);
            } else if (iM22304k != 8) {
                AbstractC4253b.m22315v(parcel, iM22309p);
            } else {
                strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C4586J0(jM22312s, jM22312s2, zM22305l, bundleM22294a, strM22299f);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C4586J0[i8];
    }
}
