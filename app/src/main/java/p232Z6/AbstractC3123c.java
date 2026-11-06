package p232Z6;

/* JADX INFO: renamed from: Z6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3123c {
    /* JADX INFO: renamed from: a */
    private static final int m14227a(int i8, int i9, int i10) {
        return m14229c(m14229c(i8, i10) - m14229c(i9, i10), i10);
    }

    /* JADX INFO: renamed from: b */
    public static final int m14228b(int i8, int i9, int i10) {
        if (i10 > 0) {
            if (i8 < i9) {
                return i9 - m14227a(i9, i8, i10);
            }
        } else {
            if (i10 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i8 > i9) {
                return i9 + m14227a(i8, i9, -i10);
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: c */
    private static final int m14229c(int i8, int i9) {
        int i10 = i8 % i9;
        return i10 >= 0 ? i10 : i10 + i9;
    }
}
