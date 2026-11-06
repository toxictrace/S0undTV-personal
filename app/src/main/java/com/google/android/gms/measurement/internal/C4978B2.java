package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.B2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4978B2 {

    /* JADX INFO: renamed from: a */
    private final String f21741a;

    /* JADX INFO: renamed from: b */
    private final long f21742b;

    /* JADX INFO: renamed from: c */
    private boolean f21743c;

    /* JADX INFO: renamed from: d */
    private long f21744d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C5002E2 f21745e;

    public C4978B2(C5002E2 c5002e2, String str, long j8) {
        Objects.requireNonNull(c5002e2);
        this.f21745e = c5002e2;
        AbstractC3261n.m14637d(str);
        this.f21741a = str;
        this.f21742b = j8;
    }

    /* JADX INFO: renamed from: a */
    public final long m25167a() {
        if (!this.f21743c) {
            this.f21743c = true;
            C5002E2 c5002e2 = this.f21745e;
            this.f21744d = c5002e2.m25222p().getLong(this.f21741a, this.f21742b);
        }
        return this.f21744d;
    }

    /* JADX INFO: renamed from: b */
    public final void m25168b(long j8) {
        SharedPreferences.Editor editorEdit = this.f21745e.m25222p().edit();
        editorEdit.putLong(this.f21741a, j8);
        editorEdit.apply();
        this.f21744d = j8;
    }
}
