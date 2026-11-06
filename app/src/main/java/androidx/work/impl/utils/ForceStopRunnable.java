package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.C4192a;
import androidx.work.impl.AbstractC4197a;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p099L.AbstractC1513u;
import p126O.InterfaceC1763a;
import p320i2.AbstractC6340v;
import p320i2.EnumC6309N;
import p329j2.C6420J;
import p329j2.C6428S;
import p356m2.C6624r;
import p402r2.C7123w;
import p402r2.InterfaceC7119s;
import p402r2.InterfaceC7124x;
import p411s2.AbstractC7194B;
import p411s2.AbstractC7212h;
import p411s2.C7193A;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: r */
    private static final String f19784r = AbstractC6340v.m31331i("ForceStopRunnable");

    /* JADX INFO: renamed from: s */
    private static final long f19785s = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: n */
    private final Context f19786n;

    /* JADX INFO: renamed from: o */
    private final C6428S f19787o;

    /* JADX INFO: renamed from: p */
    private final C7193A f19788p;

    /* JADX INFO: renamed from: q */
    private int f19789q = 0;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private static final String f19790a = AbstractC6340v.m31331i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            AbstractC6340v.m31329e().mo31338j(f19790a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.m22188g(context);
        }
    }

    public ForceStopRunnable(Context context, C6428S c6428s) {
        this.f19786n = context.getApplicationContext();
        this.f19787o = c6428s;
        this.f19788p = c6428s.m31571m();
    }

    /* JADX INFO: renamed from: c */
    static Intent m22186c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    /* JADX INFO: renamed from: d */
    private static PendingIntent m22187d(Context context, int i8) {
        return PendingIntent.getBroadcast(context, -1, m22186c(context), i8);
    }

    /* JADX INFO: renamed from: g */
    static void m22188g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentM22187d = m22187d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f19785s;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentM22187d);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m22189a() {
        boolean zM32149i = C6624r.m32149i(this.f19786n, this.f19787o.m31575q());
        WorkDatabase workDatabaseM31575q = this.f19787o.m31575q();
        InterfaceC7124x interfaceC7124xMo22088f0 = workDatabaseM31575q.mo22088f0();
        InterfaceC7119s interfaceC7119sMo22087e0 = workDatabaseM31575q.mo22087e0();
        workDatabaseM31575q.m10581i();
        try {
            List<C7123w> listMo33587n = interfaceC7124xMo22088f0.mo33587n();
            boolean z8 = (listMo33587n == null || listMo33587n.isEmpty()) ? false : true;
            if (z8) {
                for (C7123w c7123w : listMo33587n) {
                    interfaceC7124xMo22088f0.mo33576c(EnumC6309N.ENQUEUED, c7123w.f31015a);
                    interfaceC7124xMo22088f0.mo33582i(c7123w.f31015a, -512);
                    interfaceC7124xMo22088f0.mo33577d(c7123w.f31015a, -1L);
                }
            }
            interfaceC7119sMo22087e0.mo33549b();
            workDatabaseM31575q.m10576Y();
            workDatabaseM31575q.m10588q();
            return z8 || zM32149i;
        } catch (Throwable th) {
            workDatabaseM31575q.m10588q();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m22190b() {
        boolean zM22189a = m22189a();
        if (m22193h()) {
            AbstractC6340v.m31329e().mo31332a(f19784r, "Rescheduling Workers.");
            this.f19787o.m31578t();
            this.f19787o.m31571m().m33952e(false);
        } else if (m22191e()) {
            AbstractC6340v.m31329e().mo31332a(f19784r, "Application was force-stopped, rescheduling.");
            this.f19787o.m31578t();
            this.f19788p.m33951d(this.f19787o.m31570j().m22007a().mo31230a());
        } else if (zM22189a) {
            AbstractC6340v.m31329e().mo31332a(f19784r, "Found unfinished work, scheduling it.");
            AbstractC4197a.m22103f(this.f19787o.m31570j(), this.f19787o.m31575q(), this.f19787o.m31573o());
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m22191e() {
        try {
            int i8 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentM22187d = m22187d(this.f19786n, i8 >= 31 ? 570425344 : 536870912);
            if (i8 >= 30) {
                if (pendingIntentM22187d != null) {
                    pendingIntentM22187d.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f19786n.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jM33949a = this.f19788p.m33949a();
                    for (int i9 = 0; i9 < historicalProcessExitReasons.size(); i9++) {
                        ApplicationExitInfo applicationExitInfoM33990a = AbstractC7212h.m33990a(historicalProcessExitReasons.get(i9));
                        if (applicationExitInfoM33990a.getReason() == 10 && applicationExitInfoM33990a.getTimestamp() >= jM33949a) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentM22187d == null) {
                m22188g(this.f19786n);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e9) {
            e = e9;
            AbstractC6340v.m31329e().mo31340l(f19784r, "Ignoring exception", e);
            return true;
        } catch (SecurityException e10) {
            e = e10;
            AbstractC6340v.m31329e().mo31340l(f19784r, "Ignoring exception", e);
            return true;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m22192f() {
        C4192a c4192aM31570j = this.f19787o.m31570j();
        if (TextUtils.isEmpty(c4192aM31570j.m22009c())) {
            AbstractC6340v.m31329e().mo31332a(f19784r, "The default process name was not specified.");
            return true;
        }
        boolean zM33954b = AbstractC7194B.m33954b(this.f19786n, c4192aM31570j);
        AbstractC6340v.m31329e().mo31332a(f19784r, "Is default app process = " + zM33954b);
        return zM33954b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m22193h() {
        return this.f19787o.m31571m().m33950b();
    }

    /* JADX INFO: renamed from: i */
    public void m22194i(long j8) {
        try {
            Thread.sleep(j8);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i8;
        try {
            if (m22192f()) {
                while (true) {
                    try {
                        C6420J.m31546d(this.f19786n);
                        AbstractC6340v.m31329e().mo31332a(f19784r, "Performing cleanup operations.");
                        try {
                            m22190b();
                            break;
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e9) {
                            i8 = this.f19789q + 1;
                            this.f19789q = i8;
                            if (i8 >= 3) {
                                String str = AbstractC1513u.m7002a(this.f19786n) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                AbstractC6340v abstractC6340vM31329e = AbstractC6340v.m31329e();
                                String str2 = f19784r;
                                abstractC6340vM31329e.mo31335d(str2, str, e9);
                                IllegalStateException illegalStateException = new IllegalStateException(str, e9);
                                InterfaceC1763a interfaceC1763aM22011e = this.f19787o.m31570j().m22011e();
                                if (interfaceC1763aM22011e == null) {
                                    throw illegalStateException;
                                }
                                AbstractC6340v.m31329e().mo31333b(str2, "Routing exception to the specified exception handler", illegalStateException);
                                interfaceC1763aM22011e.accept(illegalStateException);
                                break;
                            }
                            AbstractC6340v.m31329e().mo31333b(f19784r, "Retrying after " + (((long) i8) * 300), e9);
                            m22194i(((long) this.f19789q) * 300);
                        }
                        AbstractC6340v.m31329e().mo31333b(f19784r, "Retrying after " + (((long) i8) * 300), e9);
                        m22194i(((long) this.f19789q) * 300);
                    } catch (SQLiteException e10) {
                        AbstractC6340v.m31329e().mo31334c(f19784r, "Unexpected SQLite exception during migrations");
                        IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e10);
                        InterfaceC1763a interfaceC1763aM22011e2 = this.f19787o.m31570j().m22011e();
                        if (interfaceC1763aM22011e2 == null) {
                            throw illegalStateException2;
                        }
                        interfaceC1763aM22011e2.accept(illegalStateException2);
                    }
                }
            }
            this.f19787o.m31577s();
        } catch (Throwable th) {
            this.f19787o.m31577s();
            throw th;
        }
    }
}
