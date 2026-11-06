package p239a4;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.util.AbstractC4487v;
import java.util.Objects;

/* JADX INFO: renamed from: a4.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3261n {
    /* JADX INFO: renamed from: a */
    public static void m14634a(boolean z8) {
        if (!z8) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m14635b(boolean z8, Object obj) {
        if (!z8) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m14636c(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            throw new IllegalStateException("Must be called on " + handler.getLooper().getThread().getName() + " thread, but got " + name + ".");
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m14637d(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    public static String m14638e(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
        return str;
    }

    /* JADX INFO: renamed from: f */
    public static void m14639f() {
        m14640g("Must not be called on GoogleApiHandler thread.");
    }

    /* JADX INFO: renamed from: g */
    public static void m14640g(String str) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m14641h() {
        m14642i("Must not be called on the main application thread");
    }

    /* JADX INFO: renamed from: i */
    public static void m14642i(String str) {
        if (AbstractC4487v.m23478a()) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX INFO: renamed from: j */
    public static Object m14643j(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("null reference");
    }

    /* JADX INFO: renamed from: k */
    public static Object m14644k(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* JADX INFO: renamed from: l */
    public static int m14645l(int i8) {
        if (i8 != 0) {
            return i8;
        }
        throw new IllegalArgumentException("Given Integer is zero");
    }

    /* JADX INFO: renamed from: m */
    public static void m14646m(boolean z8) {
        if (!z8) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m14647n(boolean z8, Object obj) {
        if (!z8) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }
}
