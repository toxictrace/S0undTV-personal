package p211X3;

import android.os.Parcel;
import android.os.Parcelable;
import p239a4.AbstractC3259m;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: X3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2837d extends AbstractC4252a {
    public static final Parcelable.Creator<C2837d> CREATOR = new C2853t();

    /* JADX INFO: renamed from: n */
    private final String f11879n;

    /* JADX INFO: renamed from: o */
    private final int f11880o;

    /* JADX INFO: renamed from: p */
    private final long f11881p;

    public C2837d(String str, int i8, long j8) {
        this.f11879n = str;
        this.f11880o = i8;
        this.f11881p = j8;
    }

    /* JADX INFO: renamed from: d */
    public String m13344d() {
        return this.f11879n;
    }

    /* JADX INFO: renamed from: e */
    public long m13345e() {
        long j8 = this.f11881p;
        return j8 == -1 ? this.f11880o : j8;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2837d) {
            C2837d c2837d = (C2837d) obj;
            if (((m13344d() != null && m13344d().equals(c2837d.m13344d())) || (m13344d() == null && c2837d.m13344d() == null)) && m13345e() == c2837d.m13345e()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC3259m.m14631b(m13344d(), Long.valueOf(m13345e()));
    }

    public final String toString() {
        AbstractC3259m.a aVarM14632c = AbstractC3259m.m14632c(this);
        aVarM14632c.m14633a("name", m13344d());
        aVarM14632c.m14633a("version", Long.valueOf(m13345e()));
        return aVarM14632c.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22334p(parcel, 1, m13344d(), false);
        AbstractC4254c.m22328j(parcel, 2, this.f11880o);
        AbstractC4254c.m22331m(parcel, 3, m13345e());
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    public C2837d(String str, long j8) {
        this.f11879n = str;
        this.f11881p = j8;
        this.f11880o = -1;
    }
}
