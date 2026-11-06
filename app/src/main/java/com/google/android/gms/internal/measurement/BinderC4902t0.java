package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC4902t0 extends AbstractBinderC4947y0 {

    /* JADX INFO: renamed from: d */
    private final AtomicReference f21572d = new AtomicReference();

    /* JADX INFO: renamed from: e */
    private boolean f21573e;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0003, code lost:
    
        r3 = r3.get("r");
     */
    /* JADX INFO: renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m24847d0(android.os.Bundle r3, java.lang.Class r4) {
        /*
            r0 = 0
            if (r3 == 0) goto L32
            java.lang.String r1 = "r"
            java.lang.Object r3 = r3.get(r1)
            if (r3 == 0) goto L32
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> L10
            return r3
        L10:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r4
            r4 = 1
            r1[r4] = r3
            java.lang.String r3 = "Unexpected object type. Expected, Received: %s, %s"
            java.lang.String r3 = java.lang.String.format(r3, r1)
            java.lang.String r4 = "AM"
            android.util.Log.w(r4, r3, r0)
            throw r0
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.BinderC4902t0.m24847d0(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4956z0
    /* JADX INFO: renamed from: M */
    public final void mo24848M(Bundle bundle) {
        AtomicReference atomicReference = this.f21572d;
        synchronized (atomicReference) {
            try {
                try {
                    atomicReference.set(bundle);
                    this.f21573e = true;
                    this.f21572d.notify();
                } catch (Throwable th) {
                    this.f21572d.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final Bundle m24849c0(long j8) {
        Bundle bundle;
        AtomicReference atomicReference = this.f21572d;
        synchronized (atomicReference) {
            if (!this.f21573e) {
                try {
                    atomicReference.wait(j8);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f21572d.get();
        }
        return bundle;
    }

    /* JADX INFO: renamed from: h */
    public final String m24850h(long j8) {
        return (String) m24847d0(m24849c0(j8), String.class);
    }

    /* JADX INFO: renamed from: i */
    public final Long m24851i(long j8) {
        return (Long) m24847d0(m24849c0(j8), Long.class);
    }
}
