package p239a4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p211X3.C2837d;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: a4.c0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3240c0 extends AbstractC4252a {
    public static final Parcelable.Creator<C3240c0> CREATOR = new C3242d0();

    /* JADX INFO: renamed from: n */
    Bundle f13139n;

    /* JADX INFO: renamed from: o */
    C2837d[] f13140o;

    /* JADX INFO: renamed from: p */
    int f13141p;

    /* JADX INFO: renamed from: q */
    C3243e f13142q;

    C3240c0(Bundle bundle, C2837d[] c2837dArr, int i8, C3243e c3243e) {
        this.f13139n = bundle;
        this.f13140o = c2837dArr;
        this.f13141p = i8;
        this.f13142q = c3243e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22323e(parcel, 1, this.f13139n, false);
        AbstractC4254c.m22336r(parcel, 2, this.f13140o, i8, false);
        AbstractC4254c.m22328j(parcel, 3, this.f13141p);
        AbstractC4254c.m22333o(parcel, 4, this.f13142q, i8, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
