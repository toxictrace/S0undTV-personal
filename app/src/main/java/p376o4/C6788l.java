package p376o4;

import android.os.Parcel;
import android.os.Parcelable;
import p211X3.C2835b;
import p239a4.C3218I;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: o4.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6788l extends AbstractC4252a {
    public static final Parcelable.Creator<C6788l> CREATOR = new C6789m();

    /* JADX INFO: renamed from: n */
    final int f29659n;

    /* JADX INFO: renamed from: o */
    private final C2835b f29660o;

    /* JADX INFO: renamed from: p */
    private final C3218I f29661p;

    C6788l(int i8, C2835b c2835b, C3218I c3218i) {
        this.f29659n = i8;
        this.f29660o = c2835b;
        this.f29661p = c3218i;
    }

    /* JADX INFO: renamed from: d */
    public final C2835b m32478d() {
        return this.f29660o;
    }

    /* JADX INFO: renamed from: e */
    public final C3218I m32479e() {
        return this.f29661p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, this.f29659n);
        AbstractC4254c.m22333o(parcel, 2, this.f29660o, i8, false);
        AbstractC4254c.m22333o(parcel, 3, this.f29661p, i8, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
