package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4714Y extends AbstractC4767e0 {

    /* JADX INFO: renamed from: a */
    private String f21263a;

    /* JADX INFO: renamed from: b */
    private byte f21264b;

    /* JADX INFO: renamed from: c */
    private int f21265c;

    /* JADX INFO: renamed from: d */
    private int f21266d;

    C4714Y() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4767e0
    /* JADX INFO: renamed from: a */
    public final AbstractC4767e0 mo24076a(boolean z8) {
        this.f21264b = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4767e0
    /* JADX INFO: renamed from: b */
    public final AbstractC4785g0 mo24077b() {
        if (this.f21264b == 1 && this.f21263a != null && this.f21265c != 0 && this.f21266d != 0) {
            return new C4722Z(this.f21263a, false, this.f21265c, null, null, this.f21266d, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f21263a == null) {
            sb.append(" fileOwner");
        }
        if (this.f21264b == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if (this.f21265c == 0) {
            sb.append(" fileChecks");
        }
        if (this.f21266d == 0) {
            sb.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4767e0
    /* JADX INFO: renamed from: c */
    final AbstractC4767e0 mo24078c(int i8) {
        this.f21265c = i8;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4767e0
    /* JADX INFO: renamed from: d */
    public final AbstractC4767e0 mo24079d(int i8) {
        this.f21266d = 1;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC4767e0 m24080e(String str) {
        this.f21263a = "";
        return this;
    }
}
