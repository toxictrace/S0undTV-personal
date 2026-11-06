package p238a3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: a3.V */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3170V {

    /* JADX INFO: renamed from: e */
    public static final boolean f12964e;

    /* JADX INFO: renamed from: f */
    public static final boolean f12965f;

    /* JADX INFO: renamed from: g */
    private static final File f12966g;

    /* JADX INFO: renamed from: h */
    private static volatile C3170V f12967h;

    /* JADX INFO: renamed from: b */
    private int f12969b;

    /* JADX INFO: renamed from: c */
    private boolean f12970c = true;

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f12971d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    private final int f12968a = 20000;

    static {
        int i8 = Build.VERSION.SDK_INT;
        f12964e = i8 < 29;
        f12965f = i8 >= 28;
        f12966g = new File("/proc/self/fd");
    }

    C3170V() {
    }

    /* JADX INFO: renamed from: a */
    private boolean m14334a() {
        return f12964e && !this.f12971d.get();
    }

    /* JADX INFO: renamed from: b */
    public static C3170V m14335b() {
        if (f12967h == null) {
            synchronized (C3170V.class) {
                try {
                    if (f12967h == null) {
                        f12967h = new C3170V();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f12967h;
    }

    /* JADX INFO: renamed from: c */
    private int m14336c() {
        if (m14338e()) {
            return 500;
        }
        return this.f12968a;
    }

    /* JADX INFO: renamed from: d */
    private synchronized boolean m14337d() {
        try {
            boolean z8 = true;
            int i8 = this.f12969b + 1;
            this.f12969b = i8;
            if (i8 >= 50) {
                this.f12969b = 0;
                int length = f12966g.list().length;
                long jM14336c = m14336c();
                if (length >= jM14336c) {
                    z8 = false;
                }
                this.f12970c = z8;
                if (!z8 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jM14336c);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f12970c;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m14338e() {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m14339f(int i8, int i9, boolean z8, boolean z9) {
        if (!z8) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!f12965f) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (m14334a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z9) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        if (i8 < 0 || i9 < 0) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
            }
            return false;
        }
        if (m14337d()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    boolean m14340g(int i8, int i9, BitmapFactory.Options options, boolean z8, boolean z9) {
        boolean zM14339f = m14339f(i8, i9, z8, z9);
        if (zM14339f) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zM14339f;
    }

    /* JADX INFO: renamed from: h */
    public void m14341h() {
        AbstractC6726l.m32305b();
        this.f12971d.set(true);
    }
}
