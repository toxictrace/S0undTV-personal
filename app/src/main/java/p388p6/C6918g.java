package p388p6;

/* JADX INFO: renamed from: p6.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6918g {

    /* JADX INFO: renamed from: c */
    private static final int[][] f29925c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* JADX INFO: renamed from: a */
    private final EnumC6917f f29926a;

    /* JADX INFO: renamed from: b */
    private final byte f29927b;

    private C6918g(int i8) {
        this.f29926a = EnumC6917f.m32833f((i8 >> 3) & 3);
        this.f29927b = (byte) (i8 & 7);
    }

    /* JADX INFO: renamed from: a */
    static C6918g m32835a(int i8, int i9) {
        C6918g c6918gM32836b = m32836b(i8, i9);
        return c6918gM32836b != null ? c6918gM32836b : m32836b(i8 ^ 21522, i9 ^ 21522);
    }

    /* JADX INFO: renamed from: b */
    private static C6918g m32836b(int i8, int i9) {
        int iM32837e;
        int i10 = Integer.MAX_VALUE;
        int i11 = 0;
        for (int[] iArr : f29925c) {
            int i12 = iArr[0];
            if (i12 == i8 || i12 == i9) {
                return new C6918g(iArr[1]);
            }
            int iM32837e2 = m32837e(i8, i12);
            if (iM32837e2 < i10) {
                i11 = iArr[1];
                i10 = iM32837e2;
            }
            if (i8 != i9 && (iM32837e = m32837e(i9, i12)) < i10) {
                i11 = iArr[1];
                i10 = iM32837e;
            }
        }
        if (i10 <= 3) {
            return new C6918g(i11);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    static int m32837e(int i8, int i9) {
        return Integer.bitCount(i8 ^ i9);
    }

    /* JADX INFO: renamed from: c */
    byte m32838c() {
        return this.f29927b;
    }

    /* JADX INFO: renamed from: d */
    EnumC6917f m32839d() {
        return this.f29926a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6918g)) {
            return false;
        }
        C6918g c6918g = (C6918g) obj;
        return this.f29926a == c6918g.f29926a && this.f29927b == c6918g.f29927b;
    }

    public int hashCode() {
        return (this.f29926a.ordinal() << 3) | this.f29927b;
    }
}
