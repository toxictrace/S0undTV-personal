package p141P5;

/* JADX INFO: renamed from: P5.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1987n extends AbstractC1983j {

    /* JADX INFO: renamed from: c */
    private final byte[] f8474c;

    /* JADX INFO: renamed from: d */
    private final int f8475d;

    /* JADX INFO: renamed from: e */
    private final int f8476e;

    /* JADX INFO: renamed from: f */
    private final int f8477f;

    /* JADX INFO: renamed from: g */
    private final int f8478g;

    public C1987n(byte[] bArr, int i8, int i9, int i10, int i11, int i12, int i13, boolean z8) {
        super(i12, i13);
        if (i10 + i12 > i8 || i11 + i13 > i9) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f8474c = bArr;
        this.f8475d = i8;
        this.f8476e = i9;
        this.f8477f = i10;
        this.f8478g = i11;
        if (z8) {
            m9437h(i12, i13);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m9437h(int i8, int i9) {
        byte[] bArr = this.f8474c;
        int i10 = (this.f8478g * this.f8475d) + this.f8477f;
        int i11 = 0;
        while (i11 < i9) {
            int i12 = (i8 / 2) + i10;
            int i13 = (i10 + i8) - 1;
            int i14 = i10;
            while (i14 < i12) {
                byte b9 = bArr[i14];
                bArr[i14] = bArr[i13];
                bArr[i13] = b9;
                i14++;
                i13--;
            }
            i11++;
            i10 += this.f8475d;
        }
    }

    @Override // p141P5.AbstractC1983j
    /* JADX INFO: renamed from: b */
    public byte[] mo9423b() {
        int iM9429d = m9429d();
        int iM9428a = m9428a();
        int i8 = this.f8475d;
        if (iM9429d == i8 && iM9428a == this.f8476e) {
            return this.f8474c;
        }
        int i9 = iM9429d * iM9428a;
        byte[] bArr = new byte[i9];
        int i10 = (this.f8478g * i8) + this.f8477f;
        if (iM9429d == i8) {
            System.arraycopy(this.f8474c, i10, bArr, 0, i9);
            return bArr;
        }
        for (int i11 = 0; i11 < iM9428a; i11++) {
            System.arraycopy(this.f8474c, i10, bArr, i11 * iM9429d, iM9429d);
            i10 += this.f8475d;
        }
        return bArr;
    }

    @Override // p141P5.AbstractC1983j
    /* JADX INFO: renamed from: c */
    public byte[] mo9424c(int i8, byte[] bArr) {
        if (i8 < 0 || i8 >= m9428a()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i8);
        }
        int iM9429d = m9429d();
        if (bArr == null || bArr.length < iM9429d) {
            bArr = new byte[iM9429d];
        }
        System.arraycopy(this.f8474c, ((i8 + this.f8478g) * this.f8475d) + this.f8477f, bArr, 0, iM9429d);
        return bArr;
    }
}
