package p018C;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: C.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0221j {

    /* JADX INFO: renamed from: c */
    private static final Object f735c = new Object();

    /* JADX INFO: renamed from: d */
    private static Set f736d = new HashSet();

    /* JADX INFO: renamed from: e */
    private static final Object f737e = new Object();

    /* JADX INFO: renamed from: a */
    private final Context f738a;

    /* JADX INFO: renamed from: b */
    private final NotificationManager f739b;

    /* JADX INFO: renamed from: C.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static boolean m848a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    private C0221j(Context context) {
        this.f738a = context;
        this.f739b = (NotificationManager) context.getSystemService("notification");
    }

    /* JADX INFO: renamed from: b */
    public static C0221j m846b(Context context) {
        return new C0221j(context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m847a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return a.m848a(this.f739b);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f738a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f738a.getApplicationInfo();
        String packageName = this.f738a.getApplicationContext().getPackageName();
        int i8 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i8), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }
}
