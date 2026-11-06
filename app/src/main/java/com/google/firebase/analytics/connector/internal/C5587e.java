package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import java.util.Objects;
import p349l4.C6574a;

/* JADX INFO: renamed from: com.google.firebase.analytics.connector.internal.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5587e implements C6574a.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5588f f24187a;

    public C5587e(C5588f c5588f) {
        Objects.requireNonNull(c5588f);
        this.f24187a = c5588f;
    }

    @Override // p358m4.InterfaceC6627A
    /* JADX INFO: renamed from: a */
    public final void mo25163a(String str, String str2, Bundle bundle, long j8) {
        if (str == null || !AbstractC5584b.m27788c(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j8);
        bundle2.putBundle("params", bundle);
        this.f24187a.m27792a().mo11558a(3, bundle2);
    }
}
