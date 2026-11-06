package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import org.joda.time.DateTimeConstants;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.C6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4990C6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        boolean zM22305l = false;
        int iM22311r = 0;
        boolean zM22305l2 = false;
        boolean zM22305l3 = false;
        int iM22311r2 = 0;
        int iM22311r3 = 0;
        long jM22312s = 0;
        long jM22312s2 = 0;
        long jM22312s3 = 0;
        long jM22312s4 = 0;
        long jM22312s5 = 0;
        long jM22312s6 = 0;
        long jM22312s7 = 0;
        String strM22299f = "";
        String strM22299f2 = strM22299f;
        String strM22299f3 = strM22299f2;
        String strM22299f4 = strM22299f3;
        String strM22299f5 = null;
        String strM22299f6 = null;
        String strM22299f7 = null;
        String strM22299f8 = null;
        String strM22299f9 = null;
        String strM22299f10 = null;
        Boolean boolM22306m = null;
        ArrayList arrayListM22300g = null;
        String strM22299f11 = null;
        String strM22299f12 = null;
        int iM22311r4 = 100;
        boolean zM22305l4 = true;
        boolean zM22305l5 = true;
        long jM22312s8 = -2147483648L;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            switch (AbstractC4253b.m22304k(iM22309p)) {
                case 2:
                    strM22299f5 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 3:
                    strM22299f6 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 4:
                    strM22299f7 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 5:
                    strM22299f8 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 6:
                    jM22312s = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 7:
                    jM22312s2 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 8:
                    strM22299f9 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    zM22305l4 = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    zM22305l = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    jM22312s8 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    strM22299f10 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 13:
                case 17:
                case 19:
                case 20:
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                case 33:
                default:
                    AbstractC4253b.m22315v(parcel, iM22309p);
                    break;
                case 14:
                    jM22312s3 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 15:
                    iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 16:
                    zM22305l5 = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 18:
                    zM22305l2 = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 21:
                    boolM22306m = AbstractC4253b.m22306m(parcel, iM22309p);
                    break;
                case 22:
                    jM22312s4 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 23:
                    arrayListM22300g = AbstractC4253b.m22300g(parcel, iM22309p);
                    break;
                case 25:
                    strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 26:
                    strM22299f2 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 27:
                    strM22299f11 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 28:
                    zM22305l3 = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 29:
                    jM22312s5 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 30:
                    iM22311r4 = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 31:
                    strM22299f3 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 32:
                    iM22311r2 = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 34:
                    jM22312s6 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 35:
                    strM22299f12 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 36:
                    strM22299f4 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 37:
                    jM22312s7 = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case 38:
                    iM22311r3 = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C4982B6(strM22299f5, strM22299f6, strM22299f7, strM22299f8, jM22312s, jM22312s2, strM22299f9, zM22305l4, zM22305l, jM22312s8, strM22299f10, jM22312s3, iM22311r, zM22305l5, zM22305l2, boolM22306m, jM22312s4, arrayListM22300g, strM22299f, strM22299f2, strM22299f11, zM22305l3, jM22312s5, iM22311r4, strM22299f3, iM22311r2, jM22312s6, strM22299f12, strM22299f4, jM22312s7, iM22311r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C4982B6[i8];
    }
}
