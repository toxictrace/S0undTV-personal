package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import java.util.Objects;
import p349l4.C6574a;
import p358m4.AbstractC6665w;

/* JADX INFO: renamed from: com.google.firebase.analytics.connector.internal.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5585c implements C6574a.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5586d f24182a;

    public C5585c(C5586d c5586d) {
        Objects.requireNonNull(c5586d);
        this.f24182a = c5586d;
    }

    @Override // p358m4.InterfaceC6627A
    /* JADX INFO: renamed from: a */
    public final void mo25163a(String str, String str2, Bundle bundle, long j8) {
        C5586d c5586d = this.f24182a;
        if (c5586d.f24183a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            int i8 = AbstractC5584b.f24181g;
            String strM32176a = AbstractC6665w.m32176a(str2);
            if (strM32176a != null) {
                str2 = strM32176a;
            }
            bundle2.putString("events", str2);
            c5586d.m27791a().mo11558a(2, bundle2);
        }
    }
}
