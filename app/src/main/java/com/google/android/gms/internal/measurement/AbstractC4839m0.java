package com.google.android.gms.internal.measurement;

import android.os.Build;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4839m0 {

    /* JADX INFO: renamed from: a */
    public static final int f21471a;

    static {
        f21471a = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }
}
