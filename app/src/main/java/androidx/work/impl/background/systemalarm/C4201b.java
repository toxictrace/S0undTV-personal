package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p320i2.AbstractC6340v;
import p320i2.InterfaceC6320b;
import p329j2.C6462y;
import p329j2.InterfaceC6411A;
import p329j2.InterfaceC6443f;
import p402r2.C7114n;
import p402r2.C7123w;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4201b implements InterfaceC6443f {

    /* JADX INFO: renamed from: s */
    private static final String f19713s = AbstractC6340v.m31331i("CommandHandler");

    /* JADX INFO: renamed from: n */
    private final Context f19714n;

    /* JADX INFO: renamed from: o */
    private final Map f19715o = new HashMap();

    /* JADX INFO: renamed from: p */
    private final Object f19716p = new Object();

    /* JADX INFO: renamed from: q */
    private final InterfaceC6320b f19717q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC6411A f19718r;

    C4201b(Context context, InterfaceC6320b interfaceC6320b, InterfaceC6411A interfaceC6411A) {
        this.f19714n = context;
        this.f19717q = interfaceC6320b;
        this.f19718r = interfaceC6411A;
    }

    /* JADX INFO: renamed from: a */
    static Intent m22112a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* JADX INFO: renamed from: b */
    static Intent m22113b(Context context, C7114n c7114n) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        return m22125q(intent, c7114n);
    }

    /* JADX INFO: renamed from: c */
    static Intent m22114c(Context context, C7114n c7114n, boolean z8) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z8);
        return m22125q(intent, c7114n);
    }

    /* JADX INFO: renamed from: d */
    static Intent m22115d(Context context, C7114n c7114n) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        return m22125q(intent, c7114n);
    }

    /* JADX INFO: renamed from: f */
    static Intent m22116f(Context context, C7114n c7114n) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        return m22125q(intent, c7114n);
    }

    /* JADX INFO: renamed from: g */
    private void m22117g(Intent intent, int i8, C4204e c4204e) {
        AbstractC6340v.m31329e().mo31332a(f19713s, "Handling constraints changed " + intent);
        new C4202c(this.f19714n, this.f19717q, i8, c4204e).m22129a();
    }

    /* JADX INFO: renamed from: h */
    private void m22118h(Intent intent, int i8, C4204e c4204e) {
        synchronized (this.f19716p) {
            try {
                C7114n c7114nM22124p = m22124p(intent);
                AbstractC6340v abstractC6340vM31329e = AbstractC6340v.m31329e();
                String str = f19713s;
                abstractC6340vM31329e.mo31332a(str, "Handing delay met for " + c7114nM22124p);
                if (this.f19715o.containsKey(c7114nM22124p)) {
                    AbstractC6340v.m31329e().mo31332a(str, "WorkSpec " + c7114nM22124p + " is is already being handled for ACTION_DELAY_MET");
                } else {
                    C4203d c4203d = new C4203d(this.f19714n, i8, c4204e, this.f19718r.mo31522c(c7114nM22124p));
                    this.f19715o.put(c7114nM22124p, c4203d);
                    c4203d.m22137f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m22119i(Intent intent, int i8) {
        C7114n c7114nM22124p = m22124p(intent);
        boolean z8 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
        AbstractC6340v.m31329e().mo31332a(f19713s, "Handling onExecutionCompleted " + intent + ", " + i8);
        mo22126e(c7114nM22124p, z8);
    }

    /* JADX INFO: renamed from: j */
    private void m22120j(Intent intent, int i8, C4204e c4204e) {
        AbstractC6340v.m31329e().mo31332a(f19713s, "Handling reschedule " + intent + ", " + i8);
        c4204e.m22146g().m31578t();
    }

    /* JADX INFO: renamed from: k */
    private void m22121k(Intent intent, int i8, C4204e c4204e) {
        C7114n c7114nM22124p = m22124p(intent);
        AbstractC6340v abstractC6340vM31329e = AbstractC6340v.m31329e();
        String str = f19713s;
        abstractC6340vM31329e.mo31332a(str, "Handling schedule work for " + c7114nM22124p);
        WorkDatabase workDatabaseM31575q = c4204e.m22146g().m31575q();
        workDatabaseM31575q.m10581i();
        try {
            C7123w c7123wMo33592s = workDatabaseM31575q.mo22088f0().mo33592s(c7114nM22124p.m33541b());
            if (c7123wMo33592s == null) {
                AbstractC6340v.m31329e().mo31339k(str, "Skipping scheduling " + c7114nM22124p + " because it's no longer in the DB");
                return;
            }
            if (c7123wMo33592s.f31016b.m31237f()) {
                AbstractC6340v.m31329e().mo31339k(str, "Skipping scheduling " + c7114nM22124p + "because it is finished.");
                return;
            }
            long jM33556c = c7123wMo33592s.m33556c();
            if (c7123wMo33592s.m33564l()) {
                AbstractC6340v.m31329e().mo31332a(str, "Opportunistically setting an alarm for " + c7114nM22124p + "at " + jM33556c);
                AbstractC4200a.m22110c(this.f19714n, workDatabaseM31575q, c7114nM22124p, jM33556c);
                c4204e.m22145f().mo34562b().execute(new C4204e.b(c4204e, m22112a(this.f19714n), i8));
            } else {
                AbstractC6340v.m31329e().mo31332a(str, "Setting up Alarms for " + c7114nM22124p + "at " + jM33556c);
                AbstractC4200a.m22110c(this.f19714n, workDatabaseM31575q, c7114nM22124p, jM33556c);
            }
            workDatabaseM31575q.m10576Y();
        } finally {
            workDatabaseM31575q.m10588q();
        }
    }

    /* JADX INFO: renamed from: l */
    private void m22122l(Intent intent, C4204e c4204e) {
        List<C6462y> listRemove;
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        if (extras.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i8 = extras.getInt("KEY_WORKSPEC_GENERATION");
            listRemove = new ArrayList(1);
            C6462y c6462yMo31523d = this.f19718r.mo31523d(new C7114n(string, i8));
            if (c6462yMo31523d != null) {
                listRemove.add(c6462yMo31523d);
            }
        } else {
            listRemove = this.f19718r.remove(string);
        }
        for (C6462y c6462y : listRemove) {
            AbstractC6340v.m31329e().mo31332a(f19713s, "Handing stopWork work for " + string);
            c4204e.m22148i().mo31559e(c6462y);
            AbstractC4200a.m22108a(this.f19714n, c4204e.m22146g().m31575q(), c6462y.m31668a());
            c4204e.mo22126e(c6462y.m31668a(), false);
        }
    }

    /* JADX INFO: renamed from: m */
    private static boolean m22123m(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    static C7114n m22124p(Intent intent) {
        return new C7114n(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    /* JADX INFO: renamed from: q */
    private static Intent m22125q(Intent intent, C7114n c7114n) {
        intent.putExtra("KEY_WORKSPEC_ID", c7114n.m33541b());
        intent.putExtra("KEY_WORKSPEC_GENERATION", c7114n.m33540a());
        return intent;
    }

    @Override // p329j2.InterfaceC6443f
    /* JADX INFO: renamed from: e */
    public void mo22126e(C7114n c7114n, boolean z8) {
        synchronized (this.f19716p) {
            try {
                C4203d c4203d = (C4203d) this.f19715o.remove(c7114n);
                this.f19718r.mo31523d(c7114n);
                if (c4203d != null) {
                    c4203d.m22138g(z8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    boolean m22127n() {
        boolean z8;
        synchronized (this.f19716p) {
            z8 = !this.f19715o.isEmpty();
        }
        return z8;
    }

    /* JADX INFO: renamed from: o */
    void m22128o(Intent intent, int i8, C4204e c4204e) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            m22117g(intent, i8, c4204e);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            m22120j(intent, i8, c4204e);
            return;
        }
        if (!m22123m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            AbstractC6340v.m31329e().mo31334c(f19713s, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m22121k(intent, i8, c4204e);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            m22118h(intent, i8, c4204e);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            m22122l(intent, c4204e);
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            m22119i(intent, i8);
            return;
        }
        AbstractC6340v.m31329e().mo31339k(f19713s, "Ignoring intent " + intent);
    }
}
