package p229Z3;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.session.AbstractC3307b;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.AbstractC4474i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.joda.time.DateTimeConstants;
import p211X3.C2835b;
import p211X3.C2843j;
import p220Y3.AbstractC2958e;
import p239a4.AbstractC3249h;
import p239a4.AbstractC3270s;
import p239a4.C3214E;
import p239a4.C3257l;
import p239a4.C3263o;
import p239a4.C3265p;
import p239a4.C3269r;
import p239a4.InterfaceC3271t;
import p322i4.HandlerC6359i;
import p386p4.AbstractC6895l;
import p386p4.C6896m;
import p408s.C7162b;

/* JADX INFO: renamed from: Z3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3091e implements Handler.Callback {

    /* JADX INFO: renamed from: C */
    public static final Status f12790C = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: D */
    private static final Status f12791D = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: E */
    private static final Object f12792E = new Object();

    /* JADX INFO: renamed from: F */
    private static C3091e f12793F;

    /* JADX INFO: renamed from: A */
    private final Handler f12794A;

    /* JADX INFO: renamed from: B */
    private volatile boolean f12795B;

    /* JADX INFO: renamed from: p */
    private C3269r f12798p;

    /* JADX INFO: renamed from: q */
    private InterfaceC3271t f12799q;

    /* JADX INFO: renamed from: r */
    private final Context f12800r;

    /* JADX INFO: renamed from: s */
    private final C2843j f12801s;

    /* JADX INFO: renamed from: t */
    private final C3214E f12802t;

    /* JADX INFO: renamed from: n */
    private long f12796n = 10000;

    /* JADX INFO: renamed from: o */
    private boolean f12797o = false;

    /* JADX INFO: renamed from: u */
    private final AtomicInteger f12803u = new AtomicInteger(1);

    /* JADX INFO: renamed from: v */
    private final AtomicInteger f12804v = new AtomicInteger(0);

    /* JADX INFO: renamed from: w */
    private final Map f12805w = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: x */
    private C3103q f12806x = null;

    /* JADX INFO: renamed from: y */
    private final Set f12807y = new C7162b();

    /* JADX INFO: renamed from: z */
    private final Set f12808z = new C7162b();

    private C3091e(Context context, Looper looper, C2843j c2843j) {
        this.f12795B = true;
        this.f12800r = context;
        HandlerC6359i handlerC6359i = new HandlerC6359i(looper, this);
        this.f12794A = handlerC6359i;
        this.f12801s = c2843j;
        this.f12802t = new C3214E(c2843j);
        if (AbstractC4474i.m23449a(context)) {
            this.f12795B = false;
        }
        handlerC6359i.sendMessage(handlerC6359i.obtainMessage(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static Status m14125f(C3086b c3086b, C2835b c2835b) {
        return new Status(c2835b, "API: " + c3086b.m14096b() + " is not available on this device. Connection failed with: " + String.valueOf(c2835b));
    }

    /* JADX INFO: renamed from: g */
    private final C3111y m14126g(AbstractC2958e abstractC2958e) {
        Map map = this.f12805w;
        C3086b c3086bM13725e = abstractC2958e.m13725e();
        C3111y c3111y = (C3111y) map.get(c3086bM13725e);
        if (c3111y == null) {
            c3111y = new C3111y(this, abstractC2958e);
            this.f12805w.put(c3086bM13725e, c3111y);
        }
        if (c3111y.m14213b()) {
            this.f12808z.add(c3086bM13725e);
        }
        c3111y.m14205E();
        return c3111y;
    }

    /* JADX INFO: renamed from: h */
    private final InterfaceC3271t m14127h() {
        if (this.f12799q == null) {
            this.f12799q = AbstractC3270s.m14664a(this.f12800r);
        }
        return this.f12799q;
    }

    /* JADX INFO: renamed from: i */
    private final void m14128i() {
        C3269r c3269r = this.f12798p;
        if (c3269r != null) {
            if (c3269r.m14661d() > 0 || m14149d()) {
                m14127h().mo14666a(c3269r);
            }
            this.f12798p = null;
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m14129j(C6896m c6896m, int i8, AbstractC2958e abstractC2958e) {
        C3066H c3066hM14058b;
        if (i8 == 0 || (c3066hM14058b = C3066H.m14058b(this, i8, abstractC2958e.m13725e())) == null) {
            return;
        }
        AbstractC6895l abstractC6895lM32783a = c6896m.m32783a();
        final Handler handler = this.f12794A;
        handler.getClass();
        abstractC6895lM32783a.mo32759b(new Executor() { // from class: Z3.s
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, c3066hM14058b);
    }

    /* JADX INFO: renamed from: t */
    public static C3091e m14137t(Context context) {
        C3091e c3091e;
        synchronized (f12792E) {
            try {
                if (f12793F == null) {
                    f12793F = new C3091e(context.getApplicationContext(), AbstractC3249h.m14609b().getLooper(), C2843j.m13351m());
                }
                c3091e = f12793F;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3091e;
    }

    /* JADX INFO: renamed from: A */
    final void m14143A(C3257l c3257l, int i8, long j8, int i9) {
        this.f12794A.sendMessage(this.f12794A.obtainMessage(18, new C3067I(c3257l, i8, j8, i9)));
    }

    /* JADX INFO: renamed from: B */
    public final void m14144B(C2835b c2835b, int i8) {
        if (m14150e(c2835b, i8)) {
            return;
        }
        Handler handler = this.f12794A;
        handler.sendMessage(handler.obtainMessage(5, i8, 0, c2835b));
    }

    /* JADX INFO: renamed from: C */
    public final void m14145C() {
        Handler handler = this.f12794A;
        handler.sendMessage(handler.obtainMessage(3));
    }

    /* JADX INFO: renamed from: D */
    public final void m14146D(AbstractC2958e abstractC2958e) {
        Handler handler = this.f12794A;
        handler.sendMessage(handler.obtainMessage(7, abstractC2958e));
    }

    /* JADX INFO: renamed from: a */
    public final void m14147a(C3103q c3103q) {
        synchronized (f12792E) {
            try {
                if (this.f12806x != c3103q) {
                    this.f12806x = c3103q;
                    this.f12807y.clear();
                }
                this.f12807y.addAll(c3103q.m14181t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    final void m14148b(C3103q c3103q) {
        synchronized (f12792E) {
            try {
                if (this.f12806x == c3103q) {
                    this.f12806x = null;
                    this.f12807y.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    final boolean m14149d() {
        if (this.f12797o) {
            return false;
        }
        C3265p c3265pM14652a = C3263o.m14651b().m14652a();
        if (c3265pM14652a != null && !c3265pM14652a.m14656l()) {
            return false;
        }
        int iM14497a = this.f12802t.m14497a(this.f12800r, 203400000);
        return iM14497a == -1 || iM14497a == 0;
    }

    /* JADX INFO: renamed from: e */
    final boolean m14150e(C2835b c2835b, int i8) {
        return this.f12801s.m13369w(this.f12800r, c2835b, i8);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ff  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01c1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01ff, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i8 = message.what;
        C3111y c3111y = null;
        switch (i8) {
            case 1:
                this.f12796n = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f12794A.removeMessages(12);
                for (C3086b c3086b : this.f12805w.keySet()) {
                    Handler handler = this.f12794A;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c3086b), this.f12796n);
                }
                return true;
            case 2:
                AbstractC3307b.m14783a(message.obj);
                throw null;
            case 3:
                for (C3111y c3111y2 : this.f12805w.values()) {
                    c3111y2.m14204D();
                    c3111y2.m14205E();
                }
                return true;
            case 4:
            case 8:
            case 13:
                C3068J c3068j = (C3068J) message.obj;
                C3111y c3111yM14126g = (C3111y) this.f12805w.get(c3068j.f12743c.m13725e());
                if (c3111yM14126g == null) {
                    c3111yM14126g = m14126g(c3068j.f12743c);
                }
                if (!c3111yM14126g.m14213b() || this.f12804v.get() == c3068j.f12742b) {
                    c3111yM14126g.m14206F(c3068j.f12741a);
                } else {
                    c3068j.f12741a.mo14069a(f12790C);
                    c3111yM14126g.m14211K();
                }
                return true;
            case 5:
                int i9 = message.arg1;
                C2835b c2835b = (C2835b) message.obj;
                for (C3111y c3111y3 : this.f12805w.values()) {
                    if (c3111y3.m14215s() == i9) {
                        c3111y = c3111y3;
                        if (c3111y != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i9 + " while trying to fail enqueued calls.", new Exception());
                        } else if (c2835b.m13338d() == 13) {
                            c3111y.m14189f(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f12801s.mo13354e(c2835b.m13338d()) + ": " + c2835b.m13339e()));
                        } else {
                            c3111y.m14189f(m14125f(c3111y.f12834f, c2835b));
                        }
                        return true;
                    }
                }
                if (c3111y != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i9 + " while trying to fail enqueued calls.", new Exception());
                } else if (c2835b.m13338d() == 13) {
                    c3111y.m14189f(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f12801s.mo13354e(c2835b.m13338d()) + ": " + c2835b.m13339e()));
                } else {
                    c3111y.m14189f(m14125f(c3111y.f12834f, c2835b));
                }
                return true;
            case 6:
                if (this.f12800r.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C3088c.m14110c((Application) this.f12800r.getApplicationContext());
                    ComponentCallbacks2C3088c.m14109b().m14112a(new C3106t(this));
                    if (!ComponentCallbacks2C3088c.m14109b().m14114e(true)) {
                        this.f12796n = 300000L;
                    }
                }
                return true;
            case 7:
                m14126g((AbstractC2958e) message.obj);
                return true;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                if (this.f12805w.containsKey(message.obj)) {
                    ((C3111y) this.f12805w.get(message.obj)).m14210J();
                }
                return true;
            case DateTimeConstants.OCTOBER /* 10 */:
                Iterator it = this.f12808z.iterator();
                while (it.hasNext()) {
                    C3111y c3111y4 = (C3111y) this.f12805w.remove((C3086b) it.next());
                    if (c3111y4 != null) {
                        c3111y4.m14211K();
                    }
                }
                this.f12808z.clear();
                return true;
            case DateTimeConstants.NOVEMBER /* 11 */:
                if (this.f12805w.containsKey(message.obj)) {
                    ((C3111y) this.f12805w.get(message.obj)).m14212L();
                }
                return true;
            case DateTimeConstants.DECEMBER /* 12 */:
                if (this.f12805w.containsKey(message.obj)) {
                    ((C3111y) this.f12805w.get(message.obj)).m14214c();
                }
                return true;
            case 14:
                AbstractC3307b.m14783a(message.obj);
                throw null;
            case 15:
                C3059A c3059a = (C3059A) message.obj;
                if (this.f12805w.containsKey(c3059a.f12719a)) {
                    C3111y.m14184B((C3111y) this.f12805w.get(c3059a.f12719a), c3059a);
                }
                return true;
            case 16:
                C3059A c3059a2 = (C3059A) message.obj;
                if (this.f12805w.containsKey(c3059a2.f12719a)) {
                    C3111y.m14185C((C3111y) this.f12805w.get(c3059a2.f12719a), c3059a2);
                }
                return true;
            case 17:
                m14128i();
                return true;
            case 18:
                C3067I c3067i = (C3067I) message.obj;
                if (c3067i.f12739c == 0) {
                    m14127h().mo14666a(new C3269r(c3067i.f12738b, Arrays.asList(c3067i.f12737a)));
                } else {
                    C3269r c3269r = this.f12798p;
                    if (c3269r != null) {
                        List listM14662e = c3269r.m14662e();
                        if (c3269r.m14661d() != c3067i.f12738b || (listM14662e != null && listM14662e.size() >= c3067i.f12740d)) {
                            this.f12794A.removeMessages(17);
                            m14128i();
                        } else {
                            this.f12798p.m14663l(c3067i.f12737a);
                        }
                    }
                    if (this.f12798p == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c3067i.f12737a);
                        this.f12798p = new C3269r(c3067i.f12738b, arrayList);
                        Handler handler2 = this.f12794A;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), c3067i.f12739c);
                    }
                }
                return true;
            case 19:
                this.f12797o = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i8);
                return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m14151k() {
        return this.f12803u.getAndIncrement();
    }

    /* JADX INFO: renamed from: s */
    final C3111y m14152s(C3086b c3086b) {
        return (C3111y) this.f12805w.get(c3086b);
    }

    /* JADX INFO: renamed from: z */
    public final void m14153z(AbstractC2958e abstractC2958e, int i8, AbstractC3100n abstractC3100n, C6896m c6896m, InterfaceC3099m interfaceC3099m) {
        m14129j(c6896m, abstractC3100n.m14166d(), abstractC2958e);
        this.f12794A.sendMessage(this.f12794A.obtainMessage(4, new C3068J(new C3076S(i8, abstractC3100n, c6896m, interfaceC3099m), this.f12804v.get(), abstractC2958e)));
    }
}
