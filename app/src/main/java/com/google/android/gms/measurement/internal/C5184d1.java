package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import p358m4.EnumC6663u;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5184d1 {

    /* JADX INFO: renamed from: a */
    private final EnumC6663u f22248a;

    C5184d1(EnumC6663u enumC6663u) {
        this.f22248a = enumC6663u;
    }

    /* JADX INFO: renamed from: c */
    static C5184d1 m25448c(String str) {
        return new C5184d1((TextUtils.isEmpty(str) || str.length() > 1) ? EnumC6663u.UNINITIALIZED : C5003E3.m25240j(str.charAt(0)));
    }

    /* JADX INFO: renamed from: a */
    final EnumC6663u m25449a() {
        return this.f22248a;
    }

    /* JADX INFO: renamed from: b */
    final String m25450b() {
        return String.valueOf(C5003E3.m25241m(this.f22248a));
    }
}
