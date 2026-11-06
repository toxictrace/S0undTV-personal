package androidx.lifecycle;

import java.util.Map;
import p371o.C6755c;
import p381p.C6839a;

/* JADX INFO: renamed from: androidx.lifecycle.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3828y {

    /* JADX INFO: renamed from: k */
    static final Object f17324k = new Object();

    /* JADX INFO: renamed from: a */
    final Object f17325a;

    /* JADX INFO: renamed from: b */
    private C6839a f17326b;

    /* JADX INFO: renamed from: c */
    int f17327c;

    /* JADX INFO: renamed from: d */
    private boolean f17328d;

    /* JADX INFO: renamed from: e */
    private volatile Object f17329e;

    /* JADX INFO: renamed from: f */
    volatile Object f17330f;

    /* JADX INFO: renamed from: g */
    private int f17331g;

    /* JADX INFO: renamed from: h */
    private boolean f17332h;

    /* JADX INFO: renamed from: i */
    private boolean f17333i;

    /* JADX INFO: renamed from: j */
    private final Runnable f17334j;

    /* JADX INFO: renamed from: androidx.lifecycle.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (AbstractC3828y.this.f17325a) {
                obj = AbstractC3828y.this.f17330f;
                AbstractC3828y.this.f17330f = AbstractC3828y.f17324k;
            }
            AbstractC3828y.this.mo18898j(obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.y$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b extends c {
        b(InterfaceC3777B interfaceC3777B) {
            super(interfaceC3777B);
        }

        @Override // androidx.lifecycle.AbstractC3828y.c
        /* JADX INFO: renamed from: c */
        boolean mo19062c() {
            return true;
        }
    }

    public AbstractC3828y(Object obj) {
        this.f17325a = new Object();
        this.f17326b = new C6839a();
        this.f17327c = 0;
        this.f17330f = f17324k;
        this.f17334j = new a();
        this.f17329e = obj;
        this.f17331g = 0;
    }

    /* JADX INFO: renamed from: a */
    static void m19054a(String str) {
        if (C6755c.m32394g().mo32396b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* JADX INFO: renamed from: c */
    private void m19055c(c cVar) {
        if (cVar.f17338b) {
            if (!cVar.mo19062c()) {
                cVar.m19063a(false);
                return;
            }
            int i8 = cVar.f17339c;
            int i9 = this.f17331g;
            if (i8 >= i9) {
                return;
            }
            cVar.f17339c = i9;
            cVar.f17337a.mo17127a(this.f17329e);
        }
    }

    /* JADX INFO: renamed from: b */
    void m19056b(int i8) {
        int i9 = this.f17327c;
        this.f17327c = i8 + i9;
        if (this.f17328d) {
            return;
        }
        this.f17328d = true;
        while (true) {
            try {
                int i10 = this.f17327c;
                if (i9 == i10) {
                    this.f17328d = false;
                    return;
                }
                boolean z8 = i9 == 0 && i10 > 0;
                boolean z9 = i9 > 0 && i10 == 0;
                if (z8) {
                    m19059f();
                } else if (z9) {
                    m19060g();
                }
                i9 = i10;
            } catch (Throwable th) {
                this.f17328d = false;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    void m19057d(c cVar) {
        if (this.f17332h) {
            this.f17333i = true;
            return;
        }
        this.f17332h = true;
        do {
            this.f17333i = false;
            if (cVar != null) {
                m19055c(cVar);
                cVar = null;
            } else {
                C6839a.c cVarM32680d = this.f17326b.m32680d();
                while (cVarM32680d.hasNext()) {
                    m19055c((c) ((Map.Entry) cVarM32680d.next()).getValue());
                    if (this.f17333i) {
                        break;
                    }
                }
            }
        } while (this.f17333i);
        this.f17332h = false;
    }

    /* JADX INFO: renamed from: e */
    public void m19058e(InterfaceC3777B interfaceC3777B) {
        m19054a("observeForever");
        b bVar = new b(interfaceC3777B);
        if (((c) this.f17326b.m32682f(interfaceC3777B, bVar)) != null) {
            return;
        }
        bVar.m19063a(true);
    }

    /* JADX INFO: renamed from: h */
    protected void mo18897h(Object obj) {
        boolean z8;
        synchronized (this.f17325a) {
            z8 = this.f17330f == f17324k;
            this.f17330f = obj;
        }
        if (z8) {
            C6755c.m32394g().mo32397c(this.f17334j);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m19061i(InterfaceC3777B interfaceC3777B) {
        m19054a("removeObserver");
        c cVar = (c) this.f17326b.m32683l(interfaceC3777B);
        if (cVar == null) {
            return;
        }
        cVar.m19064b();
        cVar.m19063a(false);
    }

    /* JADX INFO: renamed from: j */
    protected void mo18898j(Object obj) {
        m19054a("setValue");
        this.f17331g++;
        this.f17329e = obj;
        m19057d(null);
    }

    public AbstractC3828y() {
        this.f17325a = new Object();
        this.f17326b = new C6839a();
        this.f17327c = 0;
        Object obj = f17324k;
        this.f17330f = obj;
        this.f17334j = new a();
        this.f17329e = obj;
        this.f17331g = -1;
    }

    /* JADX INFO: renamed from: androidx.lifecycle.y$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private abstract class c {

        /* JADX INFO: renamed from: a */
        final InterfaceC3777B f17337a;

        /* JADX INFO: renamed from: b */
        boolean f17338b;

        /* JADX INFO: renamed from: c */
        int f17339c = -1;

        c(InterfaceC3777B interfaceC3777B) {
            this.f17337a = interfaceC3777B;
        }

        /* JADX INFO: renamed from: a */
        void m19063a(boolean z8) {
            if (z8 == this.f17338b) {
                return;
            }
            this.f17338b = z8;
            AbstractC3828y.this.m19056b(z8 ? 1 : -1);
            if (this.f17338b) {
                AbstractC3828y.this.m19057d(this);
            }
        }

        /* JADX INFO: renamed from: c */
        abstract boolean mo19062c();

        /* JADX INFO: renamed from: b */
        void m19064b() {
        }
    }

    /* JADX INFO: renamed from: f */
    protected void m19059f() {
    }

    /* JADX INFO: renamed from: g */
    protected void m19060g() {
    }
}
