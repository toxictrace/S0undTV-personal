package p401r1;

import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: r1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7095g {

    /* JADX INFO: renamed from: d */
    private static final long[] f30962d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a */
    private final byte[] f30963a = new byte[8];

    /* JADX INFO: renamed from: b */
    private int f30964b;

    /* JADX INFO: renamed from: c */
    private int f30965c;

    /* JADX INFO: renamed from: a */
    public static long m33486a(byte[] bArr, int i8, boolean z8) {
        long j8 = ((long) bArr[0]) & 255;
        if (z8) {
            j8 &= ~f30962d[i8 - 1];
        }
        for (int i9 = 1; i9 < i8; i9++) {
            j8 = (j8 << 8) | (((long) bArr[i9]) & 255);
        }
        return j8;
    }

    /* JADX INFO: renamed from: c */
    public static int m33487c(int i8) {
        int i9 = 0;
        while (true) {
            long[] jArr = f30962d;
            if (i9 >= jArr.length) {
                return -1;
            }
            if ((jArr[i9] & ((long) i8)) != 0) {
                return i9 + 1;
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m33488b() {
        return this.f30965c;
    }

    /* JADX INFO: renamed from: d */
    public long m33489d(InterfaceC3033t interfaceC3033t, boolean z8, boolean z9, int i8) {
        if (this.f30964b == 0) {
            if (!interfaceC3033t.mo13827c(this.f30963a, 0, 1, z8)) {
                return -1L;
            }
            int iM33487c = m33487c(this.f30963a[0] & 255);
            this.f30965c = iM33487c;
            if (iM33487c == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f30964b = 1;
        }
        int i9 = this.f30965c;
        if (i9 > i8) {
            this.f30964b = 0;
            return -2L;
        }
        if (i9 != 1) {
            interfaceC3033t.readFully(this.f30963a, 1, i9 - 1);
        }
        this.f30964b = 0;
        return m33486a(this.f30963a, this.f30965c, z9);
    }

    /* JADX INFO: renamed from: e */
    public void m33490e() {
        this.f30964b = 0;
        this.f30965c = 0;
    }
}
