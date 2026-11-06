package p051F5;

/* JADX INFO: renamed from: F5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0521e {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m2590a(double d9) {
        long jDoubleToLongBits = Double.doubleToLongBits(d9);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }
}
