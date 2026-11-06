package p239a4;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import p211X3.C2837d;
import p251b4.AbstractC4252a;

/* JADX INFO: renamed from: a4.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3245f extends AbstractC4252a {

    /* JADX INFO: renamed from: A */
    private final String f13166A;

    /* JADX INFO: renamed from: n */
    final int f13167n;

    /* JADX INFO: renamed from: o */
    final int f13168o;

    /* JADX INFO: renamed from: p */
    final int f13169p;

    /* JADX INFO: renamed from: q */
    String f13170q;

    /* JADX INFO: renamed from: r */
    IBinder f13171r;

    /* JADX INFO: renamed from: s */
    Scope[] f13172s;

    /* JADX INFO: renamed from: t */
    Bundle f13173t;

    /* JADX INFO: renamed from: u */
    Account f13174u;

    /* JADX INFO: renamed from: v */
    C2837d[] f13175v;

    /* JADX INFO: renamed from: w */
    C2837d[] f13176w;

    /* JADX INFO: renamed from: x */
    final boolean f13177x;

    /* JADX INFO: renamed from: y */
    final int f13178y;

    /* JADX INFO: renamed from: z */
    boolean f13179z;
    public static final Parcelable.Creator<C3245f> CREATOR = new C3246f0();

    /* JADX INFO: renamed from: B */
    static final Scope[] f13164B = new Scope[0];

    /* JADX INFO: renamed from: C */
    static final C2837d[] f13165C = new C2837d[0];

    C3245f(int i8, int i9, int i10, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C2837d[] c2837dArr, C2837d[] c2837dArr2, boolean z8, int i11, boolean z9, String str2) {
        scopeArr = scopeArr == null ? f13164B : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        c2837dArr = c2837dArr == null ? f13165C : c2837dArr;
        c2837dArr2 = c2837dArr2 == null ? f13165C : c2837dArr2;
        this.f13167n = i8;
        this.f13168o = i9;
        this.f13169p = i10;
        if ("com.google.android.gms".equals(str)) {
            this.f13170q = "com.google.android.gms";
        } else {
            this.f13170q = str;
        }
        if (i8 < 2) {
            this.f13174u = iBinder != null ? AbstractBinderC3235a.m14523i(InterfaceC3251i.a.m14624h(iBinder)) : null;
        } else {
            this.f13171r = iBinder;
            this.f13174u = account;
        }
        this.f13172s = scopeArr;
        this.f13173t = bundle;
        this.f13175v = c2837dArr;
        this.f13176w = c2837dArr2;
        this.f13177x = z8;
        this.f13178y = i11;
        this.f13179z = z9;
        this.f13166A = str2;
    }

    /* JADX INFO: renamed from: d */
    public String m14601d() {
        return this.f13166A;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        C3246f0.m14602a(this, parcel, i8);
    }
}
