package p376o4;

import android.os.Parcel;
import android.os.Parcelable;
import p239a4.C3216G;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: o4.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6786j extends AbstractC4252a {
    public static final Parcelable.Creator<C6786j> CREATOR = new C6787k();

    /* JADX INFO: renamed from: n */
    final int f29657n;

    /* JADX INFO: renamed from: o */
    final C3216G f29658o;

    C6786j(int i8, C3216G c3216g) {
        this.f29657n = i8;
        this.f29658o = c3216g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, this.f29657n);
        AbstractC4254c.m22333o(parcel, 2, this.f29658o, i8, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
