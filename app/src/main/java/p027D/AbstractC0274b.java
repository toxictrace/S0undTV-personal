package p027D;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import p018C.C0221j;
import p045F.AbstractC0446k;
import p126O.AbstractC1765c;

/* JADX INFO: renamed from: D.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0274b {

    /* JADX INFO: renamed from: D.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static Context m1191a(Context context) {
            return context.createDeviceProtectedStorageContext();
        }
    }

    /* JADX INFO: renamed from: D.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {
        /* JADX INFO: renamed from: a */
        static Intent m1192a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i8) {
            return ((i8 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i8 & 1) : context.registerReceiver(broadcastReceiver, intentFilter, AbstractC0274b.m1186i(context), handler);
        }

        /* JADX INFO: renamed from: b */
        static ComponentName m1193b(Context context, Intent intent) {
            return context.startForegroundService(intent);
        }
    }

    /* JADX INFO: renamed from: D.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {
        /* JADX INFO: renamed from: a */
        static Intent m1194a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i8) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i8);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m1178a(Context context, String str) {
        AbstractC1765c.m8433d(str, "permission must be non-null");
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return C0221j.m846b(context).m847a() ? 0 : -1;
    }

    /* JADX INFO: renamed from: b */
    public static Context m1179b(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return a.m1191a(context);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static int m1180c(Context context, int i8) {
        return context.getColor(i8);
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m1181d(Context context, int i8) {
        return AbstractC0446k.m2064d(context.getResources(), i8, context.getTheme());
    }

    /* JADX INFO: renamed from: e */
    public static Drawable m1182e(Context context, int i8) {
        return context.getDrawable(i8);
    }

    /* JADX INFO: renamed from: f */
    public static File[] m1183f(Context context) {
        return context.getExternalCacheDirs();
    }

    /* JADX INFO: renamed from: g */
    public static File[] m1184g(Context context, String str) {
        return context.getExternalFilesDirs(str);
    }

    /* JADX INFO: renamed from: h */
    public static Object m1185h(Context context, Class cls) {
        return context.getSystemService(cls);
    }

    /* JADX INFO: renamed from: i */
    static String m1186i(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (AbstractC0278f.m1215b(context, str) == 0) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            str = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (AbstractC0278f.m1215b(context, str) == 0) {
                return str;
            }
        }
        throw new RuntimeException("Permission " + str + " is required by your application to receive broadcasts, please add it to your manifest");
    }

    /* JADX INFO: renamed from: j */
    public static Intent m1187j(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i8) {
        return m1188k(context, broadcastReceiver, intentFilter, null, null, i8);
    }

    /* JADX INFO: renamed from: k */
    public static Intent m1188k(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i8) {
        int i9 = i8 & 1;
        if (i9 != 0 && (i8 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED");
        }
        if (i9 != 0) {
            i8 |= 2;
        }
        int i10 = i8;
        int i11 = i10 & 2;
        if (i11 == 0 && (i10 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i11 != 0 && (i10 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 33) {
            return c.m1194a(context, broadcastReceiver, intentFilter, str, handler, i10);
        }
        if (i12 >= 26) {
            return b.m1192a(context, broadcastReceiver, intentFilter, str, handler, i10);
        }
        return ((i10 & 4) == 0 || str != null) ? context.registerReceiver(broadcastReceiver, intentFilter, str, handler) : context.registerReceiver(broadcastReceiver, intentFilter, m1186i(context), handler);
    }

    /* JADX INFO: renamed from: l */
    public static void m1189l(Context context, Intent intent, Bundle bundle) {
        context.startActivity(intent, bundle);
    }

    /* JADX INFO: renamed from: m */
    public static void m1190m(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 26) {
            b.m1193b(context, intent);
        } else {
            context.startService(intent);
        }
    }
}
