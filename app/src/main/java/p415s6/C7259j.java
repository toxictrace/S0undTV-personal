package p415s6;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import p141P5.AbstractC1983j;
import p141P5.C1990q;
import p186U5.AbstractC2560k;
import p424t6.C7363g;
import p424t6.InterfaceC7372p;

/* JADX INFO: renamed from: s6.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7259j {

    /* JADX INFO: renamed from: k */
    private static final String f31413k = "j";

    /* JADX INFO: renamed from: a */
    private C7363g f31414a;

    /* JADX INFO: renamed from: b */
    private HandlerThread f31415b;

    /* JADX INFO: renamed from: c */
    private Handler f31416c;

    /* JADX INFO: renamed from: d */
    private C7256g f31417d;

    /* JADX INFO: renamed from: e */
    private Handler f31418e;

    /* JADX INFO: renamed from: f */
    private Rect f31419f;

    /* JADX INFO: renamed from: g */
    private boolean f31420g = false;

    /* JADX INFO: renamed from: h */
    private final Object f31421h = new Object();

    /* JADX INFO: renamed from: i */
    private final Handler.Callback f31422i = new a();

    /* JADX INFO: renamed from: j */
    private final InterfaceC7372p f31423j = new b();

    /* JADX INFO: renamed from: s6.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == AbstractC2560k.f10883e) {
                C7259j.this.m34057g((C7267r) message.obj);
                return true;
            }
            if (i8 != AbstractC2560k.f10887i) {
                return true;
            }
            C7259j.this.m34058h();
            return true;
        }
    }

    /* JADX INFO: renamed from: s6.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements InterfaceC7372p {
        b() {
        }

        @Override // p424t6.InterfaceC7372p
        /* JADX INFO: renamed from: a */
        public void mo34064a(Exception exc) {
            synchronized (C7259j.this.f31421h) {
                try {
                    if (C7259j.this.f31420g) {
                        C7259j.this.f31416c.obtainMessage(AbstractC2560k.f10887i).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p424t6.InterfaceC7372p
        /* JADX INFO: renamed from: b */
        public void mo34065b(C7267r c7267r) {
            synchronized (C7259j.this.f31421h) {
                try {
                    if (C7259j.this.f31420g) {
                        C7259j.this.f31416c.obtainMessage(AbstractC2560k.f10883e, c7267r).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public C7259j(C7363g c7363g, C7256g c7256g, Handler handler) {
        AbstractC7268s.m34090a();
        this.f31414a = c7363g;
        this.f31417d = c7256g;
        this.f31418e = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m34057g(C7267r c7267r) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        c7267r.m34087d(this.f31419f);
        AbstractC1983j abstractC1983jM34059f = m34059f(c7267r);
        C1990q c1990qM34047c = abstractC1983jM34059f != null ? this.f31417d.m34047c(abstractC1983jM34059f) : null;
        if (c1990qM34047c != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Log.d(f31413k, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (this.f31418e != null) {
                Message messageObtain = Message.obtain(this.f31418e, AbstractC2560k.f10885g, new C7252c(c1990qM34047c, c7267r));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.f31418e;
            if (handler != null) {
                Message.obtain(handler, AbstractC2560k.f10884f).sendToTarget();
            }
        }
        if (this.f31418e != null) {
            Message.obtain(this.f31418e, AbstractC2560k.f10886h, C7252c.m34041e(this.f31417d.m34048d(), c7267r)).sendToTarget();
        }
        m34058h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m34058h() {
        this.f31414a.m34647s(this.f31423j);
    }

    /* JADX INFO: renamed from: f */
    protected AbstractC1983j m34059f(C7267r c7267r) {
        if (this.f31419f == null) {
            return null;
        }
        return c7267r.m34084a();
    }

    /* JADX INFO: renamed from: i */
    public void m34060i(Rect rect) {
        this.f31419f = rect;
    }

    /* JADX INFO: renamed from: j */
    public void m34061j(C7256g c7256g) {
        this.f31417d = c7256g;
    }

    /* JADX INFO: renamed from: k */
    public void m34062k() {
        AbstractC7268s.m34090a();
        HandlerThread handlerThread = new HandlerThread(f31413k);
        this.f31415b = handlerThread;
        handlerThread.start();
        this.f31416c = new Handler(this.f31415b.getLooper(), this.f31422i);
        this.f31420g = true;
        m34058h();
    }

    /* JADX INFO: renamed from: l */
    public void m34063l() {
        AbstractC7268s.m34090a();
        synchronized (this.f31421h) {
            this.f31420g = false;
            this.f31416c.removeCallbacksAndMessages(null);
            this.f31415b.quit();
        }
    }
}
