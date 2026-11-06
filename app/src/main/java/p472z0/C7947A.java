package p472z0;

import java.nio.ByteBuffer;
import java.util.Arrays;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: z0.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7947A {

    /* JADX INFO: renamed from: a */
    private final int f35220a;

    /* JADX INFO: renamed from: b */
    private final int f35221b;

    /* JADX INFO: renamed from: c */
    private final float f35222c;

    /* JADX INFO: renamed from: d */
    private final float f35223d;

    /* JADX INFO: renamed from: e */
    private final float f35224e;

    /* JADX INFO: renamed from: f */
    private final int f35225f;

    /* JADX INFO: renamed from: g */
    private final int f35226g;

    /* JADX INFO: renamed from: h */
    private final int f35227h;

    /* JADX INFO: renamed from: i */
    private final b f35228i;

    /* JADX INFO: renamed from: j */
    private int f35229j;

    /* JADX INFO: renamed from: k */
    private int f35230k;

    /* JADX INFO: renamed from: l */
    private int f35231l;

    /* JADX INFO: renamed from: m */
    private int f35232m;

    /* JADX INFO: renamed from: n */
    private int f35233n;

    /* JADX INFO: renamed from: o */
    private int f35234o;

    /* JADX INFO: renamed from: p */
    private int f35235p;

    /* JADX INFO: renamed from: q */
    private double f35236q;

    /* JADX INFO: renamed from: z0.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a implements b {

        /* JADX INFO: renamed from: a */
        private final float[] f35237a;

        /* JADX INFO: renamed from: b */
        private float[] f35238b;

        /* JADX INFO: renamed from: c */
        private float[] f35239c;

        /* JADX INFO: renamed from: d */
        private float[] f35240d;

        /* JADX INFO: renamed from: e */
        private double f35241e;

        /* JADX INFO: renamed from: f */
        private double f35242f;

        /* JADX INFO: renamed from: g */
        private double f35243g;

        a() {
            this.f35237a = new float[C7947A.this.f35227h];
            this.f35238b = new float[C7947A.this.f35227h * C7947A.this.f35221b];
            this.f35239c = new float[C7947A.this.f35227h * C7947A.this.f35221b];
            this.f35240d = new float[C7947A.this.f35227h * C7947A.this.f35221b];
        }

        /* JADX INFO: renamed from: r */
        private float[] m37300r(float[] fArr, int i8, int i9) {
            int length = fArr.length / C7947A.this.f35221b;
            return i8 + i9 <= length ? fArr : Arrays.copyOf(fArr, (((length * 3) / 2) + i9) * C7947A.this.f35221b);
        }

        /* JADX INFO: renamed from: s */
        private int m37301s(float[] fArr, int i8, int i9, int i10) {
            int i11 = C7947A.this.f35221b * i8;
            double d9 = 1.0d;
            int i12 = 0;
            double d10 = 0.0d;
            int i13 = 255;
            int i14 = i9;
            while (i14 <= i10) {
                double dAbs = 0.0d;
                for (int i15 = 0; i15 < i14; i15++) {
                    dAbs += (double) Math.abs(fArr[i11 + i15] - fArr[(i11 + i14) + i15]);
                }
                int i16 = i11;
                double d11 = i14;
                if (((double) i12) * dAbs < d9 * d11) {
                    i12 = i14;
                    d9 = dAbs;
                }
                if (((double) i13) * dAbs > d11 * d10) {
                    i13 = i14;
                    d10 = dAbs;
                }
                i14++;
                i11 = i16;
            }
            this.f35241e = d9 / ((double) i12);
            this.f35242f = d10 / ((double) i13);
            return i12;
        }

        /* JADX INFO: renamed from: w */
        private float m37302w(float[] fArr, int i8, long j8, long j9) {
            float f9 = fArr[i8];
            float f10 = fArr[i8 + C7947A.this.f35221b];
            long j10 = ((long) C7947A.this.f35233n) * j8;
            long j11 = ((long) C7947A.this.f35232m) * j9;
            long j12 = ((long) (C7947A.this.f35232m + 1)) * j9;
            long j13 = j12 - j10;
            long j14 = j12 - j11;
            return ((j13 * f9) + ((j14 - j13) * f10)) / j14;
        }

        /* JADX INFO: renamed from: x */
        private void m37303x(int i8, int i9, float[] fArr, int i10, float[] fArr2, int i11, float[] fArr3, int i12) {
            for (int i13 = 0; i13 < i9; i13++) {
                int i14 = (i10 * i9) + i13;
                int i15 = (i12 * i9) + i13;
                int i16 = (i11 * i9) + i13;
                for (int i17 = 0; i17 < i8; i17++) {
                    fArr[i14] = ((fArr2[i16] * (i8 - i17)) + (fArr3[i15] * i17)) / i8;
                    i14 += i9;
                    i16 += i9;
                    i15 += i9;
                }
            }
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: a */
        public int mo37304a(int i8, int i9, int i10) {
            return m37301s(this.f35237a, i8, i9, i10);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: b */
        public void mo37305b(int i8, long j8, long j9) {
            int i9 = 0;
            while (i9 < C7947A.this.f35221b) {
                long j10 = j8;
                this.f35239c[(C7947A.this.f35230k * C7947A.this.f35221b) + i9] = m37302w(this.f35240d, (C7947A.this.f35221b * i8) + i9, j10, j9);
                i9++;
                j8 = j10;
            }
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: c */
        public void mo37306c(int i8, int i9) {
            for (int i10 = 0; i10 < C7947A.this.f35221b * i9; i10++) {
                this.f35238b[i8 + i10] = 0.0f;
            }
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: d */
        public void mo37307d(int i8, int i9) {
            int i10 = C7947A.this.f35227h / i9;
            int i11 = C7947A.this.f35221b * i9;
            int i12 = i8 * C7947A.this.f35221b;
            for (int i13 = 0; i13 < i10; i13++) {
                double d9 = 0.0d;
                for (int i14 = 0; i14 < i11; i14++) {
                    d9 += (double) this.f35238b[(i13 * i11) + i12 + i14];
                }
                this.f35237a[i13] = (float) (d9 / ((double) i11));
            }
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: e */
        public int mo37308e(int i8, int i9, int i10) {
            return m37301s(this.f35238b, i8, i9, i10);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: f */
        public void mo37309f() {
            this.f35243g = this.f35241e;
        }

        @Override // p472z0.C7947A.b
        public void flush() {
            this.f35243g = 0.0d;
            this.f35241e = 0.0d;
            this.f35242f = 0.0d;
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: i */
        public void mo37312i(int i8) {
            this.f35239c = m37300r(this.f35239c, C7947A.this.f35230k, i8);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: j */
        public boolean mo37313j() {
            if (this.f35241e == 0.0d || C7947A.this.f35235p == 0) {
                return false;
            }
            double d9 = this.f35242f;
            double d10 = this.f35241e;
            return d9 <= d10 * 3.0d && d10 * 2.0d > this.f35243g * 3.0d;
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: l */
        public void mo37315l(int i8, int i9, int i10, int i11, int i12) {
            float[] fArr = this.f35239c;
            float[] fArr2 = this.f35238b;
            m37303x(i8, i9, fArr, i10, fArr2, i11, fArr2, i12);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: m */
        public void mo37316m(ByteBuffer byteBuffer, int i8) {
            byteBuffer.asFloatBuffer().get(this.f35238b, C7947A.this.f35229j * C7947A.this.f35221b, i8 / mo37318o());
            byteBuffer.position(byteBuffer.position() + i8);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: n */
        public void mo37317n(int i8) {
            this.f35240d = m37300r(this.f35240d, C7947A.this.f35231l, i8);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: o */
        public int mo37318o() {
            return 4;
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: p */
        public void mo37319p(int i8) {
            this.f35238b = m37300r(this.f35238b, C7947A.this.f35229j, i8);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: q */
        public void mo37320q(ByteBuffer byteBuffer, int i8) {
            byteBuffer.asFloatBuffer().put(this.f35239c, 0, C7947A.this.f35221b * i8);
            byteBuffer.position(byteBuffer.position() + (i8 * mo37318o() * C7947A.this.f35221b));
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public float[] mo37310g() {
            return this.f35238b;
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public float[] mo37311h() {
            return this.f35239c;
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public float[] mo37314k() {
            return this.f35240d;
        }
    }

    /* JADX INFO: renamed from: z0.A$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface b {
        /* JADX INFO: renamed from: a */
        int mo37304a(int i8, int i9, int i10);

        /* JADX INFO: renamed from: b */
        void mo37305b(int i8, long j8, long j9);

        /* JADX INFO: renamed from: c */
        void mo37306c(int i8, int i9);

        /* JADX INFO: renamed from: d */
        void mo37307d(int i8, int i9);

        /* JADX INFO: renamed from: e */
        int mo37308e(int i8, int i9, int i10);

        /* JADX INFO: renamed from: f */
        void mo37309f();

        void flush();

        /* JADX INFO: renamed from: g */
        Object mo37310g();

        /* JADX INFO: renamed from: h */
        Object mo37311h();

        /* JADX INFO: renamed from: i */
        void mo37312i(int i8);

        /* JADX INFO: renamed from: j */
        boolean mo37313j();

        /* JADX INFO: renamed from: k */
        Object mo37314k();

        /* JADX INFO: renamed from: l */
        void mo37315l(int i8, int i9, int i10, int i11, int i12);

        /* JADX INFO: renamed from: m */
        void mo37316m(ByteBuffer byteBuffer, int i8);

        /* JADX INFO: renamed from: n */
        void mo37317n(int i8);

        /* JADX INFO: renamed from: o */
        int mo37318o();

        /* JADX INFO: renamed from: p */
        void mo37319p(int i8);

        /* JADX INFO: renamed from: q */
        void mo37320q(ByteBuffer byteBuffer, int i8);
    }

    /* JADX INFO: renamed from: z0.A$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class c implements b {

        /* JADX INFO: renamed from: a */
        private final short[] f35245a;

        /* JADX INFO: renamed from: b */
        private short[] f35246b;

        /* JADX INFO: renamed from: c */
        private short[] f35247c;

        /* JADX INFO: renamed from: d */
        private short[] f35248d;

        /* JADX INFO: renamed from: e */
        private int f35249e;

        /* JADX INFO: renamed from: f */
        private int f35250f;

        /* JADX INFO: renamed from: g */
        private int f35251g;

        c() {
            this.f35245a = new short[C7947A.this.f35227h];
            this.f35246b = new short[C7947A.this.f35227h * C7947A.this.f35221b];
            this.f35247c = new short[C7947A.this.f35227h * C7947A.this.f35221b];
            this.f35248d = new short[C7947A.this.f35227h * C7947A.this.f35221b];
        }

        /* JADX INFO: renamed from: r */
        private short[] m37324r(short[] sArr, int i8, int i9) {
            int length = sArr.length / C7947A.this.f35221b;
            return i8 + i9 <= length ? sArr : Arrays.copyOf(sArr, (((length * 3) / 2) + i9) * C7947A.this.f35221b);
        }

        /* JADX INFO: renamed from: s */
        private int m37325s(short[] sArr, int i8, int i9, int i10) {
            int i11 = i8 * C7947A.this.f35221b;
            int i12 = 255;
            int i13 = 1;
            int i14 = 0;
            int i15 = 0;
            while (i9 <= i10) {
                int iAbs = 0;
                for (int i16 = 0; i16 < i9; i16++) {
                    iAbs += Math.abs(sArr[i11 + i16] - sArr[(i11 + i9) + i16]);
                }
                if (iAbs * i14 < i13 * i9) {
                    i14 = i9;
                    i13 = iAbs;
                }
                if (iAbs * i12 > i15 * i9) {
                    i12 = i9;
                    i15 = iAbs;
                }
                i9++;
            }
            this.f35249e = i13 / i14;
            this.f35250f = i15 / i12;
            return i14;
        }

        /* JADX INFO: renamed from: w */
        private short m37326w(short[] sArr, int i8, long j8, long j9) {
            short s8 = sArr[i8];
            short s9 = sArr[i8 + C7947A.this.f35221b];
            long j10 = ((long) C7947A.this.f35233n) * j8;
            long j11 = ((long) C7947A.this.f35232m) * j9;
            long j12 = ((long) (C7947A.this.f35232m + 1)) * j9;
            long j13 = j12 - j10;
            long j14 = j12 - j11;
            return (short) (((((long) s8) * j13) + ((j14 - j13) * ((long) s9))) / j14);
        }

        /* JADX INFO: renamed from: x */
        private void m37327x(int i8, int i9, short[] sArr, int i10, short[] sArr2, int i11, short[] sArr3, int i12) {
            for (int i13 = 0; i13 < i9; i13++) {
                int i14 = (i10 * i9) + i13;
                int i15 = (i12 * i9) + i13;
                int i16 = (i11 * i9) + i13;
                for (int i17 = 0; i17 < i8; i17++) {
                    sArr[i14] = (short) (((sArr2[i16] * (i8 - i17)) + (sArr3[i15] * i17)) / i8);
                    i14 += i9;
                    i16 += i9;
                    i15 += i9;
                }
            }
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: a */
        public int mo37304a(int i8, int i9, int i10) {
            return m37325s(this.f35245a, i8, i9, i10);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: b */
        public void mo37305b(int i8, long j8, long j9) {
            int i9 = 0;
            while (i9 < C7947A.this.f35221b) {
                long j10 = j8;
                this.f35247c[(C7947A.this.f35230k * C7947A.this.f35221b) + i9] = m37326w(this.f35248d, (C7947A.this.f35221b * i8) + i9, j10, j9);
                i9++;
                j8 = j10;
            }
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: c */
        public void mo37306c(int i8, int i9) {
            for (int i10 = 0; i10 < C7947A.this.f35221b * i9; i10++) {
                this.f35246b[i8 + i10] = 0;
            }
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: d */
        public void mo37307d(int i8, int i9) {
            short[] sArr = this.f35246b;
            int i10 = C7947A.this.f35227h / i9;
            int i11 = C7947A.this.f35221b * i9;
            int i12 = i8 * C7947A.this.f35221b;
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = 0;
                for (int i15 = 0; i15 < i11; i15++) {
                    i14 += sArr[(i13 * i11) + i12 + i15];
                }
                this.f35245a[i13] = (short) (i14 / i11);
            }
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: e */
        public int mo37308e(int i8, int i9, int i10) {
            return m37325s(this.f35246b, i8, i9, i10);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: f */
        public void mo37309f() {
            this.f35251g = this.f35249e;
        }

        @Override // p472z0.C7947A.b
        public void flush() {
            this.f35251g = 0;
            this.f35249e = 0;
            this.f35250f = 0;
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: i */
        public void mo37312i(int i8) {
            this.f35247c = m37324r(this.f35247c, C7947A.this.f35230k, i8);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: j */
        public boolean mo37313j() {
            if (this.f35249e == 0 || C7947A.this.f35235p == 0) {
                return false;
            }
            int i8 = this.f35250f;
            int i9 = this.f35249e;
            return i8 <= i9 * 3 && i9 * 2 > this.f35251g * 3;
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: l */
        public void mo37315l(int i8, int i9, int i10, int i11, int i12) {
            short[] sArr = this.f35247c;
            short[] sArr2 = this.f35246b;
            m37327x(i8, i9, sArr, i10, sArr2, i11, sArr2, i12);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: m */
        public void mo37316m(ByteBuffer byteBuffer, int i8) {
            byteBuffer.asShortBuffer().get(this.f35246b, C7947A.this.f35229j * C7947A.this.f35221b, i8 / 2);
            byteBuffer.position(byteBuffer.position() + i8);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: n */
        public void mo37317n(int i8) {
            this.f35248d = m37324r(this.f35248d, C7947A.this.f35231l, i8);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: o */
        public int mo37318o() {
            return 2;
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: p */
        public void mo37319p(int i8) {
            this.f35246b = m37324r(this.f35246b, C7947A.this.f35229j, i8);
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: q */
        public void mo37320q(ByteBuffer byteBuffer, int i8) {
            byteBuffer.asShortBuffer().put(this.f35247c, 0, C7947A.this.f35221b * i8);
            byteBuffer.position(byteBuffer.position() + (i8 * mo37318o() * C7947A.this.f35221b));
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public short[] mo37310g() {
            return this.f35246b;
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public short[] mo37311h() {
            return this.f35247c;
        }

        @Override // p472z0.C7947A.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public short[] mo37314k() {
            return this.f35248d;
        }
    }

    public C7947A(int i8, int i9, float f9, float f10, int i10, boolean z8) {
        this.f35220a = i8;
        this.f35221b = i9;
        this.f35222c = f9;
        this.f35223d = f10;
        this.f35224e = i8 / i10;
        this.f35225f = i8 / 400;
        int i11 = i8 / 65;
        this.f35226g = i11;
        this.f35227h = i11 * 2;
        this.f35228i = z8 ? new a() : new c();
    }

    /* JADX INFO: renamed from: i */
    private void m37283i(float f9, int i8) {
        int i9;
        int i10;
        if (this.f35230k == i8) {
            return;
        }
        int i11 = this.f35220a;
        long j8 = (long) (i11 / f9);
        long j9 = i11;
        while (j8 != 0 && j9 != 0 && j8 % 2 == 0 && j9 % 2 == 0) {
            j8 /= 2;
            j9 /= 2;
        }
        m37289s(i8);
        int i12 = 0;
        while (true) {
            int i13 = this.f35231l;
            if (i12 >= i13 - 1) {
                m37291w(i13 - 1);
                return;
            }
            while (true) {
                i9 = this.f35232m;
                long j10 = ((long) (i9 + 1)) * j8;
                i10 = this.f35233n;
                if (j10 <= ((long) i10) * j9) {
                    break;
                }
                this.f35228i.mo37312i(1);
                this.f35228i.mo37305b(i12, j9, j8);
                this.f35233n++;
                this.f35230k++;
            }
            int i14 = i9 + 1;
            this.f35232m = i14;
            if (i14 == j9) {
                this.f35232m = 0;
                AbstractC1315o.m5667u(((long) i10) == j8);
                this.f35233n = 0;
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m37284j(double d9) {
        int iM37293y;
        int i8 = this.f35229j;
        if (i8 < this.f35227h) {
            return;
        }
        int i9 = 0;
        do {
            if (this.f35234o > 0) {
                iM37293y = m37285k(i9);
            } else {
                int iM37287m = m37287m(i9);
                iM37293y = d9 > 1.0d ? iM37287m + m37293y(i9, d9, iM37287m) : m37288r(i9, d9, iM37287m);
            }
            i9 += iM37293y;
        } while (this.f35227h + i9 <= i8);
        m37292x(i9);
    }

    /* JADX INFO: renamed from: k */
    private int m37285k(int i8) {
        int iMin = Math.min(this.f35227h, this.f35234o);
        m37286l(i8, iMin);
        this.f35234o -= iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: l */
    private void m37286l(int i8, int i9) {
        this.f35228i.mo37312i(i9);
        Object objMo37310g = this.f35228i.mo37310g();
        int i10 = i8 * this.f35221b;
        Object objMo37311h = this.f35228i.mo37311h();
        int i11 = this.f35230k;
        int i12 = this.f35221b;
        System.arraycopy(objMo37310g, i10, objMo37311h, i11 * i12, i12 * i9);
        this.f35230k += i9;
    }

    /* JADX INFO: renamed from: m */
    private int m37287m(int i8) {
        int iMo37304a;
        int i9 = this.f35220a;
        int i10 = i9 > 4000 ? i9 / 4000 : 1;
        if (this.f35221b == 1 && i10 == 1) {
            iMo37304a = this.f35228i.mo37308e(i8, this.f35225f, this.f35226g);
        } else {
            this.f35228i.mo37307d(i8, i10);
            int iMo37304a2 = this.f35228i.mo37304a(0, this.f35225f / i10, this.f35226g / i10);
            if (i10 != 1) {
                int i11 = iMo37304a2 * i10;
                int i12 = i10 * 4;
                int i13 = i11 - i12;
                int i14 = i11 + i12;
                int i15 = this.f35225f;
                if (i13 < i15) {
                    i13 = i15;
                }
                int i16 = this.f35226g;
                if (i14 > i16) {
                    i14 = i16;
                }
                if (this.f35221b == 1) {
                    iMo37304a = this.f35228i.mo37308e(i8, i13, i14);
                } else {
                    this.f35228i.mo37307d(i8, 1);
                    iMo37304a = this.f35228i.mo37304a(0, i13, i14);
                }
            } else {
                iMo37304a = iMo37304a2;
            }
        }
        int i17 = this.f35228i.mo37313j() ? this.f35235p : iMo37304a;
        this.f35228i.mo37309f();
        this.f35235p = iMo37304a;
        return i17;
    }

    /* JADX INFO: renamed from: r */
    private int m37288r(int i8, double d9, int i9) {
        int i10;
        if (d9 < 0.5d) {
            double d10 = ((((double) i9) * d9) / (1.0d - d9)) + this.f35236q;
            int iRound = (int) Math.round(d10);
            this.f35236q = d10 - ((double) iRound);
            i10 = iRound;
        } else {
            double d11 = ((((double) i9) * ((2.0d * d9) - 1.0d)) / (1.0d - d9)) + this.f35236q;
            int iRound2 = (int) Math.round(d11);
            this.f35234o = iRound2;
            this.f35236q = d11 - ((double) iRound2);
            i10 = i9;
        }
        int i11 = i9 + i10;
        this.f35228i.mo37312i(i11);
        Object objMo37310g = this.f35228i.mo37310g();
        int i12 = this.f35221b * i8;
        Object objMo37311h = this.f35228i.mo37311h();
        int i13 = this.f35230k;
        int i14 = this.f35221b;
        System.arraycopy(objMo37310g, i12, objMo37311h, i13 * i14, i14 * i9);
        this.f35228i.mo37315l(i10, this.f35221b, this.f35230k + i9, i8 + i9, i8);
        this.f35230k += i11;
        return i10;
    }

    /* JADX INFO: renamed from: s */
    private void m37289s(int i8) {
        int i9 = this.f35230k - i8;
        this.f35228i.mo37317n(i9);
        Object objMo37311h = this.f35228i.mo37311h();
        int i10 = this.f35221b * i8;
        Object objMo37314k = this.f35228i.mo37314k();
        int i11 = this.f35231l;
        int i12 = this.f35221b;
        System.arraycopy(objMo37311h, i10, objMo37314k, i11 * i12, i12 * i9);
        this.f35230k = i8;
        this.f35231l += i9;
    }

    /* JADX INFO: renamed from: t */
    private void m37290t() {
        int i8 = this.f35230k;
        float f9 = this.f35222c;
        float f10 = this.f35223d;
        double d9 = f9 / f10;
        float f11 = this.f35224e * f10;
        if (d9 > 1.0000100135803223d || d9 < 0.9999899864196777d) {
            m37284j(d9);
        } else {
            m37286l(0, this.f35229j);
            this.f35229j = 0;
        }
        if (f11 != 1.0f) {
            m37283i(f11, i8);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m37291w(int i8) {
        if (i8 == 0) {
            return;
        }
        System.arraycopy(this.f35228i.mo37314k(), this.f35221b * i8, this.f35228i.mo37314k(), 0, (this.f35231l - i8) * this.f35221b);
        this.f35231l -= i8;
    }

    /* JADX INFO: renamed from: x */
    private void m37292x(int i8) {
        int i9 = this.f35229j - i8;
        System.arraycopy(this.f35228i.mo37310g(), i8 * this.f35221b, this.f35228i.mo37310g(), 0, this.f35221b * i9);
        this.f35229j = i9;
    }

    /* JADX INFO: renamed from: y */
    private int m37293y(int i8, double d9, int i9) {
        int i10;
        if (d9 >= 2.0d) {
            double d10 = (((double) i9) / (d9 - 1.0d)) + this.f35236q;
            int iRound = (int) Math.round(d10);
            this.f35236q = d10 - ((double) iRound);
            i10 = iRound;
        } else {
            double d11 = ((((double) i9) * (2.0d - d9)) / (d9 - 1.0d)) + this.f35236q;
            int iRound2 = (int) Math.round(d11);
            this.f35234o = iRound2;
            this.f35236q = d11 - ((double) iRound2);
            i10 = i9;
        }
        this.f35228i.mo37312i(i10);
        this.f35228i.mo37315l(i10, this.f35221b, this.f35230k, i8, i8 + i9);
        this.f35230k += i10;
        return i10;
    }

    /* JADX INFO: renamed from: n */
    public void m37294n() {
        this.f35229j = 0;
        this.f35230k = 0;
        this.f35231l = 0;
        this.f35232m = 0;
        this.f35233n = 0;
        this.f35234o = 0;
        this.f35235p = 0;
        this.f35236q = 0.0d;
        this.f35228i.flush();
    }

    /* JADX INFO: renamed from: o */
    public void m37295o(ByteBuffer byteBuffer) {
        AbstractC1315o.m5667u(this.f35230k >= 0);
        int iMin = Math.min(byteBuffer.remaining() / (this.f35221b * this.f35228i.mo37318o()), this.f35230k);
        this.f35228i.mo37320q(byteBuffer, iMin);
        this.f35230k -= iMin;
        System.arraycopy(this.f35228i.mo37311h(), iMin * this.f35221b, this.f35228i.mo37311h(), 0, this.f35230k * this.f35221b);
    }

    /* JADX INFO: renamed from: p */
    public int m37296p() {
        AbstractC1315o.m5667u(this.f35230k >= 0);
        return this.f35230k * this.f35221b * this.f35228i.mo37318o();
    }

    /* JADX INFO: renamed from: q */
    public int m37297q() {
        return this.f35229j * this.f35221b * this.f35228i.mo37318o();
    }

    /* JADX INFO: renamed from: u */
    public void m37298u() {
        int i8 = this.f35229j;
        float f9 = this.f35222c;
        float f10 = this.f35223d;
        double d9 = f9 / f10;
        double d10 = this.f35224e * f10;
        int i9 = this.f35234o;
        int i10 = this.f35230k + ((int) ((((((((double) (i8 - i9)) / d9) + ((double) i9)) + this.f35236q) + ((double) this.f35231l)) / d10) + 0.5d));
        this.f35236q = 0.0d;
        this.f35228i.mo37319p((this.f35227h * 2) + i8);
        this.f35228i.mo37306c(i8 * this.f35221b, this.f35227h * 2);
        this.f35229j += this.f35227h * 2;
        m37290t();
        if (this.f35230k > i10) {
            this.f35230k = Math.max(i10, 0);
        }
        this.f35229j = 0;
        this.f35234o = 0;
        this.f35231l = 0;
    }

    /* JADX INFO: renamed from: v */
    public void m37299v(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int iMo37318o = iRemaining / (this.f35221b * this.f35228i.mo37318o());
        this.f35228i.mo37319p(iMo37318o);
        this.f35228i.mo37316m(byteBuffer, iRemaining);
        this.f35229j += iMo37318o;
        m37290t();
    }
}
