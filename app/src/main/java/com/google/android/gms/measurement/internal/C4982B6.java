package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import p239a4.AbstractC3261n;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.B6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4982B6 extends AbstractC4252a {
    public static final Parcelable.Creator<C4982B6> CREATOR = new C4990C6();

    /* JADX INFO: renamed from: A */
    public final boolean f21749A;

    /* JADX INFO: renamed from: B */
    public final boolean f21750B;

    /* JADX INFO: renamed from: C */
    public final Boolean f21751C;

    /* JADX INFO: renamed from: D */
    public final long f21752D;

    /* JADX INFO: renamed from: E */
    public final List f21753E;

    /* JADX INFO: renamed from: F */
    public final String f21754F;

    /* JADX INFO: renamed from: G */
    public final String f21755G;

    /* JADX INFO: renamed from: H */
    public final String f21756H;

    /* JADX INFO: renamed from: I */
    public final boolean f21757I;

    /* JADX INFO: renamed from: J */
    public final long f21758J;

    /* JADX INFO: renamed from: K */
    public final int f21759K;

    /* JADX INFO: renamed from: L */
    public final String f21760L;

    /* JADX INFO: renamed from: M */
    public final int f21761M;

    /* JADX INFO: renamed from: N */
    public final long f21762N;

    /* JADX INFO: renamed from: O */
    public final String f21763O;

    /* JADX INFO: renamed from: P */
    public final String f21764P;

    /* JADX INFO: renamed from: Q */
    public final long f21765Q;

    /* JADX INFO: renamed from: R */
    public final int f21766R;

    /* JADX INFO: renamed from: n */
    public final String f21767n;

    /* JADX INFO: renamed from: o */
    public final String f21768o;

    /* JADX INFO: renamed from: p */
    public final String f21769p;

    /* JADX INFO: renamed from: q */
    public final String f21770q;

    /* JADX INFO: renamed from: r */
    public final long f21771r;

    /* JADX INFO: renamed from: s */
    public final long f21772s;

    /* JADX INFO: renamed from: t */
    public final String f21773t;

    /* JADX INFO: renamed from: u */
    public final boolean f21774u;

    /* JADX INFO: renamed from: v */
    public final boolean f21775v;

    /* JADX INFO: renamed from: w */
    public final long f21776w;

    /* JADX INFO: renamed from: x */
    public final String f21777x;

    /* JADX INFO: renamed from: y */
    public final long f21778y;

    /* JADX INFO: renamed from: z */
    public final int f21779z;

    C4982B6(String str, String str2, String str3, long j8, String str4, long j9, long j10, String str5, boolean z8, boolean z9, String str6, long j11, int i8, boolean z10, boolean z11, Boolean bool, long j12, List list, String str7, String str8, String str9, boolean z12, long j13, int i9, String str10, int i10, long j14, String str11, String str12, long j15, int i11) {
        AbstractC3261n.m14637d(str);
        this.f21767n = str;
        this.f21768o = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f21769p = str3;
        this.f21776w = j8;
        this.f21770q = str4;
        this.f21771r = j9;
        this.f21772s = j10;
        this.f21773t = str5;
        this.f21774u = z8;
        this.f21775v = z9;
        this.f21777x = str6;
        this.f21778y = j11;
        this.f21779z = i8;
        this.f21749A = z10;
        this.f21750B = z11;
        this.f21751C = bool;
        this.f21752D = j12;
        this.f21753E = list;
        this.f21754F = str7;
        this.f21755G = str8;
        this.f21756H = str9;
        this.f21757I = z12;
        this.f21758J = j13;
        this.f21759K = i9;
        this.f21760L = str10;
        this.f21761M = i10;
        this.f21762N = j14;
        this.f21763O = str11;
        this.f21764P = str12;
        this.f21765Q = j15;
        this.f21766R = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        String str = this.f21767n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22334p(parcel, 2, str, false);
        AbstractC4254c.m22334p(parcel, 3, this.f21768o, false);
        AbstractC4254c.m22334p(parcel, 4, this.f21769p, false);
        AbstractC4254c.m22334p(parcel, 5, this.f21770q, false);
        AbstractC4254c.m22331m(parcel, 6, this.f21771r);
        AbstractC4254c.m22331m(parcel, 7, this.f21772s);
        AbstractC4254c.m22334p(parcel, 8, this.f21773t, false);
        AbstractC4254c.m22321c(parcel, 9, this.f21774u);
        AbstractC4254c.m22321c(parcel, 10, this.f21775v);
        AbstractC4254c.m22331m(parcel, 11, this.f21776w);
        AbstractC4254c.m22334p(parcel, 12, this.f21777x, false);
        AbstractC4254c.m22331m(parcel, 14, this.f21778y);
        AbstractC4254c.m22328j(parcel, 15, this.f21779z);
        AbstractC4254c.m22321c(parcel, 16, this.f21749A);
        AbstractC4254c.m22321c(parcel, 18, this.f21750B);
        AbstractC4254c.m22322d(parcel, 21, this.f21751C, false);
        AbstractC4254c.m22331m(parcel, 22, this.f21752D);
        AbstractC4254c.m22335q(parcel, 23, this.f21753E, false);
        AbstractC4254c.m22334p(parcel, 25, this.f21754F, false);
        AbstractC4254c.m22334p(parcel, 26, this.f21755G, false);
        AbstractC4254c.m22334p(parcel, 27, this.f21756H, false);
        AbstractC4254c.m22321c(parcel, 28, this.f21757I);
        AbstractC4254c.m22331m(parcel, 29, this.f21758J);
        AbstractC4254c.m22328j(parcel, 30, this.f21759K);
        AbstractC4254c.m22334p(parcel, 31, this.f21760L, false);
        AbstractC4254c.m22328j(parcel, 32, this.f21761M);
        AbstractC4254c.m22331m(parcel, 34, this.f21762N);
        AbstractC4254c.m22334p(parcel, 35, this.f21763O, false);
        AbstractC4254c.m22334p(parcel, 36, this.f21764P, false);
        AbstractC4254c.m22331m(parcel, 37, this.f21765Q);
        AbstractC4254c.m22328j(parcel, 38, this.f21766R);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    C4982B6(String str, String str2, String str3, String str4, long j8, long j9, String str5, boolean z8, boolean z9, long j10, String str6, long j11, int i8, boolean z10, boolean z11, Boolean bool, long j12, List list, String str7, String str8, String str9, boolean z12, long j13, int i9, String str10, int i10, long j14, String str11, String str12, long j15, int i11) {
        this.f21767n = str;
        this.f21768o = str2;
        this.f21769p = str3;
        this.f21776w = j10;
        this.f21770q = str4;
        this.f21771r = j8;
        this.f21772s = j9;
        this.f21773t = str5;
        this.f21774u = z8;
        this.f21775v = z9;
        this.f21777x = str6;
        this.f21778y = j11;
        this.f21779z = i8;
        this.f21749A = z10;
        this.f21750B = z11;
        this.f21751C = bool;
        this.f21752D = j12;
        this.f21753E = list;
        this.f21754F = str7;
        this.f21755G = str8;
        this.f21756H = str9;
        this.f21757I = z12;
        this.f21758J = j13;
        this.f21759K = i9;
        this.f21760L = str10;
        this.f21761M = i10;
        this.f21762N = j14;
        this.f21763O = str11;
        this.f21764P = str12;
        this.f21765Q = j15;
        this.f21766R = i11;
    }
}
