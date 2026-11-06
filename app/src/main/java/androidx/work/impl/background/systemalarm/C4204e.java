package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p320i2.AbstractC6340v;
import p329j2.AbstractC6463z;
import p329j2.C6425O;
import p329j2.C6428S;
import p329j2.C6457t;
import p329j2.InterfaceC6411A;
import p329j2.InterfaceC6423M;
import p329j2.InterfaceC6443f;
import p402r2.C7114n;
import p411s2.AbstractC7197E;
import p411s2.C7203K;
import p420t2.InterfaceC7330c;
import p420t2.InterfaceExecutorC7328a;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4204e implements InterfaceC6443f {

    /* JADX INFO: renamed from: y */
    static final String f19740y = AbstractC6340v.m31331i("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: n */
    final Context f19741n;

    /* JADX INFO: renamed from: o */
    final InterfaceC7330c f19742o;

    /* JADX INFO: renamed from: p */
    private final C7203K f19743p;

    /* JADX INFO: renamed from: q */
    private final C6457t f19744q;

    /* JADX INFO: renamed from: r */
    private final C6428S f19745r;

    /* JADX INFO: renamed from: s */
    final C4201b f19746s;

    /* JADX INFO: renamed from: t */
    final List f19747t;

    /* JADX INFO: renamed from: u */
    Intent f19748u;

    /* JADX INFO: renamed from: v */
    private c f19749v;

    /* JADX INFO: renamed from: w */
    private InterfaceC6411A f19750w;

    /* JADX INFO: renamed from: x */
    private final InterfaceC6423M f19751x;

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executorMo34562b;
            d dVar;
            synchronized (C4204e.this.f19747t) {
                C4204e c4204e = C4204e.this;
                c4204e.f19748u = (Intent) c4204e.f19747t.get(0);
            }
            Intent intent = C4204e.this.f19748u;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = C4204e.this.f19748u.getIntExtra("KEY_START_ID", 0);
                AbstractC6340v abstractC6340vM31329e = AbstractC6340v.m31329e();
                String str = C4204e.f19740y;
                abstractC6340vM31329e.mo31332a(str, "Processing command " + C4204e.this.f19748u + ", " + intExtra);
                PowerManager.WakeLock wakeLockM33958b = AbstractC7197E.m33958b(C4204e.this.f19741n, action + " (" + intExtra + ")");
                try {
                    AbstractC6340v.m31329e().mo31332a(str, "Acquiring operation wake lock (" + action + ") " + wakeLockM33958b);
                    wakeLockM33958b.acquire();
                    C4204e c4204e2 = C4204e.this;
                    c4204e2.f19746s.m22128o(c4204e2.f19748u, intExtra, c4204e2);
                    AbstractC6340v.m31329e().mo31332a(str, "Releasing operation wake lock (" + action + ") " + wakeLockM33958b);
                    wakeLockM33958b.release();
                    executorMo34562b = C4204e.this.f19742o.mo34562b();
                    dVar = new d(C4204e.this);
                } catch (Throwable th) {
                    try {
                        AbstractC6340v abstractC6340vM31329e2 = AbstractC6340v.m31329e();
                        String str2 = C4204e.f19740y;
                        abstractC6340vM31329e2.mo31335d(str2, "Unexpected error in onHandleIntent", th);
                        AbstractC6340v.m31329e().mo31332a(str2, "Releasing operation wake lock (" + action + ") " + wakeLockM33958b);
                        wakeLockM33958b.release();
                        executorMo34562b = C4204e.this.f19742o.mo34562b();
                        dVar = new d(C4204e.this);
                    } catch (Throwable th2) {
                        AbstractC6340v.m31329e().mo31332a(C4204e.f19740y, "Releasing operation wake lock (" + action + ") " + wakeLockM33958b);
                        wakeLockM33958b.release();
                        C4204e.this.f19742o.mo34562b().execute(new d(C4204e.this));
                        throw th2;
                    }
                }
                executorMo34562b.execute(dVar);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements Runnable {

        /* JADX INFO: renamed from: n */
        private final C4204e f19753n;

        /* JADX INFO: renamed from: o */
        private final Intent f19754o;

        /* JADX INFO: renamed from: p */
        private final int f19755p;

        b(C4204e c4204e, Intent intent, int i8) {
            this.f19753n = c4204e;
            this.f19754o = intent;
            this.f19755p = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19753n.m22142a(this.f19754o, this.f19755p);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface c {
        /* JADX INFO: renamed from: a */
        void mo22107a();
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d implements Runnable {

        /* JADX INFO: renamed from: n */
        private final C4204e f19756n;

        d(C4204e c4204e) {
            this.f19756n = c4204e;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19756n.m22143c();
        }
    }

    C4204e(Context context) {
        this(context, null, null, null);
    }

    /* JADX INFO: renamed from: b */
    private void m22139b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m22140j(String str) {
        m22139b();
        synchronized (this.f19747t) {
            try {
                Iterator it = this.f19747t.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m22141l() {
        m22139b();
        PowerManager.WakeLock wakeLockM33958b = AbstractC7197E.m33958b(this.f19741n, "ProcessCommand");
        try {
            wakeLockM33958b.acquire();
            this.f19745r.m31576r().mo34564d(new a());
        } finally {
            wakeLockM33958b.release();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m22142a(Intent intent, int i8) {
        AbstractC6340v abstractC6340vM31329e = AbstractC6340v.m31329e();
        String str = f19740y;
        abstractC6340vM31329e.mo31332a(str, "Adding command " + intent + " (" + i8 + ")");
        m22139b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            AbstractC6340v.m31329e().mo31339k(str, "Unknown command. Ignoring");
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && m22140j("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i8);
        synchronized (this.f19747t) {
            try {
                boolean zIsEmpty = this.f19747t.isEmpty();
                this.f19747t.add(intent);
                if (zIsEmpty) {
                    m22141l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    void m22143c() {
        AbstractC6340v abstractC6340vM31329e = AbstractC6340v.m31329e();
        String str = f19740y;
        abstractC6340vM31329e.mo31332a(str, "Checking if commands are complete.");
        m22139b();
        synchronized (this.f19747t) {
            try {
                if (this.f19748u != null) {
                    AbstractC6340v.m31329e().mo31332a(str, "Removing command " + this.f19748u);
                    if (!((Intent) this.f19747t.remove(0)).equals(this.f19748u)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f19748u = null;
                }
                InterfaceExecutorC7328a interfaceExecutorC7328aMo34563c = this.f19742o.mo34563c();
                if (!this.f19746s.m22127n() && this.f19747t.isEmpty() && !interfaceExecutorC7328aMo34563c.mo33956n0()) {
                    AbstractC6340v.m31329e().mo31332a(str, "No more commands & intents.");
                    c cVar = this.f19749v;
                    if (cVar != null) {
                        cVar.mo22107a();
                    }
                } else if (!this.f19747t.isEmpty()) {
                    m22141l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    C6457t m22144d() {
        return this.f19744q;
    }

    @Override // p329j2.InterfaceC6443f
    /* JADX INFO: renamed from: e */
    public void mo22126e(C7114n c7114n, boolean z8) {
        this.f19742o.mo34562b().execute(new b(this, C4201b.m22114c(this.f19741n, c7114n, z8), 0));
    }

    /* JADX INFO: renamed from: f */
    InterfaceC7330c m22145f() {
        return this.f19742o;
    }

    /* JADX INFO: renamed from: g */
    C6428S m22146g() {
        return this.f19745r;
    }

    /* JADX INFO: renamed from: h */
    C7203K m22147h() {
        return this.f19743p;
    }

    /* JADX INFO: renamed from: i */
    InterfaceC6423M m22148i() {
        return this.f19751x;
    }

    /* JADX INFO: renamed from: k */
    void m22149k() {
        AbstractC6340v.m31329e().mo31332a(f19740y, "Destroying SystemAlarmDispatcher");
        this.f19744q.m31659m(this);
        this.f19749v = null;
    }

    /* JADX INFO: renamed from: m */
    void m22150m(c cVar) {
        if (this.f19749v != null) {
            AbstractC6340v.m31329e().mo31334c(f19740y, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.f19749v = cVar;
        }
    }

    C4204e(Context context, C6457t c6457t, C6428S c6428s, InterfaceC6423M interfaceC6423M) {
        Context applicationContext = context.getApplicationContext();
        this.f19741n = applicationContext;
        this.f19750w = AbstractC6463z.m31670b();
        c6428s = c6428s == null ? C6428S.m31566l(context) : c6428s;
        this.f19745r = c6428s;
        this.f19746s = new C4201b(applicationContext, c6428s.m31570j().m22007a(), this.f19750w);
        this.f19743p = new C7203K(c6428s.m31570j().m22017k());
        c6457t = c6457t == null ? c6428s.m31572n() : c6457t;
        this.f19744q = c6457t;
        InterfaceC7330c interfaceC7330cM31576r = c6428s.m31576r();
        this.f19742o = interfaceC7330cM31576r;
        this.f19751x = interfaceC6423M == null ? new C6425O(c6457t, interfaceC7330cM31576r) : interfaceC6423M;
        c6457t.m31655e(this);
        this.f19747t = new ArrayList();
        this.f19748u = null;
    }
}
