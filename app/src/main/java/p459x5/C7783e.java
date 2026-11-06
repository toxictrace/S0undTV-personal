package p459x5;

import com.google.firebase.installations.C5615i;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: x5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C7783e {

    /* JADX INFO: renamed from: d */
    private static final long f33753d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e */
    private static final long f33754e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a */
    private final C5615i f33755a = C5615i.m27879c();

    /* JADX INFO: renamed from: b */
    private long f33756b;

    /* JADX INFO: renamed from: c */
    private int f33757c;

    C7783e() {
    }

    /* JADX INFO: renamed from: a */
    private synchronized long m36132a(int i8) {
        if (m36133c(i8)) {
            return (long) Math.min(Math.pow(2.0d, this.f33757c) + this.f33755a.m27885e(), f33754e);
        }
        return f33753d;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m36133c(int i8) {
        if (i8 != 429) {
            return i8 >= 500 && i8 < 600;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m36134d(int i8) {
        return (i8 >= 200 && i8 < 300) || i8 == 401 || i8 == 404;
    }

    /* JADX INFO: renamed from: e */
    private synchronized void m36135e() {
        this.f33757c = 0;
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m36136b() {
        return this.f33757c == 0 || this.f33755a.m27883a() > this.f33756b;
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m36137f(int i8) {
        if (m36134d(i8)) {
            m36135e();
            return;
        }
        this.f33757c++;
        this.f33756b = this.f33755a.m27883a() + m36132a(i8);
    }
}
