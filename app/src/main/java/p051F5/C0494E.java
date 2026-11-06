package p051F5;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.google.android.gms.common.util.AbstractC4480o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F5.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0494E {

    /* JADX INFO: renamed from: a */
    public static final C0494E f2147a = new C0494E();

    private C0494E() {
    }

    /* JADX INFO: renamed from: c */
    private final String m2471c() throws Throwable {
        String processName;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 > 33) {
            String strMyProcessName = Process.myProcessName();
            AbstractC6232n.m31002d(strMyProcessName, "myProcessName(...)");
            return strMyProcessName;
        }
        if (i8 >= 28 && (processName = Application.getProcessName()) != null) {
            return processName;
        }
        String strM23469a = AbstractC4480o.m23469a();
        return strM23469a != null ? strM23469a : "";
    }

    /* JADX INFO: renamed from: a */
    public final List m2472a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> listJ;
        AbstractC6232n.m31003e(context, "context");
        int i8 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (listJ = activityManager.getRunningAppProcesses()) == null) {
            listJ = AbstractC2370p.m11036j();
        }
        List listK = AbstractC2370p.m11063K(listJ);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listK) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i8) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC2370p.m11047u(arrayList, 10));
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            String str2 = runningAppProcessInfo.processName;
            AbstractC6232n.m31002d(str2, "processName");
            arrayList2.add(new C0493D(str2, runningAppProcessInfo.pid, runningAppProcessInfo.importance, AbstractC6232n.m30999a(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    public final C0493D m2473b(Context context) {
        Object next;
        AbstractC6232n.m31003e(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = m2472a(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C0493D) next).m2468b() != iMyPid);
        C0493D c0493d = (C0493D) next;
        return c0493d == null ? new C0493D(m2471c(), iMyPid, 0, false) : c0493d;
    }
}
