package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p211X3.C2835b;
import p220Y3.AbstractC2956c;
import p239a4.AbstractC3259m;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractC4252a implements ReflectedParcelable {

    /* JADX INFO: renamed from: n */
    private final int f20875n;

    /* JADX INFO: renamed from: o */
    private final String f20876o;

    /* JADX INFO: renamed from: p */
    private final PendingIntent f20877p;

    /* JADX INFO: renamed from: q */
    private final C2835b f20878q;

    /* JADX INFO: renamed from: r */
    public static final Status f20867r = new Status(-1);

    /* JADX INFO: renamed from: s */
    public static final Status f20868s = new Status(0);

    /* JADX INFO: renamed from: t */
    public static final Status f20869t = new Status(14);

    /* JADX INFO: renamed from: u */
    public static final Status f20870u = new Status(8);

    /* JADX INFO: renamed from: v */
    public static final Status f20871v = new Status(15);

    /* JADX INFO: renamed from: w */
    public static final Status f20872w = new Status(16);

    /* JADX INFO: renamed from: y */
    public static final Status f20874y = new Status(17);

    /* JADX INFO: renamed from: x */
    public static final Status f20873x = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new C4465b();

    Status(int i8, String str, PendingIntent pendingIntent, C2835b c2835b) {
        this.f20875n = i8;
        this.f20876o = str;
        this.f20877p = pendingIntent;
        this.f20878q = c2835b;
    }

    /* JADX INFO: renamed from: d */
    public C2835b m23432d() {
        return this.f20878q;
    }

    /* JADX INFO: renamed from: e */
    public int m23433e() {
        return this.f20875n;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f20875n == status.f20875n && AbstractC3259m.m14630a(this.f20876o, status.f20876o) && AbstractC3259m.m14630a(this.f20877p, status.f20877p) && AbstractC3259m.m14630a(this.f20878q, status.f20878q);
    }

    public int hashCode() {
        return AbstractC3259m.m14631b(Integer.valueOf(this.f20875n), this.f20876o, this.f20877p, this.f20878q);
    }

    /* JADX INFO: renamed from: l */
    public String m23434l() {
        return this.f20876o;
    }

    /* JADX INFO: renamed from: m */
    public boolean m23435m() {
        return this.f20877p != null;
    }

    /* JADX INFO: renamed from: n */
    public final String m23436n() {
        String str = this.f20876o;
        return str != null ? str : AbstractC2956c.m13719a(this.f20875n);
    }

    public String toString() {
        AbstractC3259m.a aVarM14632c = AbstractC3259m.m14632c(this);
        aVarM14632c.m14633a("statusCode", m23436n());
        aVarM14632c.m14633a("resolution", this.f20877p);
        return aVarM14632c.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, m23433e());
        AbstractC4254c.m22334p(parcel, 2, m23434l(), false);
        AbstractC4254c.m22333o(parcel, 3, this.f20877p, i8, false);
        AbstractC4254c.m22333o(parcel, 4, m23432d(), i8, false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    public Status(int i8) {
        this(i8, (String) null);
    }

    public Status(C2835b c2835b, String str) {
        this(c2835b, str, 17);
    }

    public Status(int i8, String str) {
        this(i8, str, (PendingIntent) null);
    }

    public Status(C2835b c2835b, String str, int i8) {
        this(i8, str, c2835b.m13340l(), c2835b);
    }

    public Status(int i8, String str, PendingIntent pendingIntent) {
        this(i8, str, pendingIntent, null);
    }
}
