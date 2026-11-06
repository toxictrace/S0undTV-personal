package com.google.common.util.concurrent;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: com.google.common.util.concurrent.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5574k {
    /* JADX INFO: renamed from: a */
    static void m27769a(Object obj, long j8) {
        LockSupport.parkNanos(obj, Math.min(j8, 2147483647999999999L));
    }
}
