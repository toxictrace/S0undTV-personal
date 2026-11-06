package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.G3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4562G3 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C4580I3 f20961a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4562G3(C4580I3 c4580i3, Handler handler) {
        super(null);
        Objects.requireNonNull(c4580i3);
        this.f20961a = c4580i3;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z8) {
        this.f20961a.m23689b().set(true);
    }
}
