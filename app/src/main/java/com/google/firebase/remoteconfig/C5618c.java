package com.google.firebase.remoteconfig;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.util.C4473h;
import com.google.android.gms.common.util.InterfaceC4469d;
import com.google.android.gms.common.util.InterfaceC4470e;
import com.google.firebase.remoteconfig.C5618c;
import com.google.firebase.remoteconfig.internal.C5624f;
import com.google.firebase.remoteconfig.internal.C5625g;
import com.google.firebase.remoteconfig.internal.C5631m;
import com.google.firebase.remoteconfig.internal.C5633o;
import com.google.firebase.remoteconfig.internal.C5634p;
import com.google.firebase.remoteconfig.internal.C5638t;
import com.google.firebase.remoteconfig.internal.C5639u;
import com.google.firebase.remoteconfig.internal.C5640v;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p024C5.C0265a;
import p024C5.C0269e;
import p033D5.InterfaceC0350a;
import p042E5.InterfaceC0414f;
import p118N0.AbstractC1725j;
import p149Q4.C2178f;
import p158R4.C2265c;
import p176T4.InterfaceC2457a;
import p229Z3.ComponentCallbacks2C3088c;
import p386p4.AbstractC6898o;
import p432u5.InterfaceC7433b;
import p441v5.InterfaceC7497e;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5618c implements InterfaceC0350a {

    /* JADX INFO: renamed from: j */
    private static final InterfaceC4470e f24302j = C4473h.m23448d();

    /* JADX INFO: renamed from: k */
    private static final Random f24303k = new Random();

    /* JADX INFO: renamed from: l */
    private static final Map f24304l = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Map f24305a;

    /* JADX INFO: renamed from: b */
    private final Context f24306b;

    /* JADX INFO: renamed from: c */
    private final ScheduledExecutorService f24307c;

    /* JADX INFO: renamed from: d */
    private final C2178f f24308d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC7497e f24309e;

    /* JADX INFO: renamed from: f */
    private final C2265c f24310f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC7433b f24311g;

    /* JADX INFO: renamed from: h */
    private final String f24312h;

    /* JADX INFO: renamed from: i */
    private Map f24313i;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements ComponentCallbacks2C3088c.a {

        /* JADX INFO: renamed from: a */
        private static final AtomicReference f24314a = new AtomicReference();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static void m27927c(Context context) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference = f24314a;
            if (atomicReference.get() == null) {
                a aVar = new a();
                if (AbstractC1725j.m8233a(atomicReference, null, aVar)) {
                    ComponentCallbacks2C3088c.m14110c(application);
                    ComponentCallbacks2C3088c.m14109b().m14112a(aVar);
                }
            }
        }

        @Override // p229Z3.ComponentCallbacks2C3088c.a
        /* JADX INFO: renamed from: a */
        public void mo10315a(boolean z8) {
            C5618c.m27919q(z8);
        }
    }

    C5618c(Context context, ScheduledExecutorService scheduledExecutorService, C2178f c2178f, InterfaceC7497e interfaceC7497e, C2265c c2265c, InterfaceC7433b interfaceC7433b) {
        this(context, scheduledExecutorService, c2178f, interfaceC7497e, c2265c, interfaceC7433b, true);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC2457a m27910b() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    private C5624f m27912f(String str, String str2) {
        return C5624f.m27956h(this.f24307c, C5639u.m28079c(this.f24306b, String.format("%s_%s_%s_%s.json", "frc", this.f24312h, str, str2)));
    }

    /* JADX INFO: renamed from: j */
    private C5633o m27913j(C5624f c5624f, C5624f c5624f2) {
        return new C5633o(this.f24307c, c5624f, c5624f2);
    }

    /* JADX INFO: renamed from: k */
    private static C5640v m27914k(C2178f c2178f, String str, InterfaceC7433b interfaceC7433b) {
        if (m27918p(c2178f) && str.equals("firebase")) {
            return new C5640v(interfaceC7433b);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    private C0269e m27915m(C5624f c5624f, C5624f c5624f2) {
        return new C0269e(c5624f, C0265a.m1119a(c5624f, c5624f2), this.f24307c);
    }

    /* JADX INFO: renamed from: n */
    static C5638t m27916n(Context context, String str, String str2) {
        return new C5638t(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    /* JADX INFO: renamed from: o */
    private static boolean m27917o(C2178f c2178f, String str) {
        return str.equals("firebase") && m27918p(c2178f);
    }

    /* JADX INFO: renamed from: p */
    private static boolean m27918p(C2178f c2178f) {
        return c2178f.m10308m().equals("[DEFAULT]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static synchronized void m27919q(boolean z8) {
        Iterator it = f24304l.values().iterator();
        while (it.hasNext()) {
            ((C5616a) it.next()).m27907p(z8);
        }
    }

    @Override // p033D5.InterfaceC0350a
    /* JADX INFO: renamed from: a */
    public void mo1434a(String str, InterfaceC0414f interfaceC0414f) {
        m27921e(str).m27904k().m1128e(interfaceC0414f);
    }

    /* JADX INFO: renamed from: d */
    synchronized C5616a m27920d(C2178f c2178f, String str, InterfaceC7497e interfaceC7497e, C2265c c2265c, Executor executor, C5624f c5624f, C5624f c5624f2, C5624f c5624f3, C5631m c5631m, C5633o c5633o, C5638t c5638t, C0269e c0269e) throws Throwable {
        C5618c c5618c;
        String str2;
        try {
            try {
                if (this.f24305a.containsKey(str)) {
                    c5618c = this;
                    str2 = str;
                } else {
                    c5618c = this;
                    str2 = str;
                    C5616a c5616a = new C5616a(this.f24306b, c2178f, interfaceC7497e, m27917o(c2178f, str) ? c2265c : null, executor, c5624f, c5624f2, c5624f3, c5631m, c5633o, c5638t, m27925l(c2178f, interfaceC7497e, c5631m, c5624f2, this.f24306b, str, c5638t), c0269e);
                    c5616a.m27908q();
                    c5618c.f24305a.put(str2, c5616a);
                    f24304l.put(str2, c5616a);
                }
                return (C5616a) c5618c.f24305a.get(str2);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized C5616a m27921e(String str) throws Throwable {
        Throwable th;
        try {
            try {
                C5624f c5624fM27912f = m27912f(str, "fetch");
                C5624f c5624fM27912f2 = m27912f(str, "activate");
                C5624f c5624fM27912f3 = m27912f(str, "defaults");
                C5638t c5638tM27916n = m27916n(this.f24306b, this.f24312h, str);
                C5633o c5633oM27913j = m27913j(c5624fM27912f2, c5624fM27912f3);
                final C5640v c5640vM27914k = m27914k(this.f24308d, str, this.f24311g);
                if (c5640vM27914k != null) {
                    try {
                        c5633oM27913j.m28022b(new InterfaceC4469d() { // from class: B5.n
                            @Override // com.google.android.gms.common.util.InterfaceC4469d
                            public final void accept(Object obj, Object obj2) {
                                c5640vM27914k.m28084a((String) obj, (C5625g) obj2);
                            }
                        });
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                return m27920d(this.f24308d, str, this.f24309e, this.f24310f, this.f24307c, c5624fM27912f, c5624fM27912f2, c5624fM27912f3, m27923h(str, c5624fM27912f, c5638tM27916n), c5633oM27913j, c5638tM27916n, m27915m(c5624fM27912f2, c5624fM27912f3));
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: renamed from: g */
    C5616a m27922g() {
        return m27921e("firebase");
    }

    /* JADX INFO: renamed from: h */
    synchronized C5631m m27923h(String str, C5624f c5624f, C5638t c5638t) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new C5631m(this.f24309e, m27918p(this.f24308d) ? this.f24311g : new InterfaceC7433b() { // from class: B5.o
            @Override // p432u5.InterfaceC7433b
            public final Object get() {
                return C5618c.m27910b();
            }
        }, this.f24307c, f24302j, f24303k, c5624f, m27924i(this.f24308d.m10309n().m10322b(), str, c5638t), c5638t, this.f24313i);
    }

    /* JADX INFO: renamed from: i */
    ConfigFetchHttpClient m27924i(String str, String str2, C5638t c5638t) {
        return new ConfigFetchHttpClient(this.f24306b, this.f24308d.m10309n().m10323c(), str, str2, c5638t.m28058c(), c5638t.m28058c());
    }

    /* JADX INFO: renamed from: l */
    synchronized C5634p m27925l(C2178f c2178f, InterfaceC7497e interfaceC7497e, C5631m c5631m, C5624f c5624f, Context context, String str, C5638t c5638t) {
        return new C5634p(c2178f, interfaceC7497e, c5631m, c5624f, context, str, c5638t, this.f24307c);
    }

    protected C5618c(Context context, ScheduledExecutorService scheduledExecutorService, C2178f c2178f, InterfaceC7497e interfaceC7497e, C2265c c2265c, InterfaceC7433b interfaceC7433b, boolean z8) {
        this.f24305a = new HashMap();
        this.f24313i = new HashMap();
        this.f24306b = context;
        this.f24307c = scheduledExecutorService;
        this.f24308d = c2178f;
        this.f24309e = interfaceC7497e;
        this.f24310f = c2265c;
        this.f24311g = interfaceC7433b;
        this.f24312h = c2178f.m10309n().m10323c();
        a.m27927c(context);
        if (z8) {
            AbstractC6898o.m32789c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.remoteconfig.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f24301a.m27922g();
                }
            });
        }
    }
}
