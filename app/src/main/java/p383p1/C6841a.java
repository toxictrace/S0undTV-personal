package p383p1;

import p010B0.C0118I;

/* JADX INFO: renamed from: p1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6841a extends AbstractC6842b {

    /* JADX INFO: renamed from: a */
    public final long f29765a;

    /* JADX INFO: renamed from: b */
    public final long f29766b;

    /* JADX INFO: renamed from: c */
    public final byte[] f29767c;

    private C6841a(long j8, byte[] bArr, long j9) {
        this.f29765a = j9;
        this.f29766b = j8;
        this.f29767c = bArr;
    }

    /* JADX INFO: renamed from: d */
    static C6841a m32690d(C0118I c0118i, int i8, long j8) {
        long jM161V = c0118i.m161V();
        int i9 = i8 - 4;
        byte[] bArr = new byte[i9];
        c0118i.m189x(bArr, 0, i9);
        return new C6841a(jM161V, bArr, j8);
    }

    @Override // p383p1.AbstractC6842b
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f29765a + ", identifier= " + this.f29766b + " }";
    }
}
