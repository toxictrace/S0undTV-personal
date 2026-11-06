package p356m2;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import java.util.List;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: m2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6607a {

    /* JADX INFO: renamed from: a */
    public static final C6607a f29293a = new C6607a();

    private C6607a() {
    }

    /* JADX INFO: renamed from: a */
    public final List m32122a(JobScheduler jobScheduler) {
        AbstractC6232n.m31003e(jobScheduler, "jobScheduler");
        List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
        AbstractC6232n.m31002d(allPendingJobs, "jobScheduler.allPendingJobs");
        return allPendingJobs;
    }
}
