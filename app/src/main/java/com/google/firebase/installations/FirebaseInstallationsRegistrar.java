package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p006A5.AbstractC0030h;
import p149Q4.C2178f;
import p185U4.InterfaceC2546a;
import p185U4.InterfaceC2547b;
import p194V4.C2610F;
import p194V4.C2614c;
import p194V4.C2629r;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;
import p203W4.AbstractC2694j;
import p423t5.AbstractC7342h;
import p423t5.InterfaceC7343i;
import p441v5.InterfaceC7497e;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC7497e m27837a(InterfaceC2616e interfaceC2616e) {
        return new C5609c((C2178f) interfaceC2616e.mo12314a(C2178f.class), interfaceC2616e.mo12317d(InterfaceC7343i.class), (ExecutorService) interfaceC2616e.mo12321h(C2610F.m12312a(InterfaceC2546a.class, ExecutorService.class)), AbstractC2694j.m12666b((Executor) interfaceC2616e.mo12321h(C2610F.m12312a(InterfaceC2547b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C2614c> getComponents() {
        return Arrays.asList(C2614c.m12327e(InterfaceC7497e.class).m12349g(LIBRARY_NAME).m12345b(C2629r.m12396j(C2178f.class)).m12345b(C2629r.m12394h(InterfaceC7343i.class)).m12345b(C2629r.m12395i(C2610F.m12312a(InterfaceC2546a.class, ExecutorService.class))).m12345b(C2629r.m12395i(C2610F.m12312a(InterfaceC2547b.class, Executor.class))).m12348e(new InterfaceC2619h() { // from class: v5.f
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return FirebaseInstallationsRegistrar.m27837a(interfaceC2616e);
            }
        }).m12346c(), AbstractC7342h.m34582a(), AbstractC0030h.m84b(LIBRARY_NAME, "18.0.0"));
    }
}
