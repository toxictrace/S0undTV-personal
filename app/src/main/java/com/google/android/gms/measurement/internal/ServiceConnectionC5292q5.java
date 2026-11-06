package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import java.util.Objects;
import p211X3.C2835b;
import p239a4.AbstractC3239c;
import p239a4.AbstractC3261n;
import p272d4.C5868b;
import p358m4.InterfaceC6646d;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC5292q5 implements ServiceConnection, AbstractC3239c.a, AbstractC3239c.b {

    /* JADX INFO: renamed from: a */
    private volatile boolean f22632a;

    /* JADX INFO: renamed from: b */
    private volatile C5241k2 f22633b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C5340w5 f22634c;

    protected ServiceConnectionC5292q5(C5340w5 c5340w5) {
        Objects.requireNonNull(c5340w5);
        this.f22634c = c5340w5;
    }

    @Override // p239a4.AbstractC3239c.a
    /* JADX INFO: renamed from: a */
    public final void mo14494a(int i8) {
        C5140X2 c5140x2 = this.f22634c.f21719a;
        c5140x2.mo25155b().m25370o();
        c5140x2.mo25154a().m25594v().m25570a("Service connection suspended");
        c5140x2.mo25155b().m25375t(new RunnableC5260m5(this));
    }

    /* JADX INFO: renamed from: b */
    public final void m25598b(Intent intent) {
        C5340w5 c5340w5 = this.f22634c;
        c5340w5.mo25160h();
        Context contextMo25157e = c5340w5.f21719a.mo25157e();
        C5868b c5868bM29429b = C5868b.m29429b();
        synchronized (this) {
            try {
                if (this.f22632a) {
                    this.f22634c.f21719a.mo25154a().m25595w().m25570a("Connection attempt already in progress");
                    return;
                }
                C5340w5 c5340w6 = this.f22634c;
                c5340w6.f21719a.mo25154a().m25595w().m25570a("Using local app measurement service");
                this.f22632a = true;
                c5868bM29429b.m29434a(contextMo25157e, intent, c5340w6.m25951M(), 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m25599c() {
        if (this.f22633b != null && (this.f22633b.m14567i() || this.f22633b.m14564f())) {
            this.f22633b.m14566h();
        }
        this.f22633b = null;
    }

    /* JADX INFO: renamed from: d */
    public final void m25600d() {
        C5340w5 c5340w5 = this.f22634c;
        c5340w5.mo25160h();
        Context contextMo25157e = c5340w5.f21719a.mo25157e();
        synchronized (this) {
            try {
                if (this.f22632a) {
                    this.f22634c.f21719a.mo25154a().m25595w().m25570a("Connection attempt already in progress");
                    return;
                }
                if (this.f22633b != null && (this.f22633b.m14564f() || this.f22633b.m14567i())) {
                    this.f22634c.f21719a.mo25154a().m25595w().m25570a("Already awaiting connection attempt");
                    return;
                }
                this.f22633b = new C5241k2(contextMo25157e, Looper.getMainLooper(), this, this);
                this.f22634c.f21719a.mo25154a().m25595w().m25570a("Connecting to remote service");
                this.f22632a = true;
                AbstractC3261n.m14643j(this.f22633b);
                this.f22633b.m14571q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    final /* synthetic */ void m25601e(boolean z8) {
        this.f22632a = false;
    }

    @Override // p239a4.AbstractC3239c.b
    /* JADX INFO: renamed from: h */
    public final void mo14496h(C2835b c2835b) {
        C5340w5 c5340w5 = this.f22634c;
        c5340w5.f21719a.mo25155b().m25370o();
        C5289q2 c5289q2M25424y = c5340w5.f21719a.m25424y();
        if (c5289q2M25424y != null) {
            c5289q2M25424y.m25595w().m25571b("Service connection failed", c2835b);
        }
        synchronized (this) {
            this.f22632a = false;
            this.f22633b = null;
        }
        this.f22634c.f21719a.mo25155b().m25375t(new RunnableC5284p5(this, c2835b));
    }

    @Override // p239a4.AbstractC3239c.a
    /* JADX INFO: renamed from: i */
    public final void mo14495i(Bundle bundle) {
        this.f22634c.f21719a.mo25155b().m25370o();
        synchronized (this) {
            try {
                AbstractC3261n.m14643j(this.f22633b);
                this.f22634c.f21719a.mo25155b().m25375t(new RunnableC5252l5(this, (InterfaceC6646d) this.f22633b.m14542D()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f22633b = null;
                this.f22632a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f22634c.f21719a.mo25155b().m25370o();
        synchronized (this) {
            if (iBinder == null) {
                this.f22632a = false;
                this.f22634c.f21719a.mo25154a().m25587o().m25570a("Service connected with null binder");
                return;
            }
            InterfaceC6646d c5193e2 = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    c5193e2 = iInterfaceQueryLocalInterface instanceof InterfaceC6646d ? (InterfaceC6646d) iInterfaceQueryLocalInterface : new C5193e2(iBinder);
                    this.f22634c.f21719a.mo25154a().m25595w().m25570a("Bound to IMeasurementService interface");
                } else {
                    this.f22634c.f21719a.mo25154a().m25587o().m25571b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f22634c.f21719a.mo25154a().m25587o().m25570a("Service connect failed to get IMeasurementService");
            }
            if (c5193e2 == null) {
                this.f22632a = false;
                try {
                    C5868b c5868bM29429b = C5868b.m29429b();
                    C5340w5 c5340w5 = this.f22634c;
                    c5868bM29429b.m29435c(c5340w5.f21719a.mo25157e(), c5340w5.m25951M());
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f22634c.f21719a.mo25155b().m25375t(new RunnableC5228i5(this, c5193e2));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C5140X2 c5140x2 = this.f22634c.f21719a;
        c5140x2.mo25155b().m25370o();
        c5140x2.mo25154a().m25594v().m25570a("Service disconnected");
        c5140x2.mo25155b().m25375t(new RunnableC5236j5(this, componentName));
    }
}
