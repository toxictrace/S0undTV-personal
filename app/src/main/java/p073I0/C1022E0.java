package p073I0;

import java.math.RoundingMode;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p113M4.AbstractC1607c;
import p131O4.AbstractC1798h;
import p226Z0.AbstractC3035v;

/* JADX INFO: renamed from: I0.E0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1022E0 implements C1020D0.d {

    /* JADX INFO: renamed from: b */
    protected final int f4074b;

    /* JADX INFO: renamed from: c */
    protected final int f4075c;

    /* JADX INFO: renamed from: d */
    protected final int f4076d;

    /* JADX INFO: renamed from: e */
    protected final int f4077e;

    /* JADX INFO: renamed from: f */
    protected final int f4078f;

    /* JADX INFO: renamed from: g */
    public final int f4079g;

    /* JADX INFO: renamed from: h */
    public final int f4080h;

    /* JADX INFO: renamed from: i */
    protected final int f4081i;

    /* JADX INFO: renamed from: I0.E0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private int f4082a = 250000;

        /* JADX INFO: renamed from: b */
        private int f4083b = 750000;

        /* JADX INFO: renamed from: c */
        private int f4084c = -1;

        /* JADX INFO: renamed from: d */
        private int f4085d = 250000;

        /* JADX INFO: renamed from: e */
        private int f4086e = 50000000;

        /* JADX INFO: renamed from: f */
        private int f4087f = 2;

        /* JADX INFO: renamed from: g */
        private int f4088g = 4;

        /* JADX INFO: renamed from: h */
        private int f4089h = 500000;

        /* JADX INFO: renamed from: i */
        public C1022E0 m4531i() {
            return new C1022E0(this);
        }
    }

    protected C1022E0(a aVar) {
        this.f4074b = aVar.f4082a;
        this.f4075c = aVar.f4083b;
        this.f4076d = aVar.f4084c;
        this.f4077e = aVar.f4085d;
        this.f4078f = aVar.f4086e;
        this.f4079g = aVar.f4087f;
        this.f4080h = aVar.f4088g;
        this.f4081i = aVar.f4089h;
    }

    /* JADX INFO: renamed from: b */
    protected static int m4517b(int i8, int i9, int i10) {
        return AbstractC1798h.m8562e(((((long) i8) * ((long) i9)) * ((long) i10)) / 1000000);
    }

    /* JADX INFO: renamed from: d */
    private static int m4518d(int i8) {
        int iM14006b = AbstractC3035v.m14006b(i8);
        AbstractC1315o.m5667u(iM14006b != -2147483647);
        return iM14006b;
    }

    @Override // p073I0.C1020D0.d
    /* JADX INFO: renamed from: a */
    public int mo4481a(int i8, int i9, int i10, int i11, int i12, int i13, double d9) {
        return (((Math.max(i8, (int) (((double) m4519c(i8, i9, i10, i11, i12, i13)) * d9)) + i11) - 1) / i11) * i11;
    }

    /* JADX INFO: renamed from: c */
    protected int m4519c(int i8, int i9, int i10, int i11, int i12, int i13) {
        if (i10 == 0) {
            return m4522g(i8, i12, i11);
        }
        if (i10 == 1) {
            return m4520e(i9);
        }
        if (i10 == 2) {
            return m4521f(i9, i13);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: e */
    protected int m4520e(int i8) {
        return AbstractC1798h.m8562e((((long) this.f4078f) * ((long) m4518d(i8))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX INFO: renamed from: f */
    protected int m4521f(int i8, int i9) {
        int i10;
        int iM4518d;
        int i11 = this.f4077e;
        if (i8 != 5) {
            if (i8 == 8) {
                i10 = this.f4080h;
            }
            if (i9 != -1) {
                iM4518d = AbstractC1607c.m7531b(i9, 8, RoundingMode.CEILING);
            } else {
                iM4518d = m4518d(i8);
            }
            return AbstractC1798h.m8562e((((long) i11) * ((long) iM4518d)) / 1000000);
        }
        i10 = this.f4079g;
        i11 *= i10;
        if (i9 != -1) {
            iM4518d = AbstractC1607c.m7531b(i9, 8, RoundingMode.CEILING);
        } else {
            iM4518d = m4518d(i8);
        }
        return AbstractC1798h.m8562e((((long) i11) * ((long) iM4518d)) / 1000000);
    }

    /* JADX INFO: renamed from: g */
    protected int m4522g(int i8, int i9, int i10) {
        int i11 = this.f4076d;
        return i11 != -1 ? AbstractC0144e0.m417p(i8 * i11, m4517b(this.f4074b, i9, i10), m4517b(this.f4075c, i9, i10)) : m4517b(this.f4081i, i9, i10);
    }
}
