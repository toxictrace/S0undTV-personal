package p099L;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: L.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1512t {

    /* JADX INFO: renamed from: a */
    private static long f6171a;

    /* JADX INFO: renamed from: b */
    private static Method f6172b;

    /* JADX INFO: renamed from: c */
    private static Method f6173c;

    /* JADX INFO: renamed from: d */
    private static Method f6174d;

    /* JADX INFO: renamed from: e */
    private static Method f6175e;

    /* JADX INFO: renamed from: L.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static boolean m7001a() {
            return Trace.isEnabled();
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f6171a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f6172b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f6173c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f6174d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f6175e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e9) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e9);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6998a(String str) {
        Trace.beginSection(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m6999b() {
        Trace.endSection();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7000c() {
        if (Build.VERSION.SDK_INT >= 29) {
            return a.m7001a();
        }
        try {
            return ((Boolean) f6172b.invoke(null, Long.valueOf(f6171a))).booleanValue();
        } catch (Exception unused) {
            Log.v("TraceCompat", "Unable to invoke isTagEnabled() via reflection.");
            return false;
        }
    }
}
