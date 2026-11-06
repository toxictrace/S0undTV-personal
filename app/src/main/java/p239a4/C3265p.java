package p239a4;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: a4.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3265p extends AbstractC4252a {
    public static final Parcelable.Creator<C3265p> CREATOR = new C3230V();

    /* JADX INFO: renamed from: n */
    private final int f13231n;

    /* JADX INFO: renamed from: o */
    private final boolean f13232o;

    /* JADX INFO: renamed from: p */
    private final boolean f13233p;

    /* JADX INFO: renamed from: q */
    private final int f13234q;

    /* JADX INFO: renamed from: r */
    private final int f13235r;

    public C3265p(int i8, boolean z8, boolean z9, int i9, int i10) {
        this.f13231n = i8;
        this.f13232o = z8;
        this.f13233p = z9;
        this.f13234q = i9;
        this.f13235r = i10;
    }

    /* JADX INFO: renamed from: d */
    public int m14654d() {
        return this.f13234q;
    }

    /* JADX INFO: renamed from: e */
    public int m14655e() {
        return this.f13235r;
    }

    /* JADX INFO: renamed from: l */
    public boolean m14656l() {
        return this.f13232o;
    }

    /* JADX INFO: renamed from: m */
    public boolean m14657m() {
        return this.f13233p;
    }

    /* JADX INFO: renamed from: n */
    public int m14658n() {
        return this.f13231n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, m14658n());
        AbstractC4254c.m22321c(parcel, 2, m14656l());
        AbstractC4254c.m22321c(parcel, 3, m14657m());
        AbstractC4254c.m22328j(parcel, 4, m14654d());
        AbstractC4254c.m22328j(parcel, 5, m14655e());
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
