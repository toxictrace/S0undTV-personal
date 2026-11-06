package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.google.android.gms.measurement.internal.C4997D5;
import org.joda.time.DateTimeConstants;
import p358m4.InterfaceC6639M;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(DateTimeConstants.HOURS_PER_DAY)
public final class AppMeasurementJobService extends JobService implements InterfaceC6639M {

    /* JADX INFO: renamed from: n */
    private C4997D5 f21705n;

    /* JADX INFO: renamed from: d */
    private final C4997D5 m25129d() {
        if (this.f21705n == null) {
            this.f21705n = new C4997D5(this);
        }
        return this.f21705n;
    }

    @Override // p358m4.InterfaceC6639M
    /* JADX INFO: renamed from: a */
    public final boolean mo25130a(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // p358m4.InterfaceC6639M
    /* JADX INFO: renamed from: c */
    public final void mo25132c(JobParameters jobParameters, boolean z8) {
        jobFinished(jobParameters, false);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m25129d().m25205a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        m25129d().m25206b();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        m25129d();
        C4997D5.m25202i(intent);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        m25129d().m25209e(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m25129d();
        C4997D5.m25203j(intent);
        return true;
    }

    @Override // p358m4.InterfaceC6639M
    /* JADX INFO: renamed from: b */
    public final void mo25131b(Intent intent) {
    }
}
