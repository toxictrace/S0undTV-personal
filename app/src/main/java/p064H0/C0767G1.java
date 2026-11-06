package p064H0;

import android.media.metrics.LogSessionId;
import android.os.Build;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: H0.G1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0767G1 {

    /* JADX INFO: renamed from: c */
    public static final C0767G1 f3290c = new C0767G1("");

    /* JADX INFO: renamed from: d */
    public static final C0767G1 f3291d = new C0767G1("preload");

    /* JADX INFO: renamed from: a */
    public final String f3292a;

    /* JADX INFO: renamed from: b */
    private final a f3293b;

    /* JADX INFO: renamed from: H0.G1$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public LogSessionId f3294a = LogSessionId.LOG_SESSION_ID_NONE;

        /* JADX INFO: renamed from: a */
        public void m3652a(LogSessionId logSessionId) {
            AbstractC1315o.m5667u(this.f3294a.equals(LogSessionId.LOG_SESSION_ID_NONE));
            this.f3294a = logSessionId;
        }
    }

    public C0767G1(String str) {
        this.f3292a = str;
        this.f3293b = Build.VERSION.SDK_INT >= 31 ? new a() : null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized LogSessionId m3650a() {
        return ((a) AbstractC1315o.m5662p(this.f3293b)).f3294a;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m3651b(LogSessionId logSessionId) {
        ((a) AbstractC1315o.m5662p(this.f3293b)).m3652a(logSessionId);
    }
}
