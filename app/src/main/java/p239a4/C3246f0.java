package p239a4;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import org.joda.time.DateTimeConstants;
import p211X3.C2837d;
import p251b4.AbstractC4253b;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: a4.f0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3246f0 implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    static void m14602a(C3245f c3245f, Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, c3245f.f13167n);
        AbstractC4254c.m22328j(parcel, 2, c3245f.f13168o);
        AbstractC4254c.m22328j(parcel, 3, c3245f.f13169p);
        AbstractC4254c.m22334p(parcel, 4, c3245f.f13170q, false);
        AbstractC4254c.m22327i(parcel, 5, c3245f.f13171r, false);
        AbstractC4254c.m22336r(parcel, 6, c3245f.f13172s, i8, false);
        AbstractC4254c.m22323e(parcel, 7, c3245f.f13173t, false);
        AbstractC4254c.m22333o(parcel, 8, c3245f.f13174u, i8, false);
        AbstractC4254c.m22336r(parcel, 10, c3245f.f13175v, i8, false);
        AbstractC4254c.m22336r(parcel, 11, c3245f.f13176w, i8, false);
        AbstractC4254c.m22321c(parcel, 12, c3245f.f13177x);
        AbstractC4254c.m22328j(parcel, 13, c3245f.f13178y);
        AbstractC4254c.m22321c(parcel, 14, c3245f.f13179z);
        AbstractC4254c.m22334p(parcel, 15, c3245f.m14601d(), false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM22316w = AbstractC4253b.m22316w(parcel);
        Scope[] scopeArr = C3245f.f13164B;
        Bundle bundle = new Bundle();
        C2837d[] c2837dArr = C3245f.f13165C;
        C2837d[] c2837dArr2 = c2837dArr;
        String strM22299f = null;
        IBinder iBinderM22310q = null;
        Account account = null;
        String strM22299f2 = null;
        int iM22311r = 0;
        int iM22311r2 = 0;
        int iM22311r3 = 0;
        boolean zM22305l = false;
        int iM22311r4 = 0;
        boolean zM22305l2 = false;
        while (parcel.dataPosition() < iM22316w) {
            int iM22309p = AbstractC4253b.m22309p(parcel);
            switch (AbstractC4253b.m22304k(iM22309p)) {
                case 1:
                    iM22311r = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 2:
                    iM22311r2 = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 3:
                    iM22311r3 = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 4:
                    strM22299f = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
                case 5:
                    iBinderM22310q = AbstractC4253b.m22310q(parcel, iM22309p);
                    break;
                case 6:
                    scopeArr = (Scope[]) AbstractC4253b.m22301h(parcel, iM22309p, Scope.CREATOR);
                    break;
                case 7:
                    bundle = AbstractC4253b.m22294a(parcel, iM22309p);
                    break;
                case 8:
                    account = (Account) AbstractC4253b.m22298e(parcel, iM22309p, Account.CREATOR);
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                default:
                    AbstractC4253b.m22315v(parcel, iM22309p);
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    c2837dArr = (C2837d[]) AbstractC4253b.m22301h(parcel, iM22309p, C2837d.CREATOR);
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    c2837dArr2 = (C2837d[]) AbstractC4253b.m22301h(parcel, iM22309p, C2837d.CREATOR);
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    zM22305l = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 13:
                    iM22311r4 = AbstractC4253b.m22311r(parcel, iM22309p);
                    break;
                case 14:
                    zM22305l2 = AbstractC4253b.m22305l(parcel, iM22309p);
                    break;
                case 15:
                    strM22299f2 = AbstractC4253b.m22299f(parcel, iM22309p);
                    break;
            }
        }
        AbstractC4253b.m22303j(parcel, iM22316w);
        return new C3245f(iM22311r, iM22311r2, iM22311r3, strM22299f, iBinderM22310q, scopeArr, bundle, account, c2837dArr, c2837dArr2, zM22305l, iM22311r4, zM22305l2, strM22299f2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i8) {
        return new C3245f[i8];
    }
}
