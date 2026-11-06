package p211X3;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: X3.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2826H extends AbstractC4252a {
    public static final Parcelable.Creator<C2826H> CREATOR = new C2827I();

    /* JADX INFO: renamed from: n */
    private final boolean f11855n;

    /* JADX INFO: renamed from: o */
    private final String f11856o;

    /* JADX INFO: renamed from: p */
    private final int f11857p;

    /* JADX INFO: renamed from: q */
    private final int f11858q;

    C2826H(boolean z8, String str, int i8, int i9) {
        this.f11855n = z8;
        this.f11856o = str;
        this.f11857p = AbstractC2833O.m13335a(i8) - 1;
        this.f11858q = AbstractC2854u.m13394a(i9) - 1;
    }

    /* JADX INFO: renamed from: d */
    public final String m13324d() {
        return this.f11856o;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m13325e() {
        return this.f11855n;
    }

    /* JADX INFO: renamed from: l */
    public final int m13326l() {
        return AbstractC2854u.m13394a(this.f11858q);
    }

    /* JADX INFO: renamed from: m */
    public final int m13327m() {
        return AbstractC2833O.m13335a(this.f11857p);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22321c(parcel, 1, this.f11855n);
        AbstractC4254c.m22334p(parcel, 2, this.f11856o, false);
        AbstractC4254c.m22328j(parcel, 3, this.f11857p);
        AbstractC4254c.m22328j(parcel, 4, this.f11858q);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
