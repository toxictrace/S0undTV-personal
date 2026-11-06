package p358m4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: m4.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6640N extends AbstractC4252a {
    public static final Parcelable.Creator<C6640N> CREATOR = new C6641O();

    /* JADX INFO: renamed from: n */
    public final List f29323n;

    C6640N(List list) {
        this.f29323n = list;
    }

    /* JADX INFO: renamed from: d */
    public static C6640N m32164d(EnumC6637K... enumC6637KArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(enumC6637KArr[0].m32160a()));
        return new C6640N(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        List list = this.f29323n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22330l(parcel, 1, list, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
