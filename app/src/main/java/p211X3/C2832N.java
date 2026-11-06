package p211X3;

import android.util.Log;

/* JADX INFO: renamed from: X3.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2832N {

    /* JADX INFO: renamed from: e */
    private static final C2832N f11864e = new C2832N(true, 3, 1, null, null);

    /* JADX INFO: renamed from: a */
    final boolean f11865a;

    /* JADX INFO: renamed from: b */
    final String f11866b;

    /* JADX INFO: renamed from: c */
    final Throwable f11867c;

    /* JADX INFO: renamed from: d */
    final int f11868d;

    private C2832N(boolean z8, int i8, int i9, String str, Throwable th) {
        this.f11865a = z8;
        this.f11868d = i8;
        this.f11866b = str;
        this.f11867c = th;
    }

    /* JADX INFO: renamed from: b */
    static C2832N m13329b() {
        return f11864e;
    }

    /* JADX INFO: renamed from: c */
    static C2832N m13330c(String str) {
        return new C2832N(false, 1, 5, str, null);
    }

    /* JADX INFO: renamed from: d */
    static C2832N m13331d(String str, Throwable th) {
        return new C2832N(false, 1, 5, str, th);
    }

    /* JADX INFO: renamed from: f */
    static C2832N m13332f(int i8) {
        return new C2832N(true, i8, 1, null, null);
    }

    /* JADX INFO: renamed from: g */
    static C2832N m13333g(int i8, int i9, String str, Throwable th) {
        return new C2832N(false, i8, i9, str, th);
    }

    /* JADX INFO: renamed from: a */
    String mo13328a() {
        return this.f11866b;
    }

    /* JADX INFO: renamed from: e */
    final void m13334e() {
        if (this.f11865a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.f11867c != null) {
            Log.d("GoogleCertificatesRslt", mo13328a(), this.f11867c);
        } else {
            Log.d("GoogleCertificatesRslt", mo13328a());
        }
    }
}
