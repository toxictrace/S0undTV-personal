package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import java.util.Objects;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.C2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4986C2 {

    /* JADX INFO: renamed from: a */
    final String f21795a;

    /* JADX INFO: renamed from: b */
    private final String f21796b;

    /* JADX INFO: renamed from: c */
    private final String f21797c;

    /* JADX INFO: renamed from: d */
    private final long f21798d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C5002E2 f21799e;

    /* synthetic */ C4986C2(C5002E2 c5002e2, String str, long j8, byte[] bArr) {
        Objects.requireNonNull(c5002e2);
        this.f21799e = c5002e2;
        AbstractC3261n.m14637d("health_monitor");
        AbstractC3261n.m14634a(j8 > 0);
        this.f21795a = "health_monitor:start";
        this.f21796b = "health_monitor:count";
        this.f21797c = "health_monitor:value";
        this.f21798d = j8;
    }

    /* JADX INFO: renamed from: c */
    private final void m25186c() {
        C5002E2 c5002e2 = this.f21799e;
        c5002e2.mo25160h();
        long jMo23442a = c5002e2.f21719a.mo25158f().mo23442a();
        SharedPreferences.Editor editorEdit = c5002e2.m25222p().edit();
        editorEdit.remove(this.f21796b);
        editorEdit.remove(this.f21797c);
        editorEdit.putLong(this.f21795a, jMo23442a);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: d */
    private final long m25187d() {
        return this.f21799e.m25222p().getLong(this.f21795a, 0L);
    }

    /* JADX INFO: renamed from: a */
    public final void m25188a(String str, long j8) {
        C5002E2 c5002e2 = this.f21799e;
        c5002e2.mo25160h();
        if (m25187d() == 0) {
            m25186c();
        }
        if (str == null) {
            str = "";
        }
        SharedPreferences sharedPreferencesM25222p = c5002e2.m25222p();
        String str2 = this.f21796b;
        long j9 = sharedPreferencesM25222p.getLong(str2, 0L);
        if (j9 <= 0) {
            SharedPreferences.Editor editorEdit = c5002e2.m25222p().edit();
            editorEdit.putString(this.f21797c, str);
            editorEdit.putLong(str2, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = c5002e2.f21719a.m25397C().m26140q0().nextLong() & Long.MAX_VALUE;
        long j10 = j9 + 1;
        long j11 = Long.MAX_VALUE / j10;
        SharedPreferences.Editor editorEdit2 = c5002e2.m25222p().edit();
        if (jNextLong < j11) {
            editorEdit2.putString(this.f21797c, str);
        }
        editorEdit2.putLong(str2, j10);
        editorEdit2.apply();
    }

    /* JADX INFO: renamed from: b */
    public final Pair m25189b() {
        long jAbs;
        C5002E2 c5002e2 = this.f21799e;
        c5002e2.mo25160h();
        c5002e2.mo25160h();
        long jM25187d = m25187d();
        if (jM25187d == 0) {
            m25186c();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jM25187d - c5002e2.f21719a.mo25158f().mo23442a());
        }
        long j8 = this.f21798d;
        if (jAbs < j8) {
            return null;
        }
        if (jAbs > j8 + j8) {
            m25186c();
            return null;
        }
        String string = c5002e2.m25222p().getString(this.f21797c, null);
        long j9 = c5002e2.m25222p().getLong(this.f21796b, 0L);
        m25186c();
        return (string == null || j9 <= 0) ? C5002E2.f21821A : new Pair(string, Long.valueOf(j9));
    }
}
