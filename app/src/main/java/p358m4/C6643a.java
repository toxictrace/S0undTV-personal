package p358m4;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: m4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6643a extends AbstractC4252a {
    public static final Parcelable.Creator<C6643a> CREATOR = new C6644b();

    /* JADX INFO: renamed from: n */
    public final Bundle f29324n;

    public C6643a(Bundle bundle) {
        this.f29324n = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        Bundle bundle = this.f29324n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22323e(parcel, 1, bundle, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
