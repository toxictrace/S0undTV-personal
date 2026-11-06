package p054G;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import p045F.AbstractC0443h;
import p108M.AbstractC1592j;
import p408s.C7176p;

/* JADX INFO: renamed from: G.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C0597w extends AbstractC0573B {

    /* JADX INFO: renamed from: b */
    private static final Class f2463b;

    /* JADX INFO: renamed from: c */
    private static final Constructor f2464c;

    /* JADX INFO: renamed from: d */
    private static final Method f2465d;

    /* JADX INFO: renamed from: e */
    private static final Method f2466e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e9) {
            Log.e("TypefaceCompatApi24Impl", e9.getClass().getName(), e9);
            cls = null;
            method = null;
            method2 = null;
        }
        f2464c = constructor;
        f2463b = cls;
        f2465d = method2;
        f2466e = method;
    }

    C0597w() {
    }

    /* JADX INFO: renamed from: i */
    private static boolean m2779i(Object obj, ByteBuffer byteBuffer, int i8, int i9, boolean z8) {
        try {
            return ((Boolean) f2465d.invoke(obj, byteBuffer, Integer.valueOf(i8), null, Integer.valueOf(i9), Boolean.valueOf(z8))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    private static Typeface m2780j(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f2463b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f2466e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m2781k() {
        Method method = f2465d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* JADX INFO: renamed from: l */
    private static Object m2782l() {
        try {
            return f2464c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // p054G.AbstractC0573B
    /* JADX INFO: renamed from: a */
    public Typeface mo2681a(Context context, AbstractC0443h.b bVar, Resources resources, int i8) {
        Object objM2782l = m2782l();
        if (objM2782l == null) {
            return null;
        }
        for (AbstractC0443h.c cVar : bVar.m2043a()) {
            ByteBuffer byteBufferM2692b = AbstractC0574C.m2692b(context, resources, cVar.m2045b());
            if (byteBufferM2692b == null || !m2779i(objM2782l, byteBufferM2692b, cVar.m2046c(), cVar.m2048e(), cVar.m2049f())) {
                return null;
            }
        }
        return m2780j(objM2782l);
    }

    @Override // p054G.AbstractC0573B
    /* JADX INFO: renamed from: b */
    public Typeface mo2682b(Context context, CancellationSignal cancellationSignal, AbstractC1592j.b[] bVarArr, int i8) {
        Object objM2782l = m2782l();
        if (objM2782l == null) {
            return null;
        }
        C7176p c7176p = new C7176p();
        for (AbstractC1592j.b bVar : bVarArr) {
            Uri uriM7460d = bVar.m7460d();
            ByteBuffer byteBufferM2696f = (ByteBuffer) c7176p.get(uriM7460d);
            if (byteBufferM2696f == null) {
                byteBufferM2696f = AbstractC0574C.m2696f(context, cancellationSignal, uriM7460d);
                c7176p.put(uriM7460d, byteBufferM2696f);
            }
            if (byteBufferM2696f == null || !m2779i(objM2782l, byteBufferM2696f, bVar.m7459c(), bVar.m7462f(), bVar.m7463g())) {
                return null;
            }
        }
        Typeface typefaceM2780j = m2780j(objM2782l);
        if (typefaceM2780j == null) {
            return null;
        }
        return Typeface.create(typefaceM2780j, i8);
    }
}
