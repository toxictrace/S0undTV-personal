package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;
import p239a4.AbstractC3261n;
import p292f4.BinderC6072b;
import p358m4.AbstractC6657o;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.S0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4666S0 extends AbstractRunnableC4813j1 {

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Context f21159r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ Bundle f21160s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ C4912u1 f21161t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C4666S0(C4912u1 c4912u1, Context context, Bundle bundle) {
        super(c4912u1, true);
        this.f21159r = context;
        this.f21160s = bundle;
        Objects.requireNonNull(c4912u1);
        this.f21161t = c4912u1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC4813j1
    /* JADX INFO: renamed from: a */
    public final void mo23847a() {
        try {
            Context context = this.f21159r;
            AbstractC3261n.m14643j(context);
            String strM32167a = AbstractC6657o.m32167a(context);
            AbstractC3261n.m14643j(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strM32167a)) {
                strM32167a = AbstractC6657o.m32167a(context);
            }
            Boolean boolM32169c = AbstractC6657o.m32169c("google_analytics_force_disable_updates", resources, strM32167a);
            C4912u1 c4912u1 = this.f21161t;
            c4912u1.m24950k(c4912u1.m24952q(context, boolM32169c == null || !boolM32169c.booleanValue()));
            if (c4912u1.m24949j() == null) {
                Log.w(c4912u1.m24947h(), "Failed to connect to measurement client.");
                return;
            }
            int iM23479a = DynamiteModule.m23479a(context, ModuleDescriptor.MODULE_ID);
            int iM23480b = DynamiteModule.m23480b(context, ModuleDescriptor.MODULE_ID);
            ((InterfaceC4929w0) AbstractC3261n.m14643j(c4912u1.m24949j())).initialize(BinderC6072b.m30588c0(context), new C4586J0(133005L, Math.max(iM23479a, iM23480b), Boolean.TRUE.equals(boolM32169c) || iM23480b < iM23479a, this.f21160s, AbstractC6657o.m32167a(context)), this.f21414n);
        } catch (Exception e9) {
            this.f21161t.m24946g(e9, true, false);
        }
    }
}
