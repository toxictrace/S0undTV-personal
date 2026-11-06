package p212X4;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p176T4.InterfaceC2457a;
import p221Y4.C2969g;
import p230Z4.C3115c;
import p230Z4.C3116d;
import p230Z4.C3117e;
import p230Z4.C3118f;
import p230Z4.InterfaceC3113a;
import p240a5.C3280c;
import p240a5.InterfaceC3278a;
import p240a5.InterfaceC3279b;
import p432u5.InterfaceC7432a;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: X4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2863d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7432a f11910a;

    /* JADX INFO: renamed from: b */
    private volatile InterfaceC3113a f11911b;

    /* JADX INFO: renamed from: c */
    private volatile InterfaceC3279b f11912c;

    /* JADX INFO: renamed from: d */
    private final List f11913d;

    public C2863d(InterfaceC7432a interfaceC7432a) {
        this(interfaceC7432a, new C3280c(), new C3118f());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m13397a(C2863d c2863d, InterfaceC7433b interfaceC7433b) {
        c2863d.getClass();
        C2969g.m13753f().m13754b("AnalyticsConnector now available.");
        InterfaceC2457a interfaceC2457a = (InterfaceC2457a) interfaceC7433b.get();
        C3117e c3117e = new C3117e(interfaceC2457a);
        C2864e c2864e = new C2864e();
        if (m13401g(interfaceC2457a, c2864e) == null) {
            C2969g.m13753f().m13762k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        C2969g.m13753f().m13754b("Registered Firebase Analytics listener.");
        C3116d c3116d = new C3116d();
        C3115c c3115c = new C3115c(c3117e, 500, TimeUnit.MILLISECONDS);
        synchronized (c2863d) {
            try {
                Iterator it = c2863d.f11913d.iterator();
                while (it.hasNext()) {
                    c3116d.mo13395a((InterfaceC3278a) it.next());
                }
                c2864e.m13406d(c3116d);
                c2864e.m13407e(c3115c);
                c2863d.f11912c = c3116d;
                c2863d.f11911b = c3115c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m13399c(C2863d c2863d, InterfaceC3278a interfaceC3278a) {
        synchronized (c2863d) {
            try {
                if (c2863d.f11912c instanceof C3280c) {
                    c2863d.f11913d.add(interfaceC3278a);
                }
                c2863d.f11912c.mo13395a(interfaceC3278a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m13400f() {
        this.f11910a.mo12306a(new InterfaceC7432a.a() { // from class: X4.c
            @Override // p432u5.InterfaceC7432a.a
            /* JADX INFO: renamed from: a */
            public final void mo12300a(InterfaceC7433b interfaceC7433b) {
                C2863d.m13397a(this.f11909a, interfaceC7433b);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private static InterfaceC2457a.a m13401g(InterfaceC2457a interfaceC2457a, C2864e c2864e) {
        InterfaceC2457a.a aVarMo11552a = interfaceC2457a.mo11552a("clx", c2864e);
        if (aVarMo11552a != null) {
            return aVarMo11552a;
        }
        C2969g.m13753f().m13754b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        InterfaceC2457a.a aVarMo11552a2 = interfaceC2457a.mo11552a("crash", c2864e);
        if (aVarMo11552a2 != null) {
            C2969g.m13753f().m13762k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return aVarMo11552a2;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC3113a m13402d() {
        return new InterfaceC3113a() { // from class: X4.b
            @Override // p230Z4.InterfaceC3113a
            /* JADX INFO: renamed from: a */
            public final void mo13396a(String str, Bundle bundle) {
                this.f11908a.f11911b.mo13396a(str, bundle);
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC3279b m13403e() {
        return new InterfaceC3279b() { // from class: X4.a
            @Override // p240a5.InterfaceC3279b
            /* JADX INFO: renamed from: a */
            public final void mo13395a(InterfaceC3278a interfaceC3278a) {
                C2863d.m13399c(this.f11907a, interfaceC3278a);
            }
        };
    }

    public C2863d(InterfaceC7432a interfaceC7432a, InterfaceC3279b interfaceC3279b, InterfaceC3113a interfaceC3113a) {
        this.f11910a = interfaceC7432a;
        this.f11912c = interfaceC3279b;
        this.f11913d = new ArrayList();
        this.f11911b = interfaceC3113a;
        m13400f();
    }
}
