package p149Q4;

import android.os.SystemClock;

/* JADX INFO: renamed from: Q4.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2188p {
    /* JADX INFO: renamed from: a */
    public static AbstractC2188p m10326a(long j8, long j9, long j10) {
        return new C2173a(j8, j9, j10);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC2188p m10327e() {
        return m10326a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo10286b();

    /* JADX INFO: renamed from: c */
    public abstract long mo10287c();

    /* JADX INFO: renamed from: d */
    public abstract long mo10288d();
}
