package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.D2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4994D2 {

    /* JADX INFO: renamed from: a */
    private final String f21808a;

    /* JADX INFO: renamed from: b */
    private boolean f21809b;

    /* JADX INFO: renamed from: c */
    private String f21810c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C5002E2 f21811d;

    public C4994D2(C5002E2 c5002e2, String str, String str2) {
        Objects.requireNonNull(c5002e2);
        this.f21811d = c5002e2;
        AbstractC3261n.m14637d(str);
        this.f21808a = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m25193a() {
        if (!this.f21809b) {
            this.f21809b = true;
            C5002E2 c5002e2 = this.f21811d;
            this.f21810c = c5002e2.m25222p().getString(this.f21808a, null);
        }
        return this.f21810c;
    }

    /* JADX INFO: renamed from: b */
    public final void m25194b(String str) {
        SharedPreferences.Editor editorEdit = this.f21811d.m25222p().edit();
        editorEdit.putString(this.f21808a, str);
        editorEdit.apply();
        this.f21810c = str;
    }
}
