package p239a4;

import android.os.Parcel;
import android.os.Parcelable;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: a4.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3243e extends AbstractC4252a {
    public static final Parcelable.Creator<C3243e> CREATOR = new C3244e0();

    /* JADX INFO: renamed from: n */
    private final C3265p f13158n;

    /* JADX INFO: renamed from: o */
    private final boolean f13159o;

    /* JADX INFO: renamed from: p */
    private final boolean f13160p;

    /* JADX INFO: renamed from: q */
    private final int[] f13161q;

    /* JADX INFO: renamed from: r */
    private final int f13162r;

    /* JADX INFO: renamed from: s */
    private final int[] f13163s;

    public C3243e(C3265p c3265p, boolean z8, boolean z9, int[] iArr, int i8, int[] iArr2) {
        this.f13158n = c3265p;
        this.f13159o = z8;
        this.f13160p = z9;
        this.f13161q = iArr;
        this.f13162r = i8;
        this.f13163s = iArr2;
    }

    /* JADX INFO: renamed from: d */
    public int m14595d() {
        return this.f13162r;
    }

    /* JADX INFO: renamed from: e */
    public int[] m14596e() {
        return this.f13161q;
    }

    /* JADX INFO: renamed from: l */
    public int[] m14597l() {
        return this.f13163s;
    }

    /* JADX INFO: renamed from: m */
    public boolean m14598m() {
        return this.f13159o;
    }

    /* JADX INFO: renamed from: n */
    public boolean m14599n() {
        return this.f13160p;
    }

    /* JADX INFO: renamed from: o */
    public final C3265p m14600o() {
        return this.f13158n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22333o(parcel, 1, this.f13158n, i8, false);
        AbstractC4254c.m22321c(parcel, 2, m14598m());
        AbstractC4254c.m22321c(parcel, 3, m14599n());
        AbstractC4254c.m22329k(parcel, 4, m14596e(), false);
        AbstractC4254c.m22328j(parcel, 5, m14595d());
        AbstractC4254c.m22329k(parcel, 6, m14597l(), false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
