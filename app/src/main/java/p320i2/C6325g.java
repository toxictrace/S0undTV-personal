package p320i2;

import android.content.Context;
import androidx.work.AbstractC4194c;
import androidx.work.WorkerParameters;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: i2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6325g extends AbstractC6313S {

    /* JADX INFO: renamed from: a */
    public static final C6325g f28139a = new C6325g();

    private C6325g() {
    }

    @Override // p320i2.AbstractC6313S
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC4194c mo31260a(Context context, String str, WorkerParameters workerParameters) {
        return (AbstractC4194c) m31305e(context, str, workerParameters);
    }

    /* JADX INFO: renamed from: e */
    public Void m31305e(Context context, String str, WorkerParameters workerParameters) {
        AbstractC6232n.m31003e(context, "appContext");
        AbstractC6232n.m31003e(str, "workerClassName");
        AbstractC6232n.m31003e(workerParameters, "workerParameters");
        return null;
    }
}
