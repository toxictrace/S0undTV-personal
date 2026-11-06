package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import p149Q4.C2178f;
import p441v5.InterfaceC7497e;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5634p {

    /* JADX INFO: renamed from: a */
    private final Set f24409a;

    /* JADX INFO: renamed from: b */
    private final C5637s f24410b;

    /* JADX INFO: renamed from: c */
    private final C5631m f24411c;

    /* JADX INFO: renamed from: d */
    private final C2178f f24412d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC7497e f24413e;

    /* JADX INFO: renamed from: f */
    private final C5624f f24414f;

    /* JADX INFO: renamed from: g */
    private final Context f24415g;

    /* JADX INFO: renamed from: h */
    private final String f24416h;

    /* JADX INFO: renamed from: i */
    private final C5638t f24417i;

    /* JADX INFO: renamed from: j */
    private final ScheduledExecutorService f24418j;

    public C5634p(C2178f c2178f, InterfaceC7497e interfaceC7497e, C5631m c5631m, C5624f c5624f, Context context, String str, C5638t c5638t, ScheduledExecutorService scheduledExecutorService) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f24409a = linkedHashSet;
        this.f24410b = new C5637s(c2178f, interfaceC7497e, c5631m, c5624f, context, str, linkedHashSet, c5638t, scheduledExecutorService);
        this.f24412d = c2178f;
        this.f24411c = c5631m;
        this.f24413e = interfaceC7497e;
        this.f24414f = c5624f;
        this.f24415g = context;
        this.f24416h = str;
        this.f24417i = c5638t;
        this.f24418j = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m28024a() {
        if (!this.f24409a.isEmpty()) {
            this.f24410b.m28050C();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m28025b(boolean z8) {
        this.f24410b.m28055z(z8);
        if (!z8) {
            m28024a();
        }
    }
}
