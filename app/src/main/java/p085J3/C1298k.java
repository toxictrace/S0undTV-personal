package p085J3;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: J3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1298k implements InterfaceC1292e {

    /* JADX INFO: renamed from: a */
    private final a f5147a;

    /* JADX INFO: renamed from: b */
    private final C1296i f5148b;

    /* JADX INFO: renamed from: c */
    private final Map f5149c;

    /* JADX INFO: renamed from: J3.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        private final Context f5150a;

        /* JADX INFO: renamed from: b */
        private Map f5151b = null;

        a(Context context) {
            this.f5150a = context;
        }

        /* JADX INFO: renamed from: a */
        private Map m5575a(Context context) {
            Bundle bundleM5577d = m5577d(context);
            if (bundleM5577d == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                return Collections.EMPTY_MAP;
            }
            HashMap map = new HashMap();
            for (String str : bundleM5577d.keySet()) {
                Object obj = bundleM5577d.get(str);
                if ((obj instanceof String) && str.startsWith("backend:")) {
                    for (String str2 : ((String) obj).split(",", -1)) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            map.put(strTrim, str.substring(8));
                        }
                    }
                }
            }
            return map;
        }

        /* JADX INFO: renamed from: c */
        private Map m5576c() {
            if (this.f5151b == null) {
                this.f5151b = m5575a(this.f5150a);
            }
            return this.f5151b;
        }

        /* JADX INFO: renamed from: d */
        private static Bundle m5577d(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        InterfaceC1291d m5578b(String str) {
            String str2 = (String) m5576c().get(str);
            if (str2 == null) {
                return null;
            }
            try {
                return (InterfaceC1291d) Class.forName(str2).asSubclass(InterfaceC1291d.class).getDeclaredConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e9) {
                Log.w("BackendRegistry", String.format("Class %s is not found.", str2), e9);
                return null;
            } catch (IllegalAccessException e10) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e10);
                return null;
            } catch (InstantiationException e11) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s.", str2), e11);
                return null;
            } catch (NoSuchMethodException e12) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e12);
                return null;
            } catch (InvocationTargetException e13) {
                Log.w("BackendRegistry", String.format("Could not instantiate %s", str2), e13);
                return null;
            }
        }
    }

    C1298k(Context context, C1296i c1296i) {
        this(new a(context), c1296i);
    }

    @Override // p085J3.InterfaceC1292e
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC1300m mo5564a(String str) {
        if (this.f5149c.containsKey(str)) {
            return (InterfaceC1300m) this.f5149c.get(str);
        }
        InterfaceC1291d interfaceC1291dM5578b = this.f5147a.m5578b(str);
        if (interfaceC1291dM5578b == null) {
            return null;
        }
        InterfaceC1300m interfaceC1300mCreate = interfaceC1291dM5578b.create(this.f5148b.m5571a(str));
        this.f5149c.put(str, interfaceC1300mCreate);
        return interfaceC1300mCreate;
    }

    C1298k(a aVar, C1296i c1296i) {
        this.f5149c = new HashMap();
        this.f5147a = aVar;
        this.f5148b = c1296i;
    }
}
