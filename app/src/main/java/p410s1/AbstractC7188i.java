package p410s1;

import java.math.RoundingMode;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: s1.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC7188i {
    /* JADX INFO: renamed from: a */
    static int m33940a(long j8, long j9) {
        if (j8 > 0 && j9 > 0) {
            long jM413n1 = AbstractC0144e0.m413n1(j8, 8000000L, j9, RoundingMode.HALF_UP);
            if (jM413n1 > 0 && jM413n1 <= 2147483647L) {
                return (int) jM413n1;
            }
        }
        return -2147483647;
    }
}
