package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5171b4 implements InterfaceC5357y6 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5347x4 f22215a;

    C5171b4(C5347x4 c5347x4) {
        Objects.requireNonNull(c5347x4);
        this.f22215a = c5347x4;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC5357y6
    /* JADX INFO: renamed from: a */
    public final void mo25430a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f22215a.m26032p("auto", "_err", bundle);
        } else {
            this.f22215a.m26046w("auto", "_err", bundle, str);
        }
    }
}
