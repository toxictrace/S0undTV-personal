package p045F;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p054G.AbstractC0595u;
import p126O.AbstractC1765c;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: F.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0446k {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f1803a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    private static final WeakHashMap f1804b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c */
    private static final Object f1805c = new Object();

    /* JADX INFO: renamed from: F.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        final ColorStateList f1806a;

        /* JADX INFO: renamed from: b */
        final Configuration f1807b;

        /* JADX INFO: renamed from: c */
        final int f1808c;

        a(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f1806a = colorStateList;
            this.f1807b = configuration;
            this.f1808c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: renamed from: F.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        final Resources f1809a;

        /* JADX INFO: renamed from: b */
        final Resources.Theme f1810b;

        b(Resources resources, Resources.Theme theme) {
            this.f1809a = resources;
            this.f1810b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f1809a.equals(bVar.f1809a) && AbstractC1765c.m8430a(this.f1810b, bVar.f1810b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return AbstractC1765c.m8431b(this.f1809a, this.f1810b);
        }
    }

    /* JADX INFO: renamed from: F.k$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class c {
        /* JADX INFO: renamed from: e */
        public static Handler m2076e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* JADX INFO: renamed from: c */
        public final void m2077c(final int i8, Handler handler) {
            m2076e(handler).post(new Runnable() { // from class: F.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1813n.mo1427f(i8);
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public final void m2078d(final Typeface typeface, Handler handler) {
            m2076e(handler).post(new Runnable() { // from class: F.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1811n.mo1428g(typeface);
                }
            });
        }

        /* JADX INFO: renamed from: f */
        public abstract void mo1427f(int i8);

        /* JADX INFO: renamed from: g */
        public abstract void mo1428g(Typeface typeface);
    }

    /* JADX INFO: renamed from: a */
    private static void m2061a(b bVar, int i8, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f1805c) {
            try {
                WeakHashMap weakHashMap = f1804b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(bVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(bVar, sparseArray);
                }
                sparseArray.append(i8, new a(colorStateList, bVar.f1809a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f1808c == r5.hashCode()) goto L22;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.content.res.ColorStateList m2062b(p045F.AbstractC0446k.b r5, int r6) {
        /*
            java.lang.Object r0 = p045F.AbstractC0446k.f1805c
            monitor-enter(r0)
            java.util.WeakHashMap r1 = p045F.AbstractC0446k.f1804b     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L32
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L45
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L32
            if (r2 <= 0) goto L45
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L32
            F.k$a r2 = (p045F.AbstractC0446k.a) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L45
            android.content.res.Configuration r3 = r2.f1807b     // Catch: java.lang.Throwable -> L32
            android.content.res.Resources r4 = r5.f1809a     // Catch: java.lang.Throwable -> L32
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L42
            android.content.res.Resources$Theme r5 = r5.f1810b     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L34
            int r3 = r2.f1808c     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L3e
            goto L34
        L32:
            r5 = move-exception
            goto L48
        L34:
            if (r5 == 0) goto L42
            int r3 = r2.f1808c     // Catch: java.lang.Throwable -> L32
            int r5 = r5.hashCode()     // Catch: java.lang.Throwable -> L32
            if (r3 != r5) goto L42
        L3e:
            android.content.res.ColorStateList r5 = r2.f1806a     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return r5
        L42:
            r1.remove(r6)     // Catch: java.lang.Throwable -> L32
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            r5 = 0
            return r5
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p045F.AbstractC0446k.m2062b(F.k$b, int):android.content.res.ColorStateList");
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m2063c(Context context, int i8) {
        if (context.isRestricted()) {
            return null;
        }
        return m2072l(context, i8, new TypedValue(), 0, null, null, false, true);
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m2064d(Resources resources, int i8, Resources.Theme theme) {
        b bVar = new b(resources, theme);
        ColorStateList colorStateListM2062b = m2062b(bVar, i8);
        if (colorStateListM2062b != null) {
            return colorStateListM2062b;
        }
        ColorStateList colorStateListM2070j = m2070j(resources, i8, theme);
        if (colorStateListM2070j == null) {
            return resources.getColorStateList(i8, theme);
        }
        m2061a(bVar, i8, colorStateListM2070j, theme);
        return colorStateListM2070j;
    }

    /* JADX INFO: renamed from: e */
    public static Drawable m2065e(Resources resources, int i8, Resources.Theme theme) {
        return resources.getDrawable(i8, theme);
    }

    /* JADX INFO: renamed from: f */
    public static Typeface m2066f(Context context, int i8) {
        if (context.isRestricted()) {
            return null;
        }
        return m2072l(context, i8, new TypedValue(), 0, null, null, false, false);
    }

    /* JADX INFO: renamed from: g */
    public static Typeface m2067g(Context context, int i8, TypedValue typedValue, int i9, c cVar) {
        if (context.isRestricted()) {
            return null;
        }
        return m2072l(context, i8, typedValue, i9, cVar, null, true, false);
    }

    /* JADX INFO: renamed from: h */
    public static void m2068h(Context context, int i8, c cVar, Handler handler) {
        AbstractC1770h.m8443g(cVar);
        if (context.isRestricted()) {
            cVar.m2077c(-4, handler);
        } else {
            m2072l(context, i8, new TypedValue(), 0, cVar, handler, false, false);
        }
    }

    /* JADX INFO: renamed from: i */
    private static TypedValue m2069i() {
        ThreadLocal threadLocal = f1803a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: j */
    private static ColorStateList m2070j(Resources resources, int i8, Resources.Theme theme) {
        if (m2071k(resources, i8)) {
            return null;
        }
        try {
            return AbstractC0438c.m2011a(resources, resources.getXml(i8), theme);
        } catch (Exception e9) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    private static boolean m2071k(Resources resources, int i8) {
        TypedValue typedValueM2069i = m2069i();
        resources.getValue(i8, typedValueM2069i, true);
        int i9 = typedValueM2069i.type;
        return i9 >= 28 && i9 <= 31;
    }

    /* JADX INFO: renamed from: l */
    private static Typeface m2072l(Context context, int i8, TypedValue typedValue, int i9, c cVar, Handler handler, boolean z8, boolean z9) {
        Resources resources = context.getResources();
        resources.getValue(i8, typedValue, true);
        Typeface typefaceM2073m = m2073m(context, resources, typedValue, i8, i9, cVar, handler, z8, z9);
        if (typefaceM2073m != null || cVar != null || z9) {
            return typefaceM2073m;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i8) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX INFO: renamed from: m */
    private static Typeface m2073m(Context context, Resources resources, TypedValue typedValue, int i8, int i9, c cVar, Handler handler, boolean z8, boolean z9) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i8) + "\" (" + Integer.toHexString(i8) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (cVar != null) {
                cVar.m2077c(-3, handler);
            }
            return null;
        }
        Typeface typefaceM2768g = AbstractC0595u.m2768g(resources, i8, string, typedValue.assetCookie, i9);
        if (typefaceM2768g != null) {
            if (cVar != null) {
                cVar.m2078d(typefaceM2768g, handler);
            }
            return typefaceM2768g;
        }
        if (z9) {
            return null;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceM2766e = AbstractC0595u.m2766e(context, resources, i8, string, typedValue.assetCookie, i9);
                if (cVar != null) {
                    if (typefaceM2766e != null) {
                        cVar.m2078d(typefaceM2766e, handler);
                        return typefaceM2766e;
                    }
                    cVar.m2077c(-3, handler);
                }
                return typefaceM2766e;
            }
            AbstractC0443h.a aVarM2035b = AbstractC0443h.m2035b(resources.getXml(i8), resources);
            if (aVarM2035b == null) {
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                if (cVar != null) {
                    cVar.m2077c(-3, handler);
                }
                return null;
            }
            try {
                return AbstractC0595u.m2765d(context, aVarM2035b, resources, i8, string, typedValue.assetCookie, i9, cVar, handler, z8);
            } catch (IOException e9) {
                e = e9;
                string = string;
                Log.e("ResourcesCompat", "Failed to read xml resource " + string, e);
                if (cVar != null) {
                    cVar.m2077c(-3, handler);
                }
                return null;
            } catch (XmlPullParserException e10) {
                e = e10;
                string = string;
                Log.e("ResourcesCompat", "Failed to parse xml resource " + string, e);
                if (cVar != null) {
                    cVar.m2077c(-3, handler);
                }
                return null;
            }
        } catch (IOException e11) {
            e = e11;
        } catch (XmlPullParserException e12) {
            e = e12;
        }
    }
}
