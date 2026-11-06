package p112M3;

import android.os.Build;
import android.util.Log;

/* JADX INFO: renamed from: M3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1604a {
    /* JADX INFO: renamed from: a */
    private static String m7513a(String str, String str2) {
        String str3 = str + str2;
        return str3.length() > 23 ? str3.substring(0, 23) : str3;
    }

    /* JADX INFO: renamed from: b */
    public static void m7514b(String str, String str2, Object obj) {
        String strM7517e = m7517e(str);
        if (Log.isLoggable(strM7517e, 3)) {
            Log.d(strM7517e, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m7515c(String str, String str2, Object... objArr) {
        String strM7517e = m7517e(str);
        if (Log.isLoggable(strM7517e, 3)) {
            Log.d(strM7517e, String.format(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m7516d(String str, String str2, Throwable th) {
        String strM7517e = m7517e(str);
        if (Log.isLoggable(strM7517e, 6)) {
            Log.e(strM7517e, str2, th);
        }
    }

    /* JADX INFO: renamed from: e */
    private static String m7517e(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return m7513a("TRuntime.", str);
        }
        return "TRuntime." + str;
    }

    /* JADX INFO: renamed from: f */
    public static void m7518f(String str, String str2, Object obj) {
        String strM7517e = m7517e(str);
        if (Log.isLoggable(strM7517e, 4)) {
            Log.i(strM7517e, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m7519g(String str, String str2, Object obj) {
        String strM7517e = m7517e(str);
        if (Log.isLoggable(strM7517e, 5)) {
            Log.w(strM7517e, String.format(str2, obj));
        }
    }
}
