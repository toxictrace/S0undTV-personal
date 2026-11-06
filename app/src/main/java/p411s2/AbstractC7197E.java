package p411s2;

import android.content.Context;
import android.os.PowerManager;
import java.util.LinkedHashMap;
import java.util.Map;
import p160R6.C2267A;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;

/* JADX INFO: renamed from: s2.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7197E {

    /* JADX INFO: renamed from: a */
    private static final String f31332a;

    static {
        String strM31331i = AbstractC6340v.m31331i("WakeLocks");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"WakeLocks\")");
        f31332a = strM31331i;
    }

    /* JADX INFO: renamed from: a */
    public static final void m33957a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C7198F c7198f = C7198F.f31333a;
        synchronized (c7198f) {
            linkedHashMap.putAll(c7198f.m33959a());
            C2267A c2267a = C2267A.f9604a;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                AbstractC6340v.m31329e().mo31339k(f31332a, "WakeLock held for " + str);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final PowerManager.WakeLock m33958b(Context context, String str) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        AbstractC6232n.m31001c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str2 = "WorkManager: " + str;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, str2);
        C7198F c7198f = C7198F.f31333a;
        synchronized (c7198f) {
        }
        AbstractC6232n.m31002d(wakeLockNewWakeLock, "wakeLock");
        return wakeLockNewWakeLock;
    }
}
