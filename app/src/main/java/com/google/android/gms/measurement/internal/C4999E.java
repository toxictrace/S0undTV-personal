package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4999E extends AbstractC4252a implements Iterable {
    public static final Parcelable.Creator<C4999E> CREATOR = new C5007F();

    /* JADX INFO: renamed from: n */
    private final Bundle f21819n;

    C4999E(Bundle bundle) {
        this.f21819n = bundle;
    }

    /* JADX INFO: renamed from: d */
    final Object m25213d(String str) {
        return this.f21819n.get(str);
    }

    /* JADX INFO: renamed from: e */
    final Long m25214e(String str) {
        return Long.valueOf(this.f21819n.getLong(str));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C4991D(this);
    }

    /* JADX INFO: renamed from: l */
    final Double m25215l(String str) {
        return Double.valueOf(this.f21819n.getDouble("value"));
    }

    /* JADX INFO: renamed from: m */
    final String m25216m(String str) {
        return this.f21819n.getString(str);
    }

    /* JADX INFO: renamed from: n */
    public final int m25217n() {
        return this.f21819n.size();
    }

    /* JADX INFO: renamed from: o */
    public final Bundle m25218o() {
        return new Bundle(this.f21819n);
    }

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Bundle m25219r() {
        return this.f21819n;
    }

    public final String toString() {
        return this.f21819n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22323e(parcel, 2, m25218o(), false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
