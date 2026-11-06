package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC4645P5;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.K2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5050K2 implements InterfaceC4645P5 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f21936a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5085P2 f21937b;

    C5050K2(C5085P2 c5085p2, String str) {
        this.f21936a = str;
        Objects.requireNonNull(c5085p2);
        this.f21937b = c5085p2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4645P5
    /* JADX INFO: renamed from: a */
    public final String mo23929a(String str) {
        Map map = (Map) this.f21937b.m25343p().get(this.f21936a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
