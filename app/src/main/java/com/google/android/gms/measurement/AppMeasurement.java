package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.C4586J0;
import com.google.android.gms.measurement.internal.C5140X2;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p239a4.AbstractC3261n;
import p358m4.AbstractC6662t;
import p358m4.InterfaceC6634H;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: b */
    private static volatile AppMeasurement f21703b;

    /* JADX INFO: renamed from: a */
    private final AbstractC4966c f21704a;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class ConditionalUserProperty {

        @Keep
        public boolean mActive;

        @Keep
        public String mAppId;

        @Keep
        public long mCreationTimestamp;

        @Keep
        public String mExpiredEventName;

        @Keep
        public Bundle mExpiredEventParams;

        @Keep
        public String mName;

        @Keep
        public String mOrigin;

        @Keep
        public long mTimeToLive;

        @Keep
        public String mTimedOutEventName;

        @Keep
        public Bundle mTimedOutEventParams;

        @Keep
        public String mTriggerEventName;

        @Keep
        public long mTriggerTimeout;

        @Keep
        public String mTriggeredEventName;

        @Keep
        public Bundle mTriggeredEventParams;

        @Keep
        public long mTriggeredTimestamp;

        @Keep
        public Object mValue;

        ConditionalUserProperty(Bundle bundle) {
            AbstractC3261n.m14643j(bundle);
            this.mAppId = (String) AbstractC6662t.m32175b(bundle, "app_id", String.class, null);
            this.mOrigin = (String) AbstractC6662t.m32175b(bundle, "origin", String.class, null);
            this.mName = (String) AbstractC6662t.m32175b(bundle, "name", String.class, null);
            this.mValue = AbstractC6662t.m32175b(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) AbstractC6662t.m32175b(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) AbstractC6662t.m32175b(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) AbstractC6662t.m32175b(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) AbstractC6662t.m32175b(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) AbstractC6662t.m32175b(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) AbstractC6662t.m32175b(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) AbstractC6662t.m32175b(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) AbstractC6662t.m32175b(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) AbstractC6662t.m32175b(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) AbstractC6662t.m32175b(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) AbstractC6662t.m32175b(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) AbstractC6662t.m32175b(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(C5140X2 c5140x2) {
        this.f21704a = new C4964a(c5140x2);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        if (f21703b == null) {
            synchronized (AppMeasurement.class) {
                if (f21703b == null) {
                    InterfaceC6634H interfaceC6634H = (InterfaceC6634H) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    if (interfaceC6634H != null) {
                        f21703b = new AppMeasurement(interfaceC6634H);
                    } else {
                        f21703b = new AppMeasurement(C5140X2.m25389O(context, new C4586J0(0L, 0L, true, null, null), null));
                    }
                }
            }
        }
        return f21703b;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        this.f21704a.mo25138d(str);
    }

    @Keep
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f21704a.mo25139e(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(String str) {
        this.f21704a.mo25137c(str);
    }

    @Keep
    public long generateEventId() {
        return this.f21704a.mo25144j();
    }

    @Keep
    public String getAppInstanceId() {
        return this.f21704a.mo25145k();
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List listMo25140f = this.f21704a.mo25140f(str, str2);
        ArrayList arrayList = new ArrayList(listMo25140f == null ? 0 : listMo25140f.size());
        Iterator it = listMo25140f.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it.next()));
        }
        return arrayList;
    }

    @Keep
    public String getCurrentScreenClass() {
        return this.f21704a.mo25141g();
    }

    @Keep
    public String getCurrentScreenName() {
        return this.f21704a.mo25142h();
    }

    @Keep
    public String getGmpAppId() {
        return this.f21704a.mo25146l();
    }

    @Keep
    public int getMaxUserProperties(String str) {
        return this.f21704a.mo25143i(str);
    }

    @Keep
    protected Map<String, Object> getUserProperties(String str, String str2, boolean z8) {
        return this.f21704a.mo25147m(str, str2, z8);
    }

    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f21704a.mo25135a(str, str2, bundle);
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        AbstractC3261n.m14643j(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            AbstractC6662t.m32174a(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        AbstractC4966c abstractC4966c = this.f21704a;
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        abstractC4966c.mo25136b(bundle);
    }

    public AppMeasurement(InterfaceC6634H interfaceC6634H) {
        this.f21704a = new C4965b(interfaceC6634H);
    }
}
