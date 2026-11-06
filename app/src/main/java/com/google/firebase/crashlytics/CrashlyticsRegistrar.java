package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import p006A5.AbstractC0030h;
import p033D5.InterfaceC0350a;
import p060G5.C0731b;
import p060G5.InterfaceC0732c;
import p149Q4.C2178f;
import p176T4.InterfaceC2457a;
import p185U4.InterfaceC2546a;
import p185U4.InterfaceC2547b;
import p185U4.InterfaceC2548c;
import p194V4.C2610F;
import p194V4.C2614c;
import p194V4.C2629r;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;
import p221Y4.C2969g;
import p221Y4.InterfaceC2963a;
import p262c5.C4355i;
import p441v5.InterfaceC7497e;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a */
    private final C2610F f24244a = C2610F.m12312a(InterfaceC2546a.class, ExecutorService.class);

    /* JADX INFO: renamed from: b */
    private final C2610F f24245b = C2610F.m12312a(InterfaceC2547b.class, ExecutorService.class);

    /* JADX INFO: renamed from: c */
    private final C2610F f24246c = C2610F.m12312a(InterfaceC2548c.class, ExecutorService.class);

    static {
        C0731b.m3444a(InterfaceC0732c.a.CRASHLYTICS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public C5606a m27825b(InterfaceC2616e interfaceC2616e) {
        C4355i.m22784f(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C5606a c5606aM27828c = C5606a.m27828c((C2178f) interfaceC2616e.mo12314a(C2178f.class), (InterfaceC7497e) interfaceC2616e.mo12314a(InterfaceC7497e.class), interfaceC2616e.mo12322i(InterfaceC2963a.class), interfaceC2616e.mo12322i(InterfaceC2457a.class), interfaceC2616e.mo12322i(InterfaceC0350a.class), (ExecutorService) interfaceC2616e.mo12321h(this.f24244a), (ExecutorService) interfaceC2616e.mo12321h(this.f24245b), (ExecutorService) interfaceC2616e.mo12321h(this.f24246c));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            C2969g.m13753f().m13754b("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return c5606aM27828c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(C2614c.m12327e(C5606a.class).m12349g("fire-cls").m12345b(C2629r.m12396j(C2178f.class)).m12345b(C2629r.m12396j(InterfaceC7497e.class)).m12345b(C2629r.m12395i(this.f24244a)).m12345b(C2629r.m12395i(this.f24245b)).m12345b(C2629r.m12395i(this.f24246c)).m12345b(C2629r.m12392a(InterfaceC2963a.class)).m12345b(C2629r.m12392a(InterfaceC2457a.class)).m12345b(C2629r.m12392a(InterfaceC0350a.class)).m12348e(new InterfaceC2619h() { // from class: X4.f
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return this.f11916a.m27825b(interfaceC2616e);
            }
        }).m12347d().m12346c(), AbstractC0030h.m84b("fire-cls", "20.0.0"));
    }
}
