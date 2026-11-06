package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4040g extends AbstractC4045l {
    /* JADX WARN: Illegal instructions before constructor call */
    public C4040g(Context context) {
        AbstractC6232n.m31003e(context, "context");
        Object systemService = context.getSystemService((Class<Object>) AbstractC4038e.m20582a());
        AbstractC6232n.m31002d(systemService, "context.getSystemService…ementManager::class.java)");
        super(AbstractC4039f.m20583a(systemService));
    }
}
