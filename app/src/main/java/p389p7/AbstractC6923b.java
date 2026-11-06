package p389p7;

/* JADX INFO: renamed from: p7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6923b {

    /* JADX INFO: renamed from: a */
    private static final boolean f29957a = false;

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal[] f29958b;

    static {
        ThreadLocal[] threadLocalArr = new ThreadLocal[4];
        for (int i8 = 0; i8 < 4; i8++) {
            threadLocalArr[i8] = new ThreadLocal();
        }
        f29958b = threadLocalArr;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m32892a() {
        return f29957a;
    }
}
