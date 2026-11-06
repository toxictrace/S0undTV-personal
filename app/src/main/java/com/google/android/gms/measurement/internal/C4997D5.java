package com.google.android.gms.measurement.internal;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.internal.measurement.C4912u1;
import java.util.Objects;
import p239a4.AbstractC3261n;
import p358m4.InterfaceC6639M;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.D5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4997D5 {

    /* JADX INFO: renamed from: a */
    private final Context f21817a;

    public C4997D5(Context context) {
        AbstractC3261n.m14643j(context);
        this.f21817a = context;
    }

    /* JADX INFO: renamed from: i */
    public static final void m25202i(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m25203j(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }

    /* JADX INFO: renamed from: k */
    private final void m25204k(C5293q6 c5293q6, Runnable runnable) {
        c5293q6.mo25155b().m25375t(new RunnableC5364z5(this, c5293q6, runnable));
    }

    /* JADX INFO: renamed from: a */
    public final void m25205a() {
        Log.v("FA", this.f21817a.getClass().getSimpleName().concat(" is starting up."));
    }

    /* JADX INFO: renamed from: b */
    public final void m25206b() {
        Log.v("FA", this.f21817a.getClass().getSimpleName().concat(" is shutting down."));
    }

    /* JADX INFO: renamed from: c */
    public final int m25207c(final Intent intent, int i8, final int i9) {
        if (intent == null) {
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Context context = this.f21817a;
        C5140X2 c5140x2M25389O = C5140X2.m25389O(context, null, null);
        final C5289q2 c5289q2Mo25154a = c5140x2M25389O.mo25154a();
        String action = intent.getAction();
        c5140x2M25389O.mo25156c();
        c5289q2Mo25154a.m25595w().m25572c("Local AppMeasurementService called. startId, action", Integer.valueOf(i9), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            m25204k(C5293q6.m25602F(context), new Runnable() { // from class: com.google.android.gms.measurement.internal.C5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f21800n.m25210f(i9, c5289q2Mo25154a, intent);
                }
            });
        }
        return 2;
    }

    /* JADX INFO: renamed from: d */
    public final IBinder m25208d(Intent intent) {
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC5362z3(C5293q6.m25602F(this.f21817a), null);
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m25209e(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", "onStartJob received action: ".concat(String.valueOf(string)));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            String str = (String) AbstractC3261n.m14643j(string);
            C5293q6 c5293q6M25602F = C5293q6.m25602F(this.f21817a);
            final C5289q2 c5289q2Mo25154a = c5293q6M25602F.mo25154a();
            c5293q6M25602F.mo25156c();
            c5289q2Mo25154a.m25595w().m25571b("Local AppMeasurementJobService called. action", str);
            m25204k(c5293q6M25602F, new Runnable() { // from class: com.google.android.gms.measurement.internal.A5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f21726n.m25211g(c5289q2Mo25154a, jobParameters);
                }
            });
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        C4912u1.m24934o(this.f21817a, null).m24936B(new Runnable() { // from class: com.google.android.gms.measurement.internal.B5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f21747n.m25212h(jobParameters);
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    final /* synthetic */ void m25210f(int i8, C5289q2 c5289q2, Intent intent) {
        Context context = this.f21817a;
        InterfaceC6639M interfaceC6639M = (InterfaceC6639M) context;
        if (interfaceC6639M.mo25130a(i8)) {
            c5289q2.m25595w().m25571b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i8));
            C5140X2.m25389O(context, null, null).mo25154a().m25595w().m25570a("Completed wakeful intent.");
            interfaceC6639M.mo25131b(intent);
        }
    }

    /* JADX INFO: renamed from: g */
    final /* synthetic */ void m25211g(C5289q2 c5289q2, JobParameters jobParameters) {
        c5289q2.m25595w().m25570a("AppMeasurementJobService processed last upload request.");
        ((InterfaceC6639M) this.f21817a).mo25132c(jobParameters, false);
    }

    /* JADX INFO: renamed from: h */
    final /* synthetic */ void m25212h(JobParameters jobParameters) {
        Log.v("FA", "[sgtm] AppMeasurementJobService processed last Scion upload request.");
        ((InterfaceC6639M) this.f21817a).mo25132c(jobParameters, false);
    }
}
