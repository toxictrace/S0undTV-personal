package p125N7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import p098K7.AbstractC1492m;
import p160R6.C2267A;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: N7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1761c {

    /* JADX INFO: renamed from: a */
    private final C1762d f7785a;

    /* JADX INFO: renamed from: b */
    private final String f7786b;

    /* JADX INFO: renamed from: c */
    private boolean f7787c;

    /* JADX INFO: renamed from: d */
    private AbstractC1759a f7788d;

    /* JADX INFO: renamed from: e */
    private final List f7789e;

    /* JADX INFO: renamed from: f */
    private boolean f7790f;

    /* JADX INFO: renamed from: N7.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC1759a {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ InterfaceC6112a f7791e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z8, InterfaceC6112a interfaceC6112a) {
            super(str, z8);
            this.f7791e = interfaceC6112a;
        }

        @Override // p125N7.AbstractC1759a
        /* JADX INFO: renamed from: h */
        public long mo7941h() {
            this.f7791e.mo1354c();
            return -1L;
        }
    }

    /* JADX INFO: renamed from: N7.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends AbstractC1759a {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ InterfaceC6112a f7792e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, InterfaceC6112a interfaceC6112a) {
            super(str, false, 2, null);
            this.f7792e = interfaceC6112a;
        }

        @Override // p125N7.AbstractC1759a
        /* JADX INFO: renamed from: h */
        public long mo7941h() {
            return ((Number) this.f7792e.mo1354c()).longValue();
        }
    }

    public C1761c(C1762d c1762d, String str) {
        AbstractC6232n.m31003e(c1762d, "taskRunner");
        AbstractC6232n.m31003e(str, "name");
        this.f7785a = c1762d;
        this.f7786b = str;
        this.f7789e = new ArrayList();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m8395d(C1761c c1761c, String str, long j8, boolean z8, InterfaceC6112a interfaceC6112a, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            j8 = 0;
        }
        long j9 = j8;
        if ((i8 & 4) != 0) {
            z8 = true;
        }
        c1761c.m8399c(str, j9, z8, interfaceC6112a);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m8396m(C1761c c1761c, AbstractC1759a abstractC1759a, long j8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            j8 = 0;
        }
        c1761c.m8406k(abstractC1759a, j8);
    }

    /* JADX INFO: renamed from: a */
    public final void m8397a() {
        C1762d c1762d = this.f7785a;
        if (AbstractC1492m.f6149b && Thread.holdsLock(c1762d)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c1762d);
        }
        synchronized (this.f7785a) {
            try {
                if (m8398b()) {
                    this.f7785a.m8422j(this);
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8398b() {
        AbstractC1759a abstractC1759a = this.f7788d;
        if (abstractC1759a != null) {
            AbstractC6232n.m31000b(abstractC1759a);
            if (abstractC1759a.m8386c()) {
                this.f7790f = true;
            }
        }
        boolean z8 = false;
        for (int size = this.f7789e.size() - 1; -1 < size; size--) {
            if (((AbstractC1759a) this.f7789e.get(size)).m8386c()) {
                Logger loggerM8421i = this.f7785a.m8421i();
                AbstractC1759a abstractC1759a2 = (AbstractC1759a) this.f7789e.get(size);
                if (loggerM8421i.isLoggable(Level.FINE)) {
                    AbstractC1760b.m8394c(loggerM8421i, abstractC1759a2, this, "canceled");
                }
                this.f7789e.remove(size);
                z8 = true;
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: c */
    public final void m8399c(String str, long j8, boolean z8, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(interfaceC6112a, "block");
        m8406k(new a(str, z8, interfaceC6112a), j8);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1759a m8400e() {
        return this.f7788d;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m8401f() {
        return this.f7790f;
    }

    /* JADX INFO: renamed from: g */
    public final List m8402g() {
        return this.f7789e;
    }

    /* JADX INFO: renamed from: h */
    public final String m8403h() {
        return this.f7786b;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m8404i() {
        return this.f7787c;
    }

    /* JADX INFO: renamed from: j */
    public final C1762d m8405j() {
        return this.f7785a;
    }

    /* JADX INFO: renamed from: k */
    public final void m8406k(AbstractC1759a abstractC1759a, long j8) {
        AbstractC6232n.m31003e(abstractC1759a, "task");
        synchronized (this.f7785a) {
            if (!this.f7787c) {
                if (m8408n(abstractC1759a, j8, false)) {
                    this.f7785a.m8422j(this);
                }
                C2267A c2267a = C2267A.f9604a;
            } else if (abstractC1759a.m8386c()) {
                Logger loggerM8421i = this.f7785a.m8421i();
                if (loggerM8421i.isLoggable(Level.FINE)) {
                    AbstractC1760b.m8394c(loggerM8421i, abstractC1759a, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                Logger loggerM8421i2 = this.f7785a.m8421i();
                if (loggerM8421i2.isLoggable(Level.FINE)) {
                    AbstractC1760b.m8394c(loggerM8421i2, abstractC1759a, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m8407l(String str, long j8, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(interfaceC6112a, "block");
        m8406k(new b(str, interfaceC6112a), j8);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m8408n(AbstractC1759a abstractC1759a, long j8, boolean z8) {
        String str;
        AbstractC6232n.m31003e(abstractC1759a, "task");
        abstractC1759a.m8390g(this);
        long jMo8425b = this.f7785a.m8420h().mo8425b();
        long j9 = jMo8425b + j8;
        int iIndexOf = this.f7789e.indexOf(abstractC1759a);
        if (iIndexOf != -1) {
            if (abstractC1759a.m8388e() <= j9) {
                Logger loggerM8421i = this.f7785a.m8421i();
                if (loggerM8421i.isLoggable(Level.FINE)) {
                    AbstractC1760b.m8394c(loggerM8421i, abstractC1759a, this, "already scheduled");
                }
                return false;
            }
            this.f7789e.remove(iIndexOf);
        }
        abstractC1759a.m8391i(j9);
        Logger loggerM8421i2 = this.f7785a.m8421i();
        if (loggerM8421i2.isLoggable(Level.FINE)) {
            if (z8) {
                str = "run again after " + AbstractC1760b.m8393b(j9 - jMo8425b);
            } else {
                str = "scheduled after " + AbstractC1760b.m8393b(j9 - jMo8425b);
            }
            AbstractC1760b.m8394c(loggerM8421i2, abstractC1759a, this, str);
        }
        Iterator it = this.f7789e.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((AbstractC1759a) it.next()).m8388e() - jMo8425b > j8) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.f7789e.size();
        }
        this.f7789e.add(size, abstractC1759a);
        return size == 0;
    }

    /* JADX INFO: renamed from: o */
    public final void m8409o(AbstractC1759a abstractC1759a) {
        this.f7788d = abstractC1759a;
    }

    /* JADX INFO: renamed from: p */
    public final void m8410p(boolean z8) {
        this.f7790f = z8;
    }

    /* JADX INFO: renamed from: q */
    public final void m8411q() {
        C1762d c1762d = this.f7785a;
        if (AbstractC1492m.f6149b && Thread.holdsLock(c1762d)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c1762d);
        }
        synchronized (this.f7785a) {
            try {
                this.f7787c = true;
                if (m8398b()) {
                    this.f7785a.m8422j(this);
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return this.f7786b;
    }
}
