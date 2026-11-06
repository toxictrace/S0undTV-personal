package p386p4;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: p4.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6882P extends AbstractC6895l {

    /* JADX INFO: renamed from: a */
    private final Object f29866a = new Object();

    /* JADX INFO: renamed from: b */
    private final C6878L f29867b = new C6878L();

    /* JADX INFO: renamed from: c */
    private boolean f29868c;

    /* JADX INFO: renamed from: d */
    private volatile boolean f29869d;

    /* JADX INFO: renamed from: e */
    private Object f29870e;

    /* JADX INFO: renamed from: f */
    private Exception f29871f;

    C6882P() {
    }

    /* JADX INFO: renamed from: u */
    private final void m32754u() {
        AbstractC3261n.m14647n(this.f29868c, "Task is not yet complete");
    }

    /* JADX INFO: renamed from: v */
    private final void m32755v() {
        if (this.f29869d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    /* JADX INFO: renamed from: w */
    private final void m32756w() {
        if (this.f29868c) {
            throw C6887d.m32781a(this);
        }
    }

    /* JADX INFO: renamed from: x */
    private final void m32757x() {
        synchronized (this.f29866a) {
            try {
                if (this.f29868c) {
                    this.f29867b.m32752b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: a */
    public final AbstractC6895l mo32758a(Executor executor, InterfaceC6888e interfaceC6888e) {
        this.f29867b.m32751a(new C6868B(executor, interfaceC6888e));
        m32757x();
        return this;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: b */
    public final AbstractC6895l mo32759b(Executor executor, InterfaceC6889f interfaceC6889f) {
        this.f29867b.m32751a(new C6870D(executor, interfaceC6889f));
        m32757x();
        return this;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: c */
    public final AbstractC6895l mo32760c(InterfaceC6889f interfaceC6889f) {
        this.f29867b.m32751a(new C6870D(AbstractC6897n.f29876a, interfaceC6889f));
        m32757x();
        return this;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: d */
    public final AbstractC6895l mo32761d(Executor executor, InterfaceC6890g interfaceC6890g) {
        this.f29867b.m32751a(new C6872F(executor, interfaceC6890g));
        m32757x();
        return this;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: e */
    public final AbstractC6895l mo32762e(InterfaceC6890g interfaceC6890g) {
        mo32761d(AbstractC6897n.f29876a, interfaceC6890g);
        return this;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: f */
    public final AbstractC6895l mo32763f(Executor executor, InterfaceC6891h interfaceC6891h) {
        this.f29867b.m32751a(new C6874H(executor, interfaceC6891h));
        m32757x();
        return this;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: g */
    public final AbstractC6895l mo32764g(Executor executor, InterfaceC6886c interfaceC6886c) {
        C6882P c6882p = new C6882P();
        this.f29867b.m32751a(new C6907x(executor, interfaceC6886c, c6882p));
        m32757x();
        return c6882p;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: h */
    public final AbstractC6895l mo32765h(Executor executor, InterfaceC6886c interfaceC6886c) {
        C6882P c6882p = new C6882P();
        this.f29867b.m32751a(new C6909z(executor, interfaceC6886c, c6882p));
        m32757x();
        return c6882p;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: i */
    public final Exception mo32766i() {
        Exception exc;
        synchronized (this.f29866a) {
            exc = this.f29871f;
        }
        return exc;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: j */
    public final Object mo32767j() {
        Object obj;
        synchronized (this.f29866a) {
            try {
                m32754u();
                m32755v();
                Exception exc = this.f29871f;
                if (exc != null) {
                    throw new C6893j(exc);
                }
                obj = this.f29870e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: k */
    public final boolean mo32768k() {
        return this.f29869d;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: l */
    public final boolean mo32769l() {
        boolean z8;
        synchronized (this.f29866a) {
            z8 = this.f29868c;
        }
        return z8;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: m */
    public final boolean mo32770m() {
        boolean z8;
        synchronized (this.f29866a) {
            try {
                z8 = false;
                if (this.f29868c && !this.f29869d && this.f29871f == null) {
                    z8 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: n */
    public final AbstractC6895l mo32771n(Executor executor, InterfaceC6894k interfaceC6894k) {
        C6882P c6882p = new C6882P();
        this.f29867b.m32751a(new C6876J(executor, interfaceC6894k, c6882p));
        m32757x();
        return c6882p;
    }

    @Override // p386p4.AbstractC6895l
    /* JADX INFO: renamed from: o */
    public final AbstractC6895l mo32772o(InterfaceC6894k interfaceC6894k) {
        Executor executor = AbstractC6897n.f29876a;
        C6882P c6882p = new C6882P();
        this.f29867b.m32751a(new C6876J(executor, interfaceC6894k, c6882p));
        m32757x();
        return c6882p;
    }

    /* JADX INFO: renamed from: p */
    public final void m32773p(Exception exc) {
        AbstractC3261n.m14644k(exc, "Exception must not be null");
        synchronized (this.f29866a) {
            m32756w();
            this.f29868c = true;
            this.f29871f = exc;
        }
        this.f29867b.m32752b(this);
    }

    /* JADX INFO: renamed from: q */
    public final void m32774q(Object obj) {
        synchronized (this.f29866a) {
            m32756w();
            this.f29868c = true;
            this.f29870e = obj;
        }
        this.f29867b.m32752b(this);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m32775r() {
        synchronized (this.f29866a) {
            try {
                if (this.f29868c) {
                    return false;
                }
                this.f29868c = true;
                this.f29869d = true;
                this.f29867b.m32752b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m32776s(Exception exc) {
        AbstractC3261n.m14644k(exc, "Exception must not be null");
        synchronized (this.f29866a) {
            try {
                if (this.f29868c) {
                    return false;
                }
                this.f29868c = true;
                this.f29871f = exc;
                this.f29867b.m32752b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m32777t(Object obj) {
        synchronized (this.f29866a) {
            try {
                if (this.f29868c) {
                    return false;
                }
                this.f29868c = true;
                this.f29870e = obj;
                this.f29867b.m32752b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
