package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4764d6 {

    /* JADX INFO: renamed from: a */
    final Unsafe f21319a;

    AbstractC4764d6(Unsafe unsafe) {
        this.f21319a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo24413a(Object obj, long j8, byte b9);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo24414b(Object obj, long j8);

    /* JADX INFO: renamed from: c */
    public abstract void mo24415c(Object obj, long j8, boolean z8);

    /* JADX INFO: renamed from: d */
    public abstract float mo24416d(Object obj, long j8);

    /* JADX INFO: renamed from: e */
    public abstract void mo24417e(Object obj, long j8, float f9);

    /* JADX INFO: renamed from: f */
    public abstract double mo24418f(Object obj, long j8);

    /* JADX INFO: renamed from: g */
    public abstract void mo24419g(Object obj, long j8, double d9);
}
