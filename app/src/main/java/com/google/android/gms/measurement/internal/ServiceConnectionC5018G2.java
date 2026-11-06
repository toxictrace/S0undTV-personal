package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.AbstractBinderC4682U;
import com.google.android.gms.internal.measurement.InterfaceC4690V;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.G2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC5018G2 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private final String f21878a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5026H2 f21879b;

    ServiceConnectionC5018G2(C5026H2 c5026h2, String str) {
        Objects.requireNonNull(c5026h2);
        this.f21879b = c5026h2;
        this.f21878a = str;
    }

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String m25255a() {
        return this.f21878a;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f21879b.f21896a.mo25154a().m25590r().m25570a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            InterfaceC4690V interfaceC4690VM24009h = AbstractBinderC4682U.m24009h(iBinder);
            if (interfaceC4690VM24009h == null) {
                this.f21879b.f21896a.mo25154a().m25590r().m25570a("Install Referrer Service implementation was not found");
                return;
            }
            C5140X2 c5140x2 = this.f21879b.f21896a;
            c5140x2.mo25154a().m25595w().m25570a("Install Referrer Service connected");
            c5140x2.mo25155b().m25375t(new RunnableC5010F2(this, interfaceC4690VM24009h, this));
        } catch (RuntimeException e9) {
            this.f21879b.f21896a.mo25154a().m25590r().m25571b("Exception occurred while calling Install Referrer API", e9);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f21879b.f21896a.mo25154a().m25595w().m25570a("Install Referrer Service disconnected");
    }
}
