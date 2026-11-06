package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p239a4.AbstractC3261n;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractC4252a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C4464a();

    /* JADX INFO: renamed from: n */
    final int f20865n;

    /* JADX INFO: renamed from: o */
    private final String f20866o;

    Scope(int i8, String str) {
        AbstractC3261n.m14638e(str, "scopeUri must not be null or empty");
        this.f20865n = i8;
        this.f20866o = str;
    }

    /* JADX INFO: renamed from: d */
    public String m23431d() {
        return this.f20866o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f20866o.equals(((Scope) obj).f20866o);
        }
        return false;
    }

    public int hashCode() {
        return this.f20866o.hashCode();
    }

    public String toString() {
        return this.f20866o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int i9 = this.f20865n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, i9);
        AbstractC4254c.m22334p(parcel, 2, m23431d(), false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    public Scope(String str) {
        this(1, str);
    }
}
