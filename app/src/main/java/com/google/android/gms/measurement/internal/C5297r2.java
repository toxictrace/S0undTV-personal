package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.r2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5297r2 {

    /* JADX INFO: renamed from: a */
    public final String f22678a;

    /* JADX INFO: renamed from: b */
    public final String f22679b;

    /* JADX INFO: renamed from: c */
    public final long f22680c;

    /* JADX INFO: renamed from: d */
    public final Bundle f22681d;

    public C5297r2(String str, String str2, Bundle bundle, long j8) {
        this.f22678a = str;
        this.f22679b = str2;
        this.f22681d = bundle;
        this.f22680c = j8;
    }

    /* JADX INFO: renamed from: a */
    public static C5297r2 m25695a(C5015G c5015g) {
        return new C5297r2(c5015g.f21872n, c5015g.f21874p, c5015g.f21873o.m25218o(), c5015g.f21875q);
    }

    /* JADX INFO: renamed from: b */
    public final C5015G m25696b() {
        return new C5015G(this.f22678a, new C4999E(new Bundle(this.f22681d)), this.f22679b, this.f22680c);
    }

    public final String toString() {
        String str = this.f22679b;
        String string = this.f22681d.toString();
        int length = String.valueOf(str).length();
        String str2 = this.f22678a;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(string);
        return sb.toString();
    }
}
