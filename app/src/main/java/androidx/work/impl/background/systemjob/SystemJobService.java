package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import p320i2.AbstractC6340v;
import p329j2.AbstractC6463z;
import p329j2.C6425O;
import p329j2.C6428S;
import p329j2.C6457t;
import p329j2.C6462y;
import p329j2.InterfaceC6411A;
import p329j2.InterfaceC6423M;
import p329j2.InterfaceC6443f;
import p402r2.C7114n;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC6443f {

    /* JADX INFO: renamed from: r */
    private static final String f19757r = AbstractC6340v.m31331i("SystemJobService");

    /* JADX INFO: renamed from: n */
    private C6428S f19758n;

    /* JADX INFO: renamed from: o */
    private final Map f19759o = new HashMap();

    /* JADX INFO: renamed from: p */
    private final InterfaceC6411A f19760p = AbstractC6463z.m31671c(false);

    /* JADX INFO: renamed from: q */
    private InterfaceC6423M f19761q;

    /* JADX INFO: renamed from: androidx.work.impl.background.systemjob.SystemJobService$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4205a {
        /* JADX INFO: renamed from: a */
        static String[] m22154a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        /* JADX INFO: renamed from: b */
        static Uri[] m22155b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemjob.SystemJobService$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4206b {
        /* JADX INFO: renamed from: a */
        static Network m22156a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemjob.SystemJobService$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4207c {
        /* JADX INFO: renamed from: a */
        static int m22157a(JobParameters jobParameters) {
            return SystemJobService.m22152b(jobParameters.getStopReason());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m22151a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* JADX INFO: renamed from: b */
    static int m22152b(int i8) {
        switch (i8) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
            case DateTimeConstants.OCTOBER /* 10 */:
            case DateTimeConstants.NOVEMBER /* 11 */:
            case DateTimeConstants.DECEMBER /* 12 */:
            case 13:
            case 14:
            case 15:
                return i8;
            default:
                return -512;
        }
    }

    /* JADX INFO: renamed from: c */
    private static C7114n m22153c(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C7114n(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p329j2.InterfaceC6443f
    /* JADX INFO: renamed from: e */
    public void mo22126e(C7114n c7114n, boolean z8) {
        m22151a("onExecuted");
        AbstractC6340v.m31329e().mo31332a(f19757r, c7114n.m33541b() + " executed on JobScheduler");
        JobParameters jobParameters = (JobParameters) this.f19759o.remove(c7114n);
        this.f19760p.mo31523d(c7114n);
        if (jobParameters != null) {
            jobFinished(jobParameters, z8);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            C6428S c6428sM31566l = C6428S.m31566l(getApplicationContext());
            this.f19758n = c6428sM31566l;
            C6457t c6457tM31572n = c6428sM31566l.m31572n();
            this.f19761q = new C6425O(c6457tM31572n, this.f19758n.m31576r());
            c6457tM31572n.m31655e(this);
        } catch (IllegalStateException e9) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e9);
            }
            AbstractC6340v.m31329e().mo31339k(f19757r, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C6428S c6428s = this.f19758n;
        if (c6428s != null) {
            c6428s.m31572n().m31659m(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.C4191a c4191a;
        m22151a("onStartJob");
        if (this.f19758n == null) {
            AbstractC6340v.m31329e().mo31332a(f19757r, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        C7114n c7114nM22153c = m22153c(jobParameters);
        if (c7114nM22153c == null) {
            AbstractC6340v.m31329e().mo31334c(f19757r, "WorkSpec id not found!");
            return false;
        }
        if (this.f19759o.containsKey(c7114nM22153c)) {
            AbstractC6340v.m31329e().mo31332a(f19757r, "Job is already being executed by SystemJobService: " + c7114nM22153c);
            return false;
        }
        AbstractC6340v.m31329e().mo31332a(f19757r, "onStartJob for " + c7114nM22153c);
        this.f19759o.put(c7114nM22153c, jobParameters);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24) {
            c4191a = new WorkerParameters.C4191a();
            if (C4205a.m22155b(jobParameters) != null) {
                c4191a.f19639b = Arrays.asList(C4205a.m22155b(jobParameters));
            }
            if (C4205a.m22154a(jobParameters) != null) {
                c4191a.f19638a = Arrays.asList(C4205a.m22154a(jobParameters));
            }
            if (i8 >= 28) {
                c4191a.f19640c = C4206b.m22156a(jobParameters);
            }
        } else {
            c4191a = null;
        }
        this.f19761q.mo31556b(this.f19760p.mo31522c(c7114nM22153c), c4191a);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        m22151a("onStopJob");
        if (this.f19758n == null) {
            AbstractC6340v.m31329e().mo31332a(f19757r, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        C7114n c7114nM22153c = m22153c(jobParameters);
        if (c7114nM22153c == null) {
            AbstractC6340v.m31329e().mo31334c(f19757r, "WorkSpec id not found!");
            return false;
        }
        AbstractC6340v.m31329e().mo31332a(f19757r, "onStopJob for " + c7114nM22153c);
        this.f19759o.remove(c7114nM22153c);
        C6462y c6462yMo31523d = this.f19760p.mo31523d(c7114nM22153c);
        if (c6462yMo31523d != null) {
            this.f19761q.mo31555a(c6462yMo31523d, Build.VERSION.SDK_INT >= 31 ? C4207c.m22157a(jobParameters) : -512);
        }
        return !this.f19758n.m31572n().m31657j(c7114nM22153c.m33541b());
    }
}
