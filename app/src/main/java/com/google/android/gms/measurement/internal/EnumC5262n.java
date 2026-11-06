package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
enum EnumC5262n {
    UNSET('0'),
    REMOTE_DEFAULT('1'),
    REMOTE_DELEGATION('2'),
    MANIFEST('3'),
    INITIALIZATION('4'),
    API('5'),
    CHILD_ACCOUNT('6'),
    TCF('7'),
    REMOTE_ENFORCED_DEFAULT('8'),
    FAILSAFE('9');


    /* JADX INFO: renamed from: n */
    private final char f22560n;

    EnumC5262n(char c9) {
        this.f22560n = c9;
    }

    /* JADX INFO: renamed from: b */
    public static EnumC5262n m25564b(char c9) {
        for (EnumC5262n enumC5262n : values()) {
            if (enumC5262n.f22560n == c9) {
                return enumC5262n;
            }
        }
        return UNSET;
    }

    /* JADX INFO: renamed from: f */
    final /* synthetic */ char m25565f() {
        return this.f22560n;
    }
}
