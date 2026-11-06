package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.B4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4518B4 extends C4554F4 {

    /* JADX INFO: renamed from: q */
    private final int f20916q;

    C4518B4(byte[] bArr, int i8, int i9) {
        super(bArr);
        AbstractC4563G4.m23678r(0, i9, bArr.length);
        this.f20916q = i9;
    }

    @Override // com.google.android.gms.internal.measurement.C4554F4, com.google.android.gms.internal.measurement.AbstractC4563G4
    /* JADX INFO: renamed from: b */
    public final byte mo23555b(int i8) {
        int i9 = this.f20916q;
        if (((i9 - (i8 + 1)) | i8) >= 0) {
            return this.f20952p[i8];
        }
        if (i8 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 11);
            sb.append("Index < 0: ");
            sb.append(i8);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i8).length() + 18 + String.valueOf(i9).length());
        sb2.append("Index > length: ");
        sb2.append(i8);
        sb2.append(", ");
        sb2.append(i9);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.measurement.C4554F4, com.google.android.gms.internal.measurement.AbstractC4563G4
    /* JADX INFO: renamed from: d */
    final byte mo23556d(int i8) {
        return this.f20952p[i8];
    }

    @Override // com.google.android.gms.internal.measurement.C4554F4, com.google.android.gms.internal.measurement.AbstractC4563G4
    /* JADX INFO: renamed from: e */
    public final int mo23557e() {
        return this.f20916q;
    }

    @Override // com.google.android.gms.internal.measurement.C4554F4
    /* JADX INFO: renamed from: u */
    protected final int mo23558u() {
        return 0;
    }
}
