package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.internal.measurement.HandlerC4893s0;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5342x {

    /* JADX INFO: renamed from: d */
    private static volatile Handler f22845d;

    /* JADX INFO: renamed from: a */
    private final InterfaceC4987C3 f22846a;

    /* JADX INFO: renamed from: b */
    private final Runnable f22847b;

    /* JADX INFO: renamed from: c */
    private volatile long f22848c;

    AbstractC5342x(InterfaceC4987C3 interfaceC4987C3) {
        AbstractC3261n.m14643j(interfaceC4987C3);
        this.f22846a = interfaceC4987C3;
        this.f22847b = new RunnableC5334w(this, interfaceC4987C3);
    }

    /* JADX INFO: renamed from: f */
    private final Handler m25985f() {
        Handler handler;
        if (f22845d != null) {
            return f22845d;
        }
        synchronized (AbstractC5342x.class) {
            try {
                if (f22845d == null) {
                    f22845d = new HandlerC4893s0(this.f22846a.mo25157e().getMainLooper());
                }
                handler = f22845d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo25264a();

    /* JADX INFO: renamed from: b */
    public final void m25986b(long j8) {
        m25988d();
        if (j8 >= 0) {
            InterfaceC4987C3 interfaceC4987C3 = this.f22846a;
            this.f22848c = interfaceC4987C3.mo25158f().mo23442a();
            if (m25985f().postDelayed(this.f22847b, j8)) {
                return;
            }
            interfaceC4987C3.mo25154a().m25587o().m25571b("Failed to schedule delayed post. time", Long.valueOf(j8));
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m25987c() {
        return this.f22848c != 0;
    }

    /* JADX INFO: renamed from: d */
    final void m25988d() {
        this.f22848c = 0L;
        m25985f().removeCallbacks(this.f22847b);
    }

    /* JADX INFO: renamed from: e */
    final /* synthetic */ void m25989e(long j8) {
        this.f22848c = 0L;
    }
}
