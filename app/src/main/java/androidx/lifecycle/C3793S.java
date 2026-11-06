package androidx.lifecycle;

import android.os.Handler;
import android.os.Looper;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3793S {

    /* JADX INFO: renamed from: a */
    private final C3823t f17249a;

    /* JADX INFO: renamed from: b */
    private final Handler f17250b;

    /* JADX INFO: renamed from: c */
    private a f17251c;

    /* JADX INFO: renamed from: androidx.lifecycle.S$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: n */
        private final C3823t f17252n;

        /* JADX INFO: renamed from: o */
        private final AbstractC3816m.a f17253o;

        /* JADX INFO: renamed from: p */
        private boolean f17254p;

        public a(C3823t c3823t, AbstractC3816m.a aVar) {
            AbstractC6232n.m31003e(c3823t, "registry");
            AbstractC6232n.m31003e(aVar, "event");
            this.f17252n = c3823t;
            this.f17253o = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f17254p) {
                return;
            }
            this.f17252n.m19038l(this.f17253o);
            this.f17254p = true;
        }
    }

    public C3793S(InterfaceC3820q interfaceC3820q) {
        AbstractC6232n.m31003e(interfaceC3820q, "provider");
        this.f17249a = new C3823t(interfaceC3820q);
        this.f17250b = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: f */
    private final void m18951f(AbstractC3816m.a aVar) {
        a aVar2 = this.f17251c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f17249a, aVar);
        this.f17251c = aVar3;
        this.f17250b.postAtFrontOfQueue(aVar3);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC3816m m18952a() {
        return this.f17249a;
    }

    /* JADX INFO: renamed from: b */
    public void m18953b() {
        m18951f(AbstractC3816m.a.ON_START);
    }

    /* JADX INFO: renamed from: c */
    public void m18954c() {
        m18951f(AbstractC3816m.a.ON_CREATE);
    }

    /* JADX INFO: renamed from: d */
    public void m18955d() {
        m18951f(AbstractC3816m.a.ON_STOP);
        m18951f(AbstractC3816m.a.ON_DESTROY);
    }

    /* JADX INFO: renamed from: e */
    public void m18956e() {
        m18951f(AbstractC3816m.a.ON_START);
    }
}
