package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.AbstractC3307b;

/* JADX INFO: renamed from: com.google.android.material.snackbar.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5496a {

    /* JADX INFO: renamed from: c */
    private static C5496a f23827c;

    /* JADX INFO: renamed from: a */
    private final Object f23828a = new Object();

    /* JADX INFO: renamed from: b */
    private final Handler f23829b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C5496a c5496a = C5496a.this;
            AbstractC3307b.m14783a(message.obj);
            c5496a.m27342c(null);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {
    }

    private C5496a() {
    }

    /* JADX INFO: renamed from: a */
    private boolean m27339a(c cVar, int i8) {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    static C5496a m27340b() {
        if (f23827c == null) {
            f23827c = new C5496a();
        }
        return f23827c;
    }

    /* JADX INFO: renamed from: d */
    private boolean m27341d(b bVar) {
        return false;
    }

    /* JADX INFO: renamed from: c */
    void m27342c(c cVar) {
        synchronized (this.f23828a) {
            m27339a(cVar, 2);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m27343e(b bVar) {
        synchronized (this.f23828a) {
            try {
                if (m27341d(bVar)) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m27344f(b bVar) {
        synchronized (this.f23828a) {
            try {
                if (m27341d(bVar)) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
