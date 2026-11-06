package com.google.android.gms.internal.measurement;

import android.net.Uri;
import p086J4.InterfaceC1306f;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4789g4 {

    /* JADX INFO: renamed from: a */
    final Uri f21354a;

    /* JADX INFO: renamed from: b */
    final String f21355b;

    /* JADX INFO: renamed from: c */
    final String f21356c;

    /* JADX INFO: renamed from: d */
    final boolean f21357d;

    /* JADX INFO: renamed from: e */
    final boolean f21358e;

    private C4789g4(String str, Uri uri, String str2, String str3, boolean z8, boolean z9, boolean z10, boolean z11, InterfaceC1306f interfaceC1306f) {
        this.f21354a = uri;
        this.f21355b = "";
        this.f21356c = "";
        this.f21357d = z8;
        this.f21358e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final C4789g4 m24601a() {
        String str = this.f21355b;
        if (str.isEmpty()) {
            return new C4789g4(null, this.f21354a, str, this.f21356c, true, false, this.f21358e, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    /* JADX INFO: renamed from: b */
    public final C4789g4 m24602b() {
        return new C4789g4(null, this.f21354a, this.f21355b, this.f21356c, this.f21357d, false, true, false, null);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC4843m4 m24603c(String str, long j8) {
        Long lValueOf = Long.valueOf(j8);
        int i8 = AbstractC4843m4.f21478j;
        return new C4753c4(this, str, lValueOf, true);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC4843m4 m24604d(String str, boolean z8) {
        Boolean boolValueOf = Boolean.valueOf(z8);
        int i8 = AbstractC4843m4.f21478j;
        return new C4762d4(this, str, boolValueOf, true);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC4843m4 m24605e(String str, double d9) {
        Double dValueOf = Double.valueOf(-3.0d);
        int i8 = AbstractC4843m4.f21478j;
        return new C4771e4(this, "measurement.test.double_flag", dValueOf, true);
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC4843m4 m24606f(String str, String str2) {
        int i8 = AbstractC4843m4.f21478j;
        return new C4780f4(this, str, str2, true);
    }

    public C4789g4(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }
}
