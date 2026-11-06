package p145Q0;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: renamed from: Q0.j0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2077j0 {

    /* JADX INFO: renamed from: Q0.j0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC2077j0 {

        /* JADX INFO: renamed from: a */
        private final Random f8898a;

        /* JADX INFO: renamed from: b */
        private final int[] f8899b;

        /* JADX INFO: renamed from: c */
        private final int[] f8900c;

        public a(int i8) {
            this(i8, new Random());
        }

        /* JADX INFO: renamed from: a */
        private static int[] m9962a(int i8, Random random) {
            int[] iArr = new int[i8];
            int i9 = 0;
            while (i9 < i8) {
                int i10 = i9 + 1;
                int iNextInt = random.nextInt(i10);
                iArr[i9] = iArr[iNextInt];
                iArr[iNextInt] = i9;
                i9 = i10;
            }
            return iArr;
        }

        @Override // p145Q0.InterfaceC2077j0
        /* JADX INFO: renamed from: b */
        public int mo9953b() {
            return this.f8899b.length;
        }

        @Override // p145Q0.InterfaceC2077j0
        /* JADX INFO: renamed from: c */
        public InterfaceC2077j0 mo9954c(int i8, int i9) {
            int i10 = i9 - i8;
            int[] iArr = new int[this.f8899b.length - i10];
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int[] iArr2 = this.f8899b;
                if (i11 >= iArr2.length) {
                    return new a(iArr, new Random(this.f8898a.nextLong()));
                }
                int i13 = iArr2[i11];
                if (i13 < i8 || i13 >= i9) {
                    int i14 = i11 - i12;
                    if (i13 >= i8) {
                        i13 -= i10;
                    }
                    iArr[i14] = i13;
                } else {
                    i12++;
                }
                i11++;
            }
        }

        @Override // p145Q0.InterfaceC2077j0
        /* JADX INFO: renamed from: d */
        public /* synthetic */ InterfaceC2077j0 mo9955d(int i8, int i9) {
            return AbstractC2075i0.m9951a(this, i8, i9);
        }

        @Override // p145Q0.InterfaceC2077j0
        /* JADX INFO: renamed from: e */
        public int mo9956e() {
            int[] iArr = this.f8899b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // p145Q0.InterfaceC2077j0
        /* JADX INFO: renamed from: f */
        public int mo9957f(int i8) {
            int i9 = this.f8900c[i8] - 1;
            if (i9 >= 0) {
                return this.f8899b[i9];
            }
            return -1;
        }

        @Override // p145Q0.InterfaceC2077j0
        /* JADX INFO: renamed from: g */
        public int mo9958g(int i8) {
            int i9 = this.f8900c[i8] + 1;
            int[] iArr = this.f8899b;
            if (i9 < iArr.length) {
                return iArr[i9];
            }
            return -1;
        }

        @Override // p145Q0.InterfaceC2077j0
        /* JADX INFO: renamed from: h */
        public InterfaceC2077j0 mo9959h(int i8, int i9) {
            int[] iArr = new int[i9];
            int[] iArr2 = new int[i9];
            int i10 = 0;
            int i11 = 0;
            while (i11 < i9) {
                iArr[i11] = this.f8898a.nextInt(this.f8899b.length + 1);
                int i12 = i11 + 1;
                int iNextInt = this.f8898a.nextInt(i12);
                iArr2[i11] = iArr2[iNextInt];
                iArr2[iNextInt] = i11 + i8;
                i11 = i12;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f8899b.length + i9];
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int[] iArr4 = this.f8899b;
                if (i10 >= iArr4.length + i9) {
                    return new a(iArr3, new Random(this.f8898a.nextLong()));
                }
                if (i13 >= i9 || i14 != iArr[i13]) {
                    int i15 = i14 + 1;
                    int i16 = iArr4[i14];
                    iArr3[i10] = i16;
                    if (i16 >= i8) {
                        iArr3[i10] = i16 + i9;
                    }
                    i14 = i15;
                } else {
                    iArr3[i10] = iArr2[i13];
                    i13++;
                }
                i10++;
            }
        }

        @Override // p145Q0.InterfaceC2077j0
        /* JADX INFO: renamed from: i */
        public int mo9960i() {
            int[] iArr = this.f8899b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // p145Q0.InterfaceC2077j0
        /* JADX INFO: renamed from: j */
        public InterfaceC2077j0 mo9961j() {
            return new a(0, new Random(this.f8898a.nextLong()));
        }

        private a(int i8, Random random) {
            this(m9962a(i8, random), random);
        }

        private a(int[] iArr, Random random) {
            this.f8899b = iArr;
            this.f8898a = random;
            this.f8900c = new int[iArr.length];
            for (int i8 = 0; i8 < iArr.length; i8++) {
                this.f8900c[iArr[i8]] = i8;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    int mo9953b();

    /* JADX INFO: renamed from: c */
    InterfaceC2077j0 mo9954c(int i8, int i9);

    /* JADX INFO: renamed from: d */
    InterfaceC2077j0 mo9955d(int i8, int i9);

    /* JADX INFO: renamed from: e */
    int mo9956e();

    /* JADX INFO: renamed from: f */
    int mo9957f(int i8);

    /* JADX INFO: renamed from: g */
    int mo9958g(int i8);

    /* JADX INFO: renamed from: h */
    InterfaceC2077j0 mo9959h(int i8, int i9);

    /* JADX INFO: renamed from: i */
    int mo9960i();

    /* JADX INFO: renamed from: j */
    InterfaceC2077j0 mo9961j();
}
