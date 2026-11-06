package p366n3;

import android.text.TextUtils;
import java.util.Collection;

/* JADX INFO: renamed from: n3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6725k {
    /* JADX INFO: renamed from: a */
    public static void m32298a(boolean z8) {
        m32299b(z8, "");
    }

    /* JADX INFO: renamed from: b */
    public static void m32299b(boolean z8, String str) {
        if (!z8) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m32300c(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public static Collection m32301d(Collection collection) {
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        return collection;
    }

    /* JADX INFO: renamed from: e */
    public static Object m32302e(Object obj) {
        return m32303f(obj, "Argument must not be null");
    }

    /* JADX INFO: renamed from: f */
    public static Object m32303f(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }
}
