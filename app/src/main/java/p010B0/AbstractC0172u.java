package p010B0;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: B0.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0172u {

    /* JADX INFO: renamed from: b */
    private static int f590b = 0;

    /* JADX INFO: renamed from: c */
    private static boolean f591c = true;

    /* JADX INFO: renamed from: a */
    private static final Object f589a = new Object();

    /* JADX INFO: renamed from: d */
    private static a f592d = a.f593a;

    /* JADX INFO: renamed from: B0.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final a f593a = new C8025a();

        /* JADX INFO: renamed from: B0.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8025a implements a {
            C8025a() {
            }

            @Override // p010B0.AbstractC0172u.a
            /* JADX INFO: renamed from: a */
            public void mo615a(String str, String str2, Throwable th) {
                Log.w(str, AbstractC0172u.m606a(str2, th));
            }

            @Override // p010B0.AbstractC0172u.a
            /* JADX INFO: renamed from: b */
            public void mo616b(String str, String str2, Throwable th) {
                Log.e(str, AbstractC0172u.m606a(str2, th));
            }

            @Override // p010B0.AbstractC0172u.a
            /* JADX INFO: renamed from: c */
            public void mo617c(String str, String str2, Throwable th) {
                Log.d(str, AbstractC0172u.m606a(str2, th));
            }

            @Override // p010B0.AbstractC0172u.a
            /* JADX INFO: renamed from: d */
            public void mo618d(String str, String str2, Throwable th) {
                Log.i(str, AbstractC0172u.m606a(str2, th));
            }
        }

        /* JADX INFO: renamed from: a */
        void mo615a(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: b */
        void mo616b(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: c */
        void mo617c(String str, String str2, Throwable th);

        /* JADX INFO: renamed from: d */
        void mo618d(String str, String str2, Throwable th);
    }

    /* JADX INFO: renamed from: a */
    public static String m606a(String str, Throwable th) {
        String strM610e = m610e(th);
        if (TextUtils.isEmpty(strM610e)) {
            return str;
        }
        return str + "\n  " + strM610e.replace("\n", "\n  ") + '\n';
    }

    /* JADX INFO: renamed from: b */
    public static void m607b(String str, String str2) {
        synchronized (f589a) {
            try {
                if (f590b == 0) {
                    f592d.mo617c(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m608c(String str, String str2) {
        synchronized (f589a) {
            try {
                if (f590b <= 3) {
                    f592d.mo616b(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m609d(String str, String str2, Throwable th) {
        synchronized (f589a) {
            try {
                if (f590b <= 3) {
                    f592d.mo616b(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m610e(Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (f589a) {
            try {
                if (m612g(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f591c) {
                    return Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m611f(String str, String str2) {
        synchronized (f589a) {
            try {
                if (f590b <= 1) {
                    f592d.mo618d(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private static boolean m612g(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static void m613h(String str, String str2) {
        synchronized (f589a) {
            try {
                if (f590b <= 2) {
                    f592d.mo615a(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m614i(String str, String str2, Throwable th) {
        synchronized (f589a) {
            try {
                if (f590b <= 2) {
                    f592d.mo615a(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
