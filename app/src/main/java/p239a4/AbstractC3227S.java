package p239a4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import p282e4.C5986e;

/* JADX INFO: renamed from: a4.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3227S {

    /* JADX INFO: renamed from: a */
    private static final Object f13091a = new Object();

    /* JADX INFO: renamed from: b */
    private static boolean f13092b;

    /* JADX INFO: renamed from: c */
    private static String f13093c;

    /* JADX INFO: renamed from: d */
    private static int f13094d;

    /* JADX INFO: renamed from: a */
    public static int m14513a(Context context) {
        m14514b(context);
        return f13094d;
    }

    /* JADX INFO: renamed from: b */
    private static void m14514b(Context context) {
        synchronized (f13091a) {
            try {
                if (f13092b) {
                    return;
                }
                f13092b = true;
                try {
                    Bundle bundle = C5986e.m30038a(context).m30033b(context.getPackageName(), 128).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f13093c = bundle.getString("com.google.app.id");
                    f13094d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e9) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
