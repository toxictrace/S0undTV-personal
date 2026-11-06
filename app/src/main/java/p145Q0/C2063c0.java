package p145Q0;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p046F0.C0453c;
import p046F0.C0459i;
import p086J4.AbstractC1315o;
import p181U0.C2506a;
import p181U0.InterfaceC2507b;
import p226Z0.InterfaceC3010Z;
import p463y0.InterfaceC7880o;

/* JADX INFO: renamed from: Q0.c0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2063c0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2507b f8795a;

    /* JADX INFO: renamed from: b */
    private final int f8796b;

    /* JADX INFO: renamed from: c */
    private final C0118I f8797c;

    /* JADX INFO: renamed from: d */
    private a f8798d;

    /* JADX INFO: renamed from: e */
    private a f8799e;

    /* JADX INFO: renamed from: f */
    private a f8800f;

    /* JADX INFO: renamed from: g */
    private long f8801g;

    /* JADX INFO: renamed from: Q0.c0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC2507b.a {

        /* JADX INFO: renamed from: a */
        public long f8802a;

        /* JADX INFO: renamed from: b */
        public long f8803b;

        /* JADX INFO: renamed from: c */
        public C2506a f8804c;

        /* JADX INFO: renamed from: d */
        public a f8805d;

        public a(long j8, int i8) {
            m9858d(j8, i8);
        }

        @Override // p181U0.InterfaceC2507b.a
        /* JADX INFO: renamed from: a */
        public C2506a mo9855a() {
            return (C2506a) AbstractC1315o.m5662p(this.f8804c);
        }

        /* JADX INFO: renamed from: b */
        public a m9856b() {
            this.f8804c = null;
            a aVar = this.f8805d;
            this.f8805d = null;
            return aVar;
        }

        /* JADX INFO: renamed from: c */
        public void m9857c(C2506a c2506a, a aVar) {
            this.f8804c = c2506a;
            this.f8805d = aVar;
        }

        /* JADX INFO: renamed from: d */
        public void m9858d(long j8, int i8) {
            AbstractC1315o.m5667u(this.f8804c == null);
            this.f8802a = j8;
            this.f8803b = j8 + ((long) i8);
        }

        /* JADX INFO: renamed from: e */
        public int m9859e(long j8) {
            return ((int) (j8 - this.f8802a)) + this.f8804c.f10686b;
        }

        @Override // p181U0.InterfaceC2507b.a
        public InterfaceC2507b.a next() {
            a aVar = this.f8805d;
            if (aVar == null || aVar.f8804c == null) {
                return null;
            }
            return aVar;
        }
    }

    public C2063c0(InterfaceC2507b interfaceC2507b) {
        this.f8795a = interfaceC2507b;
        int iMo11964e = interfaceC2507b.mo11964e();
        this.f8796b = iMo11964e;
        this.f8797c = new C0118I(32);
        a aVar = new a(0L, iMo11964e);
        this.f8798d = aVar;
        this.f8799e = aVar;
        this.f8800f = aVar;
    }

    /* JADX INFO: renamed from: a */
    private void m9838a(a aVar) {
        if (aVar.f8804c == null) {
            return;
        }
        this.f8795a.mo11963d(aVar);
        aVar.m9856b();
    }

    /* JADX INFO: renamed from: d */
    private static a m9839d(a aVar, long j8) {
        while (j8 >= aVar.f8803b) {
            aVar = aVar.f8805d;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: g */
    private void m9840g(int i8) {
        long j8 = this.f8801g + ((long) i8);
        this.f8801g = j8;
        a aVar = this.f8800f;
        if (j8 == aVar.f8803b) {
            this.f8800f = aVar.f8805d;
        }
    }

    /* JADX INFO: renamed from: h */
    private int m9841h(int i8) {
        a aVar = this.f8800f;
        if (aVar.f8804c == null) {
            aVar.m9857c(this.f8795a.mo11961b(), new a(this.f8800f.f8803b, this.f8796b));
        }
        return Math.min(i8, (int) (this.f8800f.f8803b - this.f8801g));
    }

    /* JADX INFO: renamed from: i */
    private static a m9842i(a aVar, long j8, ByteBuffer byteBuffer, int i8) {
        a aVarM9839d = m9839d(aVar, j8);
        while (i8 > 0) {
            int iMin = Math.min(i8, (int) (aVarM9839d.f8803b - j8));
            byteBuffer.put(aVarM9839d.f8804c.f10685a, aVarM9839d.m9859e(j8), iMin);
            i8 -= iMin;
            j8 += (long) iMin;
            if (j8 == aVarM9839d.f8803b) {
                aVarM9839d = aVarM9839d.f8805d;
            }
        }
        return aVarM9839d;
    }

    /* JADX INFO: renamed from: j */
    private static a m9843j(a aVar, long j8, byte[] bArr, int i8) {
        a aVarM9839d = m9839d(aVar, j8);
        int i9 = i8;
        while (i9 > 0) {
            int iMin = Math.min(i9, (int) (aVarM9839d.f8803b - j8));
            System.arraycopy(aVarM9839d.f8804c.f10685a, aVarM9839d.m9859e(j8), bArr, i8 - i9, iMin);
            i9 -= iMin;
            j8 += (long) iMin;
            if (j8 == aVarM9839d.f8803b) {
                aVarM9839d = aVarM9839d.f8805d;
            }
        }
        return aVarM9839d;
    }

    /* JADX INFO: renamed from: k */
    private static a m9844k(a aVar, C0459i c0459i, C2067e0.b bVar, C0118I c0118i) {
        long j8 = bVar.f8862b;
        int iM168b0 = 1;
        c0118i.m173e0(1);
        a aVarM9843j = m9843j(aVar, j8, c0118i.m175g(), 1);
        long j9 = j8 + 1;
        byte b9 = c0118i.m175g()[0];
        boolean z8 = (b9 & 128) != 0;
        int i8 = b9 & 127;
        C0453c c0453c = c0459i.f1840p;
        byte[] bArr = c0453c.f1827a;
        if (bArr == null) {
            c0453c.f1827a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarM9843j2 = m9843j(aVarM9843j, j9, c0453c.f1827a, i8);
        long j10 = j9 + ((long) i8);
        if (z8) {
            c0118i.m173e0(2);
            aVarM9843j2 = m9843j(aVarM9843j2, j10, c0118i.m175g(), 2);
            j10 += 2;
            iM168b0 = c0118i.m168b0();
        }
        int i9 = iM168b0;
        int[] iArr = c0453c.f1830d;
        if (iArr == null || iArr.length < i9) {
            iArr = new int[i9];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = c0453c.f1831e;
        if (iArr3 == null || iArr3.length < i9) {
            iArr3 = new int[i9];
        }
        int[] iArr4 = iArr3;
        if (z8) {
            int i10 = i9 * 6;
            c0118i.m173e0(i10);
            aVarM9843j2 = m9843j(aVarM9843j2, j10, c0118i.m175g(), i10);
            j10 += (long) i10;
            c0118i.m179i0(0);
            for (int i11 = 0; i11 < i9; i11++) {
                iArr2[i11] = c0118i.m168b0();
                iArr4[i11] = c0118i.m163X();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f8861a - ((int) (j10 - bVar.f8862b));
        }
        InterfaceC3010Z.a aVar2 = (InterfaceC3010Z.a) AbstractC0144e0.m396i(bVar.f8863c);
        c0453c.m2122c(i9, iArr2, iArr4, aVar2.f12552b, c0453c.f1827a, aVar2.f12551a, aVar2.f12553c, aVar2.f12554d);
        long j11 = bVar.f8862b;
        int i12 = (int) (j10 - j11);
        bVar.f8862b = j11 + ((long) i12);
        bVar.f8861a -= i12;
        return aVarM9843j2;
    }

    /* JADX INFO: renamed from: l */
    private static a m9845l(a aVar, C0459i c0459i, C2067e0.b bVar, C0118I c0118i) {
        if (c0459i.m2138y()) {
            aVar = m9844k(aVar, c0459i, bVar, c0118i);
        }
        if (!c0459i.m2113o()) {
            c0459i.m2136w(bVar.f8861a);
            return m9842i(aVar, bVar.f8862b, c0459i.f1841q, bVar.f8861a);
        }
        c0118i.m173e0(4);
        a aVarM9843j = m9843j(aVar, bVar.f8862b, c0118i.m175g(), 4);
        int iM163X = c0118i.m163X();
        bVar.f8862b += 4;
        bVar.f8861a -= 4;
        c0459i.m2136w(iM163X);
        a aVarM9842i = m9842i(aVarM9843j, bVar.f8862b, c0459i.f1841q, iM163X);
        bVar.f8862b += (long) iM163X;
        int i8 = bVar.f8861a - iM163X;
        bVar.f8861a = i8;
        c0459i.m2135A(i8);
        return m9842i(aVarM9842i, bVar.f8862b, c0459i.f1844t, bVar.f8861a);
    }

    /* JADX INFO: renamed from: b */
    public void m9846b(long j8) {
        a aVar;
        if (j8 == -1) {
            return;
        }
        while (true) {
            aVar = this.f8798d;
            if (j8 < aVar.f8803b) {
                break;
            }
            this.f8795a.mo11960a(aVar.f8804c);
            this.f8798d = this.f8798d.m9856b();
        }
        if (this.f8799e.f8802a < aVar.f8802a) {
            this.f8799e = aVar;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m9847c(long j8) {
        AbstractC1315o.m5650d(j8 <= this.f8801g);
        this.f8801g = j8;
        if (j8 != 0) {
            a aVar = this.f8798d;
            if (j8 != aVar.f8802a) {
                while (this.f8801g > aVar.f8803b) {
                    aVar = aVar.f8805d;
                }
                a aVar2 = (a) AbstractC1315o.m5662p(aVar.f8805d);
                m9838a(aVar2);
                a aVar3 = new a(aVar.f8803b, this.f8796b);
                aVar.f8805d = aVar3;
                if (this.f8801g == aVar.f8803b) {
                    aVar = aVar3;
                }
                this.f8800f = aVar;
                if (this.f8799e == aVar2) {
                    this.f8799e = aVar3;
                    return;
                }
                return;
            }
        }
        m9838a(this.f8798d);
        a aVar4 = new a(this.f8801g, this.f8796b);
        this.f8798d = aVar4;
        this.f8799e = aVar4;
        this.f8800f = aVar4;
    }

    /* JADX INFO: renamed from: e */
    public long m9848e() {
        return this.f8801g;
    }

    /* JADX INFO: renamed from: f */
    public void m9849f(C0459i c0459i, C2067e0.b bVar) {
        m9845l(this.f8799e, c0459i, bVar, this.f8797c);
    }

    /* JADX INFO: renamed from: m */
    public void m9850m(C0459i c0459i, C2067e0.b bVar) {
        this.f8799e = m9845l(this.f8799e, c0459i, bVar, this.f8797c);
    }

    /* JADX INFO: renamed from: n */
    public void m9851n() {
        m9838a(this.f8798d);
        this.f8798d.m9858d(0L, this.f8796b);
        a aVar = this.f8798d;
        this.f8799e = aVar;
        this.f8800f = aVar;
        this.f8801g = 0L;
        this.f8795a.mo11962c();
    }

    /* JADX INFO: renamed from: o */
    public void m9852o() {
        this.f8799e = this.f8798d;
    }

    /* JADX INFO: renamed from: p */
    public int m9853p(InterfaceC7880o interfaceC7880o, int i8, boolean z8) throws EOFException {
        int iM9841h = m9841h(i8);
        a aVar = this.f8800f;
        int i9 = interfaceC7880o.read(aVar.f8804c.f10685a, aVar.m9859e(this.f8801g), iM9841h);
        if (i9 != -1) {
            m9840g(i9);
            return i9;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: q */
    public void m9854q(C0118I c0118i, int i8) {
        while (i8 > 0) {
            int iM9841h = m9841h(i8);
            a aVar = this.f8800f;
            c0118i.m189x(aVar.f8804c.f10685a, aVar.m9859e(this.f8801g), iM9841h);
            i8 -= iM9841h;
            m9840g(iM9841h);
        }
    }
}
