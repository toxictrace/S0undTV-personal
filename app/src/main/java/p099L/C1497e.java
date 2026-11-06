package p099L;

import android.os.CancellationSignal;

/* JADX INFO: renamed from: L.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1497e {

    /* JADX INFO: renamed from: a */
    private boolean f6157a;

    /* JADX INFO: renamed from: b */
    private a f6158b;

    /* JADX INFO: renamed from: c */
    private Object f6159c;

    /* JADX INFO: renamed from: d */
    private boolean f6160d;

    /* JADX INFO: renamed from: L.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        void onCancel();
    }

    /* JADX INFO: renamed from: c */
    private void m6977c() {
        while (this.f6160d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6978a() {
        synchronized (this) {
            try {
                if (this.f6157a) {
                    return;
                }
                this.f6157a = true;
                this.f6160d = true;
                a aVar = this.f6158b;
                Object obj = this.f6159c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f6160d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f6160d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m6979b(a aVar) {
        synchronized (this) {
            try {
                m6977c();
                if (this.f6158b == aVar) {
                    return;
                }
                this.f6158b = aVar;
                if (this.f6157a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
