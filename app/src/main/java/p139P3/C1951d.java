package p139P3;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
import p076I3.AbstractC1129p;
import p112M3.AbstractC1604a;
import p148Q3.InterfaceC2150d;
import p175T3.AbstractC2456a;

/* JADX INFO: renamed from: P3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1951d implements InterfaceC1971x {

    /* JADX INFO: renamed from: a */
    private final Context f8345a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2150d f8346b;

    /* JADX INFO: renamed from: c */
    private final AbstractC1953f f8347c;

    public C1951d(Context context, InterfaceC2150d interfaceC2150d, AbstractC1953f abstractC1953f) {
        this.f8345a = context;
        this.f8346b = interfaceC2150d;
        this.f8347c = abstractC1953f;
    }

    /* JADX INFO: renamed from: d */
    private boolean m9364d(JobScheduler jobScheduler, int i8, int i9) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i10 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i8) {
                if (i10 >= i9) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p139P3.InterfaceC1971x
    /* JADX INFO: renamed from: a */
    public void mo9365a(AbstractC1129p abstractC1129p, int i8) {
        mo9366b(abstractC1129p, i8, false);
    }

    @Override // p139P3.InterfaceC1971x
    /* JADX INFO: renamed from: b */
    public void mo9366b(AbstractC1129p abstractC1129p, int i8, boolean z8) {
        ComponentName componentName = new ComponentName(this.f8345a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f8345a.getSystemService("jobscheduler");
        int iM9367c = m9367c(abstractC1129p);
        if (!z8 && m9364d(jobScheduler, iM9367c, i8)) {
            AbstractC1604a.m7514b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", abstractC1129p);
            return;
        }
        long jMo10218I = this.f8346b.mo10218I(abstractC1129p);
        JobInfo.Builder builderM9374c = this.f8347c.m9374c(new JobInfo.Builder(iM9367c, componentName), abstractC1129p.mo5033d(), jMo10218I, i8);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i8);
        persistableBundle.putString("backendName", abstractC1129p.mo5031b());
        persistableBundle.putInt("priority", AbstractC2456a.m11550a(abstractC1129p.mo5033d()));
        if (abstractC1129p.mo5032c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(abstractC1129p.mo5032c(), 0));
        }
        builderM9374c.setExtras(persistableBundle);
        AbstractC1604a.m7515c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", abstractC1129p, Integer.valueOf(iM9367c), Long.valueOf(this.f8347c.m9375g(abstractC1129p.mo5033d(), jMo10218I, i8)), Long.valueOf(jMo10218I), Integer.valueOf(i8));
        jobScheduler.schedule(builderM9374c.build());
    }

    /* JADX INFO: renamed from: c */
    int m9367c(AbstractC1129p abstractC1129p) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f8345a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(abstractC1129p.mo5031b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(AbstractC2456a.m11550a(abstractC1129p.mo5033d())).array());
        if (abstractC1129p.mo5032c() != null) {
            adler32.update(abstractC1129p.mo5032c());
        }
        return (int) adler32.getValue();
    }
}
