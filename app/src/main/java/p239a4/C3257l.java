package p239a4;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: a4.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3257l extends AbstractC4252a {
    public static final Parcelable.Creator<C3257l> CREATOR = new C3215F();

    /* JADX INFO: renamed from: n */
    private final int f13211n;

    /* JADX INFO: renamed from: o */
    private final int f13212o;

    /* JADX INFO: renamed from: p */
    private final int f13213p;

    /* JADX INFO: renamed from: q */
    private final long f13214q;

    /* JADX INFO: renamed from: r */
    private final long f13215r;

    /* JADX INFO: renamed from: s */
    private final String f13216s;

    /* JADX INFO: renamed from: t */
    private final String f13217t;

    /* JADX INFO: renamed from: u */
    private final int f13218u;

    /* JADX INFO: renamed from: v */
    private final int f13219v;

    public C3257l(int i8, int i9, int i10, long j8, long j9, String str, String str2, int i11, int i12) {
        this.f13211n = i8;
        this.f13212o = i9;
        this.f13213p = i10;
        this.f13214q = j8;
        this.f13215r = j9;
        this.f13216s = str;
        this.f13217t = str2;
        this.f13218u = i11;
        this.f13219v = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int i9 = this.f13211n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, i9);
        AbstractC4254c.m22328j(parcel, 2, this.f13212o);
        AbstractC4254c.m22328j(parcel, 3, this.f13213p);
        AbstractC4254c.m22331m(parcel, 4, this.f13214q);
        AbstractC4254c.m22331m(parcel, 5, this.f13215r);
        AbstractC4254c.m22334p(parcel, 6, this.f13216s, false);
        AbstractC4254c.m22334p(parcel, 7, this.f13217t, false);
        AbstractC4254c.m22328j(parcel, 8, this.f13218u);
        AbstractC4254c.m22328j(parcel, 9, this.f13219v);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
