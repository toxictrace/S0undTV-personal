package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p174T2.AbstractC2441l;
import p281e3.C5974c;
import p301g3.C6196q;
import p301g3.C6198s;
import p301g3.InterfaceC6181b;
import p301g3.InterfaceC6182c;
import p301g3.InterfaceC6189j;
import p301g3.InterfaceC6191l;
import p301g3.InterfaceC6195p;
import p330j3.C6471h;
import p330j3.InterfaceC6467d;
import p339k3.AbstractC6525d;
import p339k3.InterfaceC6531j;
import p348l3.InterfaceC6572b;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: com.bumptech.glide.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacks2C4451o implements ComponentCallbacks2, InterfaceC6191l {

    /* JADX INFO: renamed from: n */
    protected final ComponentCallbacks2C4420d f20726n;

    /* JADX INFO: renamed from: o */
    protected final Context f20727o;

    /* JADX INFO: renamed from: p */
    final InterfaceC6189j f20728p;

    /* JADX INFO: renamed from: q */
    private final C6196q f20729q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC6195p f20730r;

    /* JADX INFO: renamed from: s */
    private final C6198s f20731s;

    /* JADX INFO: renamed from: t */
    private final Runnable f20732t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC6181b f20733u;

    /* JADX INFO: renamed from: v */
    private final CopyOnWriteArrayList f20734v;

    /* JADX INFO: renamed from: w */
    private C6471h f20735w;

    /* JADX INFO: renamed from: x */
    private boolean f20736x;

    /* JADX INFO: renamed from: y */
    private boolean f20737y;

    /* JADX INFO: renamed from: z */
    private static final C6471h f20725z = (C6471h) C6471h.m31732r0(Bitmap.class).mo7779T();

    /* JADX INFO: renamed from: A */
    private static final C6471h f20723A = (C6471h) C6471h.m31732r0(C5974c.class).mo7779T();

    /* JADX INFO: renamed from: B */
    private static final C6471h f20724B = (C6471h) ((C6471h) C6471h.m31733s0(AbstractC2441l.f10267c).mo7790c0(EnumC4429j.LOW)).mo7800k0(true);

    /* JADX INFO: renamed from: com.bumptech.glide.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C4451o componentCallbacks2C4451o = ComponentCallbacks2C4451o.this;
            componentCallbacks2C4451o.f20728p.mo30868e(componentCallbacks2C4451o);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.o$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c implements InterfaceC6181b.a {

        /* JADX INFO: renamed from: a */
        private final C6196q f20739a;

        c(C6196q c6196q) {
            this.f20739a = c6196q;
        }

        @Override // p301g3.InterfaceC6181b.a
        /* JADX INFO: renamed from: a */
        public void mo23341a(boolean z8) {
            if (z8) {
                synchronized (ComponentCallbacks2C4451o.this) {
                    this.f20739a.m30893e();
                }
            }
        }
    }

    public ComponentCallbacks2C4451o(ComponentCallbacks2C4420d componentCallbacks2C4420d, InterfaceC6189j interfaceC6189j, InterfaceC6195p interfaceC6195p, Context context) {
        this(componentCallbacks2C4420d, interfaceC6189j, interfaceC6195p, new C6196q(), componentCallbacks2C4420d.m23178h(), context);
    }

    /* JADX INFO: renamed from: C */
    private void m23327C(InterfaceC6531j interfaceC6531j) {
        boolean zM23330B = m23330B(interfaceC6531j);
        InterfaceC6467d interfaceC6467dMo23209a = interfaceC6531j.mo23209a();
        if (zM23330B || this.f20726n.m23184r(interfaceC6531j) || interfaceC6467dMo23209a == null) {
            return;
        }
        interfaceC6531j.mo23212d(null);
        interfaceC6467dMo23209a.clear();
    }

    /* JADX INFO: renamed from: q */
    private synchronized void m23328q() {
        try {
            Iterator it = this.f20731s.m30910l().iterator();
            while (it.hasNext()) {
                m23332p((InterfaceC6531j) it.next());
            }
            this.f20731s.m30909f();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: A */
    synchronized void m23329A(InterfaceC6531j interfaceC6531j, InterfaceC6467d interfaceC6467d) {
        this.f20731s.m30911m(interfaceC6531j);
        this.f20729q.m30895g(interfaceC6467d);
    }

    /* JADX INFO: renamed from: B */
    synchronized boolean m23330B(InterfaceC6531j interfaceC6531j) {
        InterfaceC6467d interfaceC6467dMo23209a = interfaceC6531j.mo23209a();
        if (interfaceC6467dMo23209a == null) {
            return true;
        }
        if (!this.f20729q.m30889a(interfaceC6467dMo23209a)) {
            return false;
        }
        this.f20731s.m30912o(interfaceC6531j);
        interfaceC6531j.mo23212d(null);
        return true;
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: b */
    public synchronized void mo23210b() {
        m23339y();
        this.f20731s.mo23210b();
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: e */
    public synchronized void mo23213e() {
        this.f20731s.mo23213e();
        m23328q();
        this.f20729q.m30890b();
        this.f20728p.mo30867d(this);
        this.f20728p.mo30867d(this.f20733u);
        AbstractC6726l.m32328y(this.f20732t);
        this.f20726n.m23188x(this);
    }

    /* JADX INFO: renamed from: f */
    public C4450n mo7840f(Class cls) {
        return new C4450n(this.f20726n, this, cls, this.f20727o);
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: i */
    public synchronized void mo23216i() {
        try {
            this.f20731s.mo23216i();
            if (this.f20737y) {
                m23328q();
            } else {
                m23338x();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public C4450n mo7841l() {
        return mo7840f(Bitmap.class).mo7785a(f20725z);
    }

    /* JADX INFO: renamed from: m */
    public C4450n mo7842m() {
        return mo7840f(Drawable.class);
    }

    /* JADX INFO: renamed from: o */
    public void m23331o(View view) {
        m23332p(new b(view));
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i8) {
        if (i8 == 60 && this.f20736x) {
            m23337w();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m23332p(InterfaceC6531j interfaceC6531j) {
        if (interfaceC6531j == null) {
            return;
        }
        m23327C(interfaceC6531j);
    }

    /* JADX INFO: renamed from: r */
    List m23333r() {
        return this.f20734v;
    }

    /* JADX INFO: renamed from: s */
    synchronized C6471h m23334s() {
        return this.f20735w;
    }

    /* JADX INFO: renamed from: t */
    AbstractC4452p m23335t(Class cls) {
        return this.f20726n.m23180j().m23195e(cls);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f20729q + ", treeNode=" + this.f20730r + "}";
    }

    /* JADX INFO: renamed from: u */
    public C4450n mo7843u(String str) {
        return mo7842m().mo7808F0(str);
    }

    /* JADX INFO: renamed from: v */
    public synchronized void m23336v() {
        this.f20729q.m30891c();
    }

    /* JADX INFO: renamed from: w */
    public synchronized void m23337w() {
        m23336v();
        Iterator it = this.f20730r.mo30873a().iterator();
        while (it.hasNext()) {
            ((ComponentCallbacks2C4451o) it.next()).m23336v();
        }
    }

    /* JADX INFO: renamed from: x */
    public synchronized void m23338x() {
        this.f20729q.m30892d();
    }

    /* JADX INFO: renamed from: y */
    public synchronized void m23339y() {
        this.f20729q.m30894f();
    }

    /* JADX INFO: renamed from: z */
    protected synchronized void mo7844z(C6471h c6471h) {
        this.f20735w = (C6471h) ((C6471h) c6471h.clone()).mo7787b();
    }

    ComponentCallbacks2C4451o(ComponentCallbacks2C4420d componentCallbacks2C4420d, InterfaceC6189j interfaceC6189j, InterfaceC6195p interfaceC6195p, C6196q c6196q, InterfaceC6182c interfaceC6182c, Context context) {
        this.f20731s = new C6198s();
        a aVar = new a();
        this.f20732t = aVar;
        this.f20726n = componentCallbacks2C4420d;
        this.f20728p = interfaceC6189j;
        this.f20730r = interfaceC6195p;
        this.f20729q = c6196q;
        this.f20727o = context;
        InterfaceC6181b interfaceC6181bMo30869a = interfaceC6182c.mo30869a(context.getApplicationContext(), new c(c6196q));
        this.f20733u = interfaceC6181bMo30869a;
        componentCallbacks2C4420d.m23183q(this);
        if (AbstractC6726l.m32321r()) {
            AbstractC6726l.m32327x(aVar);
        } else {
            interfaceC6189j.mo30868e(this);
        }
        interfaceC6189j.mo30868e(interfaceC6181bMo30869a);
        this.f20734v = new CopyOnWriteArrayList(componentCallbacks2C4420d.m23180j().m23193c());
        mo7844z(componentCallbacks2C4420d.m23180j().m23194d());
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends AbstractC6525d {
        b(View view) {
            super(view);
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: h */
        public void mo23215h(Drawable drawable) {
        }

        @Override // p339k3.AbstractC6525d
        /* JADX INFO: renamed from: o */
        protected void mo23340o(Drawable drawable) {
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: j */
        public void mo4256j(Object obj, InterfaceC6572b interfaceC6572b) {
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
