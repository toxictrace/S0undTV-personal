package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.C4709X2;
import java.util.Map;
import p358m4.EnumC6637K;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5317t6 {

    /* JADX INFO: renamed from: a */
    private final long f22729a;

    /* JADX INFO: renamed from: b */
    private final C4709X2 f22730b;

    /* JADX INFO: renamed from: c */
    private final String f22731c;

    /* JADX INFO: renamed from: d */
    private final Map f22732d;

    /* JADX INFO: renamed from: e */
    private final EnumC6637K f22733e;

    /* JADX INFO: renamed from: f */
    private final long f22734f;

    /* JADX INFO: renamed from: g */
    private final long f22735g;

    /* JADX INFO: renamed from: h */
    private final long f22736h;

    /* JADX INFO: renamed from: i */
    private final int f22737i;

    /* synthetic */ C5317t6(long j8, C4709X2 c4709x2, String str, Map map, EnumC6637K enumC6637K, long j9, long j10, long j11, int i8, byte[] bArr) {
        this.f22729a = j8;
        this.f22730b = c4709x2;
        this.f22731c = str;
        this.f22732d = map;
        this.f22733e = enumC6637K;
        this.f22734f = j9;
        this.f22735g = j10;
        this.f22736h = j11;
        this.f22737i = i8;
    }

    /* JADX INFO: renamed from: a */
    public final C5181c6 m25708a() {
        return new C5181c6(this.f22731c, this.f22732d, this.f22733e, null);
    }

    /* JADX INFO: renamed from: b */
    public final C5143X5 m25709b() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f22732d.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        long j8 = this.f22729a;
        C4709X2 c4709x2 = this.f22730b;
        String str = this.f22731c;
        EnumC6637K enumC6637K = this.f22733e;
        return new C5143X5(j8, c4709x2.m24770e(), str, bundle, enumC6637K.m32160a(), this.f22735g, "");
    }

    /* JADX INFO: renamed from: c */
    public final long m25710c() {
        return this.f22729a;
    }

    /* JADX INFO: renamed from: d */
    public final C4709X2 m25711d() {
        return this.f22730b;
    }

    /* JADX INFO: renamed from: e */
    public final String m25712e() {
        return this.f22731c;
    }

    /* JADX INFO: renamed from: f */
    public final EnumC6637K m25713f() {
        return this.f22733e;
    }

    /* JADX INFO: renamed from: g */
    public final long m25714g() {
        return this.f22734f;
    }

    /* JADX INFO: renamed from: h */
    public final long m25715h() {
        return this.f22736h;
    }

    /* JADX INFO: renamed from: i */
    public final int m25716i() {
        return this.f22737i;
    }
}
