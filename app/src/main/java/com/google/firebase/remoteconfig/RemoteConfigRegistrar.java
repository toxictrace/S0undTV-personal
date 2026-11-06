package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.abt.component.C5581a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p006A5.AbstractC0030h;
import p033D5.InterfaceC0350a;
import p149Q4.C2178f;
import p176T4.InterfaceC2457a;
import p185U4.InterfaceC2547b;
import p194V4.C2610F;
import p194V4.C2614c;
import p194V4.C2629r;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;
import p441v5.InterfaceC7497e;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C5618c m27890a(C2610F c2610f, InterfaceC2616e interfaceC2616e) {
        return new C5618c((Context) interfaceC2616e.mo12314a(Context.class), (ScheduledExecutorService) interfaceC2616e.mo12321h(c2610f), (C2178f) interfaceC2616e.mo12314a(C2178f.class), (InterfaceC7497e) interfaceC2616e.mo12314a(InterfaceC7497e.class), ((C5581a) interfaceC2616e.mo12314a(C5581a.class)).m27783b("frc"), interfaceC2616e.mo12317d(InterfaceC2457a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C2614c> getComponents() {
        final C2610F c2610fM12312a = C2610F.m12312a(InterfaceC2547b.class, ScheduledExecutorService.class);
        return Arrays.asList(C2614c.m12328f(C5618c.class, InterfaceC0350a.class).m12349g(LIBRARY_NAME).m12345b(C2629r.m12396j(Context.class)).m12345b(C2629r.m12395i(c2610fM12312a)).m12345b(C2629r.m12396j(C2178f.class)).m12345b(C2629r.m12396j(InterfaceC7497e.class)).m12345b(C2629r.m12396j(C5581a.class)).m12345b(C2629r.m12394h(InterfaceC2457a.class)).m12348e(new InterfaceC2619h() { // from class: B5.p
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return RemoteConfigRegistrar.m27890a(c2610fM12312a, interfaceC2616e);
            }
        }).m12347d().m12346c(), AbstractC0030h.m84b(LIBRARY_NAME, "23.0.0"));
    }
}
