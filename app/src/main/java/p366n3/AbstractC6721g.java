package p366n3;

import android.os.SystemClock;

/* JADX INFO: renamed from: n3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6721g {

    /* JADX INFO: renamed from: a */
    private static final double f29494a = 1.0d / Math.pow(10.0d, 6.0d);

    /* JADX INFO: renamed from: a */
    public static double m32285a(long j8) {
        return (m32286b() - j8) * f29494a;
    }

    /* JADX INFO: renamed from: b */
    public static long m32286b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
