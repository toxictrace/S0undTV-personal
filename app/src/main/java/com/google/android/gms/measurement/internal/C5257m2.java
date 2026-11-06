package com.google.android.gms.measurement.internal;

import android.content.Context;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import p239a4.AbstractC3270s;
import p239a4.C3257l;
import p239a4.C3269r;
import p239a4.C3272u;
import p239a4.InterfaceC3271t;
import p386p4.InterfaceC6890g;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.m2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5257m2 {

    /* JADX INFO: renamed from: d */
    private static C5257m2 f22533d;

    /* JADX INFO: renamed from: a */
    private final C5140X2 f22534a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3271t f22535b;

    /* JADX INFO: renamed from: c */
    private final AtomicLong f22536c = new AtomicLong(-1);

    private C5257m2(Context context, C5140X2 c5140x2) {
        this.f22535b = AbstractC3270s.m14665b(context, C3272u.m14667a().m14670b("measurement:api").m14669a());
        this.f22534a = c5140x2;
    }

    /* JADX INFO: renamed from: a */
    static C5257m2 m25559a(C5140X2 c5140x2) {
        if (f22533d == null) {
            f22533d = new C5257m2(c5140x2.mo25157e(), c5140x2);
        }
        return f22533d;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m25560b(int i8, int i9, long j8, long j9, int i10) {
        final long jMo23444c = this.f22534a.mo25158f().mo23444c();
        AtomicLong atomicLong = this.f22536c;
        if (atomicLong.get() != -1 && jMo23444c - atomicLong.get() <= 1800000) {
            return;
        }
        this.f22535b.mo14666a(new C3269r(0, Arrays.asList(new C3257l(36301, i9, 0, j8, j9, null, null, 0, i10)))).mo32762e(new InterfaceC6890g() { // from class: com.google.android.gms.measurement.internal.l2
            @Override // p386p4.InterfaceC6890g
            /* JADX INFO: renamed from: d */
            public final /* synthetic */ void mo13408d(Exception exc) {
                this.f22519a.m25561c(jMo23444c, exc);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    final /* synthetic */ void m25561c(long j8, Exception exc) {
        this.f22536c.set(j8);
    }
}
