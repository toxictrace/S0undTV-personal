package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.measurement.internal.C4997D5;
import p358m4.InterfaceC6639M;
import p418t0.AbstractC7299a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementService extends Service implements InterfaceC6639M {

    /* JADX INFO: renamed from: n */
    private C4997D5 f21707n;

    /* JADX INFO: renamed from: d */
    private final C4997D5 m25134d() {
        if (this.f21707n == null) {
            this.f21707n = new C4997D5(this);
        }
        return this.f21707n;
    }

    @Override // p358m4.InterfaceC6639M
    /* JADX INFO: renamed from: a */
    public final boolean mo25130a(int i8) {
        return stopSelfResult(i8);
    }

    @Override // p358m4.InterfaceC6639M
    /* JADX INFO: renamed from: b */
    public final void mo25131b(Intent intent) {
        AbstractC7299a.m34312b(intent);
    }

    @Override // p358m4.InterfaceC6639M
    /* JADX INFO: renamed from: c */
    public final void mo25132c(JobParameters jobParameters, boolean z8) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return m25134d().m25208d(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m25134d().m25205a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        m25134d().m25206b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        m25134d();
        C4997D5.m25202i(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i8, int i9) {
        m25134d().m25207c(intent, i8, i9);
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m25134d();
        C4997D5.m25203j(intent);
        return true;
    }
}
