package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C4860o3;
import java.util.Collections;
import java.util.Map;
import p358m4.EnumC6637K;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.c6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5181c6 {

    /* JADX INFO: renamed from: a */
    private final String f22241a;

    /* JADX INFO: renamed from: b */
    private final Map f22242b;

    /* JADX INFO: renamed from: c */
    private final EnumC6637K f22243c;

    /* JADX INFO: renamed from: d */
    private final C4860o3 f22244d;

    C5181c6(String str, Map map, EnumC6637K enumC6637K, C4860o3 c4860o3) {
        this.f22241a = str;
        this.f22242b = map;
        this.f22243c = enumC6637K;
        this.f22244d = c4860o3;
    }

    /* JADX INFO: renamed from: a */
    public final String m25443a() {
        return this.f22241a;
    }

    /* JADX INFO: renamed from: b */
    public final Map m25444b() {
        Map map = this.f22242b;
        return map == null ? Collections.EMPTY_MAP : map;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC6637K m25445c() {
        return this.f22243c;
    }

    /* JADX INFO: renamed from: d */
    public final C4860o3 m25446d() {
        return this.f22244d;
    }
}
