package p356m2;

import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.work.C4192a;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;

/* JADX INFO: renamed from: m2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6610d {

    /* JADX INFO: renamed from: a */
    private static final String f29295a;

    static {
        String strM31331i = AbstractC6340v.m31331i("SystemJobScheduler");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"SystemJobScheduler\")");
        f29295a = strM31331i;
    }

    /* JADX INFO: renamed from: a */
    public static final String m32125a(Context context, WorkDatabase workDatabase, C4192a c4192a) {
        String str;
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(workDatabase, "workDatabase");
        AbstractC6232n.m31003e(c4192a, "configuration");
        int i8 = Build.VERSION.SDK_INT;
        int i9 = i8 >= 31 ? 150 : 100;
        int size = workDatabase.mo22088f0().mo33584k().size();
        String strU = "<faulty JobScheduler failed to getPendingJobs>";
        if (i8 >= 34) {
            JobScheduler jobSchedulerM32127c = m32127c(context);
            List listM32126b = m32126b(jobSchedulerM32127c);
            if (listM32126b != null) {
                List listM32147g = C6624r.m32147g(context, jobSchedulerM32127c);
                int size2 = listM32147g != null ? listM32126b.size() - listM32147g.size() : 0;
                String str2 = null;
                if (size2 == 0) {
                    str = null;
                } else {
                    str = size2 + " of which are not owned by WorkManager";
                }
                Object systemService = context.getSystemService("jobscheduler");
                AbstractC6232n.m31001c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                List listM32147g2 = C6624r.m32147g(context, (JobScheduler) systemService);
                int size3 = listM32147g2 != null ? listM32147g2.size() : 0;
                if (size3 != 0) {
                    str2 = size3 + " from WorkManager in the default namespace";
                }
                strU = AbstractC2370p.m11073U(AbstractC2370p.m11041o(listM32126b.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str, str2), ",\n", null, null, 0, null, null, 62, null);
            }
        } else {
            List listM32147g3 = C6624r.m32147g(context, m32127c(context));
            if (listM32147g3 != null) {
                strU = listM32147g3.size() + " jobs from WorkManager";
            }
        }
        return "JobScheduler " + i9 + " job limit exceeded.\nIn JobScheduler there are " + strU + ".\nThere are " + size + " jobs tracked by WorkManager's database;\nthe Configuration limit is " + c4192a.m22014h() + '.';
    }

    /* JADX INFO: renamed from: b */
    public static final List m32126b(JobScheduler jobScheduler) {
        AbstractC6232n.m31003e(jobScheduler, "<this>");
        try {
            return C6607a.f29293a.m32122a(jobScheduler);
        } catch (Throwable th) {
            AbstractC6340v.m31329e().mo31335d(f29295a, "getAllPendingJobs() is not reliable on this device.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final JobScheduler m32127c(Context context) {
        AbstractC6232n.m31003e(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        AbstractC6232n.m31001c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        return Build.VERSION.SDK_INT >= 34 ? C6609c.f29294a.m32124a(jobScheduler) : jobScheduler;
    }
}
