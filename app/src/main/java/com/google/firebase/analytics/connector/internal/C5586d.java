package com.google.firebase.analytics.connector.internal;

import java.util.HashSet;
import java.util.Set;
import p176T4.InterfaceC2457a;
import p349l4.C6574a;

/* JADX INFO: renamed from: com.google.firebase.analytics.connector.internal.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5586d {

    /* JADX INFO: renamed from: a */
    final Set f24183a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2457a.b f24184b;

    /* JADX INFO: renamed from: c */
    private final C6574a f24185c;

    /* JADX INFO: renamed from: d */
    private final C5585c f24186d;

    public C5586d(C6574a c6574a, InterfaceC2457a.b bVar) {
        this.f24184b = bVar;
        this.f24185c = c6574a;
        C5585c c5585c = new C5585c(this);
        this.f24186d = c5585c;
        c6574a.m32043f(c5585c);
        this.f24183a = new HashSet();
    }

    /* JADX INFO: renamed from: a */
    final /* synthetic */ InterfaceC2457a.b m27791a() {
        return this.f24184b;
    }
}
