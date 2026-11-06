package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.c2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5177c2 {

    /* JADX INFO: renamed from: g */
    private static final Object f22227g = new Object();

    /* JADX INFO: renamed from: a */
    private final String f22228a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5068N f22229b;

    /* JADX INFO: renamed from: c */
    private final Object f22230c;

    /* JADX INFO: renamed from: d */
    private final Object f22231d = new Object();

    /* JADX INFO: renamed from: e */
    private volatile Object f22232e = null;

    /* JADX INFO: renamed from: f */
    private volatile Object f22233f = null;

    /* synthetic */ C5177c2(String str, Object obj, Object obj2, InterfaceC5068N interfaceC5068N, byte[] bArr) {
        this.f22228a = str;
        this.f22230c = obj;
        this.f22229b = interfaceC5068N;
    }

    /* JADX INFO: renamed from: a */
    public final String m25441a() {
        return this.f22228a;
    }

    /* JADX INFO: renamed from: b */
    public final Object m25442b(Object obj) {
        synchronized (this.f22231d) {
        }
        if (obj != null) {
            return obj;
        }
        if (AbstractC5132W1.f22113a == null) {
            return this.f22230c;
        }
        synchronized (f22227g) {
            try {
                if (C5198f.m25482a()) {
                    return this.f22233f == null ? this.f22230c : this.f22233f;
                }
                try {
                    for (C5177c2 c5177c2 : AbstractC5185d2.f22301a) {
                        if (C5198f.m25482a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objMo25151a = null;
                        try {
                            InterfaceC5068N interfaceC5068N = c5177c2.f22229b;
                            if (interfaceC5068N != null) {
                                objMo25151a = interfaceC5068N.mo25151a();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f22227g) {
                            c5177c2.f22233f = objMo25151a;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC5068N interfaceC5068N2 = this.f22229b;
                if (interfaceC5068N2 != null) {
                    try {
                        return interfaceC5068N2.mo25151a();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f22230c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
