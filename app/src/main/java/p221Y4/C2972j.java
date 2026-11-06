package p221Y4;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p169S6.AbstractC2370p;
import p283e5.AbstractC5992F;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y4.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2972j {

    /* JADX INFO: renamed from: a */
    public static final C2972j f12445a = new C2972j();

    private C2972j() {
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ AbstractC5992F.e.d.a.c m13765c(C2972j c2972j, String str, int i8, int i9, boolean z8, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        if ((i10 & 8) != 0) {
            z8 = false;
        }
        return c2972j.m13768b(str, i8, i9, z8);
    }

    /* JADX INFO: renamed from: f */
    private final String m13766f() {
        String processName;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 <= 33) {
            return (i8 < 28 || (processName = Application.getProcessName()) == null) ? "" : processName;
        }
        String strMyProcessName = Process.myProcessName();
        AbstractC6232n.m31000b(strMyProcessName);
        return strMyProcessName;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC5992F.e.d.a.c m13767a(String str, int i8, int i9) {
        AbstractC6232n.m31003e(str, "processName");
        return m13765c(this, str, i8, i9, false, 8, null);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC5992F.e.d.a.c m13768b(String str, int i8, int i9, boolean z8) {
        AbstractC6232n.m31003e(str, "processName");
        AbstractC5992F.e.d.a.c cVarMo30306a = AbstractC5992F.e.d.a.c.m30301a().mo30310e(str).mo30309d(i8).mo30308c(i9).mo30307b(z8).mo30306a();
        AbstractC6232n.m31002d(cVarMo30306a, "build(...)");
        return cVarMo30306a;
    }

    /* JADX INFO: renamed from: d */
    public final List m13769d(Context context) {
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
            arrayList2.add(AbstractC5992F.e.d.a.c.m30301a().mo30310e(runningAppProcessInfo.processName).mo30309d(runningAppProcessInfo.pid).mo30308c(runningAppProcessInfo.importance).mo30307b(AbstractC6232n.m30999a(runningAppProcessInfo.processName, str)).mo30306a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC5992F.e.d.a.c m13770e(Context context) {
        Object next;
        AbstractC6232n.m31003e(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = m13769d(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((AbstractC5992F.e.d.a.c) next).mo30303c() != iMyPid);
        AbstractC5992F.e.d.a.c cVar = (AbstractC5992F.e.d.a.c) next;
        return cVar == null ? m13765c(this, m13766f(), iMyPid, 0, false, 12, null) : cVar;
    }
}
