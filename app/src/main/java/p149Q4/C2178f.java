package p149Q4;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.google.android.gms.common.util.AbstractC4468c;
import com.google.android.gms.common.util.AbstractC4477l;
import com.google.android.gms.common.util.AbstractC4480o;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p087J5.AbstractC1326c;
import p087J5.C1325b;
import p099L.AbstractC1513u;
import p118N0.AbstractC1725j;
import p194V4.C2614c;
import p194V4.C2618g;
import p194V4.C2626o;
import p194V4.C2635x;
import p203W4.EnumC2696l;
import p229Z3.ComponentCallbacks2C3088c;
import p239a4.AbstractC3259m;
import p239a4.AbstractC3261n;
import p408s.C7161a;
import p414s5.InterfaceC7248c;
import p423t5.C7340f;
import p432u5.InterfaceC7433b;
import p477z5.C8002a;

/* JADX INFO: renamed from: Q4.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2178f {

    /* JADX INFO: renamed from: k */
    private static final Object f9247k = new Object();

    /* JADX INFO: renamed from: l */
    static final Map f9248l = new C7161a();

    /* JADX INFO: renamed from: a */
    private final Context f9249a;

    /* JADX INFO: renamed from: b */
    private final String f9250b;

    /* JADX INFO: renamed from: c */
    private final C2187o f9251c;

    /* JADX INFO: renamed from: d */
    private final C2626o f9252d;

    /* JADX INFO: renamed from: g */
    private final C2635x f9255g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC7433b f9256h;

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f9253e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    private final AtomicBoolean f9254f = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    private final List f9257i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j */
    private final List f9258j = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: Q4.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo10289a(boolean z8);
    }

    /* JADX INFO: renamed from: Q4.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements ComponentCallbacks2C3088c.a {

        /* JADX INFO: renamed from: a */
        private static AtomicReference f9259a = new AtomicReference();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static void m10314c(Context context) {
            if (AbstractC4477l.m23459a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f9259a.get() == null) {
                    b bVar = new b();
                    if (AbstractC1725j.m8233a(f9259a, null, bVar)) {
                        ComponentCallbacks2C3088c.m14110c(application);
                        ComponentCallbacks2C3088c.m14109b().m14112a(bVar);
                    }
                }
            }
        }

        @Override // p229Z3.ComponentCallbacks2C3088c.a
        /* JADX INFO: renamed from: a */
        public void mo10315a(boolean z8) {
            synchronized (C2178f.f9247k) {
                try {
                    ArrayList arrayList = new ArrayList(C2178f.f9248l.values());
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList.get(i8);
                        i8++;
                        C2178f c2178f = (C2178f) obj;
                        if (c2178f.f9253e.get()) {
                            c2178f.m10303w(z8);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Q4.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b */
        private static AtomicReference f9260b = new AtomicReference();

        /* JADX INFO: renamed from: a */
        private final Context f9261a;

        public c(Context context) {
            this.f9261a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m10317b(Context context) {
            if (f9260b.get() == null) {
                c cVar = new c(context);
                if (AbstractC1725j.m8233a(f9260b, null, cVar)) {
                    context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m10318c() {
            this.f9261a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (C2178f.f9247k) {
                try {
                    Iterator it = C2178f.f9248l.values().iterator();
                    while (it.hasNext()) {
                        ((C2178f) it.next()).m10298p();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            m10318c();
        }
    }

    protected C2178f(final Context context, String str, C2187o c2187o) {
        this.f9249a = (Context) AbstractC3261n.m14643j(context);
        this.f9250b = AbstractC3261n.m14637d(str);
        this.f9251c = (C2187o) AbstractC3261n.m14643j(c2187o);
        AbstractC2188p abstractC2188pM27888b = FirebaseInitProvider.m27888b();
        AbstractC1326c.m5705b("Firebase");
        AbstractC1326c.m5705b("ComponentDiscovery");
        List listM12359b = C2618g.m12357c(context, ComponentDiscoveryService.class).m12359b();
        AbstractC1326c.m5704a();
        AbstractC1326c.m5705b("Runtime");
        C2626o.b bVarM12380f = C2626o.m12366m(EnumC2696l.INSTANCE).m12378d(listM12359b).m12377c(new FirebaseCommonRegistrar()).m12377c(new ExecutorsRegistrar()).m12376b(C2614c.m12331q(context, Context.class, new Class[0])).m12376b(C2614c.m12331q(this, C2178f.class, new Class[0])).m12376b(C2614c.m12331q(c2187o, C2187o.class, new Class[0])).m12380f(new C1325b());
        if (AbstractC1513u.m7002a(context) && FirebaseInitProvider.m27889c()) {
            bVarM12380f.m12376b(C2614c.m12331q(abstractC2188pM27888b, AbstractC2188p.class, new Class[0]));
        }
        C2626o c2626oM12379e = bVarM12380f.m12379e();
        this.f9252d = c2626oM12379e;
        AbstractC1326c.m5704a();
        this.f9255g = new C2635x(new InterfaceC7433b() { // from class: Q4.d
            @Override // p432u5.InterfaceC7433b
            public final Object get() {
                return C2178f.m10291b(this.f9244a, context);
            }
        });
        this.f9256h = c2626oM12379e.mo12317d(C7340f.class);
        m10304g(new a() { // from class: Q4.e
            @Override // p149Q4.C2178f.a
            /* JADX INFO: renamed from: a */
            public final void mo10289a(boolean z8) {
                C2178f.m10290a(this.f9246a, z8);
            }
        });
        AbstractC1326c.m5704a();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m10290a(C2178f c2178f, boolean z8) {
        if (z8) {
            c2178f.getClass();
        } else {
            ((C7340f) c2178f.f9256h.get()).m34581g();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C8002a m10291b(C2178f c2178f, Context context) {
        return new C8002a(context, c2178f.m10310o(), (InterfaceC7248c) c2178f.f9252d.mo12314a(InterfaceC7248c.class));
    }

    /* JADX INFO: renamed from: i */
    private void m10296i() {
        AbstractC3261n.m14647n(!this.f9254f.get(), "FirebaseApp was deleted");
    }

    /* JADX INFO: renamed from: l */
    public static C2178f m10297l() {
        C2178f c2178f;
        synchronized (f9247k) {
            try {
                c2178f = (C2178f) f9248l.get("[DEFAULT]");
                if (c2178f == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + AbstractC4480o.m23469a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((C7340f) c2178f.f9256h.get()).m34581g();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2178f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m10298p() {
        if (!AbstractC1513u.m7002a(this.f9249a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + m10308m());
            c.m10317b(this.f9249a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + m10308m());
        this.f9252d.m12374p(m10312u());
        ((C7340f) this.f9256h.get()).m34581g();
    }

    /* JADX INFO: renamed from: q */
    public static C2178f m10299q(Context context) {
        synchronized (f9247k) {
            try {
                if (f9248l.containsKey("[DEFAULT]")) {
                    return m10297l();
                }
                C2187o c2187oM10321a = C2187o.m10321a(context);
                if (c2187oM10321a == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return m10300r(context, c2187oM10321a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public static C2178f m10300r(Context context, C2187o c2187o) {
        return m10301s(context, c2187o, "[DEFAULT]");
    }

    /* JADX INFO: renamed from: s */
    public static C2178f m10301s(Context context, C2187o c2187o, String str) {
        C2178f c2178f;
        b.m10314c(context);
        String strM10302v = m10302v(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f9247k) {
            Map map = f9248l;
            AbstractC3261n.m14647n(!map.containsKey(strM10302v), "FirebaseApp name " + strM10302v + " already exists!");
            AbstractC3261n.m14644k(context, "Application context cannot be null.");
            c2178f = new C2178f(context, strM10302v, c2187o);
            map.put(strM10302v, c2178f);
        }
        c2178f.m10298p();
        return c2178f;
    }

    /* JADX INFO: renamed from: v */
    private static String m10302v(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m10303w(boolean z8) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f9257i.iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo10289a(z8);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof C2178f) {
            return this.f9250b.equals(((C2178f) obj).m10308m());
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m10304g(a aVar) {
        m10296i();
        if (this.f9253e.get() && ComponentCallbacks2C3088c.m14109b().m14113d()) {
            aVar.mo10289a(true);
        }
        this.f9257i.add(aVar);
    }

    /* JADX INFO: renamed from: h */
    public void m10305h(InterfaceC2179g interfaceC2179g) {
        m10296i();
        AbstractC3261n.m14643j(interfaceC2179g);
        this.f9258j.add(interfaceC2179g);
    }

    public int hashCode() {
        return this.f9250b.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public Object m10306j(Class cls) {
        m10296i();
        return this.f9252d.mo12314a(cls);
    }

    /* JADX INFO: renamed from: k */
    public Context m10307k() {
        m10296i();
        return this.f9249a;
    }

    /* JADX INFO: renamed from: m */
    public String m10308m() {
        m10296i();
        return this.f9250b;
    }

    /* JADX INFO: renamed from: n */
    public C2187o m10309n() {
        m10296i();
        return this.f9251c;
    }

    /* JADX INFO: renamed from: o */
    public String m10310o() {
        return AbstractC4468c.m23441a(m10308m().getBytes(Charset.defaultCharset())) + "+" + AbstractC4468c.m23441a(m10309n().m10323c().getBytes(Charset.defaultCharset()));
    }

    /* JADX INFO: renamed from: t */
    public boolean m10311t() {
        m10296i();
        return ((C8002a) this.f9255g.get()).m37519b();
    }

    public String toString() {
        return AbstractC3259m.m14632c(this).m14633a("name", this.f9250b).m14633a("options", this.f9251c).toString();
    }

    /* JADX INFO: renamed from: u */
    public boolean m10312u() {
        return "[DEFAULT]".equals(m10308m());
    }
}
