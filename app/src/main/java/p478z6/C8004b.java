package p478z6;

import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import p160R6.AbstractC2276h;
import p160R6.InterfaceC2275g;
import p181U0.C2520o;
import p199W0.AbstractC2654c;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: z6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8004b {

    /* JADX INFO: renamed from: d */
    private static boolean f35460d;

    /* JADX INFO: renamed from: a */
    public static final C8004b f35457a = new C8004b();

    /* JADX INFO: renamed from: b */
    private static volatile long f35458b = -9223372036854775807L;

    /* JADX INFO: renamed from: c */
    private static long f35459c = -9223372036854775807L;

    /* JADX INFO: renamed from: e */
    private static final InterfaceC2275g f35461e = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: z6.a
        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public final Object mo1354c() {
            return C8004b.m37526h();
        }
    });

    /* JADX INFO: renamed from: z6.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements AbstractC2654c.b {
        a() {
        }

        @Override // p199W0.AbstractC2654c.b
        /* JADX INFO: renamed from: a */
        public void mo12560a(IOException iOException) {
            AbstractC6232n.m31003e(iOException, "error");
            C8004b.f35460d = false;
            Log.w("DeviceClock", "NTP failed, using the " + (C8004b.f35458b == -9223372036854775807L ? "device clock" : "last measurement"), iOException);
        }

        @Override // p199W0.AbstractC2654c.b
        /* JADX INFO: renamed from: b */
        public void mo12561b() {
            C8004b.f35460d = false;
            C8004b.f35459c = SystemClock.elapsedRealtime();
            C8004b.f35458b = AbstractC2654c.m12550i();
            Log.d("DeviceClock", "device clock is " + C8004b.f35457a.m37528f() + "ms off");
        }
    }

    private C8004b() {
    }

    /* JADX INFO: renamed from: g */
    private final C2520o m37525g() {
        return (C2520o) f35461e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final C2520o m37526h() {
        return new C2520o("DeviceClock");
    }

    /* JADX INFO: renamed from: i */
    public static final void m37527i() {
        if (f35460d) {
            return;
        }
        if (f35459c == -9223372036854775807L || SystemClock.elapsedRealtime() - f35459c >= 3600000) {
            f35460d = true;
            AbstractC2654c.m12558q(3600000L);
            AbstractC2654c.m12553l(f35457a.m37525g(), new a());
        }
    }

    /* JADX INFO: renamed from: f */
    public final long m37528f() {
        long j8 = f35458b;
        if (j8 == -9223372036854775807L) {
            return 0L;
        }
        return System.currentTimeMillis() - (SystemClock.elapsedRealtime() + j8);
    }
}
