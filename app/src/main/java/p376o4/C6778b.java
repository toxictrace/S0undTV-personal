package p376o4;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: o4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6778b extends AbstractC4252a {
    public static final Parcelable.Creator<C6778b> CREATOR = new C6779c();

    /* JADX INFO: renamed from: n */
    final int f29652n;

    /* JADX INFO: renamed from: o */
    private int f29653o;

    /* JADX INFO: renamed from: p */
    private Intent f29654p;

    C6778b(int i8, int i9, Intent intent) {
        this.f29652n = i8;
        this.f29653o = i9;
        this.f29654p = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int i9 = this.f29652n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, i9);
        AbstractC4254c.m22328j(parcel, 2, this.f29653o);
        AbstractC4254c.m22333o(parcel, 3, this.f29654p, i8, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
