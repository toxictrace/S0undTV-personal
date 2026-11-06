package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.util.C4473h;
import com.google.android.gms.common.util.InterfaceC4470e;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p239a4.AbstractC3261n;
import p349l4.C6574a;
import p358m4.AbstractC6638L;
import p358m4.AbstractC6657o;
import p358m4.InterfaceC6627A;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4912u1 {

    /* JADX INFO: renamed from: j */
    private static volatile C4912u1 f21585j;

    /* JADX INFO: renamed from: a */
    private final String f21586a = "FA";

    /* JADX INFO: renamed from: b */
    protected final InterfaceC4470e f21587b = C4473h.m23448d();

    /* JADX INFO: renamed from: c */
    protected final ExecutorService f21588c;

    /* JADX INFO: renamed from: d */
    private final C6574a f21589d;

    /* JADX INFO: renamed from: e */
    private final List f21590e;

    /* JADX INFO: renamed from: f */
    private int f21591f;

    /* JADX INFO: renamed from: g */
    private boolean f21592g;

    /* JADX INFO: renamed from: h */
    private final String f21593h;

    /* JADX INFO: renamed from: i */
    private volatile InterfaceC4929w0 f21594i;

    protected C4912u1(Context context, Bundle bundle) {
        AbstractC4884r0.m24738a();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC4777f1(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f21588c = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f21589d = new C6574a(this);
        this.f21590e = new ArrayList();
        try {
            if (AbstractC6638L.m32161a(context, "google_app_id", AbstractC6657o.m32167a(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, C4912u1.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f21593h = null;
                    this.f21592g = true;
                    Log.w(this.f21586a, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        this.f21593h = "fa";
        m24945f(new C4666S0(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f21586a, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new C4903t1(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void m24945f(AbstractRunnableC4813j1 abstractRunnableC4813j1) {
        this.f21588c.execute(abstractRunnableC4813j1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void m24946g(Exception exc, boolean z8, boolean z9) {
        C4912u1 c4912u1;
        Exception exc2;
        this.f21592g |= z8;
        if (z8) {
            Log.w(this.f21586a, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z9) {
            c4912u1 = this;
            exc2 = exc;
            c4912u1.m24943d(5, "Error with data collection. Data lost.", exc2, null, null);
        } else {
            c4912u1 = this;
            exc2 = exc;
        }
        Log.w(c4912u1.f21586a, "Error with data collection. Data lost.", exc2);
    }

    /* JADX INFO: renamed from: n */
    private final void m24933n(String str, String str2, Bundle bundle, boolean z8, boolean z9, Long l8) {
        m24945f(new C4804i1(this, l8, str, str2, bundle, z8, z9));
    }

    /* JADX INFO: renamed from: o */
    public static C4912u1 m24934o(Context context, Bundle bundle) {
        AbstractC3261n.m14643j(context);
        if (f21585j == null) {
            synchronized (C4912u1.class) {
                try {
                    if (f21585j == null) {
                        f21585j = new C4912u1(context, bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f21585j;
    }

    /* JADX INFO: renamed from: A */
    public final void m24935A(String str) {
        m24945f(new C4683U0(this, str));
    }

    /* JADX INFO: renamed from: B */
    public final void m24936B(Runnable runnable) {
        m24945f(new C4699W0(this, runnable));
    }

    /* JADX INFO: renamed from: C */
    public final String m24937C() {
        BinderC4902t0 binderC4902t0 = new BinderC4902t0();
        m24945f(new C4707X0(this, binderC4902t0));
        return binderC4902t0.m24850h(500L);
    }

    /* JADX INFO: renamed from: D */
    public final String m24938D() {
        BinderC4902t0 binderC4902t0 = new BinderC4902t0();
        m24945f(new C4715Y0(this, binderC4902t0));
        return binderC4902t0.m24850h(50L);
    }

    /* JADX INFO: renamed from: E */
    public final long m24939E() {
        BinderC4902t0 binderC4902t0 = new BinderC4902t0();
        m24945f(new C4723Z0(this, binderC4902t0));
        Long lM24851i = binderC4902t0.m24851i(500L);
        if (lM24851i != null) {
            return lM24851i.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f21587b.mo23442a()).nextLong();
        int i8 = this.f21591f + 1;
        this.f21591f = i8;
        return jNextLong + ((long) i8);
    }

    /* JADX INFO: renamed from: a */
    public final String m24940a() {
        BinderC4902t0 binderC4902t0 = new BinderC4902t0();
        m24945f(new C4732a1(this, binderC4902t0));
        return binderC4902t0.m24850h(500L);
    }

    /* JADX INFO: renamed from: b */
    public final String m24941b() {
        BinderC4902t0 binderC4902t0 = new BinderC4902t0();
        m24945f(new C4750c1(this, binderC4902t0));
        return binderC4902t0.m24850h(500L);
    }

    /* JADX INFO: renamed from: c */
    public final Map m24942c(String str, String str2, boolean z8) {
        BinderC4902t0 binderC4902t0 = new BinderC4902t0();
        m24945f(new C4759d1(this, str, str2, z8, binderC4902t0));
        Bundle bundleM24849c0 = binderC4902t0.m24849c0(5000L);
        if (bundleM24849c0 == null || bundleM24849c0.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleM24849c0.size());
        for (String str3 : bundleM24849c0.keySet()) {
            Object obj = bundleM24849c0.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: d */
    public final void m24943d(int i8, String str, Object obj, Object obj2, Object obj3) {
        m24945f(new C4768e1(this, false, 5, str, obj, null, null));
    }

    /* JADX INFO: renamed from: e */
    public final int m24944e(String str) {
        BinderC4902t0 binderC4902t0 = new BinderC4902t0();
        m24945f(new C4786g1(this, str, binderC4902t0));
        Integer num = (Integer) BinderC4902t0.m24847d0(binderC4902t0.m24849c0(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String m24947h() {
        return this.f21586a;
    }

    /* JADX INFO: renamed from: i */
    final /* synthetic */ boolean m24948i() {
        return this.f21592g;
    }

    /* JADX INFO: renamed from: j */
    final /* synthetic */ InterfaceC4929w0 m24949j() {
        return this.f21594i;
    }

    /* JADX INFO: renamed from: k */
    final /* synthetic */ void m24950k(InterfaceC4929w0 interfaceC4929w0) {
        this.f21594i = interfaceC4929w0;
    }

    /* JADX INFO: renamed from: p */
    public final C6574a m24951p() {
        return this.f21589d;
    }

    /* JADX INFO: renamed from: q */
    protected final InterfaceC4929w0 m24952q(Context context, boolean z8) {
        try {
            return AbstractBinderC4920v0.asInterface(DynamiteModule.m23481d(context, z8 ? DynamiteModule.f20894e : DynamiteModule.f20892c, ModuleDescriptor.MODULE_ID).m23489c("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.C4488a e9) {
            m24946g(e9, true, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m24953r(InterfaceC6627A interfaceC6627A) {
        AbstractC3261n.m14643j(interfaceC6627A);
        List list = this.f21590e;
        synchronized (list) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                try {
                    if (interfaceC6627A.equals(((Pair) list.get(i8)).first)) {
                        Log.w(this.f21586a, "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            BinderC4822k1 binderC4822k1 = new BinderC4822k1(interfaceC6627A);
            list.add(new Pair(interfaceC6627A, binderC4822k1));
            if (this.f21594i != null) {
                try {
                    this.f21594i.registerOnMeasurementEventListener(binderC4822k1);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.f21586a, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            m24945f(new C4795h1(this, binderC4822k1));
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m24954s(String str, Bundle bundle) {
        m24933n(null, str, bundle, false, true, null);
    }

    /* JADX INFO: renamed from: t */
    public final void m24955t(String str, String str2, Bundle bundle) {
        m24933n(str, str2, bundle, true, true, null);
    }

    /* JADX INFO: renamed from: u */
    public final void m24956u(Bundle bundle) {
        m24945f(new C4622N0(this, bundle));
    }

    /* JADX INFO: renamed from: v */
    public final void m24957v(String str, String str2, Bundle bundle) {
        m24945f(new C4631O0(this, str, str2, bundle));
    }

    /* JADX INFO: renamed from: w */
    public final List m24958w(String str, String str2) {
        BinderC4902t0 binderC4902t0 = new BinderC4902t0();
        m24945f(new C4640P0(this, str, str2, binderC4902t0));
        List list = (List) BinderC4902t0.m24847d0(binderC4902t0.m24849c0(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* JADX INFO: renamed from: x */
    public final void m24959x(String str) {
        m24945f(new C4649Q0(this, str));
    }

    /* JADX INFO: renamed from: y */
    public final void m24960y(C4604L0 c4604l0, String str, String str2) {
        m24945f(new C4657R0(this, c4604l0, str, str2));
    }

    /* JADX INFO: renamed from: z */
    public final void m24961z(String str) {
        m24945f(new C4675T0(this, str));
    }
}
