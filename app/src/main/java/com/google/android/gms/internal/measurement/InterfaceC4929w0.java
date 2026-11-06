package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;
import p292f4.InterfaceC6071a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4929w0 extends IInterface {
    void beginAdUnitExposure(String str, long j8);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j8);

    void endAdUnitExposure(String str, long j8);

    void generateEventId(InterfaceC4956z0 interfaceC4956z0);

    void getAppInstanceId(InterfaceC4956z0 interfaceC4956z0);

    void getCachedAppInstanceId(InterfaceC4956z0 interfaceC4956z0);

    void getConditionalUserProperties(String str, String str2, InterfaceC4956z0 interfaceC4956z0);

    void getCurrentScreenClass(InterfaceC4956z0 interfaceC4956z0);

    void getCurrentScreenName(InterfaceC4956z0 interfaceC4956z0);

    void getGmpAppId(InterfaceC4956z0 interfaceC4956z0);

    void getMaxUserProperties(String str, InterfaceC4956z0 interfaceC4956z0);

    void getSessionId(InterfaceC4956z0 interfaceC4956z0);

    void getTestFlag(InterfaceC4956z0 interfaceC4956z0, int i8);

    void getUserProperties(String str, String str2, boolean z8, InterfaceC4956z0 interfaceC4956z0);

    void initForTests(Map map);

    void initialize(InterfaceC6071a interfaceC6071a, C4586J0 c4586j0, long j8);

    void isDataCollectionEnabled(InterfaceC4956z0 interfaceC4956z0);

    void logEvent(String str, String str2, Bundle bundle, boolean z8, boolean z9, long j8);

    void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC4956z0 interfaceC4956z0, long j8);

    void logHealthData(int i8, String str, InterfaceC6071a interfaceC6071a, InterfaceC6071a interfaceC6071a2, InterfaceC6071a interfaceC6071a3);

    void onActivityCreated(InterfaceC6071a interfaceC6071a, Bundle bundle, long j8);

    void onActivityCreatedByScionActivityInfo(C4604L0 c4604l0, Bundle bundle, long j8);

    void onActivityDestroyed(InterfaceC6071a interfaceC6071a, long j8);

    void onActivityDestroyedByScionActivityInfo(C4604L0 c4604l0, long j8);

    void onActivityPaused(InterfaceC6071a interfaceC6071a, long j8);

    void onActivityPausedByScionActivityInfo(C4604L0 c4604l0, long j8);

    void onActivityResumed(InterfaceC6071a interfaceC6071a, long j8);

    void onActivityResumedByScionActivityInfo(C4604L0 c4604l0, long j8);

    void onActivitySaveInstanceState(InterfaceC6071a interfaceC6071a, InterfaceC4956z0 interfaceC4956z0, long j8);

    void onActivitySaveInstanceStateByScionActivityInfo(C4604L0 c4604l0, InterfaceC4956z0 interfaceC4956z0, long j8);

    void onActivityStarted(InterfaceC6071a interfaceC6071a, long j8);

    void onActivityStartedByScionActivityInfo(C4604L0 c4604l0, long j8);

    void onActivityStopped(InterfaceC6071a interfaceC6071a, long j8);

    void onActivityStoppedByScionActivityInfo(C4604L0 c4604l0, long j8);

    void performAction(Bundle bundle, InterfaceC4956z0 interfaceC4956z0, long j8);

    void registerOnMeasurementEventListener(InterfaceC4559G0 interfaceC4559G0);

    void resetAnalyticsData(long j8);

    void retrieveAndUploadBatches(InterfaceC4523C0 interfaceC4523C0);

    void setConditionalUserProperty(Bundle bundle, long j8);

    void setConsent(Bundle bundle, long j8);

    void setConsentThirdParty(Bundle bundle, long j8);

    void setCurrentScreen(InterfaceC6071a interfaceC6071a, String str, String str2, long j8);

    void setCurrentScreenByScionActivityInfo(C4604L0 c4604l0, String str, String str2, long j8);

    void setDataCollectionEnabled(boolean z8);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(InterfaceC4559G0 interfaceC4559G0);

    void setInstanceIdProvider(InterfaceC4577I0 interfaceC4577I0);

    void setMeasurementEnabled(boolean z8, long j8);

    void setMinimumSessionDuration(long j8);

    void setSessionTimeoutDuration(long j8);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j8);

    void setUserProperty(String str, String str2, InterfaceC6071a interfaceC6071a, boolean z8, long j8);

    void unregisterOnMeasurementEventListener(InterfaceC4559G0 interfaceC4559G0);
}
