package p320i2;

import android.content.Context;
import androidx.work.AbstractC4194c;
import androidx.work.WorkerParameters;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: i2.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6313S {
    /* JADX INFO: renamed from: c */
    private static final AbstractC4194c m31258c(Context context, String str, WorkerParameters workerParameters) {
        try {
            Object objNewInstance = m31259d(str).getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            AbstractC6232n.m31002d(objNewInstance, "{\n                val co…Parameters)\n            }");
            return (AbstractC4194c) objNewInstance;
        } catch (Throwable th) {
            AbstractC6340v.m31329e().mo31335d(AbstractC6314T.f28113a, "Could not instantiate " + str, th);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private static final Class m31259d(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str).asSubclass(AbstractC4194c.class);
            AbstractC6232n.m31002d(clsAsSubclass, "{\n                Class.…class.java)\n            }");
            return clsAsSubclass;
        } catch (Throwable th) {
            AbstractC6340v.m31329e().mo31335d(AbstractC6314T.f28113a, "Invalid class: " + str, th);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC4194c mo31260a(Context context, String str, WorkerParameters workerParameters);

    /* JADX INFO: renamed from: b */
    public final AbstractC4194c m31261b(Context context, String str, WorkerParameters workerParameters) {
        AbstractC6232n.m31003e(context, "appContext");
        AbstractC6232n.m31003e(str, "workerClassName");
        AbstractC6232n.m31003e(workerParameters, "workerParameters");
        AbstractC4194c abstractC4194cMo31260a = mo31260a(context, str, workerParameters);
        if (abstractC4194cMo31260a == null) {
            abstractC4194cMo31260a = m31258c(context, str, workerParameters);
        }
        if (!abstractC4194cMo31260a.m22075i()) {
            return abstractC4194cMo31260a;
        }
        throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}
