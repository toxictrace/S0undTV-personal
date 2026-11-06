package p457x3;

/* JADX INFO: renamed from: x3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC7768d {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m36036a(int i8, int i9) {
        int i10 = i8 % i9;
        if (i10 == 0) {
            return 0;
        }
        return (((i8 ^ i9) >> 31) | 1) > 0 ? i10 : i10 + i9;
    }
}
