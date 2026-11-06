package p174T2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: T2.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2428A {

    /* JADX INFO: renamed from: a */
    private boolean f10148a;

    /* JADX INFO: renamed from: b */
    private final Handler f10149b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: T2.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((InterfaceC2453x) message.obj).mo10139b();
            return true;
        }
    }

    C2428A() {
    }

    /* JADX INFO: renamed from: a */
    synchronized void m11381a(InterfaceC2453x interfaceC2453x, boolean z8) {
        try {
            if (this.f10148a || z8) {
                this.f10149b.obtainMessage(1, interfaceC2453x).sendToTarget();
            } else {
                this.f10148a = true;
                interfaceC2453x.mo10139b();
                this.f10148a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
