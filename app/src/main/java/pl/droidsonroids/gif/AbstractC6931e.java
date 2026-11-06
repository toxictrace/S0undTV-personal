package pl.droidsonroids.gif;

import android.content.Context;
import p403r3.AbstractC7129c;

/* JADX INFO: renamed from: pl.droidsonroids.gif.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6931e {

    /* JADX INFO: renamed from: a */
    private static Context f30019a;

    /* JADX INFO: renamed from: a */
    private static Context m32948a() {
        if (f30019a == null) {
            try {
                f30019a = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", null).invoke(null, null);
            } catch (Exception e9) {
                throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e9);
            }
        }
        return f30019a;
    }

    /* JADX INFO: renamed from: b */
    static void m32949b() {
        try {
            System.loadLibrary("pl_droidsonroids_gif");
        } catch (UnsatisfiedLinkError unused) {
            AbstractC7129c.m33612a(m32948a(), "pl_droidsonroids_gif");
        }
    }
}
