package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5273o2 {

    /* JADX INFO: renamed from: a */
    private final int f22580a;

    /* JADX INFO: renamed from: b */
    private final boolean f22581b;

    /* JADX INFO: renamed from: c */
    private final boolean f22582c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C5289q2 f22583d;

    C5273o2(C5289q2 c5289q2, int i8, boolean z8, boolean z9) {
        Objects.requireNonNull(c5289q2);
        this.f22583d = c5289q2;
        this.f22580a = i8;
        this.f22581b = z8;
        this.f22582c = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m25570a(String str) {
        this.f22583d.m25596y(this.f22580a, this.f22581b, this.f22582c, str, null, null, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m25571b(String str, Object obj) {
        this.f22583d.m25596y(this.f22580a, this.f22581b, this.f22582c, str, obj, null, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m25572c(String str, Object obj, Object obj2) {
        this.f22583d.m25596y(this.f22580a, this.f22581b, this.f22582c, str, obj, obj2, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m25573d(String str, Object obj, Object obj2, Object obj3) {
        this.f22583d.m25596y(this.f22580a, this.f22581b, this.f22582c, str, obj, obj2, obj3);
    }
}
