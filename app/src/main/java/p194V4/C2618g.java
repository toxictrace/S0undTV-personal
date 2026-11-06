package p194V4;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: V4.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2618g {

    /* JADX INFO: renamed from: a */
    private final Object f11084a;

    /* JADX INFO: renamed from: b */
    private final c f11085b;

    /* JADX INFO: renamed from: V4.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements c {

        /* JADX INFO: renamed from: a */
        private final Class f11086a;

        /* JADX INFO: renamed from: b */
        private Bundle m12360b(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("ComponentDiscovery", "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) this.f11086a), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w("ComponentDiscovery", this.f11086a + " has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("ComponentDiscovery", "Application info not found.");
                return null;
            }
        }

        @Override // p194V4.C2618g.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List mo12361a(Context context) {
            Bundle bundleM12360b = m12360b(context);
            if (bundleM12360b == null) {
                Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : bundleM12360b.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundleM12360b.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        private b(Class cls) {
            this.f11086a = cls;
        }
    }

    /* JADX INFO: renamed from: V4.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface c {
        /* JADX INFO: renamed from: a */
        List mo12361a(Object obj);
    }

    C2618g(Object obj, c cVar) {
        this.f11084a = obj;
        this.f11085b = cVar;
    }

    /* JADX INFO: renamed from: c */
    public static C2618g m12357c(Context context, Class cls) {
        return new C2618g(context, new b(cls));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static ComponentRegistrar m12358d(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new C2634w(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e9) {
            throw new C2634w(String.format("Could not instantiate %s.", str), e9);
        } catch (InstantiationException e10) {
            throw new C2634w(String.format("Could not instantiate %s.", str), e10);
        } catch (NoSuchMethodException e11) {
            throw new C2634w(String.format("Could not instantiate %s", str), e11);
        } catch (InvocationTargetException e12) {
            throw new C2634w(String.format("Could not instantiate %s", str), e12);
        }
    }

    /* JADX INFO: renamed from: b */
    public List m12359b() {
        ArrayList arrayList = new ArrayList();
        for (final String str : this.f11085b.mo12361a(this.f11084a)) {
            arrayList.add(new InterfaceC7433b() { // from class: V4.f
                @Override // p432u5.InterfaceC7433b
                public final Object get() {
                    return C2618g.m12358d(str);
                }
            });
        }
        return arrayList;
    }
}
