package p296f8;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: renamed from: f8.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class HandlerC6140f extends Handler implements InterfaceC6146l {

    /* JADX INFO: renamed from: n */
    private final C6145k f27337n;

    /* JADX INFO: renamed from: o */
    private final int f27338o;

    /* JADX INFO: renamed from: p */
    private final C6137c f27339p;

    /* JADX INFO: renamed from: q */
    private boolean f27340q;

    public HandlerC6140f(C6137c c6137c, Looper looper, int i8) {
        super(looper);
        this.f27339p = c6137c;
        this.f27338o = i8;
        this.f27337n = new C6145k();
    }

    @Override // p296f8.InterfaceC6146l
    /* JADX INFO: renamed from: a */
    public void mo30714a(C6151q c6151q, Object obj) {
        C6144j c6144jM30743a = C6144j.m30743a(c6151q, obj);
        synchronized (this) {
            try {
                this.f27337n.m30745a(c6144jM30743a);
                if (!this.f27340q) {
                    this.f27340q = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new C6139e("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                C6144j c6144jM30746b = this.f27337n.m30746b();
                if (c6144jM30746b == null) {
                    synchronized (this) {
                        c6144jM30746b = this.f27337n.m30746b();
                        if (c6144jM30746b == null) {
                            this.f27340q = false;
                            return;
                        }
                    }
                }
                this.f27339p.m30728g(c6144jM30746b);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f27338o);
            if (!sendMessage(obtainMessage())) {
                throw new C6139e("Could not send handler message");
            }
            this.f27340q = true;
        } catch (Throwable th) {
            this.f27340q = false;
            throw th;
        }
    }
}
