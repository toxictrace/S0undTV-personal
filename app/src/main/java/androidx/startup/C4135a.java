package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p280e2.AbstractC5970b;
import p280e2.C5971c;
import p280e2.InterfaceC5969a;
import p290f2.AbstractC6061a;

/* JADX INFO: renamed from: androidx.startup.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4135a {

    /* JADX INFO: renamed from: d */
    private static volatile C4135a f19337d;

    /* JADX INFO: renamed from: e */
    private static final Object f19338e = new Object();

    /* JADX INFO: renamed from: c */
    final Context f19341c;

    /* JADX INFO: renamed from: b */
    final Set f19340b = new HashSet();

    /* JADX INFO: renamed from: a */
    final Map f19339a = new HashMap();

    C4135a(Context context) {
        this.f19341c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: d */
    private Object m21705d(Class cls, Set set) {
        Object objMo16822b;
        if (AbstractC6061a.m30572h()) {
            try {
                AbstractC6061a.m30567c(cls.getSimpleName());
            } catch (Throwable th) {
                AbstractC6061a.m30570f();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f19339a.containsKey(cls)) {
            objMo16822b = this.f19339a.get(cls);
        } else {
            set.add(cls);
            try {
                InterfaceC5969a interfaceC5969a = (InterfaceC5969a) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo16821a = interfaceC5969a.mo16821a();
                if (!listMo16821a.isEmpty()) {
                    for (Class cls2 : listMo16821a) {
                        if (!this.f19339a.containsKey(cls2)) {
                            m21705d(cls2, set);
                        }
                    }
                }
                objMo16822b = interfaceC5969a.mo16822b(this.f19341c);
                set.remove(cls);
                this.f19339a.put(cls, objMo16822b);
            } catch (Throwable th2) {
                throw new C5971c(th2);
            }
        }
        AbstractC6061a.m30570f();
        return objMo16822b;
    }

    /* JADX INFO: renamed from: e */
    public static C4135a m21706e(Context context) {
        if (f19337d == null) {
            synchronized (f19338e) {
                try {
                    if (f19337d == null) {
                        f19337d = new C4135a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f19337d;
    }

    /* JADX INFO: renamed from: a */
    void m21707a(Bundle bundle) {
        String string = this.f19341c.getString(AbstractC5970b.f26604a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (InterfaceC5969a.class.isAssignableFrom(cls)) {
                            this.f19340b.add(cls);
                        }
                    }
                }
                Iterator it = this.f19340b.iterator();
                while (it.hasNext()) {
                    m21705d((Class) it.next(), hashSet);
                }
            } catch (ClassNotFoundException e9) {
                throw new C5971c(e9);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m21708b(Class cls) {
        try {
            try {
                AbstractC6061a.m30567c("Startup");
                m21707a(this.f19341c.getPackageManager().getProviderInfo(new ComponentName(this.f19341c, (Class<?>) cls), 128).metaData);
                AbstractC6061a.m30570f();
            } catch (PackageManager.NameNotFoundException e9) {
                throw new C5971c(e9);
            }
        } catch (Throwable th) {
            AbstractC6061a.m30570f();
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    Object m21709c(Class cls) {
        Object objM21705d;
        synchronized (f19338e) {
            try {
                objM21705d = this.f19339a.get(cls);
                if (objM21705d == null) {
                    objM21705d = m21705d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objM21705d;
    }

    /* JADX INFO: renamed from: f */
    public Object m21710f(Class cls) {
        return m21709c(cls);
    }

    /* JADX INFO: renamed from: g */
    public boolean m21711g(Class cls) {
        return this.f19340b.contains(cls);
    }
}
