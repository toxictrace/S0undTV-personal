package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import p320i2.AbstractC6340v;
import p402r2.AbstractC7113m;
import p402r2.C7109i;
import p402r2.C7114n;
import p402r2.InterfaceC7111k;
import p411s2.C7217m;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4200a {

    /* JADX INFO: renamed from: a */
    private static final String f19712a = AbstractC6340v.m31331i("Alarms");

    /* JADX INFO: renamed from: a */
    public static void m22108a(Context context, WorkDatabase workDatabase, C7114n c7114n) {
        InterfaceC7111k interfaceC7111kMo22085c0 = workDatabase.mo22085c0();
        C7109i c7109iMo33532c = interfaceC7111kMo22085c0.mo33532c(c7114n);
        if (c7109iMo33532c != null) {
            m22109b(context, c7114n, c7109iMo33532c.f30990c);
            AbstractC6340v.m31329e().mo31332a(f19712a, "Removing SystemIdInfo for workSpecId (" + c7114n + ")");
            interfaceC7111kMo22085c0.mo33536g(c7114n);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m22109b(Context context, C7114n c7114n, int i8) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i8, C4201b.m22113b(context, c7114n), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        AbstractC6340v.m31329e().mo31332a(f19712a, "Cancelling existing alarm with (workSpecId, systemId) (" + c7114n + ", " + i8 + ")");
        alarmManager.cancel(service);
    }

    /* JADX INFO: renamed from: c */
    public static void m22110c(Context context, WorkDatabase workDatabase, C7114n c7114n, long j8) {
        InterfaceC7111k interfaceC7111kMo22085c0 = workDatabase.mo22085c0();
        C7109i c7109iMo33532c = interfaceC7111kMo22085c0.mo33532c(c7114n);
        if (c7109iMo33532c != null) {
            m22109b(context, c7114n, c7109iMo33532c.f30990c);
            m22111d(context, c7114n, c7109iMo33532c.f30990c, j8);
        } else {
            int iM33997c = new C7217m(workDatabase).m33997c();
            interfaceC7111kMo22085c0.mo33531b(AbstractC7113m.m33539a(c7114n, iM33997c));
            m22111d(context, c7114n, iM33997c, j8);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m22111d(Context context, C7114n c7114n, int i8, long j8) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i8, C4201b.m22113b(context, c7114n), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j8, service);
        }
    }
}
