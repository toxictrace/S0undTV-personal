package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.vectordrawable.graphics.drawable.C4177b;
import androidx.vectordrawable.graphics.drawable.C4182g;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p027D.AbstractC0274b;
import p063H.AbstractC0746a;
import p326j.C6385a;
import p335k.AbstractC6504a;
import p408s.C7169i;
import p408s.C7171k;
import p408s.C7176p;
import p408s.C7177q;

/* JADX INFO: renamed from: androidx.appcompat.widget.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3378T {

    /* JADX INFO: renamed from: i */
    private static C3378T f13900i;

    /* JADX INFO: renamed from: a */
    private WeakHashMap f13902a;

    /* JADX INFO: renamed from: b */
    private C7176p f13903b;

    /* JADX INFO: renamed from: c */
    private C7177q f13904c;

    /* JADX INFO: renamed from: d */
    private final WeakHashMap f13905d = new WeakHashMap(0);

    /* JADX INFO: renamed from: e */
    private TypedValue f13906e;

    /* JADX INFO: renamed from: f */
    private boolean f13907f;

    /* JADX INFO: renamed from: g */
    private f f13908g;

    /* JADX INFO: renamed from: h */
    private static final PorterDuff.Mode f13899h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j */
    private static final c f13901j = new c(6);

    /* JADX INFO: renamed from: androidx.appcompat.widget.T$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements e {
        a() {
        }

        @Override // androidx.appcompat.widget.C3378T.e
        /* JADX INFO: renamed from: a */
        public Drawable mo15268a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C6385a.m31453l(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e9) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e9);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.T$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements e {
        b() {
        }

        @Override // androidx.appcompat.widget.C3378T.e
        /* JADX INFO: renamed from: a */
        public Drawable mo15268a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C4177b.m21878a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e9) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e9);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.T$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends C7171k {
        public c(int i8) {
            super(i8);
        }

        /* JADX INFO: renamed from: m */
        private static int m15269m(int i8, PorterDuff.Mode mode) {
            return ((i8 + 31) * 31) + mode.hashCode();
        }

        /* JADX INFO: renamed from: n */
        PorterDuffColorFilter m15270n(int i8, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) m33843d(Integer.valueOf(m15269m(i8, mode)));
        }

        /* JADX INFO: renamed from: o */
        PorterDuffColorFilter m15271o(int i8, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) m33845f(Integer.valueOf(m15269m(i8, mode)), porterDuffColorFilter);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.T$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d implements e {
        d() {
        }

        @Override // androidx.appcompat.widget.C3378T.e
        /* JADX INFO: renamed from: a */
        public Drawable mo15268a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    drawable.inflate(context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e9) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e9);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.T$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface e {
        /* JADX INFO: renamed from: a */
        Drawable mo15268a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.T$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
        /* JADX INFO: renamed from: a */
        boolean mo15272a(Context context, int i8, Drawable drawable);

        /* JADX INFO: renamed from: b */
        PorterDuff.Mode mo15273b(int i8);

        /* JADX INFO: renamed from: c */
        Drawable mo15274c(C3378T c3378t, Context context, int i8);

        /* JADX INFO: renamed from: d */
        ColorStateList mo15275d(Context context, int i8);

        /* JADX INFO: renamed from: e */
        boolean mo15276e(Context context, int i8, Drawable drawable);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.T$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class g implements e {
        g() {
        }

        @Override // androidx.appcompat.widget.C3378T.e
        /* JADX INFO: renamed from: a */
        public Drawable mo15268a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C4182g.m21905c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e9) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e9);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15246a(String str, e eVar) {
        if (this.f13903b == null) {
            this.f13903b = new C7176p();
        }
        this.f13903b.put(str, eVar);
    }

    /* JADX INFO: renamed from: b */
    private synchronized boolean m15247b(Context context, long j8, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            C7169i c7169i = (C7169i) this.f13905d.get(context);
            if (c7169i == null) {
                c7169i = new C7169i();
                this.f13905d.put(context, c7169i);
            }
            c7169i.m33835j(j8, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m15248c(Context context, int i8, ColorStateList colorStateList) {
        if (this.f13902a == null) {
            this.f13902a = new WeakHashMap();
        }
        C7177q c7177q = (C7177q) this.f13902a.get(context);
        if (c7177q == null) {
            c7177q = new C7177q();
            this.f13902a.put(context, c7177q);
        }
        c7177q.m33879a(i8, colorStateList);
    }

    /* JADX INFO: renamed from: d */
    private void m15249d(Context context) {
        if (this.f13907f) {
            return;
        }
        this.f13907f = true;
        Drawable drawableM15262j = m15262j(context, AbstractC6504a.f28683a);
        if (drawableM15262j == null || !m15258q(drawableM15262j)) {
            this.f13907f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    /* JADX INFO: renamed from: e */
    private static long m15250e(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    /* JADX INFO: renamed from: f */
    private Drawable m15251f(Context context, int i8) {
        if (this.f13906e == null) {
            this.f13906e = new TypedValue();
        }
        TypedValue typedValue = this.f13906e;
        context.getResources().getValue(i8, typedValue, true);
        long jM15250e = m15250e(typedValue);
        Drawable drawableM15254i = m15254i(context, jM15250e);
        if (drawableM15254i != null) {
            return drawableM15254i;
        }
        f fVar = this.f13908g;
        Drawable drawableMo15274c = fVar == null ? null : fVar.mo15274c(this, context, i8);
        if (drawableMo15274c != null) {
            drawableMo15274c.setChangingConfigurations(typedValue.changingConfigurations);
            m15247b(context, jM15250e, drawableMo15274c);
        }
        return drawableMo15274c;
    }

    /* JADX INFO: renamed from: g */
    private static PorterDuffColorFilter m15252g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m15255l(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* JADX INFO: renamed from: h */
    public static synchronized C3378T m15253h() {
        try {
            if (f13900i == null) {
                C3378T c3378t = new C3378T();
                f13900i = c3378t;
                m15257p(c3378t);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f13900i;
    }

    /* JADX INFO: renamed from: i */
    private synchronized Drawable m15254i(Context context, long j8) {
        C7169i c7169i = (C7169i) this.f13905d.get(context);
        if (c7169i == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) c7169i.m33831e(j8);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c7169i.m33836l(j8);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static synchronized PorterDuffColorFilter m15255l(int i8, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM15270n;
        c cVar = f13901j;
        porterDuffColorFilterM15270n = cVar.m15270n(i8, mode);
        if (porterDuffColorFilterM15270n == null) {
            porterDuffColorFilterM15270n = new PorterDuffColorFilter(i8, mode);
            cVar.m15271o(i8, mode, porterDuffColorFilterM15270n);
        }
        return porterDuffColorFilterM15270n;
    }

    /* JADX INFO: renamed from: n */
    private ColorStateList m15256n(Context context, int i8) {
        C7177q c7177q;
        WeakHashMap weakHashMap = this.f13902a;
        if (weakHashMap == null || (c7177q = (C7177q) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) c7177q.m33882d(i8);
    }

    /* JADX INFO: renamed from: p */
    private static void m15257p(C3378T c3378t) {
        if (Build.VERSION.SDK_INT < 24) {
            c3378t.m15246a("vector", new g());
            c3378t.m15246a("animated-vector", new b());
            c3378t.m15246a("animated-selector", new a());
            c3378t.m15246a("drawable", new d());
        }
    }

    /* JADX INFO: renamed from: q */
    private static boolean m15258q(Drawable drawable) {
        return (drawable instanceof C4182g) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* JADX INFO: renamed from: r */
    private Drawable m15259r(Context context, int i8) {
        int next;
        C7176p c7176p = this.f13903b;
        if (c7176p == null || c7176p.isEmpty()) {
            return null;
        }
        C7177q c7177q = this.f13904c;
        if (c7177q != null) {
            String str = (String) c7177q.m33882d(i8);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f13903b.get(str) == null)) {
                return null;
            }
        } else {
            this.f13904c = new C7177q();
        }
        if (this.f13906e == null) {
            this.f13906e = new TypedValue();
        }
        TypedValue typedValue = this.f13906e;
        Resources resources = context.getResources();
        resources.getValue(i8, typedValue, true);
        long jM15250e = m15250e(typedValue);
        Drawable drawableM15254i = m15254i(context, jM15250e);
        if (drawableM15254i != null) {
            return drawableM15254i;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i8);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f13904c.m33879a(i8, name);
                e eVar = (e) this.f13903b.get(name);
                if (eVar != null) {
                    drawableM15254i = eVar.mo15268a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableM15254i != null) {
                    drawableM15254i.setChangingConfigurations(typedValue.changingConfigurations);
                    m15247b(context, jM15250e, drawableM15254i);
                }
            } catch (Exception e9) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e9);
            }
        }
        if (drawableM15254i == null) {
            this.f13904c.m33879a(i8, "appcompat_skip_skip");
        }
        return drawableM15254i;
    }

    /* JADX INFO: renamed from: t */
    private Drawable m15260t(Context context, int i8, boolean z8, Drawable drawable) {
        ColorStateList colorStateListM15264m = m15264m(context, i8);
        if (colorStateListM15264m != null) {
            Drawable drawableM3526r = AbstractC0746a.m3526r(drawable.mutate());
            AbstractC0746a.m3523o(drawableM3526r, colorStateListM15264m);
            PorterDuff.Mode modeM15265o = m15265o(i8);
            if (modeM15265o != null) {
                AbstractC0746a.m3524p(drawableM3526r, modeM15265o);
            }
            return drawableM3526r;
        }
        f fVar = this.f13908g;
        if ((fVar == null || !fVar.mo15276e(context, i8, drawable)) && !m15267v(context, i8, drawable) && z8) {
            return null;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: u */
    static void m15261u(Drawable drawable, C3392X c3392x, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z8 = c3392x.f13989d;
        if (z8 || c3392x.f13988c) {
            drawable.setColorFilter(m15252g(z8 ? c3392x.f13986a : null, c3392x.f13988c ? c3392x.f13987b : f13899h, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT == 23) {
            drawable.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: j */
    public synchronized Drawable m15262j(Context context, int i8) {
        return m15263k(context, i8, false);
    }

    /* JADX INFO: renamed from: k */
    synchronized Drawable m15263k(Context context, int i8, boolean z8) {
        Drawable drawableM15259r;
        try {
            m15249d(context);
            drawableM15259r = m15259r(context, i8);
            if (drawableM15259r == null) {
                drawableM15259r = m15251f(context, i8);
            }
            if (drawableM15259r == null) {
                drawableM15259r = AbstractC0274b.m1182e(context, i8);
            }
            if (drawableM15259r != null) {
                drawableM15259r = m15260t(context, i8, z8, drawableM15259r);
            }
            if (drawableM15259r != null) {
                AbstractC3366J.m15133b(drawableM15259r);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableM15259r;
    }

    /* JADX INFO: renamed from: m */
    synchronized ColorStateList m15264m(Context context, int i8) {
        ColorStateList colorStateListM15256n;
        colorStateListM15256n = m15256n(context, i8);
        if (colorStateListM15256n == null) {
            f fVar = this.f13908g;
            colorStateListM15256n = fVar == null ? null : fVar.mo15275d(context, i8);
            if (colorStateListM15256n != null) {
                m15248c(context, i8, colorStateListM15256n);
            }
        }
        return colorStateListM15256n;
    }

    /* JADX INFO: renamed from: o */
    PorterDuff.Mode m15265o(int i8) {
        f fVar = this.f13908g;
        if (fVar == null) {
            return null;
        }
        return fVar.mo15273b(i8);
    }

    /* JADX INFO: renamed from: s */
    public synchronized void m15266s(f fVar) {
        this.f13908g = fVar;
    }

    /* JADX INFO: renamed from: v */
    boolean m15267v(Context context, int i8, Drawable drawable) {
        f fVar = this.f13908g;
        return fVar != null && fVar.mo15272a(context, i8, drawable);
    }
}
