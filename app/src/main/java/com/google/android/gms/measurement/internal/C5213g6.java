package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5213g6 implements InterfaceC5305s2 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f22440a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5317t6 f22441b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C5293q6 f22442c;

    C5213g6(C5293q6 c5293q6, String str, C5317t6 c5317t6) {
        this.f22440a = str;
        this.f22441b = c5317t6;
        Objects.requireNonNull(c5293q6);
        this.f22442c = c5293q6;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC5305s2
    /* JADX INFO: renamed from: a */
    public final void mo25487a(String str, int i8, Throwable th, byte[] bArr, Map map) {
        this.f22442c.m25686v(this.f22440a, i8, th, bArr, this.f22441b);
    }
}
