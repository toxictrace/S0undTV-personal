package p329j2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.C4192a;
import androidx.work.impl.AbstractC4197a;
import androidx.work.impl.AbstractC4218j;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p160R6.C2267A;
import p295f7.InterfaceC6112a;
import p320i2.AbstractC6307L;
import p320i2.AbstractC6310O;
import p320i2.AbstractC6340v;
import p320i2.C6301F;
import p320i2.EnumC6327i;
import p320i2.EnumC6328j;
import p320i2.InterfaceC6344z;
import p356m2.C6624r;
import p384p2.C6862o;
import p398q7.InterfaceC7001O;
import p402r2.C7114n;
import p411s2.AbstractC7208d;
import p411s2.C7193A;
import p411s2.RunnableC7196D;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: j2.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6428S extends AbstractC6310O {

    /* JADX INFO: renamed from: m */
    private static final String f28395m = AbstractC6340v.m31331i("WorkManagerImpl");

    /* JADX INFO: renamed from: n */
    private static C6428S f28396n = null;

    /* JADX INFO: renamed from: o */
    private static C6428S f28397o = null;

    /* JADX INFO: renamed from: p */
    private static final Object f28398p = new Object();

    /* JADX INFO: renamed from: b */
    private Context f28399b;

    /* JADX INFO: renamed from: c */
    private C4192a f28400c;

    /* JADX INFO: renamed from: d */
    private WorkDatabase f28401d;

    /* JADX INFO: renamed from: e */
    private InterfaceC7330c f28402e;

    /* JADX INFO: renamed from: f */
    private List f28403f;

    /* JADX INFO: renamed from: g */
    private C6457t f28404g;

    /* JADX INFO: renamed from: h */
    private C7193A f28405h;

    /* JADX INFO: renamed from: i */
    private boolean f28406i = false;

    /* JADX INFO: renamed from: j */
    private BroadcastReceiver.PendingResult f28407j;

    /* JADX INFO: renamed from: k */
    private final C6862o f28408k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC7001O f28409l;

    /* JADX INFO: renamed from: j2.S$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static boolean m31581a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public C6428S(Context context, C4192a c4192a, InterfaceC7330c interfaceC7330c, WorkDatabase workDatabase, List list, C6457t c6457t, C6862o c6862o) {
        Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 24 && a.m31581a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        AbstractC6340v.m31330h(new AbstractC6340v.a(c4192a.m22016j()));
        this.f28399b = applicationContext;
        this.f28402e = interfaceC7330c;
        this.f28401d = workDatabase;
        this.f28404g = c6457t;
        this.f28408k = c6862o;
        this.f28400c = c4192a;
        this.f28403f = list;
        InterfaceC7001O interfaceC7001OM22183f = AbstractC4218j.m22183f(interfaceC7330c);
        this.f28409l = interfaceC7001OM22183f;
        this.f28405h = new C7193A(this.f28401d);
        AbstractC4197a.m22102e(list, this.f28404g, interfaceC7330c.mo34563c(), this.f28401d, c4192a);
        this.f28402e.mo34564d(new ForceStopRunnable(applicationContext, this));
        AbstractC6415E.m31529c(interfaceC7001OM22183f, this.f28399b, c4192a, workDatabase);
    }

    /* JADX INFO: renamed from: e */
    public static void m31563e(Context context, C4192a c4192a) {
        synchronized (f28398p) {
            try {
                C6428S c6428s = f28396n;
                if (c6428s != null && f28397o != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c6428s == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f28397o == null) {
                        f28397o = AbstractC4218j.m22180c(applicationContext, c4192a);
                    }
                    f28396n = f28397o;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ C2267A m31564f(C6428S c6428s) {
        C6624r.m32144d(c6428s.m31569i());
        c6428s.m31575q().mo22088f0().mo33573A();
        AbstractC4197a.m22103f(c6428s.m31570j(), c6428s.m31575q(), c6428s.m31573o());
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: k */
    public static C6428S m31565k() {
        synchronized (f28398p) {
            try {
                C6428S c6428s = f28396n;
                if (c6428s != null) {
                    return c6428s;
                }
                return f28397o;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static C6428S m31566l(Context context) {
        C6428S c6428sM31565k;
        synchronized (f28398p) {
            try {
                c6428sM31565k = m31565k();
                if (c6428sM31565k == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6428sM31565k;
    }

    @Override // p320i2.AbstractC6310O
    /* JADX INFO: renamed from: b */
    public InterfaceC6344z mo31241b(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new C6417G(this, list).m31535b();
    }

    @Override // p320i2.AbstractC6310O
    /* JADX INFO: renamed from: c */
    public InterfaceC6344z mo31242c(String str, EnumC6327i enumC6327i, C6301F c6301f) {
        return enumC6327i == EnumC6327i.UPDATE ? AbstractC6432W.m31585c(this, str, c6301f) : m31568h(str, enumC6327i, c6301f).m31535b();
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC6344z m31567g(UUID uuid) {
        return AbstractC7208d.m33971e(uuid, this);
    }

    /* JADX INFO: renamed from: h */
    public C6417G m31568h(String str, EnumC6327i enumC6327i, C6301F c6301f) {
        return new C6417G(this, str, enumC6327i == EnumC6327i.KEEP ? EnumC6328j.KEEP : EnumC6328j.REPLACE, Collections.singletonList(c6301f));
    }

    /* JADX INFO: renamed from: i */
    public Context m31569i() {
        return this.f28399b;
    }

    /* JADX INFO: renamed from: j */
    public C4192a m31570j() {
        return this.f28400c;
    }

    /* JADX INFO: renamed from: m */
    public C7193A m31571m() {
        return this.f28405h;
    }

    /* JADX INFO: renamed from: n */
    public C6457t m31572n() {
        return this.f28404g;
    }

    /* JADX INFO: renamed from: o */
    public List m31573o() {
        return this.f28403f;
    }

    /* JADX INFO: renamed from: p */
    public C6862o m31574p() {
        return this.f28408k;
    }

    /* JADX INFO: renamed from: q */
    public WorkDatabase m31575q() {
        return this.f28401d;
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC7330c m31576r() {
        return this.f28402e;
    }

    /* JADX INFO: renamed from: s */
    public void m31577s() {
        synchronized (f28398p) {
            try {
                this.f28406i = true;
                BroadcastReceiver.PendingResult pendingResult = this.f28407j;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f28407j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m31578t() {
        AbstractC6307L.m31235a(m31570j().m22020n(), "ReschedulingWork", new InterfaceC6112a() { // from class: j2.P
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C6428S.m31564f(this.f28394n);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    public void m31579u(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f28398p) {
            try {
                BroadcastReceiver.PendingResult pendingResult2 = this.f28407j;
                if (pendingResult2 != null) {
                    pendingResult2.finish();
                }
                this.f28407j = pendingResult;
                if (this.f28406i) {
                    pendingResult.finish();
                    this.f28407j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public void m31580v(C7114n c7114n, int i8) {
        this.f28402e.mo34564d(new RunnableC7196D(this.f28404g, new C6462y(c7114n), true, i8));
    }
}
