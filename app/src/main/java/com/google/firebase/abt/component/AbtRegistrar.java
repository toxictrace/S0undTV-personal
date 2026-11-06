package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p006A5.AbstractC0030h;
import p176T4.InterfaceC2457a;
import p194V4.C2614c;
import p194V4.C2629r;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C5581a m27781a(InterfaceC2616e interfaceC2616e) {
        return new C5581a((Context) interfaceC2616e.mo12314a(Context.class), interfaceC2616e.mo12317d(InterfaceC2457a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C2614c> getComponents() {
        return Arrays.asList(C2614c.m12327e(C5581a.class).m12349g(LIBRARY_NAME).m12345b(C2629r.m12396j(Context.class)).m12345b(C2629r.m12394h(InterfaceC2457a.class)).m12348e(new InterfaceC2619h() { // from class: S4.a
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return AbtRegistrar.m27781a(interfaceC2616e);
            }
        }).m12346c(), AbstractC0030h.m84b(LIBRARY_NAME, "21.1.1"));
    }
}
