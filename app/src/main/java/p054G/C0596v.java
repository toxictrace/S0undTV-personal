package p054G;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p045F.AbstractC0443h;
import p108M.AbstractC1592j;

/* JADX INFO: renamed from: G.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C0596v extends AbstractC0573B {

    /* JADX INFO: renamed from: b */
    private static Class f2458b = null;

    /* JADX INFO: renamed from: c */
    private static Constructor f2459c = null;

    /* JADX INFO: renamed from: d */
    private static Method f2460d = null;

    /* JADX INFO: renamed from: e */
    private static Method f2461e = null;

    /* JADX INFO: renamed from: f */
    private static boolean f2462f = false;

    C0596v() {
    }

    /* JADX INFO: renamed from: i */
    private static boolean m2774i(Object obj, String str, int i8, boolean z8) throws NoSuchMethodException {
        m2777l();
        try {
            try {
                return ((Boolean) f2460d.invoke(obj, str, Integer.valueOf(i8), Boolean.valueOf(z8))).booleanValue();
            } catch (InvocationTargetException e9) {
                e = e9;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e10) {
            e = e10;
        }
    }

    /* JADX INFO: renamed from: j */
    private static Typeface m2775j(Object obj) throws NoSuchMethodException {
        m2777l();
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f2458b, 1);
            Array.set(objNewInstance, 0, obj);
            try {
                return (Typeface) f2461e.invoke(null, objNewInstance);
            } catch (InvocationTargetException e9) {
                e = e9;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e10) {
            e = e10;
        }
    }

    /* JADX INFO: renamed from: k */
    private File m2776k(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private static void m2777l() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f2462f) {
            return;
        }
        f2462f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e9) {
            Log.e("TypefaceCompatApi21Impl", e9.getClass().getName(), e9);
            method = null;
            cls = null;
            method2 = null;
        }
        f2459c = constructor;
        f2458b = cls;
        f2460d = method2;
        f2461e = method;
    }

    /* JADX INFO: renamed from: m */
    private static Object m2778m() throws NoSuchMethodException {
        m2777l();
        try {
            return f2459c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e9) {
            throw new RuntimeException(e9);
        }
    }

    @Override // p054G.AbstractC0573B
    /* JADX INFO: renamed from: a */
    public Typeface mo2681a(Context context, AbstractC0443h.b bVar, Resources resources, int i8) throws NoSuchMethodException {
        Object objM2778m = m2778m();
        for (AbstractC0443h.c cVar : bVar.m2043a()) {
            File fileM2695e = AbstractC0574C.m2695e(context);
            if (fileM2695e == null) {
                return null;
            }
            try {
                if (!AbstractC0574C.m2693c(fileM2695e, resources, cVar.m2045b())) {
                    return null;
                }
                if (!m2774i(objM2778m, fileM2695e.getPath(), cVar.m2048e(), cVar.m2049f())) {
                    return null;
                }
                fileM2695e.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileM2695e.delete();
            }
        }
        return m2775j(objM2778m);
    }

    @Override // p054G.AbstractC0573B
    /* JADX INFO: renamed from: b */
    public Typeface mo2682b(Context context, CancellationSignal cancellationSignal, AbstractC1592j.b[] bVarArr, int i8) {
        Typeface typefaceM2684d;
        if (bVarArr.length < 1) {
            return null;
        }
        AbstractC1592j.b bVarM2686h = m2686h(bVarArr, i8);
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(bVarM2686h.m7460d(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                File fileM2776k = m2776k(parcelFileDescriptorOpenFileDescriptor);
                if (fileM2776k == null || !fileM2776k.canRead()) {
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        typefaceM2684d = super.m2684d(context, fileInputStream);
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    typefaceM2684d = Typeface.createFromFile(fileM2776k);
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceM2684d;
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
