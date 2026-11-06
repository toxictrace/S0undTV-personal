package p204W5;

import p141P5.AbstractC1975b;
import p141P5.AbstractC1983j;
import p141P5.C1986m;

/* JADX INFO: renamed from: W5.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2707k extends AbstractC1975b {

    /* JADX INFO: renamed from: d */
    private static final byte[] f11389d = new byte[0];

    /* JADX INFO: renamed from: b */
    private byte[] f11390b;

    /* JADX INFO: renamed from: c */
    private final int[] f11391c;

    public AbstractC2707k(AbstractC1983j abstractC1983j) {
        super(abstractC1983j);
        this.f11390b = f11389d;
        this.f11391c = new int[32];
    }

    /* JADX INFO: renamed from: g */
    private static int m12762g(int[] iArr) throws C1986m {
        int length = iArr.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            if (i12 > i8) {
                i10 = i11;
                i8 = i12;
            }
            if (i12 > i9) {
                i9 = i12;
            }
        }
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = i15 - i10;
            int i17 = iArr[i15] * i16 * i16;
            if (i17 > i14) {
                i13 = i15;
                i14 = i17;
            }
        }
        if (i10 <= i13) {
            int i18 = i10;
            i10 = i13;
            i13 = i18;
        }
        if (i10 - i13 <= length / 16) {
            throw C1986m.m9436a();
        }
        int i19 = i10 - 1;
        int i20 = -1;
        int i21 = i19;
        while (i19 > i13) {
            int i22 = i19 - i13;
            int i23 = i22 * i22 * (i10 - i19) * (i9 - iArr[i19]);
            if (i23 > i20) {
                i21 = i19;
                i20 = i23;
            }
            i19--;
        }
        return i21 << 3;
    }

    /* JADX INFO: renamed from: h */
    private void m12763h(int i8) {
        if (this.f11390b.length < i8) {
            this.f11390b = new byte[i8];
        }
        for (int i9 = 0; i9 < 32; i9++) {
            this.f11391c[i9] = 0;
        }
    }

    @Override // p141P5.AbstractC1975b
    /* JADX INFO: renamed from: b */
    public C2698b mo9406b() throws C1986m {
        AbstractC1983j abstractC1983jM9409e = m9409e();
        int iM9429d = abstractC1983jM9409e.m9429d();
        int iM9428a = abstractC1983jM9409e.m9428a();
        C2698b c2698b = new C2698b(iM9429d, iM9428a);
        m12763h(iM9429d);
        int[] iArr = this.f11391c;
        for (int i8 = 1; i8 < 5; i8++) {
            byte[] bArrMo9424c = abstractC1983jM9409e.mo9424c((iM9428a * i8) / 5, this.f11390b);
            int i9 = (iM9429d * 4) / 5;
            for (int i10 = iM9429d / 5; i10 < i9; i10++) {
                int i11 = (bArrMo9424c[i10] & 255) >> 3;
                iArr[i11] = iArr[i11] + 1;
            }
        }
        int iM12762g = m12762g(iArr);
        byte[] bArrMo9423b = abstractC1983jM9409e.mo9423b();
        for (int i12 = 0; i12 < iM9428a; i12++) {
            int i13 = i12 * iM9429d;
            for (int i14 = 0; i14 < iM9429d; i14++) {
                if ((bArrMo9423b[i13 + i14] & 255) < iM12762g) {
                    c2698b.m12710u(i14, i12);
                }
            }
        }
        return c2698b;
    }

    @Override // p141P5.AbstractC1975b
    /* JADX INFO: renamed from: c */
    public C2697a mo9407c(int i8, C2697a c2697a) throws C1986m {
        AbstractC1983j abstractC1983jM9409e = m9409e();
        int iM9429d = abstractC1983jM9409e.m9429d();
        if (c2697a == null || c2697a.m12687o() < iM9429d) {
            c2697a = new C2697a(iM9429d);
        } else {
            c2697a.m12681d();
        }
        m12763h(iM9429d);
        byte[] bArrMo9424c = abstractC1983jM9409e.mo9424c(i8, this.f11390b);
        int[] iArr = this.f11391c;
        for (int i9 = 0; i9 < iM9429d; i9++) {
            int i10 = (bArrMo9424c[i9] & 255) >> 3;
            iArr[i10] = iArr[i10] + 1;
        }
        int iM12762g = m12762g(iArr);
        if (iM9429d < 3) {
            for (int i11 = 0; i11 < iM9429d; i11++) {
                if ((bArrMo9424c[i11] & 255) < iM12762g) {
                    c2697a.m12691u(i11);
                }
            }
        } else {
            int i12 = bArrMo9424c[0] & 255;
            int i13 = bArrMo9424c[1] & 255;
            int i14 = 1;
            while (i14 < iM9429d - 1) {
                int i15 = i14 + 1;
                int i16 = bArrMo9424c[i15] & 255;
                if ((((i13 * 4) - i12) - i16) / 2 < iM12762g) {
                    c2697a.m12691u(i14);
                }
                i12 = i13;
                i14 = i15;
                i13 = i16;
            }
        }
        return c2697a;
    }
}
