package p369n6;

/* JADX INFO: renamed from: n6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6735b {

    /* JADX INFO: renamed from: a */
    private final byte[] f29531a;

    /* JADX INFO: renamed from: b */
    private int f29532b = 0;

    C6735b(int i8) {
        this.f29531a = new byte[i8];
    }

    /* JADX INFO: renamed from: c */
    private void m32335c(int i8, boolean z8) {
        this.f29531a[i8] = z8 ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: renamed from: a */
    void m32336a(boolean z8, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.f29532b;
            this.f29532b = i10 + 1;
            m32335c(i10, z8);
        }
    }

    /* JADX INFO: renamed from: b */
    byte[] m32337b(int i8) {
        int length = this.f29531a.length * i8;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            bArr[i9] = this.f29531a[i9 / i8];
        }
        return bArr;
    }
}
