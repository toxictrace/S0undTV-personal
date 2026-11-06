package p046F0;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: F0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0461k implements InterfaceC0457g {

    /* JADX INFO: renamed from: a */
    private final Thread f1852a;

    /* JADX INFO: renamed from: e */
    private final C0459i[] f1856e;

    /* JADX INFO: renamed from: f */
    private final AbstractC0460j[] f1857f;

    /* JADX INFO: renamed from: g */
    private int f1858g;

    /* JADX INFO: renamed from: h */
    private int f1859h;

    /* JADX INFO: renamed from: i */
    private C0459i f1860i;

    /* JADX INFO: renamed from: j */
    private AbstractC0458h f1861j;

    /* JADX INFO: renamed from: k */
    private boolean f1862k;

    /* JADX INFO: renamed from: l */
    private boolean f1863l;

    /* JADX INFO: renamed from: m */
    private int f1864m;

    /* JADX INFO: renamed from: o */
    private Executor f1866o;

    /* JADX INFO: renamed from: p */
    private Runnable f1867p;

    /* JADX INFO: renamed from: q */
    private Runnable f1868q;

    /* JADX INFO: renamed from: b */
    private final Object f1853b = new Object();

    /* JADX INFO: renamed from: n */
    private long f1865n = -9223372036854775807L;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque f1854c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    private final ArrayDeque f1855d = new ArrayDeque();

    /* JADX INFO: renamed from: F0.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AbstractC0461k.this.m2148w();
        }
    }

    protected AbstractC0461k(C0459i[] c0459iArr, AbstractC0460j[] abstractC0460jArr) {
        this.f1856e = c0459iArr;
        this.f1858g = c0459iArr.length;
        for (int i8 = 0; i8 < this.f1858g; i8++) {
            this.f1856e[i8] = mo2150j();
        }
        this.f1857f = abstractC0460jArr;
        this.f1859h = abstractC0460jArr.length;
        for (int i9 = 0; i9 < this.f1859h; i9++) {
            this.f1857f[i9] = mo2151k();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f1852a = aVar;
        aVar.start();
    }

    /* JADX INFO: renamed from: i */
    private boolean m2142i() {
        return !this.f1854c.isEmpty() && this.f1859h > 0;
    }

    /* JADX INFO: renamed from: n */
    private boolean m2143n() {
        AbstractC0458h abstractC0458hMo2152l;
        synchronized (this.f1853b) {
            while (!this.f1863l && !m2142i()) {
                try {
                    this.f1853b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f1863l) {
                return false;
            }
            C0459i c0459i = (C0459i) this.f1854c.removeFirst();
            AbstractC0460j[] abstractC0460jArr = this.f1857f;
            int i8 = this.f1859h - 1;
            this.f1859h = i8;
            AbstractC0460j abstractC0460j = abstractC0460jArr[i8];
            boolean z8 = this.f1862k;
            this.f1862k = false;
            if (c0459i.m2114p()) {
                abstractC0460j.m2110k(4);
            } else {
                abstractC0460j.f1849o = c0459i.f1843s;
                if (c0459i.m2115q()) {
                    abstractC0460j.m2110k(134217728);
                }
                if (!m2156q(c0459i.f1843s)) {
                    abstractC0460j.f1851q = true;
                }
                try {
                    abstractC0458hMo2152l = mo2153m(c0459i, abstractC0460j, z8);
                } catch (OutOfMemoryError e9) {
                    abstractC0458hMo2152l = mo2152l(e9);
                } catch (RuntimeException e10) {
                    abstractC0458hMo2152l = mo2152l(e10);
                }
                if (abstractC0458hMo2152l != null) {
                    synchronized (this.f1853b) {
                        this.f1861j = abstractC0458hMo2152l;
                    }
                    return false;
                }
            }
            synchronized (this.f1853b) {
                try {
                    if (this.f1862k) {
                        abstractC0460j.mo2139v();
                    } else if (abstractC0460j.f1851q) {
                        this.f1864m++;
                        abstractC0460j.mo2139v();
                    } else {
                        abstractC0460j.f1850p = this.f1864m;
                        this.f1864m = 0;
                        this.f1855d.addLast(abstractC0460j);
                        Runnable runnable = this.f1867p;
                        Executor executor = this.f1866o;
                        if (runnable != null && executor != null) {
                            executor.execute(runnable);
                        }
                    }
                    m2146t(c0459i, true);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: r */
    private void m2144r() {
        if (m2142i()) {
            this.f1853b.notify();
        }
    }

    /* JADX INFO: renamed from: s */
    private void m2145s() throws AbstractC0458h {
        AbstractC0458h abstractC0458h = this.f1861j;
        if (abstractC0458h != null) {
            throw abstractC0458h;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m2146t(C0459i c0459i, boolean z8) {
        c0459i.mo2111m();
        C0459i[] c0459iArr = this.f1856e;
        int i8 = this.f1858g;
        this.f1858g = i8 + 1;
        c0459iArr[i8] = c0459i;
        Runnable runnable = this.f1868q;
        Executor executor = this.f1866o;
        if (!z8 || runnable == null || executor == null) {
            return;
        }
        executor.execute(runnable);
    }

    /* JADX INFO: renamed from: v */
    private void m2147v(AbstractC0460j abstractC0460j) {
        abstractC0460j.mo2111m();
        AbstractC0460j[] abstractC0460jArr = this.f1857f;
        int i8 = this.f1859h;
        this.f1859h = i8 + 1;
        abstractC0460jArr[i8] = abstractC0460j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m2148w() {
        do {
            try {
            } catch (InterruptedException e9) {
                throw new IllegalStateException(e9);
            }
        } while (m2143n());
    }

    @Override // p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: b */
    public void mo2128b() {
        synchronized (this.f1853b) {
            this.f1863l = true;
            this.f1853b.notify();
        }
        try {
            this.f1852a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: d */
    public final void mo2130d(long j8) {
        synchronized (this.f1853b) {
            try {
                AbstractC1315o.m5667u(this.f1858g == this.f1856e.length || this.f1862k);
                this.f1865n = j8;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void mo2132g(C0459i c0459i) {
        synchronized (this.f1853b) {
            m2145s();
            AbstractC1315o.m5650d(c0459i == this.f1860i);
            this.f1854c.addLast(c0459i);
            m2144r();
            this.f1860i = null;
        }
    }

    @Override // p046F0.InterfaceC0457g
    public final void flush() {
        synchronized (this.f1853b) {
            try {
                this.f1862k = true;
                this.f1864m = 0;
                C0459i c0459i = this.f1860i;
                if (c0459i != null) {
                    m2146t(c0459i, false);
                    this.f1860i = null;
                }
                while (!this.f1854c.isEmpty()) {
                    m2146t((C0459i) this.f1854c.removeFirst(), false);
                }
                while (!this.f1855d.isEmpty()) {
                    ((AbstractC0460j) this.f1855d.removeFirst()).mo2139v();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    protected abstract C0459i mo2150j();

    /* JADX INFO: renamed from: k */
    protected abstract AbstractC0460j mo2151k();

    /* JADX INFO: renamed from: l */
    protected abstract AbstractC0458h mo2152l(Throwable th);

    /* JADX INFO: renamed from: m */
    protected abstract AbstractC0458h mo2153m(C0459i c0459i, AbstractC0460j abstractC0460j, boolean z8);

    @Override // p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final C0459i mo2131f() {
        C0459i c0459i;
        synchronized (this.f1853b) {
            m2145s();
            AbstractC1315o.m5667u(this.f1860i == null);
            int i8 = this.f1858g;
            if (i8 == 0) {
                c0459i = null;
            } else {
                C0459i[] c0459iArr = this.f1856e;
                int i9 = i8 - 1;
                this.f1858g = i9;
                c0459i = c0459iArr[i9];
            }
            this.f1860i = c0459i;
        }
        return c0459i;
    }

    @Override // p046F0.InterfaceC0457g
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final AbstractC0460j mo2129c() {
        synchronized (this.f1853b) {
            try {
                m2145s();
                if (this.f1855d.isEmpty()) {
                    return null;
                }
                return (AbstractC0460j) this.f1855d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    protected final boolean m2156q(long j8) {
        boolean z8;
        synchronized (this.f1853b) {
            long j9 = this.f1865n;
            z8 = j9 == -9223372036854775807L || j8 >= j9;
        }
        return z8;
    }

    /* JADX INFO: renamed from: u */
    protected void m2157u(AbstractC0460j abstractC0460j) {
        synchronized (this.f1853b) {
            m2147v(abstractC0460j);
            m2144r();
        }
    }

    /* JADX INFO: renamed from: x */
    protected final void m2158x(int i8) {
        AbstractC1315o.m5667u(this.f1858g == this.f1856e.length);
        for (C0459i c0459i : this.f1856e) {
            c0459i.m2136w(i8);
        }
    }
}
