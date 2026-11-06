package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import org.joda.time.DateTimeConstants;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: com.google.android.gms.auth.api.signin.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4463a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        String strM22299f = null;
        String strM22299f2 = null;
        String strM22299f3 = null;
        String strM22299f4 = null;
        Uri uri = null;
        String strM22299f5 = null;
        String strM22299f6 = null;
        ArrayList arrayListM22302i = null;
        String strM22299f7 = null;
        String strM22299f8 = null;
        long jM22312s = 0;
        int iM22311r = 0;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            switch (AbstractC4253b.m22304k(iM22309p)) {
                case 1:
                    iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 2:
                    strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 3:
                    strM22299f2 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 4:
                    strM22299f3 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 5:
                    strM22299f4 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 6:
                    uri = (Uri) AbstractC4253b.m22298e(parcel, iM22309p, Uri.CREATOR);
                    break;
                case 7:
                    strM22299f5 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 8:
                    jM22312s = AbstractC4253b.m22312s(parcel, iM22309p);
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    strM22299f6 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    arrayListM22302i = AbstractC4253b.m22302i(parcel, iM22309p, Scope.CREATOR);
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    strM22299f7 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    strM22299f8 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                default:
                    AbstractC4253b.m22315v(parcel, iM22309p);
                    break;
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new GoogleSignInAccount(iM22311r, strM22299f, strM22299f2, strM22299f3, strM22299f4, uri, strM22299f5, jM22312s, strM22299f6, arrayListM22302i, strM22299f7, strM22299f8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new GoogleSignInAccount[i8];
    }
}
