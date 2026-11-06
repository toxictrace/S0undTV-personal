package com.google.android.gms.common.util;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.common.util.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4473h implements InterfaceC4470e {

    /* JADX INFO: renamed from: a */
    private static final C4473h f20880a = new C4473h();

    private C4473h() {
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC4470e m23448d() {
        return f20880a;
    }

    @Override // com.google.android.gms.common.util.InterfaceC4470e
    /* JADX INFO: renamed from: a */
    public final long mo23442a() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.InterfaceC4470e
    /* JADX INFO: renamed from: b */
    public final long mo23443b() {
        return System.nanoTime();
    }

    @Override // com.google.android.gms.common.util.InterfaceC4470e
    /* JADX INFO: renamed from: c */
    public final long mo23444c() {
        return SystemClock.elapsedRealtime();
    }
}
