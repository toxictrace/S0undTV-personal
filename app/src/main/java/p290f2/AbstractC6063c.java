package p290f2;

import android.os.Trace;

/* JADX INFO: renamed from: f2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6063c {
    /* JADX INFO: renamed from: a */
    public static void m30577a(String str, int i8) {
        Trace.beginAsyncSection(str, i8);
    }

    /* JADX INFO: renamed from: b */
    public static void m30578b(String str, int i8) {
        Trace.endAsyncSection(str, i8);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m30579c() {
        return Trace.isEnabled();
    }
}
