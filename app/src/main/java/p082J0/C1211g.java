package p082J0;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0159m;
import p010B0.InterfaceC0157l;
import p046F0.InterfaceC0452b;
import p064H0.C0767G1;
import p086J4.AbstractC1315o;
import p145Q0.C2034B;
import p145Q0.C2102y;
import p181U0.InterfaceC2518m;
import p463y0.AbstractC7878m;

/* JADX INFO: renamed from: J0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1211g implements InterfaceC1218n {

    /* JADX INFO: renamed from: A */
    private InterfaceC1188F.d f4743A;

    /* JADX INFO: renamed from: a */
    public final List f4744a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1188F f4745b;

    /* JADX INFO: renamed from: c */
    private final a f4746c;

    /* JADX INFO: renamed from: d */
    private final b f4747d;

    /* JADX INFO: renamed from: e */
    private final int f4748e;

    /* JADX INFO: renamed from: f */
    private final boolean f4749f;

    /* JADX INFO: renamed from: g */
    private final boolean f4750g;

    /* JADX INFO: renamed from: h */
    private final HashMap f4751h;

    /* JADX INFO: renamed from: i */
    private final C0159m f4752i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC2518m f4753j;

    /* JADX INFO: renamed from: k */
    private final C0767G1 f4754k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC1201T f4755l;

    /* JADX INFO: renamed from: m */
    private final UUID f4756m;

    /* JADX INFO: renamed from: n */
    private final Looper f4757n;

    /* JADX INFO: renamed from: o */
    private final e f4758o;

    /* JADX INFO: renamed from: p */
    private final Object f4759p;

    /* JADX INFO: renamed from: q */
    private int f4760q;

    /* JADX INFO: renamed from: r */
    private int f4761r;

    /* JADX INFO: renamed from: s */
    private HandlerThread f4762s;

    /* JADX INFO: renamed from: t */
    private c f4763t;

    /* JADX INFO: renamed from: u */
    private InterfaceC0452b f4764u;

    /* JADX INFO: renamed from: v */
    private InterfaceC1218n.a f4765v;

    /* JADX INFO: renamed from: w */
    private byte[] f4766w;

    /* JADX INFO: renamed from: x */
    private byte[] f4767x;

    /* JADX INFO: renamed from: y */
    private InterfaceC1188F.a f4768y;

    /* JADX INFO: renamed from: z */
    private C1199Q.b f4769z;

    /* JADX INFO: renamed from: J0.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo5335a(C1211g c1211g);

        /* JADX INFO: renamed from: b */
        void mo5336b(Exception exc, boolean z8);

        /* JADX INFO: renamed from: c */
        void mo5337c();
    }

    /* JADX INFO: renamed from: J0.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo5338a(C1211g c1211g, int i8);

        /* JADX INFO: renamed from: b */
        void mo5339b(C1211g c1211g, int i8);
    }

    /* JADX INFO: renamed from: J0.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c extends Handler {

        /* JADX INFO: renamed from: a */
        private boolean f4770a;

        public c(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        private boolean m5340a(Message message, C1202U c1202u) {
            d dVar = (d) message.obj;
            if (!dVar.f4773b) {
                return false;
            }
            int i8 = dVar.f4776e + 1;
            dVar.f4776e = i8;
            if (i8 > C1211g.this.f4753j.mo11999d(3)) {
                return false;
            }
            C2102y c2102yM10045i = new C2102y.b(dVar.f4772a, c1202u.f4735n, SystemClock.elapsedRealtime()).m10051o(c1202u.f4736o).m10049m(c1202u.f4737p).m10047k(SystemClock.elapsedRealtime() - dVar.f4774c).m10046j(c1202u.f4738q).m10045i();
            long jMo11996a = C1211g.this.f4753j.mo11996a(new InterfaceC2518m.c(c2102yM10045i, new C2034B(3), c1202u.getCause() instanceof IOException ? (IOException) c1202u.getCause() : new f(c1202u.getCause()), dVar.f4776e));
            if (jMo11996a == -9223372036854775807L) {
                return false;
            }
            synchronized (C1211g.this.f4759p) {
                try {
                    if (C1211g.this.f4769z != null) {
                        C1211g.this.f4769z.m5293c(c2102yM10045i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (this) {
                try {
                    if (this.f4770a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo11996a);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m5341b(int i8, Object obj, boolean z8) {
            obtainMessage(i8, new d(C2102y.m10035b(), z8, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* JADX INFO: renamed from: c */
        public synchronized void m5342c() {
            removeCallbacksAndMessages(null);
            this.f4770a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objMo5288a;
            d dVar = (d) message.obj;
            try {
                int i8 = message.what;
                if (i8 == 1) {
                    objMo5288a = C1211g.this.f4755l.mo5288a(C1211g.this.f4756m, (InterfaceC1188F.d) dVar.f4775d);
                } else {
                    if (i8 != 2) {
                        throw new RuntimeException();
                    }
                    InterfaceC1201T.b bVarMo5289b = C1211g.this.f4755l.mo5289b(C1211g.this.f4756m, (InterfaceC1188F.a) dVar.f4775d);
                    synchronized (C1211g.this.f4759p) {
                        try {
                            if (C1211g.this.f4769z != null && bVarMo5289b.f4732b != null) {
                                C1211g.this.f4769z.m5293c(bVarMo5289b.f4732b.m10036a().m10048l(dVar.f4772a).m10047k(SystemClock.elapsedRealtime() - dVar.f4774c).m10045i());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    objMo5288a = bVarMo5289b;
                }
            } catch (C1202U e9) {
                boolean zM5340a = m5340a(message, e9);
                objMo5288a = e9;
                if (zM5340a) {
                    return;
                }
            } catch (Exception e10) {
                AbstractC0172u.m614i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e10);
                objMo5288a = e10;
            }
            C1211g.this.f4753j.mo11997b(dVar.f4772a);
            synchronized (this) {
                try {
                    if (!this.f4770a) {
                        C1211g.this.f4758o.obtainMessage(message.what, Pair.create(dVar.f4775d, objMo5288a)).sendToTarget();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: J0.g$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d {

        /* JADX INFO: renamed from: a */
        public final long f4772a;

        /* JADX INFO: renamed from: b */
        public final boolean f4773b;

        /* JADX INFO: renamed from: c */
        public final long f4774c;

        /* JADX INFO: renamed from: d */
        public final Object f4775d;

        /* JADX INFO: renamed from: e */
        public int f4776e;

        public d(long j8, boolean z8, long j9, Object obj) {
            this.f4772a = j8;
            this.f4773b = z8;
            this.f4774c = j9;
            this.f4775d = obj;
        }
    }

    /* JADX INFO: renamed from: J0.g$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i8 = message.what;
            if (i8 == 1) {
                C1211g.this.m5308F(obj, obj2);
            } else {
                if (i8 != 2) {
                    return;
                }
                C1211g.this.m5329z(obj, obj2);
            }
        }
    }

    /* JADX INFO: renamed from: J0.g$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f extends IOException {
        public f(Throwable th) {
            super(th);
        }
    }

    public C1211g(UUID uuid, InterfaceC1188F interfaceC1188F, a aVar, b bVar, List list, int i8, boolean z8, boolean z9, byte[] bArr, HashMap map, InterfaceC1201T interfaceC1201T, Looper looper, InterfaceC2518m interfaceC2518m, C0767G1 c0767g1) {
        if (i8 == 1 || i8 == 3) {
            AbstractC1315o.m5662p(bArr);
        }
        this.f4756m = uuid;
        this.f4746c = aVar;
        this.f4747d = bVar;
        this.f4745b = interfaceC1188F;
        this.f4748e = i8;
        this.f4749f = z8;
        this.f4750g = z9;
        if (bArr != null) {
            this.f4767x = bArr;
            this.f4744a = null;
        } else {
            this.f4744a = Collections.unmodifiableList((List) AbstractC1315o.m5662p(list));
        }
        this.f4751h = map;
        this.f4755l = interfaceC1201T;
        this.f4752i = new C0159m();
        this.f4753j = interfaceC2518m;
        this.f4754k = c0767g1;
        this.f4760q = 2;
        this.f4757n = looper;
        this.f4758o = new e(looper);
        this.f4759p = new Object();
    }

    /* JADX INFO: renamed from: A */
    private void m5306A(Throwable th, boolean z8) {
        if ((th instanceof NotProvisionedException) || AbstractC1184B.m5234d(th)) {
            this.f4746c.mo5335a(this);
        } else {
            m5328y(th, z8 ? 1 : 2);
        }
    }

    /* JADX INFO: renamed from: B */
    private void m5307B() {
        if (this.f4748e == 0 && this.f4760q == 4) {
            AbstractC0144e0.m396i(this.f4766w);
            m5325u(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m5308F(Object obj, Object obj2) {
        if (obj == this.f4743A) {
            if (this.f4760q == 2 || m5327x()) {
                this.f4743A = null;
                if (obj2 instanceof Exception) {
                    this.f4746c.mo5336b((Exception) obj2, false);
                    return;
                }
                try {
                    this.f4745b.mo5246k(((InterfaceC1201T.b) obj2).f4731a);
                    this.f4746c.mo5337c();
                } catch (Exception e9) {
                    this.f4746c.mo5336b(e9, true);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    /* JADX INFO: renamed from: G */
    private boolean m5309G() {
        if (m5327x()) {
            return true;
        }
        try {
            byte[] bArrMo5241f = this.f4745b.mo5241f();
            this.f4766w = bArrMo5241f;
            this.f4745b.mo5248m(bArrMo5241f, this.f4754k);
            this.f4764u = this.f4745b.mo5240e(this.f4766w);
            final int i8 = 3;
            this.f4760q = 3;
            m5324t(new InterfaceC0157l() { // from class: J0.b
                @Override // p010B0.InterfaceC0157l
                public final void accept(Object obj) {
                    ((InterfaceC1226v.a) obj).m5403k(i8);
                }
            });
            AbstractC1315o.m5662p(this.f4766w);
            return true;
        } catch (NotProvisionedException unused) {
            this.f4746c.mo5335a(this);
            return false;
        } catch (Exception e9) {
            e = e9;
            if (AbstractC1184B.m5234d(e)) {
                this.f4746c.mo5335a(this);
                return false;
            }
            m5328y(e, 1);
            return false;
        } catch (NoSuchMethodError e10) {
            e = e10;
            if (AbstractC1184B.m5234d(e)) {
                this.f4746c.mo5335a(this);
                return false;
            }
            m5328y(e, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: H */
    private void m5310H(byte[] bArr, int i8, boolean z8) {
        try {
            synchronized (this.f4759p) {
                try {
                    C1199Q.b bVar = new C1199Q.b();
                    this.f4769z = bVar;
                    List list = this.f4744a;
                    if (list != null) {
                        bVar.m5295e(list);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f4768y = this.f4745b.mo5247l(bArr, this.f4744a, i8, this.f4751h);
            ((c) AbstractC0144e0.m396i(this.f4763t)).m5341b(2, AbstractC1315o.m5662p(this.f4768y), z8);
        } catch (Exception | NoSuchMethodError e9) {
            m5306A(e9, true);
        }
    }

    /* JADX INFO: renamed from: J */
    private boolean m5311J() {
        try {
            this.f4745b.mo5243h(this.f4766w, this.f4767x);
            return true;
        } catch (Exception | NoSuchMethodError e9) {
            m5328y(e9, 1);
            return false;
        }
    }

    /* JADX INFO: renamed from: K */
    private void m5312K() {
        if (Thread.currentThread() != this.f4757n.getThread()) {
            AbstractC0172u.m614i("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f4757n.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: renamed from: t */
    private void m5324t(InterfaceC0157l interfaceC0157l) {
        Iterator it = this.f4752i.m530i().iterator();
        while (it.hasNext()) {
            interfaceC0157l.accept((InterfaceC1226v.a) it.next());
        }
    }

    /* JADX INFO: renamed from: u */
    private void m5325u(boolean z8) {
        if (this.f4750g) {
            return;
        }
        byte[] bArr = (byte[]) AbstractC0144e0.m396i(this.f4766w);
        int i8 = this.f4748e;
        if (i8 != 0 && i8 != 1) {
            if (i8 == 2) {
                if (this.f4767x == null || m5311J()) {
                    m5310H(bArr, 2, z8);
                    return;
                }
                return;
            }
            if (i8 != 3) {
                return;
            }
            AbstractC1315o.m5662p(this.f4767x);
            AbstractC1315o.m5662p(this.f4766w);
            m5310H(this.f4767x, 3, z8);
            return;
        }
        if (this.f4767x == null) {
            m5310H(bArr, 1, z8);
            return;
        }
        if (this.f4760q == 4 || m5311J()) {
            long jM5326v = m5326v();
            if (this.f4748e != 0 || jM5326v > 60) {
                if (jM5326v <= 0) {
                    m5328y(new C1200S(), 2);
                    return;
                } else {
                    this.f4760q = 4;
                    m5324t(new InterfaceC0157l() { // from class: J0.f
                        @Override // p010B0.InterfaceC0157l
                        public final void accept(Object obj) {
                            ((InterfaceC1226v.a) obj).m5402j();
                        }
                    });
                    return;
                }
            }
            AbstractC0172u.m607b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jM5326v);
            m5310H(bArr, 2, z8);
        }
    }

    /* JADX INFO: renamed from: v */
    private long m5326v() {
        if (!AbstractC7878m.f34763e.equals(this.f4756m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) AbstractC1315o.m5662p(AbstractC1204W.m5301b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* JADX INFO: renamed from: x */
    private boolean m5327x() {
        int i8 = this.f4760q;
        return i8 == 3 || i8 == 4;
    }

    /* JADX INFO: renamed from: y */
    private void m5328y(final Throwable th, int i8) {
        this.f4765v = new InterfaceC1218n.a(th, AbstractC1184B.m5232b(th, i8));
        AbstractC0172u.m609d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            m5324t(new InterfaceC0157l() { // from class: J0.e
                @Override // p010B0.InterfaceC0157l
                public final void accept(Object obj) {
                    ((InterfaceC1226v.a) obj).m5404l((Exception) th);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!AbstractC1184B.m5235e(th) && !AbstractC1184B.m5234d(th)) {
                throw ((Error) th);
            }
        }
        if (this.f4760q != 4) {
            this.f4760q = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m5329z(Object obj, Object obj2) {
        final C1199Q c1199qM5294d;
        if (obj == this.f4768y && m5327x()) {
            this.f4768y = null;
            synchronized (this.f4759p) {
                c1199qM5294d = ((C1199Q.b) AbstractC1315o.m5662p(this.f4769z)).m5294d();
                this.f4769z = null;
            }
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                m5306A((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = ((InterfaceC1201T.b) obj2).f4731a;
                if (this.f4748e == 3) {
                    this.f4745b.mo5245j((byte[]) AbstractC0144e0.m396i(this.f4767x), bArr);
                    m5324t(new InterfaceC0157l() { // from class: J0.c
                        @Override // p010B0.InterfaceC0157l
                        public final void accept(Object obj3) {
                            ((InterfaceC1226v.a) obj3).m5401i();
                        }
                    });
                    return;
                }
                byte[] bArrMo5245j = this.f4745b.mo5245j(this.f4766w, bArr);
                int i8 = this.f4748e;
                if ((i8 == 2 || (i8 == 0 && this.f4767x != null)) && bArrMo5245j != null && bArrMo5245j.length != 0) {
                    this.f4767x = bArrMo5245j;
                }
                this.f4760q = 4;
                m5324t(new InterfaceC0157l() { // from class: J0.d
                    @Override // p010B0.InterfaceC0157l
                    public final void accept(Object obj3) {
                        ((InterfaceC1226v.a) obj3).m5400h(c1199qM5294d);
                    }
                });
            } catch (Exception e9) {
                e = e9;
                m5306A(e, true);
            } catch (NoSuchMethodError e10) {
                e = e10;
                m5306A(e, true);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    void m5330C(int i8) {
        if (i8 != 2) {
            return;
        }
        m5307B();
    }

    /* JADX INFO: renamed from: D */
    void m5331D() {
        if (m5309G()) {
            m5325u(true);
        }
    }

    /* JADX INFO: renamed from: E */
    void m5332E(Exception exc, boolean z8) {
        m5328y(exc, z8 ? 1 : 3);
    }

    /* JADX INFO: renamed from: I */
    void m5333I() {
        this.f4743A = this.f4745b.mo5238c();
        ((c) AbstractC0144e0.m396i(this.f4763t)).m5341b(1, AbstractC1315o.m5662p(this.f4743A), true);
    }

    @Override // p082J0.InterfaceC1218n
    /* JADX INFO: renamed from: a */
    public void mo5250a(InterfaceC1226v.a aVar) {
        m5312K();
        int i8 = this.f4761r;
        if (i8 <= 0) {
            AbstractC0172u.m608c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i9 = i8 - 1;
        this.f4761r = i9;
        if (i9 == 0) {
            this.f4760q = 0;
            ((e) AbstractC0144e0.m396i(this.f4758o)).removeCallbacksAndMessages(null);
            ((c) AbstractC0144e0.m396i(this.f4763t)).m5342c();
            this.f4763t = null;
            ((HandlerThread) AbstractC0144e0.m396i(this.f4762s)).quit();
            this.f4762s = null;
            this.f4764u = null;
            this.f4765v = null;
            this.f4768y = null;
            synchronized (this.f4759p) {
                this.f4769z = null;
            }
            this.f4743A = null;
            byte[] bArr = this.f4766w;
            if (bArr != null) {
                this.f4745b.mo5244i(bArr);
                this.f4766w = null;
            }
        }
        if (aVar != null) {
            this.f4752i.m529d(aVar);
            if (this.f4752i.m531q(aVar) == 0) {
                aVar.m5405m();
            }
        }
        this.f4747d.mo5338a(this, this.f4761r);
    }

    @Override // p082J0.InterfaceC1218n
    /* JADX INFO: renamed from: b */
    public final UUID mo5251b() {
        m5312K();
        return this.f4756m;
    }

    @Override // p082J0.InterfaceC1218n
    /* JADX INFO: renamed from: c */
    public boolean mo5252c() {
        m5312K();
        return this.f4749f;
    }

    @Override // p082J0.InterfaceC1218n
    /* JADX INFO: renamed from: d */
    public Map mo5253d() {
        m5312K();
        byte[] bArr = this.f4766w;
        if (bArr == null) {
            return null;
        }
        return this.f4745b.mo5236a(bArr);
    }

    @Override // p082J0.InterfaceC1218n
    /* JADX INFO: renamed from: e */
    public void mo5254e(InterfaceC1226v.a aVar) {
        m5312K();
        if (this.f4761r < 0) {
            AbstractC0172u.m608c("DefaultDrmSession", "Session reference count less than zero: " + this.f4761r);
            this.f4761r = 0;
        }
        if (aVar != null) {
            this.f4752i.m528b(aVar);
        }
        int i8 = this.f4761r + 1;
        this.f4761r = i8;
        if (i8 == 1) {
            AbstractC1315o.m5667u(this.f4760q == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f4762s = handlerThread;
            handlerThread.start();
            this.f4763t = new c(this.f4762s.getLooper());
            if (m5309G()) {
                m5325u(true);
            }
        } else if (aVar != null && m5327x() && this.f4752i.m531q(aVar) == 1) {
            aVar.m5403k(this.f4760q);
        }
        this.f4747d.mo5339b(this, this.f4761r);
    }

    @Override // p082J0.InterfaceC1218n
    /* JADX INFO: renamed from: f */
    public boolean mo5255f(String str) {
        m5312K();
        return this.f4745b.mo5242g((byte[]) AbstractC1315o.m5662p(this.f4766w), str);
    }

    @Override // p082J0.InterfaceC1218n
    /* JADX INFO: renamed from: g */
    public final InterfaceC1218n.a mo5256g() {
        m5312K();
        if (this.f4760q == 1) {
            return this.f4765v;
        }
        return null;
    }

    @Override // p082J0.InterfaceC1218n
    public final int getState() {
        m5312K();
        return this.f4760q;
    }

    @Override // p082J0.InterfaceC1218n
    /* JADX INFO: renamed from: h */
    public final InterfaceC0452b mo5257h() {
        m5312K();
        return this.f4764u;
    }

    /* JADX INFO: renamed from: w */
    public boolean m5334w(byte[] bArr) {
        m5312K();
        return Arrays.equals(this.f4766w, bArr);
    }
}
