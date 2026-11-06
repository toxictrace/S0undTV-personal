package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import p320i2.AbstractC6340v;
import p320i2.C6329k;
import p329j2.C6428S;
import p329j2.InterfaceC6443f;
import p365n2.AbstractC6705b;
import p365n2.AbstractC6714k;
import p365n2.C6713j;
import p365n2.InterfaceC6709f;
import p398q7.InterfaceC6976B0;
import p402r2.AbstractC7126z;
import p402r2.C7114n;
import p402r2.C7123w;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: androidx.work.impl.foreground.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4214a implements InterfaceC6709f, InterfaceC6443f {

    /* JADX INFO: renamed from: x */
    static final String f19769x = AbstractC6340v.m31331i("SystemFgDispatcher");

    /* JADX INFO: renamed from: n */
    private Context f19770n;

    /* JADX INFO: renamed from: o */
    private C6428S f19771o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC7330c f19772p;

    /* JADX INFO: renamed from: q */
    final Object f19773q = new Object();

    /* JADX INFO: renamed from: r */
    C7114n f19774r;

    /* JADX INFO: renamed from: s */
    final Map f19775s;

    /* JADX INFO: renamed from: t */
    final Map f19776t;

    /* JADX INFO: renamed from: u */
    final Map f19777u;

    /* JADX INFO: renamed from: v */
    final C6713j f19778v;

    /* JADX INFO: renamed from: w */
    private b f19779w;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ String f19780n;

        a(String str) {
            this.f19780n = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7123w c7123wM31656g = C4214a.this.f19771o.m31572n().m31656g(this.f19780n);
            if (c7123wM31656g == null || !c7123wM31656g.m33564l()) {
                return;
            }
            synchronized (C4214a.this.f19773q) {
                C4214a.this.f19776t.put(AbstractC7126z.m33605a(c7123wM31656g), c7123wM31656g);
                C4214a c4214a = C4214a.this;
                C4214a.this.f19777u.put(AbstractC7126z.m33605a(c7123wM31656g), AbstractC6714k.m32262c(c4214a.f19778v, c7123wM31656g, c4214a.f19772p.mo34561a(), C4214a.this));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
        /* JADX INFO: renamed from: c */
        void mo22160c(int i8, int i9, Notification notification);

        /* JADX INFO: renamed from: d */
        void mo22161d(int i8, Notification notification);

        /* JADX INFO: renamed from: e */
        void mo22162e(int i8);

        void stop();
    }

    C4214a(Context context) {
        this.f19770n = context;
        C6428S c6428sM31566l = C6428S.m31566l(context);
        this.f19771o = c6428sM31566l;
        this.f19772p = c6428sM31566l.m31576r();
        this.f19774r = null;
        this.f19775s = new LinkedHashMap();
        this.f19777u = new HashMap();
        this.f19776t = new HashMap();
        this.f19778v = new C6713j(this.f19771o.m31574p());
        this.f19771o.m31572n().m31655e(this);
    }

    /* JADX INFO: renamed from: c */
    public static Intent m22167c(Context context, C7114n c7114n, C6329k c6329k) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c6329k.m31311c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c6329k.m31309a());
        intent.putExtra("KEY_NOTIFICATION", c6329k.m31310b());
        intent.putExtra("KEY_WORKSPEC_ID", c7114n.m33541b());
        intent.putExtra("KEY_GENERATION", c7114n.m33540a());
        return intent;
    }

    /* JADX INFO: renamed from: f */
    public static Intent m22168f(Context context, C7114n c7114n, C6329k c6329k) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", c7114n.m33541b());
        intent.putExtra("KEY_GENERATION", c7114n.m33540a());
        intent.putExtra("KEY_NOTIFICATION_ID", c6329k.m31311c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c6329k.m31309a());
        intent.putExtra("KEY_NOTIFICATION", c6329k.m31310b());
        return intent;
    }

    /* JADX INFO: renamed from: g */
    public static Intent m22169g(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    /* JADX INFO: renamed from: h */
    private void m22170h(Intent intent) {
        AbstractC6340v.m31329e().mo31336f(f19769x, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f19771o.m31567g(UUID.fromString(stringExtra));
    }

    /* JADX INFO: renamed from: i */
    private void m22171i(Intent intent) {
        if (this.f19779w == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int iM31309a = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        C7114n c7114n = new C7114n(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        AbstractC6340v.m31329e().mo31332a(f19769x, "Notifying with (id:" + intExtra + ", workSpecId: " + stringExtra + ", notificationType :" + intExtra2 + ")");
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        C6329k c6329k = new C6329k(intExtra, notification, intExtra2);
        this.f19775s.put(c7114n, c6329k);
        C6329k c6329k2 = (C6329k) this.f19775s.get(this.f19774r);
        if (c6329k2 == null) {
            this.f19774r = c7114n;
        } else {
            this.f19779w.mo22161d(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = this.f19775s.entrySet().iterator();
                while (it.hasNext()) {
                    iM31309a |= ((C6329k) ((Map.Entry) it.next()).getValue()).m31309a();
                }
                c6329k = new C6329k(c6329k2.m31311c(), c6329k2.m31310b(), iM31309a);
            } else {
                c6329k = c6329k2;
            }
        }
        this.f19779w.mo22160c(c6329k.m31311c(), c6329k.m31309a(), c6329k.m31310b());
    }

    /* JADX INFO: renamed from: j */
    private void m22172j(Intent intent) {
        AbstractC6340v.m31329e().mo31336f(f19769x, "Started foreground service " + intent);
        this.f19772p.mo34564d(new a(intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // p365n2.InterfaceC6709f
    /* JADX INFO: renamed from: d */
    public void mo22136d(C7123w c7123w, AbstractC6705b abstractC6705b) {
        if (abstractC6705b instanceof AbstractC6705b.b) {
            String str = c7123w.f31015a;
            AbstractC6340v.m31329e().mo31332a(f19769x, "Constraints unmet for WorkSpec " + str);
            this.f19771o.m31580v(AbstractC7126z.m33605a(c7123w), ((AbstractC6705b.b) abstractC6705b).m32231a());
        }
    }

    @Override // p329j2.InterfaceC6443f
    /* JADX INFO: renamed from: e */
    public void mo22126e(C7114n c7114n, boolean z8) {
        Map.Entry entry;
        synchronized (this.f19773q) {
            try {
                InterfaceC6976B0 interfaceC6976B0 = ((C7123w) this.f19776t.remove(c7114n)) != null ? (InterfaceC6976B0) this.f19777u.remove(c7114n) : null;
                if (interfaceC6976B0 != null) {
                    interfaceC6976B0.mo33050m(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C6329k c6329k = (C6329k) this.f19775s.remove(c7114n);
        if (c7114n.equals(this.f19774r)) {
            if (this.f19775s.size() > 0) {
                Iterator it = this.f19775s.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f19774r = (C7114n) entry.getKey();
                if (this.f19779w != null) {
                    C6329k c6329k2 = (C6329k) entry.getValue();
                    this.f19779w.mo22160c(c6329k2.m31311c(), c6329k2.m31309a(), c6329k2.m31310b());
                    this.f19779w.mo22162e(c6329k2.m31311c());
                }
            } else {
                this.f19774r = null;
            }
        }
        b bVar = this.f19779w;
        if (c6329k == null || bVar == null) {
            return;
        }
        AbstractC6340v.m31329e().mo31332a(f19769x, "Removing Notification (id: " + c6329k.m31311c() + ", workSpecId: " + c7114n + ", notificationType: " + c6329k.m31309a());
        bVar.mo22162e(c6329k.m31311c());
    }

    /* JADX INFO: renamed from: k */
    void m22173k(Intent intent) {
        AbstractC6340v.m31329e().mo31336f(f19769x, "Stopping foreground service");
        b bVar = this.f19779w;
        if (bVar != null) {
            bVar.stop();
        }
    }

    /* JADX INFO: renamed from: l */
    void m22174l() {
        this.f19779w = null;
        synchronized (this.f19773q) {
            try {
                Iterator it = this.f19777u.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC6976B0) it.next()).mo33050m(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f19771o.m31572n().m31659m(this);
    }

    /* JADX INFO: renamed from: m */
    void m22175m(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            m22172j(intent);
            m22171i(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            m22171i(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            m22170h(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            m22173k(intent);
        }
    }

    /* JADX INFO: renamed from: n */
    void m22176n(int i8, int i9) {
        AbstractC6340v.m31329e().mo31336f(f19769x, "Foreground service timed out, FGS type: " + i9);
        for (Map.Entry entry : this.f19775s.entrySet()) {
            if (((C6329k) entry.getValue()).m31309a() == i9) {
                this.f19771o.m31580v((C7114n) entry.getKey(), -128);
            }
        }
        b bVar = this.f19779w;
        if (bVar != null) {
            bVar.stop();
        }
    }

    /* JADX INFO: renamed from: o */
    void m22177o(b bVar) {
        if (this.f19779w != null) {
            AbstractC6340v.m31329e().mo31334c(f19769x, "A callback already exists.");
        } else {
            this.f19779w = bVar;
        }
    }
}
