package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4916u5 {

    /* JADX INFO: renamed from: a */
    private final C4907t5 f21596a;

    private C4916u5(EnumC4809i6 enumC4809i6, Object obj, EnumC4809i6 enumC4809i7, Object obj2) {
        this.f21596a = new C4907t5(enumC4809i6, "", enumC4809i7, "");
    }

    /* JADX INFO: renamed from: a */
    public static C4916u5 m24977a(EnumC4809i6 enumC4809i6, Object obj, EnumC4809i6 enumC4809i7, Object obj2) {
        return new C4916u5(enumC4809i6, "", enumC4809i7, "");
    }

    /* JADX INFO: renamed from: b */
    static void m24978b(AbstractC4608L4 abstractC4608L4, C4907t5 c4907t5, Object obj, Object obj2) {
        C4687U4.m24021c(abstractC4608L4, c4907t5.f21577a, 1, obj);
        C4687U4.m24021c(abstractC4608L4, c4907t5.f21579c, 2, obj2);
    }

    /* JADX INFO: renamed from: c */
    static int m24979c(C4907t5 c4907t5, Object obj, Object obj2) {
        return C4687U4.m24022d(c4907t5.f21577a, 1, obj) + C4687U4.m24022d(c4907t5.f21579c, 2, obj2);
    }

    /* JADX INFO: renamed from: d */
    public final int m24980d(int i8, Object obj, Object obj2) {
        C4907t5 c4907t5 = this.f21596a;
        int iM23771E = AbstractC4608L4.m23771E(i8 << 3);
        int iM24979c = m24979c(c4907t5, obj, obj2);
        return iM23771E + AbstractC4608L4.m23771E(iM24979c) + iM24979c;
    }

    /* JADX INFO: renamed from: e */
    final C4907t5 m24981e() {
        return this.f21596a;
    }
}
