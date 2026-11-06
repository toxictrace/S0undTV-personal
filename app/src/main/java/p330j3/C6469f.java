package p330j3;

import android.graphics.drawable.Drawable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p156R2.EnumC2248a;
import p174T2.C2448s;
import p339k3.InterfaceC6530i;
import p339k3.InterfaceC6531j;
import p348l3.InterfaceC6572b;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: j3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6469f implements InterfaceFutureC6466c, InterfaceC6470g {

    /* JADX INFO: renamed from: x */
    private static final a f28560x = new a();

    /* JADX INFO: renamed from: n */
    private final int f28561n;

    /* JADX INFO: renamed from: o */
    private final int f28562o;

    /* JADX INFO: renamed from: p */
    private final boolean f28563p;

    /* JADX INFO: renamed from: q */
    private final a f28564q;

    /* JADX INFO: renamed from: r */
    private Object f28565r;

    /* JADX INFO: renamed from: s */
    private InterfaceC6467d f28566s;

    /* JADX INFO: renamed from: t */
    private boolean f28567t;

    /* JADX INFO: renamed from: u */
    private boolean f28568u;

    /* JADX INFO: renamed from: v */
    private boolean f28569v;

    /* JADX INFO: renamed from: w */
    private C2448s f28570w;

    /* JADX INFO: renamed from: j3.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        a() {
        }

        /* JADX INFO: renamed from: a */
        void m31729a(Object obj) {
            obj.notifyAll();
        }

        /* JADX INFO: renamed from: b */
        void m31730b(Object obj, long j8) throws InterruptedException {
            obj.wait(j8);
        }
    }

    public C6469f(int i8, int i9) {
        this(i8, i9, true, f28560x);
    }

    /* JADX INFO: renamed from: o */
    private synchronized Object m31728o(Long l8) {
        try {
            if (this.f28563p && !isDone()) {
                AbstractC6726l.m32304a();
            }
            if (this.f28567t) {
                throw new CancellationException();
            }
            if (this.f28569v) {
                throw new ExecutionException(this.f28570w);
            }
            if (this.f28568u) {
                return this.f28565r;
            }
            if (l8 == null) {
                this.f28564q.m31730b(this, 0L);
            } else if (l8.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l8.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f28564q.m31730b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f28569v) {
                throw new ExecutionException(this.f28570w);
            }
            if (this.f28567t) {
                throw new CancellationException();
            }
            if (!this.f28568u) {
                throw new TimeoutException();
            }
            return this.f28565r;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC6467d mo23209a() {
        return this.f28566s;
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: c */
    public void mo23211c(InterfaceC6530i interfaceC6530i) {
        interfaceC6530i.mo31760e(this.f28561n, this.f28562o);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z8) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f28567t = true;
                this.f28564q.m31729a(this);
                InterfaceC6467d interfaceC6467d = null;
                if (z8) {
                    InterfaceC6467d interfaceC6467d2 = this.f28566s;
                    this.f28566s = null;
                    interfaceC6467d = interfaceC6467d2;
                }
                if (interfaceC6467d != null) {
                    interfaceC6467d.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: d */
    public synchronized void mo23212d(InterfaceC6467d interfaceC6467d) {
        this.f28566s = interfaceC6467d;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        try {
            return m31728o(null);
        } catch (TimeoutException e9) {
            throw new AssertionError(e9);
        }
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: h */
    public synchronized void mo23215h(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f28567t;
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        return this.f28567t || this.f28568u || this.f28569v;
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: j */
    public synchronized void mo4256j(Object obj, InterfaceC6572b interfaceC6572b) {
    }

    @Override // p330j3.InterfaceC6470g
    /* JADX INFO: renamed from: l */
    public synchronized boolean mo4208l(Object obj, Object obj2, InterfaceC6531j interfaceC6531j, EnumC2248a enumC2248a, boolean z8) {
        this.f28568u = true;
        this.f28565r = obj;
        this.f28564q.m31729a(this);
        return false;
    }

    @Override // p330j3.InterfaceC6470g
    /* JADX INFO: renamed from: m */
    public synchronized boolean mo4209m(C2448s c2448s, Object obj, InterfaceC6531j interfaceC6531j, boolean z8) {
        this.f28569v = true;
        this.f28570w = c2448s;
        this.f28564q.m31729a(this);
        return false;
    }

    public String toString() {
        InterfaceC6467d interfaceC6467d;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                interfaceC6467d = null;
                if (this.f28567t) {
                    str = "CANCELLED";
                } else if (this.f28569v) {
                    str = "FAILURE";
                } else if (this.f28568u) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    interfaceC6467d = this.f28566s;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC6467d == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + interfaceC6467d + "]]";
    }

    C6469f(int i8, int i9, boolean z8, a aVar) {
        this.f28561n = i8;
        this.f28562o = i9;
        this.f28563p = z8;
        this.f28564q = aVar;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j8, TimeUnit timeUnit) {
        return m31728o(Long.valueOf(timeUnit.toMillis(j8)));
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: b */
    public void mo23210b() {
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: e */
    public void mo23213e() {
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: i */
    public void mo23216i() {
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: g */
    public void mo23214g(InterfaceC6530i interfaceC6530i) {
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: k */
    public void mo23217k(Drawable drawable) {
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: n */
    public void mo4257n(Drawable drawable) {
    }
}
