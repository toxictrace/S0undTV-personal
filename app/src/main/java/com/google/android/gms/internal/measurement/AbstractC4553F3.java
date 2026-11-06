package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.F3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4553F3 {

    /* JADX INFO: renamed from: a */
    private static InterfaceC4544E3 f20951a;

    /* JADX INFO: renamed from: a */
    public static synchronized void m23648a(InterfaceC4544E3 interfaceC4544E3) {
        if (f20951a != null) {
            throw new IllegalStateException("init() already called");
        }
        f20951a = interfaceC4544E3;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized InterfaceC4544E3 m23649b() {
        try {
            if (f20951a == null) {
                m23648a(new C4580I3());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f20951a;
    }
}
