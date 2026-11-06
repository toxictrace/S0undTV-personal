package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import p076I3.AbstractC1129p;
import p076I3.C1134u;
import p175T3.AbstractC2456a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i8 = jobParameters.getExtras().getInt("priority");
        int i9 = jobParameters.getExtras().getInt("attemptNumber");
        C1134u.m5074f(getApplicationContext());
        AbstractC1129p.a aVarMo5037d = AbstractC1129p.m5065a().mo5035b(string).mo5037d(AbstractC2456a.m11551b(i8));
        if (string2 != null) {
            aVarMo5037d.mo5036c(Base64.decode(string2, 0));
        }
        C1134u.m5072c().m5075e().m9392m(aVarMo5037d.mo5034a(), i9, new Runnable() { // from class: P3.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f8348n.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
