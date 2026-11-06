package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import org.joda.time.DateTimeConstants;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5230j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        String strM22299f = null;
        String strM22299f2 = null;
        C5333v6 c5333v6 = null;
        String strM22299f3 = null;
        C5015G c5015g = null;
        C5015G c5015g2 = null;
        C5015G c5015g3 = null;
        long jM22312s = 0;
        long jM22312s2 = 0;
        long jM22312s3 = 0;
        boolean zM22305l = false;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            switch (AbstractC4253b.m22304k(iM22309p)) {
                case 2:
                    strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 3:
                    strM22299f2 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 4:
                    c5333v6 = (C5333v6) AbstractC4253b.m22298e(parcel, iM22309p, C5333v6.CREATOR);
                    break;
                case 5:
                    jM22312s = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 6:
                    zM22305l = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 7:
                    strM22299f3 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 8:
                    c5015g = (C5015G) AbstractC4253b.m22298e(parcel, iM22309p, C5015G.CREATOR);
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    jM22312s2 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    c5015g2 = (C5015G) AbstractC4253b.m22298e(parcel, iM22309p, C5015G.CREATOR);
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    jM22312s3 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    c5015g3 = (C5015G) AbstractC4253b.m22298e(parcel, iM22309p, C5015G.CREATOR);
                    break;
                default:
                    AbstractC4253b.m22315v(parcel, iM22309p);
                    break;
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C5222i(strM22299f, strM22299f2, c5333v6, jM22312s, zM22305l, strM22299f3, c5015g, jM22312s2, c5015g2, jM22312s3, c5015g3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C5222i[i8];
    }
}
