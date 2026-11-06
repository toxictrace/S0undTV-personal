package p226Z0;

/* JADX INFO: renamed from: Z0.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2998M {

    /* JADX INFO: renamed from: a */
    private static final String[] f12515a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b */
    private static final int[] f12516b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c */
    private static final int[] f12517c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d */
    private static final int[] f12518d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e */
    private static final int[] f12519e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f */
    private static final int[] f12520f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g */
    private static final int[] f12521g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: renamed from: Z0.M$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f12522a;

        /* JADX INFO: renamed from: b */
        public String f12523b;

        /* JADX INFO: renamed from: c */
        public int f12524c;

        /* JADX INFO: renamed from: d */
        public int f12525d;

        /* JADX INFO: renamed from: e */
        public int f12526e;

        /* JADX INFO: renamed from: f */
        public int f12527f;

        /* JADX INFO: renamed from: g */
        public int f12528g;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public boolean m13864a(int i8) {
            int i9;
            int i10;
            int i11;
            int i12;
            if (!AbstractC2998M.m13862l(i8) || (i9 = (i8 >>> 19) & 3) == 1 || (i10 = (i8 >>> 17) & 3) == 0 || (i11 = (i8 >>> 12) & 15) == 0 || i11 == 15 || (i12 = (i8 >>> 10) & 3) == 3) {
                return false;
            }
            this.f12522a = i9;
            this.f12523b = AbstractC2998M.f12515a[3 - i10];
            int i13 = AbstractC2998M.f12516b[i12];
            this.f12525d = i13;
            if (i9 == 2) {
                this.f12525d = i13 / 2;
            } else if (i9 == 0) {
                this.f12525d = i13 / 4;
            }
            int i14 = (i8 >>> 9) & 1;
            this.f12528g = AbstractC2998M.m13861k(i9, i10);
            if (i10 == 3) {
                int i15 = i9 == 3 ? AbstractC2998M.f12517c[i11 - 1] : AbstractC2998M.f12518d[i11 - 1];
                this.f12527f = i15;
                this.f12524c = (((i15 * 12) / this.f12525d) + i14) * 4;
            } else {
                if (i9 == 3) {
                    int i16 = i10 == 2 ? AbstractC2998M.f12519e[i11 - 1] : AbstractC2998M.f12520f[i11 - 1];
                    this.f12527f = i16;
                    this.f12524c = ((i16 * 144) / this.f12525d) + i14;
                } else {
                    int i17 = AbstractC2998M.f12521g[i11 - 1];
                    this.f12527f = i17;
                    this.f12524c = (((i10 == 1 ? 72 : 144) * i17) / this.f12525d) + i14;
                }
            }
            this.f12526e = ((i8 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }

        public a(a aVar) {
            this.f12522a = aVar.f12522a;
            this.f12523b = aVar.f12523b;
            this.f12524c = aVar.f12524c;
            this.f12525d = aVar.f12525d;
            this.f12526e = aVar.f12526e;
            this.f12527f = aVar.f12527f;
            this.f12528g = aVar.f12528g;
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m13860j(int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        if (!m13862l(i8) || (i9 = (i8 >>> 19) & 3) == 1 || (i10 = (i8 >>> 17) & 3) == 0 || (i11 = (i8 >>> 12) & 15) == 0 || i11 == 15 || (i12 = (i8 >>> 10) & 3) == 3) {
            return -1;
        }
        int i14 = f12516b[i12];
        if (i9 == 2) {
            i14 /= 2;
        } else if (i9 == 0) {
            i14 /= 4;
        }
        int i15 = (i8 >>> 9) & 1;
        if (i10 == 3) {
            return ((((i9 == 3 ? f12517c[i11 - 1] : f12518d[i11 - 1]) * 12) / i14) + i15) * 4;
        }
        if (i9 == 3) {
            i13 = i10 == 2 ? f12519e[i11 - 1] : f12520f[i11 - 1];
        } else {
            i13 = f12521g[i11 - 1];
        }
        if (i9 == 3) {
            return ((i13 * 144) / i14) + i15;
        }
        return (((i10 == 1 ? 72 : 144) * i13) / i14) + i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static int m13861k(int i8, int i9) {
        if (i9 == 1) {
            return i8 == 3 ? 1152 : 576;
        }
        if (i9 == 2) {
            return 1152;
        }
        if (i9 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static boolean m13862l(int i8) {
        return (i8 & (-2097152)) == -2097152;
    }

    /* JADX INFO: renamed from: m */
    public static int m13863m(int i8) {
        int i9;
        int i10;
        if (!m13862l(i8) || (i9 = (i8 >>> 19) & 3) == 1 || (i10 = (i8 >>> 17) & 3) == 0) {
            return -1;
        }
        int i11 = (i8 >>> 12) & 15;
        int i12 = (i8 >>> 10) & 3;
        if (i11 == 0 || i11 == 15 || i12 == 3) {
            return -1;
        }
        return m13861k(i9, i10);
    }
}
