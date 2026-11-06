package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p006A5.AbstractC0030h;
import p149Q4.C2178f;
import p176T4.C2458b;
import p176T4.InterfaceC2457a;
import p194V4.C2614c;
import p194V4.C2629r;
import p194V4.InterfaceC2616e;
import p414s5.InterfaceC7249d;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC2457a lambda$getComponents$0(InterfaceC2616e interfaceC2616e) {
        return C2458b.m11559g((C2178f) interfaceC2616e.mo12314a(C2178f.class), (Context) interfaceC2616e.mo12314a(Context.class), (InterfaceC7249d) interfaceC2616e.mo12314a(InterfaceC7249d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<C2614c> getComponents() {
        return Arrays.asList(C2614c.m12327e(InterfaceC2457a.class).m12345b(C2629r.m12396j(C2178f.class)).m12345b(C2629r.m12396j(Context.class)).m12345b(C2629r.m12396j(InterfaceC7249d.class)).m12348e(C5583a.f24174a).m12347d().m12346c(), AbstractC0030h.m84b("fire-analytics", "23.0.0"));
    }
}
