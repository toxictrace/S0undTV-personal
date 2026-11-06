package p141P5;

/* JADX INFO: renamed from: P5.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1983j {

    /* JADX INFO: renamed from: a */
    private final int f8467a;

    /* JADX INFO: renamed from: b */
    private final int f8468b;

    protected AbstractC1983j(int i8, int i9) {
        this.f8467a = i8;
        this.f8468b = i9;
    }

    /* JADX INFO: renamed from: a */
    public final int m9428a() {
        return this.f8468b;
    }

    /* JADX INFO: renamed from: b */
    public abstract byte[] mo9423b();

    /* JADX INFO: renamed from: c */
    public abstract byte[] mo9424c(int i8, byte[] bArr);

    /* JADX INFO: renamed from: d */
    public final int m9429d() {
        return this.f8467a;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC1983j mo9425e() {
        return new C1982i(this);
    }

    /* JADX INFO: renamed from: f */
    public boolean mo9426f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC1983j mo9427g() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        char c9;
        int i8 = this.f8467a;
        byte[] bArrMo9424c = new byte[i8];
        StringBuilder sb = new StringBuilder(this.f8468b * (i8 + 1));
        for (int i9 = 0; i9 < this.f8468b; i9++) {
            bArrMo9424c = mo9424c(i9, bArrMo9424c);
            for (int i10 = 0; i10 < this.f8467a; i10++) {
                int i11 = bArrMo9424c[i10] & 255;
                if (i11 < 64) {
                    c9 = '#';
                } else if (i11 < 128) {
                    c9 = '+';
                } else {
                    c9 = i11 < 192 ? '.' : ' ';
                }
                sb.append(c9);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
