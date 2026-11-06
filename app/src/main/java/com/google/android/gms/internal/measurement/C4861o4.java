package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import android.support.v4.media.session.AbstractC3307b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p086J4.AbstractC1315o;
import p408s.C7161a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4861o4 implements InterfaceC4686U3 {

    /* JADX INFO: renamed from: f */
    private static final Map f21498f = new C7161a();

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f21499a;

    /* JADX INFO: renamed from: b */
    private SharedPreferences.OnSharedPreferenceChangeListener f21500b;

    /* JADX INFO: renamed from: d */
    private volatile Map f21502d;

    /* JADX INFO: renamed from: c */
    private final Object f21501c = new Object();

    /* JADX INFO: renamed from: e */
    private final List f21503e = new ArrayList();

    private C4861o4(SharedPreferences sharedPreferences, Runnable runnable) {
        this.f21499a = sharedPreferences;
    }

    /* JADX INFO: renamed from: b */
    static C4861o4 m24688b(Context context, String str, Runnable runnable) {
        final C4861o4 c4861o4;
        SharedPreferences sharedPreferencesM24657a;
        if (AbstractC4598K3.m23745a() && !str.startsWith("direct_boot:") && !AbstractC4598K3.m23747c(context)) {
            return null;
        }
        synchronized (C4861o4.class) {
            Map map = f21498f;
            c4861o4 = (C4861o4) map.get(str);
            if (c4861o4 == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    if (str.startsWith("direct_boot:")) {
                        if (AbstractC4598K3.m23745a()) {
                            context = context.createDeviceProtectedStorageContext();
                        }
                        sharedPreferencesM24657a = AbstractC4830l0.m24657a(context, str.substring(12), 0, AbstractC4794h0.f21363a);
                    } else {
                        sharedPreferencesM24657a = AbstractC4830l0.m24657a(context, str, 0, AbstractC4794h0.f21363a);
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    c4861o4 = new C4861o4(sharedPreferencesM24657a, runnable);
                    SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.internal.measurement.n4
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                            this.f21491a.m24690d(sharedPreferences, str2);
                        }
                    };
                    c4861o4.f21500b = onSharedPreferenceChangeListener;
                    c4861o4.f21499a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
                    map.put(str, c4861o4);
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
        }
        return c4861o4;
    }

    /* JADX INFO: renamed from: c */
    static synchronized void m24689c() {
        try {
            Map map = f21498f;
            for (C4861o4 c4861o4 : map.values()) {
                c4861o4.f21499a.unregisterOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) AbstractC1315o.m5662p(c4861o4.f21500b));
            }
            map.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4686U3
    /* JADX INFO: renamed from: a */
    public final Object mo23946a(String str) {
        Map<String, ?> map = this.f21502d;
        if (map == null) {
            synchronized (this.f21501c) {
                try {
                    map = this.f21502d;
                    if (map == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            Map<String, ?> all = this.f21499a.getAll();
                            this.f21502d = all;
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = all;
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    final /* synthetic */ void m24690d(SharedPreferences sharedPreferences, String str) {
        synchronized (this.f21501c) {
            this.f21502d = null;
            AbstractC4843m4.m24666c();
        }
        synchronized (this) {
            try {
                Iterator it = this.f21503e.iterator();
                if (it.hasNext()) {
                    AbstractC3307b.m14783a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
