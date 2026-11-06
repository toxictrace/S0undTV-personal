package com.google.android.gms.measurement.internal;

import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4983C {

    /* JADX INFO: renamed from: a */
    final String f21780a;

    /* JADX INFO: renamed from: b */
    final String f21781b;

    /* JADX INFO: renamed from: c */
    final long f21782c;

    /* JADX INFO: renamed from: d */
    final long f21783d;

    /* JADX INFO: renamed from: e */
    final long f21784e;

    /* JADX INFO: renamed from: f */
    final long f21785f;

    /* JADX INFO: renamed from: g */
    final long f21786g;

    /* JADX INFO: renamed from: h */
    final Long f21787h;

    /* JADX INFO: renamed from: i */
    final Long f21788i;

    /* JADX INFO: renamed from: j */
    final Long f21789j;

    /* JADX INFO: renamed from: k */
    final Boolean f21790k;

    C4983C(String str, String str2, long j8, long j9, long j10, long j11, long j12, Long l8, Long l9, Long l10, Boolean bool) {
        AbstractC3261n.m14637d(str);
        AbstractC3261n.m14637d(str2);
        AbstractC3261n.m14634a(j8 >= 0);
        AbstractC3261n.m14634a(j9 >= 0);
        AbstractC3261n.m14634a(j10 >= 0);
        AbstractC3261n.m14634a(j12 >= 0);
        this.f21780a = str;
        this.f21781b = str2;
        this.f21782c = j8;
        this.f21783d = j9;
        this.f21784e = j10;
        this.f21785f = j11;
        this.f21786g = j12;
        this.f21787h = l8;
        this.f21788i = l9;
        this.f21789j = l10;
        this.f21790k = bool;
    }

    /* JADX INFO: renamed from: a */
    final C4983C m25174a(long j8) {
        return new C4983C(this.f21780a, this.f21781b, this.f21782c, this.f21783d, this.f21784e, j8, this.f21786g, this.f21787h, this.f21788i, this.f21789j, this.f21790k);
    }

    /* JADX INFO: renamed from: b */
    final C4983C m25175b(long j8, long j9) {
        return new C4983C(this.f21780a, this.f21781b, this.f21782c, this.f21783d, this.f21784e, this.f21785f, j8, Long.valueOf(j9), this.f21788i, this.f21789j, this.f21790k);
    }

    /* JADX INFO: renamed from: c */
    final C4983C m25176c(Long l8, Long l9, Boolean bool) {
        return new C4983C(this.f21780a, this.f21781b, this.f21782c, this.f21783d, this.f21784e, this.f21785f, this.f21786g, this.f21787h, l8, l9, bool);
    }
}
