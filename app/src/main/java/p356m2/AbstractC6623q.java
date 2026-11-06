package p356m2;

import android.app.job.JobInfo;
import android.net.NetworkRequest;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: m2.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6623q {
    /* JADX INFO: renamed from: a */
    public static final void m32143a(JobInfo.Builder builder, NetworkRequest networkRequest) {
        AbstractC6232n.m31003e(builder, "builder");
        builder.setRequiredNetwork(networkRequest);
    }
}
