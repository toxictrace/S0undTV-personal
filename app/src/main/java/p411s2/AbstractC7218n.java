package p411s2;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;
import p237a2.InterfaceC3145d;
import p305g7.AbstractC6232n;
import p402r2.C7104d;

/* JADX INFO: renamed from: s2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7218n {
    /* JADX INFO: renamed from: c */
    public static final void m34001c(Context context, InterfaceC3145d interfaceC3145d) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(interfaceC3145d, "sqLiteDatabase");
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i8 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i9 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            interfaceC3145d.mo12237o();
            try {
                interfaceC3145d.mo12232f0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i8)});
                interfaceC3145d.mo12232f0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i9)});
                sharedPreferences.edit().clear().apply();
                interfaceC3145d.mo12231e0();
            } finally {
                interfaceC3145d.mo12240t0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final int m34002d(WorkDatabase workDatabase, String str) {
        Long lMo33522a = workDatabase.mo22084b0().mo33522a(str);
        int iLongValue = lMo33522a != null ? (int) lMo33522a.longValue() : 0;
        m34003e(workDatabase, str, iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0);
        return iLongValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m34003e(WorkDatabase workDatabase, String str, int i8) {
        workDatabase.mo22084b0().mo33523b(new C7104d(str, Long.valueOf(i8)));
    }
}
