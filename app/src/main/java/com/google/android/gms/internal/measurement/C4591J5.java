package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.J5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4591J5 {

    /* JADX INFO: renamed from: c */
    private static final C4591J5 f20998c = new C4591J5();

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f20999d = 0;

    /* JADX INFO: renamed from: b */
    private final ConcurrentMap f21001b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private final InterfaceC4627N5 f21000a = new C4898s5();

    private C4591J5() {
    }

    /* JADX INFO: renamed from: a */
    public static C4591J5 m23727a() {
        return f20998c;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC4618M5 m23728b(Class cls) {
        AbstractC4808i5.m24642a(cls, "messageType");
        ConcurrentMap concurrentMap = this.f21001b;
        InterfaceC4618M5 interfaceC4618M5Mo23875a = (InterfaceC4618M5) concurrentMap.get(cls);
        if (interfaceC4618M5Mo23875a == null) {
            interfaceC4618M5Mo23875a = this.f21000a.mo23875a(cls);
            AbstractC4808i5.m24642a(cls, "messageType");
            InterfaceC4618M5 interfaceC4618M5 = (InterfaceC4618M5) concurrentMap.putIfAbsent(cls, interfaceC4618M5Mo23875a);
            if (interfaceC4618M5 != null) {
                return interfaceC4618M5;
            }
        }
        return interfaceC4618M5Mo23875a;
    }
}
