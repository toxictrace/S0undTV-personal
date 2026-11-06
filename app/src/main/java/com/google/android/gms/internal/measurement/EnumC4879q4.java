package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4879q4 implements InterfaceC4763d5 {
    PURPOSE_RESTRICTION_NOT_ALLOWED(0),
    PURPOSE_RESTRICTION_REQUIRE_CONSENT(1),
    PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST(2),
    PURPOSE_RESTRICTION_UNDEFINED(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: n */
    private final int f21543n;

    EnumC4879q4(int i8) {
        this.f21543n = i8;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4763d5
    /* JADX INFO: renamed from: a */
    public final int mo24464a() {
        if (this != UNRECOGNIZED) {
            return this.f21543n;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f21543n);
    }
}
