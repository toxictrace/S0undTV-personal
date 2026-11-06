package p305g7;

import java.util.Arrays;
import p160R6.C2294z;

/* JADX INFO: renamed from: g7.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6232n {
    /* JADX INFO: renamed from: a */
    public static boolean m30999a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: b */
    public static void m31000b(Object obj) {
        if (obj == null) {
            m31009k();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m31001c(Object obj, String str) {
        if (obj == null) {
            m31010l(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m31002d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m31007i(new NullPointerException(str + " must not be null")));
    }

    /* JADX INFO: renamed from: e */
    public static void m31003e(Object obj, String str) {
        if (obj == null) {
            m31011m(str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m31004f(int i8, int i9) {
        if (i8 < i9) {
            return -1;
        }
        return i8 == i9 ? 0 : 1;
    }

    /* JADX INFO: renamed from: g */
    public static int m31005g(long j8, long j9) {
        if (j8 < j9) {
            return -1;
        }
        return j8 == j9 ? 0 : 1;
    }

    /* JADX INFO: renamed from: h */
    private static String m31006h(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = AbstractC6232n.class.getName();
        int i8 = 0;
        while (!stackTrace[i8].getClassName().equals(name)) {
            i8++;
        }
        while (stackTrace[i8].getClassName().equals(name)) {
            i8++;
        }
        StackTraceElement stackTraceElement = stackTrace[i8];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    /* JADX INFO: renamed from: i */
    private static Throwable m31007i(Throwable th) {
        return m31008j(th, AbstractC6232n.class.getName());
    }

    /* JADX INFO: renamed from: j */
    static Throwable m31008j(Throwable th, String str) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i8 = -1;
        for (int i9 = 0; i9 < length; i9++) {
            if (str.equals(stackTrace[i9].getClassName())) {
                i8 = i9;
            }
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i8 + 1, length));
        return th;
    }

    /* JADX INFO: renamed from: k */
    public static void m31009k() {
        throw ((NullPointerException) m31007i(new NullPointerException()));
    }

    /* JADX INFO: renamed from: l */
    public static void m31010l(String str) {
        throw ((NullPointerException) m31007i(new NullPointerException(str)));
    }

    /* JADX INFO: renamed from: m */
    private static void m31011m(String str) {
        throw ((NullPointerException) m31007i(new NullPointerException(m31006h(str))));
    }

    /* JADX INFO: renamed from: n */
    public static void m31012n(String str) {
        throw ((C2294z) m31007i(new C2294z(str)));
    }

    /* JADX INFO: renamed from: o */
    public static void m31013o(String str) {
        m31012n("lateinit property " + str + " has not been initialized");
    }
}
