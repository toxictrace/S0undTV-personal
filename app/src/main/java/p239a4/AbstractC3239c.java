package p239a4;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p211X3.C2835b;
import p211X3.C2837d;
import p211X3.C2844k;

/* JADX INFO: renamed from: a4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3239c {

    /* JADX INFO: renamed from: A */
    private boolean f13109A;

    /* JADX INFO: renamed from: B */
    private volatile C3240c0 f13110B;

    /* JADX INFO: renamed from: C */
    protected AtomicInteger f13111C;

    /* JADX INFO: renamed from: a */
    private int f13112a;

    /* JADX INFO: renamed from: b */
    private long f13113b;

    /* JADX INFO: renamed from: c */
    private long f13114c;

    /* JADX INFO: renamed from: d */
    private int f13115d;

    /* JADX INFO: renamed from: e */
    private long f13116e;

    /* JADX INFO: renamed from: f */
    private volatile String f13117f;

    /* JADX INFO: renamed from: g */
    C3262n0 f13118g;

    /* JADX INFO: renamed from: h */
    private final Context f13119h;

    /* JADX INFO: renamed from: i */
    private final Looper f13120i;

    /* JADX INFO: renamed from: j */
    private final AbstractC3249h f13121j;

    /* JADX INFO: renamed from: k */
    private final C2844k f13122k;

    /* JADX INFO: renamed from: l */
    final Handler f13123l;

    /* JADX INFO: renamed from: m */
    private final Object f13124m;

    /* JADX INFO: renamed from: n */
    private final Object f13125n;

    /* JADX INFO: renamed from: o */
    private InterfaceC3255k f13126o;

    /* JADX INFO: renamed from: p */
    protected c f13127p;

    /* JADX INFO: renamed from: q */
    private IInterface f13128q;

    /* JADX INFO: renamed from: r */
    private final ArrayList f13129r;

    /* JADX INFO: renamed from: s */
    private ServiceConnectionC3234Z f13130s;

    /* JADX INFO: renamed from: t */
    private int f13131t;

    /* JADX INFO: renamed from: u */
    private final a f13132u;

    /* JADX INFO: renamed from: v */
    private final b f13133v;

    /* JADX INFO: renamed from: w */
    private final int f13134w;

    /* JADX INFO: renamed from: x */
    private final String f13135x;

    /* JADX INFO: renamed from: y */
    private volatile String f13136y;

    /* JADX INFO: renamed from: z */
    private C2835b f13137z;

    /* JADX INFO: renamed from: E */
    private static final C2837d[] f13108E = new C2837d[0];

    /* JADX INFO: renamed from: D */
    public static final String[] f13107D = {"service_esmobile", "service_googleme"};

    /* JADX INFO: renamed from: a4.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo14494a(int i8);

        /* JADX INFO: renamed from: i */
        void mo14495i(Bundle bundle);
    }

    /* JADX INFO: renamed from: a4.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: h */
        void mo14496h(C2835b c2835b);
    }

    /* JADX INFO: renamed from: a4.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: b */
        void mo14050b(C2835b c2835b);
    }

    /* JADX INFO: renamed from: a4.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected class d implements c {
        public d() {
        }

        @Override // p239a4.AbstractC3239c.c
        /* JADX INFO: renamed from: b */
        public final void mo14050b(C2835b c2835b) {
            if (c2835b.m13342n()) {
                AbstractC3239c abstractC3239c = AbstractC3239c.this;
                abstractC3239c.m14561d(null, abstractC3239c.mo14541C());
            } else if (AbstractC3239c.this.f13133v != null) {
                AbstractC3239c.this.f13133v.mo14496h(c2835b);
            }
        }
    }

    /* JADX INFO: renamed from: a4.c$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo14182a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected AbstractC3239c(Context context, Looper looper, int i8, a aVar, b bVar, String str) {
        AbstractC3249h abstractC3249hM14608a = AbstractC3249h.m14608a(context);
        C2844k c2844kM13370f = C2844k.m13370f();
        AbstractC3261n.m14643j(aVar);
        AbstractC3261n.m14643j(bVar);
        this(context, looper, abstractC3249hM14608a, c2844kM13370f, i8, aVar, bVar, str);
    }

    /* JADX INFO: renamed from: c0 */
    static /* bridge */ /* synthetic */ void m14533c0(AbstractC3239c abstractC3239c, C3240c0 c3240c0) {
        abstractC3239c.f13110B = c3240c0;
        if (abstractC3239c.m14557S()) {
            C3243e c3243e = c3240c0.f13142q;
            C3263o.m14651b().m14653c(c3243e == null ? null : c3243e.m14600o());
        }
    }

    /* JADX INFO: renamed from: d0 */
    static /* bridge */ /* synthetic */ void m14534d0(AbstractC3239c abstractC3239c, int i8) {
        int i9;
        int i10;
        synchronized (abstractC3239c.f13124m) {
            i9 = abstractC3239c.f13131t;
        }
        if (i9 == 3) {
            abstractC3239c.f13109A = true;
            i10 = 5;
        } else {
            i10 = 4;
        }
        Handler handler = abstractC3239c.f13123l;
        handler.sendMessage(handler.obtainMessage(i10, abstractC3239c.f13111C.get(), 16));
    }

    /* JADX INFO: renamed from: g0 */
    static /* bridge */ /* synthetic */ boolean m14536g0(AbstractC3239c abstractC3239c, int i8, int i9, IInterface iInterface) {
        synchronized (abstractC3239c.f13124m) {
            try {
                if (abstractC3239c.f13131t != i8) {
                    return false;
                }
                abstractC3239c.m14538i0(i9, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    static /* bridge */ /* synthetic */ boolean m14537h0(AbstractC3239c abstractC3239c) {
        if (abstractC3239c.f13109A || TextUtils.isEmpty(abstractC3239c.mo14543E()) || TextUtils.isEmpty(abstractC3239c.m14540B())) {
            return false;
        }
        try {
            Class.forName(abstractC3239c.mo14543E());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final void m14538i0(int i8, IInterface iInterface) {
        C3262n0 c3262n0;
        AbstractC3261n.m14634a((i8 == 4) == (iInterface != null));
        synchronized (this.f13124m) {
            try {
                this.f13131t = i8;
                this.f13128q = iInterface;
                Bundle bundle = null;
                if (i8 == 1) {
                    ServiceConnectionC3234Z serviceConnectionC3234Z = this.f13130s;
                    if (serviceConnectionC3234Z != null) {
                        AbstractC3249h abstractC3249h = this.f13121j;
                        String strM14649b = this.f13118g.m14649b();
                        AbstractC3261n.m14643j(strM14649b);
                        abstractC3249h.m14612e(strM14649b, this.f13118g.m14648a(), 4225, serviceConnectionC3234Z, m14558X(), this.f13118g.m14650c());
                        this.f13130s = null;
                    }
                } else if (i8 == 2 || i8 == 3) {
                    ServiceConnectionC3234Z serviceConnectionC3234Z2 = this.f13130s;
                    if (serviceConnectionC3234Z2 != null && (c3262n0 = this.f13118g) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + c3262n0.m14649b() + " on " + c3262n0.m14648a());
                        AbstractC3249h abstractC3249h2 = this.f13121j;
                        String strM14649b2 = this.f13118g.m14649b();
                        AbstractC3261n.m14643j(strM14649b2);
                        abstractC3249h2.m14612e(strM14649b2, this.f13118g.m14648a(), 4225, serviceConnectionC3234Z2, m14558X(), this.f13118g.m14650c());
                        this.f13111C.incrementAndGet();
                    }
                    ServiceConnectionC3234Z serviceConnectionC3234Z3 = new ServiceConnectionC3234Z(this, this.f13111C.get());
                    this.f13130s = serviceConnectionC3234Z3;
                    C3262n0 c3262n1 = (this.f13131t != 3 || m14540B() == null) ? new C3262n0(m14545G(), mo14544F(), false, 4225, mo14547I()) : new C3262n0(m14579y().getPackageName(), m14540B(), true, 4225, false);
                    this.f13118g = c3262n1;
                    if (c3262n1.m14650c() && mo13714l() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f13118g.m14649b())));
                    }
                    AbstractC3249h abstractC3249h3 = this.f13121j;
                    String strM14649b3 = this.f13118g.m14649b();
                    AbstractC3261n.m14643j(strM14649b3);
                    C2835b c2835bMo14610c = abstractC3249h3.mo14610c(new C3248g0(strM14649b3, this.f13118g.m14648a(), 4225, this.f13118g.m14650c()), serviceConnectionC3234Z3, m14558X(), mo14577w());
                    if (!c2835bMo14610c.m13342n()) {
                        Log.w("GmsClient", "unable to connect to service: " + this.f13118g.m14649b() + " on " + this.f13118g.m14648a());
                        int iM13338d = c2835bMo14610c.m13338d() == -1 ? 16 : c2835bMo14610c.m13338d();
                        if (c2835bMo14610c.m13340l() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c2835bMo14610c.m13340l());
                        }
                        m14563e0(iM13338d, bundle, this.f13111C.get());
                    }
                } else if (i8 == 4) {
                    AbstractC3261n.m14643j(iInterface);
                    m14549K(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: A */
    protected Bundle mo14539A() {
        return new Bundle();
    }

    /* JADX INFO: renamed from: B */
    protected String m14540B() {
        return null;
    }

    /* JADX INFO: renamed from: C */
    protected Set mo14541C() {
        return Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: D */
    public final IInterface m14542D() {
        IInterface iInterface;
        synchronized (this.f13124m) {
            try {
                if (this.f13131t == 5) {
                    throw new DeadObjectException();
                }
                m14572r();
                iInterface = this.f13128q;
                AbstractC3261n.m14644k(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    /* JADX INFO: renamed from: E */
    protected abstract String mo14543E();

    /* JADX INFO: renamed from: F */
    protected abstract String mo14544F();

    /* JADX INFO: renamed from: G */
    protected String m14545G() {
        return "com.google.android.gms";
    }

    /* JADX INFO: renamed from: H */
    public C3243e m14546H() {
        C3240c0 c3240c0 = this.f13110B;
        if (c3240c0 == null) {
            return null;
        }
        return c3240c0.f13142q;
    }

    /* JADX INFO: renamed from: I */
    protected boolean mo14547I() {
        return mo13714l() >= 211700000;
    }

    /* JADX INFO: renamed from: J */
    public boolean m14548J() {
        return this.f13110B != null;
    }

    /* JADX INFO: renamed from: K */
    protected void m14549K(IInterface iInterface) {
        this.f13114c = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: L */
    protected void m14550L(C2835b c2835b) {
        this.f13115d = c2835b.m13338d();
        this.f13116e = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: M */
    protected void m14551M(int i8) {
        this.f13112a = i8;
        this.f13113b = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: N */
    protected void m14552N(int i8, IBinder iBinder, Bundle bundle, int i9) {
        this.f13123l.sendMessage(this.f13123l.obtainMessage(1, i9, -1, new C3236a0(this, i8, iBinder, bundle)));
    }

    /* JADX INFO: renamed from: O */
    public boolean m14553O() {
        return false;
    }

    /* JADX INFO: renamed from: P */
    public void m14554P(String str) {
        this.f13136y = str;
    }

    /* JADX INFO: renamed from: Q */
    public void m14555Q(int i8) {
        this.f13123l.sendMessage(this.f13123l.obtainMessage(6, this.f13111C.get(), i8));
    }

    /* JADX INFO: renamed from: R */
    protected void m14556R(c cVar, int i8, PendingIntent pendingIntent) {
        AbstractC3261n.m14644k(cVar, "Connection progress callbacks cannot be null.");
        this.f13127p = cVar;
        this.f13123l.sendMessage(this.f13123l.obtainMessage(3, this.f13111C.get(), i8, pendingIntent));
    }

    /* JADX INFO: renamed from: S */
    public boolean m14557S() {
        return false;
    }

    /* JADX INFO: renamed from: X */
    protected final String m14558X() {
        String str = this.f13135x;
        return str == null ? this.f13119h.getClass().getName() : str;
    }

    /* JADX INFO: renamed from: b */
    public void m14559b(String str) {
        this.f13117f = str;
        m14566h();
    }

    /* JADX INFO: renamed from: c */
    public void m14560c(c cVar) {
        AbstractC3261n.m14644k(cVar, "Connection progress callbacks cannot be null.");
        this.f13127p = cVar;
        m14538i0(2, null);
    }

    /* JADX INFO: renamed from: d */
    public void m14561d(InterfaceC3251i interfaceC3251i, Set set) {
        Bundle bundleMo14539A = mo14539A();
        String str = Build.VERSION.SDK_INT < 31 ? this.f13136y : this.f13136y;
        int i8 = this.f13134w;
        int i9 = C2844k.f11886a;
        Scope[] scopeArr = C3245f.f13164B;
        Bundle bundle = new Bundle();
        C2837d[] c2837dArr = C3245f.f13165C;
        C3245f c3245f = new C3245f(6, i8, i9, null, null, scopeArr, bundle, null, c2837dArr, c2837dArr, true, 0, false, str);
        c3245f.f13170q = this.f13119h.getPackageName();
        c3245f.f13173t = bundleMo14539A;
        if (set != null) {
            c3245f.f13172s = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo13717o()) {
            Account accountMo14575u = mo14575u();
            if (accountMo14575u == null) {
                accountMo14575u = new Account("<<default account>>", "com.google");
            }
            c3245f.f13174u = accountMo14575u;
            if (interfaceC3251i != null) {
                c3245f.f13171r = interfaceC3251i.asBinder();
            }
        } else if (m14553O()) {
            c3245f.f13174u = mo14575u();
        }
        c3245f.f13175v = f13108E;
        c3245f.f13176w = mo14576v();
        if (m14557S()) {
            c3245f.f13179z = true;
        }
        try {
            synchronized (this.f13125n) {
                try {
                    InterfaceC3255k interfaceC3255k = this.f13126o;
                    if (interfaceC3255k != null) {
                        interfaceC3255k.mo14507R(new BinderC3233Y(this, this.f13111C.get()), c3245f);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e9) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e9);
            m14555Q(3);
        } catch (RemoteException e10) {
            e = e10;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m14552N(8, null, null, this.f13111C.get());
        } catch (SecurityException e11) {
            throw e11;
        } catch (RuntimeException e12) {
            e = e12;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            m14552N(8, null, null, this.f13111C.get());
        }
    }

    /* JADX INFO: renamed from: e */
    public void m14562e(e eVar) {
        eVar.mo14182a();
    }

    /* JADX INFO: renamed from: e0 */
    protected final void m14563e0(int i8, Bundle bundle, int i9) {
        this.f13123l.sendMessage(this.f13123l.obtainMessage(7, i9, -1, new C3238b0(this, i8, bundle)));
    }

    /* JADX INFO: renamed from: f */
    public boolean m14564f() {
        boolean z8;
        synchronized (this.f13124m) {
            int i8 = this.f13131t;
            z8 = true;
            if (i8 != 2 && i8 != 3) {
                z8 = false;
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: g */
    public String m14565g() {
        C3262n0 c3262n0;
        if (!m14567i() || (c3262n0 = this.f13118g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return c3262n0.m14648a();
    }

    /* JADX INFO: renamed from: h */
    public void m14566h() {
        this.f13111C.incrementAndGet();
        synchronized (this.f13129r) {
            try {
                int size = this.f13129r.size();
                for (int i8 = 0; i8 < size; i8++) {
                    ((AbstractC3232X) this.f13129r.get(i8)).m14518d();
                }
                this.f13129r.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f13125n) {
            this.f13126o = null;
        }
        m14538i0(1, null);
    }

    /* JADX INFO: renamed from: i */
    public boolean m14567i() {
        boolean z8;
        synchronized (this.f13124m) {
            z8 = this.f13131t == 4;
        }
        return z8;
    }

    /* JADX INFO: renamed from: k */
    public boolean m14568k() {
        return true;
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo13714l();

    /* JADX INFO: renamed from: m */
    public final C2837d[] m14569m() {
        C3240c0 c3240c0 = this.f13110B;
        if (c3240c0 == null) {
            return null;
        }
        return c3240c0.f13140o;
    }

    /* JADX INFO: renamed from: n */
    public String m14570n() {
        return this.f13117f;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo13717o() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public void m14571q() {
        int iMo13356h = this.f13122k.mo13356h(this.f13119h, mo13714l());
        if (iMo13356h == 0) {
            m14560c(new d());
        } else {
            m14538i0(1, null);
            m14556R(new d(), iMo13356h, null);
        }
    }

    /* JADX INFO: renamed from: r */
    protected final void m14572r() {
        if (!m14567i()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    /* JADX INFO: renamed from: s */
    protected abstract IInterface mo14573s(IBinder iBinder);

    /* JADX INFO: renamed from: t */
    protected boolean m14574t() {
        return false;
    }

    /* JADX INFO: renamed from: u */
    public Account mo14575u() {
        return null;
    }

    /* JADX INFO: renamed from: v */
    public C2837d[] mo14576v() {
        return f13108E;
    }

    /* JADX INFO: renamed from: w */
    protected Executor mo14577w() {
        return null;
    }

    /* JADX INFO: renamed from: x */
    public Bundle m14578x() {
        return null;
    }

    /* JADX INFO: renamed from: y */
    public final Context m14579y() {
        return this.f13119h;
    }

    /* JADX INFO: renamed from: z */
    public int m14580z() {
        return this.f13134w;
    }

    protected AbstractC3239c(Context context, Looper looper, AbstractC3249h abstractC3249h, C2844k c2844k, int i8, a aVar, b bVar, String str) {
        this.f13117f = null;
        this.f13124m = new Object();
        this.f13125n = new Object();
        this.f13129r = new ArrayList();
        this.f13131t = 1;
        this.f13137z = null;
        this.f13109A = false;
        this.f13110B = null;
        this.f13111C = new AtomicInteger(0);
        AbstractC3261n.m14644k(context, "Context must not be null");
        this.f13119h = context;
        AbstractC3261n.m14644k(looper, "Looper must not be null");
        this.f13120i = looper;
        AbstractC3261n.m14644k(abstractC3249h, "Supervisor must not be null");
        this.f13121j = abstractC3249h;
        AbstractC3261n.m14644k(c2844k, "API availability must not be null");
        this.f13122k = c2844k;
        this.f13123l = new HandlerC3231W(this, looper);
        this.f13134w = i8;
        this.f13132u = aVar;
        this.f13133v = bVar;
        this.f13135x = str;
    }
}
