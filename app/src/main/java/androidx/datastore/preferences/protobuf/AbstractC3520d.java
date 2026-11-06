package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3520d {

    /* JADX INFO: renamed from: a */
    private static boolean f15195a;

    /* JADX INFO: renamed from: b */
    private static final Class f15196b = m16284a("libcore.io.Memory");

    /* JADX INFO: renamed from: c */
    private static final boolean f15197c;

    static {
        f15197c = (f15195a || m16284a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private static Class m16284a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    static Class m16285b() {
        return f15196b;
    }

    /* JADX INFO: renamed from: c */
    static boolean m16286c() {
        if (f15195a) {
            return true;
        }
        return (f15196b == null || f15197c) ? false : true;
    }
}
