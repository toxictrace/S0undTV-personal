package p329j2;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.C4192a;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C4214a;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import p027D.AbstractC0274b;
import p320i2.AbstractC6340v;
import p320i2.C6329k;
import p393q2.InterfaceC6946a;
import p402r2.C7114n;
import p402r2.C7123w;
import p411s2.AbstractC7197E;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: j2.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6457t implements InterfaceC6946a {

    /* JADX INFO: renamed from: l */
    private static final String f28499l = AbstractC6340v.m31331i("Processor");

    /* JADX INFO: renamed from: b */
    private Context f28501b;

    /* JADX INFO: renamed from: c */
    private C4192a f28502c;

    /* JADX INFO: renamed from: d */
    private InterfaceC7330c f28503d;

    /* JADX INFO: renamed from: e */
    private WorkDatabase f28504e;

    /* JADX INFO: renamed from: g */
    private Map f28506g = new HashMap();

    /* JADX INFO: renamed from: f */
    private Map f28505f = new HashMap();

    /* JADX INFO: renamed from: i */
    private Set f28508i = new HashSet();

    /* JADX INFO: renamed from: j */
    private final List f28509j = new ArrayList();

    /* JADX INFO: renamed from: a */
    private PowerManager.WakeLock f28500a = null;

    /* JADX INFO: renamed from: k */
    private final Object f28510k = new Object();

    /* JADX INFO: renamed from: h */
    private Map f28507h = new HashMap();

    public C6457t(Context context, C4192a c4192a, InterfaceC7330c interfaceC7330c, WorkDatabase workDatabase) {
        this.f28501b = context;
        this.f28502c = c4192a;
        this.f28503d = interfaceC7330c;
        this.f28504e = workDatabase;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C7123w m31645b(C6457t c6457t, ArrayList arrayList, String str) {
        arrayList.addAll(c6457t.f28504e.mo22089g0().mo33494a(str));
        return c6457t.f28504e.mo22088f0().mo33592s(str);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m31646c(C6457t c6457t, C7114n c7114n, boolean z8) {
        synchronized (c6457t.f28510k) {
            try {
                Iterator it = c6457t.f28509j.iterator();
                while (it.hasNext()) {
                    ((InterfaceC6443f) it.next()).mo22126e(c7114n, z8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m31647d(C6457t c6457t, InterfaceFutureC5571h interfaceFutureC5571h, C6435Z c6435z) {
        boolean zBooleanValue;
        c6457t.getClass();
        try {
            zBooleanValue = ((Boolean) interfaceFutureC5571h.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            zBooleanValue = true;
        }
        c6457t.m31651l(c6435z, zBooleanValue);
    }

    /* JADX INFO: renamed from: f */
    private C6435Z m31648f(String str) {
        C6435Z c6435z = (C6435Z) this.f28505f.remove(str);
        boolean z8 = c6435z != null;
        if (!z8) {
            c6435z = (C6435Z) this.f28506g.remove(str);
        }
        this.f28507h.remove(str);
        if (z8) {
            m31653r();
        }
        return c6435z;
    }

    /* JADX INFO: renamed from: h */
    private C6435Z m31649h(String str) {
        C6435Z c6435z = (C6435Z) this.f28505f.get(str);
        return c6435z == null ? (C6435Z) this.f28506g.get(str) : c6435z;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m31650i(String str, C6435Z c6435z, int i8) {
        if (c6435z == null) {
            AbstractC6340v.m31329e().mo31332a(f28499l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        c6435z.m31615o(i8);
        AbstractC6340v.m31329e().mo31332a(f28499l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    /* JADX INFO: renamed from: l */
    private void m31651l(C6435Z c6435z, boolean z8) {
        synchronized (this.f28510k) {
            try {
                C7114n c7114nM31613l = c6435z.m31613l();
                String strM33541b = c7114nM31613l.m33541b();
                if (m31649h(strM33541b) == c6435z) {
                    m31648f(strM33541b);
                }
                AbstractC6340v.m31329e().mo31332a(f28499l, getClass().getSimpleName() + " " + strM33541b + " executed; reschedule = " + z8);
                Iterator it = this.f28509j.iterator();
                while (it.hasNext()) {
                    ((InterfaceC6443f) it.next()).mo22126e(c7114nM31613l, z8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private void m31652n(final C7114n c7114n, final boolean z8) {
        this.f28503d.mo34562b().execute(new Runnable() { // from class: j2.s
            @Override // java.lang.Runnable
            public final void run() {
                C6457t.m31646c(this.f28496n, c7114n, z8);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    private void m31653r() {
        synchronized (this.f28510k) {
            try {
                if (this.f28505f.isEmpty()) {
                    try {
                        this.f28501b.startService(C4214a.m22169g(this.f28501b));
                    } catch (Throwable th) {
                        AbstractC6340v.m31329e().mo31335d(f28499l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f28500a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f28500a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p393q2.InterfaceC6946a
    /* JADX INFO: renamed from: a */
    public void mo31654a(String str, C6329k c6329k) {
        synchronized (this.f28510k) {
            try {
                AbstractC6340v.m31329e().mo31336f(f28499l, "Moving WorkSpec (" + str + ") to the foreground");
                C6435Z c6435z = (C6435Z) this.f28506g.remove(str);
                if (c6435z != null) {
                    if (this.f28500a == null) {
                        PowerManager.WakeLock wakeLockM33958b = AbstractC7197E.m33958b(this.f28501b, "ProcessorForegroundLck");
                        this.f28500a = wakeLockM33958b;
                        wakeLockM33958b.acquire();
                    }
                    this.f28505f.put(str, c6435z);
                    AbstractC0274b.m1190m(this.f28501b, C4214a.m22168f(this.f28501b, c6435z.m31613l(), c6329k));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m31655e(InterfaceC6443f interfaceC6443f) {
        synchronized (this.f28510k) {
            this.f28509j.add(interfaceC6443f);
        }
    }

    /* JADX INFO: renamed from: g */
    public C7123w m31656g(String str) {
        synchronized (this.f28510k) {
            try {
                C6435Z c6435zM31649h = m31649h(str);
                if (c6435zM31649h == null) {
                    return null;
                }
                return c6435zM31649h.m31614m();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m31657j(String str) {
        boolean zContains;
        synchronized (this.f28510k) {
            zContains = this.f28508i.contains(str);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: k */
    public boolean m31658k(String str) {
        boolean z8;
        synchronized (this.f28510k) {
            z8 = m31649h(str) != null;
        }
        return z8;
    }

    /* JADX INFO: renamed from: m */
    public void m31659m(InterfaceC6443f interfaceC6443f) {
        synchronized (this.f28510k) {
            this.f28509j.remove(interfaceC6443f);
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m31660o(C6462y c6462y) {
        return m31661p(c6462y, null);
    }

    /* JADX INFO: renamed from: p */
    public boolean m31661p(C6462y c6462y, WorkerParameters.C4191a c4191a) throws Throwable {
        Throwable th;
        C7114n c7114nM31668a = c6462y.m31668a();
        final String strM33541b = c7114nM31668a.m33541b();
        final ArrayList arrayList = new ArrayList();
        C7123w c7123w = (C7123w) this.f28504e.m10574T(new Callable() { // from class: j2.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C6457t.m31645b(this.f28490a, arrayList, strM33541b);
            }
        });
        if (c7123w == null) {
            AbstractC6340v.m31329e().mo31339k(f28499l, "Didn't find WorkSpec for id " + c7114nM31668a);
            m31652n(c7114nM31668a, false);
            return false;
        }
        synchronized (this.f28510k) {
            try {
                try {
                    try {
                        if (m31658k(strM33541b)) {
                            Set set = (Set) this.f28507h.get(strM33541b);
                            if (((C6462y) set.iterator().next()).m31668a().m33540a() == c7114nM31668a.m33540a()) {
                                set.add(c6462y);
                                AbstractC6340v.m31329e().mo31332a(f28499l, "Work " + c7114nM31668a + " is already enqueued for processing");
                            } else {
                                m31652n(c7114nM31668a, false);
                            }
                            return false;
                        }
                        if (c7123w.m33558f() != c7114nM31668a.m33540a()) {
                            m31652n(c7114nM31668a, false);
                            return false;
                        }
                        final C6435Z c6435zM31618a = new C6435Z.a(this.f28501b, this.f28502c, this.f28503d, this, this.f28504e, c7123w, arrayList).m31628k(c4191a).m31618a();
                        final InterfaceFutureC5571h interfaceFutureC5571hM31616q = c6435zM31618a.m31616q();
                        interfaceFutureC5571hM31616q.mo15598f(new Runnable() { // from class: j2.r
                            @Override // java.lang.Runnable
                            public final void run() {
                                C6457t.m31647d(this.f28493n, interfaceFutureC5571hM31616q, c6435zM31618a);
                            }
                        }, this.f28503d.mo34562b());
                        this.f28506g.put(strM33541b, c6435zM31618a);
                        HashSet hashSet = new HashSet();
                        hashSet.add(c6462y);
                        this.f28507h.put(strM33541b, hashSet);
                        AbstractC6340v.m31329e().mo31332a(f28499l, getClass().getSimpleName() + ": processing " + c7114nM31668a);
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    public boolean m31662q(String str, int i8) {
        C6435Z c6435zM31648f;
        synchronized (this.f28510k) {
            AbstractC6340v.m31329e().mo31332a(f28499l, "Processor cancelling " + str);
            this.f28508i.add(str);
            c6435zM31648f = m31648f(str);
        }
        return m31650i(str, c6435zM31648f, i8);
    }

    /* JADX INFO: renamed from: s */
    public boolean m31663s(C6462y c6462y, int i8) {
        C6435Z c6435zM31648f;
        String strM33541b = c6462y.m31668a().m33541b();
        synchronized (this.f28510k) {
            c6435zM31648f = m31648f(strM33541b);
        }
        return m31650i(strM33541b, c6435zM31648f, i8);
    }

    /* JADX INFO: renamed from: t */
    public boolean m31664t(C6462y c6462y, int i8) {
        String strM33541b = c6462y.m31668a().m33541b();
        synchronized (this.f28510k) {
            try {
                if (this.f28505f.get(strM33541b) == null) {
                    Set set = (Set) this.f28507h.get(strM33541b);
                    if (set != null && set.contains(c6462y)) {
                        return m31650i(strM33541b, m31648f(strM33541b), i8);
                    }
                    return false;
                }
                AbstractC6340v.m31329e().mo31332a(f28499l, "Ignored stopWork. WorkerWrapper " + strM33541b + " is in foreground");
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
