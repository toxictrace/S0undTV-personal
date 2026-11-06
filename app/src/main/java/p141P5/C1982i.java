package p141P5;

/* JADX INFO: renamed from: P5.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1982i extends AbstractC1983j {

    /* JADX INFO: renamed from: c */
    private final AbstractC1983j f8466c;

    public C1982i(AbstractC1983j abstractC1983j) {
        super(abstractC1983j.m9429d(), abstractC1983j.m9428a());
        this.f8466c = abstractC1983j;
    }

    @Override // p141P5.AbstractC1983j
    /* JADX INFO: renamed from: b */
    public byte[] mo9423b() {
        byte[] bArrMo9423b = this.f8466c.mo9423b();
        int iM9429d = m9429d() * m9428a();
        byte[] bArr = new byte[iM9429d];
        for (int i8 = 0; i8 < iM9429d; i8++) {
            bArr[i8] = (byte) (255 - (bArrMo9423b[i8] & 255));
        }
        return bArr;
    }

    @Override // p141P5.AbstractC1983j
    /* JADX INFO: renamed from: c */
    public byte[] mo9424c(int i8, byte[] bArr) {
        byte[] bArrMo9424c = this.f8466c.mo9424c(i8, bArr);
        int iM9429d = m9429d();
        for (int i9 = 0; i9 < iM9429d; i9++) {
            bArrMo9424c[i9] = (byte) (255 - (bArrMo9424c[i9] & 255));
        }
        return bArrMo9424c;
    }

    @Override // p141P5.AbstractC1983j
    /* JADX INFO: renamed from: e */
    public AbstractC1983j mo9425e() {
        return this.f8466c;
    }

    @Override // p141P5.AbstractC1983j
    /* JADX INFO: renamed from: f */
    public boolean mo9426f() {
        return this.f8466c.mo9426f();
    }

    @Override // p141P5.AbstractC1983j
    /* JADX INFO: renamed from: g */
    public AbstractC1983j mo9427g() {
        return new C1982i(this.f8466c.mo9427g());
    }
}
