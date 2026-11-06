package p376o4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: o4.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6784h extends AbstractC4252a {
    public static final Parcelable.Creator<C6784h> CREATOR = new C6785i();

    /* JADX INFO: renamed from: n */
    private final List f29655n;

    /* JADX INFO: renamed from: o */
    private final String f29656o;

    public C6784h(List list, String str) {
        this.f29655n = list;
        this.f29656o = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        List list = this.f29655n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22335q(parcel, 1, list, false);
        AbstractC4254c.m22334p(parcel, 2, this.f29656o, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
