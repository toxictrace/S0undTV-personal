package com.google.android.gms.internal.measurement;

import android.support.v4.media.session.AbstractC3307b;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.P4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4644P4 {

    /* JADX INFO: renamed from: b */
    private static volatile C4644P4 f21128b;

    /* JADX INFO: renamed from: c */
    static final C4644P4 f21129c = new C4644P4(true);

    /* JADX INFO: renamed from: a */
    private final Map f21130a = Collections.EMPTY_MAP;

    C4644P4(boolean z8) {
    }

    /* JADX INFO: renamed from: a */
    public static C4644P4 m23927a() {
        C4644P4 c4644p4 = f21128b;
        if (c4644p4 != null) {
            return c4644p4;
        }
        synchronized (C4644P4.class) {
            try {
                C4644P4 c4644p5 = f21128b;
                if (c4644p5 != null) {
                    return c4644p5;
                }
                int i8 = C4591J5.f20999d;
                C4644P4 c4644p4M24050a = AbstractC4703W4.m24050a(C4644P4.class);
                f21128b = c4644p4M24050a;
                return c4644p4M24050a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC4736a5 m23928b(InterfaceC4519B5 interfaceC4519B5, int i8) {
        AbstractC3307b.m14783a(this.f21130a.get(new C4635O4(interfaceC4519B5, i8)));
        return null;
    }
}
