package p010B0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: B0.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0125P implements InterfaceC0167q {

    /* JADX INFO: renamed from: b */
    private static final List f442b = new ArrayList(50);

    /* JADX INFO: renamed from: a */
    private final Handler f443a;

    /* JADX INFO: renamed from: B0.P$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC0167q.a {

        /* JADX INFO: renamed from: a */
        private Message f444a;

        /* JADX INFO: renamed from: b */
        private C0125P f445b;

        private b() {
        }

        /* JADX INFO: renamed from: b */
        private void m266b() {
            this.f444a = null;
            this.f445b = null;
            C0125P.m251q(this);
        }

        @Override // p010B0.InterfaceC0167q.a
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            ((Message) AbstractC1315o.m5662p(this.f444a)).sendToTarget();
            m266b();
        }

        /* JADX INFO: renamed from: c */
        public boolean m268c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) AbstractC1315o.m5662p(this.f444a));
            m266b();
            return zSendMessageAtFrontOfQueue;
        }

        /* JADX INFO: renamed from: d */
        public b m269d(Message message, C0125P c0125p) {
            this.f444a = message;
            this.f445b = c0125p;
            return this;
        }
    }

    public C0125P(Handler handler) {
        this.f443a = handler;
    }

    /* JADX INFO: renamed from: p */
    private static b m250p() {
        b bVar;
        List list = f442b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : (b) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static void m251q(b bVar) {
        List list = f442b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: a */
    public boolean mo252a(Runnable runnable) {
        return this.f443a.post(runnable);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: b */
    public InterfaceC0167q.a mo253b(int i8, int i9, int i10) {
        return m250p().m269d(this.f443a.obtainMessage(i8, i9, i10), this);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: c */
    public boolean mo254c(int i8, int i9) {
        return this.f443a.sendEmptyMessageDelayed(i8, i9);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: d */
    public InterfaceC0167q.a mo255d(int i8) {
        return m250p().m269d(this.f443a.obtainMessage(i8), this);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: e */
    public boolean mo256e(int i8) {
        AbstractC1315o.m5650d(i8 != 0);
        return this.f443a.hasMessages(i8);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: f */
    public boolean mo257f(Runnable runnable, long j8) {
        return this.f443a.postDelayed(runnable, j8);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: g */
    public boolean mo258g(int i8) {
        return this.f443a.sendEmptyMessage(i8);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: h */
    public InterfaceC0167q.a mo259h(int i8, int i9, int i10, Object obj) {
        return m250p().m269d(this.f443a.obtainMessage(i8, i9, i10, obj), this);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: i */
    public boolean mo260i(InterfaceC0167q.a aVar) {
        return ((b) aVar).m268c(this.f443a);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: j */
    public boolean mo261j(int i8, long j8) {
        return this.f443a.sendEmptyMessageAtTime(i8, j8);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: k */
    public void mo262k(int i8) {
        AbstractC1315o.m5650d(i8 != 0);
        this.f443a.removeMessages(i8);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: l */
    public InterfaceC0167q.a mo263l(int i8, Object obj) {
        return m250p().m269d(this.f443a.obtainMessage(i8, obj), this);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: m */
    public void mo264m(Object obj) {
        this.f443a.removeCallbacksAndMessages(obj);
    }

    @Override // p010B0.InterfaceC0167q
    /* JADX INFO: renamed from: n */
    public Looper mo265n() {
        return this.f443a.getLooper();
    }
}
