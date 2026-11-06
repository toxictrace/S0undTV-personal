package p356m2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.C4192a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p126O.InterfaceC1763a;
import p320i2.AbstractC6340v;
import p320i2.EnumC6300E;
import p320i2.EnumC6309N;
import p329j2.InterfaceC6459v;
import p402r2.AbstractC7113m;
import p402r2.AbstractC7126z;
import p402r2.C7109i;
import p402r2.C7114n;
import p402r2.C7123w;
import p402r2.InterfaceC7124x;
import p411s2.C7217m;

/* JADX INFO: renamed from: m2.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6624r implements InterfaceC6459v {

    /* JADX INFO: renamed from: s */
    private static final String f29301s = AbstractC6340v.m31331i("SystemJobScheduler");

    /* JADX INFO: renamed from: n */
    private final Context f29302n;

    /* JADX INFO: renamed from: o */
    private final JobScheduler f29303o;

    /* JADX INFO: renamed from: p */
    private final C6622p f29304p;

    /* JADX INFO: renamed from: q */
    private final WorkDatabase f29305q;

    /* JADX INFO: renamed from: r */
    private final C4192a f29306r;

    public C6624r(Context context, WorkDatabase workDatabase, C4192a c4192a) {
        this(context, workDatabase, c4192a, AbstractC6610d.m32127c(context), new C6622p(context, c4192a.m22007a(), c4192a.m22025s()));
    }

    /* JADX INFO: renamed from: d */
    public static void m32144d(Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            AbstractC6610d.m32127c(context).cancelAll();
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List listM32147g = m32147g(context, jobScheduler);
        if (listM32147g == null || listM32147g.isEmpty()) {
            return;
        }
        Iterator it = listM32147g.iterator();
        while (it.hasNext()) {
            m32145e(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m32145e(JobScheduler jobScheduler, int i8) {
        try {
            jobScheduler.cancel(i8);
        } catch (Throwable th) {
            AbstractC6340v.m31329e().mo31335d(f29301s, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i8)), th);
        }
    }

    /* JADX INFO: renamed from: f */
    private static List m32146f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listM32147g = m32147g(context, jobScheduler);
        if (listM32147g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listM32147g) {
            C7114n c7114nM32148h = m32148h(jobInfo);
            if (c7114nM32148h != null && str.equals(c7114nM32148h.m33541b())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    static List m32147g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> listM32126b = AbstractC6610d.m32126b(jobScheduler);
        if (listM32126b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listM32126b.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listM32126b) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private static C7114n m32148h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C7114n(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m32149i(Context context, WorkDatabase workDatabase) {
        JobScheduler jobSchedulerM32127c = AbstractC6610d.m32127c(context);
        List<JobInfo> listM32147g = m32147g(context, jobSchedulerM32127c);
        List listMo33530a = workDatabase.mo22085c0().mo33530a();
        boolean z8 = false;
        HashSet hashSet = new HashSet(listM32147g != null ? listM32147g.size() : 0);
        if (listM32147g != null && !listM32147g.isEmpty()) {
            for (JobInfo jobInfo : listM32147g) {
                C7114n c7114nM32148h = m32148h(jobInfo);
                if (c7114nM32148h != null) {
                    hashSet.add(c7114nM32148h.m33541b());
                } else {
                    m32145e(jobSchedulerM32127c, jobInfo.getId());
                }
            }
        }
        Iterator it = listMo33530a.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains((String) it.next())) {
                AbstractC6340v.m31329e().mo31332a(f29301s, "Reconciling jobs");
                z8 = true;
                break;
            }
        }
        if (!z8) {
            return z8;
        }
        workDatabase.m10581i();
        try {
            InterfaceC7124x interfaceC7124xMo22088f0 = workDatabase.mo22088f0();
            Iterator it2 = listMo33530a.iterator();
            while (it2.hasNext()) {
                interfaceC7124xMo22088f0.mo33577d((String) it2.next(), -1L);
            }
            workDatabase.m10576Y();
            return z8;
        } finally {
            workDatabase.m10588q();
        }
    }

    @Override // p329j2.InterfaceC6459v
    /* JADX INFO: renamed from: a */
    public void mo31665a(C7123w... c7123wArr) {
        List listM32146f;
        C7217m c7217m = new C7217m(this.f29305q);
        for (C7123w c7123w : c7123wArr) {
            this.f29305q.m10581i();
            try {
                C7123w c7123wMo33592s = this.f29305q.mo22088f0().mo33592s(c7123w.f31015a);
                if (c7123wMo33592s == null) {
                    AbstractC6340v.m31329e().mo31339k(f29301s, "Skipping scheduling " + c7123w.f31015a + " because it's no longer in the DB");
                    this.f29305q.m10576Y();
                } else if (c7123wMo33592s.f31016b != EnumC6309N.ENQUEUED) {
                    AbstractC6340v.m31329e().mo31339k(f29301s, "Skipping scheduling " + c7123w.f31015a + " because it is no longer enqueued");
                    this.f29305q.m10576Y();
                } else {
                    C7114n c7114nM33605a = AbstractC7126z.m33605a(c7123w);
                    C7109i c7109iMo33532c = this.f29305q.mo22085c0().mo33532c(c7114nM33605a);
                    int iM33998e = c7109iMo33532c != null ? c7109iMo33532c.f30990c : c7217m.m33998e(this.f29306r.m22015i(), this.f29306r.m22013g());
                    if (c7109iMo33532c == null) {
                        this.f29305q.mo22085c0().mo33531b(AbstractC7113m.m33539a(c7114nM33605a, iM33998e));
                    }
                    m32150j(c7123w, iM33998e);
                    if (Build.VERSION.SDK_INT == 23 && (listM32146f = m32146f(this.f29302n, this.f29303o, c7123w.f31015a)) != null) {
                        int iIndexOf = listM32146f.indexOf(Integer.valueOf(iM33998e));
                        if (iIndexOf >= 0) {
                            listM32146f.remove(iIndexOf);
                        }
                        m32150j(c7123w, !listM32146f.isEmpty() ? ((Integer) listM32146f.get(0)).intValue() : c7217m.m33998e(this.f29306r.m22015i(), this.f29306r.m22013g()));
                    }
                    this.f29305q.m10576Y();
                }
                this.f29305q.m10588q();
            } catch (Throwable th) {
                this.f29305q.m10588q();
                throw th;
            }
        }
    }

    @Override // p329j2.InterfaceC6459v
    /* JADX INFO: renamed from: b */
    public boolean mo31666b() {
        return true;
    }

    @Override // p329j2.InterfaceC6459v
    /* JADX INFO: renamed from: c */
    public void mo31667c(String str) {
        List listM32146f = m32146f(this.f29302n, this.f29303o, str);
        if (listM32146f == null || listM32146f.isEmpty()) {
            return;
        }
        Iterator it = listM32146f.iterator();
        while (it.hasNext()) {
            m32145e(this.f29303o, ((Integer) it.next()).intValue());
        }
        this.f29305q.mo22085c0().mo33534e(str);
    }

    /* JADX INFO: renamed from: j */
    public void m32150j(C7123w c7123w, int i8) {
        JobInfo jobInfoM32142a = this.f29304p.m32142a(c7123w, i8);
        AbstractC6340v abstractC6340vM31329e = AbstractC6340v.m31329e();
        String str = f29301s;
        abstractC6340vM31329e.mo31332a(str, "Scheduling work ID " + c7123w.f31015a + "Job ID " + i8);
        try {
            if (this.f29303o.schedule(jobInfoM32142a) == 0) {
                AbstractC6340v.m31329e().mo31339k(str, "Unable to schedule work ID " + c7123w.f31015a);
                if (c7123w.f31031q && c7123w.f31032r == EnumC6300E.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    c7123w.f31031q = false;
                    AbstractC6340v.m31329e().mo31332a(str, String.format("Scheduling a non-expedited job (work ID %s)", c7123w.f31015a));
                    m32150j(c7123w, i8);
                }
            }
        } catch (IllegalStateException e9) {
            String strM32125a = AbstractC6610d.m32125a(this.f29302n, this.f29305q, this.f29306r);
            AbstractC6340v.m31329e().mo31334c(f29301s, strM32125a);
            IllegalStateException illegalStateException = new IllegalStateException(strM32125a, e9);
            InterfaceC1763a interfaceC1763aM22018l = this.f29306r.m22018l();
            if (interfaceC1763aM22018l == null) {
                throw illegalStateException;
            }
            interfaceC1763aM22018l.accept(illegalStateException);
        } catch (Throwable th) {
            AbstractC6340v.m31329e().mo31335d(f29301s, "Unable to schedule " + c7123w, th);
        }
    }

    public C6624r(Context context, WorkDatabase workDatabase, C4192a c4192a, JobScheduler jobScheduler, C6622p c6622p) {
        this.f29302n = context;
        this.f29303o = jobScheduler;
        this.f29304p = c6622p;
        this.f29305q = workDatabase;
        this.f29306r = c4192a;
    }
}
