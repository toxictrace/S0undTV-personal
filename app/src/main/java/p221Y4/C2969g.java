package p221Y4;

import android.util.Log;

/* JADX INFO: renamed from: Y4.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2969g {

    /* JADX INFO: renamed from: c */
    static final C2969g f12442c = new C2969g("FirebaseCrashlytics");

    /* JADX INFO: renamed from: a */
    private final String f12443a;

    /* JADX INFO: renamed from: b */
    private int f12444b = 4;

    public C2969g(String str) {
        this.f12443a = str;
    }

    /* JADX INFO: renamed from: a */
    private boolean m13752a(int i8) {
        return this.f12444b <= i8 || Log.isLoggable(this.f12443a, i8);
    }

    /* JADX INFO: renamed from: f */
    public static C2969g m13753f() {
        return f12442c;
    }

    /* JADX INFO: renamed from: b */
    public void m13754b(String str) {
        m13755c(str, null);
    }

    /* JADX INFO: renamed from: c */
    public void m13755c(String str, Throwable th) {
        if (m13752a(3)) {
            Log.d(this.f12443a, str, th);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m13756d(String str) {
        m13757e(str, null);
    }

    /* JADX INFO: renamed from: e */
    public void m13757e(String str, Throwable th) {
        if (m13752a(6)) {
            Log.e(this.f12443a, str, th);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m13758g(String str) {
        m13759h(str, null);
    }

    /* JADX INFO: renamed from: h */
    public void m13759h(String str, Throwable th) {
        if (m13752a(4)) {
            Log.i(this.f12443a, str, th);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m13760i(String str) {
        m13761j(str, null);
    }

    /* JADX INFO: renamed from: j */
    public void m13761j(String str, Throwable th) {
        if (m13752a(2)) {
            Log.v(this.f12443a, str, th);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m13762k(String str) {
        m13763l(str, null);
    }

    /* JADX INFO: renamed from: l */
    public void m13763l(String str, Throwable th) {
        if (m13752a(5)) {
            Log.w(this.f12443a, str, th);
        }
    }
}
