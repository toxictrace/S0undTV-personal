package p095K4;

/* JADX INFO: renamed from: K4.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1447s {
    /* JADX INFO: renamed from: a */
    static int m6705a(int i8, double d9) {
        int iMax = Math.max(i8, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d9 * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i9 = iHighestOneBit << 1;
        if (i9 > 0) {
            return i9;
        }
        return 1073741824;
    }

    /* JADX INFO: renamed from: b */
    static int m6706b(int i8) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i8) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: c */
    static int m6707c(Object obj) {
        return m6706b(obj == null ? 0 : obj.hashCode());
    }
}
