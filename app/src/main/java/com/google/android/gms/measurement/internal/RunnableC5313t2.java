package com.google.android.gms.measurement.internal;

import java.util.Map;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC5313t2 implements Runnable {

    /* JADX INFO: renamed from: n */
    private final InterfaceC5305s2 f22712n;

    /* JADX INFO: renamed from: o */
    private final int f22713o;

    /* JADX INFO: renamed from: p */
    private final Throwable f22714p;

    /* JADX INFO: renamed from: q */
    private final byte[] f22715q;

    /* JADX INFO: renamed from: r */
    private final String f22716r;

    /* JADX INFO: renamed from: s */
    private final Map f22717s;

    /* synthetic */ RunnableC5313t2(String str, InterfaceC5305s2 interfaceC5305s2, int i8, Throwable th, byte[] bArr, Map map, byte[] bArr2) {
        AbstractC3261n.m14643j(interfaceC5305s2);
        this.f22712n = interfaceC5305s2;
        this.f22713o = i8;
        this.f22714p = th;
        this.f22715q = bArr;
        this.f22716r = str;
        this.f22717s = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22712n.mo25487a(this.f22716r, this.f22713o, this.f22714p, this.f22715q, this.f22717s);
    }
}
