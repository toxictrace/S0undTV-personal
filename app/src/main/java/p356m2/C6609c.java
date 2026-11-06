package p356m2;

import android.app.job.JobScheduler;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: m2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6609c {

    /* JADX INFO: renamed from: a */
    public static final C6609c f29294a = new C6609c();

    private C6609c() {
    }

    /* JADX INFO: renamed from: a */
    public final JobScheduler m32124a(JobScheduler jobScheduler) {
        AbstractC6232n.m31003e(jobScheduler, "jobScheduler");
        JobScheduler jobSchedulerForNamespace = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        AbstractC6232n.m31002d(jobSchedulerForNamespace, "jobScheduler.forNamespace(WORKMANAGER_NAMESPACE)");
        return jobSchedulerForNamespace;
    }
}
