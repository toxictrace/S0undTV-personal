package p054G;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import p045F.AbstractC0443h;
import p108M.AbstractC1592j;

/* JADX INFO: renamed from: G.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0598x extends C0596v {

    /* JADX INFO: renamed from: g */
    protected final Class f2467g;

    /* JADX INFO: renamed from: h */
    protected final Constructor f2468h;

    /* JADX INFO: renamed from: i */
    protected final Method f2469i;

    /* JADX INFO: renamed from: j */
    protected final Method f2470j;

    /* JADX INFO: renamed from: k */
    protected final Method f2471k;

    /* JADX INFO: renamed from: l */
    protected final Method f2472l;

    /* JADX INFO: renamed from: m */
    protected final Method f2473m;

    public C0598x() {
        Class clsM2794w;
        Constructor constructorM2795x;
        Method methodM2791t;
        Method methodM2792u;
        Method methodM2796y;
        Method methodM2790s;
        Method methodMo2793v;
        try {
            clsM2794w = m2794w();
            constructorM2795x = m2795x(clsM2794w);
            methodM2791t = m2791t(clsM2794w);
            methodM2792u = m2792u(clsM2794w);
            methodM2796y = m2796y(clsM2794w);
            methodM2790s = m2790s(clsM2794w);
            methodMo2793v = mo2793v(clsM2794w);
        } catch (ClassNotFoundException | NoSuchMethodException e9) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e9.getClass().getName(), e9);
            clsM2794w = null;
            constructorM2795x = null;
            methodM2791t = null;
            methodM2792u = null;
            methodM2796y = null;
            methodM2790s = null;
            methodMo2793v = null;
        }
        this.f2467g = clsM2794w;
        this.f2468h = constructorM2795x;
        this.f2469i = methodM2791t;
        this.f2470j = methodM2792u;
        this.f2471k = methodM2796y;
        this.f2472l = methodM2790s;
        this.f2473m = methodMo2793v;
    }

    /* JADX INFO: renamed from: m */
    private Object m2783m() {
        try {
            return this.f2468h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m2784n(Object obj) {
        try {
            this.f2472l.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: o */
    private boolean m2785o(Context context, Object obj, String str, int i8, int i9, int i10, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f2469i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    private boolean m2786p(Object obj, ByteBuffer byteBuffer, int i8, int i9, int i10) {
        try {
            return ((Boolean) this.f2470j.invoke(obj, byteBuffer, Integer.valueOf(i8), null, Integer.valueOf(i9), Integer.valueOf(i10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m2787q(Object obj) {
        try {
            return ((Boolean) this.f2471k.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    private boolean m2788r() {
        if (this.f2469i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f2469i != null;
    }

    @Override // p054G.C0596v, p054G.AbstractC0573B
    /* JADX INFO: renamed from: a */
    public Typeface mo2681a(Context context, AbstractC0443h.b bVar, Resources resources, int i8) {
        if (!m2788r()) {
            return super.mo2681a(context, bVar, resources, i8);
        }
        Object objM2783m = m2783m();
        if (objM2783m == null) {
            return null;
        }
        AbstractC0443h.c[] cVarArrM2043a = bVar.m2043a();
        int length = cVarArrM2043a.length;
        int i9 = 0;
        while (i9 < length) {
            AbstractC0443h.c cVar = cVarArrM2043a[i9];
            Context context2 = context;
            if (!m2785o(context2, objM2783m, cVar.m2044a(), cVar.m2046c(), cVar.m2048e(), cVar.m2049f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(cVar.m2047d()))) {
                m2784n(objM2783m);
                return null;
            }
            i9++;
            context = context2;
        }
        if (m2787q(objM2783m)) {
            return mo2789j(objM2783m);
        }
        return null;
    }

    @Override // p054G.C0596v, p054G.AbstractC0573B
    /* JADX INFO: renamed from: b */
    public Typeface mo2682b(Context context, CancellationSignal cancellationSignal, AbstractC1592j.b[] bVarArr, int i8) {
        Typeface typefaceMo2789j;
        Object obj;
        if (bVarArr.length < 1) {
            return null;
        }
        if (!m2788r()) {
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
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(bVarM2686h.m7462f()).setItalic(bVarM2686h.m7463g()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map mapM2698h = AbstractC0574C.m2698h(context, bVarArr, cancellationSignal);
        Object objM2783m = m2783m();
        if (objM2783m == null) {
            return null;
        }
        int length = bVarArr.length;
        int i9 = 0;
        boolean z8 = false;
        while (i9 < length) {
            AbstractC1592j.b bVar = bVarArr[i9];
            ByteBuffer byteBuffer = (ByteBuffer) mapM2698h.get(bVar.m7460d());
            if (byteBuffer == null) {
                obj = objM2783m;
            } else {
                boolean zM2786p = m2786p(objM2783m, byteBuffer, bVar.m7459c(), bVar.m7462f(), bVar.m7463g() ? 1 : 0);
                obj = objM2783m;
                if (!zM2786p) {
                    m2784n(obj);
                    return null;
                }
                z8 = true;
            }
            i9++;
            objM2783m = obj;
            z8 = z8;
        }
        Object obj2 = objM2783m;
        if (!z8) {
            m2784n(obj2);
            return null;
        }
        if (m2787q(obj2) && (typefaceMo2789j = mo2789j(obj2)) != null) {
            return Typeface.create(typefaceMo2789j, i8);
        }
        return null;
    }

    @Override // p054G.AbstractC0573B
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ Typeface mo2683c(Context context, CancellationSignal cancellationSignal, List list, int i8) {
        return super.mo2683c(context, cancellationSignal, list, i8);
    }

    @Override // p054G.AbstractC0573B
    /* JADX INFO: renamed from: e */
    public Typeface mo2685e(Context context, Resources resources, int i8, String str, int i9) {
        if (!m2788r()) {
            return super.mo2685e(context, resources, i8, str, i9);
        }
        Object objM2783m = m2783m();
        if (objM2783m == null) {
            return null;
        }
        if (!m2785o(context, objM2783m, str, 0, -1, -1, null)) {
            m2784n(objM2783m);
            return null;
        }
        if (m2787q(objM2783m)) {
            return mo2789j(objM2783m);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    protected Typeface mo2789j(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f2467g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f2473m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    protected Method m2790s(Class cls) {
        return cls.getMethod("abortCreation", null);
    }

    /* JADX INFO: renamed from: t */
    protected Method m2791t(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: u */
    protected Method m2792u(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* JADX INFO: renamed from: v */
    protected Method mo2793v(Class cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: w */
    protected Class m2794w() {
        return Class.forName("android.graphics.FontFamily");
    }

    /* JADX INFO: renamed from: x */
    protected Constructor m2795x(Class cls) {
        return cls.getConstructor(null);
    }

    /* JADX INFO: renamed from: y */
    protected Method m2796y(Class cls) {
        return cls.getMethod("freeze", null);
    }
}
