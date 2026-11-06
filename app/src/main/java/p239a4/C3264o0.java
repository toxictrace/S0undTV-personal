package p239a4;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import p331j4.AbstractC6475a;
import p331j4.AbstractC6479e;

/* JADX INFO: renamed from: a4.o0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3264o0 extends AbstractC6475a implements InterfaceC3251i {
    C3264o0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // p239a4.InterfaceC3251i
    /* JADX INFO: renamed from: c */
    public final Account mo14623c() {
        Parcel parcelM31766a = m31766a(2, m31767h());
        Account account = (Account) AbstractC6479e.m31769a(parcelM31766a, Account.CREATOR);
        parcelM31766a.recycle();
        return account;
    }
}
