package p411s2;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import androidx.work.C4192a;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6310O;
import p320i2.AbstractC6340v;

/* JADX INFO: renamed from: s2.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7194B {

    /* JADX INFO: renamed from: a */
    private static final String f31321a;

    static {
        String strM31331i = AbstractC6340v.m31331i("ProcessUtils");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"ProcessUtils\")");
        f31321a = strM31331i;
    }

    /* JADX INFO: renamed from: a */
    private static final String m33953a(Context context) {
        Object next;
        if (Build.VERSION.SDK_INT >= 28) {
            return C7205a.f31359a.m33966a();
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, AbstractC6310O.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            AbstractC6232n.m31000b(objInvoke);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable th) {
            AbstractC6340v.m31329e().mo31333b(f31321a, "Unable to check ActivityThread for processName", th);
        }
        int iMyPid = Process.myPid();
        Object systemService = context.getSystemService("activity");
        AbstractC6232n.m31001c(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        Iterator<T> it = runningAppProcesses.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ActivityManager.RunningAppProcessInfo) next).pid != iMyPid);
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
        if (runningAppProcessInfo != null) {
            return runningAppProcessInfo.processName;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m33954b(Context context, C4192a c4192a) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(c4192a, "configuration");
        String strM33953a = m33953a(context);
        String strM22009c = c4192a.m22009c();
        return (strM22009c == null || strM22009c.length() == 0) ? AbstractC6232n.m30999a(strM33953a, context.getApplicationInfo().processName) : AbstractC6232n.m30999a(strM33953a, c4192a.m22009c());
    }
}
