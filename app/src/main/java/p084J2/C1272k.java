package p084J2;

/* JADX INFO: renamed from: J2.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1272k {

    /* JADX INFO: renamed from: a */
    private float f5079a;

    /* JADX INFO: renamed from: b */
    private int f5080b;

    /* JADX INFO: renamed from: a */
    public void m5490a(float f9) {
        float f10 = this.f5079a + f9;
        this.f5079a = f10;
        int i8 = this.f5080b + 1;
        this.f5080b = i8;
        if (i8 == Integer.MAX_VALUE) {
            this.f5079a = f10 / 2.0f;
            this.f5080b = i8 / 2;
        }
    }
}
