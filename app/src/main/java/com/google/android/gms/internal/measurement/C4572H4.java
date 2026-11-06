package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.H4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4572H4 extends AbstractC4581I4 {

    /* JADX INFO: renamed from: b */
    private int f20968b;

    /* JADX INFO: renamed from: c */
    private int f20969c;

    /* JADX INFO: renamed from: d */
    private int f20970d;

    /* synthetic */ C4572H4(byte[] bArr, int i8, int i9, boolean z8, byte[] bArr2) {
        super(null);
        this.f20970d = Integer.MAX_VALUE;
        this.f20968b = 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m23682c(int i8) {
        int i9 = this.f20970d;
        this.f20970d = 0;
        int i10 = this.f20968b + this.f20969c;
        this.f20968b = i10;
        if (i10 <= 0) {
            this.f20969c = 0;
            return i9;
        }
        this.f20969c = i10;
        this.f20968b = 0;
        return i9;
    }
}
