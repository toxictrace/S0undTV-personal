package p290f2;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: f2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6061a {

    /* JADX INFO: renamed from: a */
    private static long f27195a;

    /* JADX INFO: renamed from: b */
    private static Method f27196b;

    /* JADX INFO: renamed from: c */
    private static Method f27197c;

    /* JADX INFO: renamed from: d */
    private static Method f27198d;

    /* JADX INFO: renamed from: a */
    public static void m30565a(String str, int i8) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC6063c.m30577a(m30574j(str), i8);
        } else {
            m30566b(m30574j(str), i8);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m30566b(String str, int i8) {
        try {
            if (f27197c == null) {
                f27197c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f27197c.invoke(null, Long.valueOf(f27195a), str, Integer.valueOf(i8));
        } catch (Exception e9) {
            m30571g("asyncTraceBegin", e9);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m30567c(String str) {
        AbstractC6062b.m30575a(m30574j(str));
    }

    /* JADX INFO: renamed from: d */
    public static void m30568d(String str, int i8) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC6063c.m30578b(m30574j(str), i8);
        } else {
            m30569e(m30574j(str), i8);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m30569e(String str, int i8) {
        try {
            if (f27198d == null) {
                f27198d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f27198d.invoke(null, Long.valueOf(f27195a), str, Integer.valueOf(i8));
        } catch (Exception e9) {
            m30571g("asyncTraceEnd", e9);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m30570f() {
        AbstractC6062b.m30576b();
    }

    /* JADX INFO: renamed from: g */
    private static void m30571g(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m30572h() {
        return Build.VERSION.SDK_INT >= 29 ? AbstractC6063c.m30579c() : m30573i();
    }

    /* JADX INFO: renamed from: i */
    private static boolean m30573i() {
        try {
            if (f27196b == null) {
                f27195a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f27196b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f27196b.invoke(null, Long.valueOf(f27195a))).booleanValue();
        } catch (Exception e9) {
            m30571g("isTagEnabled", e9);
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    private static String m30574j(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
