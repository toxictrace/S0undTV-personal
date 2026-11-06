package com.google.firebase.crashlytics;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import p060G5.C0731b;
import p149Q4.C2178f;
import p212X4.C2863d;
import p221Y4.C2966d;
import p221Y4.C2968f;
import p221Y4.C2969g;
import p221Y4.C2974l;
import p252b5.AbstractC4295j;
import p252b5.C4255A;
import p252b5.C4261G;
import p252b5.C4266L;
import p252b5.C4282b;
import p252b5.C4292g;
import p252b5.C4299n;
import p262c5.C4355i;
import p303g5.C6205b;
import p313h5.C6276g;
import p332j5.C6489g;
import p386p4.InterfaceC6890g;
import p432u5.InterfaceC7432a;
import p441v5.InterfaceC7497e;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5606a {

    /* JADX INFO: renamed from: a */
    final C4255A f24247a;

    private C5606a(C4255A c4255a) {
        this.f24247a = c4255a;
    }

    /* JADX INFO: renamed from: b */
    public static C5606a m27827b() {
        C5606a c5606a = (C5606a) C2178f.m10297l().m10306j(C5606a.class);
        if (c5606a != null) {
            return c5606a;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    /* JADX INFO: renamed from: c */
    static C5606a m27828c(C2178f c2178f, InterfaceC7497e interfaceC7497e, InterfaceC7432a interfaceC7432a, InterfaceC7432a interfaceC7432a2, InterfaceC7432a interfaceC7432a3, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) {
        Context contextM10307k = c2178f.m10307k();
        String packageName = contextM10307k.getPackageName();
        C2969g.m13753f().m13758g("Initializing Firebase Crashlytics " + C4255A.m22353n() + " for " + packageName);
        C4355i c4355i = new C4355i(executorService, executorService2);
        C6276g c6276g = new C6276g(contextM10307k);
        C4261G c4261g = new C4261G(c2178f);
        C4266L c4266l = new C4266L(contextM10307k, packageName, interfaceC7497e, c4261g);
        C2966d c2966d = new C2966d(interfaceC7432a);
        C2863d c2863d = new C2863d(interfaceC7432a2);
        C4299n c4299n = new C4299n(c4261g, c6276g);
        C0731b.m3446e(c4299n);
        C4255A c4255a = new C4255A(c2178f, c4266l, c2966d, c4261g, c2863d.m13403e(), c2863d.m13402d(), c6276g, c4299n, new C2974l(interfaceC7432a3), c4355i);
        String strM10323c = c2178f.m10309n().m10323c();
        String strM22522m = AbstractC4295j.m22522m(contextM10307k);
        List<C4292g> listM22519j = AbstractC4295j.m22519j(contextM10307k);
        C2969g.m13753f().m13754b("Mapping file ID is: " + strM22522m);
        for (C4292g c4292g : listM22519j) {
            C2969g.m13753f().m13754b(String.format("Build id for %s on %s: %s", c4292g.m22499c(), c4292g.m22497a(), c4292g.m22498b()));
        }
        try {
            C4282b c4282bM22461a = C4282b.m22461a(contextM10307k, c4266l, strM10323c, strM22522m, listM22519j, new C2968f(contextM10307k));
            C2969g.m13753f().m13760i("Installer package name is: " + c4282bM22461a.f20019d);
            C6489g c6489gM31799l = C6489g.m31799l(contextM10307k, strM10323c, c4266l, new C6205b(), c4282bM22461a.f20021f, c4282bM22461a.f20022g, c6276g, c4261g);
            c6489gM31799l.m31807o(c4355i).mo32761d(executorService3, new InterfaceC6890g() { // from class: X4.g
                @Override // p386p4.InterfaceC6890g
                /* JADX INFO: renamed from: d */
                public final void mo13408d(Exception exc) {
                    C2969g.m13753f().m13757e("Error fetching settings.", exc);
                }
            });
            if (c4255a.m22361t(c4282bM22461a, c6489gM31799l)) {
                c4255a.m22356l(c6489gM31799l);
            }
            return new C5606a(c4255a);
        } catch (PackageManager.NameNotFoundException e9) {
            C2969g.m13753f().m13757e("Error retrieving app package info.", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m27829d(String str) {
        this.f24247a.m22357p(str);
    }

    /* JADX INFO: renamed from: e */
    public void m27830e(Throwable th) {
        if (th == null) {
            C2969g.m13753f().m13762k("A null value was passed to recordException. Ignoring.");
        } else {
            this.f24247a.m22358q(th, Collections.EMPTY_MAP);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m27831f(String str, int i8) {
        this.f24247a.m22362u(str, Integer.toString(i8));
    }

    /* JADX INFO: renamed from: g */
    public void m27832g(String str, String str2) {
        this.f24247a.m22362u(str, str2);
    }

    /* JADX INFO: renamed from: h */
    public void m27833h(String str) {
        this.f24247a.m22363v(str);
    }
}
