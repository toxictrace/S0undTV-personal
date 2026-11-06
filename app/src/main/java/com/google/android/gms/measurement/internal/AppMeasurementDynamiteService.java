package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.AbstractBinderC4920v0;
import com.google.android.gms.internal.measurement.C4586J0;
import com.google.android.gms.internal.measurement.C4604L0;
import com.google.android.gms.internal.measurement.InterfaceC4523C0;
import com.google.android.gms.internal.measurement.InterfaceC4559G0;
import com.google.android.gms.internal.measurement.InterfaceC4577I0;
import com.google.android.gms.internal.measurement.InterfaceC4956z0;
import java.util.Map;
import p239a4.AbstractC3261n;
import p292f4.BinderC6072b;
import p292f4.InterfaceC6071a;
import p358m4.InterfaceC6627A;
import p408s.C7161a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends AbstractBinderC4920v0 {

    /* JADX INFO: renamed from: d */
    C5140X2 f21731d = null;

    /* JADX INFO: renamed from: e */
    private final Map f21732e = new C7161a();

    /* JADX INFO: renamed from: h */
    private final void m25164h() {
        if (this.f21731d == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m25165i(InterfaceC4956z0 interfaceC4956z0, String str) {
        m25164h();
        this.f21731d.m25397C().m26127a0(interfaceC4956z0, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void beginAdUnitExposure(String str, long j8) {
        m25164h();
        this.f21731d.m25407M().m25180i(str, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        m25164h();
        this.f21731d.m25396B().m26007O(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void clearMeasurementEnabled(long j8) {
        m25164h();
        this.f21731d.m25396B().m26029n0(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void endAdUnitExposure(String str, long j8) {
        m25164h();
        this.f21731d.m25407M().m25181j(str, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void generateEventId(InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        long jM26138p0 = this.f21731d.m25397C().m26138p0();
        m25164h();
        this.f21731d.m25397C().m26128b0(interfaceC4956z0, jM26138p0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void getAppInstanceId(InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        this.f21731d.mo25155b().m25375t(new RunnableC5119U2(this, interfaceC4956z0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void getCachedAppInstanceId(InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        m25165i(interfaceC4956z0, this.f21731d.m25396B().m25996D());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void getConditionalUserProperties(String str, String str2, InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        this.f21731d.mo25155b().m25375t(new RunnableC5052K4(this, interfaceC4956z0, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void getCurrentScreenClass(InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        m25165i(interfaceC4956z0, this.f21731d.m25396B().m26010R());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void getCurrentScreenName(InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        m25165i(interfaceC4956z0, this.f21731d.m25396B().m26009Q());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void getGmpAppId(InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        m25165i(interfaceC4956z0, this.f21731d.m25396B().m26011S());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void getMaxUserProperties(String str, InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        this.f21731d.m25396B().m26004L(str);
        m25164h();
        this.f21731d.m25397C().m26129c0(interfaceC4956z0, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void getSessionId(InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        C5347x4 c5347x4M25396B = this.f21731d.m25396B();
        c5347x4M25396B.f21719a.mo25155b().m25375t(new RunnableC5163a4(c5347x4M25396B, interfaceC4956z0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void getTestFlag(InterfaceC4956z0 interfaceC4956z0, int i8) {
        m25164h();
        if (i8 == 0) {
            this.f21731d.m25397C().m26127a0(interfaceC4956z0, this.f21731d.m25396B().m26025j0());
            return;
        }
        if (i8 == 1) {
            this.f21731d.m25397C().m26128b0(interfaceC4956z0, this.f21731d.m25396B().m26026k0().longValue());
            return;
        }
        if (i8 != 2) {
            if (i8 == 3) {
                this.f21731d.m25397C().m26129c0(interfaceC4956z0, this.f21731d.m25396B().m26027l0().intValue());
                return;
            } else {
                if (i8 != 4) {
                    return;
                }
                this.f21731d.m25397C().m26131e0(interfaceC4956z0, this.f21731d.m25396B().m26024i0().booleanValue());
                return;
            }
        }
        C5365z6 c5365z6M25397C = this.f21731d.m25397C();
        double dDoubleValue = this.f21731d.m25396B().m26028m0().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            interfaceC4956z0.mo24848M(bundle);
        } catch (RemoteException e9) {
            c5365z6M25397C.f21719a.mo25154a().m25590r().m25571b("Error returning double value to wrapper", e9);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void getUserProperties(String str, String str2, boolean z8, InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        this.f21731d.mo25155b().m25375t(new RunnableC5079O3(this, interfaceC4956z0, str, str2, z8));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void initForTests(Map map) {
        m25164h();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void initialize(InterfaceC6071a interfaceC6071a, C4586J0 c4586j0, long j8) {
        C5140X2 c5140x2 = this.f21731d;
        if (c5140x2 == null) {
            this.f21731d = C5140X2.m25389O((Context) AbstractC3261n.m14643j((Context) BinderC6072b.m30589i(interfaceC6071a)), c4586j0, Long.valueOf(j8));
        } else {
            c5140x2.mo25154a().m25590r().m25570a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void isDataCollectionEnabled(InterfaceC4956z0 interfaceC4956z0) {
        m25164h();
        this.f21731d.mo25155b().m25375t(new RunnableC5244k5(this, interfaceC4956z0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void logEvent(String str, String str2, Bundle bundle, boolean z8, boolean z9, long j8) {
        m25164h();
        this.f21731d.m25396B().m26034q(str, str2, bundle, z8, z9, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC4956z0 interfaceC4956z0, long j8) {
        m25164h();
        AbstractC3261n.m14637d(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f21731d.mo25155b().m25375t(new RunnableC5330v3(this, interfaceC4956z0, new C5015G(str2, new C4999E(bundle), "app", j8), str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void logHealthData(int i8, String str, InterfaceC6071a interfaceC6071a, InterfaceC6071a interfaceC6071a2, InterfaceC6071a interfaceC6071a3) {
        m25164h();
        this.f21731d.mo25154a().m25596y(i8, true, false, str, interfaceC6071a == null ? null : BinderC6072b.m30589i(interfaceC6071a), interfaceC6071a2 == null ? null : BinderC6072b.m30589i(interfaceC6071a2), interfaceC6071a3 != null ? BinderC6072b.m30589i(interfaceC6071a3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityCreated(InterfaceC6071a interfaceC6071a, Bundle bundle, long j8) {
        m25164h();
        onActivityCreatedByScionActivityInfo(C4604L0.m23760d((Activity) AbstractC3261n.m14643j((Activity) BinderC6072b.m30589i(interfaceC6071a))), bundle, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityCreatedByScionActivityInfo(C4604L0 c4604l0, Bundle bundle, long j8) {
        m25164h();
        C5251l4 c5251l4 = this.f21731d.m25396B().f22857c;
        if (c5251l4 != null) {
            this.f21731d.m25396B().m26023h0();
            c5251l4.mo25522e(c4604l0, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityDestroyed(InterfaceC6071a interfaceC6071a, long j8) {
        m25164h();
        onActivityDestroyedByScionActivityInfo(C4604L0.m23760d((Activity) AbstractC3261n.m14643j((Activity) BinderC6072b.m30589i(interfaceC6071a))), j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityDestroyedByScionActivityInfo(C4604L0 c4604l0, long j8) {
        m25164h();
        C5251l4 c5251l4 = this.f21731d.m25396B().f22857c;
        if (c5251l4 != null) {
            this.f21731d.m25396B().m26023h0();
            c5251l4.mo25519b(c4604l0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityPaused(InterfaceC6071a interfaceC6071a, long j8) {
        m25164h();
        onActivityPausedByScionActivityInfo(C4604L0.m23760d((Activity) AbstractC3261n.m14643j((Activity) BinderC6072b.m30589i(interfaceC6071a))), j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityPausedByScionActivityInfo(C4604L0 c4604l0, long j8) {
        m25164h();
        C5251l4 c5251l4 = this.f21731d.m25396B().f22857c;
        if (c5251l4 != null) {
            this.f21731d.m25396B().m26023h0();
            c5251l4.mo25518a(c4604l0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityResumed(InterfaceC6071a interfaceC6071a, long j8) {
        m25164h();
        onActivityResumedByScionActivityInfo(C4604L0.m23760d((Activity) AbstractC3261n.m14643j((Activity) BinderC6072b.m30589i(interfaceC6071a))), j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityResumedByScionActivityInfo(C4604L0 c4604l0, long j8) {
        m25164h();
        C5251l4 c5251l4 = this.f21731d.m25396B().f22857c;
        if (c5251l4 != null) {
            this.f21731d.m25396B().m26023h0();
            c5251l4.mo25521d(c4604l0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivitySaveInstanceState(InterfaceC6071a interfaceC6071a, InterfaceC4956z0 interfaceC4956z0, long j8) {
        m25164h();
        onActivitySaveInstanceStateByScionActivityInfo(C4604L0.m23760d((Activity) AbstractC3261n.m14643j((Activity) BinderC6072b.m30589i(interfaceC6071a))), interfaceC4956z0, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivitySaveInstanceStateByScionActivityInfo(C4604L0 c4604l0, InterfaceC4956z0 interfaceC4956z0, long j8) {
        m25164h();
        C5251l4 c5251l4 = this.f21731d.m25396B().f22857c;
        Bundle bundle = new Bundle();
        if (c5251l4 != null) {
            this.f21731d.m25396B().m26023h0();
            c5251l4.mo25520c(c4604l0, bundle);
        }
        try {
            interfaceC4956z0.mo24848M(bundle);
        } catch (RemoteException e9) {
            this.f21731d.mo25154a().m25590r().m25571b("Error returning bundle value to wrapper", e9);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityStarted(InterfaceC6071a interfaceC6071a, long j8) {
        m25164h();
        onActivityStartedByScionActivityInfo(C4604L0.m23760d((Activity) AbstractC3261n.m14643j((Activity) BinderC6072b.m30589i(interfaceC6071a))), j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityStartedByScionActivityInfo(C4604L0 c4604l0, long j8) {
        m25164h();
        if (this.f21731d.m25396B().f22857c != null) {
            this.f21731d.m25396B().m26023h0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityStopped(InterfaceC6071a interfaceC6071a, long j8) {
        m25164h();
        onActivityStoppedByScionActivityInfo(C4604L0.m23760d((Activity) AbstractC3261n.m14643j((Activity) BinderC6072b.m30589i(interfaceC6071a))), j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void onActivityStoppedByScionActivityInfo(C4604L0 c4604l0, long j8) {
        m25164h();
        if (this.f21731d.m25396B().f22857c != null) {
            this.f21731d.m25396B().m26023h0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void performAction(Bundle bundle, InterfaceC4956z0 interfaceC4956z0, long j8) {
        m25164h();
        interfaceC4956z0.mo24848M(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void registerOnMeasurementEventListener(InterfaceC4559G0 interfaceC4559G0) {
        InterfaceC6627A c4974a6;
        m25164h();
        Map map = this.f21732e;
        synchronized (map) {
            try {
                c4974a6 = (InterfaceC6627A) map.get(Integer.valueOf(interfaceC4559G0.mo23574e()));
                if (c4974a6 == null) {
                    c4974a6 = new C4974A6(this, interfaceC4559G0);
                    map.put(Integer.valueOf(interfaceC4559G0.mo23574e()), c4974a6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f21731d.m25396B().m26002J(c4974a6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void resetAnalyticsData(long j8) {
        m25164h();
        this.f21731d.m25396B().m25999G(j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void retrieveAndUploadBatches(final InterfaceC4523C0 interfaceC4523C0) {
        m25164h();
        this.f21731d.m25396B().m26037r0(new Runnable() { // from class: com.google.android.gms.measurement.internal.K5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    interfaceC4523C0.mo23506f();
                } catch (RemoteException e9) {
                    ((C5140X2) AbstractC3261n.m14643j(this.f21944n.f21731d)).mo25154a().m25590r().m25571b("Failed to call IDynamiteUploadBatchesCallback", e9);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setConditionalUserProperty(Bundle bundle, long j8) {
        m25164h();
        if (bundle == null) {
            this.f21731d.mo25154a().m25587o().m25570a("Conditional user property must not be null");
        } else {
            this.f21731d.m25396B().m26006N(bundle, j8);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setConsentThirdParty(Bundle bundle, long j8) {
        m25164h();
        this.f21731d.m25396B().m26031o0(bundle, -20, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setCurrentScreen(InterfaceC6071a interfaceC6071a, String str, String str2, long j8) {
        m25164h();
        setCurrentScreenByScionActivityInfo(C4604L0.m23760d((Activity) AbstractC3261n.m14643j((Activity) BinderC6072b.m30589i(interfaceC6071a))), str, str2, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setCurrentScreenByScionActivityInfo(C4604L0 c4604l0, String str, String str2, long j8) {
        m25164h();
        this.f21731d.m25403I().m25288t(c4604l0, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setDataCollectionEnabled(boolean z8) {
        m25164h();
        C5347x4 c5347x4M25396B = this.f21731d.m25396B();
        c5347x4M25396B.m25484j();
        c5347x4M25396B.f21719a.mo25155b().m25375t(new RunnableC5065M3(c5347x4M25396B, z8));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setDefaultEventParameters(Bundle bundle) {
        m25164h();
        final C5347x4 c5347x4M25396B = this.f21731d.m25396B();
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        c5347x4M25396B.f21719a.mo25155b().m25375t(new Runnable() { // from class: com.google.android.gms.measurement.internal.t4
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                c5347x4M25396B.m26013U(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setEventInterceptor(InterfaceC4559G0 interfaceC4559G0) {
        m25164h();
        C5237j6 c5237j6 = new C5237j6(this, interfaceC4559G0);
        if (this.f21731d.mo25155b().m25371p()) {
            this.f21731d.m25396B().m26001I(c5237j6);
        } else {
            this.f21731d.mo25155b().m25375t(new RunnableC5267n4(this, c5237j6));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setInstanceIdProvider(InterfaceC4577I0 interfaceC4577I0) {
        m25164h();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setMeasurementEnabled(boolean z8, long j8) {
        m25164h();
        this.f21731d.m25396B().m26029n0(Boolean.valueOf(z8));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setMinimumSessionDuration(long j8) {
        m25164h();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setSessionTimeoutDuration(long j8) {
        m25164h();
        C5347x4 c5347x4M25396B = this.f21731d.m25396B();
        c5347x4M25396B.f21719a.mo25155b().m25375t(new RunnableC5086P3(c5347x4M25396B, j8));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setSgtmDebugInfo(Intent intent) {
        m25164h();
        C5347x4 c5347x4M25396B = this.f21731d.m25396B();
        Uri data = intent.getData();
        if (data == null) {
            c5347x4M25396B.f21719a.mo25154a().m25593u().m25570a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            C5140X2 c5140x2 = c5347x4M25396B.f21719a;
            c5140x2.mo25154a().m25593u().m25570a("[sgtm] Preview Mode was not enabled.");
            c5140x2.m25422w().m25545Q(null);
        } else {
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            C5140X2 c5140x3 = c5347x4M25396B.f21719a;
            c5140x3.mo25154a().m25593u().m25571b("[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            c5140x3.m25422w().m25545Q(queryParameter2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setUserId(final String str, long j8) {
        m25164h();
        final C5347x4 c5347x4M25396B = this.f21731d.m25396B();
        if (str != null && TextUtils.isEmpty(str)) {
            c5347x4M25396B.f21719a.mo25154a().m25590r().m25570a("User ID must be non-empty or null");
        } else {
            c5347x4M25396B.f21719a.mo25155b().m25375t(new Runnable() { // from class: com.google.android.gms.measurement.internal.u4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    C5140X2 c5140x2 = c5347x4M25396B.f21719a;
                    if (c5140x2.m25406L().m25497x(str)) {
                        c5140x2.m25406L().m25489p();
                    }
                }
            });
            c5347x4M25396B.m26051z(null, "_id", str, true, j8);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setUserProperty(String str, String str2, InterfaceC6071a interfaceC6071a, boolean z8, long j8) {
        m25164h();
        this.f21731d.m25396B().m26051z(str, str2, BinderC6072b.m30589i(interfaceC6071a), z8, j8);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void unregisterOnMeasurementEventListener(InterfaceC4559G0 interfaceC4559G0) {
        InterfaceC6627A c4974a6;
        m25164h();
        Map map = this.f21732e;
        synchronized (map) {
            c4974a6 = (InterfaceC6627A) map.remove(Integer.valueOf(interfaceC4559G0.mo23574e()));
        }
        if (c4974a6 == null) {
            c4974a6 = new C4974A6(this, interfaceC4559G0);
        }
        this.f21731d.m25396B().m26003K(c4974a6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4929w0
    public void setConsent(Bundle bundle, long j8) {
    }
}
