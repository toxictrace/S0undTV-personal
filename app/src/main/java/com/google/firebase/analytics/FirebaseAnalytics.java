package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.C4604L0;
import com.google.android.gms.internal.measurement.C4912u1;
import com.google.firebase.installations.C5609c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p239a4.AbstractC3261n;
import p358m4.InterfaceC6634H;
import p386p4.AbstractC6898o;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b */
    private static volatile FirebaseAnalytics f24171b;

    /* JADX INFO: renamed from: a */
    private final C4912u1 f24172a;

    public FirebaseAnalytics(C4912u1 c4912u1) {
        AbstractC3261n.m14643j(c4912u1);
        this.f24172a = c4912u1;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f24171b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f24171b == null) {
                        f24171b = new FirebaseAnalytics(C4912u1.m24934o(context, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f24171b;
    }

    @Keep
    public static InterfaceC6634H getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C4912u1 c4912u1M24934o = C4912u1.m24934o(context, bundle);
        if (c4912u1M24934o == null) {
            return null;
        }
        return new C5582a(c4912u1M24934o);
    }

    /* JADX INFO: renamed from: a */
    public void m27784a(String str, Bundle bundle) {
        this.f24172a.m24954s(str, bundle);
    }

    /* JADX INFO: renamed from: b */
    public void m27785b(String str) {
        this.f24172a.m24959x(str);
    }

    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) AbstractC6898o.m32788b(C5609c.m27861p().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e9) {
            throw new IllegalStateException(e9);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.f24172a.m24960y(C4604L0.m23760d(activity), str, str2);
    }
}
