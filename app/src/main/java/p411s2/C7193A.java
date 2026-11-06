package p411s2;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import p237a2.InterfaceC3145d;
import p402r2.C7104d;

/* JADX INFO: renamed from: s2.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7193A {

    /* JADX INFO: renamed from: a */
    private final WorkDatabase f31320a;

    public C7193A(WorkDatabase workDatabase) {
        this.f31320a = workDatabase;
    }

    /* JADX INFO: renamed from: c */
    public static void m33948c(Context context, InterfaceC3145d interfaceC3145d) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j8 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j9 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            interfaceC3145d.mo12237o();
            try {
                interfaceC3145d.mo12232f0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j8)});
                interfaceC3145d.mo12232f0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j9)});
                sharedPreferences.edit().clear().apply();
                interfaceC3145d.mo12231e0();
            } finally {
                interfaceC3145d.mo12240t0();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public long m33949a() {
        Long lMo33522a = this.f31320a.mo22084b0().mo33522a("last_force_stop_ms");
        if (lMo33522a != null) {
            return lMo33522a.longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public boolean m33950b() {
        Long lMo33522a = this.f31320a.mo22084b0().mo33522a("reschedule_needed");
        return lMo33522a != null && lMo33522a.longValue() == 1;
    }

    /* JADX INFO: renamed from: d */
    public void m33951d(long j8) {
        this.f31320a.mo22084b0().mo33523b(new C7104d("last_force_stop_ms", Long.valueOf(j8)));
    }

    /* JADX INFO: renamed from: e */
    public void m33952e(boolean z8) {
        this.f31320a.mo22084b0().mo33523b(new C7104d("reschedule_needed", z8));
    }
}
