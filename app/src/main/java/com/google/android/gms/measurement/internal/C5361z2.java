package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5361z2 {

    /* JADX INFO: renamed from: a */
    private final String f22911a;

    /* JADX INFO: renamed from: b */
    private final boolean f22912b;

    /* JADX INFO: renamed from: c */
    private boolean f22913c;

    /* JADX INFO: renamed from: d */
    private boolean f22914d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C5002E2 f22915e;

    public C5361z2(C5002E2 c5002e2, String str, boolean z8) {
        Objects.requireNonNull(c5002e2);
        this.f22915e = c5002e2;
        AbstractC3261n.m14637d(str);
        this.f22911a = str;
        this.f22912b = z8;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m26070a() {
        if (!this.f22913c) {
            this.f22913c = true;
            C5002E2 c5002e2 = this.f22915e;
            this.f22914d = c5002e2.m25222p().getBoolean(this.f22911a, this.f22912b);
        }
        return this.f22914d;
    }

    /* JADX INFO: renamed from: b */
    public final void m26071b(boolean z8) {
        SharedPreferences.Editor editorEdit = this.f22915e.m25222p().edit();
        editorEdit.putBoolean(this.f22911a, z8);
        editorEdit.apply();
        this.f22914d = z8;
    }
}
