package p239a4;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p211X3.C2835b;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: a4.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3218I extends AbstractC4252a {
    public static final Parcelable.Creator<C3218I> CREATOR = new C3219J();

    /* JADX INFO: renamed from: n */
    final int f13082n;

    /* JADX INFO: renamed from: o */
    final IBinder f13083o;

    /* JADX INFO: renamed from: p */
    private final C2835b f13084p;

    /* JADX INFO: renamed from: q */
    private final boolean f13085q;

    /* JADX INFO: renamed from: r */
    private final boolean f13086r;

    C3218I(int i8, IBinder iBinder, C2835b c2835b, boolean z8, boolean z9) {
        this.f13082n = i8;
        this.f13083o = iBinder;
        this.f13084p = c2835b;
        this.f13085q = z8;
        this.f13086r = z9;
    }

    /* JADX INFO: renamed from: d */
    public final C2835b m14500d() {
        return this.f13084p;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC3251i m14501e() {
        IBinder iBinder = this.f13083o;
        if (iBinder == null) {
            return null;
        }
        return InterfaceC3251i.a.m14624h(iBinder);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3218I)) {
            return false;
        }
        C3218I c3218i = (C3218I) obj;
        return this.f13084p.equals(c3218i.f13084p) && AbstractC3259m.m14630a(m14501e(), c3218i.m14501e());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, this.f13082n);
        AbstractC4254c.m22327i(parcel, 2, this.f13083o, false);
        AbstractC4254c.m22333o(parcel, 3, this.f13084p, i8, false);
        AbstractC4254c.m22321c(parcel, 4, this.f13085q);
        AbstractC4254c.m22321c(parcel, 5, this.f13086r);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
