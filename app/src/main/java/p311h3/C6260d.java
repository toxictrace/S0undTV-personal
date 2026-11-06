package p311h3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: h3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6260d {

    /* JADX INFO: renamed from: a */
    private final Context f28004a;

    public C6260d(Context context) {
        this.f28004a = context;
    }

    /* JADX INFO: renamed from: a */
    private ApplicationInfo m31112a() {
        return this.f28004a.getPackageManager().getApplicationInfo(this.f28004a.getPackageName(), 128);
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC6258b m31113c(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Object objNewInstance = null;
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException e9) {
                m31114d(cls, e9);
            } catch (InstantiationException e10) {
                m31114d(cls, e10);
            } catch (NoSuchMethodException e11) {
                m31114d(cls, e11);
            } catch (InvocationTargetException e12) {
                m31114d(cls, e12);
            }
            if (objNewInstance instanceof InterfaceC6258b) {
                return (InterfaceC6258b) objNewInstance;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + objNewInstance);
        } catch (ClassNotFoundException e13) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e13);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m31114d(Class cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    /* JADX INFO: renamed from: b */
    public List m31115b() {
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfoM31112a = m31112a();
            if (applicationInfoM31112a != null && applicationInfoM31112a.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfoM31112a.metaData);
                }
                for (String str : applicationInfoM31112a.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfoM31112a.metaData.get(str))) {
                        arrayList.add(m31113c(str));
                        if (Log.isLoggable("ManifestParser", 3)) {
                            Log.d("ManifestParser", "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                    return arrayList;
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
                return arrayList;
            }
        } catch (PackageManager.NameNotFoundException e9) {
            if (Log.isLoggable("ManifestParser", 6)) {
                Log.e("ManifestParser", "Failed to parse glide modules", e9);
            }
        }
        return arrayList;
    }
}
