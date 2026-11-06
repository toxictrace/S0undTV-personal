package p010B0;

/* JADX INFO: renamed from: B0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0147g {

    /* JADX INFO: renamed from: b */
    private int f490b;

    /* JADX INFO: renamed from: c */
    private int f491c;

    /* JADX INFO: renamed from: d */
    private int f492d = 7;

    /* JADX INFO: renamed from: a */
    private int[] f489a = new int[8];

    /* JADX INFO: renamed from: c */
    private void m452c() {
        int[] iArr = this.f489a;
        int length = iArr.length;
        int i8 = this.f490b;
        int i9 = length - i8;
        int i10 = length << 1;
        int[] iArr2 = new int[i10];
        System.arraycopy(iArr, i8, iArr2, 0, i9);
        System.arraycopy(this.f489a, 0, iArr2, i9, this.f490b);
        this.f489a = iArr2;
        this.f490b = 0;
        this.f491c = length;
        this.f492d = i10 - 1;
    }

    /* JADX INFO: renamed from: a */
    public void m453a(int i8) {
        int[] iArr = this.f489a;
        int i9 = this.f491c;
        iArr[i9] = i8;
        int i10 = this.f492d & (i9 + 1);
        this.f491c = i10;
        if (i10 == this.f490b) {
            m452c();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m454b() {
        this.f491c = this.f490b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m455d() {
        return this.f490b == this.f491c;
    }

    /* JADX INFO: renamed from: e */
    public int m456e() {
        int i8 = this.f490b;
        if (i8 == this.f491c) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i9 = this.f489a[i8];
        this.f490b = (i8 + 1) & this.f492d;
        return i9;
    }
}
