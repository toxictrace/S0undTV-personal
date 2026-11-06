package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.C4458a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import java.util.Arrays;
import java.util.List;
import p006A5.AbstractC0030h;
import p058G3.InterfaceC0709i;
import p076I3.C1134u;
import p194V4.C2610F;
import p194V4.C2614c;
import p194V4.C2629r;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;
import p359m5.InterfaceC6669a;
import p359m5.InterfaceC6670b;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC0709i m27834a(InterfaceC2616e interfaceC2616e) {
        C1134u.m5074f((Context) interfaceC2616e.mo12314a(Context.class));
        return C1134u.m5072c().m5076g(C4458a.f20831g);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC0709i m27835b(InterfaceC2616e interfaceC2616e) {
        C1134u.m5074f((Context) interfaceC2616e.mo12314a(Context.class));
        return C1134u.m5072c().m5076g(C4458a.f20832h);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC0709i m27836c(InterfaceC2616e interfaceC2616e) {
        C1134u.m5074f((Context) interfaceC2616e.mo12314a(Context.class));
        return C1134u.m5072c().m5076g(C4458a.f20832h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C2614c> getComponents() {
        return Arrays.asList(C2614c.m12327e(InterfaceC0709i.class).m12349g(LIBRARY_NAME).m12345b(C2629r.m12396j(Context.class)).m12348e(new InterfaceC2619h() { // from class: m5.c
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return TransportRegistrar.m27836c(interfaceC2616e);
            }
        }).m12346c(), C2614c.m12325c(C2610F.m12312a(InterfaceC6669a.class, InterfaceC0709i.class)).m12345b(C2629r.m12396j(Context.class)).m12348e(new InterfaceC2619h() { // from class: m5.d
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return TransportRegistrar.m27835b(interfaceC2616e);
            }
        }).m12346c(), C2614c.m12325c(C2610F.m12312a(InterfaceC6670b.class, InterfaceC0709i.class)).m12345b(C2629r.m12396j(Context.class)).m12348e(new InterfaceC2619h() { // from class: m5.e
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return TransportRegistrar.m27834a(interfaceC2616e);
            }
        }).m12346c(), AbstractC0030h.m84b(LIBRARY_NAME, "19.0.0"));
    }
}
