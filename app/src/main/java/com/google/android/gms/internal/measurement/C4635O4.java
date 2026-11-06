package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.O4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4635O4 {

    /* JADX INFO: renamed from: a */
    private final Object f21117a;

    /* JADX INFO: renamed from: b */
    private final int f21118b;

    C4635O4(Object obj, int i8) {
        this.f21117a = obj;
        this.f21118b = i8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4635O4)) {
            return false;
        }
        C4635O4 c4635o4 = (C4635O4) obj;
        return this.f21117a == c4635o4.f21117a && this.f21118b == c4635o4.f21118b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f21117a) * 65535) + this.f21118b;
    }
}
