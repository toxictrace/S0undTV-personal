package p239a4;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: a4.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3216G extends AbstractC4252a {
    public static final Parcelable.Creator<C3216G> CREATOR = new C3217H();

    /* JADX INFO: renamed from: n */
    final int f13078n;

    /* JADX INFO: renamed from: o */
    private final Account f13079o;

    /* JADX INFO: renamed from: p */
    private final int f13080p;

    /* JADX INFO: renamed from: q */
    private final GoogleSignInAccount f13081q;

    C3216G(int i8, Account account, int i9, GoogleSignInAccount googleSignInAccount) {
        this.f13078n = i8;
        this.f13079o = account;
        this.f13080p = i9;
        this.f13081q = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int i9 = this.f13078n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, i9);
        AbstractC4254c.m22333o(parcel, 2, this.f13079o, i8, false);
        AbstractC4254c.m22328j(parcel, 3, this.f13080p);
        AbstractC4254c.m22333o(parcel, 4, this.f13081q, i8, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    public C3216G(Account account, int i8, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i8, googleSignInAccount);
    }
}
