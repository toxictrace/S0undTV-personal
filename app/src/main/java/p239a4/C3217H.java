package p239a4;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p251b4.AbstractC4253b;

/* JADX INFO: renamed from: a4.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3217H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        Account account = null;
        int iM22311r = 0;
        int iM22311r2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            int iM22304k = AbstractC4253b.m22304k(iM22309p);
            if (iM22304k == 1) {
                iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
            } else if (iM22304k == 2) {
                account = (Account) AbstractC4253b.m22298e(parcel, iM22309p, Account.CREATOR);
            } else if (iM22304k == 3) {
                iM22311r2 = AbstractC4253b.m22311r(parcel, iM22309p);
            } else if (iM22304k != 4) {
                AbstractC4253b.m22315v(parcel, iM22309p);
            } else {
                googleSignInAccount = (GoogleSignInAccount) AbstractC4253b.m22298e(parcel, iM22309p, GoogleSignInAccount.CREATOR);
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C3216G(iM22311r, account, iM22311r2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C3216G[i8];
    }
}
